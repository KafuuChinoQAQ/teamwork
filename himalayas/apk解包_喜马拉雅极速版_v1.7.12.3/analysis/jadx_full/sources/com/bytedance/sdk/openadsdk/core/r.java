package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTSecAbs;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static r f1817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static s f1818b;
    private volatile boolean c = false;
    private volatile boolean d;
    private String e;

    private r(String str) {
        this.d = false;
        this.e = null;
        this.e = str;
        if (b() == null) {
            f1818b = s.b(str);
        } else {
            if (TextUtils.isEmpty(this.e)) {
                return;
            }
            this.d = true;
            b().NM_setParams(this.e);
        }
    }

    public void a(String str) {
        s sVar = f1818b;
        if (sVar != null) {
            sVar.a(str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.e)) {
            this.e = str;
        }
        if (this.d || b() == null) {
            return;
        }
        this.d = true;
        b().NM_setParams(str);
    }

    public static r b(String str) {
        if (f1817a == null) {
            synchronized (r.class) {
                if (f1817a == null) {
                    f1817a = new r(str);
                }
            }
        }
        return f1817a;
    }

    public void c(String str) {
        s sVar = f1818b;
        if (sVar != null) {
            sVar.c(str);
        }
        if (this.c || b() == null) {
            return;
        }
        b().NM_reportNow(str);
        this.c = true;
    }

    public String a() {
        String strA = null;
        try {
            if (b() != null) {
                strA = b().NM_pullSg();
            } else if (f1818b != null) {
                strA = f1818b.a();
            }
            if (e(strA)) {
                return strA.toUpperCase();
            }
            String strA2 = com.bytedance.sdk.openadsdk.utils.e.a(n.a());
            return e(strA2) ? strA2.toUpperCase() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    private boolean e(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(Constants.COLON_SEPARATOR)) == null || strArrSplit.length < 20) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strA = com.bytedance.sdk.openadsdk.utils.j.a(str);
        if (TextUtils.isEmpty(strA)) {
            return "";
        }
        if (b() != null) {
            return b().NM_pullVer(strA);
        }
        s sVar = f1818b;
        return sVar != null ? sVar.d(str) : "";
    }

    private TTSecAbs b() {
        return h.b().m();
    }
}
