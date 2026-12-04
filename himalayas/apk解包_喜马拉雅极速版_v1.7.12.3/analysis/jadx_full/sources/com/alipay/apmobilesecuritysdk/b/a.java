package com.alipay.apmobilesecuritysdk.b;

import com.alipay.b.a.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f1086b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1087a = 0;

    public static a a() {
        return f1086b;
    }

    public final void a(int i) {
        this.f1087a = i;
    }

    public final int b() {
        return this.f1087a;
    }

    public final String c() {
        String strA = d.a();
        if (com.alipay.b.a.a.a.a.b(strA)) {
            return strA;
        }
        switch (this.f1087a) {
            case 1:
                return "http://mobilegw.stable.alipay.net/mgw.htm";
            case 2:
                return "https://mobilegw.alipay.com/mgw.htm";
            case 3:
                return "http://mobilegw-1-64.test.alipay.net/mgw.htm";
            case 4:
                return "http://mobilegw.aaa.alipay.net/mgw.htm";
            default:
                return "https://mobilegw.alipay.com/mgw.htm";
        }
    }
}
