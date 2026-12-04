package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class ih implements ir<ih, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f693a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f694a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f695a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f696a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f697a = new BitSet(5);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f698b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f699b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f700b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f701c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f702c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f703d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f704e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f705f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f706g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f707h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f708i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f709j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f710k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f711l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f692a = new jh("XmPushActionRegistrationResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4781a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4782b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 10, 6);
    private static final iz f = new iz("", (byte) 11, 7);
    private static final iz g = new iz("", (byte) 11, 8);
    private static final iz h = new iz("", (byte) 11, 9);
    private static final iz i = new iz("", (byte) 11, 10);
    private static final iz j = new iz("", (byte) 10, 11);
    private static final iz k = new iz("", (byte) 11, 12);
    private static final iz l = new iz("", (byte) 11, 13);
    private static final iz m = new iz("", (byte) 10, 14);
    private static final iz n = new iz("", (byte) 11, 15);
    private static final iz o = new iz("", (byte) 8, 16);
    private static final iz p = new iz("", (byte) 11, 17);
    private static final iz q = new iz("", (byte) 8, 18);
    private static final iz r = new iz("", (byte) 11, 19);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ih ihVar) {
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
        int iA11;
        int iA12;
        int iA13;
        int iA14;
        int iA15;
        int iA16;
        int iA17;
        int iA18;
        if (!getClass().equals(ihVar.getClass())) {
            return getClass().getName().compareTo(ihVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m458a()).compareTo(Boolean.valueOf(ihVar.m458a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m458a() && (iA18 = is.a(this.f696a, ihVar.f696a)) != 0) {
            return iA18;
        }
        int iCompareTo2 = Boolean.valueOf(m460b()).compareTo(Boolean.valueOf(ihVar.m460b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m460b() && (iA17 = is.a(this.f695a, ihVar.f695a)) != 0) {
            return iA17;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ihVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA16 = is.a(this.f700b, ihVar.f700b)) != 0) {
            return iA16;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ihVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA15 = is.a(this.f702c, ihVar.f702c)) != 0) {
            return iA15;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ihVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA14 = is.a(this.f694a, ihVar.f694a)) != 0) {
            return iA14;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ihVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA13 = is.a(this.f703d, ihVar.f703d)) != 0) {
            return iA13;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ihVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA12 = is.a(this.f704e, ihVar.f704e)) != 0) {
            return iA12;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ihVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA11 = is.a(this.f705f, ihVar.f705f)) != 0) {
            return iA11;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ihVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA10 = is.a(this.f706g, ihVar.f706g)) != 0) {
            return iA10;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ihVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA9 = is.a(this.f699b, ihVar.f699b)) != 0) {
            return iA9;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(ihVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA8 = is.a(this.f707h, ihVar.f707h)) != 0) {
            return iA8;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(ihVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA7 = is.a(this.f708i, ihVar.f708i)) != 0) {
            return iA7;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(ihVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA6 = is.a(this.f701c, ihVar.f701c)) != 0) {
            return iA6;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(ihVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA5 = is.a(this.f709j, ihVar.f709j)) != 0) {
            return iA5;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(ihVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA4 = is.a(this.f693a, ihVar.f693a)) != 0) {
            return iA4;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(ihVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA3 = is.a(this.f710k, ihVar.f710k)) != 0) {
            return iA3;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(ihVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA2 = is.a(this.f698b, ihVar.f698b)) != 0) {
            return iA2;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(ihVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!r() || (iA = is.a(this.f711l, ihVar.f711l)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f694a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m456a() {
        return this.f700b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m457a() throws jd {
        if (this.f700b == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f702c != null) {
            return;
        }
        throw new jd("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (e()) {
                    m457a();
                    return;
                }
                throw new jd("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f696a = jcVar.mo500a();
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f695a = new hv();
                        this.f695a.a(jcVar);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f700b = jcVar.mo500a();
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f702c = jcVar.mo500a();
                    }
                    break;
                case 5:
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
                case 6:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f694a = jcVar.mo494a();
                        a(true);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f703d = jcVar.mo500a();
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f704e = jcVar.mo500a();
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f705f = jcVar.mo500a();
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f706g = jcVar.mo500a();
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f699b = jcVar.mo494a();
                        b(true);
                    }
                    break;
                case 12:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f707h = jcVar.mo500a();
                    }
                    break;
                case 13:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f708i = jcVar.mo500a();
                    }
                    break;
                case 14:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f701c = jcVar.mo494a();
                        c(true);
                    }
                    break;
                case 15:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f709j = jcVar.mo500a();
                    }
                    break;
                case 16:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f693a = jcVar.mo493a();
                        d(true);
                    }
                    break;
                case 17:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f710k = jcVar.mo500a();
                    }
                    break;
                case 18:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f698b = jcVar.mo493a();
                        e(true);
                    }
                    break;
                case 19:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f711l = jcVar.mo500a();
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f697a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m458a() {
        return this.f696a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m459a(ih ihVar) {
        if (ihVar == null) {
            return false;
        }
        boolean zM458a = m458a();
        boolean zM458a2 = ihVar.m458a();
        if ((zM458a || zM458a2) && !(zM458a && zM458a2 && this.f696a.equals(ihVar.f696a))) {
            return false;
        }
        boolean zM460b = m460b();
        boolean zM460b2 = ihVar.m460b();
        if ((zM460b || zM460b2) && !(zM460b && zM460b2 && this.f695a.m405a(ihVar.f695a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ihVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f700b.equals(ihVar.f700b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ihVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f702c.equals(ihVar.f702c))) || this.f694a != ihVar.f694a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ihVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f703d.equals(ihVar.f703d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ihVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f704e.equals(ihVar.f704e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ihVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f705f.equals(ihVar.f705f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ihVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f706g.equals(ihVar.f706g))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = ihVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f699b == ihVar.f699b)) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = ihVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f707h.equals(ihVar.f707h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = ihVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f708i.equals(ihVar.f708i))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = ihVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f701c == ihVar.f701c)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = ihVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f709j.equals(ihVar.f709j))) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = ihVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f693a == ihVar.f693a)) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = ihVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f710k.equals(ihVar.f710k))) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = ihVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f698b == ihVar.f698b)) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = ihVar.r();
        if (zR || zR2) {
            return zR && zR2 && this.f711l.equals(ihVar.f711l);
        }
        return true;
    }

    public String b() {
        return this.f706g;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m457a();
        jcVar.a(f692a);
        if (this.f696a != null && m458a()) {
            jcVar.a(f4781a);
            jcVar.a(this.f696a);
            jcVar.b();
        }
        if (this.f695a != null && m460b()) {
            jcVar.a(f4782b);
            this.f695a.b(jcVar);
            jcVar.b();
        }
        if (this.f700b != null) {
            jcVar.a(c);
            jcVar.a(this.f700b);
            jcVar.b();
        }
        if (this.f702c != null) {
            jcVar.a(d);
            jcVar.a(this.f702c);
            jcVar.b();
        }
        jcVar.a(e);
        jcVar.a(this.f694a);
        jcVar.b();
        if (this.f703d != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f703d);
            jcVar.b();
        }
        if (this.f704e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f704e);
            jcVar.b();
        }
        if (this.f705f != null && h()) {
            jcVar.a(h);
            jcVar.a(this.f705f);
            jcVar.b();
        }
        if (this.f706g != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f706g);
            jcVar.b();
        }
        if (j()) {
            jcVar.a(j);
            jcVar.a(this.f699b);
            jcVar.b();
        }
        if (this.f707h != null && k()) {
            jcVar.a(k);
            jcVar.a(this.f707h);
            jcVar.b();
        }
        if (this.f708i != null && l()) {
            jcVar.a(l);
            jcVar.a(this.f708i);
            jcVar.b();
        }
        if (m()) {
            jcVar.a(m);
            jcVar.a(this.f701c);
            jcVar.b();
        }
        if (this.f709j != null && n()) {
            jcVar.a(n);
            jcVar.a(this.f709j);
            jcVar.b();
        }
        if (o()) {
            jcVar.a(o);
            jcVar.mo504a(this.f693a);
            jcVar.b();
        }
        if (this.f710k != null && p()) {
            jcVar.a(p);
            jcVar.a(this.f710k);
            jcVar.b();
        }
        if (q()) {
            jcVar.a(q);
            jcVar.mo504a(this.f698b);
            jcVar.b();
        }
        if (this.f711l != null && r()) {
            jcVar.a(r);
            jcVar.a(this.f711l);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f697a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m460b() {
        return this.f695a != null;
    }

    public void c(boolean z) {
        this.f697a.set(2, z);
    }

    public boolean c() {
        return this.f700b != null;
    }

    public void d(boolean z) {
        this.f697a.set(3, z);
    }

    public boolean d() {
        return this.f702c != null;
    }

    public void e(boolean z) {
        this.f697a.set(4, z);
    }

    public boolean e() {
        return this.f697a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ih)) {
            return m459a((ih) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f703d != null;
    }

    public boolean g() {
        return this.f704e != null;
    }

    public boolean h() {
        return this.f705f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f706g != null;
    }

    public boolean j() {
        return this.f697a.get(1);
    }

    public boolean k() {
        return this.f707h != null;
    }

    public boolean l() {
        return this.f708i != null;
    }

    public boolean m() {
        return this.f697a.get(2);
    }

    public boolean n() {
        return this.f709j != null;
    }

    public boolean o() {
        return this.f697a.get(3);
    }

    public boolean p() {
        return this.f710k != null;
    }

    public boolean q() {
        return this.f697a.get(4);
    }

    public boolean r() {
        return this.f711l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionRegistrationResult(");
        if (m458a()) {
            sb.append("debug:");
            String str = this.f696a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m460b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hv hvVar = this.f695a;
            if (hvVar == null) {
                sb.append("null");
            } else {
                sb.append(hvVar);
            }
            z = false;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f700b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f702c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f694a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f703d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (g()) {
            sb.append(", ");
            sb.append("regId:");
            String str5 = this.f704e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("regSecret:");
            String str6 = this.f705f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str7 = this.f706g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (j()) {
            sb.append(", ");
            sb.append("registeredAt:");
            sb.append(this.f699b);
        }
        if (k()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f707h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        if (l()) {
            sb.append(", ");
            sb.append("clientId:");
            String str9 = this.f708i;
            if (str9 == null) {
                str9 = "null";
            }
            sb.append(str9);
        }
        if (m()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f701c);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str10 = this.f709j;
            if (str10 == null) {
                str10 = "null";
            }
            sb.append(str10);
        }
        if (o()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f693a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("hybridPushEndpoint:");
            String str11 = this.f710k;
            if (str11 == null) {
                str11 = "null";
            }
            sb.append(str11);
        }
        if (q()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f698b);
        }
        if (r()) {
            sb.append(", ");
            sb.append("region:");
            String str12 = this.f711l;
            if (str12 == null) {
                str12 = "null";
            }
            sb.append(str12);
        }
        sb.append(")");
        return sb.toString();
    }
}
