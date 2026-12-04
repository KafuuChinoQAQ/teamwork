package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class ic implements ir<ic, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hg f632a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ht f633a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f634a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f635a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f636a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f639b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f631a = new jh("XmPushActionContainer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4773a = new iz("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4774b = new iz("", (byte) 2, 2);
    private static final iz c = new iz("", (byte) 2, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 11, 6);
    private static final iz g = new iz("", (byte) 12, 7);
    private static final iz h = new iz("", (byte) 12, 8);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f637a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f638a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f640b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ic icVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(icVar.getClass())) {
            return getClass().getName().compareTo(icVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m432a()).compareTo(Boolean.valueOf(icVar.m432a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m432a() && (iA8 = is.a(this.f632a, icVar.f632a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(icVar.c()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (c() && (iA7 = is.a(this.f638a, icVar.f638a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(icVar.d()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (d() && (iA6 = is.a(this.f640b, icVar.f640b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(icVar.e()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (e() && (iA5 = is.a(this.f636a, icVar.f636a)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(icVar.f()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (f() && (iA4 = is.a(this.f635a, icVar.f635a)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(icVar.g()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (g() && (iA3 = is.a(this.f639b, icVar.f639b)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(icVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (h() && (iA2 = is.a(this.f634a, icVar.f634a)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(icVar.i()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!i() || (iA = is.a(this.f633a, icVar.f633a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hg a() {
        return this.f632a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ht m428a() {
        return this.f633a;
    }

    public ic a(hg hgVar) {
        this.f632a = hgVar;
        return this;
    }

    public ic a(ht htVar) {
        this.f633a = htVar;
        return this;
    }

    public ic a(hv hvVar) {
        this.f634a = hvVar;
        return this;
    }

    public ic a(String str) {
        this.f635a = str;
        return this;
    }

    public ic a(ByteBuffer byteBuffer) {
        this.f636a = byteBuffer;
        return this;
    }

    public ic a(boolean z) {
        this.f638a = z;
        m431a(true);
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m429a() {
        return this.f635a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m430a() throws jd {
        if (this.f632a == null) {
            throw new jd("Required field 'action' was not present! Struct: " + toString());
        }
        if (this.f636a == null) {
            throw new jd("Required field 'pushAction' was not present! Struct: " + toString());
        }
        if (this.f634a != null) {
            return;
        }
        throw new jd("Required field 'target' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (!c()) {
                    throw new jd("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                }
                if (d()) {
                    m430a();
                    return;
                }
                throw new jd("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f632a = hg.a(jcVar.mo493a());
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 2) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f638a = jcVar.mo505a();
                        m431a(true);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 2) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f640b = jcVar.mo505a();
                        m435b(true);
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f636a = jcVar.mo501a();
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f635a = jcVar.mo500a();
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f639b = jcVar.mo500a();
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f634a = new hv();
                        this.f634a.a(jcVar);
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 12) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f633a = new ht();
                        this.f633a.a(jcVar);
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
    public void m431a(boolean z) {
        this.f637a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m432a() {
        return this.f632a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m433a(ic icVar) {
        if (icVar == null) {
            return false;
        }
        boolean zM432a = m432a();
        boolean zM432a2 = icVar.m432a();
        if (((zM432a || zM432a2) && (!zM432a || !zM432a2 || !this.f632a.equals(icVar.f632a))) || this.f638a != icVar.f638a || this.f640b != icVar.f640b) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = icVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f636a.equals(icVar.f636a))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = icVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f635a.equals(icVar.f635a))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = icVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f639b.equals(icVar.f639b))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = icVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f634a.m405a(icVar.f634a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = icVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f633a.m397a(icVar.f633a);
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m434a() {
        a(is.a(this.f636a));
        return this.f636a.array();
    }

    public ic b(String str) {
        this.f639b = str;
        return this;
    }

    public ic b(boolean z) {
        this.f640b = z;
        m435b(true);
        return this;
    }

    public String b() {
        return this.f639b;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m430a();
        jcVar.a(f631a);
        if (this.f632a != null) {
            jcVar.a(f4773a);
            jcVar.mo504a(this.f632a.a());
            jcVar.b();
        }
        jcVar.a(f4774b);
        jcVar.a(this.f638a);
        jcVar.b();
        jcVar.a(c);
        jcVar.a(this.f640b);
        jcVar.b();
        if (this.f636a != null) {
            jcVar.a(d);
            jcVar.a(this.f636a);
            jcVar.b();
        }
        if (this.f635a != null && f()) {
            jcVar.a(e);
            jcVar.a(this.f635a);
            jcVar.b();
        }
        if (this.f639b != null && g()) {
            jcVar.a(f);
            jcVar.a(this.f639b);
            jcVar.b();
        }
        if (this.f634a != null) {
            jcVar.a(g);
            this.f634a.b(jcVar);
            jcVar.b();
        }
        if (this.f633a != null && i()) {
            jcVar.a(h);
            this.f633a.b(jcVar);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m435b(boolean z) {
        this.f637a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m436b() {
        return this.f638a;
    }

    public boolean c() {
        return this.f637a.get(0);
    }

    public boolean d() {
        return this.f637a.get(1);
    }

    public boolean e() {
        return this.f636a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ic)) {
            return m433a((ic) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f635a != null;
    }

    public boolean g() {
        return this.f639b != null;
    }

    public boolean h() {
        return this.f634a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f633a != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        hg hgVar = this.f632a;
        if (hgVar == null) {
            sb.append("null");
        } else {
            sb.append(hgVar);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f638a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f640b);
        sb.append(", ");
        sb.append("pushAction:");
        ByteBuffer byteBuffer = this.f636a;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            is.a(byteBuffer, sb);
        }
        if (f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f635a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f639b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("target:");
        hv hvVar = this.f634a;
        if (hvVar == null) {
            sb.append("null");
        } else {
            sb.append(hvVar);
        }
        if (i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            ht htVar = this.f633a;
            if (htVar == null) {
                sb.append("null");
            } else {
                sb.append(htVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
