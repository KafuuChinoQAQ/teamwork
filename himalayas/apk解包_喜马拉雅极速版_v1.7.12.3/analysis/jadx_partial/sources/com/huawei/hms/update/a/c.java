package com.huawei.hms.update.a;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2894b;
    private String c;
    private int d;

    c() {
    }

    public void a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.huawei.hms.update.DOWNLOAD_RECORD", 0);
        this.f2893a = sharedPreferences.getString("mUri", "");
        this.f2894b = sharedPreferences.getInt("mSize", 0);
        this.c = sharedPreferences.getString("mHash", "");
        this.d = sharedPreferences.getInt("mReceived", 0);
    }

    public void a(String str, int i, String str2) {
        this.f2893a = str;
        this.f2894b = i;
        this.c = str2;
        this.d = 0;
    }

    public void a(Context context, int i) {
        this.d = i;
        b(context);
    }

    private void b(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.huawei.hms.update.DOWNLOAD_RECORD", 0).edit();
        editorEdit.putString("mUri", this.f2893a);
        editorEdit.putInt("mSize", this.f2894b);
        editorEdit.putString("mHash", this.c);
        editorEdit.putInt("mReceived", this.d);
        editorEdit.commit();
    }

    public int a() {
        return this.f2894b;
    }

    public int b() {
        return this.d;
    }

    public boolean b(String str, int i, String str2) {
        String str3;
        String str4;
        return str != null && str2 != null && (str3 = this.f2893a) != null && str3.equals(str) && this.f2894b == i && (str4 = this.c) != null && str4.equals(str2) && this.d <= this.f2894b;
    }
}
