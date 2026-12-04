package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class in implements ir<in, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f770a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f771a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f772a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f773a = new BitSet(3);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f774b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f775b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f776c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f777c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f778d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f779e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f769a = new jh("XmPushActionUnRegistrationResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4793a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4794b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 10, 6);
    private static final iz f = new iz("", (byte) 11, 7);
    private static final iz g = new iz("", (byte) 11, 8);
    private static final iz h = new iz("", (byte) 10, 9);
    private static final iz i = new iz("", (byte) 10, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(in inVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(inVar.getClass())) {
            return getClass().getName().compareTo(inVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m481a()).compareTo(Boolean.valueOf(inVar.m481a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m481a() && (iA9 = is.a(this.f772a, inVar.f772a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(inVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA8 = is.a(this.f771a, inVar.f771a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(inVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA7 = is.a(this.f775b, inVar.f775b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(inVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = is.a(this.f777c, inVar.f777c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(inVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = is.a(this.f770a, inVar.f770a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(inVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = is.a(this.f778d, inVar.f778d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(inVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = is.a(this.f779e, inVar.f779e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(inVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = is.a(this.f774b, inVar.f774b)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(inVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = is.a(this.f776c, inVar.f776c)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f779e;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m480a() throws jd {
        if (this.f775b == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f777c != null) {
            return;
        }
        throw new jd("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (e()) {
                    m480a();
                    return;
                }
                throw new jd("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f772a = jcVar.mo500a();
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f771a = new hv();
                        this.f771a.a(jcVar);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f775b = jcVar.mo500a();
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f777c = jcVar.mo500a();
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
                        this.f770a = jcVar.mo494a();
                        a(true);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f778d = jcVar.mo500a();
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f779e = jcVar.mo500a();
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f774b = jcVar.mo494a();
                        b(true);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f776c = jcVar.mo494a();
                        c(true);
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f773a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m481a() {
        return this.f772a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m482a(in inVar) {
        if (inVar == null) {
            return false;
        }
        boolean zM481a = m481a();
        boolean zM481a2 = inVar.m481a();
        if ((zM481a || zM481a2) && !(zM481a && zM481a2 && this.f772a.equals(inVar.f772a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = inVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f771a.m405a(inVar.f771a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = inVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f775b.equals(inVar.f775b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = inVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f777c.equals(inVar.f777c))) || this.f770a != inVar.f770a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = inVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f778d.equals(inVar.f778d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = inVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f779e.equals(inVar.f779e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = inVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f774b == inVar.f774b)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = inVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f776c == inVar.f776c;
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m480a();
        jcVar.a(f769a);
        if (this.f772a != null && m481a()) {
            jcVar.a(f4793a);
            jcVar.a(this.f772a);
            jcVar.b();
        }
        if (this.f771a != null && b()) {
            jcVar.a(f4794b);
            this.f771a.b(jcVar);
            jcVar.b();
        }
        if (this.f775b != null) {
            jcVar.a(c);
            jcVar.a(this.f775b);
            jcVar.b();
        }
        if (this.f777c != null) {
            jcVar.a(d);
            jcVar.a(this.f777c);
            jcVar.b();
        }
        jcVar.a(e);
        jcVar.a(this.f770a);
        jcVar.b();
        if (this.f778d != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f778d);
            jcVar.b();
        }
        if (this.f779e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f779e);
            jcVar.b();
        }
        if (h()) {
            jcVar.a(h);
            jcVar.a(this.f774b);
            jcVar.b();
        }
        if (i()) {
            jcVar.a(i);
            jcVar.a(this.f776c);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f773a.set(1, z);
    }

    public boolean b() {
        return this.f771a != null;
    }

    public void c(boolean z) {
        this.f773a.set(2, z);
    }

    public boolean c() {
        return this.f775b != null;
    }

    public boolean d() {
        return this.f777c != null;
    }

    public boolean e() {
        return this.f773a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof in)) {
            return m482a((in) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f778d != null;
    }

    public boolean g() {
        return this.f779e != null;
    }

    public boolean h() {
        return this.f773a.get(1);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f773a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        if (m481a()) {
            sb.append("debug:");
            String str = this.f772a;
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
            hv hvVar = this.f771a;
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
        String str2 = this.f775b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f777c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f770a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f778d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f779e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("unRegisteredAt:");
            sb.append(this.f774b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f776c);
        }
        sb.append(")");
        return sb.toString();
    }
}
