package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class hw implements ir<hw, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f567a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f568a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f569a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ij f570a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f571a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f573a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public short f574a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f576b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public short f577b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f578c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f579d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f580e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f581f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f582g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f583h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f584i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f585j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f586k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f587l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f566a = new jh("XmPushActionAckMessage");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4760a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4761b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 10, 5);
    private static final iz f = new iz("", (byte) 11, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", (byte) 12, 8);
    private static final iz i = new iz("", (byte) 11, 9);
    private static final iz j = new iz("", (byte) 11, 10);
    private static final iz k = new iz("", (byte) 2, 11);
    private static final iz l = new iz("", (byte) 11, 12);
    private static final iz m = new iz("", (byte) 11, 13);
    private static final iz n = new iz("", (byte) 11, 14);
    private static final iz o = new iz("", (byte) 6, 15);
    private static final iz p = new iz("", (byte) 6, 16);
    private static final iz q = new iz("", (byte) 11, 20);
    private static final iz r = new iz("", (byte) 11, 21);
    private static final iz s = new iz("", (byte) 8, 22);
    private static final iz t = new iz("", com.umeng.commonsdk.proguard.ap.k, 23);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f572a = new BitSet(5);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f575a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hw hwVar) {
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
        int iA19;
        int iA20;
        if (!getClass().equals(hwVar.getClass())) {
            return getClass().getName().compareTo(hwVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m406a()).compareTo(Boolean.valueOf(hwVar.m406a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m406a() && (iA20 = is.a(this.f571a, hwVar.f571a)) != 0) {
            return iA20;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hwVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA19 = is.a(this.f569a, hwVar.f569a)) != 0) {
            return iA19;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hwVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA18 = is.a(this.f576b, hwVar.f576b)) != 0) {
            return iA18;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hwVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA17 = is.a(this.f578c, hwVar.f578c)) != 0) {
            return iA17;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hwVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA16 = is.a(this.f568a, hwVar.f568a)) != 0) {
            return iA16;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hwVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA15 = is.a(this.f579d, hwVar.f579d)) != 0) {
            return iA15;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hwVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA14 = is.a(this.f580e, hwVar.f580e)) != 0) {
            return iA14;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hwVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA13 = is.a(this.f570a, hwVar.f570a)) != 0) {
            return iA13;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hwVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA12 = is.a(this.f581f, hwVar.f581f)) != 0) {
            return iA12;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hwVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA11 = is.a(this.f582g, hwVar.f582g)) != 0) {
            return iA11;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hwVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA10 = is.a(this.f575a, hwVar.f575a)) != 0) {
            return iA10;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hwVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA9 = is.a(this.f583h, hwVar.f583h)) != 0) {
            return iA9;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hwVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA8 = is.a(this.f584i, hwVar.f584i)) != 0) {
            return iA8;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hwVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA7 = is.a(this.f585j, hwVar.f585j)) != 0) {
            return iA7;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hwVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA6 = is.a(this.f574a, hwVar.f574a)) != 0) {
            return iA6;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(hwVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA5 = is.a(this.f577b, hwVar.f577b)) != 0) {
            return iA5;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(hwVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA4 = is.a(this.f586k, hwVar.f586k)) != 0) {
            return iA4;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(hwVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA3 = is.a(this.f587l, hwVar.f587l)) != 0) {
            return iA3;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(hwVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA2 = is.a(this.f567a, hwVar.f567a)) != 0) {
            return iA2;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(hwVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (!t() || (iA = is.a(this.f573a, hwVar.f573a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hw a(long j2) {
        this.f568a = j2;
        a(true);
        return this;
    }

    public hw a(String str) {
        this.f576b = str;
        return this;
    }

    public hw a(short s2) {
        this.f574a = s2;
        c(true);
        return this;
    }

    public void a() throws jd {
        if (this.f576b == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f578c != null) {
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
                    a();
                    return;
                }
                throw new jd("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a == 11) {
                        this.f571a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a == 12) {
                        this.f569a = new hv();
                        this.f569a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 11) {
                        this.f576b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a == 11) {
                        this.f578c = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a == 10) {
                        this.f568a = jcVar.mo494a();
                        a(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a == 11) {
                        this.f579d = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a == 11) {
                        this.f580e = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a == 12) {
                        this.f570a = new ij();
                        this.f570a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a == 11) {
                        this.f581f = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a == 11) {
                        this.f582g = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a == 2) {
                        this.f575a = jcVar.mo505a();
                        b(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 12:
                    if (izVarMo495a.f4806a == 11) {
                        this.f583h = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 13:
                    if (izVarMo495a.f4806a == 11) {
                        this.f584i = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 14:
                    if (izVarMo495a.f4806a == 11) {
                        this.f585j = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 15:
                    if (izVarMo495a.f4806a == 6) {
                        this.f574a = jcVar.mo502a();
                        c(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 16:
                    if (izVarMo495a.f4806a == 6) {
                        this.f577b = jcVar.mo502a();
                        d(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 17:
                case 18:
                case 19:
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
                case 20:
                    if (izVarMo495a.f4806a == 11) {
                        this.f586k = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 21:
                    if (izVarMo495a.f4806a == 11) {
                        this.f587l = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 22:
                    if (izVarMo495a.f4806a == 8) {
                        this.f567a = jcVar.mo493a();
                        e(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 23:
                    if (izVarMo495a.f4806a == 13) {
                        jb jbVarMo497a = jcVar.mo497a();
                        this.f573a = new HashMap(jbVarMo497a.f814a * 2);
                        for (int i2 = 0; i2 < jbVarMo497a.f814a; i2++) {
                            this.f573a.put(jcVar.mo500a(), jcVar.mo500a());
                        }
                        jcVar.h();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f572a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m406a() {
        return this.f571a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m407a(hw hwVar) {
        if (hwVar == null) {
            return false;
        }
        boolean zM406a = m406a();
        boolean zM406a2 = hwVar.m406a();
        if ((zM406a || zM406a2) && !(zM406a && zM406a2 && this.f571a.equals(hwVar.f571a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hwVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f569a.m405a(hwVar.f569a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hwVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f576b.equals(hwVar.f576b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hwVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f578c.equals(hwVar.f578c))) || this.f568a != hwVar.f568a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hwVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f579d.equals(hwVar.f579d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hwVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f580e.equals(hwVar.f580e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hwVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f570a.m466a(hwVar.f570a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hwVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f581f.equals(hwVar.f581f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hwVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f582g.equals(hwVar.f582g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = hwVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f575a == hwVar.f575a)) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = hwVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f583h.equals(hwVar.f583h))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = hwVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f584i.equals(hwVar.f584i))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = hwVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f585j.equals(hwVar.f585j))) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = hwVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f574a == hwVar.f574a)) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = hwVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f577b == hwVar.f577b)) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = hwVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f586k.equals(hwVar.f586k))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = hwVar.r();
        if ((zR || zR2) && !(zR && zR2 && this.f587l.equals(hwVar.f587l))) {
            return false;
        }
        boolean zS = s();
        boolean zS2 = hwVar.s();
        if ((zS || zS2) && !(zS && zS2 && this.f567a == hwVar.f567a)) {
            return false;
        }
        boolean zT = t();
        boolean zT2 = hwVar.t();
        if (zT || zT2) {
            return zT && zT2 && this.f573a.equals(hwVar.f573a);
        }
        return true;
    }

    public hw b(String str) {
        this.f578c = str;
        return this;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        a();
        jcVar.a(f566a);
        if (this.f571a != null && m406a()) {
            jcVar.a(f4760a);
            jcVar.a(this.f571a);
            jcVar.b();
        }
        if (this.f569a != null && b()) {
            jcVar.a(f4761b);
            this.f569a.b(jcVar);
            jcVar.b();
        }
        if (this.f576b != null) {
            jcVar.a(c);
            jcVar.a(this.f576b);
            jcVar.b();
        }
        if (this.f578c != null) {
            jcVar.a(d);
            jcVar.a(this.f578c);
            jcVar.b();
        }
        jcVar.a(e);
        jcVar.a(this.f568a);
        jcVar.b();
        if (this.f579d != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f579d);
            jcVar.b();
        }
        if (this.f580e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f580e);
            jcVar.b();
        }
        if (this.f570a != null && h()) {
            jcVar.a(h);
            this.f570a.b(jcVar);
            jcVar.b();
        }
        if (this.f581f != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f581f);
            jcVar.b();
        }
        if (this.f582g != null && j()) {
            jcVar.a(j);
            jcVar.a(this.f582g);
            jcVar.b();
        }
        if (k()) {
            jcVar.a(k);
            jcVar.a(this.f575a);
            jcVar.b();
        }
        if (this.f583h != null && l()) {
            jcVar.a(l);
            jcVar.a(this.f583h);
            jcVar.b();
        }
        if (this.f584i != null && m()) {
            jcVar.a(m);
            jcVar.a(this.f584i);
            jcVar.b();
        }
        if (this.f585j != null && n()) {
            jcVar.a(n);
            jcVar.a(this.f585j);
            jcVar.b();
        }
        if (o()) {
            jcVar.a(o);
            jcVar.a(this.f574a);
            jcVar.b();
        }
        if (p()) {
            jcVar.a(p);
            jcVar.a(this.f577b);
            jcVar.b();
        }
        if (this.f586k != null && q()) {
            jcVar.a(q);
            jcVar.a(this.f586k);
            jcVar.b();
        }
        if (this.f587l != null && r()) {
            jcVar.a(r);
            jcVar.a(this.f587l);
            jcVar.b();
        }
        if (s()) {
            jcVar.a(s);
            jcVar.mo504a(this.f567a);
            jcVar.b();
        }
        if (this.f573a != null && t()) {
            jcVar.a(t);
            jcVar.a(new jb((byte) 11, (byte) 11, this.f573a.size()));
            for (Map.Entry<String, String> entry : this.f573a.entrySet()) {
                jcVar.a(entry.getKey());
                jcVar.a(entry.getValue());
            }
            jcVar.d();
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f572a.set(1, z);
    }

    public boolean b() {
        return this.f569a != null;
    }

    public hw c(String str) {
        this.f579d = str;
        return this;
    }

    public void c(boolean z) {
        this.f572a.set(2, z);
    }

    public boolean c() {
        return this.f576b != null;
    }

    public hw d(String str) {
        this.f580e = str;
        return this;
    }

    public void d(boolean z) {
        this.f572a.set(3, z);
    }

    public boolean d() {
        return this.f578c != null;
    }

    public void e(boolean z) {
        this.f572a.set(4, z);
    }

    public boolean e() {
        return this.f572a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hw)) {
            return m407a((hw) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f579d != null;
    }

    public boolean g() {
        return this.f580e != null;
    }

    public boolean h() {
        return this.f570a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f581f != null;
    }

    public boolean j() {
        return this.f582g != null;
    }

    public boolean k() {
        return this.f572a.get(1);
    }

    public boolean l() {
        return this.f583h != null;
    }

    public boolean m() {
        return this.f584i != null;
    }

    public boolean n() {
        return this.f585j != null;
    }

    public boolean o() {
        return this.f572a.get(2);
    }

    public boolean p() {
        return this.f572a.get(3);
    }

    public boolean q() {
        return this.f586k != null;
    }

    public boolean r() {
        return this.f587l != null;
    }

    public boolean s() {
        return this.f572a.get(4);
    }

    public boolean t() {
        return this.f573a != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        if (m406a()) {
            sb.append("debug:");
            String str = this.f571a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hv hvVar = this.f569a;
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
        String str2 = this.f576b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f578c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f568a);
        if (f()) {
            sb.append(", ");
            sb.append("topic:");
            String str4 = this.f579d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str5 = this.f580e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("request:");
            ij ijVar = this.f570a;
            if (ijVar == null) {
                sb.append("null");
            } else {
                sb.append(ijVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f581f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f582g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (k()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f575a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f583h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        if (m()) {
            sb.append(", ");
            sb.append("callbackUrl:");
            String str9 = this.f584i;
            if (str9 == null) {
                str9 = "null";
            }
            sb.append(str9);
        }
        if (n()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f585j;
            if (str10 == null) {
                str10 = "null";
            }
            sb.append(str10);
        }
        if (o()) {
            sb.append(", ");
            sb.append("deviceStatus:");
            sb.append((int) this.f574a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("geoMsgStatus:");
            sb.append((int) this.f577b);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f586k;
            if (str11 == null) {
                str11 = "null";
            }
            sb.append(str11);
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f587l;
            if (str12 == null) {
                str12 = "null";
            }
            sb.append(str12);
        }
        if (s()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f567a);
        }
        if (t()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f573a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
