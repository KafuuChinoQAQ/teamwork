package com.ximalaya.ting.android.xmtrace.b;

/* JADX INFO: loaded from: classes2.dex */
public class b extends c {
    private final int dbu;

    public b(String str, String str2) {
        int i;
        super(str);
        try {
            i = Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            i = 0;
        }
        this.dbu = i;
    }
}
