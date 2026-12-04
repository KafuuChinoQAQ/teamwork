package com.tencent.open.a;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static f bkc = null;
    protected static final b bke = new b(FT(), c.m, c.g, c.h, c.c, c.i, 10, c.e, c.aEy);
    private static boolean d = false;
    protected a bkd = new a(bke);

    public static f FS() {
        if (bkc == null) {
            synchronized (f.class) {
                if (bkc == null) {
                    bkc = new f();
                    d = true;
                }
            }
        }
        return bkc;
    }

    private f() {
    }

    protected void b(int i, String str, String str2, Throwable th) {
        a aVar;
        if (d) {
            String strB = com.tencent.open.d.d.b();
            if (!TextUtils.isEmpty(strB)) {
                String str3 = strB + " SDK_VERSION:3.3.0.lite";
                if (this.bkd == null) {
                    return;
                }
                e.bkb.c(32, Thread.currentThread(), System.currentTimeMillis(), "openSDK_LOG", str3, null);
                this.bkd.c(32, Thread.currentThread(), System.currentTimeMillis(), "openSDK_LOG", str3, null);
                d = false;
            }
        }
        e.bkb.c(i, Thread.currentThread(), System.currentTimeMillis(), str, str2, th);
        if (!d.a.a(c.f3536b, i) || (aVar = this.bkd) == null) {
            return;
        }
        aVar.c(i, Thread.currentThread(), System.currentTimeMillis(), str, str2, th);
    }

    public static final void a(String str, String str2) {
        FS().b(1, str, str2, null);
    }

    public static final void b(String str, String str2) {
        FS().b(2, str, str2, null);
    }

    public static final void c(String str, String str2) {
        FS().b(4, str, str2, null);
    }

    public static final void d(String str, String str2) {
        FS().b(8, str, str2, null);
    }

    public static final void e(String str, String str2) {
        FS().b(16, str, str2, null);
    }

    public static final void b(String str, String str2, Throwable th) {
        FS().b(16, str, str2, th);
    }

    protected static File FT() {
        String str = c.d;
        boolean z = false;
        try {
            d.c cVarFR = d.b.FR();
            if (cVarFR != null && cVarFR.c() > c.f) {
                z = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (z) {
            return new File(Environment.getExternalStorageDirectory(), str);
        }
        return new File(com.tencent.open.d.d.FT(), str);
    }
}
