package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ij implements ir<ij, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hs f722a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f723a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f724a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f726a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f728b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f729c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f730d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f731e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f732f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f733g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f734h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f721a = new jh("XmPushActionSendMessage");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4785a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4786b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 11, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", (byte) 12, 8);
    private static final iz i = new iz("", (byte) 2, 9);
    private static final iz j = new iz("", com.umeng.commonsdk.proguard.ap.k, 10);
    private static final iz k = new iz("", (byte) 11, 11);
    private static final iz l = new iz("", (byte) 11, 12);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f725a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f727a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ij ijVar) {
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
        if (!getClass().equals(ijVar.getClass())) {
            return getClass().getName().compareTo(ijVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m465a()).compareTo(Boolean.valueOf(ijVar.m465a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m465a() && (iA12 = is.a(this.f724a, ijVar.f724a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(m467b()).compareTo(Boolean.valueOf(ijVar.m467b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m467b() && (iA11 = is.a(this.f723a, ijVar.f723a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(m468c()).compareTo(Boolean.valueOf(ijVar.m468c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m468c() && (iA10 = is.a(this.f728b, ijVar.f728b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(m469d()).compareTo(Boolean.valueOf(ijVar.m469d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m469d() && (iA9 = is.a(this.f729c, ijVar.f729c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(m470e()).compareTo(Boolean.valueOf(ijVar.m470e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m470e() && (iA8 = is.a(this.f730d, ijVar.f730d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(m471f()).compareTo(Boolean.valueOf(ijVar.m471f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m471f() && (iA7 = is.a(this.f731e, ijVar.f731e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ijVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = is.a(this.f732f, ijVar.f732f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ijVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = is.a(this.f722a, ijVar.f722a)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ijVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = is.a(this.f727a, ijVar.f727a)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ijVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = is.a(this.f726a, ijVar.f726a)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(ijVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = is.a(this.f733g, ijVar.f733g)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(ijVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!l() || (iA = is.a(this.f734h, ijVar.f734h)) == 0) {
            return 0;
        }
        return iA;
    }

    public hs a() {
        return this.f722a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m463a() {
        return this.f728b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m464a() throws jd {
        if (this.f728b == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f729c != null) {
            return;
        }
        throw new jd("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                m464a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a == 11) {
                        this.f724a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a == 12) {
                        this.f723a = new hv();
                        this.f723a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 11) {
                        this.f728b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a == 11) {
                        this.f729c = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a == 11) {
                        this.f730d = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a == 11) {
                        this.f731e = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a == 11) {
                        this.f732f = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a == 12) {
                        this.f722a = new hs();
                        this.f722a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a == 2) {
                        this.f727a = jcVar.mo505a();
                        a(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a == 13) {
                        jb jbVarMo497a = jcVar.mo497a();
                        this.f726a = new HashMap(jbVarMo497a.f814a * 2);
                        for (int i2 = 0; i2 < jbVarMo497a.f814a; i2++) {
                            this.f726a.put(jcVar.mo500a(), jcVar.mo500a());
                        }
                        jcVar.h();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a == 11) {
                        this.f733g = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 12:
                    if (izVarMo495a.f4806a == 11) {
                        this.f734h = jcVar.mo500a();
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

    public void a(boolean z) {
        this.f725a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m465a() {
        return this.f724a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m466a(ij ijVar) {
        if (ijVar == null) {
            return false;
        }
        boolean zM465a = m465a();
        boolean zM465a2 = ijVar.m465a();
        if ((zM465a || zM465a2) && !(zM465a && zM465a2 && this.f724a.equals(ijVar.f724a))) {
            return false;
        }
        boolean zM467b = m467b();
        boolean zM467b2 = ijVar.m467b();
        if ((zM467b || zM467b2) && !(zM467b && zM467b2 && this.f723a.m405a(ijVar.f723a))) {
            return false;
        }
        boolean zM468c = m468c();
        boolean zM468c2 = ijVar.m468c();
        if ((zM468c || zM468c2) && !(zM468c && zM468c2 && this.f728b.equals(ijVar.f728b))) {
            return false;
        }
        boolean zM469d = m469d();
        boolean zM469d2 = ijVar.m469d();
        if ((zM469d || zM469d2) && !(zM469d && zM469d2 && this.f729c.equals(ijVar.f729c))) {
            return false;
        }
        boolean zM470e = m470e();
        boolean zM470e2 = ijVar.m470e();
        if ((zM470e || zM470e2) && !(zM470e && zM470e2 && this.f730d.equals(ijVar.f730d))) {
            return false;
        }
        boolean zM471f = m471f();
        boolean zM471f2 = ijVar.m471f();
        if ((zM471f || zM471f2) && !(zM471f && zM471f2 && this.f731e.equals(ijVar.f731e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ijVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f732f.equals(ijVar.f732f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ijVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f722a.m388a(ijVar.f722a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ijVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f727a == ijVar.f727a)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = ijVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f726a.equals(ijVar.f726a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = ijVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f733g.equals(ijVar.f733g))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = ijVar.l();
        if (zL || zL2) {
            return zL && zL2 && this.f734h.equals(ijVar.f734h);
        }
        return true;
    }

    public String b() {
        return this.f729c;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m464a();
        jcVar.a(f721a);
        if (this.f724a != null && m465a()) {
            jcVar.a(f4785a);
            jcVar.a(this.f724a);
            jcVar.b();
        }
        if (this.f723a != null && m467b()) {
            jcVar.a(f4786b);
            this.f723a.b(jcVar);
            jcVar.b();
        }
        if (this.f728b != null) {
            jcVar.a(c);
            jcVar.a(this.f728b);
            jcVar.b();
        }
        if (this.f729c != null) {
            jcVar.a(d);
            jcVar.a(this.f729c);
            jcVar.b();
        }
        if (this.f730d != null && m470e()) {
            jcVar.a(e);
            jcVar.a(this.f730d);
            jcVar.b();
        }
        if (this.f731e != null && m471f()) {
            jcVar.a(f);
            jcVar.a(this.f731e);
            jcVar.b();
        }
        if (this.f732f != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f732f);
            jcVar.b();
        }
        if (this.f722a != null && h()) {
            jcVar.a(h);
            this.f722a.b(jcVar);
            jcVar.b();
        }
        if (i()) {
            jcVar.a(i);
            jcVar.a(this.f727a);
            jcVar.b();
        }
        if (this.f726a != null && j()) {
            jcVar.a(j);
            jcVar.a(new jb((byte) 11, (byte) 11, this.f726a.size()));
            for (Map.Entry<String, String> entry : this.f726a.entrySet()) {
                jcVar.a(entry.getKey());
                jcVar.a(entry.getValue());
            }
            jcVar.d();
            jcVar.b();
        }
        if (this.f733g != null && k()) {
            jcVar.a(k);
            jcVar.a(this.f733g);
            jcVar.b();
        }
        if (this.f734h != null && l()) {
            jcVar.a(l);
            jcVar.a(this.f734h);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m467b() {
        return this.f723a != null;
    }

    public String c() {
        return this.f731e;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m468c() {
        return this.f728b != null;
    }

    public String d() {
        return this.f732f;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m469d() {
        return this.f729c != null;
    }

    public String e() {
        return this.f733g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m470e() {
        return this.f730d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ij)) {
            return m466a((ij) obj);
        }
        return false;
    }

    public String f() {
        return this.f734h;
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m471f() {
        return this.f731e != null;
    }

    public boolean g() {
        return this.f732f != null;
    }

    public boolean h() {
        return this.f722a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f725a.get(0);
    }

    public boolean j() {
        return this.f726a != null;
    }

    public boolean k() {
        return this.f733g != null;
    }

    public boolean l() {
        return this.f734h != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        if (m465a()) {
            sb.append("debug:");
            String str = this.f724a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m467b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hv hvVar = this.f723a;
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
        String str2 = this.f728b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f729c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        if (m470e()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f730d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m471f()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f731e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str6 = this.f732f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (h()) {
            sb.append(", ");
            sb.append("message:");
            hs hsVar = this.f722a;
            if (hsVar == null) {
                sb.append("null");
            } else {
                sb.append(hsVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f727a);
        }
        if (j()) {
            sb.append(", ");
            sb.append("params:");
            Map<String, String> map = this.f726a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f733g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (l()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str8 = this.f734h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        sb.append(")");
        return sb.toString();
    }
}
