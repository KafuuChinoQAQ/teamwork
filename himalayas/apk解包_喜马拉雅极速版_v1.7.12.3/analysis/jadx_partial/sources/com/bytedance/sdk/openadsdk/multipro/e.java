package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.n;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f2280a = "com.bytedance.openadsdk";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f2281b = "content://" + f2280a + ".TTMultiProvider";

    static {
        a();
    }

    public static void a() {
        if (n.a() != null) {
            f2280a = n.a().getPackageName();
            f2281b = "content://" + f2280a + ".TTMultiProvider";
        }
    }
}
