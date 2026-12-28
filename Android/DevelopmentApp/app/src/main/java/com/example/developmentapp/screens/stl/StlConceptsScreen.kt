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
fun StlConceptsScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "C++ — Concepts",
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
                SectionCard(title = "What Are Concepts?") {
                    BodyText("A concept is a named requirement on template arguments, checked by the compiler. It answers the question: which types may be used with this template?")
                    BodyText("Without concepts, template<typename T> accepts any type, and a wrong type fails somewhere deep inside the template. With a concept, the requirement is part of the declaration, and a wrong type is rejected at the call.")
                    CodeBlock(
                        "#include <concepts>\n" +
                        "\n" +
                        "template <std::integral T>       // T must be an integer type\n" +
                        "T gcd(T a, T b) {\n" +
                        "    while (b != 0) { T t = a % b; a = b; b = t; }\n" +
                        "    return a;\n" +
                        "}\n" +
                        "\n" +
                        "int main() {\n" +
                        "    int ok = gcd(12, 18);        // 6\n" +
                        "    // gcd(1.5, 2.5);            // ERROR: double is not integral\n" +
                        "    return ok == 6 ? 0 : 1;\n" +
                        "}"
                    )
                    BodyText("Technically a concept is a compile-time predicate: std::integral<int> is a constant expression of type bool with the value true.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "When Were They Added?") {
                    BodyText("Concepts are part of C++20. Compile with -std=c++20 (GCC, Clang) or /std:c++20 (MSVC).")
                    BodyText("The idea is much older. A larger design was planned for C++11 and was removed from the draft in 2009 because it was too complex. A smaller version was published as the Concepts Technical Specification in 2015, and a revised form of it went into C++20.")
                    BodyText("C++20 added the language keywords concept and requires, and the standard library concepts. General ones are in <concepts>, iterator ones in <iterator>, and range ones in <ranges>.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Four Ways to Use a Concept") {
                    BodyText("These declarations all require T to be an integral type. The first three mean the same for one parameter:")
                    CodeBlock(
                        "#include <concepts>\n" +
                        "\n" +
                        "// 1. In place of typename\n" +
                        "template <std::integral T>\n" +
                        "T twice1(T x) { return x * 2; }\n" +
                        "\n" +
                        "// 2. requires clause after the template header\n" +
                        "template <typename T> requires std::integral<T>\n" +
                        "T twice2(T x) { return x * 2; }\n" +
                        "\n" +
                        "// 3. Trailing requires clause\n" +
                        "template <typename T>\n" +
                        "T twice3(T x) requires std::integral<T> { return x * 2; }\n" +
                        "\n" +
                        "// 4. Constrained auto, the shortest form\n" +
                        "auto twice4(std::integral auto x) { return x * 2; }\n" +
                        "\n" +
                        "int main() {\n" +
                        "    std::integral auto r = twice1(4);  // also for variables\n" +
                        "    return r + twice2(1) + twice3(1) + twice4(1) == 14 ? 0 : 1;\n" +
                        "}"
                    )
                    BodyText("With form 4, two parameters written std::integral auto a, std::integral auto b may have two different types. Use form 1 if they must be the same type.")
                    BodyText("Combine requirements with && and ||. Concepts can also constrain classes and single member functions:")
                    CodeBlock(
                        "#include <concepts>\n" +
                        "#include <iostream>\n" +
                        "\n" +
                        "template <typename T>\n" +
                        "    requires std::integral<T> || std::floating_point<T>\n" +
                        "class Box {\n" +
                        "public:\n" +
                        "    explicit Box(T v) : value(v) {}\n" +
                        "    T get() const { return value; }\n" +
                        "    // exists only when T is an integer type\n" +
                        "    bool isEven() const requires std::integral<T> {\n" +
                        "        return value % 2 == 0;\n" +
                        "    }\n" +
                        "private:\n" +
                        "    T value;\n" +
                        "};\n" +
                        "\n" +
                        "int main() {\n" +
                        "    std::cout << Box<int>(4).isEven() << '\\n';\n" +
                        "    std::cout << Box<double>(1.5).get() << '\\n';\n" +
                        "    // Box<double>(1.5).isEven();   // ERROR\n" +
                        "}"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Writing Your Own Concept") {
                    BodyText("A requires expression lists code that must compile for the type. The code is only checked, never executed.")
                    CodeBlock(
                        "#include <concepts>\n" +
                        "#include <cstddef>\n" +
                        "#include <string>\n" +
                        "#include <type_traits>\n" +
                        "\n" +
                        "template <typename T>\n" +
                        "concept Container = requires(T c, const T cc) {\n" +
                        "    c.clear();                             // must compile\n" +
                        "    typename T::value_type;                // type must exist\n" +
                        "    { cc.size() } -> std::convertible_to<std::size_t>;\n" +
                        "    { cc.empty() } noexcept;               // must be noexcept\n" +
                        "    requires !std::is_const_v<T>;          // must be true\n" +
                        "};\n" +
                        "\n" +
                        "static_assert(Container<std::string>);\n" +
                        "static_assert(!Container<int>);\n" +
                        "\n" +
                        "int main() {}"
                    )
                    BodyText("The kinds of requirement, from top to bottom: a simple requirement, a type requirement, two compound requirements (result type, noexcept) and a nested requirement.")
                    BodyText("Common mistake: a line such as sizeof(T) == 4; inside a requires expression only checks that the comparison COMPILES, not that it is true. Write requires sizeof(T) == 4; to check the value.")
                    BodyText("A one-off requirement can be written in place, which gives the strange looking but correct requires requires. The first introduces the clause, the second starts the expression:")
                    CodeBlock(
                        "template <typename T>\n" +
                        "    requires requires(T a, T b) { a + b; }\n" +
                        "T sum(T a, T b) { return a + b; }"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "What Do They Provide?") {
                    BodyText("1. Clear errors. The compiler reports that the constraint was not satisfied at the call, instead of pages of errors from inside the template.")
                    BodyText("2. Self-documenting interfaces. The signature says what is required of the type.")
                    BodyText("3. Overloading on properties of types. If several overloads match, the MORE constrained one wins:")
                    CodeBlock(
                        "#include <iostream>\n" +
                        "#include <iterator>\n" +
                        "#include <list>\n" +
                        "#include <vector>\n" +
                        "\n" +
                        "template <std::input_iterator It>\n" +
                        "void step(It& it, int n) {\n" +
                        "    std::cout << \"one by one\\n\";\n" +
                        "    while (n-- > 0) ++it;\n" +
                        "}\n" +
                        "\n" +
                        "template <std::random_access_iterator It>\n" +
                        "void step(It& it, int n) {\n" +
                        "    std::cout << \"one jump\\n\";\n" +
                        "    it += n;\n" +
                        "}\n" +
                        "\n" +
                        "int main() {\n" +
                        "    std::vector<int> v{1, 2, 3};\n" +
                        "    std::list<int>   l{1, 2, 3};\n" +
                        "    auto a = v.begin();\n" +
                        "    auto b = l.begin();\n" +
                        "    step(a, 2);    // one jump\n" +
                        "    step(b, 2);    // one by one\n" +
                        "}"
                    )
                    BodyText("random_access_iterator is defined in terms of input_iterator, so the compiler knows it is the stricter one. This works only through named concepts. Two unrelated requirements that both match are ambiguous.")
                    BodyText("4. A readable replacement for SFINAE and enable_if:")
                    CodeBlock(
                        "// Before C++20\n" +
                        "template <typename T,\n" +
                        "          typename = std::enable_if_t<std::is_integral_v<T>>>\n" +
                        "T square(T x) { return x * x; }\n" +
                        "\n" +
                        "// C++20\n" +
                        "template <std::integral T>\n" +
                        "T square(T x) { return x * x; }"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Runtime, Compilation or Linking?") {
                    BodyText("Compilation only. The compiler checks the constraints when it chooses an overload and when it instantiates a template. By the time the linker runs, the decision has been made, and the linker does not check concepts.")
                    BodyText("There is no runtime cost: no code is generated for the check, no data is stored, and the machine code is the same as for an unconstrained template. A violation is always a compile error, never an exception or a crash.")
                    BodyText("Since a concept is a compile-time bool, you can use it in if constexpr and static_assert:")
                    CodeBlock(
                        "#include <concepts>\n" +
                        "#include <string>\n" +
                        "\n" +
                        "template <typename T>\n" +
                        "std::string kind(const T&) {\n" +
                        "    if constexpr (std::integral<T>)            return \"integer\";\n" +
                        "    else if constexpr (std::floating_point<T>) return \"floating\";\n" +
                        "    else                                       return \"other\";\n" +
                        "}\n" +
                        "\n" +
                        "static_assert(std::same_as<int, signed int>);\n" +
                        "\n" +
                        "int main() { return kind(5) == \"integer\" ? 0 : 1; }"
                    )
                    BodyText("Concepts look at types, not at values. They cannot check that a number is positive at runtime. Use a normal if or assert for that.")
                    BodyText("They also check syntax, not meaning. A type with an operator< that returns nonsense still satisfies the syntax. Requirements on meaning are documented, but it is the programmer who must respect them.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Concepts vs Virtual Interfaces and Rust Traits") {
                    BodyText("Virtual functions: the type must inherit from the base class, and the function is chosen at runtime through the vtable. You can keep different types in one container.")
                    BodyText("Concepts: no inheritance is needed, any type with the right operations fits, including int and types you did not write. The function is chosen at compile time and can be inlined.")
                    BodyText("Rust traits: a type must explicitly implement a trait, and a generic function may only use what its bounds promise. A C++ concept is satisfied automatically, and the template body is NOT checked against it: the body may use an operation the concept never mentioned, and that fails only for types that lack it.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Useful Standard Concepts") {
                    CodeBlock(
                        "<concepts>\n" +
                        "same_as<T, U>             exactly the same type\n" +
                        "derived_from<D, B>        D inherits from B\n" +
                        "convertible_to<From, To>  conversion exists\n" +
                        "integral, floating_point  number categories\n" +
                        "signed_integral, unsigned_integral\n" +
                        "default_initializable, copyable, movable\n" +
                        "equality_comparable       has == and !=\n" +
                        "totally_ordered           also has < > <= >=\n" +
                        "regular                   copyable, has ==\n" +
                        "invocable<F, Args...>     can be called\n" +
                        "predicate<F, Args...>     returns a bool\n" +
                        "\n" +
                        "<iterator>\n" +
                        "input_iterator, forward_iterator\n" +
                        "bidirectional_iterator, random_access_iterator\n" +
                        "contiguous_iterator\n" +
                        "\n" +
                        "<ranges>\n" +
                        "std::ranges::range, std::ranges::sized_range\n" +
                        "std::ranges::random_access_range"
                    )
                    BodyText("The std::ranges algorithms are constrained with these. That is why std::ranges::sort on a std::list says the iterator is not random access, instead of failing inside the sort code.")
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
