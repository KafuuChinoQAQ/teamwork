package com.xiaomi.push.service;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class bl extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f4909a;

    bl(XMPushService xMPushService) {
        this.f4909a = xMPushService;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (message != null) {
            try {
                switch (message.what) {
                    case 17:
                        if (message.obj != null) {
                            this.f4909a.onStart((Intent) message.obj, XMPushService.f4837a);
                        }
                        break;
                    case 18:
                        Message messageObtain = Message.obtain((Handler) null, 0);
                        messageObtain.what = 18;
                        Bundle bundle = new Bundle();
                        bundle.putString("xmsf_region", this.f4909a.f844a);
                        messageObtain.setData(bundle);
                        message.replyTo.send(messageObtain);
                        break;
                }
            } catch (Throwable unused) {
            }
        }
    }
}
