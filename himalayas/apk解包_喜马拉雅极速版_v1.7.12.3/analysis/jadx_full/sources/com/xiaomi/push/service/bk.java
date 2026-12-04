package com.xiaomi.push.service;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
class bk implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4908a;

    bk(XMPushService xMPushService) {
        this.f4908a = xMPushService;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.xiaomi.channel.commonutils.logger.b.b("onServiceConnected " + iBinder);
        Service serviceA = XMJobService.a();
        if (serviceA != null) {
            this.f4908a.startForeground(XMPushService.f4838b, XMPushService.a((Context) this.f4908a));
            serviceA.startForeground(XMPushService.f4838b, XMPushService.a((Context) this.f4908a));
            serviceA.stopForeground(true);
            this.f4908a.unbindService(this);
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("XMService connected but innerService is null " + iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
