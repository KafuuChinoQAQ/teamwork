package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class gy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4718a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f463a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private gx f465a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f466a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f467a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private au f464a = au.a();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final gy f4719a = new gy();
    }

    private fc a(au.a aVar) {
        if (aVar.f152a == 0) {
            if (aVar.f153a instanceof fc) {
                return (fc) aVar.f153a;
            }
            return null;
        }
        fc fcVarM352a = m352a();
        fcVarM352a.a(fb.CHANNEL_STATS_COUNTER.a());
        fcVarM352a.c(aVar.f152a);
        fcVarM352a.c(aVar.f154a);
        return fcVarM352a;
    }

    private fd a(int i) {
        ArrayList arrayList = new ArrayList();
        fd fdVar = new fd(this.f466a, arrayList);
        if (!as.d(this.f465a.f460a)) {
            fdVar.a(i.m(this.f465a.f460a));
        }
        jk jkVar = new jk(i);
        jc jcVarA = new ji.a().a(jkVar);
        try {
            fdVar.b(jcVarA);
        } catch (iw unused) {
        }
        LinkedList<au.a> linkedListM109a = this.f464a.m109a();
        while (linkedListM109a.size() > 0) {
            try {
                fc fcVarA = a(linkedListM109a.getLast());
                if (fcVarA != null) {
                    fcVarA.b(jcVarA);
                }
                if (jkVar.a_() > i) {
                    break;
                }
                if (fcVarA != null) {
                    arrayList.add(fcVarA);
                }
                linkedListM109a.removeLast();
            } catch (iw | NoSuchElementException unused2) {
            }
        }
        return fdVar;
    }

    public static gx a() {
        gx gxVar;
        synchronized (a.f4719a) {
            gxVar = a.f4719a.f465a;
        }
        return gxVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gy m350a() {
        return a.f4719a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m351a() {
        if (!this.f467a || System.currentTimeMillis() - this.f463a <= this.f4718a) {
            return;
        }
        this.f467a = false;
        this.f463a = 0L;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized fc m352a() {
        fc fcVar;
        fcVar = new fc();
        fcVar.a(as.m102a((Context) this.f465a.f460a));
        fcVar.f358a = (byte) 0;
        fcVar.f362b = 1;
        fcVar.d((int) (System.currentTimeMillis() / 1000));
        return fcVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized fd m353a() {
        fd fdVarA;
        fdVarA = null;
        if (b()) {
            fdVarA = a(as.d(this.f465a.f460a) ? 750 : 375);
        }
        return fdVarA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m354a(int i) {
        if (i > 0) {
            int i2 = i * 1000;
            if (i2 > 604800000) {
                i2 = 604800000;
            }
            if (this.f4718a == i2 && this.f467a) {
                return;
            }
            this.f467a = true;
            this.f463a = System.currentTimeMillis();
            this.f4718a = i2;
            com.xiaomi.channel.commonutils.logger.b.c("enable dot duration = " + i2 + " start = " + this.f463a);
        }
    }

    synchronized void a(fc fcVar) {
        this.f464a.a(fcVar);
    }

    public synchronized void a(XMPushService xMPushService) {
        this.f465a = new gx(xMPushService);
        this.f466a = "";
        com.xiaomi.push.service.ba.a().a(new gz(this));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m355a() {
        return this.f467a;
    }

    boolean b() {
        m351a();
        return this.f467a && this.f464a.m108a() > 0;
    }
}
