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

private val MCP_HOOKS_TABS = listOf(
    "MCP",
    "Local and Remote",
    "Define MCP",
    "Protocol",
    "Hooks",
    "Hook Examples",
    "Other Agents"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun McpHooksScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "MCP and Hooks",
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
        SectionTabs(tabs = MCP_HOOKS_TABS, modifier = Modifier.padding(innerPadding)) { tab ->
            when (MCP_HOOKS_TABS[tab]) {
                "MCP" -> mcpItems()
                "Local and Remote" -> localAndRemoteItems()
                "Define MCP" -> defineMCPItems()
                "Protocol" -> protocolItems()
                "Hooks" -> hooksItems()
                "Hook Examples" -> hookExamplesItems()
                "Other Agents" -> otherAgentsItems()
            }
        }
    }
}

private fun LazyListScope.mcpItems() {
    item {
        SectionCard(title = "What Is MCP?") {
            BodyText("MCP (Model Context Protocol) is an open standard that connects AI applications to other systems: a database, GitHub, a calendar, a browser. It defines how a program offers its functions and data, and how an agent finds and uses them.")
            BodyText("Without a standard, every agent needs its own connection to every system. With MCP you write one server, and every agent that supports MCP can use it.")
            CodeBlock(
                "Without MCP     4 agents x 10 systems = 40 connections\n" +
                "With MCP        4 agents + 10 servers = 14 parts"
            )
        }
    }
    item {
        SectionCard(title = "Host, Client and Server") {
            CodeBlock(
                "+------------ host: Claude Code ------------+\n" +
                "|                                           |\n" +
                "|  model    client 1        client 2        |\n" +
                "+--------------|---------------|------------+\n" +
                "               | stdin/stdout  | HTTPS\n" +
                "               v               v\n" +
                "         local server     remote server\n" +
                "         (a program)      (a web service)\n" +
                "               |               |\n" +
                "           SQLite file      GitHub"
            )
            BodyText("Host: the application you use, such as Claude Code, Codex or an editor.")
            BodyText("Client: the part inside the host that talks to one server. There is one client for each server.")
            BodyText("Server: a program that offers functions and data. It does not need to contain any AI. Often it is a thin layer over an existing API.")
        }
    }
    item {
        SectionCard(title = "What Does a Server Offer?") {
            BodyText("Tools: functions that the model can call, such as search_issues or run_query. This is the most used part.")
            BodyText("Resources: data that can be read, such as a file or a database schema. Each one has a URI.")
            BodyText("Prompts: ready-made templates that the user can choose, often shown as slash commands.")
            BodyText("A tool has a name, a description and a JSON Schema for its arguments. The model decides from the description when to use the tool, so a good description matters as much as good code.")
        }
    }
    item {
        SectionCard(title = "One Tool Call from Start to End") {
            CodeBlock(
                "You      \"Is it raining in Seattle?\"\n" +
                "Host  -> model    question + list of tools\n" +
                "Model -> host     \"call get_weather, Seattle\"\n" +
                "Host              checks permissions and hooks\n" +
                "Host  -> server   tools/call get_weather\n" +
                "Server            asks the weather service\n" +
                "Server -> host    \"14 degrees, light rain\"\n" +
                "Host  -> model    the result\n" +
                "Model -> you      \"Yes, light rain, 14 degrees.\""
            )
            BodyText("The model never talks to the server. It only writes a request. The host checks it, sends it, and puts the answer into the context.")
        }
    }
    item {
        SectionCard(title = "Safety") {
            BodyText("A local server is a program that runs with your user rights. A remote server receives the data that the agent sends to it. Use only servers you trust.")
            BodyText("The result of a tool is text that the model reads. It can contain instructions meant to trick the agent (prompt injection), for example inside an issue or a web page.")
            BodyText("Give the server only the rights it needs, for example a read-only database user.")
            BodyText("Do not write keys into a file that is in git. Use environment variables or OAuth.")
            BodyText("Tool descriptions and results use context. Turn off servers you do not need.")
        }
    }
}

private fun LazyListScope.localAndRemoteItems() {
    item {
        SectionCard(title = "Local Server (stdio)") {
            BodyText("The agent starts the server as a child process on your computer. Messages go to its standard input, and answers come back on its standard output. No network port is needed.")
            CodeBlock(
                "agent --- starts ---> node my-server.js\n" +
                "agent --- stdin ----> request\n" +
                "agent <-- stdout ---- response\n" +
                "agent <-- stderr ---- log text (not protocol)"
            )
            BodyText("Good for: local files, a local database, a browser on your computer, your own scripts.")
            BodyText("Credentials usually come from environment variables that you set in the configuration.")
            BodyText("Many examples use npx (Node.js) or uvx (Python). These download a package and run it. Check the package name carefully, and consider fixing the version.")
        }
    }
    item {
        SectionCard(title = "Remote Server (Streamable HTTP)") {
            BodyText("The server runs somewhere else, and you only give a URL. The agent sends every message as an HTTP POST. The answer is normal JSON, or a stream of events (SSE) when the server wants to report progress.")
            CodeBlock(
                "agent --- POST https://example.com/mcp ---> server\n" +
                "agent <-- JSON or an event stream --------- server"
            )
            BodyText("Good for: cloud services, and one server for a whole team. There is nothing to install, and updates happen on the server.")
            BodyText("Sign-in: usually OAuth. The agent opens the browser, you log in, and it receives a token. Other servers use a fixed token in a header:")
            CodeBlock(
                "Authorization: Bearer <token>"
            )
            BodyText("You may still see \"SSE\" as a transport of its own (HTTP+SSE). That is the older version and it is deprecated. Use Streamable HTTP for new servers.")
        }
    }
    item {
        SectionCard(title = "Comparison") {
            CodeBlock(
                "              Local            Remote\n" +
                "Transport     stdin/stdout     HTTP POST\n" +
                "You give      a command        a URL\n" +
                "Runs on       your computer    a server\n" +
                "Users         one              many\n" +
                "Sign-in       environment      OAuth or token\n" +
                "Local files   yes              no\n" +
                "Updates       you              the provider"
            )
            BodyText("A server on your own computer can also use HTTP, for example http://localhost:3000/mcp. Then you start it yourself. It should listen only on localhost and check the Origin header, so that a web page in your browser cannot use it.")
        }
    }
}

private fun LazyListScope.defineMCPItems() {
    item {
        SectionCard(title = "The Idea Is the Same Everywhere") {
            BodyText("Local: a command, its arguments and environment variables. Remote: a URL and perhaps headers. Only the file and the key names differ.")
            CodeBlock(
                "Agent           File                       Remote key\n" +
                "Claude Code     .mcp.json                  url\n" +
                "Codex           ~/.codex/config.toml       url\n" +
                "GitHub Copilot  .mcp.json                  url\n" +
                "Antigravity     .agents/mcp_config.json    serverUrl\n" +
                "Gemini CLI      .gemini/settings.json      httpUrl\n" +
                "Grok Build      .cursor/mcp.json           url\n" +
                "OpenCode        opencode.json              url"
            )
            BodyText("From the official documentation, as of December 2026. These details change often. The names and URLs of the servers below are partly invented.")
        }
    }
    item {
        SectionCard(title = "Claude Code") {
            BodyText("On the command line:")
            CodeBlock(
                "# local\n" +
                "claude mcp add --env DB_URL=mydb --transport stdio \\\n" +
                "    mydb -- npx -y my-db-server\n" +
                "\n" +
                "# remote\n" +
                "claude mcp add --transport http \\\n" +
                "    notion https://mcp.notion.com/mcp\n" +
                "\n" +
                "claude mcp list\n" +
                "claude mcp remove mydb"
            )
            BodyText("Everything after -- is the command that starts the server.")
            BodyText("Or in .mcp.json in the project folder:")
            CodeBlock(
                "{\n" +
                "  \"mcpServers\": {\n" +
                "    \"mydb\": {\n" +
                "      \"type\": \"stdio\",\n" +
                "      \"command\": \"npx\",\n" +
                "      \"args\": [\"-y\", \"my-db-server\"],\n" +
                "      \"env\": { \"DB_URL\": \"\${DB_URL}\" }\n" +
                "    },\n" +
                "    \"company-api\": {\n" +
                "      \"type\": \"http\",\n" +
                "      \"url\": \"https://api.example.com/mcp\",\n" +
                "      \"headers\": {\n" +
                "        \"Authorization\": \"Bearer \${API_KEY}\"\n" +
                "      }\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
            BodyText("\${API_KEY} is replaced by the environment variable, so the key itself is not in the file.")
            BodyText("The scope says who gets the server (--scope):")
            CodeBlock(
                "local    you, this project (default)  ~/.claude.json\n" +
                "project  the team, through git        .mcp.json\n" +
                "user     you, all projects            ~/.claude.json"
            )
            BodyText("Inside a session, /mcp shows the servers and their state, and starts the OAuth sign-in. Servers from .mcp.json must be approved first.")
            BodyText("Tools get the name mcp__server__tool, for example mcp__mydb__run_query. You need this name for permissions and hooks.")
        }
    }
    item {
        SectionCard(title = "OpenAI Codex") {
            BodyText("Codex uses TOML: ~/.codex/config.toml, or .codex/config.toml in a trusted project.")
            CodeBlock(
                "# local\n" +
                "[mcp_servers.mydb]\n" +
                "command = \"npx\"\n" +
                "args = [\"-y\", \"my-db-server\"]\n" +
                "\n" +
                "[mcp_servers.mydb.env]\n" +
                "DB_URL = \"mydb\"\n" +
                "\n" +
                "# remote\n" +
                "[mcp_servers.company-api]\n" +
                "url = \"https://api.example.com/mcp\"\n" +
                "bearer_token_env_var = \"API_KEY\""
            )
            BodyText("bearer_token_env_var contains the NAME of the environment variable, not the token.")
            CodeBlock(
                "codex mcp add mydb -- npx -y my-db-server\n" +
                "codex mcp add company-api \\\n" +
                "    --url https://api.example.com/mcp\n" +
                "codex mcp login company-api"
            )
        }
    }
    item {
        SectionCard(title = "GitHub Copilot") {
            BodyText("Your own servers are in ~/.copilot/mcp-config.json. The servers of a project are in .mcp.json.")
            CodeBlock(
                "{\n" +
                "  \"mcpServers\": {\n" +
                "    \"playwright\": {\n" +
                "      \"type\": \"stdio\",\n" +
                "      \"command\": \"npx\",\n" +
                "      \"args\": [\"-y\", \"@playwright/mcp@latest\"],\n" +
                "      \"tools\": [\"*\"]\n" +
                "    },\n" +
                "    \"context7\": {\n" +
                "      \"type\": \"http\",\n" +
                "      \"url\": \"https://mcp.context7.com/mcp\",\n" +
                "      \"tools\": [\"*\"]\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
            BodyText("\"tools\" selects the allowed tools, and * means all of them.")
            BodyText("Older VS Code instructions use .vscode/mcp.json with the key \"servers\" instead of \"mcpServers\". Copilot CLI does not read that file.")
        }
    }
    item {
        SectionCard(title = "Google: Antigravity and Gemini CLI") {
            BodyText("Antigravity: .agents/mcp_config.json in the project, or ~/.gemini/config/mcp_config.json for all projects. A remote server uses serverUrl.")
            CodeBlock(
                "{\n" +
                "  \"mcpServers\": {\n" +
                "    \"mydb\": {\n" +
                "      \"command\": \"npx\",\n" +
                "      \"args\": [\"-y\", \"my-db-server\"]\n" +
                "    },\n" +
                "    \"company-api\": {\n" +
                "      \"serverUrl\": \"https://api.example.com/mcp\"\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
            BodyText("Gemini CLI: .gemini/settings.json in the project or in your home folder. A remote server uses httpUrl. In this file, \"url\" means the older SSE transport.")
            CodeBlock(
                "{\n" +
                "  \"mcpServers\": {\n" +
                "    \"mydb\": {\n" +
                "      \"command\": \"npx\",\n" +
                "      \"args\": [\"-y\", \"my-db-server\"]\n" +
                "    },\n" +
                "    \"company-api\": {\n" +
                "      \"httpUrl\": \"https://api.example.com/mcp\"\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
        }
    }
    item {
        SectionCard(title = "Grok Build (was Cursor)") {
            BodyText("The editor still uses the Cursor file names: .cursor/mcp.json in the project, and ~/.cursor/mcp.json for all projects.")
            CodeBlock(
                "{\n" +
                "  \"mcpServers\": {\n" +
                "    \"mydb\": {\n" +
                "      \"type\": \"stdio\",\n" +
                "      \"command\": \"npx\",\n" +
                "      \"args\": [\"-y\", \"my-db-server\"]\n" +
                "    },\n" +
                "    \"company-api\": {\n" +
                "      \"url\": \"https://api.example.com/mcp\",\n" +
                "      \"headers\": {\n" +
                "        \"Authorization\": \"Bearer \${env:API_KEY}\"\n" +
                "      }\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
            BodyText("Note the different form \${env:API_KEY}. The terminal version uses [mcp_servers] in a config.toml, and also reads .cursor/mcp.json.")
        }
    }
    item {
        SectionCard(title = "OpenCode") {
            BodyText("In opencode.json. The command and its arguments are one list, and the types are called local and remote.")
            CodeBlock(
                "{\n" +
                "  \"mcp\": {\n" +
                "    \"servers\": {\n" +
                "      \"mydb\": {\n" +
                "        \"type\": \"local\",\n" +
                "        \"command\": [\"npx\", \"-y\", \"my-db-server\"],\n" +
                "        \"environment\": { \"DB_URL\": \"mydb\" }\n" +
                "      },\n" +
                "      \"company-api\": {\n" +
                "        \"type\": \"remote\",\n" +
                "        \"url\": \"https://api.example.com/mcp\"\n" +
                "      }\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
        }
    }
}

private fun LazyListScope.protocolItems() {
    item {
        SectionCard(title = "JSON-RPC 2.0") {
            BodyText("Every MCP message is a JSON object in the JSON-RPC 2.0 format. The content is the same for local and remote servers. Only the way it is carried differs.")
            CodeBlock(
                "request       id + method + params\n" +
                "response      the same id + result, or error\n" +
                "notification  method, no id, no answer"
            )
            BodyText("The id connects an answer to its question, because several requests can be open at the same time.")
            BodyText("The versions of MCP are dates. The examples here use 2026-07-28, the current one in December 2026. It has no opening handshake: each request carries everything the server needs to know.")
        }
    }
    item {
        SectionCard(title = "Step 1: What Can You Do?") {
            BodyText("The client can ask for the supported versions and features with server/discover:")
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"id\": \"discover-1\",\n" +
                "  \"method\": \"server/discover\",\n" +
                "  \"params\": {\n" +
                "    \"_meta\": {\n" +
                "      \"io.modelcontextprotocol/protocolVersion\":\n" +
                "        \"2026-07-28\",\n" +
                "      \"io.modelcontextprotocol/clientInfo\": {\n" +
                "        \"name\": \"ExampleClient\",\n" +
                "        \"version\": \"1.0.0\"\n" +
                "      },\n" +
                "      \"io.modelcontextprotocol/clientCapabilities\": {}\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
            BodyText("The server answers:")
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"id\": \"discover-1\",\n" +
                "  \"result\": {\n" +
                "    \"resultType\": \"complete\",\n" +
                "    \"supportedVersions\": [\"2026-07-28\"],\n" +
                "    \"capabilities\": { \"tools\": {} },\n" +
                "    \"instructions\": \"This server provides weather.\",\n" +
                "    \"ttlMs\": 3600000,\n" +
                "    \"cacheScope\": \"public\"\n" +
                "  }\n" +
                "}"
            )
            BodyText("_meta holds the protocol version, the client and its capabilities. It belongs in EVERY request. The next examples leave it out only to stay short.")
        }
    }
    item {
        SectionCard(title = "Step 2: Which Tools Are There?") {
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"id\": 1,\n" +
                "  \"method\": \"tools/list\",\n" +
                "  \"params\": {}\n" +
                "}"
            )
            BodyText("The answer describes each tool:")
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"id\": 1,\n" +
                "  \"result\": {\n" +
                "    \"resultType\": \"complete\",\n" +
                "    \"tools\": [\n" +
                "      {\n" +
                "        \"name\": \"get_weather\",\n" +
                "        \"description\": \"Get the current weather\",\n" +
                "        \"inputSchema\": {\n" +
                "          \"type\": \"object\",\n" +
                "          \"properties\": {\n" +
                "            \"location\": {\n" +
                "              \"type\": \"string\",\n" +
                "              \"description\": \"City name\"\n" +
                "            }\n" +
                "          },\n" +
                "          \"required\": [\"location\"]\n" +
                "        }\n" +
                "      }\n" +
                "    ],\n" +
                "    \"ttlMs\": 300000,\n" +
                "    \"cacheScope\": \"public\"\n" +
                "  }\n" +
                "}"
            )
            BodyText("The host gives the names, descriptions and schemas to the model. ttlMs says how long the client may keep the list, here five minutes.")
        }
    }
    item {
        SectionCard(title = "Step 3: Call a Tool") {
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"id\": 2,\n" +
                "  \"method\": \"tools/call\",\n" +
                "  \"params\": {\n" +
                "    \"name\": \"get_weather\",\n" +
                "    \"arguments\": { \"location\": \"Seattle\" }\n" +
                "  }\n" +
                "}"
            )
            BodyText("The result:")
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"id\": 2,\n" +
                "  \"result\": {\n" +
                "    \"resultType\": \"complete\",\n" +
                "    \"content\": [\n" +
                "      {\n" +
                "        \"type\": \"text\",\n" +
                "        \"text\": \"14 degrees, light rain\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"isError\": false\n" +
                "  }\n" +
                "}"
            )
        }
    }
    item {
        SectionCard(title = "Two Kinds of Errors") {
            BodyText("The tool ran but failed: a normal result with isError true. The model reads the text and can try something else.")
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"id\": 3,\n" +
                "  \"result\": {\n" +
                "    \"resultType\": \"complete\",\n" +
                "    \"content\": [\n" +
                "      { \"type\": \"text\", \"text\": \"City not found\" }\n" +
                "    ],\n" +
                "    \"isError\": true\n" +
                "  }\n" +
                "}"
            )
            BodyText("The request itself was wrong: an error instead of a result.")
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"id\": 4,\n" +
                "  \"error\": {\n" +
                "    \"code\": -32602,\n" +
                "    \"message\": \"Unknown tool: get_wether\"\n" +
                "  }\n" +
                "}"
            )
        }
    }
    item {
        SectionCard(title = "On the Wire: Local") {
            BodyText("Each message is exactly one line, and a line break ends it. The examples above are spread over several lines only for reading.")
            CodeBlock(
                "{\"jsonrpc\":\"2.0\",\"id\":1,\"method\":\"tools/list\", ...}\\n"
            )
            BodyText("The server may write ONLY protocol messages to stdout. A forgotten print() for debugging breaks the connection, and this is a very common mistake in a first server. Write logs to stderr.")
        }
    }
    item {
        SectionCard(title = "On the Wire: Remote") {
            BodyText("The same JSON is the body of an HTTP POST:")
            CodeBlock(
                "POST /mcp HTTP/1.1\n" +
                "Host: example.com\n" +
                "Content-Type: application/json\n" +
                "Accept: application/json, text/event-stream\n" +
                "Authorization: Bearer <token>\n" +
                "MCP-Protocol-Version: 2026-07-28\n" +
                "Mcp-Method: tools/call\n" +
                "Mcp-Name: get_weather\n" +
                "\n" +
                "{\"jsonrpc\":\"2.0\",\"id\":2,\"method\":\"tools/call\", ...}"
            )
            BodyText("The Mcp- headers repeat what is in the body, so that a gateway or load balancer can direct the request without reading the JSON. They must match the body, otherwise the server refuses the request.")
            BodyText("Without a valid token the server answers 401 and says where to sign in. This starts the OAuth flow.")
        }
    }
    item {
        SectionCard(title = "The Older Handshake: initialize") {
            BodyText("Up to version 2025-11-25, a connection began with a handshake. Many servers and tutorials still use it.")
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"id\": 1,\n" +
                "  \"method\": \"initialize\",\n" +
                "  \"params\": {\n" +
                "    \"protocolVersion\": \"2025-11-25\",\n" +
                "    \"capabilities\": {},\n" +
                "    \"clientInfo\": {\n" +
                "      \"name\": \"ExampleClient\",\n" +
                "      \"version\": \"1.0.0\"\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
            BodyText("The server answers with its version and capabilities. Then the client confirms, and only after that come tools/list and tools/call:")
            CodeBlock(
                "{\n" +
                "  \"jsonrpc\": \"2.0\",\n" +
                "  \"method\": \"notifications/initialized\"\n" +
                "}"
            )
            BodyText("A client that supports both tries the new way first, and falls back to initialize when the server does not understand it. You normally use an MCP library (SDK), which can handle these details for you.")
        }
    }
}

private fun LazyListScope.hooksItems() {
    item {
        SectionCard(title = "What Is a Hook?") {
            BodyText("A hook is your own code that the harness runs at a fixed moment: when you send a prompt, before a tool runs, after a file was edited, when the agent finishes.")
            CodeBlock(
                "your prompt\n" +
                "   |  UserPromptSubmit   block, or add context\n" +
                "   v\n" +
                " model\n" +
                "   |  PreToolUse         allow, deny, ask, change\n" +
                "   v\n" +
                " tool runs\n" +
                "   |  PostToolUse        format, check, report\n" +
                "   v\n" +
                " model finishes\n" +
                "   |  Stop               \"the tests still fail\"\n" +
                "   v\n" +
                " answer"
            )
            BodyText("A line in CLAUDE.md is a request that the model may forget or misunderstand. A hook is normal code: the harness runs it every time, whatever the model thinks.")
            BodyText("Typical uses: formatting code after an edit, protecting files, blocking dangerous commands, adding information to a prompt, keeping a log, sending a notification.")
            BodyText("This tab and the next describe Claude Code. Other agents follow in the last tab.")
        }
    }
    item {
        SectionCard(title = "Where Hooks Are Defined") {
            CodeBlock(
                "~/.claude/settings.json        you, all projects\n" +
                ".claude/settings.json          the project, in git\n" +
                ".claude/settings.local.json    you, this project"
            )
            BodyText("The definition has three levels: the event, a matcher that filters, and the commands to run.")
            CodeBlock(
                "{\n" +
                "  \"hooks\": {\n" +
                "    \"PreToolUse\": [\n" +
                "      {\n" +
                "        \"matcher\": \"Bash\",\n" +
                "        \"hooks\": [\n" +
                "          {\n" +
                "            \"type\": \"command\",\n" +
                "            \"command\": \"python3\",\n" +
                "            \"args\": [\n" +
                "              \"\${CLAUDE_PROJECT_DIR}/.claude/hooks/guard.py\"\n" +
                "            ],\n" +
                "            \"timeout\": 10\n" +
                "          }\n" +
                "        ]\n" +
                "      }\n" +
                "    ]\n" +
                "  }\n" +
                "}"
            )
            BodyText("The matcher for tool events is the tool name: Bash, or Edit|Write, or mcp__mydb__.* for all tools of one MCP server. Without a matcher the hook runs for every tool. UserPromptSubmit has no matcher.")
            BodyText("The timeout is in seconds. On Windows the program is usually python instead of python3.")
            BodyText("In a session, /hooks shows the hooks that are active.")
        }
    }
    item {
        SectionCard(title = "How Does the Hook Receive the JSON?") {
            BodyText("Through standard input (stdin). The harness starts your program, writes one JSON object to its stdin and closes it. The JSON is not a command line argument. Your program reads stdin to the end and parses it:")
            CodeBlock(
                "Python   data = json.load(sys.stdin.buffer)\n" +
                "Bash     input=\$(cat)\n" +
                "         tool=\$(echo \"\$input\" | jq -r .tool_name)\n" +
                "Node     JSON.parse(fs.readFileSync(0, \"utf8\"))"
            )
            BodyText("So a hook can be any executable: a script, a Go or Rust program, a .exe file.")
            BodyText("Some fields are in every event:")
            CodeBlock(
                "session_id        the session\n" +
                "transcript_path   file with the conversation\n" +
                "cwd               the current folder\n" +
                "permission_mode   default, plan, acceptEdits ...\n" +
                "hook_event_name   which event this is"
            )
            BodyText("Each event adds its own: prompt for UserPromptSubmit, tool_name and tool_input for PreToolUse.")
        }
    }
    item {
        SectionCard(title = "How Does the Hook Answer?") {
            BodyText("Way 1, simple: the exit code.")
            CodeBlock(
                "exit 0       success, the work continues\n" +
                "exit 2       block, stderr is the reason\n" +
                "other code   the hook failed, but the work\n" +
                "             continues anyway"
            )
            BodyText("Attention: exit 1 does NOT block, although it is the usual error code. A guard that crashes with exit 1 lets everything through. The setting \"onFailure\": \"block\" changes this.")
            BodyText("Way 2, more exact: exit 0 and print one JSON object to stdout. This can block, give a reason, add context or change the input.")
            BodyText("Choose one way. With exit 2, the reason is taken from stderr.")
            BodyText("Print nothing else to stdout when you answer with JSON, because extra text makes the JSON invalid.")
        }
    }
    item {
        SectionCard(title = "Fields for Every Event") {
            CodeBlock(
                "{\n" +
                "  \"continue\": false,\n" +
                "  \"stopReason\": \"The budget is used up\",\n" +
                "  \"systemMessage\": \"A warning for the user\"\n" +
                "}"
            )
            BodyText("continue false ends the turn of the agent, and stopReason is shown to you. All fields are optional.")
            BodyText("Blocking and adding context depend on the event. See the next tab.")
        }
    }
    item {
        SectionCard(title = "Important Events") {
            CodeBlock(
                "SessionStart       a session starts or continues\n" +
                "UserPromptSubmit   you sent a prompt\n" +
                "PreToolUse         before a tool runs\n" +
                "PermissionRequest  a permission is needed\n" +
                "PostToolUse        after a tool succeeded\n" +
                "Notification       the agent sends a notification\n" +
                "SubagentStop       a subagent finished\n" +
                "Stop               the agent finished its answer\n" +
                "PreCompact         before the context is compacted\n" +
                "SessionEnd         the session ends"
            )
            BodyText("There are more than 30 events in December 2026.")
            BodyText("Not every event can block. After PostToolUse the tool has already run, so the hook can only report a problem.")
        }
    }
    item {
        SectionCard(title = "Not Only Commands") {
            CodeBlock(
                "command    runs a program (the usual type)\n" +
                "http       sends the JSON as a POST to a URL\n" +
                "mcp_tool   calls a tool of an MCP server\n" +
                "prompt     asks a model to decide\n" +
                "agent      a subagent decides (experimental)"
            )
        }
    }
    item {
        SectionCard(title = "Safety") {
            BodyText("A hook runs with your user rights and without asking. Read the hooks of a repository before you trust it, exactly like its build scripts.")
            BodyText("Treat the input as untrusted text: put variables in quotes, and never pass them to eval.")
            BodyText("Keep hooks fast. They run again and again, and the agent waits for them.")
        }
    }
}

private fun LazyListScope.hookExamplesItems() {
    item {
        SectionCard(title = "UserPromptSubmit: the Input") {
            BodyText("This event happens after you press Enter and before the model sees the text. The hook receives, for example:")
            CodeBlock(
                "{\n" +
                "  \"session_id\": \"abc123\",\n" +
                "  \"transcript_path\": \"/home/dana/.claude/abc123.jsonl\",\n" +
                "  \"cwd\": \"/home/dana/shop\",\n" +
                "  \"permission_mode\": \"default\",\n" +
                "  \"hook_event_name\": \"UserPromptSubmit\",\n" +
                "  \"prompt\": \"Prepare the release\"\n" +
                "}"
            )
            BodyText("The most important field is prompt: your text. The example is shortened, and there are a few more fields.")
        }
    }
    item {
        SectionCard(title = "UserPromptSubmit: the Output") {
            BodyText("Allow: exit 0 and print nothing. There is no \"allow\" value here.")
            BodyText("Allow and add context:")
            CodeBlock(
                "{\n" +
                "  \"hookSpecificOutput\": {\n" +
                "    \"hookEventName\": \"UserPromptSubmit\",\n" +
                "    \"additionalContext\": \"Current branch: main\"\n" +
                "  }\n" +
                "}"
            )
            BodyText("The model sees your prompt and also this text. Plain text on stdout with exit 0 does the same for this event.")
            BodyText("Block:")
            CodeBlock(
                "{\n" +
                "  \"decision\": \"block\",\n" +
                "  \"reason\": \"The prompt contains an API key.\"\n" +
                "}"
            )
            BodyText("The model never receives the prompt. The reason is shown to you, not to the model. The message also repeats your prompt, unless hookSpecificOutput contains \"suppressOriginalPrompt\": true.")
            BodyText("The simple way to block is exit 2 with the reason on stderr.")
        }
    }
    item {
        SectionCard(title = "UserPromptSubmit: a Complete Hook") {
            BodyText("It blocks prompts that contain something like an API key, and adds a rule when you write about a release. Saved as .claude/hooks/check_prompt.py:")
            CodeBlock(
                "import json\n" +
                "import re\n" +
                "import sys\n" +
                "\n" +
                "data = json.load(sys.stdin.buffer)\n" +
                "prompt = data[\"prompt\"]\n" +
                "\n" +
                "if re.search(r\"\\bsk-[A-Za-z0-9_-]{20,}\", prompt):\n" +
                "    print(json.dumps({\n" +
                "        \"decision\": \"block\",\n" +
                "        \"reason\": \"The prompt contains an API key.\"\n" +
                "    }))\n" +
                "elif \"release\" in prompt.lower():\n" +
                "    print(json.dumps({\n" +
                "        \"hookSpecificOutput\": {\n" +
                "            \"hookEventName\": \"UserPromptSubmit\",\n" +
                "            \"additionalContext\":\n" +
                "                \"Run all tests before a release.\"\n" +
                "        }\n" +
                "    }))\n" +
                "\n" +
                "sys.exit(0)"
            )
            BodyText("In .claude/settings.json:")
            CodeBlock(
                "{\n" +
                "  \"hooks\": {\n" +
                "    \"UserPromptSubmit\": [\n" +
                "      {\n" +
                "        \"hooks\": [\n" +
                "          {\n" +
                "            \"type\": \"command\",\n" +
                "            \"command\": \"python3\",\n" +
                "            \"args\": [\n" +
                "              \"\${CLAUDE_PROJECT_DIR}/.claude/hooks/check_prompt.py\"\n" +
                "            ]\n" +
                "          }\n" +
                "        ]\n" +
                "      }\n" +
                "    ]\n" +
                "  }\n" +
                "}"
            )
            BodyText("Test it without the agent. You only need to send JSON to its stdin:")
            CodeBlock(
                "echo '{\"prompt\": \"Prepare the release\"}' \\\n" +
                "    | python3 .claude/hooks/check_prompt.py"
            )
        }
    }
    item {
        SectionCard(title = "PreToolUse: the Input") {
            BodyText("The model wants to run a command, and nothing has happened yet:")
            CodeBlock(
                "{\n" +
                "  \"session_id\": \"abc123\",\n" +
                "  \"cwd\": \"/home/dana/shop\",\n" +
                "  \"permission_mode\": \"default\",\n" +
                "  \"hook_event_name\": \"PreToolUse\",\n" +
                "  \"tool_name\": \"Bash\",\n" +
                "  \"tool_input\": {\n" +
                "    \"command\": \"git push --force\",\n" +
                "    \"description\": \"Push the branch\"\n" +
                "  },\n" +
                "  \"tool_use_id\": \"toolu_01ABC\"\n" +
                "}"
            )
            BodyText("The content of tool_input depends on the tool. Bash has command, and Edit and Write have file_path.")
        }
    }
    item {
        SectionCard(title = "PreToolUse: the Output") {
            BodyText("The decision has a different form here than in UserPromptSubmit:")
            CodeBlock(
                "{\n" +
                "  \"hookSpecificOutput\": {\n" +
                "    \"hookEventName\": \"PreToolUse\",\n" +
                "    \"permissionDecision\": \"deny\",\n" +
                "    \"permissionDecisionReason\":\n" +
                "      \"Force push is not allowed. Use a new commit.\"\n" +
                "  }\n" +
                "}"
            )
            CodeBlock(
                "allow   run without asking the user\n" +
                "deny    do not run, the model gets the reason\n" +
                "ask     ask the user\n" +
                "defer   decide later (only with claude -p)"
            )
            BodyText("Printing nothing means \"no opinion\", and the normal permission rules apply. This is different from allow, which skips the question. But allow does not override a deny or ask rule in your settings.")
            BodyText("With deny, the model reads the reason. A good reason says what to do instead.")
            BodyText("If several hooks disagree, deny wins.")
        }
    }
    item {
        SectionCard(title = "PreToolUse: Changing the Input") {
            CodeBlock(
                "{\n" +
                "  \"hookSpecificOutput\": {\n" +
                "    \"hookEventName\": \"PreToolUse\",\n" +
                "    \"permissionDecision\": \"allow\",\n" +
                "    \"updatedInput\": {\n" +
                "      \"command\": \"npm test -- --silent\",\n" +
                "      \"description\": \"Run the tests quietly\"\n" +
                "    }\n" +
                "  }\n" +
                "}"
            )
            BodyText("updatedInput replaces the whole tool_input, so include the fields that do not change. additionalContext is also possible in this event.")
        }
    }
    item {
        SectionCard(title = "PreToolUse: a Complete Hook") {
            BodyText("Saved as .claude/hooks/guard.py, for the configuration in the Hooks tab. This one uses the exit code:")
            CodeBlock(
                "import json\n" +
                "import re\n" +
                "import sys\n" +
                "\n" +
                "data = json.load(sys.stdin.buffer)\n" +
                "command = data[\"tool_input\"].get(\"command\", \"\")\n" +
                "\n" +
                "if re.search(r\"git\\s+push\\b.*(--force|\\s-f\\b)\", command):\n" +
                "    print(\"Force push is not allowed. \"\n" +
                "          \"Use a new commit.\", file=sys.stderr)\n" +
                "    sys.exit(2)\n" +
                "\n" +
                "sys.exit(0)"
            )
            BodyText("A check of the text catches mistakes, but it is not real security. The same command can be written in many ways. For real protection use permissions, a sandbox, and rules on the server such as protected branches.")
        }
    }
    item {
        SectionCard(title = "PostToolUse: Format After Every Edit") {
            CodeBlock(
                "{\n" +
                "  \"hooks\": {\n" +
                "    \"PostToolUse\": [\n" +
                "      {\n" +
                "        \"matcher\": \"Edit|Write\",\n" +
                "        \"hooks\": [\n" +
                "          {\n" +
                "            \"type\": \"command\",\n" +
                "            \"command\": \"python3\",\n" +
                "            \"args\": [\n" +
                "              \"\${CLAUDE_PROJECT_DIR}/.claude/hooks/format.py\"\n" +
                "            ]\n" +
                "          }\n" +
                "        ]\n" +
                "      }\n" +
                "    ]\n" +
                "  }\n" +
                "}"
            )
            CodeBlock(
                "import json\n" +
                "import subprocess\n" +
                "import sys\n" +
                "\n" +
                "data = json.load(sys.stdin.buffer)\n" +
                "path = data[\"tool_input\"][\"file_path\"]\n" +
                "\n" +
                "if path.endswith(\".py\"):\n" +
                "    subprocess.run([\"black\", \"--quiet\", path])"
            )
            BodyText("black is a formatter for Python. Use the one for your language.")
        }
    }
}

private fun LazyListScope.otherAgentsItems() {
    item {
        SectionCard(title = "Do Others Have Hooks?") {
            BodyText("Yes. Most of the well-known coding agents have them now, and many follow the design of Claude Code: JSON on stdin, an answer through the exit code or JSON on stdout. But the names and the details differ.")
            CodeBlock(
                "Agent        Prompt event        Block  Add context\n" +
                "Claude Code  UserPromptSubmit    yes    yes\n" +
                "Codex        UserPromptSubmit    yes    yes\n" +
                "Gemini CLI   BeforeAgent         yes    yes\n" +
                "Antigravity  PreInvocation (1)   yes    yes\n" +
                "Copilot CLI  userPromptSubmitted no     no\n" +
                "Grok Build   beforeSubmitPrompt  yes    no\n" +
                "OpenCode     prompt (plugin)     (2)    (2)"
            )
            BodyText("(1) Runs before every call of the model, not only after your prompt.")
            BodyText("(2) A plugin can change the prompt. The pages we read do not show how to block it.")
            CodeBlock(
                "Agent        Where hooks are defined\n" +
                "Claude Code  .claude/settings.json\n" +
                "Codex        .codex/hooks.json or config.toml\n" +
                "Gemini CLI   .gemini/settings.json\n" +
                "Antigravity  .agents/hooks.json\n" +
                "Copilot CLI  .github/hooks/*.json\n" +
                "Grok Build   .cursor/hooks.json\n" +
                "OpenCode     .opencode/plugins/"
            )
            BodyText("From the official documentation, as of December 2026.")
        }
    }
    item {
        SectionCard(title = "OpenAI Codex") {
            BodyText("Almost the same as Claude Code: the same event names, the same three levels, and the same output.")
            CodeBlock(
                "{\n" +
                "  \"hooks\": {\n" +
                "    \"PreToolUse\": [\n" +
                "      {\n" +
                "        \"matcher\": \"Bash\",\n" +
                "        \"hooks\": [\n" +
                "          {\n" +
                "            \"type\": \"command\",\n" +
                "            \"command\": \"python3 /home/dana/hooks/guard.py\",\n" +
                "            \"timeout\": 10\n" +
                "          }\n" +
                "        ]\n" +
                "      }\n" +
                "    ]\n" +
                "  }\n" +
                "}"
            )
            BodyText("Exit 2 with the reason on stderr blocks. For a prompt, decision \"block\" and additionalContext work as well.")
            BodyText("Differences: permissionDecision \"ask\" is not supported, and the tool call then continues. New or changed hooks do not run until you have reviewed and trusted them with /hooks.")
        }
    }
    item {
        SectionCard(title = "Gemini CLI") {
            BodyText("Other event names: BeforeAgent for the prompt, BeforeTool and AfterTool for tools. The block value is \"deny\":")
            CodeBlock(
                "{\n" +
                "  \"decision\": \"deny\",\n" +
                "  \"reason\": \"The prompt contains an API key.\"\n" +
                "}"
            )
            BodyText("Adding context in BeforeAgent:")
            CodeBlock(
                "{\n" +
                "  \"hookSpecificOutput\": {\n" +
                "    \"additionalContext\": \"Current branch: main\"\n" +
                "  }\n" +
                "}"
            )
            BodyText("Exit 2 also blocks. The timeout is in MILLISECONDS, not in seconds. If stdout is not valid JSON, the action is allowed.")
        }
    }
    item {
        SectionCard(title = "Google Antigravity") {
            BodyText("Each hook has a name, and the events are inside it:")
            CodeBlock(
                "{\n" +
                "  \"command-guard\": {\n" +
                "    \"PreToolUse\": [\n" +
                "      {\n" +
                "        \"matcher\": \"run_command\",\n" +
                "        \"hooks\": [\n" +
                "          {\n" +
                "            \"type\": \"command\",\n" +
                "            \"command\": \"python3 ./scripts/guard.py\",\n" +
                "            \"timeout\": 10\n" +
                "          }\n" +
                "        ]\n" +
                "      }\n" +
                "    ]\n" +
                "  }\n" +
                "}"
            )
            BodyText("To deny a tool, exit with 0 and print:")
            CodeBlock(
                "{\n" +
                "  \"decision\": \"deny\",\n" +
                "  \"reason\": \"Force push is not allowed.\"\n" +
                "}"
            )
            BodyText("Important: exit 2 does not block here. For normal user and project hooks, any exit code other than 0 is logged and ignored. A guard copied from Claude Code would let everything through.")
            BodyText("The input is also different: the tool is in toolCall, with name and args.")
            BodyText("Context is added in SessionStart or PreInvocation:")
            CodeBlock(
                "{\n" +
                "  \"injectSteps\": [\n" +
                "    {\n" +
                "      \"systemMessage\": {\n" +
                "        \"systemMessage\": \"Current branch: main\"\n" +
                "      }\n" +
                "    }\n" +
                "  ]\n" +
                "}"
            )
        }
    }
    item {
        SectionCard(title = "GitHub Copilot CLI") {
            CodeBlock(
                "{\n" +
                "  \"version\": 1,\n" +
                "  \"hooks\": {\n" +
                "    \"preToolUse\": [\n" +
                "      {\n" +
                "        \"type\": \"command\",\n" +
                "        \"bash\": \"./hooks/guard.sh\",\n" +
                "        \"powershell\": \"./hooks/guard.ps1\",\n" +
                "        \"timeoutSec\": 10\n" +
                "      }\n" +
                "    ]\n" +
                "  }\n" +
                "}"
            )
            BodyText("There can be one command for Bash and one for PowerShell. The input uses names such as toolName and toolArgs. The answer has no outer object:")
            CodeBlock(
                "{\n" +
                "  \"permissionDecision\": \"deny\",\n" +
                "  \"permissionDecisionReason\": \"Not allowed here.\"\n" +
                "}"
            )
            BodyText("preToolUse is strict: any error code denies the tool call. But a timeout lets it through.")
            BodyText("The output of userPromptSubmitted is ignored for hooks in files, so this event is good only for logging.")
        }
    }
    item {
        SectionCard(title = "Grok Build (was Cursor)") {
            CodeBlock(
                "{\n" +
                "  \"version\": 1,\n" +
                "  \"hooks\": {\n" +
                "    \"beforeSubmitPrompt\": [\n" +
                "      { \"command\": \".cursor/hooks/check.sh\" }\n" +
                "    ],\n" +
                "    \"beforeShellExecution\": [\n" +
                "      {\n" +
                "        \"command\": \".cursor/hooks/guard.sh\",\n" +
                "        \"failClosed\": true\n" +
                "      }\n" +
                "    ]\n" +
                "  }\n" +
                "}"
            )
            BodyText("Block a prompt:")
            CodeBlock(
                "{\n" +
                "  \"continue\": false,\n" +
                "  \"user_message\": \"The prompt contains an API key.\"\n" +
                "}"
            )
            BodyText("Deny a command:")
            CodeBlock(
                "{\n" +
                "  \"permission\": \"deny\",\n" +
                "  \"user_message\": \"Force push was blocked.\",\n" +
                "  \"agent_message\": \"Use a new commit instead.\"\n" +
                "}"
            )
            BodyText("There are two messages: one for you and one for the model. Exit 2 also denies. If the hook crashes, the action continues, unless failClosed is true.")
            BodyText("beforeSubmitPrompt has no field for context. sessionStart and postToolUse can return additional_context.")
            BodyText("This is the editor. The terminal version has its own hook files in .grok/hooks/.")
        }
    }
    item {
        SectionCard(title = "OpenCode") {
            BodyText("OpenCode uses plugins in JavaScript or TypeScript instead of commands with JSON on stdin. The plugin runs inside the program and registers functions:")
            CodeBlock(
                "import { Plugin } from \"@opencode/plugin\"\n" +
                "\n" +
                "export default Plugin.define({\n" +
                "  id: \"tool-log\",\n" +
                "  async setup(ctx) {\n" +
                "    await ctx.tool.hook(\"execute.before\", (event) => {\n" +
                "      console.log(event.tool, event.input)\n" +
                "    })\n" +
                "  }\n" +
                "})"
            )
            BodyText("There are also hooks for the prompt, for permissions and for shell commands. They can change the data before it is used.")
        }
    }
    item {
        SectionCard(title = "Moving a Hook to Another Agent") {
            BodyText("The idea stays the same: event, input, decision. Check these points:")
            BodyText("1. The name of the event, and whether it can block at all.")
            BodyText("2. The field names in the input: tool_name, toolName or toolCall.")
            BodyText("3. The form of the answer: decision, permissionDecision, permission or continue.")
            BodyText("4. What exit 2 means, and what happens after a crash or a timeout. Does the action stop or continue?")
            BodyText("5. The unit of the timeout.")
            BodyText("6. The names of the tools: Bash, Shell or run_command.")
            BodyText("A good structure: keep the check itself in one script, and write a small adapter for each agent. Then test both cases, one that must be allowed and one that must be blocked.")
        }
    }
    item {
        SectionCard(title = "MCP or Hook?") {
            CodeBlock(
                "MCP    gives the agent NEW abilities\n" +
                "       the model decides when to use them\n" +
                "\n" +
                "Hook   controls what the agent does\n" +
                "       the harness runs it every time"
            )
            BodyText("They work together: a PreToolUse hook with the matcher mcp__mydb__.* can check every call to a database server before it is sent.")
        }
    }
}
