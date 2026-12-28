package com.example.developmentapp.screens.rust

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.developmentapp.screens.BodyText
import com.example.developmentapp.screens.CodeBlock
import com.example.developmentapp.screens.SectionCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RustExampleHttpServerScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "Rust — Simple HTTP Server",
                        color      = Color(0xFF00FF41),
                        fontFamily = FontFamily.Monospace,
                        fontSize   = 16.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector        = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint               = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Black
    ) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding).padding(horizontal = 16.dp)) {
            item { Spacer(Modifier.height(16.dp)) }

            item {
                SectionCard(title = "What It Does") {
                    BodyText("The server listens on port 8080 and answers every GET request with the same message. Other methods get the error 405 Method Not Allowed. It uses only the standard library and one thread per connection.")
                    CodeBlock(
                        "cargo new http_server\n" +
                        "cd http_server\n" +
                        "# put the code in src/main.rs\n" +
                        "cargo run\n" +
                        "\n" +
                        "# in another terminal, or open it in a browser:\n" +
                        "curl -i http://127.0.0.1:8080/\n" +
                        "curl -i -X POST http://127.0.0.1:8080/      # 405"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "The Full Program") {
                    CodeBlock(
                        "use std::io::{self, ErrorKind, Read, Write};\n" +
                        "use std::net::{TcpListener, TcpStream};\n" +
                        "use std::thread;\n" +
                        "use std::time::Duration;\n" +
                        "\n" +
                        "const ADDRESS: &str = \"127.0.0.1:8080\";\n" +
                        "const MESSAGE: &str = \"Hello from the Rust server!\\n\";\n" +
                        "const MAX_HEAD: usize = 8 * 1024;\n" +
                        "\n" +
                        "/// Reads until the empty line that ends the request headers.\n" +
                        "fn read_head(stream: &mut TcpStream) -> io::Result<String> {\n" +
                        "    let mut head = Vec::new();\n" +
                        "    let mut buffer = [0u8; 1024];\n" +
                        "\n" +
                        "    while !head.windows(4).any(|w| w == b\"\\r\\n\\r\\n\") {\n" +
                        "        if head.len() > MAX_HEAD {\n" +
                        "            return Err(io::Error::new(\n" +
                        "                ErrorKind::InvalidData, \"request too large\"));\n" +
                        "        }\n" +
                        "        let n = stream.read(&mut buffer)?;\n" +
                        "        if n == 0 {\n" +
                        "            return Err(io::Error::new(\n" +
                        "                ErrorKind::UnexpectedEof, \"client closed early\"));\n" +
                        "        }\n" +
                        "        head.extend_from_slice(&buffer[..n]);\n" +
                        "    }\n" +
                        "    Ok(String::from_utf8_lossy(&head).into_owned())\n" +
                        "}\n" +
                        "\n" +
                        "fn handle_client(mut stream: TcpStream) -> io::Result<()> {\n" +
                        "    stream.set_read_timeout(Some(Duration::from_secs(5)))?;\n" +
                        "    stream.set_write_timeout(Some(Duration::from_secs(5)))?;\n" +
                        "\n" +
                        "    let head = read_head(&mut stream)?;\n" +
                        "    let request_line = head.lines().next().unwrap_or(\"\");\n" +
                        "    println!(\"{} -> {request_line}\", stream.peer_addr()?);\n" +
                        "\n" +
                        "    let method = request_line.split_whitespace().next().unwrap_or(\"\");\n" +
                        "    let (status, extra, body) = if method == \"GET\" {\n" +
                        "        (\"200 OK\", \"\", MESSAGE)\n" +
                        "    } else {\n" +
                        "        (\"405 Method Not Allowed\", \"Allow: GET\\r\\n\", \"Only GET\\n\")\n" +
                        "    };\n" +
                        "\n" +
                        "    let response = format!(\n" +
                        "        \"HTTP/1.1 {status}\\r\\n\\\n" +
                        "         Content-Type: text/plain; charset=utf-8\\r\\n\\\n" +
                        "         Content-Length: {}\\r\\n\\\n" +
                        "         {extra}\\\n" +
                        "         Connection: close\\r\\n\\\n" +
                        "         \\r\\n\\\n" +
                        "         {body}\",\n" +
                        "        body.len()\n" +
                        "    );\n" +
                        "    stream.write_all(response.as_bytes())\n" +
                        "}\n" +
                        "\n" +
                        "fn main() -> io::Result<()> {\n" +
                        "    let listener = TcpListener::bind(ADDRESS)?;\n" +
                        "    println!(\"Listening on http://{ADDRESS}\");\n" +
                        "\n" +
                        "    for connection in listener.incoming() {\n" +
                        "        match connection {\n" +
                        "            Ok(stream) => {\n" +
                        "                thread::spawn(move || {\n" +
                        "                    if let Err(e) = handle_client(stream) {\n" +
                        "                        eprintln!(\"client error: {e}\");\n" +
                        "                    }\n" +
                        "                });\n" +
                        "            }\n" +
                        "            Err(e) => eprintln!(\"accept failed: {e}\"),\n" +
                        "        }\n" +
                        "    }\n" +
                        "    Ok(())\n" +
                        "}"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Step by Step") {
                    BodyText("TcpListener::bind reserves the port. It fails if another program is already using it. 127.0.0.1 accepts connections only from this computer. 0.0.0.0 would accept them from the whole network.")
                    BodyText("incoming() waits for the next client and returns one TcpStream per connection. The loop never ends. Stop the server with Ctrl+C.")
                    BodyText("thread::spawn with move gives the stream to the new thread, so a slow client does not block the others. When handle_client returns, the stream is dropped, and dropping it closes the connection. No close call is needed.")
                    BodyText("read_head loops because TCP is a stream of bytes, not of messages. One read may return only half of the request. We are done when the empty line \\r\\n\\r\\n has arrived.")
                    BodyText("The request line looks like GET /path HTTP/1.1. The first word is the method. This server ignores the path, so every address gives the same message.")
                    BodyText("Content-Length is the length in BYTES. str::len() returns bytes, not characters, so it is correct for non-English text too.")
                    BodyText("An error with one client is printed and only ends that thread. The server continues.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Limits") {
                    BodyText("One thread per connection is fine for learning and for a few clients, but there is no upper limit here. Someone could open thousands of connections. A thread pool or async I/O solves this.")
                    BodyText("The timeout applies to each read, not to the whole request, so a client that sends one byte every few seconds can hold a thread for a long time.")
                    BodyText("No HTTPS, no keep-alive, and request bodies are not read.")
                    BodyText("For a real server use a framework such as axum or actix-web, which are built on async Rust.")
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
