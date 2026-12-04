package com.ximalaya.ting.android.xmutil;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static String getSystemProperty(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            d.e(e);
            return str2;
        }
    }
}
