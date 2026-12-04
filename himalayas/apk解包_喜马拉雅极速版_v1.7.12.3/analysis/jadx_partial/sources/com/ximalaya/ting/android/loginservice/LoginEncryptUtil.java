package com.ximalaya.ting.android.loginservice;

import android.content.Context;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class LoginEncryptUtil {
    public native String encryptByPublicKeyNative(String str);

    public native String getLoginParamsSign(Context context, boolean z, String str);

    static {
        System.loadLibrary("login_encrypt");
    }

    private static class Holder {
        private static final LoginEncryptUtil instance = new LoginEncryptUtil();

        private Holder() {
        }
    }

    public static LoginEncryptUtil getInstance() {
        return Holder.instance;
    }

    public String createLoginParamSign(Context context, boolean z, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        TreeMap treeMap = new TreeMap(map);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : treeMap.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append((String) entry.getValue());
            sb.append("&");
        }
        return getLoginParamsSign(context, z, sb.toString());
    }
}
