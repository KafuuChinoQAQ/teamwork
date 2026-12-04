package com.chuanglan.shanyan_sdk.c;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static boolean a(String str) {
        return str == null || "".equals(str) || str.trim().length() == 0;
    }

    public static boolean b(String str) {
        return (str == null || "null".equals(str) || "".equals(str)) ? false : true;
    }
}
