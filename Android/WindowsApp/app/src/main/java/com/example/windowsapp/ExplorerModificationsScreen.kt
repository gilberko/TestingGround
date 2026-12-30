package com.example.windowsapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.windowsapp.ui.theme.HackerGreen

@Composable
fun ExplorerModificationsScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "EXPLORER MODIFICATIONS",
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "─".repeat(28),
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader("HOW EXPLORER IS EXTENDED")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Windows Explorer (the shell) is extensible through COM shell extensions registered under HKEY_CLASSES_ROOT. The shell loads your COM object in-process and calls defined interfaces at the right moments — on a right-click, on a drag-drop, when drawing an icon, when reading a file's properties.\n\n" +
            "Context-menu entries (right-click options) are the most common extension, and come in three flavours: static registry verbs, the legacy IContextMenu handler, and the modern IExplorerCommand handler."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("SIMPLE (STATIC) VERBS — NO CODE")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The easiest way to add a right-click item is a registry verb — just a command line, no DLL. The shell substitutes the selected path for %1 (or %V):"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "; right-click a .txt file\n" +
            "HKCR\\txtfile\\shell\\MyTool\n" +
            "   (Default) = \"Process with MyTool\"\n" +
            "HKCR\\txtfile\\shell\\MyTool\\command\n" +
            "   (Default) = \"C:\\app\\mytool.exe\" \"%1\"\n\n" +
            "; targets for the different click surfaces:\n" +
            "HKCR\\*\\shell\\...                  any file\n" +
            "HKCR\\Directory\\shell\\...          a folder\n" +
            "HKCR\\Directory\\Background\\shell\\.. empty space in a folder\n" +
            "   command uses %V (the current folder path)"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Extras: an Icon value adds a glyph; an Extended value hides it unless Shift is held; a MultiSelectModel value controls how it behaves when many items are selected. Good for 'open my tool on this file'. Its limit: one static command — no dynamic text, no submenus, no 'only show for files bigger than X'."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("LEGACY HANDLER: IContextMenu")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "For dynamic menus you write an in-process COM server (a DLL) implementing IShellExtInit + IContextMenu, registered as a ContextMenuHandler:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "HKCR\\<progid>\\shellex\\ContextMenuHandlers\\MyExt\n" +
            "   (Default) = {YOUR-CLSID-GUID}\n\n" +
            "// the shell calls, in order:\n" +
            "IShellExtInit::Initialize(pidlFolder,\n" +
            "                          pDataObj, hKeyProgID)\n" +
            "IContextMenu::QueryContextMenu(hMenu, idx,\n" +
            "                          idCmdFirst, idCmdLast, flags)\n" +
            "IContextMenu::InvokeCommand(pici)  // user clicked\n" +
            "IContextMenu::GetCommandString(...) // status text"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "QueryContextMenu uses InsertMenu to add your items (IDs relative to idCmdFirst) and returns how many it added. InvokeCommand runs when the user picks one. Register under a specific ProgID, or under '*' for all files, or 'Directory' / 'Folder' for folders."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("KNOWING WHAT IS SELECTED")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The selection arrives in IShellExtInit::Initialize as the IDataObject (pDataObj). Read it with the CF_HDROP clipboard format, then enumerate the paths with DragQueryFile — this handles one item, many items, files and folders alike:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "STGMEDIUM stg; FORMATETC fe = {\n" +
            "    CF_HDROP, NULL, DVASPECT_CONTENT,\n" +
            "    -1, TYMED_HGLOBAL };\n\n" +
            "pDataObj->GetData(&fe, &stg);\n" +
            "HDROP hDrop = (HDROP)GlobalLock(stg.hGlobal);\n\n" +
            "UINT n = DragQueryFile(hDrop, 0xFFFFFFFF, 0, 0);\n" +
            "for (UINT i = 0; i < n; i++) {\n" +
            "    WCHAR path[MAX_PATH];\n" +
            "    DragQueryFile(hDrop, i, path, MAX_PATH);\n" +
            "    // path = one selected file OR folder\n" +
            "}\n" +
            "GlobalUnlock(stg.hGlobal);\n" +
            "ReleaseStgMedium(&stg);"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "pidlFolder (the first Initialize param) is non-NULL for the folder-background case — that is how you get the current folder when nothing is selected. Each returned path can be a file or a folder; call GetFileAttributes to tell them apart if you need to."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("MODERN WINDOWS 11: IExplorerCommand")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Windows 11's redesigned context menu does not load arbitrary legacy IContextMenu DLLs into Explorer. New items use an IExplorerCommand handler shipped in an MSIX or sparse package, declared in the AppxManifest:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "<!-- AppxManifest.xml -->\n" +
            "<desktop4:Extension\n" +
            "   Category=\"windows.fileExplorerContextMenus\">\n" +
            "  <desktop4:FileExplorerContextMenus>\n" +
            "    <desktop5:ItemType Type=\"*\">\n" +
            "      <desktop5:Verb Id=\"MyCmd\"\n" +
            "         Clsid=\"{YOUR-CLSID}\" />\n" +
            "    </desktop5:ItemType>\n" +
            "  </desktop4:FileExplorerContextMenus>\n" +
            "</desktop4:Extension>\n" +
            "<com:Extension Category=\"windows.comServer\"> ...\n\n" +
            "// implement:\n" +
            "IExplorerCommand::GetTitle / GetIcon / GetState\n" +
            "IExplorerCommand::Invoke(IShellItemArray* items,\n" +
            "                         IBindCtx* ctx)\n" +
            "IEnumExplorerCommand  // for submenus"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Here the selection is handed to you directly as an IShellItemArray in Invoke — call GetCount and GetItemAt, then GetDisplayName(SIGDN_FILESYSPATH) on each IShellItem. GetState lets you show/hide/grey the item dynamically, and IEnumExplorerCommand builds nested submenus.\n\n" +
            "Backward compatibility: existing IContextMenu handlers still work, but Windows 11 pushes them down into the 'Show more options' submenu (the old full menu, also reachable with Shift+F10)."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("WHAT ELSE YOU CAN DO FROM THE SHELL")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Context menus are one of many shell extension points — all COM, all registered under HKCR:\n\n" +
            "  - Invoke verbs programmatically with ShellExecuteEx (\"open\", \"print\", \"runas\", or your custom verb).\n" +
            "  - Drop target handlers (IDropTarget) — drag files onto your registered item.\n" +
            "  - Property handlers (IPropertyStore) — expose/edit a file type's metadata in the Details pane.\n" +
            "  - Thumbnail (IThumbnailProvider) and preview (IPreviewHandler) handlers for your file type.\n" +
            "  - Icon overlay handlers (IShellIconOverlayIdentifier) — the little badges (OneDrive/Git do this).\n" +
            "  - Copy hook handlers (ICopyHook) — veto or observe folder copy/move/rename/delete.\n" +
            "  - Infotip, data object, and namespace extensions (a whole virtual folder in Explorer).\n\n" +
            "These are the same interfaces Explorer itself consumes, which is why a shell extension feels built-in rather than bolted-on."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
