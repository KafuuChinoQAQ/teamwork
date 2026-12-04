package com.alipay.b.a.a.e.b;

import android.content.Context;
import com.alipay.b.a.a.e.a.c;
import com.alipay.b.a.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements a {
    private static a aDb;
    private static com.alipay.b.a.a.e.a aDc;

    public static a B(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (aDb == null) {
            aDc = d.z(context, str);
            aDb = new b();
        }
        return aDb;
    }

    @Override // com.alipay.b.a.a.e.b.a
    public boolean a(String str) {
        return aDc.a(str);
    }

    @Override // com.alipay.b.a.a.e.b.a
    public c b(com.alipay.b.a.a.e.a.d dVar) {
        return com.alipay.b.a.a.e.a.b.b(aDc.a(com.alipay.b.a.a.e.a.b.a(dVar)));
    }
}
