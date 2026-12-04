package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ig implements ir<ig, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f663a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f664a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f665a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f666a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f667a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f669a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f671b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f672b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f673b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f675c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f676c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f677d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f678e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f679f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f680g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f681h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f682i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f683j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f684k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f685l;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    public String f686m;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    public String f687n;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    public String f688o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    public String f689p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    public String f690q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    public String f691r;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f662a = new jh("XmPushActionRegistration");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4779a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4780b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 11, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", (byte) 11, 8);
    private static final iz i = new iz("", (byte) 11, 9);
    private static final iz j = new iz("", (byte) 11, 10);
    private static final iz k = new iz("", (byte) 11, 11);
    private static final iz l = new iz("", (byte) 11, 12);
    private static final iz m = new iz("", (byte) 8, 13);
    private static final iz n = new iz("", (byte) 8, 14);
    private static final iz o = new iz("", (byte) 11, 15);
    private static final iz p = new iz("", (byte) 11, 16);
    private static final iz q = new iz("", (byte) 11, 17);
    private static final iz r = new iz("", (byte) 11, 18);
    private static final iz s = new iz("", (byte) 8, 19);
    private static final iz t = new iz("", (byte) 8, 20);
    private static final iz u = new iz("", (byte) 2, 21);
    private static final iz v = new iz("", (byte) 10, 22);
    private static final iz w = new iz("", (byte) 10, 23);
    private static final iz x = new iz("", (byte) 11, 24);
    private static final iz y = new iz("", (byte) 11, 25);
    private static final iz z = new iz("", com.umeng.commonsdk.proguard.ap.k, 100);
    private static final iz A = new iz("", (byte) 2, 101);
    private static final iz B = new iz("", (byte) 11, 102);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f668a = new BitSet(7);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f670a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f674b = false;

    public boolean A() {
        return this.f668a.get(6);
    }

    public boolean B() {
        return this.f691r != null;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ig igVar) {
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
        int iA21;
        int iA22;
        int iA23;
        int iA24;
        int iA25;
        int iA26;
        int iA27;
        int iA28;
        if (!getClass().equals(igVar.getClass())) {
            return getClass().getName().compareTo(igVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m452a()).compareTo(Boolean.valueOf(igVar.m452a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m452a() && (iA28 = is.a(this.f667a, igVar.f667a)) != 0) {
            return iA28;
        }
        int iCompareTo2 = Boolean.valueOf(m454b()).compareTo(Boolean.valueOf(igVar.m454b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m454b() && (iA27 = is.a(this.f666a, igVar.f666a)) != 0) {
            return iA27;
        }
        int iCompareTo3 = Boolean.valueOf(m455c()).compareTo(Boolean.valueOf(igVar.m455c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m455c() && (iA26 = is.a(this.f673b, igVar.f673b)) != 0) {
            return iA26;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(igVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA25 = is.a(this.f676c, igVar.f676c)) != 0) {
            return iA25;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(igVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA24 = is.a(this.f677d, igVar.f677d)) != 0) {
            return iA24;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(igVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA23 = is.a(this.f678e, igVar.f678e)) != 0) {
            return iA23;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(igVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA22 = is.a(this.f679f, igVar.f679f)) != 0) {
            return iA22;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(igVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA21 = is.a(this.f680g, igVar.f680g)) != 0) {
            return iA21;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(igVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA20 = is.a(this.f681h, igVar.f681h)) != 0) {
            return iA20;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(igVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA19 = is.a(this.f682i, igVar.f682i)) != 0) {
            return iA19;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(igVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA18 = is.a(this.f683j, igVar.f683j)) != 0) {
            return iA18;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(igVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA17 = is.a(this.f684k, igVar.f684k)) != 0) {
            return iA17;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(igVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA16 = is.a(this.f663a, igVar.f663a)) != 0) {
            return iA16;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(igVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA15 = is.a(this.f671b, igVar.f671b)) != 0) {
            return iA15;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(igVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA14 = is.a(this.f685l, igVar.f685l)) != 0) {
            return iA14;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(igVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA13 = is.a(this.f686m, igVar.f686m)) != 0) {
            return iA13;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(igVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA12 = is.a(this.f687n, igVar.f687n)) != 0) {
            return iA12;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(igVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA11 = is.a(this.f688o, igVar.f688o)) != 0) {
            return iA11;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(igVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA10 = is.a(this.f675c, igVar.f675c)) != 0) {
            return iA10;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(igVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (t() && (iA9 = is.a(this.f665a, igVar.f665a)) != 0) {
            return iA9;
        }
        int iCompareTo21 = Boolean.valueOf(u()).compareTo(Boolean.valueOf(igVar.u()));
        if (iCompareTo21 != 0) {
            return iCompareTo21;
        }
        if (u() && (iA8 = is.a(this.f670a, igVar.f670a)) != 0) {
            return iA8;
        }
        int iCompareTo22 = Boolean.valueOf(v()).compareTo(Boolean.valueOf(igVar.v()));
        if (iCompareTo22 != 0) {
            return iCompareTo22;
        }
        if (v() && (iA7 = is.a(this.f664a, igVar.f664a)) != 0) {
            return iA7;
        }
        int iCompareTo23 = Boolean.valueOf(w()).compareTo(Boolean.valueOf(igVar.w()));
        if (iCompareTo23 != 0) {
            return iCompareTo23;
        }
        if (w() && (iA6 = is.a(this.f672b, igVar.f672b)) != 0) {
            return iA6;
        }
        int iCompareTo24 = Boolean.valueOf(x()).compareTo(Boolean.valueOf(igVar.x()));
        if (iCompareTo24 != 0) {
            return iCompareTo24;
        }
        if (x() && (iA5 = is.a(this.f689p, igVar.f689p)) != 0) {
            return iA5;
        }
        int iCompareTo25 = Boolean.valueOf(y()).compareTo(Boolean.valueOf(igVar.y()));
        if (iCompareTo25 != 0) {
            return iCompareTo25;
        }
        if (y() && (iA4 = is.a(this.f690q, igVar.f690q)) != 0) {
            return iA4;
        }
        int iCompareTo26 = Boolean.valueOf(z()).compareTo(Boolean.valueOf(igVar.z()));
        if (iCompareTo26 != 0) {
            return iCompareTo26;
        }
        if (z() && (iA3 = is.a(this.f669a, igVar.f669a)) != 0) {
            return iA3;
        }
        int iCompareTo27 = Boolean.valueOf(A()).compareTo(Boolean.valueOf(igVar.A()));
        if (iCompareTo27 != 0) {
            return iCompareTo27;
        }
        if (A() && (iA2 = is.a(this.f674b, igVar.f674b)) != 0) {
            return iA2;
        }
        int iCompareTo28 = Boolean.valueOf(B()).compareTo(Boolean.valueOf(igVar.B()));
        if (iCompareTo28 != 0) {
            return iCompareTo28;
        }
        if (!B() || (iA = is.a(this.f691r, igVar.f691r)) == 0) {
            return 0;
        }
        return iA;
    }

    public ig a(int i2) {
        this.f663a = i2;
        a(true);
        return this;
    }

    public ig a(hu huVar) {
        this.f665a = huVar;
        return this;
    }

    public ig a(String str) {
        this.f673b = str;
        return this;
    }

    public String a() {
        return this.f673b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m451a() throws jd {
        if (this.f673b == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f676c == null) {
            throw new jd("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f679f != null) {
            return;
        }
        throw new jd("Required field 'token' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                m451a();
                return;
            }
            short s2 = izVarMo495a.f810a;
            switch (s2) {
                case 1:
                    if (izVarMo495a.f4806a == 11) {
                        this.f667a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a == 12) {
                        this.f666a = new hv();
                        this.f666a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 11) {
                        this.f673b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a == 11) {
                        this.f676c = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a == 11) {
                        this.f677d = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a == 11) {
                        this.f678e = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a == 11) {
                        this.f679f = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a == 11) {
                        this.f680g = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a == 11) {
                        this.f681h = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a == 11) {
                        this.f682i = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a == 11) {
                        this.f683j = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 12:
                    if (izVarMo495a.f4806a == 11) {
                        this.f684k = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 13:
                    if (izVarMo495a.f4806a == 8) {
                        this.f663a = jcVar.mo493a();
                        a(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 14:
                    if (izVarMo495a.f4806a == 8) {
                        this.f671b = jcVar.mo493a();
                        b(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 15:
                    if (izVarMo495a.f4806a == 11) {
                        this.f685l = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 16:
                    if (izVarMo495a.f4806a == 11) {
                        this.f686m = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 17:
                    if (izVarMo495a.f4806a == 11) {
                        this.f687n = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 18:
                    if (izVarMo495a.f4806a == 11) {
                        this.f688o = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 19:
                    if (izVarMo495a.f4806a == 8) {
                        this.f675c = jcVar.mo493a();
                        c(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 20:
                    if (izVarMo495a.f4806a == 8) {
                        this.f665a = hu.a(jcVar.mo493a());
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 21:
                    if (izVarMo495a.f4806a == 2) {
                        this.f670a = jcVar.mo505a();
                        d(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 22:
                    if (izVarMo495a.f4806a == 10) {
                        this.f664a = jcVar.mo494a();
                        e(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 23:
                    if (izVarMo495a.f4806a == 10) {
                        this.f672b = jcVar.mo494a();
                        f(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 24:
                    if (izVarMo495a.f4806a == 11) {
                        this.f689p = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 25:
                    if (izVarMo495a.f4806a == 11) {
                        this.f690q = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                default:
                    switch (s2) {
                        case 100:
                            if (izVarMo495a.f4806a == 13) {
                                jb jbVarMo497a = jcVar.mo497a();
                                this.f669a = new HashMap(jbVarMo497a.f814a * 2);
                                for (int i2 = 0; i2 < jbVarMo497a.f814a; i2++) {
                                    this.f669a.put(jcVar.mo500a(), jcVar.mo500a());
                                }
                                jcVar.h();
                            } else {
                                jf.a(jcVar, izVarMo495a.f4806a);
                            }
                            break;
                        case 101:
                            if (izVarMo495a.f4806a == 2) {
                                this.f674b = jcVar.mo505a();
                                g(true);
                            } else {
                                jf.a(jcVar, izVarMo495a.f4806a);
                            }
                            break;
                        case 102:
                            if (izVarMo495a.f4806a == 11) {
                                this.f691r = jcVar.mo500a();
                            } else {
                                jf.a(jcVar, izVarMo495a.f4806a);
                            }
                            break;
                        default:
                            jf.a(jcVar, izVarMo495a.f4806a);
                            break;
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z2) {
        this.f668a.set(0, z2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m452a() {
        return this.f667a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m453a(ig igVar) {
        if (igVar == null) {
            return false;
        }
        boolean zM452a = m452a();
        boolean zM452a2 = igVar.m452a();
        if ((zM452a || zM452a2) && !(zM452a && zM452a2 && this.f667a.equals(igVar.f667a))) {
            return false;
        }
        boolean zM454b = m454b();
        boolean zM454b2 = igVar.m454b();
        if ((zM454b || zM454b2) && !(zM454b && zM454b2 && this.f666a.m405a(igVar.f666a))) {
            return false;
        }
        boolean zM455c = m455c();
        boolean zM455c2 = igVar.m455c();
        if ((zM455c || zM455c2) && !(zM455c && zM455c2 && this.f673b.equals(igVar.f673b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = igVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f676c.equals(igVar.f676c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = igVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f677d.equals(igVar.f677d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = igVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f678e.equals(igVar.f678e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = igVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f679f.equals(igVar.f679f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = igVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f680g.equals(igVar.f680g))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = igVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f681h.equals(igVar.f681h))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = igVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f682i.equals(igVar.f682i))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = igVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f683j.equals(igVar.f683j))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = igVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f684k.equals(igVar.f684k))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = igVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f663a == igVar.f663a)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = igVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f671b == igVar.f671b)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = igVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f685l.equals(igVar.f685l))) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = igVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f686m.equals(igVar.f686m))) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = igVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f687n.equals(igVar.f687n))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = igVar.r();
        if ((zR || zR2) && !(zR && zR2 && this.f688o.equals(igVar.f688o))) {
            return false;
        }
        boolean zS = s();
        boolean zS2 = igVar.s();
        if ((zS || zS2) && !(zS && zS2 && this.f675c == igVar.f675c)) {
            return false;
        }
        boolean zT = t();
        boolean zT2 = igVar.t();
        if ((zT || zT2) && !(zT && zT2 && this.f665a.equals(igVar.f665a))) {
            return false;
        }
        boolean zU = u();
        boolean zU2 = igVar.u();
        if ((zU || zU2) && !(zU && zU2 && this.f670a == igVar.f670a)) {
            return false;
        }
        boolean zV = v();
        boolean zV2 = igVar.v();
        if ((zV || zV2) && !(zV && zV2 && this.f664a == igVar.f664a)) {
            return false;
        }
        boolean zW = w();
        boolean zW2 = igVar.w();
        if ((zW || zW2) && !(zW && zW2 && this.f672b == igVar.f672b)) {
            return false;
        }
        boolean zX = x();
        boolean zX2 = igVar.x();
        if ((zX || zX2) && !(zX && zX2 && this.f689p.equals(igVar.f689p))) {
            return false;
        }
        boolean zY = y();
        boolean zY2 = igVar.y();
        if ((zY || zY2) && !(zY && zY2 && this.f690q.equals(igVar.f690q))) {
            return false;
        }
        boolean z2 = z();
        boolean z3 = igVar.z();
        if ((z2 || z3) && !(z2 && z3 && this.f669a.equals(igVar.f669a))) {
            return false;
        }
        boolean zA = A();
        boolean zA2 = igVar.A();
        if ((zA || zA2) && !(zA && zA2 && this.f674b == igVar.f674b)) {
            return false;
        }
        boolean zB = B();
        boolean zB2 = igVar.B();
        if (zB || zB2) {
            return zB && zB2 && this.f691r.equals(igVar.f691r);
        }
        return true;
    }

    public ig b(int i2) {
        this.f671b = i2;
        b(true);
        return this;
    }

    public ig b(String str) {
        this.f676c = str;
        return this;
    }

    public String b() {
        return this.f676c;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m451a();
        jcVar.a(f662a);
        if (this.f667a != null && m452a()) {
            jcVar.a(f4779a);
            jcVar.a(this.f667a);
            jcVar.b();
        }
        if (this.f666a != null && m454b()) {
            jcVar.a(f4780b);
            this.f666a.b(jcVar);
            jcVar.b();
        }
        if (this.f673b != null) {
            jcVar.a(c);
            jcVar.a(this.f673b);
            jcVar.b();
        }
        if (this.f676c != null) {
            jcVar.a(d);
            jcVar.a(this.f676c);
            jcVar.b();
        }
        if (this.f677d != null && e()) {
            jcVar.a(e);
            jcVar.a(this.f677d);
            jcVar.b();
        }
        if (this.f678e != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f678e);
            jcVar.b();
        }
        if (this.f679f != null) {
            jcVar.a(g);
            jcVar.a(this.f679f);
            jcVar.b();
        }
        if (this.f680g != null && h()) {
            jcVar.a(h);
            jcVar.a(this.f680g);
            jcVar.b();
        }
        if (this.f681h != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f681h);
            jcVar.b();
        }
        if (this.f682i != null && j()) {
            jcVar.a(j);
            jcVar.a(this.f682i);
            jcVar.b();
        }
        if (this.f683j != null && k()) {
            jcVar.a(k);
            jcVar.a(this.f683j);
            jcVar.b();
        }
        if (this.f684k != null && l()) {
            jcVar.a(l);
            jcVar.a(this.f684k);
            jcVar.b();
        }
        if (m()) {
            jcVar.a(m);
            jcVar.mo504a(this.f663a);
            jcVar.b();
        }
        if (n()) {
            jcVar.a(n);
            jcVar.mo504a(this.f671b);
            jcVar.b();
        }
        if (this.f685l != null && o()) {
            jcVar.a(o);
            jcVar.a(this.f685l);
            jcVar.b();
        }
        if (this.f686m != null && p()) {
            jcVar.a(p);
            jcVar.a(this.f686m);
            jcVar.b();
        }
        if (this.f687n != null && q()) {
            jcVar.a(q);
            jcVar.a(this.f687n);
            jcVar.b();
        }
        if (this.f688o != null && r()) {
            jcVar.a(r);
            jcVar.a(this.f688o);
            jcVar.b();
        }
        if (s()) {
            jcVar.a(s);
            jcVar.mo504a(this.f675c);
            jcVar.b();
        }
        if (this.f665a != null && t()) {
            jcVar.a(t);
            jcVar.mo504a(this.f665a.a());
            jcVar.b();
        }
        if (u()) {
            jcVar.a(u);
            jcVar.a(this.f670a);
            jcVar.b();
        }
        if (v()) {
            jcVar.a(v);
            jcVar.a(this.f664a);
            jcVar.b();
        }
        if (w()) {
            jcVar.a(w);
            jcVar.a(this.f672b);
            jcVar.b();
        }
        if (this.f689p != null && x()) {
            jcVar.a(x);
            jcVar.a(this.f689p);
            jcVar.b();
        }
        if (this.f690q != null && y()) {
            jcVar.a(y);
            jcVar.a(this.f690q);
            jcVar.b();
        }
        if (this.f669a != null && z()) {
            jcVar.a(z);
            jcVar.a(new jb((byte) 11, (byte) 11, this.f669a.size()));
            for (Map.Entry<String, String> entry : this.f669a.entrySet()) {
                jcVar.a(entry.getKey());
                jcVar.a(entry.getValue());
            }
            jcVar.d();
            jcVar.b();
        }
        if (A()) {
            jcVar.a(A);
            jcVar.a(this.f674b);
            jcVar.b();
        }
        if (this.f691r != null && B()) {
            jcVar.a(B);
            jcVar.a(this.f691r);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z2) {
        this.f668a.set(1, z2);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m454b() {
        return this.f666a != null;
    }

    public ig c(int i2) {
        this.f675c = i2;
        c(true);
        return this;
    }

    public ig c(String str) {
        this.f677d = str;
        return this;
    }

    public String c() {
        return this.f679f;
    }

    public void c(boolean z2) {
        this.f668a.set(2, z2);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m455c() {
        return this.f673b != null;
    }

    public ig d(String str) {
        this.f678e = str;
        return this;
    }

    public void d(boolean z2) {
        this.f668a.set(3, z2);
    }

    public boolean d() {
        return this.f676c != null;
    }

    public ig e(String str) {
        this.f679f = str;
        return this;
    }

    public void e(boolean z2) {
        this.f668a.set(4, z2);
    }

    public boolean e() {
        return this.f677d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ig)) {
            return m453a((ig) obj);
        }
        return false;
    }

    public ig f(String str) {
        this.f680g = str;
        return this;
    }

    public void f(boolean z2) {
        this.f668a.set(5, z2);
    }

    public boolean f() {
        return this.f678e != null;
    }

    public ig g(String str) {
        this.f684k = str;
        return this;
    }

    public void g(boolean z2) {
        this.f668a.set(6, z2);
    }

    public boolean g() {
        return this.f679f != null;
    }

    public ig h(String str) {
        this.f685l = str;
        return this;
    }

    public boolean h() {
        return this.f680g != null;
    }

    public int hashCode() {
        return 0;
    }

    public ig i(String str) {
        this.f686m = str;
        return this;
    }

    public boolean i() {
        return this.f681h != null;
    }

    public ig j(String str) {
        this.f687n = str;
        return this;
    }

    public boolean j() {
        return this.f682i != null;
    }

    public ig k(String str) {
        this.f688o = str;
        return this;
    }

    public boolean k() {
        return this.f683j != null;
    }

    public boolean l() {
        return this.f684k != null;
    }

    public boolean m() {
        return this.f668a.get(0);
    }

    public boolean n() {
        return this.f668a.get(1);
    }

    public boolean o() {
        return this.f685l != null;
    }

    public boolean p() {
        return this.f686m != null;
    }

    public boolean q() {
        return this.f687n != null;
    }

    public boolean r() {
        return this.f688o != null;
    }

    public boolean s() {
        return this.f668a.get(2);
    }

    public boolean t() {
        return this.f665a != null;
    }

    public String toString() {
        boolean z2;
        StringBuilder sb = new StringBuilder("XmPushActionRegistration(");
        if (m452a()) {
            sb.append("debug:");
            String str = this.f667a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z2 = false;
        } else {
            z2 = true;
        }
        if (m454b()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("target:");
            hv hvVar = this.f666a;
            if (hvVar == null) {
                sb.append("null");
            } else {
                sb.append(hvVar);
            }
            z2 = false;
        }
        if (!z2) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f673b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f676c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        if (e()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str4 = this.f677d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f678e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        sb.append(", ");
        sb.append("token:");
        String str6 = this.f679f;
        if (str6 == null) {
            str6 = "null";
        }
        sb.append(str6);
        if (h()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str7 = this.f680g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (i()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f681h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        if (j()) {
            sb.append(", ");
            sb.append("sdkVersion:");
            String str9 = this.f682i;
            if (str9 == null) {
                str9 = "null";
            }
            sb.append(str9);
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str10 = this.f683j;
            if (str10 == null) {
                str10 = "null";
            }
            sb.append(str10);
        }
        if (l()) {
            sb.append(", ");
            sb.append("pushSdkVersionName:");
            String str11 = this.f684k;
            if (str11 == null) {
                str11 = "null";
            }
            sb.append(str11);
        }
        if (m()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f663a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f671b);
        }
        if (o()) {
            sb.append(", ");
            sb.append("androidId:");
            String str12 = this.f685l;
            if (str12 == null) {
                str12 = "null";
            }
            sb.append(str12);
        }
        if (p()) {
            sb.append(", ");
            sb.append("imei:");
            String str13 = this.f686m;
            if (str13 == null) {
                str13 = "null";
            }
            sb.append(str13);
        }
        if (q()) {
            sb.append(", ");
            sb.append("serial:");
            String str14 = this.f687n;
            if (str14 == null) {
                str14 = "null";
            }
            sb.append(str14);
        }
        if (r()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str15 = this.f688o;
            if (str15 == null) {
                str15 = "null";
            }
            sb.append(str15);
        }
        if (s()) {
            sb.append(", ");
            sb.append("spaceId:");
            sb.append(this.f675c);
        }
        if (t()) {
            sb.append(", ");
            sb.append("reason:");
            hu huVar = this.f665a;
            if (huVar == null) {
                sb.append("null");
            } else {
                sb.append(huVar);
            }
        }
        if (u()) {
            sb.append(", ");
            sb.append("validateToken:");
            sb.append(this.f670a);
        }
        if (v()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f664a);
        }
        if (w()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f672b);
        }
        if (x()) {
            sb.append(", ");
            sb.append("subImei:");
            String str16 = this.f689p;
            if (str16 == null) {
                str16 = "null";
            }
            sb.append(str16);
        }
        if (y()) {
            sb.append(", ");
            sb.append("subImeiMd5:");
            String str17 = this.f690q;
            if (str17 == null) {
                str17 = "null";
            }
            sb.append(str17);
        }
        if (z()) {
            sb.append(", ");
            sb.append("connectionAttrs:");
            Map<String, String> map = this.f669a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (A()) {
            sb.append(", ");
            sb.append("cleanOldRegInfo:");
            sb.append(this.f674b);
        }
        if (B()) {
            sb.append(", ");
            sb.append("oldRegId:");
            String str18 = this.f691r;
            if (str18 == null) {
                str18 = "null";
            }
            sb.append(str18);
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean u() {
        return this.f668a.get(3);
    }

    public boolean v() {
        return this.f668a.get(4);
    }

    public boolean w() {
        return this.f668a.get(5);
    }

    public boolean x() {
        return this.f689p != null;
    }

    public boolean y() {
        return this.f690q != null;
    }

    public boolean z() {
        return this.f669a != null;
    }
}
