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
fun RustExampleReadersWriterScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "Rust — Multiple Readers Single Writer",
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
                    BodyText("One writer thread posts messages to a queue. Three reader threads take messages from it and print them together with their ID. The queue is a cyclic buffer with 4 places, protected by a Mutex and two condition variables.")
                    CodeBlock(
                        "writer --> [ m5 | -- | m3 | m4 ] --> reader 1\n" +
                        "                 ^    ^          --> reader 2\n" +
                        "              tail    head       --> reader 3"
                    )
                    BodyText("Each message is handled by exactly ONE reader: whoever takes it first. This is a work queue. A section below shows how to give every message to all readers.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "The Cyclic Buffer") {
                    CodeBlock(
                        "use std::sync::{Arc, Condvar, Mutex};\n" +
                        "use std::thread;\n" +
                        "use std::time::Duration;\n" +
                        "\n" +
                        "struct State<T> {\n" +
                        "    slots: Vec<Option<T>>,\n" +
                        "    head: usize,    // next place to read\n" +
                        "    tail: usize,    // next place to write\n" +
                        "    count: usize,   // how many places are used\n" +
                        "    closed: bool,   // no more messages will come\n" +
                        "}\n" +
                        "\n" +
                        "struct CyclicBuffer<T> {\n" +
                        "    state: Mutex<State<T>>,\n" +
                        "    not_empty: Condvar,   // readers wait here\n" +
                        "    not_full: Condvar,    // the writer waits here\n" +
                        "}\n" +
                        "\n" +
                        "impl<T> CyclicBuffer<T> {\n" +
                        "    fn new(capacity: usize) -> Self {\n" +
                        "        assert!(capacity > 0, \"capacity must be positive\");\n" +
                        "        CyclicBuffer {\n" +
                        "            state: Mutex::new(State {\n" +
                        "                slots: (0..capacity).map(|_| None).collect(),\n" +
                        "                head: 0,\n" +
                        "                tail: 0,\n" +
                        "                count: 0,\n" +
                        "                closed: false,\n" +
                        "            }),\n" +
                        "            not_empty: Condvar::new(),\n" +
                        "            not_full: Condvar::new(),\n" +
                        "        }\n" +
                        "    }\n" +
                        "\n" +
                        "    /// Waits while the buffer is full.\n" +
                        "    /// Gives the item back if the buffer was closed.\n" +
                        "    fn push(&self, item: T) -> Result<(), T> {\n" +
                        "        let guard = self.state.lock().unwrap();\n" +
                        "        let mut s = self\n" +
                        "            .not_full\n" +
                        "            .wait_while(guard, |s| s.count == s.slots.len() && !s.closed)\n" +
                        "            .unwrap();\n" +
                        "        if s.closed {\n" +
                        "            return Err(item);\n" +
                        "        }\n" +
                        "        let tail = s.tail;\n" +
                        "        s.slots[tail] = Some(item);\n" +
                        "        s.tail = (tail + 1) % s.slots.len();   // wrap around\n" +
                        "        s.count += 1;\n" +
                        "        drop(s);                               // unlock first\n" +
                        "        self.not_empty.notify_one();\n" +
                        "        Ok(())\n" +
                        "    }\n" +
                        "\n" +
                        "    /// Waits while the buffer is empty.\n" +
                        "    /// Returns None when it is closed and nothing is left.\n" +
                        "    fn pop(&self) -> Option<T> {\n" +
                        "        let guard = self.state.lock().unwrap();\n" +
                        "        let mut s = self\n" +
                        "            .not_empty\n" +
                        "            .wait_while(guard, |s| s.count == 0 && !s.closed)\n" +
                        "            .unwrap();\n" +
                        "        if s.count == 0 {\n" +
                        "            return None;\n" +
                        "        }\n" +
                        "        let head = s.head;\n" +
                        "        let item = s.slots[head].take();\n" +
                        "        s.head = (head + 1) % s.slots.len();   // wrap around\n" +
                        "        s.count -= 1;\n" +
                        "        drop(s);\n" +
                        "        self.not_full.notify_one();\n" +
                        "        item\n" +
                        "    }\n" +
                        "\n" +
                        "    fn close(&self) {\n" +
                        "        self.state.lock().unwrap().closed = true;\n" +
                        "        self.not_empty.notify_all();\n" +
                        "        self.not_full.notify_all();\n" +
                        "    }\n" +
                        "}"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "The Threads") {
                    BodyText("This goes in the same file, below the buffer:")
                    CodeBlock(
                        "fn main() {\n" +
                        "    let buffer = Arc::new(CyclicBuffer::new(4));\n" +
                        "\n" +
                        "    let readers: Vec<_> = (1..=3u64)\n" +
                        "        .map(|id| {\n" +
                        "            let buffer = Arc::clone(&buffer);\n" +
                        "            thread::spawn(move || {\n" +
                        "                let mut handled = 0;\n" +
                        "                while let Some(message) = buffer.pop() {\n" +
                        "                    println!(\"[reader {id}] {message}\");\n" +
                        "                    handled += 1;\n" +
                        "                    // simulate work, each reader has its own speed\n" +
                        "                    thread::sleep(Duration::from_millis(40 * id));\n" +
                        "                }\n" +
                        "                println!(\"[reader {id}] done, {handled} messages\");\n" +
                        "            })\n" +
                        "        })\n" +
                        "        .collect();\n" +
                        "\n" +
                        "    let writer = {\n" +
                        "        let buffer = Arc::clone(&buffer);\n" +
                        "        thread::spawn(move || {\n" +
                        "            for n in 1..=12 {\n" +
                        "                println!(\"[writer]   posting message {n}\");\n" +
                        "                if buffer.push(format!(\"message {n}\")).is_err() {\n" +
                        "                    break;\n" +
                        "                }\n" +
                        "                thread::sleep(Duration::from_millis(10));\n" +
                        "            }\n" +
                        "            buffer.close();\n" +
                        "        })\n" +
                        "    };\n" +
                        "\n" +
                        "    writer.join().unwrap();\n" +
                        "    for reader in readers {\n" +
                        "        reader.join().unwrap();\n" +
                        "    }\n" +
                        "}"
                    )
                    BodyText("Example of the output. The order changes from run to run:")
                    CodeBlock(
                        "[writer]   posting message 1\n" +
                        "[reader 1] message 1\n" +
                        "[writer]   posting message 2\n" +
                        "[reader 3] message 2\n" +
                        "[writer]   posting message 3\n" +
                        "[reader 2] message 3\n" +
                        "...\n" +
                        "[reader 1] done, 6 messages"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Step by Step") {
                    BodyText("Cyclic: head and tail move forward, and % capacity takes them back to 0 at the end. The places are used again and again, so no memory is allocated for the queue while it runs. If head == tail the buffer is either empty or full, so count is needed to tell them apart.")
                    BodyText("Mutex: only one thread at a time can touch the state. In Rust the data is INSIDE the Mutex, so it is impossible to reach it without locking. The lock is released when the guard is dropped.")
                    BodyText("Condvar: a waiting thread sleeps and uses no CPU. wait_while releases the lock while it sleeps and takes it again before it checks the condition. It checks again after each wake-up, because a thread can wake up without a reason, or another reader may have taken the message first.")
                    BodyText("Two condition variables: readers wait for \"not empty\", the writer waits for \"not full\". When the buffer is full, the writer is slowed down to the speed of the readers.")
                    BodyText("close(): without it the readers would wait forever after the last message. They first finish the messages that are left, and then pop returns None. notify_all is needed here because every waiting thread must wake up.")
                    BodyText("Arc: shared ownership between the threads. The buffer is freed when the last thread drops its Arc.")
                    BodyText("The println! is outside the lock, so slow printing does not block the other threads.")
                    BodyText("unwrap() on the lock: a Mutex is \"poisoned\" if a thread panicked while holding it. Here we choose to panic as well.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "If Every Reader Must See Every Message") {
                    BodyText("Then a reader must not remove the message. Instead, each reader remembers its own position, and the writer counts how many messages it has written:")
                    CodeBlock(
                        "struct State<T> {\n" +
                        "    slots: Vec<Option<T>>,\n" +
                        "    written: u64,     // total number of messages so far\n" +
                        "    closed: bool,\n" +
                        "}\n" +
                        "\n" +
                        "// each reader has its own `next`, starting at 0\n" +
                        "fn read(&self, next: &mut u64) -> Option<T>      // T: Clone\n" +
                        "{\n" +
                        "    let guard = self.state.lock().unwrap();\n" +
                        "    let s = self\n" +
                        "        .not_empty\n" +
                        "        .wait_while(guard, |s| s.written == *next && !s.closed)\n" +
                        "        .unwrap();\n" +
                        "    if s.written == *next {\n" +
                        "        return None;                             // closed\n" +
                        "    }\n" +
                        "    let capacity = s.slots.len() as u64;\n" +
                        "    // too slow? skip messages that were overwritten\n" +
                        "    *next = (*next).max(s.written.saturating_sub(capacity));\n" +
                        "    let item = s.slots[(*next % capacity) as usize].clone();\n" +
                        "    *next += 1;\n" +
                        "    item\n" +
                        "}"
                    )
                    BodyText("The writer stores into slots[written % capacity], adds 1 to written and calls notify_all, because all readers want the message. In this version the writer never waits, and a slow reader loses old messages. If nothing may be lost, the writer must wait for the slowest reader.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "What About RwLock and Channels?") {
                    BodyText("RwLock allows many readers at the same time or one writer. It fits data that is mostly read, such as settings. It does not fit the queue above, because taking a message changes the queue, so every \"reader\" here is really a writer to the shared state.")
                    BodyText("std::sync::mpsc is the standard channel, and mpsc::sync_channel(4) has a limit like our buffer. But it is the opposite shape: many producers and a SINGLE consumer. For several consumers use the crate crossbeam-channel, or put the Receiver in an Arc<Mutex<...>>.")
                    BodyText("In a real program prefer such a tested channel. Writing the buffer yourself is a good way to understand how it works.")
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
