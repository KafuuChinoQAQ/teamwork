package com.xiaomi.push;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
class bj implements fp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f4526a;

    bj(bi biVar) {
        this.f4526a = biVar;
    }

    @Override // com.xiaomi.push.fp
    public void a(fm fmVar) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.f4526a.f168a.format(new Date()) + " Connection reconnected (" + this.f4526a.f165a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.fp
    public void a(fm fmVar, int i, Exception exc) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.f4526a.f168a.format(new Date()) + " Connection closed (" + this.f4526a.f165a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.fp
    public void a(fm fmVar, Exception exc) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.f4526a.f168a.format(new Date()) + " Reconnection failed due to an exception (" + this.f4526a.f165a.hashCode() + ")");
        exc.printStackTrace();
    }

    @Override // com.xiaomi.push.fp
    public void b(fm fmVar) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.f4526a.f168a.format(new Date()) + " Connection started (" + this.f4526a.f165a.hashCode() + ")");
    }
}
