package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class hv implements ir<hv, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f560a;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f565d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f558a = new jh("Target");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4758a = new iz("", (byte) 10, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4759b = new iz("", (byte) 11, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 2, 5);
    private static final iz f = new iz("", (byte) 11, 7);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f561a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f559a = 5;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f563b = "xiaomi.com";

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f564c = "";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f562a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hv hvVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        if (!getClass().equals(hvVar.getClass())) {
            return getClass().getName().compareTo(hvVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m404a()).compareTo(Boolean.valueOf(hvVar.m404a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m404a() && (iA6 = is.a(this.f559a, hvVar.f559a)) != 0) {
            return iA6;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hvVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA5 = is.a(this.f560a, hvVar.f560a)) != 0) {
            return iA5;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hvVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA4 = is.a(this.f563b, hvVar.f563b)) != 0) {
            return iA4;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hvVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA3 = is.a(this.f564c, hvVar.f564c)) != 0) {
            return iA3;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hvVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA2 = is.a(this.f562a, hvVar.f562a)) != 0) {
            return iA2;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hvVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (!f() || (iA = is.a(this.f565d, hvVar.f565d)) == 0) {
            return 0;
        }
        return iA;
    }

    public void a() throws jd {
        if (this.f560a != null) {
            return;
        }
        throw new jd("Required field 'userId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (m404a()) {
                    a();
                    return;
                }
                throw new jd("Required field 'channelId' was not found in serialized data! Struct: " + toString());
            }
            short s = izVarMo495a.f810a;
            if (s != 7) {
                switch (s) {
                    case 1:
                        if (izVarMo495a.f4806a != 10) {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        } else {
                            this.f559a = jcVar.mo494a();
                            a(true);
                        }
                        break;
                    case 2:
                        if (izVarMo495a.f4806a != 11) {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        } else {
                            this.f560a = jcVar.mo500a();
                        }
                        break;
                    case 3:
                        if (izVarMo495a.f4806a != 11) {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        } else {
                            this.f563b = jcVar.mo500a();
                        }
                        break;
                    case 4:
                        if (izVarMo495a.f4806a != 11) {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        } else {
                            this.f564c = jcVar.mo500a();
                        }
                        break;
                    case 5:
                        if (izVarMo495a.f4806a != 2) {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        } else {
                            this.f562a = jcVar.mo505a();
                            b(true);
                        }
                        break;
                    default:
                        jf.a(jcVar, izVarMo495a.f4806a);
                        break;
                }
            } else if (izVarMo495a.f4806a == 11) {
                this.f565d = jcVar.mo500a();
            } else {
                jf.a(jcVar, izVarMo495a.f4806a);
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f561a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m404a() {
        return this.f561a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m405a(hv hvVar) {
        if (hvVar == null || this.f559a != hvVar.f559a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hvVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f560a.equals(hvVar.f560a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hvVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f563b.equals(hvVar.f563b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hvVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f564c.equals(hvVar.f564c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = hvVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f562a == hvVar.f562a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hvVar.f();
        if (zF || zF2) {
            return zF && zF2 && this.f565d.equals(hvVar.f565d);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) {
        a();
        jcVar.a(f558a);
        jcVar.a(f4758a);
        jcVar.a(this.f559a);
        jcVar.b();
        if (this.f560a != null) {
            jcVar.a(f4759b);
            jcVar.a(this.f560a);
            jcVar.b();
        }
        if (this.f563b != null && c()) {
            jcVar.a(c);
            jcVar.a(this.f563b);
            jcVar.b();
        }
        if (this.f564c != null && d()) {
            jcVar.a(d);
            jcVar.a(this.f564c);
            jcVar.b();
        }
        if (e()) {
            jcVar.a(e);
            jcVar.a(this.f562a);
            jcVar.b();
        }
        if (this.f565d != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f565d);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f561a.set(1, z);
    }

    public boolean b() {
        return this.f560a != null;
    }

    public boolean c() {
        return this.f563b != null;
    }

    public boolean d() {
        return this.f564c != null;
    }

    public boolean e() {
        return this.f561a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hv)) {
            return m405a((hv) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f565d != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(");
        sb.append("channelId:");
        sb.append(this.f559a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f560a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        if (c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f563b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f564c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f562a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f565d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        sb.append(")");
        return sb.toString();
    }
}
