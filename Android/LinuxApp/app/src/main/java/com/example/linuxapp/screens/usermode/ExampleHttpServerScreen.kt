package com.example.linuxapp.screens.usermode

import androidx.compose.runtime.Composable
import com.example.linuxapp.screens.kernel.BodyText
import com.example.linuxapp.screens.kernel.CodeBlock
import com.example.linuxapp.screens.kernel.ModuleExampleScaffold
import com.example.linuxapp.screens.kernel.SectionCard

private const val HTTP_SERVER_SOURCE = """/* http_server.c - answers every request with 404 */
#include <arpa/inet.h>
#include <errno.h>
#include <netinet/in.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/select.h>
#include <sys/socket.h>
#include <unistd.h>

#define MAX_CLIENTS 64
#define REQUEST_MAX 4096

struct client {
    int fd;                     /* -1 = free entry */
    size_t len;                 /* bytes received */
    char buf[REQUEST_MAX + 1];  /* +1 for the final 0 */
};

static struct client clients[MAX_CLIENTS];

static const char response[] =
    "HTTP/1.1 404 Not Found\r\n"
    "Content-Type: text/plain\r\n"
    "Content-Length: 14\r\n"
    "Connection: close\r\n"
    "\r\n"
    "404 Not Found\n";

static void close_client(struct client *c)
{
    close(c->fd);
    c->fd = -1;
}

static void send_response(int fd)
{
    size_t total = sizeof(response) - 1;
    size_t done = 0;

    while (done < total) {
        /* MSG_NOSIGNAL: if the client is gone, return
         * an error instead of killing us (SIGPIPE) */
        ssize_t n = send(fd, response + done,
                         total - done, MSG_NOSIGNAL);

        if (n < 0 && errno == EINTR)
            continue;
        if (n <= 0)
            return;
        done += n;
    }
}

/* Create the listening socket, or exit */
static int open_listener(int port)
{
    struct sockaddr_in addr = {
        .sin_family = AF_INET,
        .sin_port = htons(port),
        .sin_addr.s_addr = htonl(INADDR_ANY),
    };
    int on = 1;
    int fd;

    /* Non-blocking: accept() can never get stuck */
    fd = socket(AF_INET, SOCK_STREAM | SOCK_NONBLOCK, 0);
    if (fd < 0) {
        perror("socket");
        exit(1);
    }
    /* Allow a restart on the same port at once */
    setsockopt(fd, SOL_SOCKET, SO_REUSEADDR,
               &on, sizeof(on));
    if (bind(fd, (struct sockaddr *)&addr,
             sizeof(addr)) < 0) {
        perror("bind");
        exit(1);
    }
    if (listen(fd, SOMAXCONN) < 0) {
        perror("listen");
        exit(1);
    }
    return fd;
}

static void accept_client(int listener)
{
    struct sockaddr_in addr;
    socklen_t addr_len = sizeof(addr);
    char ip[INET_ADDRSTRLEN];
    int fd, i;

    fd = accept(listener, (struct sockaddr *)&addr,
                &addr_len);
    if (fd < 0)
        return;     /* the client already gave up */

    for (i = 0; i < MAX_CLIENTS; i++)
        if (clients[i].fd < 0)
            break;

    /* select() cannot handle fd >= FD_SETSIZE */
    if (i == MAX_CLIENTS || fd >= FD_SETSIZE) {
        close(fd);
        return;
    }
    clients[i].fd = fd;
    clients[i].len = 0;

    inet_ntop(AF_INET, &addr.sin_addr, ip, sizeof(ip));
    printf("Connection from %s:%d\n",
           ip, ntohs(addr.sin_port));
}

static void read_client(struct client *c)
{
    ssize_t n = recv(c->fd, c->buf + c->len,
                     REQUEST_MAX - c->len, MSG_DONTWAIT);

    if (n < 0 && (errno == EAGAIN || errno == EINTR))
        return;                 /* try again later */
    if (n <= 0) {               /* closed or failed */
        close_client(c);
        return;
    }
    c->len += n;
    c->buf[c->len] = '\0';

    /* An empty line ends the request headers */
    if (strstr(c->buf, "\r\n\r\n")) {
        send_response(c->fd);
        close_client(c);
    } else if (c->len == REQUEST_MAX) {
        close_client(c);        /* headers too large */
    }
}

int main(int argc, char **argv)
{
    char *end;
    long port;
    int listener, i;

    if (argc != 2) {
        fprintf(stderr, "Usage: %s <port>\n", argv[0]);
        return 1;
    }
    port = strtol(argv[1], &end, 10);
    if (end == argv[1] || *end || port < 1 || port > 65535) {
        fprintf(stderr, "Port must be 1 to 65535\n");
        return 1;
    }

    for (i = 0; i < MAX_CLIENTS; i++)
        clients[i].fd = -1;

    listener = open_listener((int)port);
    printf("Listening on port %ld\n", port);

    for (;;) {
        fd_set readable;
        int max_fd = -1;
        int count = 0;

        /* select() changes the set: build it each time */
        FD_ZERO(&readable);
        for (i = 0; i < MAX_CLIENTS; i++) {
            if (clients[i].fd < 0)
                continue;
            FD_SET(clients[i].fd, &readable);
            if (clients[i].fd > max_fd)
                max_fd = clients[i].fd;
            count++;
        }
        /* When full, let new clients wait in the queue */
        if (count < MAX_CLIENTS) {
            FD_SET(listener, &readable);
            if (listener > max_fd)
                max_fd = listener;
        }

        /* Sleep until at least one socket has data */
        if (select(max_fd + 1, &readable,
                   NULL, NULL, NULL) < 0) {
            if (errno == EINTR)
                continue;
            perror("select");
            return 1;
        }

        /* Existing clients first, then a new one */
        for (i = 0; i < MAX_CLIENTS; i++)
            if (clients[i].fd >= 0 &&
                FD_ISSET(clients[i].fd, &readable))
                read_client(&clients[i]);
        if (FD_ISSET(listener, &readable))
            accept_client(listener);
    }
}"""

@Composable
fun ExampleHttpServerScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Simple HTTP Server", onBack = onBack) {
        item {
            SectionCard(title = "What This Program Does") {
                BodyText("It listens on the TCP port that you give as a parameter and waits for HTTP requests. Every request gets the same answer: 404 Not Found.\n\nOne thread serves up to 64 clients at the same time, using select() to wait for all of them together.\n\nThe code was checked against the documentation, but it has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "http_server.c") {
                CodeBlock(HTTP_SERVER_SOURCE)
            }
        }
        item {
            SectionCard(title = "Compile, Run And Test") {
                CodeBlock(
                    """gcc -Wall -Wextra -o http_server http_server.c
./http_server 8080
# Listening on port 8080

# In another terminal:
curl -i http://127.0.0.1:8080/hello
# HTTP/1.1 404 Not Found
# Content-Type: text/plain
# Content-Length: 14
# Connection: close
#
# 404 Not Found"""
                )
                BodyText("Stop the server with Ctrl+C. Ports below 1024 normally need root, so use a higher one. You can also test it with the Simple HTTP Client example.")
            }
        }
        item {
            SectionCard(title = "How select() Works") {
                BodyText("Without select, recv() on one quiet client would block the program, and all other clients would have to wait.")
                CodeBlock(
                    """1. Put all sockets in an fd_set
2. select() sleeps until one is readable
3. FD_ISSET tells which ones are readable
4. Handle them, then start again at 1"""
                )
                BodyText("A listening socket is readable when a new client is waiting. A client socket is readable when data has arrived or the client has closed the connection.\n\nselect() overwrites the set with its answer, so the set must be rebuilt every time. The first parameter is the highest descriptor plus one, not the number of sockets.")
            }
        }
        item {
            SectionCard(title = "How The Rest Works") {
                BodyText("Collecting the request — TCP is a stream of bytes, so one request can arrive in several pieces. Each client has its own buffer, and the server answers only after the empty line that ends the headers.")
                BodyText("\nContent-Length: 14 — the exact size of the text after the headers. If you change the text, change this number too.")
                BodyText("\nConnection: close — tells the client that the server closes the connection after this answer.")
                BodyText("\nINADDR_ANY — accepts connections from other machines too. To allow only this machine, use INADDR_LOOPBACK.")
            }
        }
        item {
            SectionCard(title = "Limits") {
                BodyText("• select() works only with descriptors below FD_SETSIZE (1024). Larger servers use epoll.\n\n• There is no timeout. A client that connects and sends nothing keeps its place, and 64 of them block everyone else.\n\n• A request body, as in POST, is not read. The client may then see a connection reset.\n\n• IPv4 only and no HTTPS. This is a learning example, so do not expose it to the internet.")
            }
        }
    }
}
