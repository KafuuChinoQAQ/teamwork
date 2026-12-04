package com.bytedance.sdk.openadsdk.downloadnew;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.i.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.downloadnew.a.b;
import com.bytedance.sdk.openadsdk.downloadnew.a.c;
import com.bytedance.sdk.openadsdk.downloadnew.a.d;
import com.bytedance.sdk.openadsdk.downloadnew.core.ExitInstallListener;
import com.bytedance.sdk.openadsdk.utils.t;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static com.bytedance.sdk.openadsdk.downloadnew.core.a a(Context context, k kVar, String str) {
        return new b(context, kVar, str);
    }

    public static com.bytedance.sdk.openadsdk.downloadnew.core.b b(Context context, k kVar, String str) {
        return new com.bytedance.sdk.openadsdk.downloadnew.a.a(context, kVar, str);
    }

    public static com.bytedance.sdk.openadsdk.downloadnew.core.a a(Context context, String str, String str2) {
        return new c(context, str, str2);
    }

    public static boolean a(Context context, final ExitInstallListener exitInstallListener) {
        l lVarH = n.h();
        if (lVarH != null ? lVarH.u() : true) {
            return com.ss.android.downloadlib.a.a.a.Cu().a(context, false, new com.ss.android.downloadlib.a.a.a.InterfaceC0126a() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.1
                @Override // com.ss.android.downloadlib.a.a.a.InterfaceC0126a
                public void a() {
                    ExitInstallListener exitInstallListener2 = exitInstallListener;
                    if (exitInstallListener2 != null) {
                        exitInstallListener2.onExitInstall();
                    }
                }
            });
        }
        return false;
    }

    public static String a() {
        try {
            return d.d().e();
        } catch (Exception e) {
            t.a("TTDownloadFactory", "get download sdk version error", e);
            return "0.0.0";
        }
    }
}
