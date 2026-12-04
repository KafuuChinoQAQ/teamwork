package com.ximalaya.ting.android.host.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ximalaya.ting.android.host.model.ad.c;
import com.ximalaya.ting.android.host.util.s;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes.dex */
public class NotificationEventReceiver extends BroadcastReceiver {
    private static BroadcastReceiver cla;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        d.i("NotificationEventReceiver", "action: " + intent);
        intent.getStringExtra("player_type");
        intent.getStringExtra("player_id");
        String stringExtra = intent.getStringExtra("item_id");
        int intExtra = intent.getIntExtra("cur_position", 0);
        int intExtra2 = intent.getIntExtra("duration", 0);
        new g.j().nl(10080).mO(c.TYPE_TOUTIAO_CLICK).bj("currModule", "notificationPlayer").bj("currItem", b.ITEM_BUTTON).bj("currItemId", stringExtra).ath();
        h(stringExtra, intExtra, intExtra2);
    }

    private void h(String str, int i, int i2) {
        if ("next".equals(str)) {
            if (i2 <= 0 || ((int) ((i * 100) / i2)) < 0.8d) {
                return;
            }
            s.ZD();
            return;
        }
        if (!"fastForward".equals(str) || i > 10000) {
            return;
        }
        s.ZD();
    }

    public static void dX(Context context) {
        cla = new NotificationEventReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("notification_event");
        android.support.v4.content.c.N(context).a(cla, intentFilter);
    }
}
