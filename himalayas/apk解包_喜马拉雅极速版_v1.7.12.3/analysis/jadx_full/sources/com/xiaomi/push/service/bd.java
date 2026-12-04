package com.xiaomi.push.service;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class bd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bc f4901a;

    bd(bc bcVar) {
        this.f4901a = bcVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Iterator it = this.f4901a.f914a.values().iterator();
            while (it.hasNext()) {
                ((bc.a) it.next()).run();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m17a("Sync job exception :" + e.getMessage());
        }
        this.f4901a.f915a = false;
    }
}
