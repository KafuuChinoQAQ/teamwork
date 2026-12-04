package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class fd implements ir<fd, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f370a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<fc> f371a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f372b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f369a = new jh("StatsEvents");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4654a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4655b = new iz("", (byte) 11, 2);
    private static final iz c = new iz("", com.umeng.commonsdk.proguard.ap.m, 3);

    public fd() {
    }

    public fd(String str, List<fc> list) {
        this();
        this.f370a = str;
        this.f371a = list;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(fd fdVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(fdVar.getClass())) {
            return getClass().getName().compareTo(fdVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m290a()).compareTo(Boolean.valueOf(fdVar.m290a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m290a() && (iA3 = is.a(this.f370a, fdVar.f370a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(fdVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = is.a(this.f372b, fdVar.f372b)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(fdVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = is.a(this.f371a, fdVar.f371a)) == 0) {
            return 0;
        }
        return iA;
    }

    public fd a(String str) {
        this.f372b = str;
        return this;
    }

    public void a() throws jd {
        if (this.f370a == null) {
            throw new jd("Required field 'uuid' was not present! Struct: " + toString());
        }
        if (this.f371a != null) {
            return;
        }
        throw new jd("Required field 'events' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a == 11) {
                        this.f370a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a == 11) {
                        this.f372b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 15) {
                        ja jaVarMo496a = jcVar.mo496a();
                        this.f371a = new ArrayList(jaVarMo496a.f813a);
                        for (int i = 0; i < jaVarMo496a.f813a; i++) {
                            fc fcVar = new fc();
                            fcVar.a(jcVar);
                            this.f371a.add(fcVar);
                        }
                        jcVar.i();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
            }
            jcVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m290a() {
        return this.f370a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m291a(fd fdVar) {
        if (fdVar == null) {
            return false;
        }
        boolean zM290a = m290a();
        boolean zM290a2 = fdVar.m290a();
        if ((zM290a || zM290a2) && !(zM290a && zM290a2 && this.f370a.equals(fdVar.f370a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = fdVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f372b.equals(fdVar.f372b))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = fdVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f371a.equals(fdVar.f371a);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) {
        a();
        jcVar.a(f369a);
        if (this.f370a != null) {
            jcVar.a(f4654a);
            jcVar.a(this.f370a);
            jcVar.b();
        }
        if (this.f372b != null && b()) {
            jcVar.a(f4655b);
            jcVar.a(this.f372b);
            jcVar.b();
        }
        if (this.f371a != null) {
            jcVar.a(c);
            jcVar.a(new ja((byte) 12, this.f371a.size()));
            Iterator<fc> it = this.f371a.iterator();
            while (it.hasNext()) {
                it.next().b(jcVar);
            }
            jcVar.e();
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public boolean b() {
        return this.f372b != null;
    }

    public boolean c() {
        return this.f371a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof fd)) {
            return m291a((fd) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(");
        sb.append("uuid:");
        String str = this.f370a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        if (b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f372b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("events:");
        List<fc> list = this.f371a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
