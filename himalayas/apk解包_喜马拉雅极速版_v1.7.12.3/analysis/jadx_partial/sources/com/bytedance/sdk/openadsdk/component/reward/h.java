package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1540b;

    h(Context context, String str) {
        this.f1540b = context;
        this.f1539a = TextUtils.isEmpty(str) ? "" : str;
    }

    private Context b() {
        Context context = this.f1540b;
        return context == null ? n.a() : context;
    }

    private SharedPreferences f(String str) {
        try {
            if (b() != null) {
                return b().getSharedPreferences(str, 0);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private String g(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
        return this.f1539a + "_cache_" + str;
    }

    private String c() {
        return this.f1539a + "_adslot";
    }

    private String d() {
        return this.f1539a + "_adslot_preload";
    }

    String a(String str) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                return com.bytedance.sdk.openadsdk.multipro.d.a.b(g(str), "material_data", (String) null);
            }
            return f(g(str)).getString("material_data", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    long b(String str) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                return com.bytedance.sdk.openadsdk.multipro.d.a.a(g(str), "create_time", 0L);
            }
            return f(g(str)).getLong("create_time", 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    boolean c(String str) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                return com.bytedance.sdk.openadsdk.multipro.d.a.a(g(str), "has_played", true);
            }
            return f(g(str)).getBoolean("has_played", true);
        } catch (Throwable unused) {
            return true;
        }
    }

    void a(String str, String str2) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(g(str), "has_played", (Boolean) false);
                com.bytedance.sdk.openadsdk.multipro.d.a.a(g(str), "create_time", Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.multipro.d.a.a(g(str), "material_data", str2);
                return;
            }
            f(g(str)).edit().putBoolean("has_played", false).putLong("create_time", System.currentTimeMillis()).putString("material_data", str2).apply();
        } catch (Throwable unused) {
        }
    }

    void d(String str) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(g(str));
            } else {
                f(g(str)).edit().clear().apply();
            }
        } catch (Throwable unused) {
        }
    }

    AdSlot e(String str) {
        String string;
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                string = com.bytedance.sdk.openadsdk.multipro.d.a.b(c(), str, (String) null);
            } else {
                string = f(c()).getString(str, null);
            }
            return ae.a(string);
        } catch (Throwable unused) {
            return null;
        }
    }

    void a(AdSlot adSlot) {
        if (adSlot != null) {
            try {
                if (TextUtils.isEmpty(adSlot.getCodeId())) {
                    return;
                }
                String strA = ae.a(adSlot);
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    com.bytedance.sdk.openadsdk.multipro.d.a.a(c(), adSlot.getCodeId(), strA);
                } else {
                    f(c()).edit().putString(adSlot.getCodeId(), strA).apply();
                }
            } catch (Throwable unused) {
            }
        }
    }

    void b(AdSlot adSlot) {
        if (adSlot != null) {
            try {
                if (TextUtils.isEmpty(adSlot.getCodeId())) {
                    return;
                }
                String strA = ae.a(adSlot);
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    com.bytedance.sdk.openadsdk.multipro.d.a.a(d(), "preload_data", strA);
                } else {
                    f(d()).edit().putString("preload_data", strA).apply();
                }
            } catch (Throwable unused) {
            }
        }
    }

    AdSlot a() {
        String strB;
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                strB = com.bytedance.sdk.openadsdk.multipro.d.a.b(d(), "preload_data", (String) null);
                com.bytedance.sdk.openadsdk.multipro.d.a.a(d());
            } else {
                SharedPreferences sharedPreferencesF = f(d());
                String string = sharedPreferencesF.getString("preload_data", null);
                sharedPreferencesF.edit().clear().apply();
                strB = string;
            }
            return ae.a(strB);
        } catch (Throwable unused) {
            return null;
        }
    }
}
