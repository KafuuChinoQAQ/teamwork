package com.huawei.hms.update.a.a;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2890b;
    public int c;
    public String d;

    public c() {
        this.f2889a = 0;
        this.f2890b = "";
        this.c = 0;
        this.d = "";
    }

    public c(int i, String str, int i2, String str2) {
        this.f2889a = 0;
        this.f2890b = "";
        this.c = 0;
        this.d = "";
        this.f2889a = i;
        this.f2890b = str;
        this.c = i2;
        this.d = str2;
    }

    public void a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.huawei.hms.update.UPDATE_INFO", 0);
        this.f2889a = sharedPreferences.getInt("mNewVersionCode", 0);
        this.f2890b = sharedPreferences.getString("mUri", "");
        this.c = sharedPreferences.getInt("mSize", 0);
        this.d = sharedPreferences.getString("mHash", "");
    }

    public void b(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.huawei.hms.update.UPDATE_INFO", 0).edit();
        editorEdit.putInt("mNewVersionCode", this.f2889a);
        editorEdit.putString("mUri", this.f2890b);
        editorEdit.putInt("mSize", this.c);
        editorEdit.putString("mHash", this.d);
        editorEdit.commit();
    }

    public void c(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.huawei.hms.update.UPDATE_INFO", 0).edit();
        editorEdit.clear();
        editorEdit.commit();
    }

    public boolean a() {
        String str;
        return this.f2889a > 0 && this.c > 0 && (str = this.f2890b) != null && !str.isEmpty();
    }
}
