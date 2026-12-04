package com.ximalaya.ting.android.host.manager.ac;

import android.content.Context;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.g.b;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.xmutil.f;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static volatile a ckn;
    private boolean cko = false;
    private boolean ckp = false;

    private a() {
    }

    public static a YD() {
        if (ckn == null) {
            synchronized (a.class) {
                if (ckn == null) {
                    ckn = new a();
                }
            }
        }
        return ckn;
    }

    public void kJ(int i) {
        f.a aVarFM;
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null || !b.cr(myApplicationContext) || (aVarFM = f.fM(myApplicationContext)) == f.a.NETWORKTYPE_INVALID || aVarFM == f.a.NETWORKTYPE_WIFI) {
            return;
        }
        switch (i) {
            case 0:
                YF();
                break;
            case 1:
                YE();
                break;
            case 2:
                YG();
                break;
            default:
                YF();
                break;
        }
    }

    private void YE() {
        if (this.ckp) {
            return;
        }
        this.ckp = true;
        g.h("您未连接WiFi，请注意流量消耗", 1L);
    }

    private void YF() {
        if (this.cko) {
            return;
        }
        this.cko = true;
        g.h("您未连接WiFi，请注意流量消耗", 1L);
    }

    private void YG() {
        g.h("您未连接WiFi，请注意流量消耗", 1L);
    }
}
