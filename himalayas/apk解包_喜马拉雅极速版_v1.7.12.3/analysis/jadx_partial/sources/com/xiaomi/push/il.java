package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class il implements ir<il, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f745a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f746a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f747a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f748a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f749b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f750c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f751d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f752e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f753f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f754g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f744a = new jh("XmPushActionSubscriptionResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4789a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4790b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 10, 6);
    private static final iz f = new iz("", (byte) 11, 7);
    private static final iz g = new iz("", (byte) 11, 8);
    private static final iz h = new iz("", (byte) 11, 9);
    private static final iz i = new iz("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(il ilVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(ilVar.getClass())) {
            return getClass().getName().compareTo(ilVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m475a()).compareTo(Boolean.valueOf(ilVar.m475a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m475a() && (iA9 = is.a(this.f747a, ilVar.f747a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(m477b()).compareTo(Boolean.valueOf(ilVar.m477b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m477b() && (iA8 = is.a(this.f746a, ilVar.f746a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ilVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA7 = is.a(this.f749b, ilVar.f749b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ilVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = is.a(this.f750c, ilVar.f750c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ilVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = is.a(this.f745a, ilVar.f745a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ilVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = is.a(this.f751d, ilVar.f751d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ilVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = is.a(this.f752e, ilVar.f752e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ilVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = is.a(this.f753f, ilVar.f753f)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ilVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = is.a(this.f754g, ilVar.f754g)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f752e;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m474a() throws jd {
        if (this.f749b != null) {
            return;
        }
        throw new jd("Required field 'id' was not present! Struct: " + toString());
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
                m474a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f747a = jcVar.mo500a();
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f746a = new hv();
                        this.f746a.a(jcVar);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f749b = jcVar.mo500a();
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f750c = jcVar.mo500a();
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
                        this.f745a = jcVar.mo494a();
                        a(true);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f751d = jcVar.mo500a();
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f752e = jcVar.mo500a();
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f753f = jcVar.mo500a();
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f754g = jcVar.mo500a();
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f748a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m475a() {
        return this.f747a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m476a(il ilVar) {
        if (ilVar == null) {
            return false;
        }
        boolean zM475a = m475a();
        boolean zM475a2 = ilVar.m475a();
        if ((zM475a || zM475a2) && !(zM475a && zM475a2 && this.f747a.equals(ilVar.f747a))) {
            return false;
        }
        boolean zM477b = m477b();
        boolean zM477b2 = ilVar.m477b();
        if ((zM477b || zM477b2) && !(zM477b && zM477b2 && this.f746a.m405a(ilVar.f746a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ilVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f749b.equals(ilVar.f749b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ilVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f750c.equals(ilVar.f750c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ilVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f745a == ilVar.f745a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ilVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f751d.equals(ilVar.f751d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ilVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f752e.equals(ilVar.f752e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ilVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f753f.equals(ilVar.f753f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ilVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f754g.equals(ilVar.f754g);
        }
        return true;
    }

    public String b() {
        return this.f754g;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m474a();
        jcVar.a(f744a);
        if (this.f747a != null && m475a()) {
            jcVar.a(f4789a);
            jcVar.a(this.f747a);
            jcVar.b();
        }
        if (this.f746a != null && m477b()) {
            jcVar.a(f4790b);
            this.f746a.b(jcVar);
            jcVar.b();
        }
        if (this.f749b != null) {
            jcVar.a(c);
            jcVar.a(this.f749b);
            jcVar.b();
        }
        if (this.f750c != null && d()) {
            jcVar.a(d);
            jcVar.a(this.f750c);
            jcVar.b();
        }
        if (e()) {
            jcVar.a(e);
            jcVar.a(this.f745a);
            jcVar.b();
        }
        if (this.f751d != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f751d);
            jcVar.b();
        }
        if (this.f752e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f752e);
            jcVar.b();
        }
        if (this.f753f != null && h()) {
            jcVar.a(h);
            jcVar.a(this.f753f);
            jcVar.b();
        }
        if (this.f754g != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f754g);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m477b() {
        return this.f746a != null;
    }

    public boolean c() {
        return this.f749b != null;
    }

    public boolean d() {
        return this.f750c != null;
    }

    public boolean e() {
        return this.f748a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof il)) {
            return m476a((il) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f751d != null;
    }

    public boolean g() {
        return this.f752e != null;
    }

    public boolean h() {
        return this.f753f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f754g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        if (m475a()) {
            sb.append("debug:");
            String str = this.f747a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m477b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hv hvVar = this.f746a;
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
        String str2 = this.f749b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f750c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f745a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f751d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f752e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f753f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f754g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        sb.append(")");
        return sb.toString();
    }
}
