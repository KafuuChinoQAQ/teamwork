package com.xiaomi.push.service;

import com.xiaomi.push.ha;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ad implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f4860a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f865a;

    ad(List list, boolean z) {
        this.f4860a = list;
        this.f865a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zB = ac.b("www.baidu.com:80");
        Iterator it = this.f4860a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zB = zB || ac.b((String) it.next());
            if (zB && !this.f865a) {
                break;
            }
        }
        ha.a(zB ? 1 : 2);
    }
}
