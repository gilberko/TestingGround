package com.example.developmentapp.screens.ai

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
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
import androidx.compose.ui.unit.sp
import com.example.developmentapp.screens.BodyText
import com.example.developmentapp.screens.CodeBlock
import com.example.developmentapp.screens.SectionCard
import com.example.developmentapp.screens.SectionTabs

private val CODING_AGENT_TABS = listOf(
    "Overview",
    "Models",
    "Terms",
    "Files",
    "Multiple Agents",
    "Working Well"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CodingAgentsScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "Introduction To Coding Agents",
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
        SectionTabs(tabs = CODING_AGENT_TABS, modifier = Modifier.padding(innerPadding)) { tab ->
            when (CODING_AGENT_TABS[tab]) {
                "Overview" -> overviewItems()
                "Models" -> modelsItems()
                "Terms" -> termsItems()
                "Files" -> filesItems()
                "Multiple Agents" -> multipleAgentsItems()
                "Working Well" -> workingWellItems()
            }
        }
    }
}

private fun LazyListScope.overviewItems() {
    item {
        SectionCard(title = "What Is a Coding Agent?") {
            BodyText("A coding agent is an AI program that works on your software project by itself. You describe what you want. It reads the code, plans, changes files, runs commands and tests, and corrects its own errors.")
            CodeBlock(
                "Autocomplete   suggests the next line\n" +
                "Chat           answers questions, you copy the code\n" +
                "Agent          works until the task is done"
            )
            BodyText("You move from writing each line to describing the goal, checking the result and making the decisions.")
        }
    }
    item {
        SectionCard(title = "How Does It Work?") {
            BodyText("The agent repeats three steps until the work is finished: gather context, take action, verify the result.")
            CodeBlock(
                "You: \"The login test fails. Fix it.\"\n" +
                "\n" +
                "gather   runs the test, reads the error message\n" +
                "gather   finds the function, reads the file\n" +
                "act      changes two lines\n" +
                "verify   runs the test again: passes\n" +
                "verify   runs all tests: one other test fails\n" +
                "act      corrects that too\n" +
                "verify   all tests pass\n" +
                "answer   explains the problem and the change"
            )
            BodyText("The model cannot touch your computer. It only writes a request such as \"run this command\". The program around it, the harness, carries out the request, usually after a permission check, and returns the result.")
            BodyText("You can interrupt at any time and correct the direction.")
        }
    }
    item {
        SectionCard(title = "Well-Known Tools") {
            BodyText("In alphabetical order, as of December 2026:")
            CodeBlock(
                "Antigravity     Google      editor, terminal\n" +
                "Claude Code     Anthropic   terminal, app, editors\n" +
                "Codex           OpenAI      terminal, app, editors\n" +
                "GitHub Copilot  Microsoft   editors, GitHub\n" +
                "Grok Build      SpaceXSI    editor (was Cursor)\n" +
                "OpenCode        open source terminal"
            )
            BodyText("They are similar in their basic ideas, and most of the terms in this section apply to all of them. The examples use Claude Code. This market changes quickly, so compare the current versions before you decide.")
        }
    }
    item {
        SectionCard(title = "What Are They Good At?") {
            BodyText("Good: finding your way in unfamiliar code, fixing bugs that a test can show, writing tests, repetitive changes in many files, moving to a new library version, prototypes, scripts, documentation.")
            BodyText("More difficult: tasks without a clear goal, decisions that depend on knowledge nobody wrote down, visual design without a way to see the result, and subtle security or concurrency problems.")
        }
    }
}

private fun LazyListScope.modelsItems() {
    item {
        SectionCard(title = "The Model Is the Engine") {
            BodyText("The same agent can run with different models. A bigger model solves harder problems, and a smaller one is faster and cheaper. Usually you can switch in the middle of the work (/model in Claude Code).")
        }
    }
    item {
        SectionCard(title = "The Claude Models") {
            CodeBlock(
                "Model       Role                    Input  Output\n" +
                "Fable 5.2   hardest reasoning,      \$8     \$40\n" +
                "            very long tasks\n" +
                "Opus 5.6    long coding work,       \$4     \$20\n" +
                "            knowledge work\n" +
                "Sonnet 5.6  speed and intelligence  \$2     \$10\n" +
                "Haiku 5.5   many simple tasks       \$0.10  \$0.50\n" +
                "                                    (from)"
            )
            BodyText("Prices are in US dollars per million tokens through the API, in December 2026. All four have a context window of 1 million tokens. With a monthly subscription you do not pay per token, but there are usage limits.")
            BodyText("Opus is a typical choice for coding: it can work for a long time on a task with many steps. Anthropic recommends starting with Opus for most work, and using Fable when that is not enough.")
            BodyText("The number is the version. A newer small model can be better than an older big one.")
        }
    }
    item {
        SectionCard(title = "Models from Other Companies") {
            BodyText("OpenAI: GPT-6.3 Astra is the main model. Sol is the balanced one, Terra is fast and efficient, and Luna is for very large numbers of simple requests.")
            BodyText("Google: Gemini 4 Carbon for the hardest reasoning, Gemini 4 Neon for fast work at a high level, and Gemini Helium for speed and large volumes.")
            BodyText("SpaceXSI: Grok 4.7.")
            BodyText("Open weights: for example Qwen, DeepSeek and Mistral. You can run smaller ones on your own computer, which keeps the code private.")
            BodyText("As of December 2026. Expect these names to be out of date soon. The pattern stays: a large, a middle and a small model.")
        }
    }
    item {
        SectionCard(title = "How to Choose") {
            BodyText("Start with the recommended model, and change it only for a reason.")
            BodyText("Hard bug, large change or design question: a big model.")
            BodyText("Simple edits, searching, sorting: a small and fast one.")
            BodyText("Many tools also have a setting for effort: how much the model thinks before it acts. More effort helps with hard problems, but costs time and tokens.")
            BodyText("Benchmarks give only a rough idea. Try the models on your own tasks. The price per token can also mislead, because a better model may need fewer attempts.")
        }
    }
}

private fun LazyListScope.termsItems() {
    item {
        SectionCard(title = "Token") {
            BodyText("A token is the small piece of text that a model reads and writes: a short word, a part of a word, or a sign. Everything is counted in tokens: the limits, the speed and the price.")
            CodeBlock(
                "\"The parser is unbelievable!\"\n" +
                " The | parser | is | un | believ | able | !\n" +
                " (an example, every model splits differently)"
            )
            BodyText("How many words is that? It depends on the model. For the current Claude models, 1 million tokens is about 555,000 English words. Code and languages other than English usually need more tokens.")
            BodyText("An example of the cost with Opus 5.6:")
            CodeBlock(
                "Input    50,000 x  \$4 / 1,000,000 =  \$0.20\n" +
                "Output    2,000 x \$20 / 1,000,000 =  \$0.04\n" +
                "                            total    \$0.24"
            )
            BodyText("In each step the model reads the whole conversation again, so long sessions cost more. Caching reduces this a lot, because text that was already read is much cheaper.")
        }
    }
    item {
        SectionCard(title = "Context and Context Window") {
            BodyText("The context is everything the model can see at this moment: the instructions, your messages, the files it read, and the output of commands. What is not in the context does not exist for the model.")
            BodyText("The context window is the maximum size, for example 1 million tokens. Think of it as a desk: only what lies on the desk can be used.")
            BodyText("A full desk is also a problem. Too much irrelevant text makes the answers worse and more expensive.")
            BodyText("Compaction: when the window is nearly full, the agent replaces the old conversation with a summary. Details can get lost, so important rules belong in a file and not only in the chat.")
            CodeBlock(
                "/context    shows what uses the space\n" +
                "/compact    summarizes the conversation now\n" +
                "/clear      starts again with an empty context"
            )
        }
    }
    item {
        SectionCard(title = "Session") {
            BodyText("A session is one conversation with the agent, from the start until you end it, with everything that happened in it. It is saved, and you can continue later:")
            CodeBlock(
                "claude               start a new session\n" +
                "claude --continue    go on with the last one\n" +
                "claude --resume      choose from a list"
            )
            BodyText("A new session starts with an empty context. The agent does not remember the last one, except for what is written in files such as CLAUDE.md and in its memory notes.")
            BodyText("Good habit: one task, one session.")
        }
    }
    item {
        SectionCard(title = "Harness") {
            BodyText("The harness is the program around the model. The model only produces text. The harness does everything else:")
            BodyText("It gives the model its tools and carries out its requests.")
            BodyText("It decides what goes into the context, and compacts it.")
            BodyText("It asks you for permission.")
            BodyText("It saves the session, and runs subagents and hooks.")
            BodyText("Claude Code is a harness, and Opus is a model. With the same model, a better harness can give clearly better results.")
        }
    }
    item {
        SectionCard(title = "Tools and MCP") {
            BodyText("A tool is an action that the model can request: read a file, edit a file, run a command, search the web.")
            BodyText("MCP (Model Context Protocol) is an open standard for adding more tools. An MCP server connects one system, such as a database, a ticket system or a browser, and every agent that supports MCP can use it. It is often compared to USB-C: one plug for many devices.")
            CodeBlock(
                "agent  <-- MCP -->  MCP server  <-->  GitHub\n" +
                "                    MCP server  <-->  database\n" +
                "                    MCP server  <-->  calendar"
            )
            BodyText("Anthropic published it in November 2024. Today it belongs to the Agentic AI Foundation, a part of the Linux Foundation, and many companies support it.")
            BodyText("An MCP server runs with real access to your data. Install only those you trust. More in \"MCP and Hooks\" in this section.")
        }
    }
    item {
        SectionCard(title = "Skill") {
            BodyText("A skill is a folder with instructions for one kind of task: how we make a release, how we review code, how to fill in a PDF. The main file is SKILL.md, and scripts and examples can be next to it.")
            BodyText("The important idea is that it is loaded only when needed. At the beginning the agent sees just the name and a short description of each skill. When a task fits, it reads the full instructions. So you can have many skills without filling the context.")
            BodyText("You can also start one yourself by typing its name, for example /release.")
        }
    }
    item {
        SectionCard(title = "Permissions, Plan Mode and Hooks") {
            BodyText("Permissions: which actions the agent may do alone, and for which it must ask. For example, reading is allowed, but running commands needs your approval.")
            BodyText("Plan mode: the agent may look at everything, but does not change your files. It writes a plan, you correct or approve it, and only then the work starts. Very useful for larger tasks.")
            BodyText("Hooks: your own commands that the harness runs at fixed moments, for example the code formatter after every edit. An instruction in a file is a request that the model may forget. A hook always runs. More in \"MCP and Hooks\" in this section.")
        }
    }
    item {
        SectionCard(title = "How It Fits Together") {
            CodeBlock(
                "+---------------- harness ----------------+\n" +
                "| session                                 |\n" +
                "| +--------- context (tokens) ----------+ |\n" +
                "| | system instructions                 | |\n" +
                "| | CLAUDE.md                           | |\n" +
                "| | skill names, full text when used    | |\n" +
                "| | your messages, files, results       | |\n" +
                "| +-----------------+-------------------+ |\n" +
                "|                   |                     |\n" +
                "|                 model                   |\n" +
                "|                   |                     |\n" +
                "|     tools, MCP servers, subagents       |\n" +
                "+-----------------------------------------+"
            )
            BodyText("What do I use for what?")
            CodeBlock(
                "CLAUDE.md   facts and rules, always needed\n" +
                "Skill       a procedure, needed sometimes\n" +
                "MCP         access to another system\n" +
                "Hook        must happen every time\n" +
                "Subagent    a side task with its own context"
            )
        }
    }
}

private fun LazyListScope.filesItems() {
    item {
        SectionCard(title = "Why Markdown Files?") {
            BodyText("Markdown (.md) is plain text with a few simple signs: # for a heading, - for a list, ** for bold, and three backticks for code. It is easy to read for people and for models, works in every editor, and can be kept in git like code.")
            BodyText("That is why agents use it for almost everything: instructions, skills, plans and notes.")
            CodeBlock(
                "# Heading\n" +
                "Some **important** text.\n" +
                "\n" +
                "- first point\n" +
                "- second point"
            )
        }
    }
    item {
        SectionCard(title = "CLAUDE.md and AGENTS.md") {
            BodyText("The file with the project's instructions. It is read at the start of every session. Claude Code uses CLAUDE.md. AGENTS.md is a common format that many other agents read, and Claude Code can use it as well.")
            CodeBlock(
                "# Shop App\n" +
                "\n" +
                "## Commands\n" +
                "- Build: ./gradlew assembleDebug\n" +
                "- Tests: ./gradlew test (after every change)\n" +
                "\n" +
                "## Rules\n" +
                "- Kotlin and Compose only, no XML layouts.\n" +
                "- Prices are stored in cents, as Long.\n" +
                "- Never edit files in generated/.\n" +
                "\n" +
                "## Structure\n" +
                "- app/       user interface\n" +
                "- data/      database and network"
            )
            BodyText("Write what the agent cannot guess from the code. Keep it short (under about 200 lines), because it uses context in every session. Outdated instructions do harm, so remove them.")
            CodeBlock(
                "./CLAUDE.md            the project, in git\n" +
                "~/.claude/CLAUDE.md    you, all projects\n" +
                "./CLAUDE.local.md      only you, not in git"
            )
        }
    }
    item {
        SectionCard(title = "A Skill: SKILL.md") {
            BodyText("Saved as .claude/skills/release/SKILL.md in the project, or in ~/.claude/skills/ for all your projects:")
            CodeBlock(
                "---\n" +
                "name: release\n" +
                "description: Build and check a release of the app.\n" +
                "  Use when the user asks for a release or an APK.\n" +
                "---\n" +
                "\n" +
                "1. Increase versionCode and versionName.\n" +
                "2. Run all tests. Stop if one fails.\n" +
                "3. Build with ./gradlew assembleRelease.\n" +
                "4. Verify the signature with apksigner.\n" +
                "5. Report the version and the path of the APK."
            )
            BodyText("The part between the --- lines is the header. The description matters most, because the agent uses it to decide when the skill fits.")
        }
    }
    item {
        SectionCard(title = "A Subagent") {
            BodyText("Saved as .claude/agents/reviewer.md:")
            CodeBlock(
                "---\n" +
                "name: reviewer\n" +
                "description: Reviews code changes for bugs.\n" +
                "tools: Read, Grep, Glob\n" +
                "model: sonnet\n" +
                "---\n" +
                "\n" +
                "You review code. Look for real bugs, missing error\n" +
                "handling and missing tests. Do not comment on style.\n" +
                "Give the file and line for every problem you find."
            )
            BodyText("This one can read, but not change anything, because it has no tool for editing.")
        }
    }
    item {
        SectionCard(title = "Connecting an MCP Server") {
            BodyText("On the command line:")
            CodeBlock(
                "# a server on the internet\n" +
                "claude mcp add --transport http notion \\\n" +
                "    https://mcp.notion.com/mcp\n" +
                "\n" +
                "# a program on your own computer\n" +
                "claude mcp add --transport stdio mytool \\\n" +
                "    -- npx -y my-server"
            )
            BodyText("Or in the file .mcp.json in the project, so that the whole team has it:")
            CodeBlock(
                "{\n" +
                "  \"mcpServers\": {\n" +
                "    \"shared-server\": {\n" +
                "      \"type\": \"http\",\n" +
                "      \"url\": \"https://example.com/mcp\"\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
            BodyText("Do not write passwords or keys into this file if it is in git.")
        }
    }
}

private fun LazyListScope.multipleAgentsItems() {
    item {
        SectionCard(title = "Why More Than One?") {
            BodyText("Separate context: a subagent reads 50 files and returns half a page. The main conversation stays clean.")
            BodyText("Parallel work: independent tasks run at the same time.")
            BodyText("A second opinion: an agent that did not write the code finds errors more easily, because it does not share the assumptions of the writer.")
        }
    }
    item {
        SectionCard(title = "Way 1: Subagents") {
            BodyText("The main agent starts helpers, gives each one a task, and receives a short result. You only talk to the main agent.")
            CodeBlock(
                "              main agent\n" +
                "            /     |      \\\n" +
                "     explore    explore    review\n" +
                "     database   network    the change\n" +
                "            \\     |      /\n" +
                "              main agent: combines the results"
            )
            BodyText("A normal subagent starts with an empty context and does not know your conversation. The task must therefore contain everything it needs: the goal, the files, the limits and the form of the answer.")
            BodyText("You can simply ask: \"Use three subagents to look at the login, the payment and the search code, and give me a summary of each.\"")
        }
    }
    item {
        SectionCard(title = "Way 2: Several Sessions with Worktrees") {
            BodyText("You run two or more sessions yourself, each on its own task. If they work in the same folder, they overwrite each other's files. A git worktree gives each one its own folder and branch, while the history is shared:")
            CodeBlock(
                "git worktree add ../shop-login  -b login-fix\n" +
                "git worktree add ../shop-search -b search-page\n" +
                "\n" +
                "# terminal 1\n" +
                "cd ../shop-login  && claude\n" +
                "\n" +
                "# terminal 2\n" +
                "cd ../shop-search && claude\n" +
                "\n" +
                "# later: merge both branches, then clean up\n" +
                "git worktree remove ../shop-login"
            )
            BodyText("Here you are the coordinator: you give out the tasks, check the results and merge them. Two or three sessions are usually as many as one person can follow well.")
        }
    }
    item {
        SectionCard(title = "Way 3: Agent Teams and the Cloud") {
            BodyText("Agent teams: one session leads, and the others are team members with a common task list who can write to each other directly. In Claude Code this is still experimental and switched off by default.")
            BodyText("Cloud agents: the task runs on a server, and you get a branch or a pull request when it is done. Your computer can be off. Several of the tools offer this.")
            CodeBlock(
                "Way           Who coordinates  They talk to\n" +
                "Subagents     the main agent   the main agent\n" +
                "Own sessions  you              you\n" +
                "Agent team    the lead agent   each other"
            )
        }
    }
    item {
        SectionCard(title = "Useful Patterns") {
            BodyText("Research, then write: several agents read and report, and ONE agent changes the code. A safe way to begin.")
            BodyText("Writer and reviewer: one writes, another with a fresh context reviews, and the first one corrects.")
            BodyText("Split by module: one does the server, one the app, one the tests. First fix the interface between them.")
            BodyText("Competing ideas: two agents look for the cause of the same bug with different theories.")
        }
    }
    item {
        SectionCard(title = "Costs and Common Mistakes") {
            BodyText("More tokens: each agent has its own context and reads its own files. Three agents can easily cost three times as much or more.")
            BodyText("Two agents change the same file: work gets lost or conflicts appear. Give each file one owner.")
            BodyText("The task is too vague: \"improve the app\" gives results that do not fit together.")
            BodyText("Nobody checks the whole: each part works, but not together. At the end run the full build and all the tests.")
            BodyText("When is one agent better? When the steps depend on each other, when everything is in a few files, or when the task is small. Begin with one, and add more when you see a real reason.")
        }
    }
}

private fun LazyListScope.workingWellItems() {
    item {
        SectionCard(title = "How to Give a Good Task") {
            CodeBlock(
                "Weak:    \"Fix the date bug.\"\n" +
                "\n" +
                "Better:  \"In the invoice list, dates are one day early\n" +
                "          for users in the USA. I think it is the time\n" +
                "          zone in DateFormatter.kt. Write a test that\n" +
                "          shows the bug first, then fix it. Do not\n" +
                "          change the database format.\""
            )
            BodyText("Say what the goal is, where to look, what must not change, and how to know that it is finished.")
        }
    }
    item {
        SectionCard(title = "Habits That Help") {
            BodyText("1. Give it a way to check its work: tests, a build command, an example of the expected output. This makes the biggest difference.")
            BodyText("2. For larger tasks, ask for a plan first and read it.")
            BodyText("3. Work in small steps, and commit after each one that works. Then you can always go back.")
            BodyText("4. Correct early. If the direction is wrong, stop it.")
            BodyText("5. After two failed corrections, start a new session with a better description. The old context is full of wrong attempts.")
            BodyText("6. If you explain the same thing twice, put it into CLAUDE.md or a skill.")
        }
    }
    item {
        SectionCard(title = "You Are Still the Engineer") {
            BodyText("Read the changes before you accept them. Code can look right, and even pass the tests, and still be wrong.")
            BodyText("Watch for: tests that were weakened to make them pass, errors that are hidden instead of fixed, functions or packages that do not exist, and more changes than you asked for.")
            BodyText("If you do not understand a piece of code, ask the agent to explain it before you use it. You will have to maintain it.")
        }
    }
    item {
        SectionCard(title = "Safety") {
            BodyText("Do not give the agent passwords, production keys or a production database.")
            BodyText("Be careful with modes that skip all permission questions. Use them only in a container or virtual machine without important data.")
            BodyText("Text from outside, such as web pages, issues or unknown repositories, can contain instructions meant to trick the agent (prompt injection).")
            BodyText("Check new dependencies before you install them.")
            BodyText("Follow the rules of your company about which code may be sent to an AI service.")
        }
    }
}
