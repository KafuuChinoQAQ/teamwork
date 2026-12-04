package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile bh f4522a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f163a;

    private bh(Context context) {
        this.f163a = context;
    }

    public static bh a(Context context) {
        if (f4522a == null) {
            synchronized (bh.class) {
                if (f4522a == null) {
                    f4522a = new bh(context);
                }
            }
        }
        return f4522a;
    }

    public synchronized long a(String str, String str2, long j) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.f163a.getSharedPreferences(str, 4).getLong(str2, j);
    }

    public synchronized String a(String str, String str2, String str3) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.f163a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m131a(String str, String str2, long j) {
        SharedPreferences.Editor editorEdit = this.f163a.getSharedPreferences(str, 4).edit();
        editorEdit.putLong(str2, j);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m132a(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = this.f163a.getSharedPreferences(str, 4).edit();
        editorEdit.putString(str2, str3);
        editorEdit.commit();
    }
}
