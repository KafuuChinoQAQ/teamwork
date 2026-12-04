package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class io implements ir<io, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f781a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f782a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f783a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f784b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f785c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f786d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f787e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f788f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f780a = new jh("XmPushActionUnSubscription");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4795a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4796b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 11, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", com.umeng.commonsdk.proguard.ap.m, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(io ioVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(ioVar.getClass())) {
            return getClass().getName().compareTo(ioVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m483a()).compareTo(Boolean.valueOf(ioVar.m483a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m483a() && (iA8 = is.a(this.f782a, ioVar.f782a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ioVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA7 = is.a(this.f781a, ioVar.f781a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ioVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA6 = is.a(this.f784b, ioVar.f784b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ioVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA5 = is.a(this.f785c, ioVar.f785c)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ioVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA4 = is.a(this.f786d, ioVar.f786d)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ioVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA3 = is.a(this.f787e, ioVar.f787e)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ioVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA2 = is.a(this.f788f, ioVar.f788f)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ioVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!h() || (iA = is.a(this.f783a, ioVar.f783a)) == 0) {
            return 0;
        }
        return iA;
    }

    public io a(String str) {
        this.f784b = str;
        return this;
    }

    public void a() throws jd {
        if (this.f784b == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f785c == null) {
            throw new jd("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f786d != null) {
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
                        this.f782a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a == 12) {
                        this.f781a = new hv();
                        this.f781a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 11) {
                        this.f784b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a == 11) {
                        this.f785c = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a == 11) {
                        this.f786d = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a == 11) {
                        this.f787e = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a == 11) {
                        this.f788f = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a == 15) {
                        ja jaVarMo496a = jcVar.mo496a();
                        this.f783a = new ArrayList(jaVarMo496a.f813a);
                        for (int i = 0; i < jaVarMo496a.f813a; i++) {
                            this.f783a.add(jcVar.mo500a());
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
    public boolean m483a() {
        return this.f782a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m484a(io ioVar) {
        if (ioVar == null) {
            return false;
        }
        boolean zM483a = m483a();
        boolean zM483a2 = ioVar.m483a();
        if ((zM483a || zM483a2) && !(zM483a && zM483a2 && this.f782a.equals(ioVar.f782a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = ioVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f781a.m405a(ioVar.f781a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ioVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f784b.equals(ioVar.f784b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ioVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f785c.equals(ioVar.f785c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ioVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f786d.equals(ioVar.f786d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ioVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f787e.equals(ioVar.f787e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ioVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f788f.equals(ioVar.f788f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ioVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f783a.equals(ioVar.f783a);
        }
        return true;
    }

    public io b(String str) {
        this.f785c = str;
        return this;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        a();
        jcVar.a(f780a);
        if (this.f782a != null && m483a()) {
            jcVar.a(f4795a);
            jcVar.a(this.f782a);
            jcVar.b();
        }
        if (this.f781a != null && b()) {
            jcVar.a(f4796b);
            this.f781a.b(jcVar);
            jcVar.b();
        }
        if (this.f784b != null) {
            jcVar.a(c);
            jcVar.a(this.f784b);
            jcVar.b();
        }
        if (this.f785c != null) {
            jcVar.a(d);
            jcVar.a(this.f785c);
            jcVar.b();
        }
        if (this.f786d != null) {
            jcVar.a(e);
            jcVar.a(this.f786d);
            jcVar.b();
        }
        if (this.f787e != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f787e);
            jcVar.b();
        }
        if (this.f788f != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f788f);
            jcVar.b();
        }
        if (this.f783a != null && h()) {
            jcVar.a(h);
            jcVar.a(new ja((byte) 11, this.f783a.size()));
            Iterator<String> it = this.f783a.iterator();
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
        return this.f781a != null;
    }

    public io c(String str) {
        this.f786d = str;
        return this;
    }

    public boolean c() {
        return this.f784b != null;
    }

    public io d(String str) {
        this.f787e = str;
        return this;
    }

    public boolean d() {
        return this.f785c != null;
    }

    public io e(String str) {
        this.f788f = str;
        return this;
    }

    public boolean e() {
        return this.f786d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof io)) {
            return m484a((io) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f787e != null;
    }

    public boolean g() {
        return this.f788f != null;
    }

    public boolean h() {
        return this.f783a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        if (m483a()) {
            sb.append("debug:");
            String str = this.f782a;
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
            hv hvVar = this.f781a;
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
        String str2 = this.f784b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f785c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f786d;
        if (str4 == null) {
            str4 = "null";
        }
        sb.append(str4);
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f787e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f788f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f783a;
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
