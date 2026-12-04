package com.cmcm.cmgame.utils;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static String a(String str, char[] cArr) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (!a(str.charAt(length), cArr)) {
                return str.substring(0, length + 1);
            }
        }
        return "";
    }

    private static boolean a(char c, char[] cArr) {
        for (char c2 : cArr) {
            if (c == c2) {
                return true;
            }
        }
        return false;
    }
}
