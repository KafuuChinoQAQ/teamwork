package com.xiaomi.push;

import android.util.Pair;
import com.xiaomi.push.service.XMPushService;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class fm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f4665a = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f393a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected fn f396a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected XMPushService f398a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f394a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected long f395a = -1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected volatile long f403b = 0;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    protected volatile long f406c = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private LinkedList<Pair<Integer, Long>> f401a = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Collection<fp> f400a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected final Map<fr, a> f402a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected final Map<fr, a> f405b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected fy f397a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected String f399a = "";

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected String f404b = "";
    private int c = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f4666b = f4665a.getAndIncrement();
    private long e = 0;
    protected long d = 0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private fr f4667a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private fz f407a;

        public a(fr frVar, fz fzVar) {
            this.f4667a = frVar;
            this.f407a = fzVar;
        }

        public void a(ff ffVar) {
            this.f4667a.a(ffVar);
        }

        public void a(gd gdVar) {
            fz fzVar = this.f407a;
            if (fzVar == null || fzVar.mo134a(gdVar)) {
                this.f4667a.a(gdVar);
            }
        }
    }

    static {
        f393a = false;
        try {
            f393a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        fs.m317a();
    }

    protected fm(XMPushService xMPushService, fn fnVar) {
        this.f396a = fnVar;
        this.f398a = xMPushService;
        m310b();
    }

    private String a(int i) {
        if (i == 1) {
            return "connected";
        }
        if (i == 0) {
            return "connecting";
        }
        return i == 2 ? "disconnected" : "unknown";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m305a(int i) {
        synchronized (this.f401a) {
            try {
                if (i == 1) {
                    this.f401a.clear();
                } else {
                    this.f401a.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                    if (this.f401a.size() > 6) {
                        this.f401a.remove(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a() {
        return this.f394a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m306a() {
        return this.f406c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public fn m307a() {
        return this.f396a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo308a() {
        return this.f396a.c();
    }

    public void a(int i, int i2, Exception exc) {
        int i3 = this.c;
        if (i != i3) {
            com.xiaomi.channel.commonutils.logger.b.m17a(String.format("update the connection status. %1$s -> %2$s : %3$s ", a(i3), a(i), com.xiaomi.push.service.ap.a(i2)));
        }
        if (as.b(this.f398a)) {
            m305a(i);
        }
        if (i == 1) {
            this.f398a.a(10);
            if (this.c != 0) {
                com.xiaomi.channel.commonutils.logger.b.m17a("try set connected while not connecting.");
            }
            this.c = i;
            Iterator<fp> it = this.f400a.iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            return;
        }
        if (i == 0) {
            if (this.c != 2) {
                com.xiaomi.channel.commonutils.logger.b.m17a("try set connecting while not disconnected.");
            }
            this.c = i;
            Iterator<fp> it2 = this.f400a.iterator();
            while (it2.hasNext()) {
                it2.next().b(this);
            }
            return;
        }
        if (i == 2) {
            this.f398a.a(10);
            int i4 = this.c;
            if (i4 == 0) {
                Iterator<fp> it3 = this.f400a.iterator();
                while (it3.hasNext()) {
                    it3.next().a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                Iterator<fp> it4 = this.f400a.iterator();
                while (it4.hasNext()) {
                    it4.next().a(this, i2, exc);
                }
            }
            this.c = i;
        }
    }

    public void a(fp fpVar) {
        if (fpVar == null || this.f400a.contains(fpVar)) {
            return;
        }
        this.f400a.add(fpVar);
    }

    public void a(fr frVar, fz fzVar) {
        if (frVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f402a.put(frVar, new a(frVar, fzVar));
    }

    public abstract void a(gd gdVar);

    public abstract void a(com.xiaomi.push.service.al.b bVar);

    public synchronized void a(String str) {
        if (this.c == 0) {
            com.xiaomi.channel.commonutils.logger.b.m17a("setChallenge hash = " + ax.a(str).substring(0, 8));
            this.f399a = str;
            a(1, 0, null);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m17a("ignore setChallenge because connection was disconnected");
        }
    }

    public abstract void a(String str, String str2);

    public abstract void a(ff[] ffVarArr);

    /* JADX INFO: renamed from: a */
    public boolean mo303a() {
        return false;
    }

    public synchronized boolean a(long j) {
        return this.e >= j;
    }

    public int b() {
        return this.c;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m309b() {
        return this.f396a.b();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m310b() {
        String property;
        if (this.f396a.m315a() && this.f397a == null) {
            Class<?> cls = null;
            try {
                property = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                property = null;
            }
            if (property != null) {
                try {
                    cls = Class.forName(property);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (cls == null) {
                this.f397a = new bi(this);
                return;
            }
            try {
                this.f397a = (fy) cls.getConstructor(fm.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e2) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e2);
            }
        }
    }

    public abstract void b(int i, Exception exc);

    public abstract void b(ff ffVar);

    public void b(fp fpVar) {
        this.f400a.remove(fpVar);
    }

    public void b(fr frVar, fz fzVar) {
        if (frVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f405b.put(frVar, new a(frVar, fzVar));
    }

    public abstract void b(boolean z);

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m311b() {
        return this.c == 0;
    }

    public synchronized void c() {
        this.e = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m312c() {
        return this.c == 1;
    }

    public void d() {
        synchronized (this.f401a) {
            this.f401a.clear();
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public synchronized boolean m313d() {
        return System.currentTimeMillis() - this.e < ((long) fs.a());
    }

    public synchronized boolean e() {
        return System.currentTimeMillis() - this.d < ((long) (fs.a() << 1));
    }
}
