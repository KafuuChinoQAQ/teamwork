package com.xiaomi.push;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f4832a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4833b;
    final /* synthetic */ String c;

    q(p pVar, String str, String str2, String str3) {
        this.f4832a = pVar;
        this.f828a = str;
        this.f4833b = str2;
        this.c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        SharedPreferences.Editor editorEdit = this.f4832a.f821a.getSharedPreferences(this.f828a, 4).edit();
        editorEdit.putString(this.f4833b, this.c);
        editorEdit.commit();
    }
}
