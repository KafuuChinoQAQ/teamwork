package com.ximalaya.ting.android.host.hybrid.providerSdk;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.vivo.push.util.VivoPushException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static final int bPK;
    private HandlerThread bPL;
    private List<com.e.a.a.a.a.c> bPM;
    private Handler mHandler;

    static {
        bPK = com.ximalaya.ting.android.opensdk.a.b.isDebug ? VivoPushException.REASON_CODE_ACCESS : 30000;
    }

    private static class a {
        private static c bPO = new c();
    }

    private c() {
        this.bPM = new ArrayList();
        this.bPL = new HandlerThread("JsSdkPost");
        this.bPL.start();
        this.mHandler = new Handler(this.bPL.getLooper()) { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.c.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    c.this.dI(true);
                }
            }
        };
        this.mHandler.sendEmptyMessageDelayed(1, bPK);
    }

    public static c Qp() {
        return a.bPO;
    }

    public synchronized void a(com.e.a.a.a.a.c cVar) {
        this.bPM.add(cVar);
        if (this.bPM.size() >= 10) {
            ArrayList arrayList = new ArrayList(this.bPM);
            this.bPM.clear();
            b(new ArrayList(arrayList), true);
        }
    }

    public synchronized void dI(boolean z) {
        if (this.bPM.size() > 0) {
            ArrayList arrayList = new ArrayList(this.bPM);
            this.bPM.clear();
            b(new ArrayList(arrayList), z);
        } else {
            if (this.mHandler.hasMessages(1)) {
                this.mHandler.removeMessages(1);
            }
            this.mHandler.sendEmptyMessageDelayed(1, bPK);
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T[], com.e.a.a.a.a.c[]] */
    private void b(List<com.e.a.a.a.a.c> list, boolean z) {
        ?? r3 = (com.e.a.a.a.a.c[]) list.toArray(new com.e.a.a.a.a.c[list.size()]);
        com.e.a.a.a.a.b bVar = new com.e.a.a.a.a.b();
        bVar.dGf = r3;
        new com.ximalaya.ting.android.opensdk.util.a().a(bVar, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.c.2
            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            public void j(Exception exc) {
            }

            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
            public void bg(String str) {
                c.this.gW(str);
            }
        });
        if (z) {
            if (this.mHandler.hasMessages(1)) {
                this.mHandler.removeMessages(1);
            }
            this.mHandler.sendEmptyMessageDelayed(1, bPK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gW(String str) {
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null) {
            bVar.a(com.ximalaya.ting.android.host.util.b.e.aad().abZ(), str, new com.ximalaya.ting.android.routeservice.service.f.a<String>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.c.3
                @Override // com.ximalaya.ting.android.routeservice.service.f.a
                public void onSuccess(String str2) {
                    com.ximalaya.ting.android.xmutil.d.i("StatisticsPoster", "success: " + str2);
                }

                @Override // com.ximalaya.ting.android.routeservice.service.f.a
                public void onError(int i, String str2) {
                    com.ximalaya.ting.android.xmutil.d.i("StatisticsPoster", "error: " + str2);
                }
            });
        }
    }
}
