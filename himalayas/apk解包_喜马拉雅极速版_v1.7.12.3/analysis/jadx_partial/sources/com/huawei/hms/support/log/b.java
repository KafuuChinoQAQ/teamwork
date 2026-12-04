package com.huawei.hms.support.log;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f2883a = new com.huawei.hms.support.log.a.a.C0116a(new com.huawei.hms.support.log.a.a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2884b = 4;
    private String c;

    public void a(Context context, int i, String str) {
        this.f2884b = i;
        this.c = str;
        f2883a.a(context, "HMSCore");
    }

    public boolean a(int i) {
        return i >= this.f2884b;
    }

    public void a(int i, String str, String str2) {
        if (a(i)) {
            d dVarA = a(i, str, str2, null);
            f2883a.a(dVarA.a() + dVarA.b(), i, str, str2);
        }
    }

    public void a(String str, String str2) {
        d dVarA = a(4, str, str2, null);
        f2883a.a(dVarA.a() + '\n' + dVarA.b(), 4, str, str2);
    }

    private d a(int i, String str, String str2, Throwable th) {
        d dVar = new d(8, this.c, i, str);
        dVar.a(str2);
        dVar.a(th);
        return dVar;
    }
}
