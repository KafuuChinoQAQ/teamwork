package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class hr implements ir<hr, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f513a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f514a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f515a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f516a = new BitSet(6);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f517a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f518b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f519b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f520c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f512a = new jh("OnlineConfigItem");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4750a = new iz("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4751b = new iz("", (byte) 8, 2);
    private static final iz c = new iz("", (byte) 2, 3);
    private static final iz d = new iz("", (byte) 8, 4);
    private static final iz e = new iz("", (byte) 10, 5);
    private static final iz f = new iz("", (byte) 11, 6);
    private static final iz g = new iz("", (byte) 2, 7);

    public int a() {
        return this.f513a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hr hrVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!getClass().equals(hrVar.getClass())) {
            return getClass().getName().compareTo(hrVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m381a()).compareTo(Boolean.valueOf(hrVar.m381a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m381a() && (iA7 = is.a(this.f513a, hrVar.f513a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(m383b()).compareTo(Boolean.valueOf(hrVar.m383b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m383b() && (iA6 = is.a(this.f518b, hrVar.f518b)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(m384c()).compareTo(Boolean.valueOf(hrVar.m384c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m384c() && (iA5 = is.a(this.f517a, hrVar.f517a)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hrVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = is.a(this.f520c, hrVar.f520c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hrVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = is.a(this.f514a, hrVar.f514a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hrVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = is.a(this.f515a, hrVar.f515a)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hrVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!h() || (iA = is.a(this.f519b, hrVar.f519b)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m378a() {
        return this.f514a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m379a() {
        return this.f515a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m380a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                m380a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f513a = jcVar.mo493a();
                        a(true);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f518b = jcVar.mo493a();
                        b(true);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 2) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f517a = jcVar.mo505a();
                        c(true);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f520c = jcVar.mo493a();
                        d(true);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f514a = jcVar.mo494a();
                        e(true);
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f515a = jcVar.mo500a();
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 2) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f519b = jcVar.mo505a();
                        f(true);
                    }
                    break;
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f516a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m381a() {
        return this.f516a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m382a(hr hrVar) {
        if (hrVar == null) {
            return false;
        }
        boolean zM381a = m381a();
        boolean zM381a2 = hrVar.m381a();
        if ((zM381a || zM381a2) && !(zM381a && zM381a2 && this.f513a == hrVar.f513a)) {
            return false;
        }
        boolean zM383b = m383b();
        boolean zM383b2 = hrVar.m383b();
        if ((zM383b || zM383b2) && !(zM383b && zM383b2 && this.f518b == hrVar.f518b)) {
            return false;
        }
        boolean zM384c = m384c();
        boolean zM384c2 = hrVar.m384c();
        if ((zM384c || zM384c2) && !(zM384c && zM384c2 && this.f517a == hrVar.f517a)) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hrVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f520c == hrVar.f520c)) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = hrVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f514a == hrVar.f514a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hrVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f515a.equals(hrVar.f515a))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hrVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f519b == hrVar.f519b;
        }
        return true;
    }

    public int b() {
        return this.f518b;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) {
        m380a();
        jcVar.a(f512a);
        if (m381a()) {
            jcVar.a(f4750a);
            jcVar.mo504a(this.f513a);
            jcVar.b();
        }
        if (m383b()) {
            jcVar.a(f4751b);
            jcVar.mo504a(this.f518b);
            jcVar.b();
        }
        if (m384c()) {
            jcVar.a(c);
            jcVar.a(this.f517a);
            jcVar.b();
        }
        if (d()) {
            jcVar.a(d);
            jcVar.mo504a(this.f520c);
            jcVar.b();
        }
        if (e()) {
            jcVar.a(e);
            jcVar.a(this.f514a);
            jcVar.b();
        }
        if (this.f515a != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f515a);
            jcVar.b();
        }
        if (h()) {
            jcVar.a(g);
            jcVar.a(this.f519b);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f516a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m383b() {
        return this.f516a.get(1);
    }

    public int c() {
        return this.f520c;
    }

    public void c(boolean z) {
        this.f516a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m384c() {
        return this.f516a.get(2);
    }

    public void d(boolean z) {
        this.f516a.set(3, z);
    }

    public boolean d() {
        return this.f516a.get(3);
    }

    public void e(boolean z) {
        this.f516a.set(4, z);
    }

    public boolean e() {
        return this.f516a.get(4);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hr)) {
            return m382a((hr) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f516a.set(5, z);
    }

    public boolean f() {
        return this.f515a != null;
    }

    public boolean g() {
        return this.f519b;
    }

    public boolean h() {
        return this.f516a.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        if (m381a()) {
            sb.append("key:");
            sb.append(this.f513a);
            z = false;
        } else {
            z = true;
        }
        if (m383b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f518b);
            z = false;
        }
        if (m384c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f517a);
            z = false;
        }
        if (d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f520c);
            z = false;
        }
        if (e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f514a);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f515a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        }
        if (h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f519b);
        }
        sb.append(")");
        return sb.toString();
    }
}
