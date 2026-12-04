package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class eh implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f4630a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Context f334a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4631b;

    eh(Context context, String str, int i, String str2) {
        this.f334a = context;
        this.f335a = str;
        this.f4630a = i;
        this.f4631b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        eg.c(this.f334a, this.f335a, this.f4630a, this.f4631b);
    }
}
