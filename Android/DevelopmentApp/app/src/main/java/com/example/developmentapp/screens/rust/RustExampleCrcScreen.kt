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
fun RustExampleCrcScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "Rust — CRC Calculation",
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
                    BodyText("The program reads a file, calculates its CRC-32 and prints the result in hexadecimal and in Base64. It uses only the standard library.")
                    BodyText("A CRC (Cyclic Redundancy Check) is a short number calculated from all the bytes. If the data is changed by accident, the number is almost certainly different. This variant is the common CRC-32 used by ZIP, gzip, PNG and Ethernet.")
                    CodeBlock(
                        "cargo new file_crc\n" +
                        "cd file_crc\n" +
                        "# put the code in src/main.rs\n" +
                        "cargo run -- Cargo.toml\n" +
                        "cargo test"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "The Full Program") {
                    CodeBlock(
                        "use std::env;\n" +
                        "use std::fs::File;\n" +
                        "use std::io::{self, ErrorKind, Read};\n" +
                        "use std::process::ExitCode;\n" +
                        "\n" +
                        "/// Builds the lookup table at compile time.\n" +
                        "const fn make_table() -> [u32; 256] {\n" +
                        "    let mut table = [0u32; 256];\n" +
                        "    let mut i = 0;\n" +
                        "    while i < 256 {\n" +
                        "        let mut value = i as u32;\n" +
                        "        let mut bit = 0;\n" +
                        "        while bit < 8 {\n" +
                        "            value = if value & 1 != 0 {\n" +
                        "                (value >> 1) ^ 0xEDB8_8320\n" +
                        "            } else {\n" +
                        "                value >> 1\n" +
                        "            };\n" +
                        "            bit += 1;\n" +
                        "        }\n" +
                        "        table[i] = value;\n" +
                        "        i += 1;\n" +
                        "    }\n" +
                        "    table\n" +
                        "}\n" +
                        "\n" +
                        "static TABLE: [u32; 256] = make_table();\n" +
                        "\n" +
                        "/// Reads everything from the reader and returns its CRC-32.\n" +
                        "fn crc32<R: Read>(mut reader: R) -> io::Result<u32> {\n" +
                        "    let mut buffer = vec![0u8; 64 * 1024];\n" +
                        "    let mut crc = 0xFFFF_FFFFu32;\n" +
                        "    loop {\n" +
                        "        let n = match reader.read(&mut buffer) {\n" +
                        "            Ok(0) => break,                      // end of file\n" +
                        "            Ok(n) => n,\n" +
                        "            Err(e) if e.kind() == ErrorKind::Interrupted => continue,\n" +
                        "            Err(e) => return Err(e),\n" +
                        "        };\n" +
                        "        for &byte in &buffer[..n] {\n" +
                        "            let index = ((crc ^ u32::from(byte)) & 0xFF) as usize;\n" +
                        "            crc = (crc >> 8) ^ TABLE[index];\n" +
                        "        }\n" +
                        "    }\n" +
                        "    Ok(!crc)                                     // flip all bits\n" +
                        "}\n" +
                        "\n" +
                        "/// Standard Base64 with '=' padding.\n" +
                        "fn base64(data: &[u8]) -> String {\n" +
                        "    const ALPHABET: &[u8; 64] =\n" +
                        "        b\"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/\";\n" +
                        "    let mut out = String::new();\n" +
                        "    for chunk in data.chunks(3) {\n" +
                        "        let b0 = u32::from(chunk[0]);\n" +
                        "        let b1 = u32::from(*chunk.get(1).unwrap_or(&0));\n" +
                        "        let b2 = u32::from(*chunk.get(2).unwrap_or(&0));\n" +
                        "        let bits = (b0 << 16) | (b1 << 8) | b2;  // 24 bits\n" +
                        "        for i in 0..4 {\n" +
                        "            if i <= chunk.len() {\n" +
                        "                let index = (bits >> (18 - 6 * i)) & 0x3F;\n" +
                        "                out.push(ALPHABET[index as usize] as char);\n" +
                        "            } else {\n" +
                        "                out.push('=');\n" +
                        "            }\n" +
                        "        }\n" +
                        "    }\n" +
                        "    out\n" +
                        "}\n" +
                        "\n" +
                        "fn main() -> ExitCode {\n" +
                        "    let Some(path) = env::args_os().nth(1) else {\n" +
                        "        eprintln!(\"usage: file_crc <file>\");\n" +
                        "        return ExitCode::from(2);\n" +
                        "    };\n" +
                        "    match File::open(&path).and_then(crc32) {\n" +
                        "        Ok(crc) => {\n" +
                        "            println!(\"CRC-32 (hex):    {crc:08X}\");\n" +
                        "            println!(\"CRC-32 (Base64): {}\", base64(&crc.to_be_bytes()));\n" +
                        "            ExitCode::SUCCESS\n" +
                        "        }\n" +
                        "        Err(e) => {\n" +
                        "            eprintln!(\"{}: {e}\", path.to_string_lossy());\n" +
                        "            ExitCode::FAILURE\n" +
                        "        }\n" +
                        "    }\n" +
                        "}\n" +
                        "\n" +
                        "#[cfg(test)]\n" +
                        "mod tests {\n" +
                        "    use super::*;\n" +
                        "\n" +
                        "    #[test]\n" +
                        "    fn known_values() {\n" +
                        "        let crc = crc32(&b\"123456789\"[..]).unwrap();\n" +
                        "        assert_eq!(crc, 0xCBF4_3926);\n" +
                        "        assert_eq!(base64(&crc.to_be_bytes()), \"y/Q5Jg==\");\n" +
                        "        assert_eq!(crc32(&b\"\"[..]).unwrap(), 0);\n" +
                        "        assert_eq!(base64(b\"foo\"), \"Zm9v\");\n" +
                        "        assert_eq!(base64(b\"fo\"), \"Zm8=\");\n" +
                        "        assert_eq!(base64(b\"f\"), \"Zg==\");\n" +
                        "    }\n" +
                        "}"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Expected Result") {
                    BodyText("For a file that contains exactly the 9 characters 123456789, without a line break at the end:")
                    CodeBlock(
                        "CRC-32 (hex):    CBF43926\n" +
                        "CRC-32 (Base64): y/Q5Jg=="
                    )
                    BodyText("This is the official check value for CRC-32, so it is a good test. If your result differs, the editor probably added a new line at the end of the file.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Step by Step: the CRC") {
                    BodyText("The file is read in pieces of 64 KB, so a file of many gigabytes needs only a small amount of memory. read may return less than the full buffer, so only buffer[..n] is used.")
                    BodyText("Mathematically a CRC is the remainder of a division: the file is treated as one very long binary number and divided by a fixed value (the polynomial) using XOR instead of subtraction. 0xEDB88320 is that polynomial with its bits in reverse order.")
                    BodyText("The simple method handles one bit at a time. The table holds the result for all 256 possible bytes, so we handle one byte at a time. make_table is a const fn, so the compiler calculates the table and it is stored in the program.")
                    BodyText("The CRC starts with all bits set and is flipped at the end. This is part of the CRC-32 definition. Without it, extra zero bytes at the start of a file would not be noticed.")
                    BodyText("crc32 accepts anything that implements Read, so the tests can pass a byte slice instead of a file.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Step by Step: Base64") {
                    BodyText("Base64 writes any bytes as printable text. It takes 3 bytes (24 bits) and splits them into 4 groups of 6 bits. Each group is a number from 0 to 63, which selects a character.")
                    BodyText("A CRC-32 has 4 bytes: one full group of 3, and 1 byte left over. That is why the result always has 8 characters and ends with ==.")
                    BodyText("We encode the 4 raw bytes, not the hexadecimal text. The order of the bytes matters: to_be_bytes puts the highest byte first, the same order as the printed hex. A program that uses little-endian order would print a different Base64 text for the same CRC.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "The Same with Crates") {
                    BodyText("crc32fast uses special CPU instructions where possible and is much faster on large files. In Cargo.toml:")
                    CodeBlock(
                        "[dependencies]\n" +
                        "base64 = \"0.23\"\n" +
                        "crc32fast = \"1.5\""
                    )
                    CodeBlock(
                        "use base64::{engine::general_purpose::STANDARD, Engine as _};\n" +
                        "use std::{env, fs::File, io::Read};\n" +
                        "\n" +
                        "fn main() -> Result<(), Box<dyn std::error::Error>> {\n" +
                        "    let path = env::args_os().nth(1).ok_or(\"usage: file_crc <file>\")?;\n" +
                        "    let mut file = File::open(path)?;\n" +
                        "    let mut hasher = crc32fast::Hasher::new();\n" +
                        "    let mut buffer = vec![0u8; 64 * 1024];\n" +
                        "    loop {\n" +
                        "        let n = file.read(&mut buffer)?;\n" +
                        "        if n == 0 { break; }\n" +
                        "        hasher.update(&buffer[..n]);\n" +
                        "    }\n" +
                        "    let crc = hasher.finalize();\n" +
                        "    println!(\"{}\", STANDARD.encode(crc.to_be_bytes()));\n" +
                        "    Ok(())\n" +
                        "}"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "A CRC Is Not Security") {
                    BodyText("A CRC finds accidental errors: a bad disk, a broken download, noise on a line. It does not protect against a person. It is easy to change a file on purpose and keep the same CRC.")
                    BodyText("To detect deliberate changes use a cryptographic hash such as SHA-256, compared with a value from a source you trust. Base64 is not encryption either, because anyone can decode it.")
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
