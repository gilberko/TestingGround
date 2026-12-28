package com.example.developmentapp.screens

import androidx.compose.foundation.lazy.LazyListScope

/** The cards of the Tries tab on the Data Structures screen. */
internal fun LazyListScope.trieItems() {
    item {
        SectionCard(title = "What Is a Trie?") {
            BodyText("A trie, also called a prefix tree, is a tree for storing words (or any sequences). Each step down the tree adds one character, so a path from the root spells a prefix. Words that begin the same way share the same path.")
            BodyText("The node does not store the word. The word is the PATH to the node. Each node only needs its children and a flag that says \"a word ends here\".")
            CodeBlock(
                "Words: car, card, care, dog\n" +
                "*  a word ends here\n" +
                "\n" +
                "            (root)\n" +
                "           /      \\\n" +
                "          c        d\n" +
                "          |        |\n" +
                "          a        o\n" +
                "          |        |\n" +
                "          r*       g*\n" +
                "         / \\\n" +
                "        d*  e*"
            )
            BodyText("The flag is necessary: \"car\" is a word although the path continues to \"card\", while \"ca\" is only a prefix.")
            BodyText("The name comes from the middle of the word \"retrieval\". It is usually pronounced like \"try\", to avoid confusion with \"tree\".")
        }
    }
    item {
        SectionCard(title = "How to Build and Maintain It") {
            BodyText("Insert: start at the root and follow the characters. Create the nodes that are missing, and mark the last node as a word.")
            BodyText("Search: follow the characters. If one is missing, the word is not there. At the end, check the flag.")
            BodyText("Prefix search: the same, but without checking the flag. All words below that node begin with the prefix.")
            BodyText("Delete: remove the flag from the last node. Then, going back up, delete each node that has no children and is not the end of another word. This keeps the tree from filling up with dead branches.")
            CodeBlock(
                "#include <iostream>\n" +
                "#include <map>\n" +
                "#include <memory>\n" +
                "#include <string>\n" +
                "#include <vector>\n" +
                "\n" +
                "class Trie {\n" +
                "    struct Node {\n" +
                "        std::map<char, std::unique_ptr<Node>> children;\n" +
                "        bool isWord = false;\n" +
                "    };\n" +
                "    Node root;\n" +
                "\n" +
                "    // Follows the text. nullptr if the path does not exist.\n" +
                "    const Node* walk(const std::string& text) const {\n" +
                "        const Node* node = &root;\n" +
                "        for (char c : text) {\n" +
                "            auto it = node->children.find(c);\n" +
                "            if (it == node->children.end()) return nullptr;\n" +
                "            node = it->second.get();\n" +
                "        }\n" +
                "        return node;\n" +
                "    }\n" +
                "\n" +
                "    static void collect(const Node& node, std::string& path,\n" +
                "                        std::vector<std::string>& out) {\n" +
                "        if (node.isWord) out.push_back(path);\n" +
                "        for (const auto& [c, child] : node.children) {\n" +
                "            path.push_back(c);\n" +
                "            collect(*child, path, out);\n" +
                "            path.pop_back();\n" +
                "        }\n" +
                "    }\n" +
                "\n" +
                "    // Returns true if this node is no longer needed.\n" +
                "    static bool removeFrom(Node& node, const std::string& word,\n" +
                "                           std::size_t i) {\n" +
                "        if (i == word.size()) {\n" +
                "            node.isWord = false;\n" +
                "        } else {\n" +
                "            auto it = node.children.find(word[i]);\n" +
                "            if (removeFrom(*it->second, word, i + 1))\n" +
                "                node.children.erase(it);      // frees the child\n" +
                "        }\n" +
                "        return !node.isWord && node.children.empty();\n" +
                "    }\n" +
                "\n" +
                "public:\n" +
                "    void insert(const std::string& word) {\n" +
                "        Node* node = &root;\n" +
                "        for (char c : word) {\n" +
                "            auto& child = node->children[c];\n" +
                "            if (!child) child = std::make_unique<Node>();\n" +
                "            node = child.get();\n" +
                "        }\n" +
                "        node->isWord = true;\n" +
                "    }\n" +
                "\n" +
                "    bool contains(const std::string& word) const {\n" +
                "        const Node* node = walk(word);\n" +
                "        return node && node->isWord;\n" +
                "    }\n" +
                "\n" +
                "    bool startsWith(const std::string& prefix) const {\n" +
                "        return walk(prefix) != nullptr;\n" +
                "    }\n" +
                "\n" +
                "    std::vector<std::string> wordsWith(std::string prefix) const {\n" +
                "        std::vector<std::string> out;\n" +
                "        if (const Node* node = walk(prefix))\n" +
                "            collect(*node, prefix, out);\n" +
                "        return out;                           // sorted\n" +
                "    }\n" +
                "\n" +
                "    bool remove(const std::string& word) {\n" +
                "        if (!contains(word)) return false;\n" +
                "        removeFrom(root, word, 0);\n" +
                "        return true;\n" +
                "    }\n" +
                "};\n" +
                "\n" +
                "int main() {\n" +
                "    Trie t;\n" +
                "    for (const char* w : {\"car\", \"card\", \"care\", \"dog\"})\n" +
                "        t.insert(w);\n" +
                "\n" +
                "    std::cout << t.contains(\"car\") << '\\n';    // 1\n" +
                "    std::cout << t.contains(\"ca\") << '\\n';     // 0\n" +
                "    std::cout << t.startsWith(\"ca\") << '\\n';   // 1\n" +
                "\n" +
                "    for (const auto& w : t.wordsWith(\"car\"))\n" +
                "        std::cout << w << ' ';                 // car card care\n" +
                "    std::cout << '\\n';\n" +
                "\n" +
                "    t.remove(\"card\");      // deletes only the node 'd'\n" +
                "    t.remove(\"dog\");       // deletes d, o and g\n" +
                "}"
            )
            BodyText("unique_ptr frees a whole branch when its parent entry is erased. A trie needs no rebalancing: its shape depends only on the words, not on the order in which they were inserted.")
        }
    }
    item {
        SectionCard(title = "How Fast Is It, and What Does It Cost?") {
            BodyText("L is the length of the word and N is the number of words stored:")
            CodeBlock(
                "                 Trie     Hash map  Balanced tree\n" +
                "Search           O(L)     O(L) avg  O(L log N)\n" +
                "Insert, delete   O(L)     O(L) avg  O(L log N)\n" +
                "Words by prefix  natural  scan all  possible\n" +
                "Sorted order     yes      no        yes\n" +
                "Memory           high     medium    medium"
            )
            BodyText("The time does not depend on how many words are stored. A hash map also needs O(L), because it must read the whole word to calculate the hash.")
            BodyText("(These are the costs with a fixed-size child array. The std::map in our code adds a small search among the children of each node.)")
            BodyText("In practice a hash map is often FASTER for simple lookups. A trie jumps from node to node in memory, and each jump can be a cache miss.")
            BodyText("Memory is the main weakness. With an array of 26 pointers for the letters a to z, each node takes over 200 bytes on a 64-bit system, and most of the pointers are empty. A map or a small sorted array per node saves memory and is a little slower.")
        }
    }
    item {
        SectionCard(title = "Common Variants") {
            BodyText("Radix tree (compressed trie, Patricia trie): a chain of nodes with a single child is joined into one node that holds several characters. Far fewer nodes. Most real systems use this form.")
            CodeBlock(
                "Trie:          r - o - m - a - n - e*\n" +
                "                               |\n" +
                "                               u - s*\n" +
                "\n" +
                "Radix tree:    \"roman\" --- \"e\"*\n" +
                "                    \\----- \"us\"*"
            )
            BodyText("Bitwise trie: each step is one bit or a few bits of a number. Used for IP addresses and integer keys.")
            BodyText("Ternary search tree: each node has three children (smaller, equal, larger). Less memory than an array per node.")
            BodyText("DAWG: words also share common ENDINGS, so a dictionary that does not change becomes very small.")
            BodyText("Aho-Corasick: a trie with extra links that finds many words in a text in one pass. Used in malware scanners and intrusion detection.")
        }
    }
    item {
        SectionCard(title = "Where Are Tries Used? Are They Common?") {
            BodyText("Autocomplete: type \"car\" and get card, care, career. Usually each node also stores a score, to show popular words first.")
            BodyText("Spell checking and word games: stop as soon as no word begins with these letters.")
            BodyText("IP routing: a router must find the LONGEST prefix that matches an address. The Linux kernel stores its IPv4 routing table in a compressed trie (LC-trie).")
            BodyText("Operating systems: the Linux page cache finds the pages of a file with the XArray, which is a radix tree inside.")
            BodyText("Ethereum keeps its state in a Merkle Patricia trie, where each node is also protected by a hash.")
            BodyText("Old phones: T9 text input, where 2-2-7 could mean \"car\" or \"bar\".")
            BodyText("Web frameworks: many URL routers match paths such as /users/:id with a radix tree.")
            BodyText("Are they common? Inside systems software, search and networking: yes. In everyday application code: not very. The standard libraries of C++, Java and Python do not include one, and for a plain \"is this word in the set\" a hash set is simpler and usually faster.")
            BodyText("Rule of thumb: choose a trie when you need questions about PREFIXES. For a few thousand words that do not change, a sorted array with binary search also answers prefix questions, with much less memory. Tries are also a popular interview question.")
        }
    }
}
