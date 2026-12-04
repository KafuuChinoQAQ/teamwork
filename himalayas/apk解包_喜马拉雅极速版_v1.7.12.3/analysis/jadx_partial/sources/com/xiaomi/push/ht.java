package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ht implements ir<ht, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f542a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f543a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f544a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f545a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f546a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f547a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f548b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f549b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Map<String, String> f550b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f551c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f552c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public Map<String, String> f553c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f554d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f555e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f541a = new jh("PushMetaInfo");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4754a = new iz("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4755b = new iz("", (byte) 10, 2);
    private static final iz c = new iz("", (byte) 11, 3);
    private static final iz d = new iz("", (byte) 11, 4);
    private static final iz e = new iz("", (byte) 11, 5);
    private static final iz f = new iz("", (byte) 8, 6);
    private static final iz g = new iz("", (byte) 11, 7);
    private static final iz h = new iz("", (byte) 8, 8);
    private static final iz i = new iz("", (byte) 8, 9);
    private static final iz j = new iz("", com.umeng.commonsdk.proguard.ap.k, 10);
    private static final iz k = new iz("", com.umeng.commonsdk.proguard.ap.k, 11);
    private static final iz l = new iz("", (byte) 2, 12);
    private static final iz m = new iz("", com.umeng.commonsdk.proguard.ap.k, 13);

    public ht() {
        this.f545a = new BitSet(5);
        this.f547a = false;
    }

    public ht(ht htVar) {
        this.f545a = new BitSet(5);
        this.f545a.clear();
        this.f545a.or(htVar.f545a);
        if (htVar.m396a()) {
            this.f544a = htVar.f544a;
        }
        this.f543a = htVar.f543a;
        if (htVar.m402c()) {
            this.f549b = htVar.f549b;
        }
        if (htVar.m403d()) {
            this.f552c = htVar.f552c;
        }
        if (htVar.e()) {
            this.f554d = htVar.f554d;
        }
        this.f542a = htVar.f542a;
        if (htVar.g()) {
            this.f555e = htVar.f555e;
        }
        this.f548b = htVar.f548b;
        this.f551c = htVar.f551c;
        if (htVar.j()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : htVar.f546a.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            this.f546a = map;
        }
        if (htVar.k()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry2 : htVar.f550b.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue());
            }
            this.f550b = map2;
        }
        this.f547a = htVar.f547a;
        if (htVar.n()) {
            HashMap map3 = new HashMap();
            for (Map.Entry<String, String> entry3 : htVar.f553c.entrySet()) {
                map3.put(entry3.getKey(), entry3.getValue());
            }
            this.f553c = map3;
        }
    }

    public int a() {
        return this.f542a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ht htVar) {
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
        if (!getClass().equals(htVar.getClass())) {
            return getClass().getName().compareTo(htVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m396a()).compareTo(Boolean.valueOf(htVar.m396a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m396a() && (iA13 = is.a(this.f544a, htVar.f544a)) != 0) {
            return iA13;
        }
        int iCompareTo2 = Boolean.valueOf(m400b()).compareTo(Boolean.valueOf(htVar.m400b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m400b() && (iA12 = is.a(this.f543a, htVar.f543a)) != 0) {
            return iA12;
        }
        int iCompareTo3 = Boolean.valueOf(m402c()).compareTo(Boolean.valueOf(htVar.m402c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m402c() && (iA11 = is.a(this.f549b, htVar.f549b)) != 0) {
            return iA11;
        }
        int iCompareTo4 = Boolean.valueOf(m403d()).compareTo(Boolean.valueOf(htVar.m403d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m403d() && (iA10 = is.a(this.f552c, htVar.f552c)) != 0) {
            return iA10;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(htVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA9 = is.a(this.f554d, htVar.f554d)) != 0) {
            return iA9;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(htVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA8 = is.a(this.f542a, htVar.f542a)) != 0) {
            return iA8;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(htVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA7 = is.a(this.f555e, htVar.f555e)) != 0) {
            return iA7;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(htVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA6 = is.a(this.f548b, htVar.f548b)) != 0) {
            return iA6;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(htVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA5 = is.a(this.f551c, htVar.f551c)) != 0) {
            return iA5;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(htVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA4 = is.a(this.f546a, htVar.f546a)) != 0) {
            return iA4;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(htVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA3 = is.a(this.f550b, htVar.f550b)) != 0) {
            return iA3;
        }
        int iCompareTo12 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(htVar.m()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m() && (iA2 = is.a(this.f547a, htVar.f547a)) != 0) {
            return iA2;
        }
        int iCompareTo13 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(htVar.n()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (!n() || (iA = is.a(this.f553c, htVar.f553c)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m391a() {
        return this.f543a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ht m392a() {
        return new ht(this);
    }

    public ht a(int i2) {
        this.f542a = i2;
        b(true);
        return this;
    }

    public ht a(String str) {
        this.f544a = str;
        return this;
    }

    public ht a(Map<String, String> map) {
        this.f546a = map;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m393a() {
        return this.f544a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m394a() {
        return this.f546a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m395a() throws jd {
        if (this.f544a != null) {
            return;
        }
        throw new jd("Required field 'id' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (m400b()) {
                    m395a();
                    return;
                }
                throw new jd("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            int i2 = 0;
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f544a = jcVar.mo500a();
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 10) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f543a = jcVar.mo494a();
                        a(true);
                    }
                    break;
                case 3:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f549b = jcVar.mo500a();
                    }
                    break;
                case 4:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f552c = jcVar.mo500a();
                    }
                    break;
                case 5:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f554d = jcVar.mo500a();
                    }
                    break;
                case 6:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f542a = jcVar.mo493a();
                        b(true);
                    }
                    break;
                case 7:
                    if (izVarMo495a.f4806a != 11) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f555e = jcVar.mo500a();
                    }
                    break;
                case 8:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f548b = jcVar.mo493a();
                        c(true);
                    }
                    break;
                case 9:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f551c = jcVar.mo493a();
                        d(true);
                    }
                    break;
                case 10:
                    if (izVarMo495a.f4806a != 13) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        jb jbVarMo497a = jcVar.mo497a();
                        this.f546a = new HashMap(jbVarMo497a.f814a * 2);
                        while (i2 < jbVarMo497a.f814a) {
                            this.f546a.put(jcVar.mo500a(), jcVar.mo500a());
                            i2++;
                        }
                        jcVar.h();
                    }
                    break;
                case 11:
                    if (izVarMo495a.f4806a != 13) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        jb jbVarMo497a2 = jcVar.mo497a();
                        this.f550b = new HashMap(jbVarMo497a2.f814a * 2);
                        while (i2 < jbVarMo497a2.f814a) {
                            this.f550b.put(jcVar.mo500a(), jcVar.mo500a());
                            i2++;
                        }
                        jcVar.h();
                    }
                    break;
                case 12:
                    if (izVarMo495a.f4806a != 2) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f547a = jcVar.mo505a();
                        e(true);
                    }
                    break;
                case 13:
                    if (izVarMo495a.f4806a != 13) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        jb jbVarMo497a3 = jcVar.mo497a();
                        this.f553c = new HashMap(jbVarMo497a3.f814a * 2);
                        while (i2 < jbVarMo497a3.f814a) {
                            this.f553c.put(jcVar.mo500a(), jcVar.mo500a());
                            i2++;
                        }
                        jcVar.h();
                    }
                    break;
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
            }
            jcVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f546a == null) {
            this.f546a = new HashMap();
        }
        this.f546a.put(str, str2);
    }

    public void a(boolean z) {
        this.f545a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m396a() {
        return this.f544a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m397a(ht htVar) {
        if (htVar == null) {
            return false;
        }
        boolean zM396a = m396a();
        boolean zM396a2 = htVar.m396a();
        if (((zM396a || zM396a2) && !(zM396a && zM396a2 && this.f544a.equals(htVar.f544a))) || this.f543a != htVar.f543a) {
            return false;
        }
        boolean zM402c = m402c();
        boolean zM402c2 = htVar.m402c();
        if ((zM402c || zM402c2) && !(zM402c && zM402c2 && this.f549b.equals(htVar.f549b))) {
            return false;
        }
        boolean zM403d = m403d();
        boolean zM403d2 = htVar.m403d();
        if ((zM403d || zM403d2) && !(zM403d && zM403d2 && this.f552c.equals(htVar.f552c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = htVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f554d.equals(htVar.f554d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = htVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f542a == htVar.f542a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = htVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f555e.equals(htVar.f555e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = htVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f548b == htVar.f548b)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = htVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f551c == htVar.f551c)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = htVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f546a.equals(htVar.f546a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = htVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f550b.equals(htVar.f550b))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = htVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f547a == htVar.f547a)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = htVar.n();
        if (zN || zN2) {
            return zN && zN2 && this.f553c.equals(htVar.f553c);
        }
        return true;
    }

    public int b() {
        return this.f548b;
    }

    public ht b(int i2) {
        this.f548b = i2;
        c(true);
        return this;
    }

    public ht b(String str) {
        this.f549b = str;
        return this;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m398b() {
        return this.f549b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public Map<String, String> m399b() {
        return this.f550b;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m395a();
        jcVar.a(f541a);
        if (this.f544a != null) {
            jcVar.a(f4754a);
            jcVar.a(this.f544a);
            jcVar.b();
        }
        jcVar.a(f4755b);
        jcVar.a(this.f543a);
        jcVar.b();
        if (this.f549b != null && m402c()) {
            jcVar.a(c);
            jcVar.a(this.f549b);
            jcVar.b();
        }
        if (this.f552c != null && m403d()) {
            jcVar.a(d);
            jcVar.a(this.f552c);
            jcVar.b();
        }
        if (this.f554d != null && e()) {
            jcVar.a(e);
            jcVar.a(this.f554d);
            jcVar.b();
        }
        if (f()) {
            jcVar.a(f);
            jcVar.mo504a(this.f542a);
            jcVar.b();
        }
        if (this.f555e != null && g()) {
            jcVar.a(g);
            jcVar.a(this.f555e);
            jcVar.b();
        }
        if (h()) {
            jcVar.a(h);
            jcVar.mo504a(this.f548b);
            jcVar.b();
        }
        if (i()) {
            jcVar.a(i);
            jcVar.mo504a(this.f551c);
            jcVar.b();
        }
        if (this.f546a != null && j()) {
            jcVar.a(j);
            jcVar.a(new jb((byte) 11, (byte) 11, this.f546a.size()));
            for (Map.Entry<String, String> entry : this.f546a.entrySet()) {
                jcVar.a(entry.getKey());
                jcVar.a(entry.getValue());
            }
            jcVar.d();
            jcVar.b();
        }
        if (this.f550b != null && k()) {
            jcVar.a(k);
            jcVar.a(new jb((byte) 11, (byte) 11, this.f550b.size()));
            for (Map.Entry<String, String> entry2 : this.f550b.entrySet()) {
                jcVar.a(entry2.getKey());
                jcVar.a(entry2.getValue());
            }
            jcVar.d();
            jcVar.b();
        }
        if (m()) {
            jcVar.a(l);
            jcVar.a(this.f547a);
            jcVar.b();
        }
        if (this.f553c != null && n()) {
            jcVar.a(m);
            jcVar.a(new jb((byte) 11, (byte) 11, this.f553c.size()));
            for (Map.Entry<String, String> entry3 : this.f553c.entrySet()) {
                jcVar.a(entry3.getKey());
                jcVar.a(entry3.getValue());
            }
            jcVar.d();
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(String str, String str2) {
        if (this.f550b == null) {
            this.f550b = new HashMap();
        }
        this.f550b.put(str, str2);
    }

    public void b(boolean z) {
        this.f545a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m400b() {
        return this.f545a.get(0);
    }

    public int c() {
        return this.f551c;
    }

    public ht c(int i2) {
        this.f551c = i2;
        d(true);
        return this;
    }

    public ht c(String str) {
        this.f552c = str;
        return this;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m401c() {
        return this.f552c;
    }

    public void c(boolean z) {
        this.f545a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m402c() {
        return this.f549b != null;
    }

    public ht d(String str) {
        this.f554d = str;
        return this;
    }

    public String d() {
        return this.f554d;
    }

    public void d(boolean z) {
        this.f545a.set(3, z);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m403d() {
        return this.f552c != null;
    }

    public void e(boolean z) {
        this.f545a.set(4, z);
    }

    public boolean e() {
        return this.f554d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ht)) {
            return m397a((ht) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f545a.get(1);
    }

    public boolean g() {
        return this.f555e != null;
    }

    public boolean h() {
        return this.f545a.get(2);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f545a.get(3);
    }

    public boolean j() {
        return this.f546a != null;
    }

    public boolean k() {
        return this.f550b != null;
    }

    public boolean l() {
        return this.f547a;
    }

    public boolean m() {
        return this.f545a.get(4);
    }

    public boolean n() {
        return this.f553c != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(");
        sb.append("id:");
        String str = this.f544a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f543a);
        if (m402c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f549b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        if (m403d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f552c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f554d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f542a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f555e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f548b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f551c);
        }
        if (j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f546a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f550b;
            if (map2 == null) {
                sb.append("null");
            } else {
                sb.append(map2);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f547a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f553c;
            if (map3 == null) {
                sb.append("null");
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
