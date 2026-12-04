package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class hp implements ir<hp, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f506a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hm f507a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f508a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hr> f509a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f505a = new jh("NormalConfig");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4746a = new iz("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4747b = new iz("", com.umeng.commonsdk.proguard.ap.m, 2);
    private static final iz c = new iz("", (byte) 8, 3);

    public int a() {
        return this.f506a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hp hpVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(hpVar.getClass())) {
            return getClass().getName().compareTo(hpVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m376a()).compareTo(Boolean.valueOf(hpVar.m376a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m376a() && (iA3 = is.a(this.f506a, hpVar.f506a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hpVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = is.a(this.f509a, hpVar.f509a)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hpVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = is.a(this.f507a, hpVar.f507a)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public hm m374a() {
        return this.f507a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m375a() throws jd {
        if (this.f509a != null) {
            return;
        }
        throw new jd("Required field 'configItems' was not present! Struct: " + toString());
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
                if (m376a()) {
                    m375a();
                    return;
                }
                throw new jd("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a == 8) {
                        this.f506a = jcVar.mo493a();
                        a(true);
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a == 15) {
                        ja jaVarMo496a = jcVar.mo496a();
                        this.f509a = new ArrayList(jaVarMo496a.f813a);
                        for (int i = 0; i < jaVarMo496a.f813a; i++) {
                            hr hrVar = new hr();
                            hrVar.a(jcVar);
                            this.f509a.add(hrVar);
                        }
                        jcVar.i();
                    } else {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a == 8) {
                        this.f507a = hm.a(jcVar.mo493a());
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
        this.f508a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m376a() {
        return this.f508a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m377a(hp hpVar) {
        if (hpVar == null || this.f506a != hpVar.f506a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hpVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f509a.equals(hpVar.f509a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hpVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f507a.equals(hpVar.f507a);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m375a();
        jcVar.a(f505a);
        jcVar.a(f4746a);
        jcVar.mo504a(this.f506a);
        jcVar.b();
        if (this.f509a != null) {
            jcVar.a(f4747b);
            jcVar.a(new ja((byte) 12, this.f509a.size()));
            Iterator<hr> it = this.f509a.iterator();
            while (it.hasNext()) {
                it.next().b(jcVar);
            }
            jcVar.e();
            jcVar.b();
        }
        if (this.f507a != null && c()) {
            jcVar.a(c);
            jcVar.mo504a(this.f507a.a());
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public boolean b() {
        return this.f509a != null;
    }

    public boolean c() {
        return this.f507a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hp)) {
            return m377a((hp) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(");
        sb.append("version:");
        sb.append(this.f506a);
        sb.append(", ");
        sb.append("configItems:");
        List<hr> list = this.f509a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        if (c()) {
            sb.append(", ");
            sb.append("type:");
            hm hmVar = this.f507a;
            if (hmVar == null) {
                sb.append("null");
            } else {
                sb.append(hmVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
