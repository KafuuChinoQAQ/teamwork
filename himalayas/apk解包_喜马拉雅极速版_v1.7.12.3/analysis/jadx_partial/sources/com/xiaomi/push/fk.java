package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class fk extends ft {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private fg f4663a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fh f390a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread f391a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f392a;

    public fk(XMPushService xMPushService, fn fnVar) {
        super(xMPushService, fnVar);
    }

    private ff a(boolean z) {
        fj fjVar = new fj();
        if (z) {
            fjVar.a("1");
        }
        byte[] bArrM356a = ha.m356a();
        if (bArrM356a != null) {
            ee.j jVar = new ee.j();
            jVar.a(a.a(bArrM356a));
            fjVar.a(jVar.a(), (String) null);
        }
        return fjVar;
    }

    private void h() throws fx {
        try {
            this.f4663a = new fg(this.f413a.getInputStream(), this);
            this.f390a = new fh(this.f413a.getOutputStream(), this);
            this.f391a = new fl(this, "Blob Reader (" + this.f4666b + ")");
            this.f391a.start();
        } catch (Exception e) {
            throw new fx("Error to init reader and writer", e);
        }
    }

    @Override // com.xiaomi.push.ft
    /* JADX INFO: renamed from: a */
    protected synchronized void mo319a() {
        h();
        this.f390a.a();
    }

    @Override // com.xiaomi.push.ft
    protected synchronized void a(int i, Exception exc) {
        if (this.f4663a != null) {
            this.f4663a.b();
            this.f4663a = null;
        }
        if (this.f390a != null) {
            try {
                this.f390a.b();
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
            this.f390a = null;
        }
        this.f392a = null;
        super.a(i, exc);
    }

    void a(ff ffVar) {
        if (ffVar == null) {
            return;
        }
        if (ffVar.m295a()) {
            com.xiaomi.channel.commonutils.logger.b.m17a("[Slim] RCV blob chid=" + ffVar.a() + "; id=" + ffVar.e() + "; errCode=" + ffVar.b() + "; err=" + ffVar.m299c());
        }
        if (ffVar.a() == 0) {
            if ("PING".equals(ffVar.m292a())) {
                com.xiaomi.channel.commonutils.logger.b.m17a("[Slim] RCV ping id=" + ffVar.e());
                g();
            } else if ("CLOSE".equals(ffVar.m292a())) {
                c(13, null);
            }
        }
        Iterator<fm.a> it = this.f402a.values().iterator();
        while (it.hasNext()) {
            it.next().a(ffVar);
        }
    }

    @Override // com.xiaomi.push.fm
    @Deprecated
    public void a(gd gdVar) throws fx {
        b(ff.a(gdVar, (String) null));
    }

    @Override // com.xiaomi.push.fm
    public synchronized void a(com.xiaomi.push.service.al.b bVar) {
        fe.a(bVar, c(), this);
    }

    @Override // com.xiaomi.push.fm
    public synchronized void a(String str, String str2) {
        fe.a(str, str2, this);
    }

    @Override // com.xiaomi.push.ft
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected void mo302a(boolean z) throws fx {
        if (this.f390a == null) {
            throw new fx("The BlobWriter is null.");
        }
        ff ffVarA = a(z);
        com.xiaomi.channel.commonutils.logger.b.m17a("[Slim] SND ping id=" + ffVarA.e());
        b(ffVarA);
        f();
    }

    @Override // com.xiaomi.push.ft, com.xiaomi.push.fm
    public void a(ff[] ffVarArr) throws fx {
        for (ff ffVar : ffVarArr) {
            b(ffVar);
        }
    }

    @Override // com.xiaomi.push.fm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo303a() {
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized byte[] m304a() {
        if (this.f392a == null && !TextUtils.isEmpty(this.f399a)) {
            String strM553a = com.xiaomi.push.service.ba.m553a();
            this.f392a = com.xiaomi.push.service.au.a(this.f399a.getBytes(), (this.f399a.substring(this.f399a.length() / 2) + strM553a.substring(strM553a.length() / 2)).getBytes());
        }
        return this.f392a;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.xiaomi.push.fm
    public void b(ff ffVar) throws fx {
        fh fhVar = this.f390a;
        if (fhVar == null) {
            throw new fx("the writer is null.");
        }
        try {
            int iA = fhVar.a(ffVar);
            this.d = System.currentTimeMillis();
            String strF = ffVar.f();
            if (!TextUtils.isEmpty(strF)) {
                gr.a(this.f398a, strF, iA, false, true, System.currentTimeMillis());
            }
            Iterator<fm.a> it = this.f405b.values().iterator();
            while (it.hasNext()) {
                it.next().a(ffVar);
            }
        } catch (Exception e) {
            throw new fx(e);
        }
    }

    void b(gd gdVar) {
        if (gdVar == null) {
            return;
        }
        Iterator<fm.a> it = this.f402a.values().iterator();
        while (it.hasNext()) {
            it.next().a(gdVar);
        }
    }
}
