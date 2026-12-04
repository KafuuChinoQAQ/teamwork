package com.ximalaya.ting.android.opensdk.player.receive;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.Parcelable;
import com.ximalaya.ting.android.opensdk.player.e.h;
import com.ximalaya.ting.android.xmutil.d;
import com.ximalaya.ting.android.xmutil.f;

/* JADX INFO: loaded from: classes2.dex */
public class NetWorkChangeReceiver extends BroadcastReceiver {
    public static boolean cNu = false;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Parcelable parcelableExtra;
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            if (f.fP(context)) {
                if (!cNu) {
                    d.i("SNetWorkChangeReceiver", "startTrafficStatistic");
                    h.app().apq();
                }
                d.e("SNetWorkChangeReceiver", "connect to mobile");
                cNu = true;
            } else if (f.fO(context)) {
                if (cNu) {
                    d.i("SNetWorkChangeReceiver", "endTrafficStatistic");
                    h.app().apr();
                }
                d.e("SNetWorkChangeReceiver", "connect to wifi");
                cNu = false;
            }
        }
        if (!"android.net.wifi.STATE_CHANGE".equals(intent.getAction()) || (parcelableExtra = intent.getParcelableExtra("networkInfo")) == null) {
            return;
        }
        NetworkInfo networkInfo = (NetworkInfo) parcelableExtra;
        if ((networkInfo.getState() == NetworkInfo.State.CONNECTED) && networkInfo.getType() == 1) {
            if (cNu) {
                d.i("SNetWorkChangeReceiver", "endTrafficStatistic");
                h.app().apr();
            }
            d.e("SNetWorkChangeReceiver", "connect to wifi");
            cNu = false;
        }
    }
}
