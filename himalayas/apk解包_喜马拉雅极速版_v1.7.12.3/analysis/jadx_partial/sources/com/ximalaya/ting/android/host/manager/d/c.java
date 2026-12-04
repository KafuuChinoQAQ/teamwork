package com.ximalaya.ting.android.host.manager.d;

import android.content.Context;
import android.content.IntentFilter;
import com.sina.util.dnscache.net.networktype.NetworkStateReceiver;
import com.ximalaya.ting.android.host.manager.statistic.BatteryBroadcast;
import com.ximalaya.ting.android.host.receiver.AppStatueReceiver;
import com.ximalaya.ting.android.host.receiver.BootBroadCastReceiver;
import com.ximalaya.ting.android.host.receiver.NetWorkChangeReceiver;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static c bZi;
    private NetWorkChangeReceiver bZj;
    private BootBroadCastReceiver bZk;
    private BatteryBroadcast bZl;
    private AppStatueReceiver bZm;
    private NetworkStateReceiver bZn;

    public static c TX() {
        if (bZi == null) {
            synchronized (c.class) {
                if (bZi == null) {
                    bZi = new c();
                }
            }
        }
        return bZi;
    }

    public void dm(Context context) {
        d.i("ReceiverManager", "ReceiverManager doRegisterReceiver --- start");
        dn(context);
        m597do(context);
        dp(context);
        dq(context);
        dr(context);
        d.i("ReceiverManager", "ReceiverManager doRegisterReceiver --- success");
    }

    public void dn(Context context) {
        this.bZj = new NetWorkChangeReceiver();
        context.registerReceiver(this.bZj, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public void m597do(Context context) {
        this.bZk = new BootBroadCastReceiver();
        context.registerReceiver(this.bZk, new IntentFilter("android.intent.action.ACTION_SHUTDOWN"));
    }

    public void dp(Context context) {
        this.bZl = new BatteryBroadcast();
        context.registerReceiver(this.bZl, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    public void dq(Context context) {
        this.bZm = new AppStatueReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        context.registerReceiver(this.bZm, intentFilter);
    }

    public void dr(Context context) {
        this.bZn = new NetworkStateReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        context.registerReceiver(this.bZn, intentFilter);
    }

    public void ds(Context context) {
        d.i("ReceiverManager", "ReceiverManager doUnRegisterReceiver --- start");
        try {
            context.unregisterReceiver(this.bZj);
            context.unregisterReceiver(this.bZk);
            context.unregisterReceiver(this.bZl);
            context.unregisterReceiver(this.bZm);
            context.unregisterReceiver(this.bZn);
            d.i("ReceiverManager", "ReceiverManager doUnRegisterReceiver --- success");
        } catch (Exception e) {
            d.i("ReceiverManager", "ReceiverManager doUnRegisterReceiver --- error");
            e.printStackTrace();
        }
    }
}
