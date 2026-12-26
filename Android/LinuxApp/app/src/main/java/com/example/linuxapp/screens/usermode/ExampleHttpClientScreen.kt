package com.example.linuxapp.screens.usermode

import androidx.compose.runtime.Composable
import com.example.linuxapp.screens.kernel.BodyText
import com.example.linuxapp.screens.kernel.CodeBlock
import com.example.linuxapp.screens.kernel.ModuleExampleScaffold
import com.example.linuxapp.screens.kernel.SectionCard

private const val HTTP_CLIENT_SOURCE = """/* http_client.c - send one HTTP GET, print the answer */
#include <arpa/inet.h>
#include <errno.h>
#include <netinet/in.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/socket.h>
#include <unistd.h>

/* send() may accept only part of the data */
static int send_all(int fd, const char *data, size_t len)
{
    while (len > 0) {
        ssize_t n = send(fd, data, len, MSG_NOSIGNAL);

        if (n < 0) {
            if (errno == EINTR)
                continue;
            return -1;
        }
        data += n;
        len -= n;
    }
    return 0;
}

int main(int argc, char **argv)
{
    struct sockaddr_in addr = { .sin_family = AF_INET };
    char request[2048];
    char buf[4096];
    char *end;
    long port;
    int fd, len;

    if (argc != 4) {
        fprintf(stderr, "Usage: %s <ip> <port> <path>\n",
                argv[0]);
        return 1;
    }

    /* 1. Check the parameters */
    if (inet_pton(AF_INET, argv[1], &addr.sin_addr) != 1) {
        fprintf(stderr, "Not an IPv4 address: %s\n",
                argv[1]);
        return 1;
    }
    port = strtol(argv[2], &end, 10);
    if (end == argv[2] || *end || port < 1 || port > 65535) {
        fprintf(stderr, "Port must be 1 to 65535\n");
        return 1;
    }
    addr.sin_port = htons((unsigned short)port);
    if (argv[3][0] != '/' || strpbrk(argv[3], " \r\n")) {
        fprintf(stderr,
                "Path must start with / and have no spaces\n");
        return 1;
    }

    /* 2. Build the request */
    len = snprintf(request, sizeof(request),
                   "GET %s HTTP/1.1\r\n"
                   "Host: %s:%ld\r\n"
                   "User-Agent: simple-client\r\n"
                   "Connection: close\r\n"
                   "\r\n",
                   argv[3], argv[1], port);
    if (len < 0 || (size_t)len >= sizeof(request)) {
        fprintf(stderr, "Path is too long\n");
        return 1;
    }

    /* 3. Connect over TCP */
    fd = socket(AF_INET, SOCK_STREAM, 0);
    if (fd < 0) {
        perror("socket");
        return 1;
    }
    if (connect(fd, (struct sockaddr *)&addr,
                sizeof(addr)) < 0) {
        perror("connect");
        close(fd);
        return 1;
    }

    /* 4. Send the request */
    if (send_all(fd, request, (size_t)len) < 0) {
        perror("send");
        close(fd);
        return 1;
    }

    /* 5. Print until the server closes the connection */
    for (;;) {
        ssize_t n = recv(fd, buf, sizeof(buf), 0);

        if (n == 0)
            break;              /* end of the response */
        if (n < 0) {
            if (errno == EINTR)
                continue;
            perror("recv");
            close(fd);
            return 1;
        }
        fwrite(buf, 1, (size_t)n, stdout);
    }

    close(fd);
    return 0;
}"""

@Composable
fun ExampleHttpClientScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Simple HTTP Client", onBack = onBack) {
        item {
            SectionCard(title = "What This Program Does") {
                BodyText("It takes an IP address, a port number and a path. It connects over TCP, sends an HTTP GET request for that path, and prints everything the server returns, including the headers.\n\nThe code was checked against the documentation, but it has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "http_client.c") {
                CodeBlock(HTTP_CLIENT_SOURCE)
            }
        }
        item {
            SectionCard(title = "Compile, Run And Test") {
                BodyText("Start the Simple HTTP Server example on port 8080 first, or any other web server:")
                CodeBlock(
                    """gcc -Wall -Wextra -o http_client http_client.c

./http_client 127.0.0.1 8080 /hello
# HTTP/1.1 404 Not Found
# Content-Type: text/plain
# Content-Length: 14
# Connection: close
#
# 404 Not Found

# A server that returns real files:
python3 -m http.server 8000
# In another terminal:
./http_client 127.0.0.1 8000 /

# Nothing listens on this port:
./http_client 127.0.0.1 9999 /
# connect: Connection refused"""
                )
                BodyText("If the path contains ? or &, put it in quotes so that the shell does not interpret it: \"/search?q=linux&page=2\"")
            }
        }
        item {
            SectionCard(title = "What Is Sent") {
                CodeBlock(
                    """GET /hello HTTP/1.1
Host: 127.0.0.1:8080
User-Agent: simple-client
Connection: close
(empty line)"""
                )
                BodyText("Every line ends with \\r\\n, and the empty line ends the request. Without it, the server keeps waiting for more headers.\n\nHost is required in HTTP/1.1, because one IP address can serve many sites.")
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("inet_pton — converts the text 127.0.0.1 into the binary form that the kernel needs.")
                BodyText("\nhtons — puts the port number into network byte order.")
                BodyText("\nconnect — performs the TCP handshake. It returns when the connection is ready or has failed.")
                BodyText("\nrecv in a loop — one call returns whatever has arrived, not the whole answer. A result of 0 means that the server closed the connection.")
                BodyText("\nConnection: close — asks the server to close after the answer. Otherwise the server may keep the connection open, and the loop would wait.")
                BodyText("\nfwrite — the answer may contain zero bytes, for example in an image. printf(\"%s\") would stop at the first one.")
            }
        }
        item {
            SectionCard(title = "Limits") {
                BodyText("• No HTTPS. On port 443 the server expects TLS, which needs a library such as OpenSSL.\n\n• No host names. Use getaddrinfo() instead of inet_pton() to accept names and IPv6 addresses.\n\n• With a bare IP address in Host, a server with many sites may return its default page or an error.\n\n• The body is printed as received. Some servers send it in chunks, and then you also see the chunk sizes as hexadecimal numbers.\n\n• There is no timeout. For real programs, use libcurl.")
            }
        }
    }
}
