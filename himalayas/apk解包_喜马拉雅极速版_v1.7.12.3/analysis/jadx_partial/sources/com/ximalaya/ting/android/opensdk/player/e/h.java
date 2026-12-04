package com.ximalaya.ting.android.opensdk.player.e;

import android.content.Context;
import android.content.IntentFilter;
import android.net.TrafficStats;
import com.ximalaya.ting.android.opensdk.player.receive.NetWorkChangeReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static volatile h cRu;
    private static final int cRv;
    private static volatile boolean cRz;
    private static boolean isFirst;
    private Timer aVd;
    private NetWorkChangeReceiver cRw;
    private g cRy;
    private Context mContext;
    private int uid;
    private volatile boolean hasInit = false;
    private List<g> cRx = new ArrayList();

    static {
        cRv = com.ximalaya.ting.android.opensdk.a.b.isDebug ? 30000 : 1800000;
        isFirst = true;
        cRz = false;
    }

    private h() {
    }

    public static h app() {
        if (cRu == null) {
            synchronized (h.class) {
                if (cRu == null) {
                    cRu = new h();
                }
            }
        }
        return cRu;
    }

    public synchronized void init(Context context) {
        if (context == null) {
            return;
        }
        this.mContext = context.getApplicationContext();
        if (!this.hasInit) {
            this.uid = fi(context);
            if (this.uid == 0) {
                return;
            }
            this.aVd = new Timer();
            com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "init time " + System.currentTimeMillis());
            this.aVd.schedule(new TimerTask() { // from class: com.ximalaya.ting.android.opensdk.player.e.h.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "time period " + System.currentTimeMillis());
                    if (!h.isFirst) {
                        h.this.aps();
                    }
                    boolean unused = h.isFirst = false;
                }
            }, 0L, (long) cRv);
            com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "init after");
            this.hasInit = true;
            dX(this.mContext);
        }
    }

    public void release() {
        if (this.mContext == null) {
            return;
        }
        if (this.hasInit) {
            fh(this.mContext);
            Timer timer = this.aVd;
            if (timer != null) {
                timer.purge();
                this.aVd.cancel();
                this.aVd = null;
            }
        }
        apr();
        aps();
        cRu = null;
        cRz = false;
        NetWorkChangeReceiver.cNu = false;
    }

    public synchronized void apq() {
        if (this.hasInit && !cRz) {
            this.cRy = new g();
            this.cRy.startTime = System.currentTimeMillis();
            this.cRy.cRo = TrafficStats.getUidRxBytes(this.uid);
            this.cRy.cRp = TrafficStats.getUidTxBytes(this.uid);
            cRz = true;
        }
    }

    public synchronized void apr() {
        if (this.hasInit && this.cRy != null && cRz) {
            this.cRy.endTime = System.currentTimeMillis();
            this.cRy.cRq = TrafficStats.getUidRxBytes(this.uid);
            this.cRy.cRr = TrafficStats.getUidTxBytes(this.uid);
            this.cRy.cRs = this.cRy.cRq - this.cRy.cRo;
            this.cRy.cRt = this.cRy.cRr - this.cRy.cRp;
            if (this.cRy.cRs > 0 && this.cRy.cRt > 0) {
                this.cRx.add(this.cRy);
                com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "rxbytes = " + this.cRy.cRs + " txbytes = " + this.cRy.cRt);
            }
            cRz = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void aps() {
        if (this.cRx.size() <= 0) {
            return;
        }
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        for (g gVar : this.cRx) {
            j += gVar.cRs;
            j2 += gVar.cRt;
            j3 = j3 + j + j2;
        }
        com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "totalMobileBytes = " + j3 + "");
        aD(new ArrayList(this.cRx));
        this.cRx.clear();
    }

    private void aD(List<g> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (g gVar : list) {
            com.ximalaya.ting.android.opensdk.model.xdcs.d dVar = new com.ximalaya.ting.android.opensdk.model.xdcs.d();
            HashMap map = new HashMap();
            map.put(com.umeng.analytics.pro.b.p, gVar.startTime + "");
            map.put(com.umeng.analytics.pro.b.q, gVar.endTime + "");
            map.put("traffic_cost", (gVar.cRt + gVar.cRs) + "");
            dVar.props = map;
            dVar.setType("TRAFFIC");
            dVar.setTs(System.currentTimeMillis());
            arrayList.add(dVar);
        }
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null) {
            bVar.b(com.ximalaya.ting.android.opensdk.model.xdcs.e.createXdcsRecord(arrayList));
        }
    }

    private void dX(Context context) {
        com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "registerReceiver");
        this.cRw = new NetWorkChangeReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "intent: " + context.registerReceiver(this.cRw, intentFilter));
    }

    private void fh(Context context) {
        com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "unregisterReceiver 0");
        if (this.cRw != null) {
            try {
                com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "unregisterReceiver 1");
                context.unregisterReceiver(this.cRw);
                com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "unregisterReceiver 2");
            } catch (Throwable th) {
                com.ximalaya.ting.android.xmutil.d.i("TrafficStatisticManager", "unregisterReceiver 3 " + th);
                th.printStackTrace();
            }
            this.cRw = null;
        }
    }

    private int fi(Context context) {
        try {
            return context.getApplicationInfo().uid;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
