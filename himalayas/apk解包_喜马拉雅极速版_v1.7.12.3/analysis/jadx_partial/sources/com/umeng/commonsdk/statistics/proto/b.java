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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b implements j<b, e>, Serializable, Cloneable {
    public static final Map<e, v> d;
    private static final long e = -6496538196005191531L;
    private static final an f = new an("IdSnapshot");
    private static final ad g = new ad("identity", (byte) 11, 1);
    private static final ad h = new ad("ts", (byte) 10, 2);
    private static final ad i = new ad(com.ximalaya.ting.android.hybridview.e.a.cHK, (byte) 8, 3);
    private static final Map<Class<? extends aq>, ar> j = new HashMap();
    private static final int k = 0;
    private static final int l = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4222b;
    public int c;
    private byte m;

    static {
        j.put(as.class, new C0177b());
        j.put(at.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.IDENTITY, new v("identity", (byte) 1, new w((byte) 11)));
        enumMap.put(e.TS, new v("ts", (byte) 1, new w((byte) 10)));
        enumMap.put(e.VERSION, new v(com.ximalaya.ting.android.hybridview.e.a.cHK, (byte) 1, new w((byte) 8)));
        d = Collections.unmodifiableMap(enumMap);
        v.a(b.class, d);
    }

    public enum e implements q {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, com.ximalaya.ting.android.hybridview.e.a.cHK);

        private static final Map<String, e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                d.put(eVar.b(), eVar);
            }
        }

        public static e a(int i) {
            switch (i) {
                case 1:
                    return IDENTITY;
                case 2:
                    return TS;
                case 3:
                    return VERSION;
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
            return d.get(str);
        }

        e(short s, String str) {
            this.e = s;
            this.f = str;
        }

        @Override // com.umeng.commonsdk.proguard.q
        public short a() {
            return this.e;
        }

        @Override // com.umeng.commonsdk.proguard.q
        public String b() {
            return this.f;
        }
    }

    public b() {
        this.m = (byte) 0;
    }

    public b(String str, long j2, int i2) {
        this();
        this.f4221a = str;
        this.f4222b = j2;
        b(true);
        this.c = i2;
        c(true);
    }

    public b(b bVar) {
        this.m = (byte) 0;
        this.m = bVar.m;
        if (bVar.d()) {
            this.f4221a = bVar.f4221a;
        }
        this.f4222b = bVar.f4222b;
        this.c = bVar.c;
    }

    @Override // com.umeng.commonsdk.proguard.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b deepCopy() {
        return new b(this);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void clear() {
        this.f4221a = null;
        b(false);
        this.f4222b = 0L;
        c(false);
        this.c = 0;
    }

    public String b() {
        return this.f4221a;
    }

    public b a(String str) {
        this.f4221a = str;
        return this;
    }

    public void c() {
        this.f4221a = null;
    }

    public boolean d() {
        return this.f4221a != null;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f4221a = null;
    }

    public long e() {
        return this.f4222b;
    }

    public b a(long j2) {
        this.f4222b = j2;
        b(true);
        return this;
    }

    public void f() {
        this.m = g.b(this.m, 0);
    }

    public boolean g() {
        return g.a(this.m, 0);
    }

    public void b(boolean z) {
        this.m = g.a(this.m, 0, z);
    }

    public int h() {
        return this.c;
    }

    public b a(int i2) {
        this.c = i2;
        c(true);
        return this;
    }

    public void i() {
        this.m = g.b(this.m, 1);
    }

    public boolean j() {
        return g.a(this.m, 1);
    }

    public void c(boolean z) {
        this.m = g.a(this.m, 1, z);
    }

    @Override // com.umeng.commonsdk.proguard.j
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i2) {
        return e.a(i2);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void read(ai aiVar) throws p {
        j.get(aiVar.D()).b().b(aiVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void write(ai aiVar) throws p {
        j.get(aiVar.D()).b().a(aiVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f4221a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f4222b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }

    public void k() throws p {
        if (this.f4221a != null) {
            return;
        }
        throw new aj("Required field 'identity' was not present! Struct: " + toString());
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
            this.m = (byte) 0;
            read(new ac(new au(objectInputStream)));
        } catch (p e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b$b, reason: collision with other inner class name */
    private static class C0177b implements ar {
        private C0177b() {
        }

        @Override // com.umeng.commonsdk.proguard.ar
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    private static class a extends as<b> {
        private a() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(ai aiVar, b bVar) throws p {
            aiVar.j();
            while (true) {
                ad adVarL = aiVar.l();
                if (adVarL.f4072b != 0) {
                    switch (adVarL.c) {
                        case 1:
                            if (adVarL.f4072b == 11) {
                                bVar.f4221a = aiVar.z();
                                bVar.a(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 2:
                            if (adVarL.f4072b == 10) {
                                bVar.f4222b = aiVar.x();
                                bVar.b(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 3:
                            if (adVarL.f4072b == 8) {
                                bVar.c = aiVar.w();
                                bVar.c(true);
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
                    if (!bVar.g()) {
                        throw new aj("Required field 'ts' was not found in serialized data! Struct: " + toString());
                    }
                    if (!bVar.j()) {
                        throw new aj("Required field 'version' was not found in serialized data! Struct: " + toString());
                    }
                    bVar.k();
                    return;
                }
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ai aiVar, b bVar) throws p {
            bVar.k();
            aiVar.a(b.f);
            if (bVar.f4221a != null) {
                aiVar.a(b.g);
                aiVar.a(bVar.f4221a);
                aiVar.c();
            }
            aiVar.a(b.h);
            aiVar.a(bVar.f4222b);
            aiVar.c();
            aiVar.a(b.i);
            aiVar.a(bVar.c);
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

    private static class c extends at<b> {
        private c() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void a(ai aiVar, b bVar) throws p {
            ao aoVar = (ao) aiVar;
            aoVar.a(bVar.f4221a);
            aoVar.a(bVar.f4222b);
            aoVar.a(bVar.c);
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void b(ai aiVar, b bVar) throws p {
            ao aoVar = (ao) aiVar;
            bVar.f4221a = aoVar.z();
            bVar.a(true);
            bVar.f4222b = aoVar.x();
            bVar.b(true);
            bVar.c = aoVar.w();
            bVar.c(true);
        }
    }
}
