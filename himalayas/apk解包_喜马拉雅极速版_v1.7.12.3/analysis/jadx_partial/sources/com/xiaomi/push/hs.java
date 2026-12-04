package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class hs implements ir<hs, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f522a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ht f523a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f524a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f525a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f526a = new BitSet(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f527a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f528b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f529b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f530c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f531c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f532d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f533e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f534f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f535g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f536h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f537i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f538j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f539k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f540l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f521a = new jh("PushMessage");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4752a = new iz("", (byte) 12, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4753b = new iz("", (byte) 11, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 10, 5);
    private static final iz f = new iz("", (byte) 10, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", (byte) 11, 8);
    private static final iz i = new iz("", (byte) 11, 9);
    private static final iz j = new iz("", (byte) 11, 10);
    private static final iz k = new iz("", (byte) 11, 11);
    private static final iz l = new iz("", (byte) 12, 12);
    private static final iz m = new iz("", (byte) 11, 13);
    private static final iz n = new iz("", (byte) 2, 14);
    private static final iz o = new iz("", (byte) 11, 15);
    private static final iz p = new iz("", (byte) 10, 16);
    private static final iz q = new iz("", (byte) 11, 20);
    private static final iz r = new iz("", (byte) 11, 21);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hs hsVar) {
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
        if (!getClass().equals(hsVar.getClass())) {
            return getClass().getName().compareTo(hsVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m387a()).compareTo(Boolean.valueOf(hsVar.m387a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m387a() && (iA18 = is.a(this.f524a, hsVar.f524a)) != 0) {
            return iA18;
        }
        int iCompareTo2 = Boolean.valueOf(m389b()).compareTo(Boolean.valueOf(hsVar.m389b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m389b() && (iA17 = is.a(this.f525a, hsVar.f525a)) != 0) {
            return iA17;
        }
        int iCompareTo3 = Boolean.valueOf(m390c()).compareTo(Boolean.valueOf(hsVar.m390c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m390c() && (iA16 = is.a(this.f529b, hsVar.f529b)) != 0) {
            return iA16;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hsVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA15 = is.a(this.f531c, hsVar.f531c)) != 0) {
            return iA15;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hsVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA14 = is.a(this.f522a, hsVar.f522a)) != 0) {
            return iA14;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hsVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA13 = is.a(this.f528b, hsVar.f528b)) != 0) {
            return iA13;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hsVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA12 = is.a(this.f532d, hsVar.f532d)) != 0) {
            return iA12;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hsVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA11 = is.a(this.f533e, hsVar.f533e)) != 0) {
            return iA11;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hsVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA10 = is.a(this.f534f, hsVar.f534f)) != 0) {
            return iA10;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hsVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA9 = is.a(this.f535g, hsVar.f535g)) != 0) {
            return iA9;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hsVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA8 = is.a(this.f536h, hsVar.f536h)) != 0) {
            return iA8;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hsVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA7 = is.a(this.f523a, hsVar.f523a)) != 0) {
            return iA7;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hsVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA6 = is.a(this.f537i, hsVar.f537i)) != 0) {
            return iA6;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hsVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA5 = is.a(this.f527a, hsVar.f527a)) != 0) {
            return iA5;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hsVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA4 = is.a(this.f538j, hsVar.f538j)) != 0) {
            return iA4;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(hsVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA3 = is.a(this.f530c, hsVar.f530c)) != 0) {
            return iA3;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(hsVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA2 = is.a(this.f539k, hsVar.f539k)) != 0) {
            return iA2;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(hsVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!r() || (iA = is.a(this.f540l, hsVar.f540l)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f522a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m385a() {
        return this.f525a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m386a() throws jd {
        if (this.f525a == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f529b == null) {
            throw new jd("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f531c != null) {
            return;
        }
        throw new jd("Required field 'payload' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                m386a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f524a = new hv();
                        this.f524a.a(jcVar);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f525a = jcVar.mo500a();
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f529b = jcVar.mo500a();
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f531c = jcVar.mo500a();
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f522a = jcVar.mo494a();
                        a(true);
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f528b = jcVar.mo494a();
                        b(true);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f532d = jcVar.mo500a();
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f533e = jcVar.mo500a();
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f534f = jcVar.mo500a();
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f535g = jcVar.mo500a();
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f536h = jcVar.mo500a();
                    }
                    break;
                case 12:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f523a = new ht();
                        this.f523a.a(jcVar);
                    }
                    break;
                case 13:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f537i = jcVar.mo500a();
                    }
                    break;
                case 14:
                    if (izVarMo495a.f4806a != 2) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f527a = jcVar.mo505a();
                        c(true);
                    }
                    break;
                case 15:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f538j = jcVar.mo500a();
                    }
                    break;
                case 16:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f530c = jcVar.mo494a();
                        d(true);
                    }
                    break;
                case 17:
                case 18:
                case 19:
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
                case 20:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f539k = jcVar.mo500a();
                    }
                    break;
                case 21:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f540l = jcVar.mo500a();
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f526a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m387a() {
        return this.f524a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m388a(hs hsVar) {
        if (hsVar == null) {
            return false;
        }
        boolean zM387a = m387a();
        boolean zM387a2 = hsVar.m387a();
        if ((zM387a || zM387a2) && !(zM387a && zM387a2 && this.f524a.m405a(hsVar.f524a))) {
            return false;
        }
        boolean zM389b = m389b();
        boolean zM389b2 = hsVar.m389b();
        if ((zM389b || zM389b2) && !(zM389b && zM389b2 && this.f525a.equals(hsVar.f525a))) {
            return false;
        }
        boolean zM390c = m390c();
        boolean zM390c2 = hsVar.m390c();
        if ((zM390c || zM390c2) && !(zM390c && zM390c2 && this.f529b.equals(hsVar.f529b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hsVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f531c.equals(hsVar.f531c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = hsVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f522a == hsVar.f522a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hsVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f528b == hsVar.f528b)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hsVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f532d.equals(hsVar.f532d))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hsVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f533e.equals(hsVar.f533e))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hsVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f534f.equals(hsVar.f534f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hsVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f535g.equals(hsVar.f535g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = hsVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f536h.equals(hsVar.f536h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = hsVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f523a.m397a(hsVar.f523a))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = hsVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f537i.equals(hsVar.f537i))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = hsVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f527a == hsVar.f527a)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = hsVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f538j.equals(hsVar.f538j))) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = hsVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f530c == hsVar.f530c)) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = hsVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f539k.equals(hsVar.f539k))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = hsVar.r();
        if (zR || zR2) {
            return zR && zR2 && this.f540l.equals(hsVar.f540l);
        }
        return true;
    }

    public String b() {
        return this.f529b;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m386a();
        jcVar.a(f521a);
        if (this.f524a != null && m387a()) {
            jcVar.a(f4752a);
            this.f524a.b(jcVar);
            jcVar.b();
        }
        if (this.f525a != null) {
            jcVar.a(f4753b);
            jcVar.a(this.f525a);
            jcVar.b();
        }
        if (this.f529b != null) {
            jcVar.a(c);
            jcVar.a(this.f529b);
            jcVar.b();
        }
        if (this.f531c != null) {
            jcVar.a(d);
            jcVar.a(this.f531c);
            jcVar.b();
        }
        if (e()) {
            jcVar.a(e);
            jcVar.a(this.f522a);
            jcVar.b();
        }
        if (f()) {
            jcVar.a(f);
            jcVar.a(this.f528b);
            jcVar.b();
        }
        if (this.f532d != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f532d);
            jcVar.b();
        }
        if (this.f533e != null && h()) {
            jcVar.a(h);
            jcVar.a(this.f533e);
            jcVar.b();
        }
        if (this.f534f != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f534f);
            jcVar.b();
        }
        if (this.f535g != null && j()) {
            jcVar.a(j);
            jcVar.a(this.f535g);
            jcVar.b();
        }
        if (this.f536h != null && k()) {
            jcVar.a(k);
            jcVar.a(this.f536h);
            jcVar.b();
        }
        if (this.f523a != null && l()) {
            jcVar.a(l);
            this.f523a.b(jcVar);
            jcVar.b();
        }
        if (this.f537i != null && m()) {
            jcVar.a(m);
            jcVar.a(this.f537i);
            jcVar.b();
        }
        if (n()) {
            jcVar.a(n);
            jcVar.a(this.f527a);
            jcVar.b();
        }
        if (this.f538j != null && o()) {
            jcVar.a(o);
            jcVar.a(this.f538j);
            jcVar.b();
        }
        if (p()) {
            jcVar.a(p);
            jcVar.a(this.f530c);
            jcVar.b();
        }
        if (this.f539k != null && q()) {
            jcVar.a(q);
            jcVar.a(this.f539k);
            jcVar.b();
        }
        if (this.f540l != null && r()) {
            jcVar.a(r);
            jcVar.a(this.f540l);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f526a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m389b() {
        return this.f525a != null;
    }

    public String c() {
        return this.f531c;
    }

    public void c(boolean z) {
        this.f526a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m390c() {
        return this.f529b != null;
    }

    public void d(boolean z) {
        this.f526a.set(3, z);
    }

    public boolean d() {
        return this.f531c != null;
    }

    public boolean e() {
        return this.f526a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hs)) {
            return m388a((hs) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f526a.get(1);
    }

    public boolean g() {
        return this.f532d != null;
    }

    public boolean h() {
        return this.f533e != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f534f != null;
    }

    public boolean j() {
        return this.f535g != null;
    }

    public boolean k() {
        return this.f536h != null;
    }

    public boolean l() {
        return this.f523a != null;
    }

    public boolean m() {
        return this.f537i != null;
    }

    public boolean n() {
        return this.f526a.get(2);
    }

    public boolean o() {
        return this.f538j != null;
    }

    public boolean p() {
        return this.f526a.get(3);
    }

    public boolean q() {
        return this.f539k != null;
    }

    public boolean r() {
        return this.f540l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m387a()) {
            sb.append("to:");
            hv hvVar = this.f524a;
            if (hvVar == null) {
                sb.append("null");
            } else {
                sb.append(hvVar);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f525a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f529b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f531c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        if (e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f522a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f528b);
        }
        if (g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f532d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f533e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f534f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f535g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f536h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        if (l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            ht htVar = this.f523a;
            if (htVar == null) {
                sb.append("null");
            } else {
                sb.append(htVar);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f537i;
            if (str9 == null) {
                str9 = "null";
            }
            sb.append(str9);
        }
        if (n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f527a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f538j;
            if (str10 == null) {
                str10 = "null";
            }
            sb.append(str10);
        }
        if (p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f530c);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f539k;
            if (str11 == null) {
                str11 = "null";
            }
            sb.append(str11);
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f540l;
            if (str12 == null) {
                str12 = "null";
            }
            sb.append(str12);
        }
        sb.append(")");
        return sb.toString();
    }
}
