package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.if, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class Cif implements ir<Cif, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f646a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hv f647a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f648a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f649a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f650a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f651a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f652a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f653b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f654b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f655c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f656d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f657e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f658f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f659g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f660h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f661i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f645a = new jh("XmPushActionNotification");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4777a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4778b = new iz("", (byte) 12, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 2, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", com.umeng.commonsdk.proguard.ap.k, 8);
    private static final iz i = new iz("", (byte) 11, 9);
    private static final iz j = new iz("", (byte) 11, 10);
    private static final iz k = new iz("", (byte) 11, 12);
    private static final iz l = new iz("", (byte) 11, 13);
    private static final iz m = new iz("", (byte) 11, 14);
    private static final iz n = new iz("", (byte) 10, 15);
    private static final iz o = new iz("", (byte) 2, 20);

    public Cif() {
        this.f650a = new BitSet(3);
        this.f652a = true;
        this.f654b = false;
    }

    public Cif(String str, boolean z) {
        this();
        this.f653b = str;
        this.f652a = z;
        m445a(true);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Cif cif) {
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
        int iA13;
        int iA14;
        int iA15;
        if (!getClass().equals(cif.getClass())) {
            return getClass().getName().compareTo(cif.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m446a()).compareTo(Boolean.valueOf(cif.m446a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m446a() && (iA15 = is.a(this.f648a, cif.f648a)) != 0) {
            return iA15;
        }
        int iCompareTo2 = Boolean.valueOf(m449b()).compareTo(Boolean.valueOf(cif.m449b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m449b() && (iA14 = is.a(this.f647a, cif.f647a)) != 0) {
            return iA14;
        }
        int iCompareTo3 = Boolean.valueOf(m450c()).compareTo(Boolean.valueOf(cif.m450c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m450c() && (iA13 = is.a(this.f653b, cif.f653b)) != 0) {
            return iA13;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(cif.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA12 = is.a(this.f655c, cif.f655c)) != 0) {
            return iA12;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(cif.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA11 = is.a(this.f656d, cif.f656d)) != 0) {
            return iA11;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(cif.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA10 = is.a(this.f652a, cif.f652a)) != 0) {
            return iA10;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(cif.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA9 = is.a(this.f657e, cif.f657e)) != 0) {
            return iA9;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(cif.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA8 = is.a(this.f651a, cif.f651a)) != 0) {
            return iA8;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(cif.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA7 = is.a(this.f658f, cif.f658f)) != 0) {
            return iA7;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(cif.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA6 = is.a(this.f659g, cif.f659g)) != 0) {
            return iA6;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(cif.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA5 = is.a(this.f660h, cif.f660h)) != 0) {
            return iA5;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(cif.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA4 = is.a(this.f661i, cif.f661i)) != 0) {
            return iA4;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(cif.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA3 = is.a(this.f649a, cif.f649a)) != 0) {
            return iA3;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(cif.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA2 = is.a(this.f646a, cif.f646a)) != 0) {
            return iA2;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(cif.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (!o() || (iA = is.a(this.f654b, cif.f654b)) == 0) {
            return 0;
        }
        return iA;
    }

    public Cif a(String str) {
        this.f653b = str;
        return this;
    }

    public Cif a(ByteBuffer byteBuffer) {
        this.f649a = byteBuffer;
        return this;
    }

    public Cif a(Map<String, String> map) {
        this.f651a = map;
        return this;
    }

    public Cif a(boolean z) {
        this.f652a = z;
        m445a(true);
        return this;
    }

    public Cif a(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
        return this;
    }

    public String a() {
        return this.f653b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m443a() {
        return this.f651a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m444a() throws jd {
        if (this.f653b != null) {
            return;
        }
        throw new jd("Required field 'id' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (f()) {
                    m444a();
                    return;
                }
                throw new jd("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
            }
            short s = izVarMo495a.f810a;
            if (s != 20) {
                switch (s) {
                    case 1:
                        if (izVarMo495a.f4806a == 11) {
                            this.f648a = jcVar.mo500a();
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    case 2:
                        if (izVarMo495a.f4806a == 12) {
                            this.f647a = new hv();
                            this.f647a.a(jcVar);
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    case 3:
                        if (izVarMo495a.f4806a == 11) {
                            this.f653b = jcVar.mo500a();
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    case 4:
                        if (izVarMo495a.f4806a == 11) {
                            this.f655c = jcVar.mo500a();
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    case 5:
                        if (izVarMo495a.f4806a == 11) {
                            this.f656d = jcVar.mo500a();
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    case 6:
                        if (izVarMo495a.f4806a == 2) {
                            this.f652a = jcVar.mo505a();
                            m445a(true);
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    case 7:
                        if (izVarMo495a.f4806a == 11) {
                            this.f657e = jcVar.mo500a();
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    case 8:
                        if (izVarMo495a.f4806a == 13) {
                            jb jbVarMo497a = jcVar.mo497a();
                            this.f651a = new HashMap(jbVarMo497a.f814a * 2);
                            for (int i2 = 0; i2 < jbVarMo497a.f814a; i2++) {
                                this.f651a.put(jcVar.mo500a(), jcVar.mo500a());
                            }
                            jcVar.h();
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    case 9:
                        if (izVarMo495a.f4806a == 11) {
                            this.f658f = jcVar.mo500a();
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    case 10:
                        if (izVarMo495a.f4806a == 11) {
                            this.f659g = jcVar.mo500a();
                        } else {
                            jf.a(jcVar, izVarMo495a.f4806a);
                        }
                        break;
                    default:
                        switch (s) {
                            case 12:
                                if (izVarMo495a.f4806a == 11) {
                                    this.f660h = jcVar.mo500a();
                                } else {
                                    jf.a(jcVar, izVarMo495a.f4806a);
                                }
                                break;
                            case 13:
                                if (izVarMo495a.f4806a == 11) {
                                    this.f661i = jcVar.mo500a();
                                } else {
                                    jf.a(jcVar, izVarMo495a.f4806a);
                                }
                                break;
                            case 14:
                                if (izVarMo495a.f4806a == 11) {
                                    this.f649a = jcVar.mo501a();
                                } else {
                                    jf.a(jcVar, izVarMo495a.f4806a);
                                }
                                break;
                            case 15:
                                if (izVarMo495a.f4806a == 10) {
                                    this.f646a = jcVar.mo494a();
                                    b(true);
                                } else {
                                    jf.a(jcVar, izVarMo495a.f4806a);
                                }
                                break;
                            default:
                                jf.a(jcVar, izVarMo495a.f4806a);
                                break;
                        }
                        break;
                }
            } else if (izVarMo495a.f4806a == 2) {
                this.f654b = jcVar.mo505a();
                c(true);
            } else {
                jf.a(jcVar, izVarMo495a.f4806a);
            }
            jcVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f651a == null) {
            this.f651a = new HashMap();
        }
        this.f651a.put(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m445a(boolean z) {
        this.f650a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m446a() {
        return this.f648a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m447a(Cif cif) {
        if (cif == null) {
            return false;
        }
        boolean zM446a = m446a();
        boolean zM446a2 = cif.m446a();
        if ((zM446a || zM446a2) && !(zM446a && zM446a2 && this.f648a.equals(cif.f648a))) {
            return false;
        }
        boolean zM449b = m449b();
        boolean zM449b2 = cif.m449b();
        if ((zM449b || zM449b2) && !(zM449b && zM449b2 && this.f647a.m405a(cif.f647a))) {
            return false;
        }
        boolean zM450c = m450c();
        boolean zM450c2 = cif.m450c();
        if ((zM450c || zM450c2) && !(zM450c && zM450c2 && this.f653b.equals(cif.f653b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = cif.d();
        if ((zD || zD2) && !(zD && zD2 && this.f655c.equals(cif.f655c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = cif.e();
        if (((zE || zE2) && !(zE && zE2 && this.f656d.equals(cif.f656d))) || this.f652a != cif.f652a) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = cif.g();
        if ((zG || zG2) && !(zG && zG2 && this.f657e.equals(cif.f657e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = cif.h();
        if ((zH || zH2) && !(zH && zH2 && this.f651a.equals(cif.f651a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = cif.i();
        if ((zI || zI2) && !(zI && zI2 && this.f658f.equals(cif.f658f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = cif.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f659g.equals(cif.f659g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = cif.k();
        if ((zK || zK2) && !(zK && zK2 && this.f660h.equals(cif.f660h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = cif.l();
        if ((zL || zL2) && !(zL && zL2 && this.f661i.equals(cif.f661i))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = cif.m();
        if ((zM || zM2) && !(zM && zM2 && this.f649a.equals(cif.f649a))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = cif.n();
        if ((zN || zN2) && !(zN && zN2 && this.f646a == cif.f646a)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = cif.o();
        if (zO || zO2) {
            return zO && zO2 && this.f654b == cif.f654b;
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m448a() {
        a(is.a(this.f649a));
        return this.f649a.array();
    }

    public Cif b(String str) {
        this.f655c = str;
        return this;
    }

    public String b() {
        return this.f655c;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m444a();
        jcVar.a(f645a);
        if (this.f648a != null && m446a()) {
            jcVar.a(f4777a);
            jcVar.a(this.f648a);
            jcVar.b();
        }
        if (this.f647a != null && m449b()) {
            jcVar.a(f4778b);
            this.f647a.b(jcVar);
            jcVar.b();
        }
        if (this.f653b != null) {
            jcVar.a(c);
            jcVar.a(this.f653b);
            jcVar.b();
        }
        if (this.f655c != null && d()) {
            jcVar.a(d);
            jcVar.a(this.f655c);
            jcVar.b();
        }
        if (this.f656d != null && e()) {
            jcVar.a(e);
            jcVar.a(this.f656d);
            jcVar.b();
        }
        jcVar.a(f);
        jcVar.a(this.f652a);
        jcVar.b();
        if (this.f657e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f657e);
            jcVar.b();
        }
        if (this.f651a != null && h()) {
            jcVar.a(h);
            jcVar.a(new jb((byte) 11, (byte) 11, this.f651a.size()));
            for (Map.Entry<String, String> entry : this.f651a.entrySet()) {
                jcVar.a(entry.getKey());
                jcVar.a(entry.getValue());
            }
            jcVar.d();
            jcVar.b();
        }
        if (this.f658f != null && i()) {
            jcVar.a(i);
            jcVar.a(this.f658f);
            jcVar.b();
        }
        if (this.f659g != null && j()) {
            jcVar.a(j);
            jcVar.a(this.f659g);
            jcVar.b();
        }
        if (this.f660h != null && k()) {
            jcVar.a(k);
            jcVar.a(this.f660h);
            jcVar.b();
        }
        if (this.f661i != null && l()) {
            jcVar.a(l);
            jcVar.a(this.f661i);
            jcVar.b();
        }
        if (this.f649a != null && m()) {
            jcVar.a(m);
            jcVar.a(this.f649a);
            jcVar.b();
        }
        if (n()) {
            jcVar.a(n);
            jcVar.a(this.f646a);
            jcVar.b();
        }
        if (o()) {
            jcVar.a(o);
            jcVar.a(this.f654b);
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f650a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m449b() {
        return this.f647a != null;
    }

    public Cif c(String str) {
        this.f656d = str;
        return this;
    }

    public String c() {
        return this.f658f;
    }

    public void c(boolean z) {
        this.f650a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m450c() {
        return this.f653b != null;
    }

    public Cif d(String str) {
        this.f658f = str;
        return this;
    }

    public boolean d() {
        return this.f655c != null;
    }

    public boolean e() {
        return this.f656d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Cif)) {
            return m447a((Cif) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f650a.get(0);
    }

    public boolean g() {
        return this.f657e != null;
    }

    public boolean h() {
        return this.f651a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f658f != null;
    }

    public boolean j() {
        return this.f659g != null;
    }

    public boolean k() {
        return this.f660h != null;
    }

    public boolean l() {
        return this.f661i != null;
    }

    public boolean m() {
        return this.f649a != null;
    }

    public boolean n() {
        return this.f650a.get(1);
    }

    public boolean o() {
        return this.f650a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        if (m446a()) {
            sb.append("debug:");
            String str = this.f648a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m449b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hv hvVar = this.f647a;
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
        String str2 = this.f653b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f655c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f656d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f652a);
        if (g()) {
            sb.append(", ");
            sb.append("payload:");
            String str5 = this.f657e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f651a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f658f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f659g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f660h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        if (l()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f661i;
            if (str9 == null) {
                str9 = "null";
            }
            sb.append(str9);
        }
        if (m()) {
            sb.append(", ");
            sb.append("binaryExtra:");
            ByteBuffer byteBuffer = this.f649a;
            if (byteBuffer == null) {
                sb.append("null");
            } else {
                is.a(byteBuffer, sb);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f646a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("alreadyLogClickInXmq:");
            sb.append(this.f654b);
        }
        sb.append(")");
        return sb.toString();
    }
}
