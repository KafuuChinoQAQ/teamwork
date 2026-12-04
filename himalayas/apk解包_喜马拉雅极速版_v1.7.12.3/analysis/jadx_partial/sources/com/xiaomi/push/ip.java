package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class ip implements ir<ip, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f790a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f791a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f792a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f793a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f794b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f795c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f796d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f797e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f798f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f799g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f789a = new jh("XmPushActionUnSubscriptionResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4797a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4798b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 10, 6);
    private static final iz f = new iz("", (byte) 11, 7);
    private static final iz g = new iz("", (byte) 11, 8);
    private static final iz h = new iz("", (byte) 11, 9);
    private static final iz i = new iz("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ip ipVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(ipVar.getClass())) {
            return getClass().getName().compareTo(ipVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m486a()).compareTo(Boolean.valueOf(ipVar.m486a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m486a() && (iA9 = is.a(this.f792a, ipVar.f792a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(m488b()).compareTo(Boolean.valueOf(ipVar.m488b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m488b() && (iA8 = is.a(this.f791a, ipVar.f791a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ipVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA7 = is.a(this.f794b, ipVar.f794b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ipVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = is.a(this.f795c, ipVar.f795c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ipVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = is.a(this.f790a, ipVar.f790a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ipVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = is.a(this.f796d, ipVar.f796d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ipVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = is.a(this.f797e, ipVar.f797e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ipVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = is.a(this.f798f, ipVar.f798f)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ipVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = is.a(this.f799g, ipVar.f799g)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f797e;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m485a() throws jd {
        if (this.f794b != null) {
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
                m485a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f792a = jcVar.mo500a();
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f791a = new hv();
                        this.f791a.a(jcVar);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f794b = jcVar.mo500a();
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f795c = jcVar.mo500a();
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
                        this.f790a = jcVar.mo494a();
                        a(true);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f796d = jcVar.mo500a();
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f797e = jcVar.mo500a();
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f798f = jcVar.mo500a();
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f799g = jcVar.mo500a();
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f793a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m486a() {
        return this.f792a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m487a(ip ipVar) {
        if (ipVar == null) {
            return false;
        }
        boolean zM486a = m486a();
        boolean zM486a2 = ipVar.m486a();
        if ((zM486a || zM486a2) && !(zM486a && zM486a2 && this.f792a.equals(ipVar.f792a))) {
            return false;
        }
        boolean zM488b = m488b();
        boolean zM488b2 = ipVar.m488b();
        if ((zM488b || zM488b2) && !(zM488b && zM488b2 && this.f791a.m405a(ipVar.f791a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ipVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f794b.equals(ipVar.f794b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ipVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f795c.equals(ipVar.f795c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ipVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f790a == ipVar.f790a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ipVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f796d.equals(ipVar.f796d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ipVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f797e.equals(ipVar.f797e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ipVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f798f.equals(ipVar.f798f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ipVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f799g.equals(ipVar.f799g);
        }
        return true;
    }

    public String b() {
        return this.f799g;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m485a();
        jcVar.a(f789a);
        if (this.f792a != null && m486a()) {
            jcVar.a(f4797a);
            jcVar.a(this.f792a);
            jcVar.b();
        }
        if (this.f791a != null && m488b()) {
            jcVar.a(f4798b);
            this.f791a.b(jcVar);
            jcVar.b();
        }
        if (this.f794b != null) {
            jcVar.a(c);
            jcVar.a(this.f794b);
            jcVar.b();
        }
        if (this.f795c != null && d()) {
            jcVar.a(d);
            jcVar.a(this.f795c);
            jcVar.b();
        }
        if (e()) {
            jcVar.a(e);
            jcVar.a(this.f790a);
            jcVar.b();
        }
        if (this.f796d != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f796d);
            jcVar.b();
        }
        if (this.f797e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f797e);
            jcVar.b();
        }
        if (this.f798f != null && h()) {
            jcVar.a(h);
            jcVar.a(this.f798f);
            jcVar.b();
        }
        if (this.f799g != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f799g);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m488b() {
        return this.f791a != null;
    }

    public boolean c() {
        return this.f794b != null;
    }

    public boolean d() {
        return this.f795c != null;
    }

    public boolean e() {
        return this.f793a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ip)) {
            return m487a((ip) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f796d != null;
    }

    public boolean g() {
        return this.f797e != null;
    }

    public boolean h() {
        return this.f798f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f799g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        if (m486a()) {
            sb.append("debug:");
            String str = this.f792a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m488b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hv hvVar = this.f791a;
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
        String str2 = this.f794b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f795c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f790a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f796d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f797e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f798f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f799g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        sb.append(")");
        return sb.toString();
    }
}
