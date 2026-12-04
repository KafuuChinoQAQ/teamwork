package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes.dex */
class gt implements com.xiaomi.push.service.al.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4712a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fm f452a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f453a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.al.b f454a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f456a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.al.c f455a = com.xiaomi.push.service.al.c.binding;

    gt(XMPushService xMPushService, com.xiaomi.push.service.al.b bVar) {
        this.f453a = xMPushService;
        this.f454a = bVar;
    }

    private void b() {
        this.f454a.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        fb fbVar;
        b();
        if (this.f456a && this.f4712a != 11) {
            fc fcVarM352a = gy.m350a().m352a();
            switch (gv.f4714a[this.f455a.ordinal()]) {
                case 1:
                    int i = this.f4712a;
                    if (i == 17) {
                        fbVar = fb.BIND_TCP_READ_TIMEOUT;
                    } else if (i != 21) {
                        try {
                            gw.a aVarC = gw.c(gy.a().a());
                            fcVarM352a.f359a = aVarC.f4715a.a();
                            fcVarM352a.c(aVarC.f457a);
                        } catch (NullPointerException unused) {
                            fcVarM352a = null;
                        }
                    } else {
                        fbVar = fb.BIND_TIMEOUT;
                    }
                    fcVarM352a.f359a = fbVar.a();
                    break;
                case 3:
                    fbVar = fb.BIND_SUCCESS;
                    fcVarM352a.f359a = fbVar.a();
                    break;
            }
            if (fcVarM352a != null) {
                fcVarM352a.b(this.f452a.mo308a());
                fcVarM352a.d(this.f454a.f885b);
                fcVarM352a.f362b = 1;
                try {
                    fcVarM352a.a((byte) Integer.parseInt(this.f454a.g));
                } catch (NumberFormatException unused2) {
                }
                gy.m350a().a(fcVarM352a);
            }
        }
    }

    void a() {
        this.f454a.a(this);
        this.f452a = this.f453a.m527a();
    }

    @Override // com.xiaomi.push.service.al.b.a
    public void a(com.xiaomi.push.service.al.c cVar, com.xiaomi.push.service.al.c cVar2, int i) {
        if (!this.f456a && cVar == com.xiaomi.push.service.al.c.binding) {
            this.f455a = cVar2;
            this.f4712a = i;
            this.f456a = true;
        }
        this.f453a.a(new gu(this, 4));
    }
}
