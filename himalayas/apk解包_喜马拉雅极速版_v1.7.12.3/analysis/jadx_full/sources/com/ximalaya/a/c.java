package com.ximalaya.a;

import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static Throwable ajc$initFailureCause;
    public static final c boY = null;
    String TAG = "LayoutInflaterAgent";

    static {
        try {
            ajc$postClinit();
        } catch (Throwable th) {
            ajc$initFailureCause = th;
        }
    }

    public static c Hm() {
        c cVar = boY;
        if (cVar != null) {
            return cVar;
        }
        throw new org.a.a.b("com.ximalaya.commonaspectj.LayoutInflaterAgent", ajc$initFailureCause);
    }

    private static void ajc$postClinit() {
        boY = new c();
    }

    public Object a(org.a.a.c cVar) throws Exception {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Object objR = cVar.r(cVar.aGz());
            View view = null;
            int iIntValue = 0;
            if (objR instanceof View) {
                view = (View) objR;
                if (cVar.aGz() != null && cVar.aGz().length > 0) {
                    Object obj = cVar.aGz()[0];
                    if (obj instanceof Integer) {
                        iIntValue = ((Integer) obj).intValue();
                    }
                }
            }
            if (view != null && iIntValue != 0) {
                view.setTag(e.a.common_key_mark_inflate_layout_name, Integer.valueOf(iIntValue));
                d.a(view, iIntValue, SystemClock.uptimeMillis() - jUptimeMillis);
            }
            return objR;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}
