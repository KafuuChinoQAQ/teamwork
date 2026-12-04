package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class ho implements ir<ho, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f501a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hi f502a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f503a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f504a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f500a = new jh("DataCollectionItem");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4744a = new iz("", (byte) 10, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4745b = new iz("", (byte) 8, 2);
    private static final iz c = new iz("", (byte) 11, 3);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ho hoVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(hoVar.getClass())) {
            return getClass().getName().compareTo(hoVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m372a()).compareTo(Boolean.valueOf(hoVar.m372a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m372a() && (iA3 = is.a(this.f501a, hoVar.f501a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hoVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = is.a(this.f502a, hoVar.f502a)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hoVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = is.a(this.f503a, hoVar.f503a)) == 0) {
            return 0;
        }
        return iA;
    }

    public ho a(long j) {
        this.f501a = j;
        a(true);
        return this;
    }

    public ho a(hi hiVar) {
        this.f502a = hiVar;
        return this;
    }

    public ho a(String str) {
        this.f503a = str;
        return this;
    }

    public String a() {
        return this.f503a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m371a() throws jd {
        if (this.f502a == null) {
            throw new jd("Required field 'collectionType' was not present! Struct: " + toString());
        }
        if (this.f503a != null) {
            return;
        }
        throw new jd("Required field 'content' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (m372a()) {
                    m371a();
                    return;
                }
                throw new jd("Required field 'collectedAt' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f501a = jcVar.mo494a();
                        a(true);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f502a = hi.a(jcVar.mo493a());
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f503a = jcVar.mo500a();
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
        this.f504a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m372a() {
        return this.f504a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m373a(ho hoVar) {
        if (hoVar == null || this.f501a != hoVar.f501a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hoVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f502a.equals(hoVar.f502a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hoVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f503a.equals(hoVar.f503a);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m371a();
        jcVar.a(f500a);
        jcVar.a(f4744a);
        jcVar.a(this.f501a);
        jcVar.b();
        if (this.f502a != null) {
            jcVar.a(f4745b);
            jcVar.mo504a(this.f502a.a());
            jcVar.b();
        }
        if (this.f503a != null) {
            jcVar.a(c);
            jcVar.a(this.f503a);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public boolean b() {
        return this.f502a != null;
    }

    public boolean c() {
        return this.f503a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ho)) {
            return m373a((ho) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(");
        sb.append("collectedAt:");
        sb.append(this.f501a);
        sb.append(", ");
        sb.append("collectionType:");
        hi hiVar = this.f502a;
        if (hiVar == null) {
            sb.append("null");
        } else {
            sb.append(hiVar);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f503a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
