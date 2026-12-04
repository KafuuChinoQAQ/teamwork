package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class bb extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4519a;

    public bb(Context context) {
        this.f4519a = context;
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.f4519a).a().isPerfUploadSwitchOpen();
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 100887;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                com.xiaomi.clientreport.manager.a.a(this.f4519a).c();
                com.xiaomi.channel.commonutils.logger.b.c(this.f4519a.getPackageName() + "perf  begin upload");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }
}
