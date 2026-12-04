package com.ximalaya.ting.android.host.c;

import android.content.Context;
import android.content.Intent;
import com.ximalaya.ting.android.host.receiver.NetWorkChangeReceiver;

/* JADX INFO: loaded from: classes2.dex */
public class i implements NetWorkChangeReceiver.a {
    private static volatile i bTx;
    private boolean bTy = true;

    private i() {
    }

    public static i Rd() {
        if (bTx == null) {
            synchronized (i.class) {
                if (bTx == null) {
                    bTx = new i();
                }
            }
        }
        return bTx;
    }

    @Override // com.ximalaya.ting.android.host.receiver.NetWorkChangeReceiver.a
    public void onReceive(Context context, Intent intent) {
        b.log("网络状态发生了变化==" + this.bTy);
        if (this.bTy) {
            this.bTy = false;
            return;
        }
        this.bTy = false;
        if (com.ximalaya.ting.android.xmutil.f.fN(context)) {
            j.Re().cQ(context);
            com.ximalaya.ting.android.host.manager.l.a.a.Wx().Wy();
        }
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.c.i.1
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.host.manager.ac.a.YD().kJ(2);
                s.RO().kg(3);
            }
        }, 500L);
    }
}
