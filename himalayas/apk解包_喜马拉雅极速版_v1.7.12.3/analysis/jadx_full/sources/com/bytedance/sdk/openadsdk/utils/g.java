package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, a> f2323a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static IListenerManager f2324b;

    public interface a {
        void a();

        void b();

        void c();
    }

    public static void a(String str, String str2, String str3, a aVar) {
        if (TextUtils.isEmpty(str) || aVar == null) {
            return;
        }
        a(str, aVar);
        TTDelegateActivity.a(str, str2, str3);
    }

    public static void a(String str, String str2, String str3, String str4, String str5, a aVar) {
        if (TextUtils.isEmpty(str) || aVar == null) {
            return;
        }
        a(str, aVar);
        TTDelegateActivity.a(str, str2, str3, str4, str5);
    }

    public static void a(String str) {
        a(str, 1);
    }

    public static void b(String str) {
        a(str, 2);
    }

    public static void c(String str) {
        a(str, 3);
    }

    public static void a(final String str, final a aVar) {
        if (TextUtils.isEmpty(str) || aVar == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.g.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        g.b().registerDialogListener(str, new com.bytedance.sdk.openadsdk.multipro.aidl.b.a(aVar));
                    } catch (Throwable unused) {
                    }
                }
            }).start();
        } else {
            f2323a.put(str, aVar);
        }
    }

    public static a d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f2323a.remove(str);
    }

    private static void a(final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.g.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        g.b().broadcastDialogListener(str, i);
                    } catch (Throwable unused) {
                    }
                }
            }).start();
            return;
        }
        a aVarD = d(str);
        if (aVarD == null) {
            return;
        }
        switch (i) {
            case 1:
                aVarD.a();
                break;
            case 2:
                aVarD.b();
                break;
            case 3:
                aVarD.c();
                break;
            default:
                aVarD.c();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IListenerManager b() {
        if (f2324b == null) {
            f2324b = com.bytedance.sdk.openadsdk.multipro.aidl.a.c.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(com.bytedance.sdk.openadsdk.core.n.a()).a(2));
        }
        return f2324b;
    }
}
