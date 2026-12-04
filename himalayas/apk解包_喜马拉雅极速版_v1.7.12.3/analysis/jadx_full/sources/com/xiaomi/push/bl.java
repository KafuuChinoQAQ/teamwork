package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
class bl extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bk f4529a;

    bl(bk bkVar) {
        this.f4529a = bkVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 10052;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.c("exec== mUploadJob");
        if (this.f4529a.f173a != null) {
            this.f4529a.f173a.a(this.f4529a.f170a);
            this.f4529a.b("upload_time");
        }
    }
}
