package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class p {
    public static JSONArray a(final Context context, ExecutorService executorService) {
        if (!com.bytedance.sdk.openadsdk.core.n.h().J() || !com.bytedance.sdk.openadsdk.core.h.b().c().alist() || !com.bytedance.sdk.openadsdk.core.i.i.d() || !d(context)) {
            return null;
        }
        executorService.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.p.1
            @Override // java.lang.Runnable
            public void run() {
                p.c(context);
            }
        });
        return b(context);
    }

    private static JSONArray b(Context context) {
        try {
            String strB = com.bytedance.sdk.openadsdk.core.d.a(context).b("install_app_incremental_string", (String) null);
            if (!TextUtils.isEmpty(strB)) {
                return new JSONArray((Collection) a(strB));
            }
        } catch (Throwable th) {
            t.a("InstallAppUtils", "getCacheIncrementalApps error: ", th);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context) {
        try {
            List<String> listA = com.bytedance.sdk.openadsdk.core.i.b.a().a(context);
            if (listA != null && !listA.isEmpty()) {
                List<String> listA2 = a(com.bytedance.sdk.openadsdk.core.d.a(context).b("install_app_string", (String) null));
                a(context, a(listA));
                if (listA2 != null && !listA2.isEmpty()) {
                    listA.removeAll(listA2);
                }
                b(context, a(listA));
            }
        } catch (Exception e) {
            t.a("InstallAppUtils", "loadIncrementInstallApps error: ", e);
        }
    }

    private static void a(Context context, String str) {
        com.bytedance.sdk.openadsdk.core.d.a(context).a("install_app_string", str);
    }

    private static void b(Context context, String str) {
        com.bytedance.sdk.openadsdk.core.d dVarA = com.bytedance.sdk.openadsdk.core.d.a(context);
        dVarA.a("install_app_incremental_string", str);
        dVarA.a("apptime", System.currentTimeMillis());
    }

    private static boolean d(Context context) {
        long jLongValue = com.bytedance.sdk.openadsdk.core.d.a(context).b("apptime", -1L).longValue();
        return jLongValue == -1 || System.currentTimeMillis() - jLongValue > 43200000;
    }

    private static List<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Arrays.asList(str.split(Constants.ACCEPT_TIME_SEPARATOR_SP));
    }

    private static String a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i != list.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString().trim();
    }
}
