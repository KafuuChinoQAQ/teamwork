package com.cm.base.infoc.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f2532a;

    public static void a(Context context) {
        if (context == null) {
            h.b("init error ，context is null");
            return;
        }
        f2532a = context.getSharedPreferences(context.getPackageName() + "_infoc_config_pref", 0);
    }

    public static void a(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences sharedPreferences = f2532a;
        if (sharedPreferences == null) {
            h.b("操作异常：SPUtils  mShardPreferences == null");
        } else {
            sharedPreferences.edit().putLong(str, j).commit();
        }
    }

    public static long a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        SharedPreferences sharedPreferences = f2532a;
        if (sharedPreferences == null) {
            h.b("操作异常：SPUtils.getLongValue  mShardPreferences == null");
            return -1L;
        }
        return sharedPreferences.getLong(str, 0L);
    }
}
