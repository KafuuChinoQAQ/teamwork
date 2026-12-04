package com.xiaomi.push.service;

import android.util.Base64;
import com.xiaomi.push.cy;
import com.xiaomi.push.ed;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class bb extends com.xiaomi.push.al.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ba f4898a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    boolean f910a = false;

    bb(ba baVar) {
        this.f4898a = baVar;
    }

    @Override // com.xiaomi.push.al.b
    public void b() {
        try {
            ed.a aVarA = ed.a.a(Base64.decode(cy.a(com.xiaomi.push.t.m588a(), "http://resolver.msg.xiaomi.net/psc/?t=a", (List<com.xiaomi.push.ar>) null), 10));
            if (aVarA != null) {
                this.f4898a.f908a = aVarA;
                this.f910a = true;
                this.f4898a.e();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m17a("fetch config failure: " + e.getMessage());
        }
    }

    @Override // com.xiaomi.push.al.b
    /* JADX INFO: renamed from: c */
    public void mo192c() {
        ba.a[] aVarArr;
        this.f4898a.f907a = null;
        if (this.f910a) {
            synchronized (this.f4898a) {
                aVarArr = (ba.a[]) this.f4898a.f909a.toArray(new ba.a[this.f4898a.f909a.size()]);
            }
            for (ba.a aVar : aVarArr) {
                aVar.a(this.f4898a.f908a);
            }
        }
    }
}
