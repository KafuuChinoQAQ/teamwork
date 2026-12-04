package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, ad> f2294a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences f2295b;

    public static ad a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        ad adVar = f2294a.get(str);
        if (adVar != null) {
            return adVar;
        }
        ad adVar2 = new ad(str, context);
        f2294a.put(str, adVar2);
        return adVar2;
    }

    private ad(String str, Context context) {
        if (context != null) {
            this.f2295b = context.getApplicationContext().getSharedPreferences(str, 0);
        }
    }

    public void a(String str, String str2) {
        try {
            this.f2295b.edit().putString(str, str2).apply();
        } catch (Throwable unused) {
        }
    }

    public String a(String str) {
        try {
            return b(str, "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public String b(String str, String str2) {
        try {
            return this.f2295b.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void a(String str, int i) {
        try {
            this.f2295b.edit().putInt(str, i).apply();
        } catch (Throwable unused) {
        }
    }

    public int b(String str, int i) {
        try {
            return this.f2295b.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public void a(String str, long j) {
        try {
            this.f2295b.edit().putLong(str, j).apply();
        } catch (Throwable unused) {
        }
    }

    public long b(String str, long j) {
        try {
            return this.f2295b.getLong(str, j);
        } catch (Throwable unused) {
            return j;
        }
    }

    public void a(String str, Set<String> set) {
        try {
            this.f2295b.edit().putStringSet(str, set).apply();
        } catch (Throwable unused) {
        }
    }

    public Set<String> b(String str, Set<String> set) {
        try {
            return this.f2295b.getStringSet(str, set);
        } catch (Throwable unused) {
            return set;
        }
    }

    public void b(String str) {
        try {
            this.f2295b.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
