package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class ba extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4518a;

    public ba(Context context) {
        this.f4518a = context;
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.f4518a).a().isEventUploadSwitchOpen();
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int mo127a() {
        return 100886;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.f4518a.getPackageName() + " begin upload event");
                com.xiaomi.clientreport.manager.a.a(this.f4518a).b();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }
}
