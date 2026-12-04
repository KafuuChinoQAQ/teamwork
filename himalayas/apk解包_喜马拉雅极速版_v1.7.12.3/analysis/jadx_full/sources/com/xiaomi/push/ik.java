package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ik implements ir<ik, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f736a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f737a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f738a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f739b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f740c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f741d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f742e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f743f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f735a = new jh("XmPushActionSubscription");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4787a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4788b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 11, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", com.umeng.commonsdk.proguard.ap.m, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ik ikVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(ikVar.getClass())) {
            return getClass().getName().compareTo(ikVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m472a()).compareTo(Boolean.valueOf(ikVar.m472a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m472a() && (iA8 = is.a(this.f737a, ikVar.f737a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ikVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA7 = is.a(this.f736a, ikVar.f736a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ikVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA6 = is.a(this.f739b, ikVar.f739b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ikVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA5 = is.a(this.f740c, ikVar.f740c)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ikVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA4 = is.a(this.f741d, ikVar.f741d)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ikVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA3 = is.a(this.f742e, ikVar.f742e)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ikVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA2 = is.a(this.f743f, ikVar.f743f)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ikVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!h() || (iA = is.a(this.f738a, ikVar.f738a)) == 0) {
            return 0;
        }
        return iA;
    }

    public ik a(String str) {
        this.f739b = str;
        return this;
    }

    public void a() throws jd {
        if (this.f739b == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f740c == null) {
            throw new jd("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f741d != null) {
            return;
        }
        throw new jd("Required field 'topic' was not present! Struct: " + toString());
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
                a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a == 11) {
                        this.f737a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a == 12) {
                        this.f736a = new hv();
                        this.f736a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 11) {
                        this.f739b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a == 11) {
                        this.f740c = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a == 11) {
                        this.f741d = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a == 11) {
                        this.f742e = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a == 11) {
                        this.f743f = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a == 15) {
                        ja jaVarMo496a = jcVar.mo496a();
                        this.f738a = new ArrayList(jaVarMo496a.f813a);
                        for (int i = 0; i < jaVarMo496a.f813a; i++) {
                            this.f738a.add(jcVar.mo500a());
                        }
                        jcVar.i();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
            }
            jcVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m472a() {
        return this.f737a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m473a(ik ikVar) {
        if (ikVar == null) {
            return false;
        }
        boolean zM472a = m472a();
        boolean zM472a2 = ikVar.m472a();
        if ((zM472a || zM472a2) && !(zM472a && zM472a2 && this.f737a.equals(ikVar.f737a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = ikVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f736a.m405a(ikVar.f736a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ikVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f739b.equals(ikVar.f739b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ikVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f740c.equals(ikVar.f740c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ikVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f741d.equals(ikVar.f741d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ikVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f742e.equals(ikVar.f742e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ikVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f743f.equals(ikVar.f743f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ikVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f738a.equals(ikVar.f738a);
        }
        return true;
    }

    public ik b(String str) {
        this.f740c = str;
        return this;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        a();
        jcVar.a(f735a);
        if (this.f737a != null && m472a()) {
            jcVar.a(f4787a);
            jcVar.a(this.f737a);
            jcVar.b();
        }
        if (this.f736a != null && b()) {
            jcVar.a(f4788b);
            this.f736a.b(jcVar);
            jcVar.b();
        }
        if (this.f739b != null) {
            jcVar.a(c);
            jcVar.a(this.f739b);
            jcVar.b();
        }
        if (this.f740c != null) {
            jcVar.a(d);
            jcVar.a(this.f740c);
            jcVar.b();
        }
        if (this.f741d != null) {
            jcVar.a(e);
            jcVar.a(this.f741d);
            jcVar.b();
        }
        if (this.f742e != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f742e);
            jcVar.b();
        }
        if (this.f743f != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f743f);
            jcVar.b();
        }
        if (this.f738a != null && h()) {
            jcVar.a(h);
            jcVar.a(new ja((byte) 11, this.f738a.size()));
            Iterator<String> it = this.f738a.iterator();
            while (it.hasNext()) {
                jcVar.a(it.next());
            }
            jcVar.e();
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public boolean b() {
        return this.f736a != null;
    }

    public ik c(String str) {
        this.f741d = str;
        return this;
    }

    public boolean c() {
        return this.f739b != null;
    }

    public ik d(String str) {
        this.f742e = str;
        return this;
    }

    public boolean d() {
        return this.f740c != null;
    }

    public ik e(String str) {
        this.f743f = str;
        return this;
    }

    public boolean e() {
        return this.f741d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ik)) {
            return m473a((ik) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f742e != null;
    }

    public boolean g() {
        return this.f743f != null;
    }

    public boolean h() {
        return this.f738a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        if (m472a()) {
            sb.append("debug:");
            String str = this.f737a;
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
            hv hvVar = this.f736a;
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
        String str2 = this.f739b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f740c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f741d;
        if (str4 == null) {
            str4 = "null";
        }
        sb.append(str4);
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f742e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f743f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f738a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
