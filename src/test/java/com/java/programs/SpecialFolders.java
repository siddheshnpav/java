package com.java.programs;

import com.sun.jna.platform.win32.Shell32;
import com.sun.jna.platform.win32.ShlObj;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.Native;

public class SpecialFolders {
    public static void main(String[] args) {
        char[] pszPath = new char[WinDef.MAX_PATH];
        Shell32.INSTANCE.SHGetFolderPath(null, ShlObj.CSIDL_DESKTOPDIRECTORY, null, ShlObj.SHGFP_TYPE_CURRENT, pszPath);
        System.out.println("Desktop: " + Native.toString(pszPath));

        Shell32.INSTANCE.SHGetFolderPath(null, ShlObj.CSIDL_PROGRAM_FILES, null, ShlObj.SHGFP_TYPE_CURRENT, pszPath);
        System.out.println("Program Files: " + Native.toString(pszPath));

        Shell32.INSTANCE.SHGetFolderPath(null, ShlObj.CSIDL_COMMON_APPDATA, null, ShlObj.SHGFP_TYPE_CURRENT, pszPath);
        System.out.println("Program Data: "+ Native.toString(pszPath));

        Shell32.INSTANCE.SHGetFolderPath(null, ShlObj.CSIDL_STARTUP, null, ShlObj.SHGFP_TYPE_CURRENT, pszPath);
        System.out.println("Startup: "+Native.toString(pszPath));
    }
}
