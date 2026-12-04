package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class fc implements ir<fc, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f358a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f359a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f360a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f361a = new BitSet(6);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f362b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f363b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f364c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f365c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public int f366d;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f367d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public int f368e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f357a = new jh("StatsEvent");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4652a = new iz("", (byte) 3, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4653b = new iz("", (byte) 8, 2);
    private static final iz c = new iz("", (byte) 8, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 8, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", (byte) 11, 8);
    private static final iz i = new iz("", (byte) 8, 9);
    private static final iz j = new iz("", (byte) 8, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(fc fcVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        if (!getClass().equals(fcVar.getClass())) {
            return getClass().getName().compareTo(fcVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m288a()).compareTo(Boolean.valueOf(fcVar.m288a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m288a() && (iA10 = is.a(this.f358a, fcVar.f358a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(fcVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = is.a(this.f359a, fcVar.f359a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(fcVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = is.a(this.f362b, fcVar.f362b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(fcVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = is.a(this.f360a, fcVar.f360a)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(fcVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = is.a(this.f363b, fcVar.f363b)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(fcVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = is.a(this.f364c, fcVar.f364c)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(fcVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = is.a(this.f365c, fcVar.f365c)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(fcVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = is.a(this.f367d, fcVar.f367d)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(fcVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = is.a(this.f366d, fcVar.f366d)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(fcVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = is.a(this.f368e, fcVar.f368e)) == 0) {
            return 0;
        }
        return iA;
    }

    public fc a(byte b2) {
        this.f358a = b2;
        a(true);
        return this;
    }

    public fc a(int i2) {
        this.f359a = i2;
        b(true);
        return this;
    }

    public fc a(String str) {
        this.f360a = str;
        return this;
    }

    public void a() throws jd {
        if (this.f360a != null) {
            return;
        }
        throw new jd("Required field 'connpt' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (!m288a()) {
                    throw new jd("Required field 'chid' was not found in serialized data! Struct: " + toString());
                }
                if (!b()) {
                    throw new jd("Required field 'type' was not found in serialized data! Struct: " + toString());
                }
                if (c()) {
                    a();
                    return;
                }
                throw new jd("Required field 'value' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 3) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f358a = jcVar.a();
                        a(true);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f359a = jcVar.mo493a();
                        b(true);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f362b = jcVar.mo493a();
                        c(true);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f360a = jcVar.mo500a();
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f363b = jcVar.mo500a();
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f364c = jcVar.mo493a();
                        d(true);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f365c = jcVar.mo500a();
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f367d = jcVar.mo500a();
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f366d = jcVar.mo493a();
                        e(true);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f368e = jcVar.mo493a();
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
        this.f361a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m288a() {
        return this.f361a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m289a(fc fcVar) {
        if (fcVar == null || this.f358a != fcVar.f358a || this.f359a != fcVar.f359a || this.f362b != fcVar.f362b) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = fcVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f360a.equals(fcVar.f360a))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = fcVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f363b.equals(fcVar.f363b))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = fcVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f364c == fcVar.f364c)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = fcVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f365c.equals(fcVar.f365c))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = fcVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f367d.equals(fcVar.f367d))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = fcVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f366d == fcVar.f366d)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = fcVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f368e == fcVar.f368e;
        }
        return true;
    }

    public fc b(int i2) {
        this.f362b = i2;
        c(true);
        return this;
    }

    public fc b(String str) {
        this.f363b = str;
        return this;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) {
        a();
        jcVar.a(f357a);
        jcVar.a(f4652a);
        jcVar.a(this.f358a);
        jcVar.b();
        jcVar.a(f4653b);
        jcVar.mo504a(this.f359a);
        jcVar.b();
        jcVar.a(c);
        jcVar.mo504a(this.f362b);
        jcVar.b();
        if (this.f360a != null) {
            jcVar.a(d);
            jcVar.a(this.f360a);
            jcVar.b();
        }
        if (this.f363b != null && e()) {
            jcVar.a(e);
            jcVar.a(this.f363b);
            jcVar.b();
        }
        if (f()) {
            jcVar.a(f);
            jcVar.mo504a(this.f364c);
            jcVar.b();
        }
        if (this.f365c != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f365c);
            jcVar.b();
        }
        if (this.f367d != null && h()) {
            jcVar.a(h);
            jcVar.a(this.f367d);
            jcVar.b();
        }
        if (i()) {
            jcVar.a(i);
            jcVar.mo504a(this.f366d);
            jcVar.b();
        }
        if (j()) {
            jcVar.a(j);
            jcVar.mo504a(this.f368e);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f361a.set(1, z);
    }

    public boolean b() {
        return this.f361a.get(1);
    }

    public fc c(int i2) {
        this.f364c = i2;
        d(true);
        return this;
    }

    public fc c(String str) {
        this.f365c = str;
        return this;
    }

    public void c(boolean z) {
        this.f361a.set(2, z);
    }

    public boolean c() {
        return this.f361a.get(2);
    }

    public fc d(int i2) {
        this.f366d = i2;
        e(true);
        return this;
    }

    public fc d(String str) {
        this.f367d = str;
        return this;
    }

    public void d(boolean z) {
        this.f361a.set(3, z);
    }

    public boolean d() {
        return this.f360a != null;
    }

    public void e(boolean z) {
        this.f361a.set(4, z);
    }

    public boolean e() {
        return this.f363b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof fc)) {
            return m289a((fc) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f361a.set(5, z);
    }

    public boolean f() {
        return this.f361a.get(3);
    }

    public boolean g() {
        return this.f365c != null;
    }

    public boolean h() {
        return this.f367d != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f361a.get(4);
    }

    public boolean j() {
        return this.f361a.get(5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(");
        sb.append("chid:");
        sb.append((int) this.f358a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f359a);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f362b);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f360a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        if (e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f363b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        if (f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f364c);
        }
        if (g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f365c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f367d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f366d);
        }
        if (j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f368e);
        }
        sb.append(")");
        return sb.toString();
    }
}
