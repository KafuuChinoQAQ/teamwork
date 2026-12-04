package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ib implements ir<ib, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f620a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f621a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f622a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f624a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f626b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f627c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f628d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f629e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f630f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f619a = new jh("XmPushActionCommandResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4771a = new iz("", (byte) 12, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4772b = new iz("", (byte) 11, 3);
    private static final iz c = new iz("", (byte) 11, 4);
    private static final iz d = new iz("", (byte) 11, 5);
    private static final iz e = new iz("", (byte) 10, 7);
    private static final iz f = new iz("", (byte) 11, 8);
    private static final iz g = new iz("", (byte) 11, 9);
    private static final iz h = new iz("", com.umeng.commonsdk.proguard.ap.m, 10);
    private static final iz i = new iz("", (byte) 11, 12);
    private static final iz j = new iz("", (byte) 2, 13);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f623a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f625a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ib ibVar) {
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
        if (!getClass().equals(ibVar.getClass())) {
            return getClass().getName().compareTo(ibVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m425a()).compareTo(Boolean.valueOf(ibVar.m425a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m425a() && (iA10 = is.a(this.f621a, ibVar.f621a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(m427b()).compareTo(Boolean.valueOf(ibVar.m427b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m427b() && (iA9 = is.a(this.f622a, ibVar.f622a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ibVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = is.a(this.f626b, ibVar.f626b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ibVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = is.a(this.f627c, ibVar.f627c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ibVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = is.a(this.f620a, ibVar.f620a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ibVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = is.a(this.f628d, ibVar.f628d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ibVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = is.a(this.f629e, ibVar.f629e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ibVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = is.a(this.f624a, ibVar.f624a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ibVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = is.a(this.f630f, ibVar.f630f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ibVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = is.a(this.f625a, ibVar.f625a)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f627c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public List<String> m423a() {
        return this.f624a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m424a() throws jd {
        if (this.f622a == null) {
            throw new jd("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f626b == null) {
            throw new jd("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f627c != null) {
            return;
        }
        throw new jd("Required field 'cmdName' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (e()) {
                    m424a();
                    return;
                }
                throw new jd("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 2:
                    if (izVarMo495a.f4806a == 12) {
                        this.f621a = new hv();
                        this.f621a.a(jcVar);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 11) {
                        this.f622a = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a == 11) {
                        this.f626b = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a == 11) {
                        this.f627c = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 6:
                case 11:
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
                case 7:
                    if (izVarMo495a.f4806a == 10) {
                        this.f620a = jcVar.mo494a();
                        a(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a == 11) {
                        this.f628d = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a == 11) {
                        this.f629e = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a == 15) {
                        ja jaVarMo496a = jcVar.mo496a();
                        this.f624a = new ArrayList(jaVarMo496a.f813a);
                        for (int i2 = 0; i2 < jaVarMo496a.f813a; i2++) {
                            this.f624a.add(jcVar.mo500a());
                        }
                        jcVar.i();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 12:
                    if (izVarMo495a.f4806a == 11) {
                        this.f630f = jcVar.mo500a();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 13:
                    if (izVarMo495a.f4806a == 2) {
                        this.f625a = jcVar.mo505a();
                        b(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f623a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m425a() {
        return this.f621a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m426a(ib ibVar) {
        if (ibVar == null) {
            return false;
        }
        boolean zM425a = m425a();
        boolean zM425a2 = ibVar.m425a();
        if ((zM425a || zM425a2) && !(zM425a && zM425a2 && this.f621a.m405a(ibVar.f621a))) {
            return false;
        }
        boolean zM427b = m427b();
        boolean zM427b2 = ibVar.m427b();
        if ((zM427b || zM427b2) && !(zM427b && zM427b2 && this.f622a.equals(ibVar.f622a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ibVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f626b.equals(ibVar.f626b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ibVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f627c.equals(ibVar.f627c))) || this.f620a != ibVar.f620a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ibVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f628d.equals(ibVar.f628d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ibVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f629e.equals(ibVar.f629e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ibVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f624a.equals(ibVar.f624a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ibVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f630f.equals(ibVar.f630f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = ibVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f625a == ibVar.f625a;
        }
        return true;
    }

    public String b() {
        return this.f630f;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m424a();
        jcVar.a(f619a);
        if (this.f621a != null && m425a()) {
            jcVar.a(f4771a);
            this.f621a.b(jcVar);
            jcVar.b();
        }
        if (this.f622a != null) {
            jcVar.a(f4772b);
            jcVar.a(this.f622a);
            jcVar.b();
        }
        if (this.f626b != null) {
            jcVar.a(c);
            jcVar.a(this.f626b);
            jcVar.b();
        }
        if (this.f627c != null) {
            jcVar.a(d);
            jcVar.a(this.f627c);
            jcVar.b();
        }
        jcVar.a(e);
        jcVar.a(this.f620a);
        jcVar.b();
        if (this.f628d != null && f()) {
            jcVar.a(f);
            jcVar.a(this.f628d);
            jcVar.b();
        }
        if (this.f629e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f629e);
            jcVar.b();
        }
        if (this.f624a != null && h()) {
            jcVar.a(h);
            jcVar.a(new ja((byte) 11, this.f624a.size()));
            Iterator<String> it = this.f624a.iterator();
            while (it.hasNext()) {
                jcVar.a(it.next());
            }
            jcVar.e();
            jcVar.b();
        }
        if (this.f630f != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f630f);
            jcVar.b();
        }
        if (j()) {
            jcVar.a(j);
            jcVar.a(this.f625a);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f623a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m427b() {
        return this.f622a != null;
    }

    public boolean c() {
        return this.f626b != null;
    }

    public boolean d() {
        return this.f627c != null;
    }

    public boolean e() {
        return this.f623a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ib)) {
            return m426a((ib) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f628d != null;
    }

    public boolean g() {
        return this.f629e != null;
    }

    public boolean h() {
        return this.f624a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f630f != null;
    }

    public boolean j() {
        return this.f623a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m425a()) {
            sb.append("target:");
            hv hvVar = this.f621a;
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
        String str = this.f622a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f626b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f627c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f620a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f628d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f629e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f624a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f630f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f625a);
        }
        sb.append(")");
        return sb.toString();
    }
}
