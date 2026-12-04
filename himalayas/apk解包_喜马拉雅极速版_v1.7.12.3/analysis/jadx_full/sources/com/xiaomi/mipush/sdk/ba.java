package com.xiaomi.mipush.sdk;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
class ba extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ay f4440a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ba(ay ayVar, Handler handler) {
        super(handler);
        this.f4440a = ayVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        ay ayVar = this.f4440a;
        ayVar.f72a = Integer.valueOf(com.xiaomi.push.service.as.a(ayVar.f68a).a());
        if (this.f4440a.f72a.intValue() != 0) {
            this.f4440a.f68a.getContentResolver().unregisterContentObserver(this);
            if (com.xiaomi.push.as.b(this.f4440a.f68a)) {
                this.f4440a.m50c();
            }
        }
    }
}
