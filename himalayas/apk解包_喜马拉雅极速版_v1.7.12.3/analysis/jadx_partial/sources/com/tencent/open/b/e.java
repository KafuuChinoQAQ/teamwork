package com.tencent.open.b;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static int a(String str) {
        int iA;
        if (com.tencent.open.d.d.a() == null || (iA = com.tencent.open.d.e.S(com.tencent.open.d.d.a(), str).a("Common_BusinessReportFrequency")) == 0) {
            return 100;
        }
        return iA;
    }

    public static int a() {
        int iA = com.tencent.open.d.e.S(com.tencent.open.d.d.a(), null).a("Common_HttpRetryCount");
        if (iA == 0) {
            return 2;
        }
        return iA;
    }
}
