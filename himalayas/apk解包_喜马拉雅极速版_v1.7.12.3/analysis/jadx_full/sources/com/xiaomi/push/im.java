package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class im implements ir<im, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f756a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f757a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f758a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f759a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f760a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f761b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f762c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f763d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f764e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f765f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f766g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f767h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f768i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f755a = new jh("XmPushActionUnRegistration");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4791a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4792b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 11, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", (byte) 11, 8);
    private static final iz i = new iz("", (byte) 11, 9);
    private static final iz j = new iz("", (byte) 11, 10);
    private static final iz k = new iz("", (byte) 2, 11);
    private static final iz l = new iz("", (byte) 10, 12);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(im imVar) {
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
        if (!getClass().equals(imVar.getClass())) {
            return getClass().getName().compareTo(imVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m478a()).compareTo(Boolean.valueOf(imVar.m478a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m478a() && (iA12 = is.a(this.f758a, imVar.f758a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(imVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA11 = is.a(this.f757a, imVar.f757a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(imVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA10 = is.a(this.f761b, imVar.f761b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(imVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA9 = is.a(this.f762c, imVar.f762c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(imVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA8 = is.a(this.f763d, imVar.f763d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(imVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA7 = is.a(this.f764e, imVar.f764e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(imVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = is.a(this.f765f, imVar.f765f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(imVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = is.a(this.f766g, imVar.f766g)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(imVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = is.a(this.f767h, imVar.f767h)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(imVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = is.a(this.f768i, imVar.f768i)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(imVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = is.a(this.f760a, imVar.f760a)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(imVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!l() || (iA = is.a(this.f756a, imVar.f756a)) == 0) {
            return 0;
        }
        return iA;
    }

    public im a(String str) {
        this.f761b = str;
        return this;
    }

    public void a() throws jd {
        if (this.f761b == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f762c != null) {
            return;
        }
        throw new jd("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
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
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f758a = jcVar.mo500a();
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f757a = new hv();
                        this.f757a.a(jcVar);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f761b = jcVar.mo500a();
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f762c = jcVar.mo500a();
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f763d = jcVar.mo500a();
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f764e = jcVar.mo500a();
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f765f = jcVar.mo500a();
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f766g = jcVar.mo500a();
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f767h = jcVar.mo500a();
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f768i = jcVar.mo500a();
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a != 2) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f760a = jcVar.mo505a();
                        a(true);
                    }
                    break;
                case 12:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f756a = jcVar.mo494a();
                        b(true);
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
        this.f759a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m478a() {
        return this.f758a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m479a(im imVar) {
        if (imVar == null) {
            return false;
        }
        boolean zM478a = m478a();
        boolean zM478a2 = imVar.m478a();
        if ((zM478a || zM478a2) && !(zM478a && zM478a2 && this.f758a.equals(imVar.f758a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = imVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f757a.m405a(imVar.f757a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = imVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f761b.equals(imVar.f761b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = imVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f762c.equals(imVar.f762c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = imVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f763d.equals(imVar.f763d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = imVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f764e.equals(imVar.f764e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = imVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f765f.equals(imVar.f765f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = imVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f766g.equals(imVar.f766g))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = imVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f767h.equals(imVar.f767h))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = imVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f768i.equals(imVar.f768i))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = imVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f760a == imVar.f760a)) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = imVar.l();
        if (zL || zL2) {
            return zL && zL2 && this.f756a == imVar.f756a;
        }
        return true;
    }

    public im b(String str) {
        this.f762c = str;
        return this;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        a();
        jcVar.a(f755a);
        if (this.f758a != null && m478a()) {
            jcVar.a(f4791a);
            jcVar.a(this.f758a);
            jcVar.b();
        }
        if (this.f757a != null && b()) {
            jcVar.a(f4792b);
            this.f757a.b(jcVar);
            jcVar.b();
        }
        if (this.f761b != null) {
            jcVar.a(c);
            jcVar.a(this.f761b);
            jcVar.b();
        }
        if (this.f762c != null) {
            jcVar.a(d);
            jcVar.a(this.f762c);
            jcVar.b();
        }
        if (this.f763d != null && e()) {
            jcVar.a(e);
            jcVar.a(this.f763d);
            jcVar.b();
        }
        if (this.f764e != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f764e);
            jcVar.b();
        }
        if (this.f765f != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f765f);
            jcVar.b();
        }
        if (this.f766g != null && h()) {
            jcVar.a(h);
            jcVar.a(this.f766g);
            jcVar.b();
        }
        if (this.f767h != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f767h);
            jcVar.b();
        }
        if (this.f768i != null && j()) {
            jcVar.a(j);
            jcVar.a(this.f768i);
            jcVar.b();
        }
        if (k()) {
            jcVar.a(k);
            jcVar.a(this.f760a);
            jcVar.b();
        }
        if (l()) {
            jcVar.a(l);
            jcVar.a(this.f756a);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f759a.set(1, z);
    }

    public boolean b() {
        return this.f757a != null;
    }

    public im c(String str) {
        this.f763d = str;
        return this;
    }

    public boolean c() {
        return this.f761b != null;
    }

    public im d(String str) {
        this.f765f = str;
        return this;
    }

    public boolean d() {
        return this.f762c != null;
    }

    public im e(String str) {
        this.f766g = str;
        return this;
    }

    public boolean e() {
        return this.f763d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof im)) {
            return m479a((im) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f764e != null;
    }

    public boolean g() {
        return this.f765f != null;
    }

    public boolean h() {
        return this.f766g != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f767h != null;
    }

    public boolean j() {
        return this.f768i != null;
    }

    public boolean k() {
        return this.f759a.get(0);
    }

    public boolean l() {
        return this.f759a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistration(");
        if (m478a()) {
            sb.append("debug:");
            String str = this.f758a;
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
            hv hvVar = this.f757a;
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
        String str2 = this.f761b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f762c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        if (e()) {
            sb.append(", ");
            sb.append("regId:");
            String str4 = this.f763d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str5 = this.f764e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f765f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (h()) {
            sb.append(", ");
            sb.append("token:");
            String str7 = this.f766g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (i()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str8 = this.f767h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        if (j()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f768i;
            if (str9 == null) {
                str9 = "null";
            }
            sb.append(str9);
        }
        if (k()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f760a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f756a);
        }
        sb.append(")");
        return sb.toString();
    }
}
