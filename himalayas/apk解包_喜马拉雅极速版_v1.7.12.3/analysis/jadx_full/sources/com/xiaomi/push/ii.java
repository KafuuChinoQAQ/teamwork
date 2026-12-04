package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class ii implements ir<ii, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f713a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f714a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f715a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f716a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f717b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f718c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f719d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f720e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f712a = new jh("XmPushActionSendFeedbackResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4783a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4784b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 10, 6);
    private static final iz f = new iz("", (byte) 11, 7);
    private static final iz g = new iz("", (byte) 11, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ii iiVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!getClass().equals(iiVar.getClass())) {
            return getClass().getName().compareTo(iiVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m461a()).compareTo(Boolean.valueOf(iiVar.m461a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m461a() && (iA7 = is.a(this.f715a, iiVar.f715a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(iiVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA6 = is.a(this.f714a, iiVar.f714a)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(iiVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA5 = is.a(this.f717b, iiVar.f717b)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(iiVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = is.a(this.f718c, iiVar.f718c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(iiVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = is.a(this.f713a, iiVar.f713a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(iiVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = is.a(this.f719d, iiVar.f719d)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(iiVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!g() || (iA = is.a(this.f720e, iiVar.f720e)) == 0) {
            return 0;
        }
        return iA;
    }

    public void a() throws jd {
        if (this.f717b == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f718c != null) {
            return;
        }
        throw new jd("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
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
                throw new jd("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f715a = jcVar.mo500a();
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f714a = new hv();
                        this.f714a.a(jcVar);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f717b = jcVar.mo500a();
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f718c = jcVar.mo500a();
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
                        this.f713a = jcVar.mo494a();
                        a(true);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f719d = jcVar.mo500a();
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f720e = jcVar.mo500a();
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f716a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m461a() {
        return this.f715a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m462a(ii iiVar) {
        if (iiVar == null) {
            return false;
        }
        boolean zM461a = m461a();
        boolean zM461a2 = iiVar.m461a();
        if ((zM461a || zM461a2) && !(zM461a && zM461a2 && this.f715a.equals(iiVar.f715a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = iiVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f714a.m405a(iiVar.f714a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = iiVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f717b.equals(iiVar.f717b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = iiVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f718c.equals(iiVar.f718c))) || this.f713a != iiVar.f713a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = iiVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f719d.equals(iiVar.f719d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = iiVar.g();
        if (zG || zG2) {
            return zG && zG2 && this.f720e.equals(iiVar.f720e);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        a();
        jcVar.a(f712a);
        if (this.f715a != null && m461a()) {
            jcVar.a(f4783a);
            jcVar.a(this.f715a);
            jcVar.b();
        }
        if (this.f714a != null && b()) {
            jcVar.a(f4784b);
            this.f714a.b(jcVar);
            jcVar.b();
        }
        if (this.f717b != null) {
            jcVar.a(c);
            jcVar.a(this.f717b);
            jcVar.b();
        }
        if (this.f718c != null) {
            jcVar.a(d);
            jcVar.a(this.f718c);
            jcVar.b();
        }
        jcVar.a(e);
        jcVar.a(this.f713a);
        jcVar.b();
        if (this.f719d != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f719d);
            jcVar.b();
        }
        if (this.f720e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f720e);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public boolean b() {
        return this.f714a != null;
    }

    public boolean c() {
        return this.f717b != null;
    }

    public boolean d() {
        return this.f718c != null;
    }

    public boolean e() {
        return this.f716a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ii)) {
            return m462a((ii) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f719d != null;
    }

    public boolean g() {
        return this.f720e != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        if (m461a()) {
            sb.append("debug:");
            String str = this.f715a;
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
            hv hvVar = this.f714a;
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
        String str2 = this.f717b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f718c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f713a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f719d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f720e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        sb.append(")");
        return sb.toString();
    }
}
