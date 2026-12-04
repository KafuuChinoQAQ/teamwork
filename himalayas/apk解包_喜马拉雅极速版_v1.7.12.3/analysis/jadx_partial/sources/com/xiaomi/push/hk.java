package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class hk implements ir<hk, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f482a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f483a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f484a = new BitSet(3);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f485a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f486a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f487b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f488b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f489c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f490d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f491e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f492f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f493g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f481a = new jh("ClientUploadDataItem");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4736a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4737b = new iz("", (byte) 11, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 10, 4);
    private static final iz e = new iz("", (byte) 10, 5);
    private static final iz f = new iz("", (byte) 2, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", (byte) 11, 8);
    private static final iz i = new iz("", (byte) 11, 9);
    private static final iz j = new iz("", com.umeng.commonsdk.proguard.ap.k, 10);
    private static final iz k = new iz("", (byte) 11, 11);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hk hkVar) {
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
        if (!getClass().equals(hkVar.getClass())) {
            return getClass().getName().compareTo(hkVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m365a()).compareTo(Boolean.valueOf(hkVar.m365a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m365a() && (iA11 = is.a(this.f483a, hkVar.f483a)) != 0) {
            return iA11;
        }
        int iCompareTo2 = Boolean.valueOf(m367b()).compareTo(Boolean.valueOf(hkVar.m367b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m367b() && (iA10 = is.a(this.f488b, hkVar.f488b)) != 0) {
            return iA10;
        }
        int iCompareTo3 = Boolean.valueOf(m368c()).compareTo(Boolean.valueOf(hkVar.m368c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m368c() && (iA9 = is.a(this.f489c, hkVar.f489c)) != 0) {
            return iA9;
        }
        int iCompareTo4 = Boolean.valueOf(m369d()).compareTo(Boolean.valueOf(hkVar.m369d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m369d() && (iA8 = is.a(this.f482a, hkVar.f482a)) != 0) {
            return iA8;
        }
        int iCompareTo5 = Boolean.valueOf(m370e()).compareTo(Boolean.valueOf(hkVar.m370e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m370e() && (iA7 = is.a(this.f487b, hkVar.f487b)) != 0) {
            return iA7;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hkVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA6 = is.a(this.f486a, hkVar.f486a)) != 0) {
            return iA6;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hkVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA5 = is.a(this.f490d, hkVar.f490d)) != 0) {
            return iA5;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hkVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA4 = is.a(this.f491e, hkVar.f491e)) != 0) {
            return iA4;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hkVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA3 = is.a(this.f492f, hkVar.f492f)) != 0) {
            return iA3;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hkVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA2 = is.a(this.f485a, hkVar.f485a)) != 0) {
            return iA2;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hkVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (!k() || (iA = is.a(this.f493g, hkVar.f493g)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f487b;
    }

    public hk a(long j2) {
        this.f482a = j2;
        m364a(true);
        return this;
    }

    public hk a(String str) {
        this.f483a = str;
        return this;
    }

    public hk a(boolean z) {
        this.f486a = z;
        c(true);
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m362a() {
        return this.f483a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m363a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                m363a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a == 11) {
                        this.f483a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a == 11) {
                        this.f488b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 11) {
                        this.f489c = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a == 10) {
                        this.f482a = jcVar.mo494a();
                        m364a(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a == 10) {
                        this.f487b = jcVar.mo494a();
                        b(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a == 2) {
                        this.f486a = jcVar.mo505a();
                        c(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a == 11) {
                        this.f490d = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a == 11) {
                        this.f491e = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a == 11) {
                        this.f492f = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a == 13) {
                        jb jbVarMo497a = jcVar.mo497a();
                        this.f485a = new HashMap(jbVarMo497a.f814a * 2);
                        for (int i2 = 0; i2 < jbVarMo497a.f814a; i2++) {
                            this.f485a.put(jcVar.mo500a(), jcVar.mo500a());
                        }
                        jcVar.h();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a == 11) {
                        this.f493g = jcVar.mo500a();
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
    public void m364a(boolean z) {
        this.f484a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m365a() {
        return this.f483a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m366a(hk hkVar) {
        if (hkVar == null) {
            return false;
        }
        boolean zM365a = m365a();
        boolean zM365a2 = hkVar.m365a();
        if ((zM365a || zM365a2) && !(zM365a && zM365a2 && this.f483a.equals(hkVar.f483a))) {
            return false;
        }
        boolean zM367b = m367b();
        boolean zM367b2 = hkVar.m367b();
        if ((zM367b || zM367b2) && !(zM367b && zM367b2 && this.f488b.equals(hkVar.f488b))) {
            return false;
        }
        boolean zM368c = m368c();
        boolean zM368c2 = hkVar.m368c();
        if ((zM368c || zM368c2) && !(zM368c && zM368c2 && this.f489c.equals(hkVar.f489c))) {
            return false;
        }
        boolean zM369d = m369d();
        boolean zM369d2 = hkVar.m369d();
        if ((zM369d || zM369d2) && !(zM369d && zM369d2 && this.f482a == hkVar.f482a)) {
            return false;
        }
        boolean zM370e = m370e();
        boolean zM370e2 = hkVar.m370e();
        if ((zM370e || zM370e2) && !(zM370e && zM370e2 && this.f487b == hkVar.f487b)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hkVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f486a == hkVar.f486a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hkVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f490d.equals(hkVar.f490d))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hkVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f491e.equals(hkVar.f491e))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hkVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f492f.equals(hkVar.f492f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hkVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f485a.equals(hkVar.f485a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = hkVar.k();
        if (zK || zK2) {
            return zK && zK2 && this.f493g.equals(hkVar.f493g);
        }
        return true;
    }

    public hk b(long j2) {
        this.f487b = j2;
        b(true);
        return this;
    }

    public hk b(String str) {
        this.f488b = str;
        return this;
    }

    public String b() {
        return this.f489c;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) {
        m363a();
        jcVar.a(f481a);
        if (this.f483a != null && m365a()) {
            jcVar.a(f4736a);
            jcVar.a(this.f483a);
            jcVar.b();
        }
        if (this.f488b != null && m367b()) {
            jcVar.a(f4737b);
            jcVar.a(this.f488b);
            jcVar.b();
        }
        if (this.f489c != null && m368c()) {
            jcVar.a(c);
            jcVar.a(this.f489c);
            jcVar.b();
        }
        if (m369d()) {
            jcVar.a(d);
            jcVar.a(this.f482a);
            jcVar.b();
        }
        if (m370e()) {
            jcVar.a(e);
            jcVar.a(this.f487b);
            jcVar.b();
        }
        if (f()) {
            jcVar.a(f);
            jcVar.a(this.f486a);
            jcVar.b();
        }
        if (this.f490d != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f490d);
            jcVar.b();
        }
        if (this.f491e != null && h()) {
            jcVar.a(h);
            jcVar.a(this.f491e);
            jcVar.b();
        }
        if (this.f492f != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f492f);
            jcVar.b();
        }
        if (this.f485a != null && j()) {
            jcVar.a(j);
            jcVar.a(new jb((byte) 11, (byte) 11, this.f485a.size()));
            for (Map.Entry<String, String> entry : this.f485a.entrySet()) {
                jcVar.a(entry.getKey());
                jcVar.a(entry.getValue());
            }
            jcVar.d();
            jcVar.b();
        }
        if (this.f493g != null && k()) {
            jcVar.a(k);
            jcVar.a(this.f493g);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f484a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m367b() {
        return this.f488b != null;
    }

    public hk c(String str) {
        this.f489c = str;
        return this;
    }

    public String c() {
        return this.f491e;
    }

    public void c(boolean z) {
        this.f484a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m368c() {
        return this.f489c != null;
    }

    public hk d(String str) {
        this.f490d = str;
        return this;
    }

    public String d() {
        return this.f492f;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m369d() {
        return this.f484a.get(0);
    }

    public hk e(String str) {
        this.f491e = str;
        return this;
    }

    public String e() {
        return this.f493g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m370e() {
        return this.f484a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hk)) {
            return m366a((hk) obj);
        }
        return false;
    }

    public hk f(String str) {
        this.f492f = str;
        return this;
    }

    public boolean f() {
        return this.f484a.get(2);
    }

    public hk g(String str) {
        this.f493g = str;
        return this;
    }

    public boolean g() {
        return this.f490d != null;
    }

    public boolean h() {
        return this.f491e != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f492f != null;
    }

    public boolean j() {
        return this.f485a != null;
    }

    public boolean k() {
        return this.f493g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        if (m365a()) {
            sb.append("channel:");
            String str = this.f483a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m367b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f488b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
            z = false;
        }
        if (m368c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f489c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
            z = false;
        }
        if (m369d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f482a);
            z = false;
        }
        if (m370e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f487b);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f486a);
            z = false;
        }
        if (g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f490d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
            z = false;
        }
        if (h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f491e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
            z = false;
        }
        if (i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f492f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
            z = false;
        }
        if (j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f485a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
            z = false;
        }
        if (k()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f493g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        sb.append(")");
        return sb.toString();
    }
}
