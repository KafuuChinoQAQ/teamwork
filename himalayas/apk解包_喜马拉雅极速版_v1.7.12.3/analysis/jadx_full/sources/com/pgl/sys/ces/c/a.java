package com.pgl.sys.ces.c;

import android.content.Context;
import com.pgl.sys.ces.a.c;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.pgl.a.a.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2968b;

    public a(Context context, String str) {
        super(context, str);
        this.f2968b = null;
        this.f2968b = context;
        this.f2947a = com.pgl.a.a.a.a() + "/v2/r" + a();
    }

    public String a() {
        String str = "";
        try {
            str = this.f2968b.getPackageManager().getPackageInfo(this.f2968b.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ((("?os=0&ver=0.6.08.27.03-PGL-DO&m=2&app_ver=" + str) + "&region=" + c.c(this.f2968b)) + "&appkey=" + com.pgl.sys.ces.b.b()) + "&did=" + com.pgl.sys.ces.b.c();
    }

    @Override // com.pgl.a.a.b
    public boolean b(int i, byte[] bArr) {
        if (i == 200 && bArr != null) {
            try {
                if (bArr.length > 0 && bArr != null && bArr.length > 0) {
                    if (bArr.length == 37) {
                        com.pgl.sys.ces.b.g = true;
                    } else {
                        com.pgl.sys.ces.b.g = false;
                    }
                }
            } catch (Throwable unused) {
                com.pgl.sys.ces.b.g = false;
            }
        }
        return true;
    }
}
