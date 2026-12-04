package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class hx implements ir<hx, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f590a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f591a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f593a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f594b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f595c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f596d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f597e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f598f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f599g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f588a = new jh("XmPushActionAckNotification");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4762a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4763b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 10, 7);
    private static final iz g = new iz("", (byte) 11, 8);
    private static final iz h = new iz("", com.umeng.commonsdk.proguard.ap.k, 9);
    private static final iz i = new iz("", (byte) 11, 10);
    private static final iz j = new iz("", (byte) 11, 11);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f592a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f589a = 0;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hx hxVar) {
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
        if (!getClass().equals(hxVar.getClass())) {
            return getClass().getName().compareTo(hxVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m410a()).compareTo(Boolean.valueOf(hxVar.m410a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m410a() && (iA10 = is.a(this.f591a, hxVar.f591a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hxVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = is.a(this.f590a, hxVar.f590a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hxVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = is.a(this.f594b, hxVar.f594b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hxVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = is.a(this.f595c, hxVar.f595c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hxVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = is.a(this.f596d, hxVar.f596d)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hxVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = is.a(this.f589a, hxVar.f589a)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hxVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = is.a(this.f597e, hxVar.f597e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hxVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = is.a(this.f593a, hxVar.f593a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hxVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = is.a(this.f598f, hxVar.f598f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hxVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = is.a(this.f599g, hxVar.f599g)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f594b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m408a() {
        return this.f593a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m409a() throws jd {
        if (this.f594b != null) {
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
                m409a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a == 11) {
                        this.f591a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a == 12) {
                        this.f590a = new hv();
                        this.f590a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 11) {
                        this.f594b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a == 11) {
                        this.f595c = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a == 11) {
                        this.f596d = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 6:
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
                case 7:
                    if (izVarMo495a.f4806a == 10) {
                        this.f589a = jcVar.mo494a();
                        a(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a == 11) {
                        this.f597e = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a == 13) {
                        jb jbVarMo497a = jcVar.mo497a();
                        this.f593a = new HashMap(jbVarMo497a.f814a * 2);
                        for (int i2 = 0; i2 < jbVarMo497a.f814a; i2++) {
                            this.f593a.put(jcVar.mo500a(), jcVar.mo500a());
                        }
                        jcVar.h();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a == 11) {
                        this.f598f = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a == 11) {
                        this.f599g = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f592a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m410a() {
        return this.f591a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m411a(hx hxVar) {
        if (hxVar == null) {
            return false;
        }
        boolean zM410a = m410a();
        boolean zM410a2 = hxVar.m410a();
        if ((zM410a || zM410a2) && !(zM410a && zM410a2 && this.f591a.equals(hxVar.f591a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hxVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f590a.m405a(hxVar.f590a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hxVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f594b.equals(hxVar.f594b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hxVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f595c.equals(hxVar.f595c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = hxVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f596d.equals(hxVar.f596d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hxVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f589a == hxVar.f589a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hxVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f597e.equals(hxVar.f597e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hxVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f593a.equals(hxVar.f593a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hxVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f598f.equals(hxVar.f598f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hxVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f599g.equals(hxVar.f599g);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m409a();
        jcVar.a(f588a);
        if (this.f591a != null && m410a()) {
            jcVar.a(f4762a);
            jcVar.a(this.f591a);
            jcVar.b();
        }
        if (this.f590a != null && b()) {
            jcVar.a(f4763b);
            this.f590a.b(jcVar);
            jcVar.b();
        }
        if (this.f594b != null) {
            jcVar.a(c);
            jcVar.a(this.f594b);
            jcVar.b();
        }
        if (this.f595c != null && d()) {
            jcVar.a(d);
            jcVar.a(this.f595c);
            jcVar.b();
        }
        if (this.f596d != null && e()) {
            jcVar.a(e);
            jcVar.a(this.f596d);
            jcVar.b();
        }
        if (f()) {
            jcVar.a(f);
            jcVar.a(this.f589a);
            jcVar.b();
        }
        if (this.f597e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f597e);
            jcVar.b();
        }
        if (this.f593a != null && h()) {
            jcVar.a(h);
            jcVar.a(new jb((byte) 11, (byte) 11, this.f593a.size()));
            for (Map.Entry<String, String> entry : this.f593a.entrySet()) {
                jcVar.a(entry.getKey());
                jcVar.a(entry.getValue());
            }
            jcVar.d();
            jcVar.b();
        }
        if (this.f598f != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f598f);
            jcVar.b();
        }
        if (this.f599g != null && j()) {
            jcVar.a(j);
            jcVar.a(this.f599g);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public boolean b() {
        return this.f590a != null;
    }

    public boolean c() {
        return this.f594b != null;
    }

    public boolean d() {
        return this.f595c != null;
    }

    public boolean e() {
        return this.f596d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hx)) {
            return m411a((hx) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f592a.get(0);
    }

    public boolean g() {
        return this.f597e != null;
    }

    public boolean h() {
        return this.f593a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f598f != null;
    }

    public boolean j() {
        return this.f599g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        if (m410a()) {
            sb.append("debug:");
            String str = this.f591a;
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
            hv hvVar = this.f590a;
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
        String str2 = this.f594b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f595c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f596d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f589a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("reason:");
            String str5 = this.f597e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f593a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f598f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f599g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        sb.append(")");
        return sb.toString();
    }
}
