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
fun StlAssertsScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "C++ — Asserts and Static Asserts",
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
                SectionCard(title = "Two Different Tools") {
                    BodyText("assert(condition) checks a condition while the program RUNS. If it is false, the program prints a message and aborts.")
                    BodyText("static_assert(condition) checks a condition while the program is COMPILED. If it is false, compilation fails and there is no program.")
                    CodeBlock(
                        "              assert           static_assert\n" +
                        "Checked       at runtime       at compile time\n" +
                        "Kind          macro            language feature\n" +
                        "Can test      any value        constants only\n" +
                        "On failure    aborts           compile error\n" +
                        "In release    usually removed  always checked\n" +
                        "Runtime cost  the check        none"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "assert in C and in C++") {
                    BodyText("It is the same macro in both languages: <assert.h> in C, <cassert> in C++. Use it for things that must be true unless there is a bug in the program.")
                    CodeBlock(
                        "#include <cassert>\n" +
                        "\n" +
                        "double average(const int* data, int count) {\n" +
                        "    assert(data != nullptr);\n" +
                        "    assert(count > 0 && \"count must be positive\");\n" +
                        "    long sum = 0;\n" +
                        "    for (int i = 0; i < count; ++i) sum += data[i];\n" +
                        "    return static_cast<double>(sum) / count;\n" +
                        "}\n" +
                        "\n" +
                        "int main() {\n" +
                        "    int v[] = {1, 2, 3};\n" +
                        "    return average(v, 3) == 2.0 ? 0 : 1;\n" +
                        "}"
                    )
                    BodyText("On failure it writes to stderr and calls abort(). The exact text depends on the library, for example:")
                    CodeBlock(
                        "prog: main.cpp:5: double average(const int*, int):\n" +
                        "Assertion `count > 0 && \"count must be positive\"' failed.\n" +
                        "Aborted (core dumped)"
                    )
                    BodyText("The && \"text\" trick adds a message: a string literal is a non-null pointer, so it counts as true and does not change the result, but it is printed with the expression.")
                    BodyText("abort() is not an exception. It cannot be caught, destructors do not run, and atexit handlers are not called. In a debugger it stops at the failure, and on Linux it raises SIGABRT, which can produce a core dump.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "How Is assert Implemented?") {
                    BodyText("It must be a macro. A function would receive only the result, but a macro can also turn the text of the expression into a string with #, and see the file and line of the caller. A simplified version:")
                    CodeBlock(
                        "// Similar to what <cassert> contains\n" +
                        "#ifdef NDEBUG\n" +
                        "  #define assert(expr) ((void)0)\n" +
                        "#else\n" +
                        "  #define assert(expr)                                  \\\n" +
                        "      ((expr) ? (void)0                                 \\\n" +
                        "              : assert_fail(#expr, __FILE__, __LINE__, __func__))\n" +
                        "#endif\n" +
                        "\n" +
                        "[[noreturn]] void assert_fail(const char* expr,\n" +
                        "        const char* file, int line, const char* func) {\n" +
                        "    std::fprintf(stderr, \"%s:%d: %s: Assertion `%s' failed.\\n\",\n" +
                        "                 file, line, func, expr);\n" +
                        "    std::abort();\n" +
                        "}"
                    )
                    BodyText("It uses ?: and not if, so that it is one expression. It then behaves correctly inside an if / else without braces and in a comma expression.")
                    BodyText("<cassert> has no include guard for this macro. Each time you include it, assert is defined again according to whether NDEBUG is defined at that point. So NDEBUG must come before the #include, normally from the compiler command line.")
                    BodyText("Because it is a macro, a comma outside parentheses used to split the argument:")
                    CodeBlock(
                        "// assert(std::is_same_v<int, T>);    // ERROR before C++26\n" +
                        "assert((std::is_same_v<int, T>));     // OK: extra parentheses"
                    )
                    BodyText("C23 and C++26 define assert(...) as variadic, which removes this problem.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Does assert Affect Release Code?") {
                    BodyText("It depends on one thing only: whether the macro NDEBUG (\"no debug\") is defined. The compiler has no other idea of debug or release here. If NDEBUG is defined, assert becomes ((void)0): the expression is not evaluated and there is no cost.")
                    CodeBlock(
                        "Build                             assert active?\n" +
                        "g++ main.cpp                      YES\n" +
                        "g++ -O2 main.cpp                  YES (!)\n" +
                        "g++ -O2 -DNDEBUG main.cpp         no\n" +
                        "CMake Debug                       YES\n" +
                        "CMake, no build type set          YES\n" +
                        "CMake Release                     no\n" +
                        "CMake RelWithDebInfo/MinSizeRel   no\n" +
                        "Visual Studio Debug               YES\n" +
                        "Visual Studio Release             no"
                    )
                    BodyText("Optimization does not remove asserts. CMake and Visual Studio add NDEBUG to their release settings for you, but if you call the compiler yourself, you must add it.")
                    BodyText("The classic bug is putting necessary work inside an assert. It works in debug, and in release the work disappears:")
                    CodeBlock(
                        "// WRONG: init() is never called in release\n" +
                        "assert(init());\n" +
                        "\n" +
                        "// RIGHT\n" +
                        "bool ok = init();\n" +
                        "assert(ok);\n" +
                        "(void)ok;         // no \"unused variable\" warning in release"
                    )
                    BodyText("For the same reason, never use assert to check user input, files or network data. In release the check is gone.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "A Check That Stays in Release") {
                    BodyText("If a check must always run, write your own macro that does not look at NDEBUG:")
                    CodeBlock(
                        "#include <cstdio>\n" +
                        "#include <cstdlib>\n" +
                        "\n" +
                        "#define CHECK(expr)                                        \\\n" +
                        "    do {                                                   \\\n" +
                        "        if (!(expr)) {                                     \\\n" +
                        "            std::fprintf(stderr, \"%s:%d: CHECK(%s) failed\\n\", \\\n" +
                        "                         __FILE__, __LINE__, #expr);       \\\n" +
                        "            std::abort();                                  \\\n" +
                        "        }                                                  \\\n" +
                        "    } while (0)\n" +
                        "\n" +
                        "int main() {\n" +
                        "    int balance = 10;\n" +
                        "    CHECK(balance >= 0);\n" +
                        "}"
                    )
                    BodyText("Many large projects have such a pair: an always-on check, and a debug-only one.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "What Is static_assert?") {
                    BodyText("It is a declaration that the compiler evaluates. The condition must be a constant expression. It can appear almost anywhere: at file level, inside a class, in a function or in a template.")
                    CodeBlock(
                        "#include <cstdint>\n" +
                        "#include <type_traits>\n" +
                        "\n" +
                        "static_assert(sizeof(void*) == 8, \"64-bit build required\");\n" +
                        "\n" +
                        "struct Header {\n" +
                        "    std::uint16_t type;\n" +
                        "    std::uint16_t length;\n" +
                        "    std::uint32_t id;\n" +
                        "};\n" +
                        "static_assert(sizeof(Header) == 8, \"unexpected padding\");\n" +
                        "static_assert(std::is_trivially_copyable_v<Header>);\n" +
                        "\n" +
                        "template <typename T>\n" +
                        "T half(T x) {\n" +
                        "    static_assert(std::is_arithmetic_v<T>, \"T must be a number\");\n" +
                        "    return x / 2;\n" +
                        "}\n" +
                        "\n" +
                        "int main() { return half(4) == 2 ? 0 : 1; }"
                    )
                    BodyText("Versions in C++: C++11 with a required message, C++17 made the message optional, and C++26 accepts a message built at compile time, not only a string literal.")
                    BodyText("Versions in C: C11 has the keyword _Static_assert, and <assert.h> defines static_assert as a macro for it. C23 makes static_assert a real keyword and the message optional.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "How Is static_assert Implemented?") {
                    BodyText("Inside the compiler itself. When the condition is false, the compiler reports an error and shows your message. No instructions or data are generated, so it costs nothing at runtime, NDEBUG has no effect on it, and debug and release builds are checked in the same way.")
                    BodyText("It cannot test runtime values:")
                    CodeBlock(
                        "void f(int n) {\n" +
                        "    // static_assert(n > 0);   // ERROR: n is not a constant\n" +
                        "    assert(n > 0);             // OK\n" +
                        "}"
                    )
                    BodyText("Inside a template, a condition that depends on T is checked when the template is instantiated with a real type. This allows a useful pattern:")
                    CodeBlock(
                        "template <typename T>\n" +
                        "void save(const T& value) {\n" +
                        "    if constexpr (std::is_arithmetic_v<T>) {\n" +
                        "        // ... write a number\n" +
                        "    } else {\n" +
                        "        static_assert(false, \"save(): unsupported type\");\n" +
                        "    }\n" +
                        "}"
                    )
                    BodyText("Older compilers rejected this static_assert(false) even if the branch was never used. The rule was changed as a defect report (CWG 2518). For older compilers write a condition that depends on T, such as sizeof(T) == 0.")
                    BodyText("Before C++11 people imitated it with an array of negative size, which does not compile:")
                    CodeBlock(
                        "#define OLD_STATIC_ASSERT(cond, name) \\\n" +
                        "    typedef char name[(cond) ? 1 : -1]\n" +
                        "\n" +
                        "OLD_STATIC_ASSERT(sizeof(int) == 4, int_must_be_4_bytes);"
                    )
                    BodyText("Boost offered this idea as BOOST_STATIC_ASSERT.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Is There Support in the STL?") {
                    BodyText("There is no std::assert. assert is a macro that C++ inherited from the C library, and macros do not belong to a namespace. static_assert is a keyword and needs no header.")
                    BodyText("What the standard library gives you is the conditions to test with static_assert: <type_traits> (is_same_v, is_base_of_v, is_trivially_copyable_v), <concepts> in C++20, and <limits>.")
                    CodeBlock(
                        "#include <concepts>\n" +
                        "#include <limits>\n" +
                        "#include <type_traits>\n" +
                        "\n" +
                        "struct Base { virtual ~Base() = default; };\n" +
                        "struct Derived : Base {};\n" +
                        "\n" +
                        "static_assert(std::is_base_of_v<Base, Derived>);\n" +
                        "static_assert(std::integral<long>);\n" +
                        "static_assert(std::numeric_limits<double>::is_iec559);\n" +
                        "\n" +
                        "int main() {}"
                    )
                    BodyText("The library implementations also have internal checks that you can switch on, for example for vector[i] out of range or *opt on an empty optional:")
                    CodeBlock(
                        "libstdc++ (GCC)\n" +
                        "  -D_GLIBCXX_ASSERTIONS  light checks\n" +
                        "  -D_GLIBCXX_DEBUG       heavy, changes ABI\n" +
                        "libc++ (Clang)\n" +
                        "  -D_LIBCPP_HARDENING_MODE=\n" +
                        "      _LIBCPP_HARDENING_MODE_FAST\n" +
                        "MSVC\n" +
                        "  _ITERATOR_DEBUG_LEVEL  on in Debug builds"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "C++26 Contracts") {
                    BodyText("C++26 adds contracts, a language-level relative of assert. They can also stand on the function declaration, where the caller can see them:")
                    CodeBlock(
                        "// C++26: needs a recent compiler\n" +
                        "int divide(int a, int b)\n" +
                        "    pre(b != 0)                    // the caller must ensure\n" +
                        "{\n" +
                        "    contract_assert(a >= 0);       // like assert, in the body\n" +
                        "    return a / b;\n" +
                        "}"
                    )
                    BodyText("There is also post(...) for the result. What happens on a violation is chosen when building, not by NDEBUG: ignore, observe (report and continue), enforce (report and terminate) or quick_enforce (terminate immediately).")
                    BodyText("contract_assert is a keyword, not a macro, so commas are no problem and the expression is still checked for valid syntax when ignored. Compiler support is new, so check yours before relying on it.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Which One Should I Use?") {
                    BodyText("Known at compile time (sizes, type properties, constants): static_assert. It is always the best choice when it is possible.")
                    BodyText("A programming error that should never happen: assert.")
                    BodyText("A programming error so serious that continuing is dangerous, also in release: an always-on CHECK.")
                    BodyText("Something that can really happen (missing file, bad input, lost connection): an exception, an error code, std::optional or std::expected. Not an assert.")
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
