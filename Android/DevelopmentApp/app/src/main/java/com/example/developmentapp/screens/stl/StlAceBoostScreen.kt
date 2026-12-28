package com.example.developmentapp.screens.stl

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
fun StlAceBoostScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "C++ — ACE and Boost",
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
                SectionCard(title = "In Short") {
                    BodyText("Boost is a large collection of peer-reviewed, general-purpose C++ libraries: containers, networking, parsing, math, graphs and much more. Many parts of today's standard library started there.")
                    BodyText("ACE (ADAPTIVE Communication Environment) is an object-oriented framework for one area: networked, concurrent and real-time software that must run on many operating systems.")
                    CodeBlock(
                        "           Boost               ACE\n" +
                        "Focus      general purpose     networks, threads\n" +
                        "Started    1998                early 1990s\n" +
                        "Style      modern templates    classes, patterns\n" +
                        "Contents   180+ libraries      one toolkit, TAO\n" +
                        "Building   mostly header-only  must be linked\n" +
                        "Influence  many parts in std   design patterns"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Boost: History") {
                    BodyText("Boost was founded in 1998 by members of the C++ standards committee: Beman Dawes, David Abrahams and Robert Klarer. The first release came in 1999.")
                    BodyText("C++98 had just been finished with a small library, and the next standard was years away. The idea was to have a place where good libraries could be published, used in practice and improved, and the proven ones could be proposed for the standard.")
                    BodyText("A new library must pass a public formal review before it is accepted. The license, the Boost Software License, is permissive: you may use Boost in commercial closed-source products, and you do not need to add a notice to compiled programs.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Boost: Who Develops and Maintains It?") {
                    BodyText("There is no single company. Each library has its own author or maintainers, mostly volunteers, and its own repository under github.com/boostorg. A release team combines them into a release about three times a year: April, August and December. As of December 2026 the newest one listed was 1.93.0.")
                    BodyText("The C++ Alliance, a non-profit organization, supports Boost with funding, developers and infrastructure. The Boost Foundation is a separate non-profit, which stands behind the C++Now conference and the Beman Project, a newer effort to try out libraries proposed for the standard.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "ACE: History") {
                    BodyText("ACE was created by Douglas C. Schmidt, starting in his graduate work at the University of California, Irvine, in the early 1990s. The work continued at Washington University in St. Louis and later at Vanderbilt University.")
                    BodyText("At that time every operating system had different calls for sockets, threads and events, and C++ had no standard library for any of them. ACE wrapped them in portable C++ classes, and added frameworks based on design patterns:")
                    BodyText("Reactor: wait for events on many sockets and call the right handler (select, epoll).")
                    BodyText("Proactor: start asynchronous operations and handle their completion (Windows IOCP).")
                    BodyText("Acceptor / Connector: separate setting up a connection from using it.")
                    BodyText("TAO, a CORBA implementation for real-time systems, is built on ACE. ACE has been used in telecom, aerospace and defense, for example in Motorola's Iridium satellites and Boeing's Wedgetail aircraft.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "ACE: Who Maintains It Today?") {
                    BodyText("The source is on GitHub at DOCGroup/ACE_TAO. The name comes from the Distributed Object Computing group, the university research group behind it. It is open source, and several companies sell commercial support.")
                    BodyText("It is still maintained: ACE 8.0.6 with TAO 4.0.6 was announced in May 2026 by Johnny Willemsen of Remedy IT. Most of the work today is maintenance: new compilers, new platforms and fixes.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Did the STL Take Things from Boost?") {
                    BodyText("Yes, a lot. Many went first into a technical report (TR1) and then into the standard. Usually the design was adopted and details changed, not the code itself.")
                    CodeBlock(
                        "Boost                        Standard          C++\n" +
                        "shared_ptr, weak_ptr         std::shared_ptr   11\n" +
                        "function, bind, mem_fn, ref  same names        11\n" +
                        "regex, random, tuple, array  same names        11\n" +
                        "unordered containers         std::unordered_*  11\n" +
                        "thread, chrono, ratio        same names        11\n" +
                        "type_traits                  <type_traits>     11\n" +
                        "static assert macro          static_assert     11\n" +
                        "system error_code            <system_error>    11\n" +
                        "filesystem                   std::filesystem   17\n" +
                        "optional, any, variant       same names        17\n" +
                        "string_view                  std::string_view  17"
                    )
                    BodyText("They are similar but not identical. For example, boost::optional<T&> has always been allowed, while std::optional gets references only in C++26. boost::variant is never empty, while std::variant can become valueless after an exception.")
                    BodyText("Not everything modern came from Boost. std::format comes from the {fmt} library, and ranges from range-v3.")
                    BodyText("Boost.Asio was the base for a proposed standard networking library (the Networking TS), but that was not added to the standard. Up to and including C++26 there are no sockets in std.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Did the STL Take Things from ACE?") {
                    BodyText("Not directly. No standard component is a version of an ACE class. ACE's contribution is its ideas: the patterns Reactor, Proactor, Acceptor-Connector, Half-Sync/Half-Async and others were described in Schmidt's papers and in the book Pattern-Oriented Software Architecture, volume 2. Boost.Asio, for example, documents its design as based on the Proactor pattern.")
                    BodyText("Much of what ACE offered is now standard: threads, mutexes, condition variables, atomics, clocks and file system paths. That is one reason why new projects need it less.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "What Is the Downside of Using Boost?") {
                    BodyText("Compile time: heavy templates and large headers can slow the build a lot.")
                    BodyText("Size: it is a large dependency. One Boost library often needs several others, so taking just one is not always simple.")
                    BodyText("Error messages: a mistake with heavily templated libraries such as Spirit or Hana can produce pages of errors.")
                    BodyText("No stable ABI: code compiled with one Boost version should not be mixed with another version. Two libraries in one program that use different versions can conflict.")
                    BodyText("Duplicate types: boost::shared_ptr and std::shared_ptr are different types and do not convert to each other. Avoid boost:: types in public interfaces when a std:: type exists.")
                    BodyText("Uneven quality and activity: some libraries are very active, others are old, and older parts exist mainly for old compilers.")
                    BodyText("Upgrades: libraries raise their required C++ version and sometimes remove old functions.")
                    BodyText("Often it is simply not needed: check first whether C++17, 20 or 23 already has the feature.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Is Everything Templates in Header Files?") {
                    BodyText("Boost: mostly, but not completely. Most libraries are header-only: add the include path and you are done. In Boost the files are usually called .hpp.")
                    BodyText("Some libraries contain compiled code, usually because they talk to the operating system or have a lot of non-template code. For these you must link a library file (.lib, .a, .so or .dll):")
                    CodeBlock(
                        "Must be built and linked:\n" +
                        "  Chrono, Context, Filesystem, IOStreams,\n" +
                        "  Locale, Log, MPI, GraphParallel,\n" +
                        "  ProgramOptions, Python,\n" +
                        "  Serialization, Thread, Timer, Wave\n" +
                        "\n" +
                        "Header-only, some extras need a library:\n" +
                        "  Graph, Math, Random, Test\n" +
                        "\n" +
                        "Header-only (examples):\n" +
                        "  Asio, Beast, Optional, Variant, Any, SmartPtr,\n" +
                        "  Algorithm, Hana, Spirit, Container, MultiIndex"
                    )
                    BodyText("This changes between versions. System is header-only since 1.69, and Regex was once a compiled library and is header-only today, although some Boost pages still list it. Always check the documentation of your version. A header-only library can also need a system library, for example Asio with SSL needs OpenSSL.")
                    BodyText("ACE: no. It has some templates, but it is a classic compiled library. You build it for your platform and link with it.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Building with Boost") {
                    BodyText("A header-only library. Nothing to link:")
                    CodeBlock(
                        "#include <boost/algorithm/string.hpp>\n" +
                        "#include <iostream>\n" +
                        "#include <string>\n" +
                        "#include <vector>\n" +
                        "\n" +
                        "int main() {\n" +
                        "    std::vector<std::string> parts;\n" +
                        "    boost::split(parts, \"a,b,c\", boost::is_any_of(\",\"));\n" +
                        "    std::cout << parts.size() << '\\n';   // 3\n" +
                        "}\n" +
                        "\n" +
                        "// g++ -std=c++17 main.cpp -o main"
                    )
                    BodyText("A compiled library. Without -lboost_program_options you get \"undefined reference\" errors from the linker:")
                    CodeBlock(
                        "#include <boost/program_options.hpp>\n" +
                        "#include <iostream>\n" +
                        "namespace po = boost::program_options;\n" +
                        "\n" +
                        "int main(int argc, char* argv[]) {\n" +
                        "    po::options_description desc(\"Options\");\n" +
                        "    desc.add_options()\n" +
                        "        (\"help\", \"show help\")\n" +
                        "        (\"port\", po::value<int>()->default_value(80), \"port\");\n" +
                        "\n" +
                        "    po::variables_map vm;\n" +
                        "    po::store(po::parse_command_line(argc, argv, desc), vm);\n" +
                        "    po::notify(vm);\n" +
                        "\n" +
                        "    if (vm.count(\"help\")) { std::cout << desc; return 0; }\n" +
                        "    std::cout << vm[\"port\"].as<int>() << '\\n';\n" +
                        "}\n" +
                        "\n" +
                        "// g++ -std=c++17 main.cpp -lboost_program_options -o main"
                    )
                    BodyText("With CMake:")
                    CodeBlock(
                        "find_package(Boost REQUIRED CONFIG COMPONENTS program_options)\n" +
                        "\n" +
                        "target_link_libraries(app PRIVATE\n" +
                        "    Boost::headers                # header-only parts\n" +
                        "    Boost::program_options)       # compiled library"
                    )
                    BodyText("With Visual C++, Boost headers normally ask the linker for the right .lib file automatically (auto-linking), so you only set the library path.")
                    BodyText("To install: apt install libboost-all-dev on Debian and Ubuntu, vcpkg or Conan on any system, or build from source with bootstrap and b2.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Building with ACE") {
                    CodeBlock(
                        "#include \"ace/INET_Addr.h\"\n" +
                        "#include \"ace/Log_Msg.h\"\n" +
                        "#include \"ace/SOCK_Connector.h\"\n" +
                        "#include \"ace/SOCK_Stream.h\"\n" +
                        "\n" +
                        "int ACE_TMAIN(int, ACE_TCHAR*[]) {\n" +
                        "    ACE_INET_Addr      server(80, ACE_LOCALHOST);\n" +
                        "    ACE_SOCK_Stream    stream;\n" +
                        "    ACE_SOCK_Connector connector;\n" +
                        "\n" +
                        "    if (connector.connect(stream, server) == -1)\n" +
                        "        ACE_ERROR_RETURN((LM_ERROR, ACE_TEXT(\"%p\\n\"),\n" +
                        "                          ACE_TEXT(\"connect\")), 1);\n" +
                        "\n" +
                        "    ACE_DEBUG((LM_DEBUG, ACE_TEXT(\"connected\\n\")));\n" +
                        "    stream.close();\n" +
                        "    return 0;\n" +
                        "}\n" +
                        "\n" +
                        "// g++ main.cpp -lACE -o main"
                    )
                    BodyText("The same source works on Windows and Linux, which is the purpose of ACE. The style, with its own macros and return codes instead of exceptions, shows its age.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Which One Should I Choose?") {
                    BodyText("First the standard library, if it has what you need. It has no extra dependency and every C++ programmer knows it.")
                    BodyText("Boost when the standard has nothing suitable: Asio and Beast for networking, Program_options, Multi-index, Graph, Spirit, Multiprecision, or when you must support an older C++ version.")
                    BodyText("ACE mainly when you work on an existing ACE or TAO system, or need CORBA. For a new network application, Asio is the more common choice.")
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
