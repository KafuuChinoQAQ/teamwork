package com.alipay.sdk.app;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static EnumC0042a aBf = EnumC0042a.ONLINE;

    /* JADX INFO: renamed from: com.alipay.sdk.app.a$a, reason: collision with other inner class name */
    public enum EnumC0042a {
        ONLINE,
        SANDBOX
    }

    public static boolean uc() {
        return aBf == EnumC0042a.SANDBOX;
    }
}
