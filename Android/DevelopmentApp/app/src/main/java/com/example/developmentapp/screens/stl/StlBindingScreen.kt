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
fun StlBindingScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "C++ — Binding",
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
                SectionCard(title = "What Does Binding Mean?") {
                    BodyText("Binding takes a function and some of its arguments, and gives you a NEW callable object with those arguments already filled in. You call the new object later with only the arguments that are still missing. The general name for this is partial application.")
                    BodyText("The binder is an ordinary object. It stores a copy of the function (or pointer to it) and a copy of each bound argument. Nothing is called at the moment of binding.")
                    BodyText("Typical uses: callbacks, passing a member function together with its object to a thread or an event loop, and adapting a function to the signature an algorithm expects.")
                    CodeBlock(
                        "#include <functional>\n" +
                        "\n" +
                        "int add(int a, int b) { return a + b; }\n" +
                        "\n" +
                        "int main() {\n" +
                        "    using namespace std::placeholders;   // _1, _2, _3 ...\n" +
                        "\n" +
                        "    auto add10 = std::bind(add, 10, _1); // a = 10, b = missing\n" +
                        "    int r = add10(5);                    // add(10, 5) == 15\n" +
                        "    return r == 15 ? 0 : 1;\n" +
                        "}"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Binding Parameters: How Do I Call the New Function?") {
                    BodyText("A placeholder says where an argument of the NEW call goes. _1 is the first argument you pass to the binder, _2 is the second, and so on. The position in the bind list is the parameter of the ORIGINAL function.")
                    CodeBlock(
                        "void f(int a, int b, int c);\n" +
                        "\n" +
                        "What you bind         Call     What runs\n" +
                        "bind(f, _1, _2, _3)   g(1,2,3) f(1, 2, 3)\n" +
                        "bind(f, 10, _1, _2)   g(1,2)   f(10, 1, 2)\n" +
                        "bind(f, _1, 20, _2)   g(1,2)   f(1, 20, 2)\n" +
                        "bind(f, 10, 20, _1)   g(1)     f(10, 20, 1)\n" +
                        "bind(f, 10, 20, 30)   g()      f(10, 20, 30)\n" +
                        "bind(f, _3, _2, _1)   g(1,2,3) f(3, 2, 1)\n" +
                        "bind(f, _1, _1, _1)   g(7)     f(7, 7, 7)"
                    )
                    BodyText("So count the placeholders: the highest placeholder number is the number of arguments you must pass. If everything is bound, call it with empty parentheses.")
                    BodyText("Surprise: std::bind silently ignores extra arguments. If g needs one argument, g(1, 2, 3) also compiles, and 2 and 3 are thrown away. This can hide mistakes.")
                    BodyText("The exact type of a binder is unspecified, so keep it in auto, or in std::function when you need a type you can name:")
                    CodeBlock(
                        "#include <functional>\n" +
                        "#include <iostream>\n" +
                        "\n" +
                        "void show(int a, int b, int c) {\n" +
                        "    std::cout << a << ' ' << b << ' ' << c << '\\n';\n" +
                        "}\n" +
                        "\n" +
                        "int main() {\n" +
                        "    using namespace std::placeholders;\n" +
                        "\n" +
                        "    auto g = std::bind(show, 10, _1, _2);\n" +
                        "    g(1, 2);                              // 10 1 2\n" +
                        "\n" +
                        "    std::function<void(int)> h = std::bind(show, 10, 20, _1);\n" +
                        "    h(3);                                 // 10 20 3\n" +
                        "\n" +
                        "    std::function<void()> all = std::bind(show, 1, 2, 3);\n" +
                        "    all();                                // 1 2 3\n" +
                        "}"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Binding a Member Function") {
                    BodyText("A member function has a hidden first parameter: the object. So the first bound argument after &Class::method is the object. It can be the object itself, a pointer, std::ref, or a smart pointer.")
                    CodeBlock(
                        "#include <functional>\n" +
                        "#include <iostream>\n" +
                        "#include <memory>\n" +
                        "\n" +
                        "struct Counter {\n" +
                        "    int total = 0;\n" +
                        "    void add(int n) { total += n; }\n" +
                        "};\n" +
                        "\n" +
                        "int main() {\n" +
                        "    using namespace std::placeholders;\n" +
                        "    Counter c;\n" +
                        "\n" +
                        "    auto byCopy = std::bind(&Counter::add, c, _1);\n" +
                        "    auto byPtr  = std::bind(&Counter::add, &c, _1);\n" +
                        "    auto byRef  = std::bind(&Counter::add, std::ref(c), _1);\n" +
                        "\n" +
                        "    byCopy(5);   // changes the COPY inside byCopy\n" +
                        "    byPtr(5);    // changes c\n" +
                        "    byRef(5);    // changes c\n" +
                        "    std::cout << c.total << '\\n';   // 10, not 15\n" +
                        "\n" +
                        "    auto sp = std::make_shared<Counter>();\n" +
                        "    auto byShared = std::bind(&Counter::add, sp, _1);\n" +
                        "    byShared(7);\n" +
                        "    std::cout << sp->total << '\\n'; // 7\n" +
                        "}"
                    )
                    BodyText("You can leave the object open as well: bind(&Counter::add, _1, 5) gives a function you call with the object.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "If We Bind an Object, Does It Stay Alive?") {
                    BodyText("The rule: the binder owns exactly what it stores. It stores a copy of whatever you passed. So the answer depends on what you passed.")
                    CodeBlock(
                        "You bind        Binder holds      Kept alive?\n" +
                        "obj             its own copy      the copy, yes\n" +
                        "std::move(obj)  the moved object  Yes, owns it\n" +
                        "&obj            a raw pointer     NO\n" +
                        "std::ref(obj)   a reference       NO\n" +
                        "this            a raw pointer     NO\n" +
                        "shared_ptr      a shared_ptr      YES, original\n" +
                        "weak_ptr        a weak_ptr        NO, can check\n" +
                        "unique_ptr      the unique_ptr    Yes, sole owner"
                    )
                    BodyText("Binding a plain object keeps the COPY alive, not the original. Changes made through the binder are not seen in the original.")
                    BodyText("Binding &obj, std::ref(obj) or this does not extend any lifetime. If the object is destroyed first, calling the binder is undefined behavior:")
                    CodeBlock(
                        "std::function<void(int)> makeBroken() {\n" +
                        "    Counter local;\n" +
                        "    return std::bind(&Counter::add, &local, _1);\n" +
                        "}   // local is destroyed here\n" +
                        "\n" +
                        "auto f = makeBroken();\n" +
                        "f(1);      // UNDEFINED BEHAVIOR: dangling pointer"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "What About shared_ptr?") {
                    BodyText("Binding a shared_ptr copies the shared_ptr into the binder, so the reference count goes up by one. The object lives at least as long as the binder, and every copy of the binder adds another owner. When the last binder and the last outside shared_ptr are gone, the object is destroyed.")
                    CodeBlock(
                        "#include <functional>\n" +
                        "#include <iostream>\n" +
                        "#include <memory>\n" +
                        "\n" +
                        "struct Job {\n" +
                        "    void run() { std::cout << \"running\\n\"; }\n" +
                        "    ~Job()     { std::cout << \"destroyed\\n\"; }\n" +
                        "};\n" +
                        "\n" +
                        "int main() {\n" +
                        "    std::function<void()> callback;\n" +
                        "    {\n" +
                        "        auto job = std::make_shared<Job>();\n" +
                        "        callback = std::bind(&Job::run, job);\n" +
                        "        std::cout << job.use_count() << '\\n';  // 2\n" +
                        "    }                       // job goes away, count is now 1\n" +
                        "    callback();             // safe: prints \"running\"\n" +
                        "    callback = nullptr;     // count 0: prints \"destroyed\"\n" +
                        "}"
                    )
                    BodyText("Bind the shared_ptr itself. Binding job.get() stores a raw pointer and protects nothing.")
                    BodyText("Danger, reference cycles: if an object stores a callback that holds a shared_ptr to that same object, the count never reaches zero and the object leaks.")
                    CodeBlock(
                        "struct Button {\n" +
                        "    std::function<void()> onClick;\n" +
                        "    void click() {}\n" +
                        "};\n" +
                        "auto b = std::make_shared<Button>();\n" +
                        "b->onClick = std::bind(&Button::click, b);  // LEAK: b owns b"
                    )
                    BodyText("The fix is a weak_ptr with a lambda. std::bind cannot call a method through a weak_ptr, because somebody has to call lock() and check the result:")
                    CodeBlock(
                        "std::weak_ptr<Button> weak = b;\n" +
                        "b->onClick = [weak] {\n" +
                        "    if (auto strong = weak.lock())  // still alive?\n" +
                        "        strong->click();            // alive during the call\n" +
                        "};"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Binding this in Asynchronous Code") {
                    BodyText("When an object registers itself as a callback that runs later, binding this is dangerous because the object may be gone by then. Derive from std::enable_shared_from_this and bind shared_from_this() instead.")
                    CodeBlock(
                        "#include <functional>\n" +
                        "#include <memory>\n" +
                        "\n" +
                        "struct Session : std::enable_shared_from_this<Session> {\n" +
                        "    void onData(int bytes) { received += bytes; }\n" +
                        "\n" +
                        "    std::function<void(int)> makeCallback() {\n" +
                        "        using namespace std::placeholders;\n" +
                        "        return std::bind(&Session::onData,\n" +
                        "                         shared_from_this(), _1);\n" +
                        "    }\n" +
                        "    int received = 0;\n" +
                        "};\n" +
                        "\n" +
                        "int main() {\n" +
                        "    auto s  = std::make_shared<Session>();\n" +
                        "    auto cb = s->makeCallback();\n" +
                        "    s.reset();     // the session is still alive inside cb\n" +
                        "    cb(100);       // safe\n" +
                        "}"
                    )
                    BodyText("The object must already be owned by a shared_ptr. Otherwise shared_from_this() throws std::bad_weak_ptr (guaranteed since C++17), so do not call it in the constructor.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Binding a unique_ptr") {
                    BodyText("A unique_ptr cannot be copied, so it must be moved into the binder. The binder then becomes the only owner and is itself move-only.")
                    BodyText("std::function requires a copyable callable, so it cannot store such a binder. Use auto, or std::move_only_function (C++23).")
                    CodeBlock(
                        "#include <functional>\n" +
                        "#include <memory>\n" +
                        "#include <utility>\n" +
                        "\n" +
                        "struct Task { int id = 1; int run() { return id; } };\n" +
                        "\n" +
                        "int main() {\n" +
                        "    auto p = std::make_unique<Task>();\n" +
                        "    auto f = std::bind(&Task::run, std::move(p)); // p is null now\n" +
                        "    int id = f();                                 // OK\n" +
                        "\n" +
                        "    // std::function<int()> g = std::move(f);     // ERROR\n" +
                        "    return id == 1 ? 0 : 1;\n" +
                        "}"
                    )
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "The Variants and When They Were Added") {
                    CodeBlock(
                        "Name                  Added  Purpose\n" +
                        "bind1st, bind2nd      C++98  bind one of two\n" +
                        "bind, placeholders    C++11  general binding\n" +
                        "mem_fn                C++11  method -> callable\n" +
                        "function              C++11  store a callable\n" +
                        "ref, cref             C++11  bind by reference\n" +
                        "not_fn                C++17  negate a predicate\n" +
                        "bind_front            C++20  fix FIRST arguments\n" +
                        "bind_back             C++23  fix LAST arguments\n" +
                        "move_only_function    C++23  store move-only\n" +
                        "copyable_function     C++26  better function\n" +
                        "function_ref          C++26  does not own\n" +
                        "bind_front<f>(...)    C++26  f fixed when compiled"
                    )
                    BodyText("bind1st and bind2nd were deprecated in C++11 and removed in C++17. Lambdas (C++11, generic in C++14) are a language feature and not part of this list, but they do the same job.")
                    BodyText("std::function_ref does not own the callable, so it never keeps anything alive. Use it for parameters, not for storing.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "bind_front and bind_back") {
                    BodyText("These are simpler and safer than std::bind. There are no placeholders: bound arguments go first (or last), and everything you pass in the call fills the rest. All call arguments are forwarded, so passing too many is a compile error instead of being ignored.")
                    CodeBlock(
                        "#include <functional>\n" +
                        "#include <iostream>\n" +
                        "#include <memory>\n" +
                        "#include <string>\n" +
                        "\n" +
                        "void logLine(const std::string& level, int code,\n" +
                        "             const std::string& text) {\n" +
                        "    std::cout << level << ' ' << code << ' ' << text << '\\n';\n" +
                        "}\n" +
                        "\n" +
                        "struct Printer {\n" +
                        "    void print(int copies) { std::cout << copies << '\\n'; }\n" +
                        "};\n" +
                        "\n" +
                        "int main() {\n" +
                        "    auto error = std::bind_front(logLine, \"ERROR\");\n" +
                        "    error(404, \"not found\");          // logLine(\"ERROR\", 404, ...)\n" +
                        "\n" +
                        "    auto error500 = std::bind_front(logLine, \"ERROR\", 500);\n" +
                        "    error500(\"server failed\");\n" +
                        "\n" +
                        "    auto p  = std::make_shared<Printer>();\n" +
                        "    auto pr = std::bind_front(&Printer::print, p);  // p kept alive\n" +
                        "    pr(3);\n" +
                        "}"
                    )
                    CodeBlock(
                        "// C++23: fix the last argument\n" +
                        "auto half = std::bind_back(std::divides<>{}, 2);\n" +
                        "half(10);      // 10 / 2 == 5"
                    )
                    BodyText("The lifetime rules are the same as for std::bind: values are copied, and std::ref or a raw pointer does not keep the object alive.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "Common Pitfalls") {
                    BodyText("1. Arguments are copied. bind(f, x) stores the value x had when you bound it. For a parameter of type int&, the function changes the stored copy, not x. Use std::ref(x) if you really want x.")
                    CodeBlock(
                        "#include <functional>\n" +
                        "\n" +
                        "void inc(int& n) { ++n; }\n" +
                        "\n" +
                        "int main() {\n" +
                        "    int x = 0;\n" +
                        "    auto a = std::bind(inc, x);\n" +
                        "    a();                              // x is still 0\n" +
                        "    auto b = std::bind(inc, std::ref(x));\n" +
                        "    b();                              // x is 1\n" +
                        "    return x == 1 ? 0 : 1;\n" +
                        "}"
                    )
                    BodyText("2. Overloaded functions are ambiguous. The compiler cannot know which one you mean, so you need a cast such as static_cast<int(*)(int)>(f), or a lambda.")
                    BodyText("3. Default arguments are lost. The binder calls through a function pointer, so you must supply every parameter.")
                    BodyText("4. Nested binds are evaluated first. bind(f, bind(g, _1)) calls f(g(x)). It does not pass g's binder to f as a callable.")
                    BodyText("5. A bound argument that is itself a temporary string pointer, reference or string_view can dangle, like any other pointer.")
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item {
                SectionCard(title = "bind or Lambda?") {
                    BodyText("A lambda can do everything std::bind does, and is usually the better choice: it is easier to read, handles overloads and default arguments, makes copies and references visible in the capture list, and is easier for the compiler to inline.")
                    CodeBlock(
                        "auto a = std::bind(&Session::onData, session, _1);\n" +
                        "\n" +
                        "auto b = std::bind_front(&Session::onData, session);\n" +
                        "\n" +
                        "auto c = [session](int bytes) { session->onData(bytes); };"
                    )
                    BodyText("All three keep the session alive if session is a shared_ptr. With a lambda the lifetime rule is easy to see: [session] copies the shared_ptr, [&session] does not and may dangle, [this] is a raw pointer, and [self = shared_from_this()] keeps the object alive.")
                    BodyText("Recommendation: a lambda by default, bind_front for simply fixing the first arguments or an object and its method, and std::bind mostly for reading older code.")
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
