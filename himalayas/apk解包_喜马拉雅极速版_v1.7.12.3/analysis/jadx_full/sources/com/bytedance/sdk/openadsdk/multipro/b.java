package com.bytedance.sdk.openadsdk.multipro;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2267b;

    public static void a() {
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_info", "is_support_multi_process", (Boolean) true);
        f2266a = true;
        f2267b = true;
    }

    public static boolean b() {
        if (!f2267b) {
            f2266a = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_info", "is_support_multi_process", false);
            f2267b = true;
        }
        return f2266a;
    }
}
