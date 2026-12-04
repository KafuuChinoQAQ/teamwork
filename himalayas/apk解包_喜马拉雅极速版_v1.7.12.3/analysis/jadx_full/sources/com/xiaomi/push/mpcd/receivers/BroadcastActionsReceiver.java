package com.xiaomi.push.mpcd.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xiaomi.push.dr;

/* JADX INFO: loaded from: classes.dex */
public class BroadcastActionsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private dr f4826a;

    public BroadcastActionsReceiver(dr drVar) {
        this.f4826a = drVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        dr drVar = this.f4826a;
        if (drVar != null) {
            drVar.a(context, intent);
        }
    }
}
