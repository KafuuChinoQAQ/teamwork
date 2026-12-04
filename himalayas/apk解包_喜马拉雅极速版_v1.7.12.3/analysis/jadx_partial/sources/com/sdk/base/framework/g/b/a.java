package com.sdk.base.framework.g.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.sdk.base.framework.d.f;
import com.sdk.base.framework.g.j.c;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ApplySharedPref"})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3042a = "com.sdk.base.framework.g.b.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Boolean f3043b = Boolean.valueOf(f.f3030b);

    public static String a(Context context, String str) {
        String string = "";
        try {
            string = context.getSharedPreferences("ZzxCache", 0).getString(str, "");
            return new String(c.a(string), Charset.defaultCharset());
        } catch (Exception e) {
            com.sdk.base.framework.b.a.c.b(f3042a, e.getMessage(), f3043b);
            return string;
        }
    }

    public static void a(Context context, String str, Long l) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("ZzxCache", 0).edit();
            editorEdit.putLong(str, l.longValue());
            editorEdit.commit();
        } catch (Exception e) {
            com.sdk.base.framework.b.a.c.b(f3042a, e.getMessage(), f3043b);
        }
    }

    public static boolean a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("ZzxCache", 0).edit();
            editorEdit.putString(str, c.a(str2.getBytes(Charset.defaultCharset())));
            return editorEdit.commit();
        } catch (Exception e) {
            com.sdk.base.framework.b.a.c.b(f3042a, e.getMessage(), f3043b);
            return false;
        }
    }

    public static String b(Context context, String str) {
        try {
            return context.getSharedPreferences("ZzxCache", 0).getString(str, "");
        } catch (Exception e) {
            com.sdk.base.framework.b.a.c.b(f3042a, e.getMessage(), f3043b);
            return "";
        }
    }

    public static boolean b(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("ZzxCache", 0).edit();
            editorEdit.putString(str, str2);
            return editorEdit.commit();
        } catch (Exception e) {
            com.sdk.base.framework.b.a.c.b(f3042a, e.getMessage(), f3043b);
            return false;
        }
    }

    public static Long c(Context context, String str) {
        long j = 0;
        try {
            j = context.getSharedPreferences("ZzxCache", 0).getLong(str, 0L);
        } catch (Exception e) {
            com.sdk.base.framework.b.a.c.b(f3042a, e.getMessage(), f3043b);
        }
        return Long.valueOf(j);
    }

    public static void d(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("ZzxCache", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (String str2 : sharedPreferences.getAll().keySet()) {
            if (str2.startsWith(str)) {
                editorEdit.remove(str2);
            }
        }
        editorEdit.commit();
    }
}
