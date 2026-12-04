package com.ximalaya.ting.android.host.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import com.ximalaya.ting.android.host.c.i;
import com.ximalaya.ting.android.host.manager.h;
import com.ximalaya.ting.android.host.manager.t.e;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.c.c;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.xmutil.d;
import com.ximalaya.ting.android.xmutil.f;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class NetWorkChangeReceiver extends BroadcastReceiver {
    private static com.ximalaya.ting.android.host.view.other.a ckT;
    private final String ckV = "NetWorkChangeReceiver";
    private static volatile f.a ckS = f.a.NETWORKTYPE_INVALID;
    private static long ckU = 0;
    private static ArrayList<a> ckW = new ArrayList<>();

    public interface a {
        void onReceive(Context context, Intent intent);
    }

    /* JADX WARN: Type inference failed for: r6v23, types: [com.ximalaya.ting.android.host.receiver.NetWorkChangeReceiver$1] */
    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        d.d("NetWorkChangeReceiver", "网络发送了变化");
        c.cpq = null;
        if (intent.getAction() != null && h.Su().Sv() && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            i.Rd().onReceive(context, intent);
            Iterator<a> it = ckW.iterator();
            while (it.hasNext()) {
                it.next().onReceive(context, intent);
            }
            dV(context);
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                    com.ximalaya.ting.android.host.manager.a.c cVarSH = com.ximalaya.ting.android.host.manager.a.c.SH();
                    if (cVarSH != null && com.ximalaya.ting.android.host.manager.a.c.SI()) {
                        p.getDownloadService().userChange(cVarSH.SL().getUid(), false);
                    }
                    com.ximalaya.ting.android.host.manager.a.c.SJ();
                    l.L(context.getApplicationContext(), 8);
                    f.a aVarFM = f.fM(context);
                    if (ckS == aVarFM) {
                        return;
                    }
                    ckS = aVarFM;
                    d.d("NetWorkChangeReceiver", "网络的状态是  " + aVarFM);
                    if (aVarFM == f.a.NETWORKTYPE_3G || aVarFM == f.a.NETWORKTYPE_WIFI) {
                        e.l(context, true);
                        com.ximalaya.ting.android.host.manager.d.a.dl(context);
                    }
                    if (aVarFM == f.a.NETWORKTYPE_WIFI) {
                        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
                        if (aVarAkW != null) {
                            aVarAkW.Xh();
                        }
                        com.ximalaya.ting.android.host.util.a.c.ee(context);
                        p.getDownloadService().resumeAllTask(true);
                        new Thread("DownloadServiceManage-checkDownAll") { // from class: com.ximalaya.ting.android.host.receiver.NetWorkChangeReceiver.1
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (context != null) {
                                    Process.setThreadPriority(10);
                                    com.ximalaya.ting.android.host.manager.k.a.VM().dF(context);
                                }
                            }
                        }.start();
                        if (System.currentTimeMillis() - ckU < 60000) {
                            ckU = 0L;
                            com.ximalaya.ting.android.host.view.other.a aVar = ckT;
                            if (aVar != null) {
                                try {
                                    aVar.dismiss();
                                } catch (Throwable th) {
                                    th.printStackTrace();
                                }
                                com.ximalaya.ting.android.opensdk.player.a.eS(context).play();
                            }
                        }
                        dW(context);
                        return;
                    }
                    if (f.fP(context)) {
                        if (Build.VERSION.SDK_INT < 23) {
                            com.ximalaya.ting.android.host.util.a.c.ee(context);
                        }
                        ckU = System.currentTimeMillis();
                        if (com.ximalaya.ting.android.host.e.c.dU(context)) {
                            com.ximalaya.ting.android.routeservice.service.b.a aVarAkW2 = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
                            if (aVarAkW2 != null) {
                                aVarAkW2.c(true, 1);
                            }
                            if (aVarAkW2 != null) {
                                d.d("NetWorkChangeReceiver", "是否同意   true     " + aVarAkW2.Xd());
                            }
                            dW(context);
                            return;
                        }
                        return;
                    }
                    com.ximalaya.ting.android.routeservice.service.b.a aVarAkW3 = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
                    if (aVarAkW3 != null) {
                        aVarAkW3.Xh();
                    }
                } else {
                    com.ximalaya.ting.android.routeservice.service.b.a aVarAkW4 = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
                    if (aVarAkW4 != null) {
                        aVarAkW4.Xh();
                    }
                    d.i("NetWorkChangeReceiver", "MyAsyncTask 网络无效 ---------- 暂停所有下载---------");
                    ckS = f.a.NETWORKTYPE_INVALID;
                    p.getDownloadService().pauseAllTask(true, true);
                }
                com.ximalaya.ting.android.host.manager.c.p.Tc().dh(context);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.receiver.NetWorkChangeReceiver$2, reason: invalid class name */
    class AnonymousClass2 implements com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a {
        final /* synthetic */ boolean ckY;
        final /* synthetic */ com.ximalaya.ting.android.opensdk.player.a ckZ;

        AnonymousClass2(boolean z, com.ximalaya.ting.android.opensdk.player.a aVar) {
            this.ckY = z;
            this.ckZ = aVar;
        }

        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
        public void Li() {
            p.getDownloadService().resumeAllTask(true);
            if (this.ckY) {
                this.ckZ.play();
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.receiver.NetWorkChangeReceiver$3, reason: invalid class name */
    class AnonymousClass3 implements com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a {
        final /* synthetic */ com.ximalaya.ting.android.opensdk.player.a ckZ;

        AnonymousClass3(com.ximalaya.ting.android.opensdk.player.a aVar) {
            this.ckZ = aVar;
        }

        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
        public void Li() {
            this.ckZ.play();
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.receiver.NetWorkChangeReceiver$4, reason: invalid class name */
    class AnonymousClass4 implements DialogInterface.OnDismissListener {
        AnonymousClass4() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            com.ximalaya.ting.android.host.view.other.a unused = NetWorkChangeReceiver.ckT = null;
        }
    }

    public void dV(Context context) {
        android.support.v4.content.c.N(context).f(new Intent("network_change_action"));
    }

    private void dW(Context context) {
        if (!com.ximalaya.ting.android.host.service.a.clr || System.currentTimeMillis() - com.ximalaya.ting.android.host.service.a.clt >= 90000) {
            return;
        }
        try {
            if (com.ximalaya.ting.android.host.service.a.cls != null) {
                com.ximalaya.ting.android.host.service.a.cls.Lh();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        l.L(context.getApplicationContext(), 8);
    }
}
