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
fun RustExampleHttpClientScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "Rust — Simple HTTP Client",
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
                    BodyText("The program connects to an HTTP server, sends a GET request and prints the text of the answer. It uses only the standard library, so you can see what HTTP really looks like: text sent over a TCP connection.")
                    CodeBlock(
                        "cargo new http_client\n" +
                        "cd http_client\n" +
                        "# put the code in src/main.rs\n" +
                        "\n" +
                        "cargo run                               # example.com\n" +
                        "cargo run -- localhost 8080 /           # our own server"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "The Full Program") {
                    CodeBlock(
                        "use std::env;\n" +
                        "use std::error::Error;\n" +
                        "use std::io::{self, Read, Write};\n" +
                        "use std::net::TcpStream;\n" +
                        "use std::time::Duration;\n" +
                        "\n" +
                        "const MAX_RESPONSE: u64 = 10 * 1024 * 1024; // 10 MB\n" +
                        "\n" +
                        "fn http_get(host: &str, port: u16, path: &str) -> io::Result<String> {\n" +
                        "    let mut stream = TcpStream::connect((host, port))?;\n" +
                        "    stream.set_read_timeout(Some(Duration::from_secs(10)))?;\n" +
                        "    stream.set_write_timeout(Some(Duration::from_secs(10)))?;\n" +
                        "\n" +
                        "    let request = format!(\n" +
                        "        \"GET {path} HTTP/1.0\\r\\n\\\n" +
                        "         Host: {host}:{port}\\r\\n\\\n" +
                        "         User-Agent: simple-rust-client\\r\\n\\\n" +
                        "         Accept: */*\\r\\n\\\n" +
                        "         Connection: close\\r\\n\\\n" +
                        "         \\r\\n\"\n" +
                        "    );\n" +
                        "    stream.write_all(request.as_bytes())?;\n" +
                        "\n" +
                        "    // The server closes the connection when it is done,\n" +
                        "    // so we read until the end.\n" +
                        "    let mut raw = Vec::new();\n" +
                        "    stream.take(MAX_RESPONSE).read_to_end(&mut raw)?;\n" +
                        "    Ok(String::from_utf8_lossy(&raw).into_owned())\n" +
                        "}\n" +
                        "\n" +
                        "fn main() -> Result<(), Box<dyn Error>> {\n" +
                        "    let mut args = env::args().skip(1);\n" +
                        "    let host = args.next().unwrap_or_else(|| \"example.com\".to_string());\n" +
                        "    let port: u16 = match args.next() {\n" +
                        "        Some(text) => text.parse()?,\n" +
                        "        None => 80,\n" +
                        "    };\n" +
                        "    let path = args.next().unwrap_or_else(|| \"/\".to_string());\n" +
                        "\n" +
                        "    let response = http_get(&host, port, &path)?;\n" +
                        "\n" +
                        "    // Headers and body are separated by an empty line.\n" +
                        "    let (head, body) = response\n" +
                        "        .split_once(\"\\r\\n\\r\\n\")\n" +
                        "        .ok_or(\"the answer is not valid HTTP\")?;\n" +
                        "\n" +
                        "    let status = head.lines().next().unwrap_or(\"\");\n" +
                        "    println!(\"Status: {status}\");\n" +
                        "    println!(\"--- body ---\");\n" +
                        "    println!(\"{body}\");\n" +
                        "    Ok(())\n" +
                        "}"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Step by Step") {
                    BodyText("TcpStream::connect((host, port)) looks up the name in DNS and opens a TCP connection. If the name has several addresses, it tries them one after another.")
                    BodyText("The timeouts stop the program from waiting forever if the server accepts the connection but never answers. They do not cover the connect itself.")
                    BodyText("The request is plain text. Every line ends with \\r\\n, and an empty line ends the headers. In a Rust string, a backslash at the end of a line joins it with the next one and skips the leading spaces.")
                    BodyText("write_all sends the complete request. A plain write may send only a part of it.")
                    BodyText("read_to_end reads until the server closes the connection. take(MAX_RESPONSE) limits how much we accept, so a bad server cannot fill the memory.")
                    BodyText("from_utf8_lossy converts bytes to text. Bytes that are not valid UTF-8 are replaced instead of causing an error.")
                    BodyText("The ? operator returns early with the error. main returns Result<(), Box<dyn Error>>, so different error types can all be passed up, and Rust prints the error and exits with a failure code.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Why HTTP/1.0?") {
                    BodyText("With HTTP/1.1 a server may send the body in pieces (\"chunked\"), and the client must decode the length written before each piece. A server must not do that when the request says HTTP/1.0, so this small client stays simple and correct.")
                    BodyText("The Host header is not required in 1.0, but servers that host many sites need it to know which one you want.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Limits") {
                    BodyText("No HTTPS: port 443 needs TLS, which is not in the Rust standard library.")
                    BodyText("No redirects: if the server answers 301 or 302, you see that answer and must request the new address yourself. Many sites answer HTTP only with a redirect to HTTPS.")
                    BodyText("No compressed or binary data: only text is printed in a useful way.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "The Practical Way: reqwest") {
                    BodyText("Real programs use a library. reqwest handles HTTPS, redirects, compression and chunked bodies. In Cargo.toml:")
                    CodeBlock(
                        "[dependencies]\n" +
                        "reqwest = { version = \"0.13\", features = [\"blocking\"] }"
                    )
                    CodeBlock(
                        "use std::error::Error;\n" +
                        "\n" +
                        "fn main() -> Result<(), Box<dyn Error>> {\n" +
                        "    let response = reqwest::blocking::get(\"https://www.rust-lang.org\")?\n" +
                        "        .error_for_status()?;      // 4xx and 5xx become errors\n" +
                        "    println!(\"Status: {}\", response.status());\n" +
                        "    println!(\"{}\", response.text()?);\n" +
                        "    Ok(())\n" +
                        "}"
                    )
                    BodyText("The blocking version is good for simple tools. Do not call it inside async code, where it panics. Use the normal async version of reqwest there.")
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
