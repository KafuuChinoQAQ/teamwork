package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ia implements ir<ia, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f608a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f609a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f610a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f612a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f614b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f616c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f617d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f618e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f607a = new jh("XmPushActionCommand");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4769a = new iz("", (byte) 12, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4770b = new iz("", (byte) 11, 3);
    private static final iz c = new iz("", (byte) 11, 4);
    private static final iz d = new iz("", (byte) 11, 5);
    private static final iz e = new iz("", com.umeng.commonsdk.proguard.ap.m, 6);
    private static final iz f = new iz("", (byte) 11, 7);
    private static final iz g = new iz("", (byte) 11, 9);
    private static final iz h = new iz("", (byte) 2, 10);
    private static final iz i = new iz("", (byte) 2, 11);
    private static final iz j = new iz("", (byte) 10, 12);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f611a = new BitSet(3);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f613a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f615b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ia iaVar) {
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
        if (!getClass().equals(iaVar.getClass())) {
            return getClass().getName().compareTo(iaVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m421a()).compareTo(Boolean.valueOf(iaVar.m421a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m421a() && (iA10 = is.a(this.f609a, iaVar.f609a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(iaVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = is.a(this.f610a, iaVar.f610a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(iaVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = is.a(this.f614b, iaVar.f614b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(iaVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = is.a(this.f616c, iaVar.f616c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(iaVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = is.a(this.f612a, iaVar.f612a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(iaVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = is.a(this.f617d, iaVar.f617d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(iaVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = is.a(this.f618e, iaVar.f618e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(iaVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = is.a(this.f613a, iaVar.f613a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(iaVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = is.a(this.f615b, iaVar.f615b)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(iaVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = is.a(this.f608a, iaVar.f608a)) == 0) {
            return 0;
        }
        return iA;
    }

    public ia a(String str) {
        this.f610a = str;
        return this;
    }

    public ia a(List<String> list) {
        this.f612a = list;
        return this;
    }

    public String a() {
        return this.f616c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m419a() throws jd {
        if (this.f610a == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f614b == null) {
            throw new jd("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f616c != null) {
            return;
        }
        throw new jd("Required field 'cmdName' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                m419a();
                return;
            }
            switch (izVarMo495a.f810a) {
                case 2:
                    if (izVarMo495a.f4806a == 12) {
                        this.f609a = new hv();
                        this.f609a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 11) {
                        this.f610a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a == 11) {
                        this.f614b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a == 11) {
                        this.f616c = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a == 15) {
                        ja jaVarMo496a = jcVar.mo496a();
                        this.f612a = new ArrayList(jaVarMo496a.f813a);
                        for (int i2 = 0; i2 < jaVarMo496a.f813a; i2++) {
                            this.f612a.add(jcVar.mo500a());
                        }
                        jcVar.i();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a == 11) {
                        this.f617d = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 8:
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
                case 9:
                    if (izVarMo495a.f4806a == 11) {
                        this.f618e = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a == 2) {
                        this.f613a = jcVar.mo505a();
                        a(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a == 2) {
                        this.f615b = jcVar.mo505a();
                        b(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 12:
                    if (izVarMo495a.f4806a == 10) {
                        this.f608a = jcVar.mo494a();
                        c(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
            }
            jcVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m420a(String str) {
        if (this.f612a == null) {
            this.f612a = new ArrayList();
        }
        this.f612a.add(str);
    }

    public void a(boolean z) {
        this.f611a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m421a() {
        return this.f609a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m422a(ia iaVar) {
        if (iaVar == null) {
            return false;
        }
        boolean zM421a = m421a();
        boolean zM421a2 = iaVar.m421a();
        if ((zM421a || zM421a2) && !(zM421a && zM421a2 && this.f609a.m405a(iaVar.f609a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = iaVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f610a.equals(iaVar.f610a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = iaVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f614b.equals(iaVar.f614b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = iaVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f616c.equals(iaVar.f616c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = iaVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f612a.equals(iaVar.f612a))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = iaVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f617d.equals(iaVar.f617d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = iaVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f618e.equals(iaVar.f618e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = iaVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f613a == iaVar.f613a)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = iaVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f615b == iaVar.f615b)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = iaVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f608a == iaVar.f608a;
        }
        return true;
    }

    public ia b(String str) {
        this.f614b = str;
        return this;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m419a();
        jcVar.a(f607a);
        if (this.f609a != null && m421a()) {
            jcVar.a(f4769a);
            this.f609a.b(jcVar);
            jcVar.b();
        }
        if (this.f610a != null) {
            jcVar.a(f4770b);
            jcVar.a(this.f610a);
            jcVar.b();
        }
        if (this.f614b != null) {
            jcVar.a(c);
            jcVar.a(this.f614b);
            jcVar.b();
        }
        if (this.f616c != null) {
            jcVar.a(d);
            jcVar.a(this.f616c);
            jcVar.b();
        }
        if (this.f612a != null && e()) {
            jcVar.a(e);
            jcVar.a(new ja((byte) 11, this.f612a.size()));
            Iterator<String> it = this.f612a.iterator();
            while (it.hasNext()) {
                jcVar.a(it.next());
            }
            jcVar.e();
            jcVar.b();
        }
        if (this.f617d != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f617d);
            jcVar.b();
        }
        if (this.f618e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f618e);
            jcVar.b();
        }
        if (h()) {
            jcVar.a(h);
            jcVar.a(this.f613a);
            jcVar.b();
        }
        if (i()) {
            jcVar.a(i);
            jcVar.a(this.f615b);
            jcVar.b();
        }
        if (j()) {
            jcVar.a(j);
            jcVar.a(this.f608a);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f611a.set(1, z);
    }

    public boolean b() {
        return this.f610a != null;
    }

    public ia c(String str) {
        this.f616c = str;
        return this;
    }

    public void c(boolean z) {
        this.f611a.set(2, z);
    }

    public boolean c() {
        return this.f614b != null;
    }

    public ia d(String str) {
        this.f617d = str;
        return this;
    }

    public boolean d() {
        return this.f616c != null;
    }

    public ia e(String str) {
        this.f618e = str;
        return this;
    }

    public boolean e() {
        return this.f612a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ia)) {
            return m422a((ia) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f617d != null;
    }

    public boolean g() {
        return this.f618e != null;
    }

    public boolean h() {
        return this.f611a.get(0);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f611a.get(1);
    }

    public boolean j() {
        return this.f611a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m421a()) {
            sb.append("target:");
            hv hvVar = this.f609a;
            if (hvVar == null) {
                sb.append("null");
            } else {
                sb.append(hvVar);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f610a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f614b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f616c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        if (e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f612a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f617d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f618e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f613a);
        }
        if (i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f615b);
        }
        if (j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f608a);
        }
        sb.append(")");
        return sb.toString();
    }
}
