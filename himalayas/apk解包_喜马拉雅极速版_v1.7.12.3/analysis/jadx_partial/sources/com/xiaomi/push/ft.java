package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class ft extends fm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Exception f4672a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Socket f413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected XMPushService f4673b;
    private int c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    String f414c;
    private String d;
    protected volatile long e;
    protected volatile long f;
    protected volatile long g;

    public ft(XMPushService xMPushService, fn fnVar) {
        super(xMPushService, fnVar);
        this.f4672a = null;
        this.f414c = null;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.f4673b = xMPushService;
    }

    private void a(fn fnVar) throws Throwable {
        a(fnVar.c(), fnVar.m314a());
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x0210  */
    /* JADX WARN: Code duplicated, block: B:55:0x022c  */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x01ce, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(String str, int i) throws Throwable {
        boolean z;
        this.f4672a = null;
        ArrayList<String> arrayList = new ArrayList<>();
        int iIntValue = com.xiaomi.channel.commonutils.logger.b.a("get bucket for host : " + str).intValue();
        cq cqVarA = a(str);
        com.xiaomi.channel.commonutils.logger.b.a(Integer.valueOf(iIntValue));
        boolean z2 = true;
        if (cqVarA != null) {
            arrayList = cqVarA.a(true);
        }
        if (arrayList.isEmpty()) {
            arrayList.add(str);
        }
        this.g = 0L;
        String strM102a = as.m102a((Context) this.f4673b);
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = arrayList.iterator();
        boolean z3 = false;
        while (true) {
            if (!it.hasNext()) {
                z = z3;
                break;
            }
            String next = it.next();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f394a++;
            try {
                com.xiaomi.channel.commonutils.logger.b.m17a("begin to connect to " + next);
                this.f413a = a();
                this.f413a.connect(cs.m175a(next, i), 8000);
                com.xiaomi.channel.commonutils.logger.b.m17a("tcp connected");
                this.f413a.setTcpNoDelay(true);
                this.d = next;
                mo319a();
                try {
                    this.f395a = System.currentTimeMillis() - jCurrentTimeMillis;
                    this.f404b = strM102a;
                    if (cqVarA != null) {
                        cqVarA.b(next, this.f395a, 0L);
                    }
                    this.g = SystemClock.elapsedRealtime();
                    com.xiaomi.channel.commonutils.logger.b.m17a("connected to " + next + " in " + this.f395a);
                    z = true;
                    break;
                } catch (Exception e) {
                    e = e;
                    z = true;
                    this.f4672a = e;
                    if (z) {
                        continue;
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                        sb.append("SMACK: Could not connect to ");
                        sb.append(next);
                        sb.append(" port:");
                        sb.append(i);
                        sb.append(" err:");
                        sb.append(this.f4672a.getClass().getSimpleName());
                        sb.append("\n");
                        ha.a(next, this.f4672a);
                        if (cqVarA != null) {
                            cqVarA.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.f4672a);
                        }
                        if (!TextUtils.equals(strM102a, as.m102a((Context) this.f4673b))) {
                            break;
                        }
                    }
                    z3 = z;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    try {
                        this.f4672a = new Exception("abnormal exception", th);
                        com.xiaomi.channel.commonutils.logger.b.a(th);
                        if (z) {
                            continue;
                        } else {
                            com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                            sb.append("SMACK: Could not connect to ");
                            sb.append(next);
                            sb.append(" port:");
                            sb.append(i);
                            sb.append(" err:");
                            sb.append(this.f4672a.getClass().getSimpleName());
                            sb.append("\n");
                            ha.a(next, this.f4672a);
                            if (cqVarA != null) {
                                cqVarA.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.f4672a);
                            }
                            if (!TextUtils.equals(strM102a, as.m102a((Context) this.f4673b))) {
                                break;
                            }
                        }
                        z3 = z;
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = z;
                        if (!z2) {
                            com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                            sb.append("SMACK: Could not connect to ");
                            sb.append(next);
                            sb.append(" port:");
                            sb.append(i);
                            sb.append(" err:");
                            sb.append(this.f4672a.getClass().getSimpleName());
                            sb.append("\n");
                            ha.a(next, this.f4672a);
                            if (cqVarA != null) {
                                cqVarA.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.f4672a);
                            }
                            if (!TextUtils.equals(strM102a, as.m102a((Context) this.f4673b))) {
                                z = z2;
                            }
                        }
                        throw th;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                z = z3;
            } catch (Throwable th3) {
                th = th3;
                z = z3;
            }
            z3 = z;
        }
        cu.a().m185c();
        if (!z) {
            throw new fx(sb.toString());
        }
    }

    cq a(String str) {
        cq cqVarA = cu.a().a(str, false);
        if (!cqVarA.b()) {
            gp.a(new fw(this, str));
        }
        return cqVarA;
    }

    @Override // com.xiaomi.push.fm
    /* JADX INFO: renamed from: a */
    public String mo308a() {
        return this.d;
    }

    public Socket a() {
        return new Socket();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected synchronized void mo319a() {
    }

    protected synchronized void a(int i, Exception exc) {
        if (b() == 2) {
            return;
        }
        a(2, i, exc);
        this.f399a = "";
        try {
            this.f413a.close();
        } catch (Throwable unused) {
        }
        this.e = 0L;
        this.f = 0L;
    }

    protected void a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.g < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            if (!as.b(this.f4673b)) {
                return;
            }
            this.c++;
            if (this.c < 2) {
                return;
            }
            String strMo308a = mo308a();
            com.xiaomi.channel.commonutils.logger.b.m17a("max short conn time reached, sink down current host:" + strMo308a);
            a(strMo308a, 0L, exc);
        }
        this.c = 0;
    }

    protected void a(String str, long j, Exception exc) {
        cq cqVarA = cu.a().a(fn.a(), false);
        if (cqVarA != null) {
            cqVarA.b(str, j, 0L, exc);
            cu.a().m185c();
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo302a(boolean z);

    @Override // com.xiaomi.push.fm
    public void a(ff[] ffVarArr) throws fx {
        throw new fx("Don't support send Blob");
    }

    @Override // com.xiaomi.push.fm
    public void b(int i, Exception exc) {
        a(i, exc);
        if ((exc != null || i == 18) && this.g != 0) {
            a(exc);
        }
    }

    @Override // com.xiaomi.push.fm
    public void b(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        mo302a(z);
        if (z) {
            return;
        }
        this.f4673b.a(new fu(this, 13, jCurrentTimeMillis), 10000L);
    }

    public String c() {
        return this.f399a;
    }

    public void c(int i, Exception exc) {
        this.f4673b.a(new fv(this, 2, i, exc));
    }

    public synchronized void e() {
        try {
            if (!c() && !b()) {
                a(0, 0, (Exception) null);
                a(this.f396a);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m17a("WARNING: current xmpp has connected");
        } catch (IOException e) {
            throw new fx(e);
        }
    }

    public void f() {
        this.e = SystemClock.elapsedRealtime();
    }

    public void g() {
        this.f = SystemClock.elapsedRealtime();
    }
}
