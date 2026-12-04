package com.ximalaya.ting.android.loginservice;

/* JADX INFO: loaded from: classes2.dex */
public class LoginHelper {
    public static String encryPsw(String str) {
        return LoginEncryptUtil.getInstance().encryptByPublicKeyNative(str);
    }
}
