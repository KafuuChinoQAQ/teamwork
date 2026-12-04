package com.pgl.sys.ces.c;

import android.content.Context;
import com.pgl.sys.ces.a.c;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.pgl.a.a.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2969b;

    public b(Context context, String str) {
        super(context, str);
        this.f2969b = null;
        this.f2969b = context;
        this.f2947a = com.pgl.a.a.a.a() + "/v2/s" + a();
    }

    public String a() {
        String str = "";
        try {
            str = this.f2969b.getPackageManager().getPackageInfo(this.f2969b.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ((("?os=0&ver=0.6.08.27.03-PGL-DO&m=2&app_ver=" + str) + "&region=" + c.c(this.f2969b)) + "&appkey=" + com.pgl.sys.ces.b.b()) + "&did=" + com.pgl.sys.ces.b.c();
    }

    @Override // com.pgl.a.a.b
    public boolean b(int i, byte[] bArr) {
        String str;
        boolean z = false;
        if (i == 200 && bArr != null) {
            try {
                if (bArr.length > 0 && (str = (String) com.pgl.sys.ces.a.meta(200, this.f2969b, bArr)) != null && str.length() > 0) {
                    if (str.equalsIgnoreCase("AYE")) {
                        com.pgl.sys.ces.b.h = true;
                        z = true;
                    } else {
                        com.pgl.sys.ces.b.h = false;
                    }
                }
            } catch (Throwable unused) {
                com.pgl.sys.ces.b.h = z;
            }
        }
        return z;
    }
}
