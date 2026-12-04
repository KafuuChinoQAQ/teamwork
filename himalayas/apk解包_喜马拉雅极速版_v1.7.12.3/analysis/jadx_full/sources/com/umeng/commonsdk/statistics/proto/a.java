package com.umeng.commonsdk.statistics.proto;

import com.umeng.commonsdk.proguard.ac;
import com.umeng.commonsdk.proguard.ad;
import com.umeng.commonsdk.proguard.ai;
import com.umeng.commonsdk.proguard.aj;
import com.umeng.commonsdk.proguard.al;
import com.umeng.commonsdk.proguard.an;
import com.umeng.commonsdk.proguard.ao;
import com.umeng.commonsdk.proguard.aq;
import com.umeng.commonsdk.proguard.ar;
import com.umeng.commonsdk.proguard.as;
import com.umeng.commonsdk.proguard.at;
import com.umeng.commonsdk.proguard.au;
import com.umeng.commonsdk.proguard.g;
import com.umeng.commonsdk.proguard.j;
import com.umeng.commonsdk.proguard.p;
import com.umeng.commonsdk.proguard.q;
import com.umeng.commonsdk.proguard.v;
import com.umeng.commonsdk.proguard.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements j<a, e>, Serializable, Cloneable {
    public static final Map<e, v> e;
    private static final long f = 9132678615281394583L;
    private static final an g = new an("IdJournal");
    private static final ad h = new ad("domain", (byte) 11, 1);
    private static final ad i = new ad("old_id", (byte) 11, 2);
    private static final ad j = new ad("new_id", (byte) 11, 3);
    private static final ad k = new ad("ts", (byte) 10, 4);
    private static final Map<Class<? extends aq>, ar> l = new HashMap();
    private static final int m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4218b;
    public String c;
    public long d;
    private byte n;
    private e[] o;

    static {
        l.put(as.class, new b());
        l.put(at.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.DOMAIN, new v("domain", (byte) 1, new w((byte) 11)));
        enumMap.put(e.OLD_ID, new v("old_id", (byte) 2, new w((byte) 11)));
        enumMap.put(e.NEW_ID, new v("new_id", (byte) 1, new w((byte) 11)));
        enumMap.put(e.TS, new v("ts", (byte) 1, new w((byte) 10)));
        e = Collections.unmodifiableMap(enumMap);
        v.a(a.class, e);
    }

    public enum e implements q {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");

        private static final Map<String, e> e = new HashMap();
        private final short f;
        private final String g;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                e.put(eVar.b(), eVar);
            }
        }

        public static e a(int i) {
            switch (i) {
                case 1:
                    return DOMAIN;
                case 2:
                    return OLD_ID;
                case 3:
                    return NEW_ID;
                case 4:
                    return TS;
                default:
                    return null;
            }
        }

        public static e b(int i) {
            e eVarA = a(i);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        public static e a(String str) {
            return e.get(str);
        }

        e(short s, String str) {
            this.f = s;
            this.g = str;
        }

        @Override // com.umeng.commonsdk.proguard.q
        public short a() {
            return this.f;
        }

        @Override // com.umeng.commonsdk.proguard.q
        public String b() {
            return this.g;
        }
    }

    public a() {
        this.n = (byte) 0;
        this.o = new e[]{e.OLD_ID};
    }

    public a(String str, String str2, long j2) {
        this();
        this.f4217a = str;
        this.c = str2;
        this.d = j2;
        d(true);
    }

    public a(a aVar) {
        this.n = (byte) 0;
        this.o = new e[]{e.OLD_ID};
        this.n = aVar.n;
        if (aVar.d()) {
            this.f4217a = aVar.f4217a;
        }
        if (aVar.g()) {
            this.f4218b = aVar.f4218b;
        }
        if (aVar.j()) {
            this.c = aVar.c;
        }
        this.d = aVar.d;
    }

    @Override // com.umeng.commonsdk.proguard.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a deepCopy() {
        return new a(this);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void clear() {
        this.f4217a = null;
        this.f4218b = null;
        this.c = null;
        d(false);
        this.d = 0L;
    }

    public String b() {
        return this.f4217a;
    }

    public a a(String str) {
        this.f4217a = str;
        return this;
    }

    public void c() {
        this.f4217a = null;
    }

    public boolean d() {
        return this.f4217a != null;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f4217a = null;
    }

    public String e() {
        return this.f4218b;
    }

    public a b(String str) {
        this.f4218b = str;
        return this;
    }

    public void f() {
        this.f4218b = null;
    }

    public boolean g() {
        return this.f4218b != null;
    }

    public void b(boolean z) {
        if (z) {
            return;
        }
        this.f4218b = null;
    }

    public String h() {
        return this.c;
    }

    public a c(String str) {
        this.c = str;
        return this;
    }

    public void i() {
        this.c = null;
    }

    public boolean j() {
        return this.c != null;
    }

    public void c(boolean z) {
        if (z) {
            return;
        }
        this.c = null;
    }

    public long k() {
        return this.d;
    }

    public a a(long j2) {
        this.d = j2;
        d(true);
        return this;
    }

    public void l() {
        this.n = g.b(this.n, 0);
    }

    public boolean m() {
        return g.a(this.n, 0);
    }

    public void d(boolean z) {
        this.n = g.a(this.n, 0, z);
    }

    @Override // com.umeng.commonsdk.proguard.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i2) {
        return e.a(i2);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void read(ai aiVar) throws p {
        l.get(aiVar.D()).b().b(aiVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void write(ai aiVar) throws p {
        l.get(aiVar.D()).b().a(aiVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        String str = this.f4217a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (g()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.f4218b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }

    public void n() throws p {
        if (this.f4217a == null) {
            throw new aj("Required field 'domain' was not present! Struct: " + toString());
        }
        if (this.c != null) {
            return;
        }
        throw new aj("Required field 'new_id' was not present! Struct: " + toString());
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new ac(new au(objectOutputStream)));
        } catch (p e2) {
            throw new IOException(e2.getMessage());
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.n = (byte) 0;
            read(new ac(new au(objectInputStream)));
        } catch (p e2) {
            throw new IOException(e2.getMessage());
        }
    }

    private static class b implements ar {
        private b() {
        }

        @Override // com.umeng.commonsdk.proguard.ar
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0176a b() {
            return new C0176a();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a$a, reason: collision with other inner class name */
    private static class C0176a extends as<a> {
        private C0176a() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(ai aiVar, a aVar) throws p {
            aiVar.j();
            while (true) {
                ad adVarL = aiVar.l();
                if (adVarL.f4072b != 0) {
                    switch (adVarL.c) {
                        case 1:
                            if (adVarL.f4072b == 11) {
                                aVar.f4217a = aiVar.z();
                                aVar.a(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 2:
                            if (adVarL.f4072b == 11) {
                                aVar.f4218b = aiVar.z();
                                aVar.b(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 3:
                            if (adVarL.f4072b == 11) {
                                aVar.c = aiVar.z();
                                aVar.c(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 4:
                            if (adVarL.f4072b == 10) {
                                aVar.d = aiVar.x();
                                aVar.d(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        default:
                            al.a(aiVar, adVarL.f4072b);
                            break;
                    }
                    aiVar.m();
                } else {
                    aiVar.k();
                    if (!aVar.m()) {
                        throw new aj("Required field 'ts' was not found in serialized data! Struct: " + toString());
                    }
                    aVar.n();
                    return;
                }
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ai aiVar, a aVar) throws p {
            aVar.n();
            aiVar.a(a.g);
            if (aVar.f4217a != null) {
                aiVar.a(a.h);
                aiVar.a(aVar.f4217a);
                aiVar.c();
            }
            if (aVar.f4218b != null && aVar.g()) {
                aiVar.a(a.i);
                aiVar.a(aVar.f4218b);
                aiVar.c();
            }
            if (aVar.c != null) {
                aiVar.a(a.j);
                aiVar.a(aVar.c);
                aiVar.c();
            }
            aiVar.a(a.k);
            aiVar.a(aVar.d);
            aiVar.c();
            aiVar.d();
            aiVar.b();
        }
    }

    private static class d implements ar {
        private d() {
        }

        @Override // com.umeng.commonsdk.proguard.ar
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    private static class c extends at<a> {
        private c() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void a(ai aiVar, a aVar) throws p {
            ao aoVar = (ao) aiVar;
            aoVar.a(aVar.f4217a);
            aoVar.a(aVar.c);
            aoVar.a(aVar.d);
            BitSet bitSet = new BitSet();
            if (aVar.g()) {
                bitSet.set(0);
            }
            aoVar.a(bitSet, 1);
            if (aVar.g()) {
                aoVar.a(aVar.f4218b);
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void b(ai aiVar, a aVar) throws p {
            ao aoVar = (ao) aiVar;
            aVar.f4217a = aoVar.z();
            aVar.a(true);
            aVar.c = aoVar.z();
            aVar.c(true);
            aVar.d = aoVar.x();
            aVar.d(true);
            if (aoVar.b(1).get(0)) {
                aVar.f4218b = aoVar.z();
                aVar.b(true);
            }
        }
    }
}
