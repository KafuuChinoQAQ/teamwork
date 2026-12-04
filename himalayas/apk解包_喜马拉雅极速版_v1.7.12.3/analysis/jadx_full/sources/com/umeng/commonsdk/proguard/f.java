package com.umeng.commonsdk.proguard;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f implements j<f, e>, Serializable, Cloneable {
    private static final int A = 2;
    private static final int B = 3;
    public static final Map<e, v> k;
    private static final long l = 420342210744516016L;
    private static final an m = new an("UMEnvelope");
    private static final ad n = new ad(com.ximalaya.ting.android.hybridview.e.a.cHK, (byte) 11, 1);
    private static final ad o = new ad("address", (byte) 11, 2);
    private static final ad p = new ad(com.ximalaya.ting.android.hybridview.e.a.a.cIe, (byte) 11, 3);
    private static final ad q = new ad("serial_num", (byte) 8, 4);
    private static final ad r = new ad("ts_secs", (byte) 8, 5);
    private static final ad s = new ad("length", (byte) 8, 6);
    private static final ad t = new ad("entity", (byte) 11, 7);
    private static final ad u = new ad("guid", (byte) 11, 8);
    private static final ad v = new ad("checksum", (byte) 11, 9);
    private static final ad w = new ad("codex", (byte) 8, 10);
    private static final Map<Class<? extends aq>, ar> x = new HashMap();
    private static final int y = 0;
    private static final int z = 1;
    private byte C;
    private e[] D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4105b;
    public String c;
    public int d;
    public int e;
    public int f;
    public ByteBuffer g;
    public String h;
    public String i;
    public int j;

    static {
        x.put(as.class, new b());
        x.put(at.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.VERSION, new v(com.ximalaya.ting.android.hybridview.e.a.cHK, (byte) 1, new w((byte) 11)));
        enumMap.put(e.ADDRESS, new v("address", (byte) 1, new w((byte) 11)));
        enumMap.put(e.SIGNATURE, new v(com.ximalaya.ting.android.hybridview.e.a.a.cIe, (byte) 1, new w((byte) 11)));
        enumMap.put(e.SERIAL_NUM, new v("serial_num", (byte) 1, new w((byte) 8)));
        enumMap.put(e.TS_SECS, new v("ts_secs", (byte) 1, new w((byte) 8)));
        enumMap.put(e.LENGTH, new v("length", (byte) 1, new w((byte) 8)));
        enumMap.put(e.ENTITY, new v("entity", (byte) 1, new w((byte) 11, true)));
        enumMap.put(e.GUID, new v("guid", (byte) 1, new w((byte) 11)));
        enumMap.put(e.CHECKSUM, new v("checksum", (byte) 1, new w((byte) 11)));
        enumMap.put(e.CODEX, new v("codex", (byte) 2, new w((byte) 8)));
        k = Collections.unmodifiableMap(enumMap);
        v.a(f.class, k);
    }

    public enum e implements q {
        VERSION(1, com.ximalaya.ting.android.hybridview.e.a.cHK),
        ADDRESS(2, "address"),
        SIGNATURE(3, com.ximalaya.ting.android.hybridview.e.a.a.cIe),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");

        private static final Map<String, e> k = new HashMap();
        private final short l;
        private final String m;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                k.put(eVar.b(), eVar);
            }
        }

        public static e a(int i) {
            switch (i) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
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
            return k.get(str);
        }

        e(short s, String str) {
            this.l = s;
            this.m = str;
        }

        @Override // com.umeng.commonsdk.proguard.q
        public short a() {
            return this.l;
        }

        @Override // com.umeng.commonsdk.proguard.q
        public String b() {
            return this.m;
        }
    }

    public f() {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
    }

    public f(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f4104a = str;
        this.f4105b = str2;
        this.c = str3;
        this.d = i;
        d(true);
        this.e = i2;
        e(true);
        this.f = i3;
        f(true);
        this.g = byteBuffer;
        this.h = str4;
        this.i = str5;
    }

    public f(f fVar) {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
        this.C = fVar.C;
        if (fVar.d()) {
            this.f4104a = fVar.f4104a;
        }
        if (fVar.g()) {
            this.f4105b = fVar.f4105b;
        }
        if (fVar.j()) {
            this.c = fVar.c;
        }
        this.d = fVar.d;
        this.e = fVar.e;
        this.f = fVar.f;
        if (fVar.w()) {
            this.g = k.d(fVar.g);
        }
        if (fVar.z()) {
            this.h = fVar.h;
        }
        if (fVar.C()) {
            this.i = fVar.i;
        }
        this.j = fVar.j;
    }

    @Override // com.umeng.commonsdk.proguard.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f deepCopy() {
        return new f(this);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void clear() {
        this.f4104a = null;
        this.f4105b = null;
        this.c = null;
        d(false);
        this.d = 0;
        e(false);
        this.e = 0;
        f(false);
        this.f = 0;
        this.g = null;
        this.h = null;
        this.i = null;
        j(false);
        this.j = 0;
    }

    public String b() {
        return this.f4104a;
    }

    public f a(String str) {
        this.f4104a = str;
        return this;
    }

    public void c() {
        this.f4104a = null;
    }

    public boolean d() {
        return this.f4104a != null;
    }

    public void a(boolean z2) {
        if (z2) {
            return;
        }
        this.f4104a = null;
    }

    public String e() {
        return this.f4105b;
    }

    public f b(String str) {
        this.f4105b = str;
        return this;
    }

    public void f() {
        this.f4105b = null;
    }

    public boolean g() {
        return this.f4105b != null;
    }

    public void b(boolean z2) {
        if (z2) {
            return;
        }
        this.f4105b = null;
    }

    public String h() {
        return this.c;
    }

    public f c(String str) {
        this.c = str;
        return this;
    }

    public void i() {
        this.c = null;
    }

    public boolean j() {
        return this.c != null;
    }

    public void c(boolean z2) {
        if (z2) {
            return;
        }
        this.c = null;
    }

    public int k() {
        return this.d;
    }

    public f a(int i) {
        this.d = i;
        d(true);
        return this;
    }

    public void l() {
        this.C = g.b(this.C, 0);
    }

    public boolean m() {
        return g.a(this.C, 0);
    }

    public void d(boolean z2) {
        this.C = g.a(this.C, 0, z2);
    }

    public int n() {
        return this.e;
    }

    public f b(int i) {
        this.e = i;
        e(true);
        return this;
    }

    public void o() {
        this.C = g.b(this.C, 1);
    }

    public boolean p() {
        return g.a(this.C, 1);
    }

    public void e(boolean z2) {
        this.C = g.a(this.C, 1, z2);
    }

    public int q() {
        return this.f;
    }

    public f c(int i) {
        this.f = i;
        f(true);
        return this;
    }

    public void r() {
        this.C = g.b(this.C, 2);
    }

    public boolean s() {
        return g.a(this.C, 2);
    }

    public void f(boolean z2) {
        this.C = g.a(this.C, 2, z2);
    }

    public byte[] t() {
        a(k.c(this.g));
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public ByteBuffer u() {
        return this.g;
    }

    public f a(byte[] bArr) {
        a(bArr == null ? (ByteBuffer) null : ByteBuffer.wrap(bArr));
        return this;
    }

    public f a(ByteBuffer byteBuffer) {
        this.g = byteBuffer;
        return this;
    }

    public void v() {
        this.g = null;
    }

    public boolean w() {
        return this.g != null;
    }

    public void g(boolean z2) {
        if (z2) {
            return;
        }
        this.g = null;
    }

    public String x() {
        return this.h;
    }

    public f d(String str) {
        this.h = str;
        return this;
    }

    public void y() {
        this.h = null;
    }

    public boolean z() {
        return this.h != null;
    }

    public void h(boolean z2) {
        if (z2) {
            return;
        }
        this.h = null;
    }

    public String A() {
        return this.i;
    }

    public f e(String str) {
        this.i = str;
        return this;
    }

    public void B() {
        this.i = null;
    }

    public boolean C() {
        return this.i != null;
    }

    public void i(boolean z2) {
        if (z2) {
            return;
        }
        this.i = null;
    }

    public int D() {
        return this.j;
    }

    public f d(int i) {
        this.j = i;
        j(true);
        return this;
    }

    public void E() {
        this.C = g.b(this.C, 3);
    }

    public boolean F() {
        return g.a(this.C, 3);
    }

    public void j(boolean z2) {
        this.C = g.a(this.C, 3, z2);
    }

    @Override // com.umeng.commonsdk.proguard.j
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i) {
        return e.a(i);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void read(ai aiVar) throws p {
        x.get(aiVar.D()).b().b(aiVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void write(ai aiVar) throws p {
        x.get(aiVar.D()).b().a(aiVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f4104a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f4105b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            k.a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.j);
        }
        sb.append(")");
        return sb.toString();
    }

    public void G() throws p {
        if (this.f4104a == null) {
            throw new aj("Required field 'version' was not present! Struct: " + toString());
        }
        if (this.f4105b == null) {
            throw new aj("Required field 'address' was not present! Struct: " + toString());
        }
        if (this.c == null) {
            throw new aj("Required field 'signature' was not present! Struct: " + toString());
        }
        if (this.g == null) {
            throw new aj("Required field 'entity' was not present! Struct: " + toString());
        }
        if (this.h == null) {
            throw new aj("Required field 'guid' was not present! Struct: " + toString());
        }
        if (this.i != null) {
            return;
        }
        throw new aj("Required field 'checksum' was not present! Struct: " + toString());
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
            this.C = (byte) 0;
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
        public a b() {
            return new a();
        }
    }

    private static class a extends as<f> {
        private a() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(ai aiVar, f fVar) throws p {
            aiVar.j();
            while (true) {
                ad adVarL = aiVar.l();
                if (adVarL.f4072b != 0) {
                    switch (adVarL.c) {
                        case 1:
                            if (adVarL.f4072b == 11) {
                                fVar.f4104a = aiVar.z();
                                fVar.a(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 2:
                            if (adVarL.f4072b == 11) {
                                fVar.f4105b = aiVar.z();
                                fVar.b(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 3:
                            if (adVarL.f4072b == 11) {
                                fVar.c = aiVar.z();
                                fVar.c(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 4:
                            if (adVarL.f4072b == 8) {
                                fVar.d = aiVar.w();
                                fVar.d(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 5:
                            if (adVarL.f4072b == 8) {
                                fVar.e = aiVar.w();
                                fVar.e(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 6:
                            if (adVarL.f4072b == 8) {
                                fVar.f = aiVar.w();
                                fVar.f(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 7:
                            if (adVarL.f4072b == 11) {
                                fVar.g = aiVar.A();
                                fVar.g(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 8:
                            if (adVarL.f4072b == 11) {
                                fVar.h = aiVar.z();
                                fVar.h(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 9:
                            if (adVarL.f4072b == 11) {
                                fVar.i = aiVar.z();
                                fVar.i(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 10:
                            if (adVarL.f4072b == 8) {
                                fVar.j = aiVar.w();
                                fVar.j(true);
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
                    if (!fVar.m()) {
                        throw new aj("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    }
                    if (!fVar.p()) {
                        throw new aj("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    }
                    if (!fVar.s()) {
                        throw new aj("Required field 'length' was not found in serialized data! Struct: " + toString());
                    }
                    fVar.G();
                    return;
                }
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ai aiVar, f fVar) throws p {
            fVar.G();
            aiVar.a(f.m);
            if (fVar.f4104a != null) {
                aiVar.a(f.n);
                aiVar.a(fVar.f4104a);
                aiVar.c();
            }
            if (fVar.f4105b != null) {
                aiVar.a(f.o);
                aiVar.a(fVar.f4105b);
                aiVar.c();
            }
            if (fVar.c != null) {
                aiVar.a(f.p);
                aiVar.a(fVar.c);
                aiVar.c();
            }
            aiVar.a(f.q);
            aiVar.a(fVar.d);
            aiVar.c();
            aiVar.a(f.r);
            aiVar.a(fVar.e);
            aiVar.c();
            aiVar.a(f.s);
            aiVar.a(fVar.f);
            aiVar.c();
            if (fVar.g != null) {
                aiVar.a(f.t);
                aiVar.a(fVar.g);
                aiVar.c();
            }
            if (fVar.h != null) {
                aiVar.a(f.u);
                aiVar.a(fVar.h);
                aiVar.c();
            }
            if (fVar.i != null) {
                aiVar.a(f.v);
                aiVar.a(fVar.i);
                aiVar.c();
            }
            if (fVar.F()) {
                aiVar.a(f.w);
                aiVar.a(fVar.j);
                aiVar.c();
            }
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

    private static class c extends at<f> {
        private c() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void a(ai aiVar, f fVar) throws p {
            ao aoVar = (ao) aiVar;
            aoVar.a(fVar.f4104a);
            aoVar.a(fVar.f4105b);
            aoVar.a(fVar.c);
            aoVar.a(fVar.d);
            aoVar.a(fVar.e);
            aoVar.a(fVar.f);
            aoVar.a(fVar.g);
            aoVar.a(fVar.h);
            aoVar.a(fVar.i);
            BitSet bitSet = new BitSet();
            if (fVar.F()) {
                bitSet.set(0);
            }
            aoVar.a(bitSet, 1);
            if (fVar.F()) {
                aoVar.a(fVar.j);
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void b(ai aiVar, f fVar) throws p {
            ao aoVar = (ao) aiVar;
            fVar.f4104a = aoVar.z();
            fVar.a(true);
            fVar.f4105b = aoVar.z();
            fVar.b(true);
            fVar.c = aoVar.z();
            fVar.c(true);
            fVar.d = aoVar.w();
            fVar.d(true);
            fVar.e = aoVar.w();
            fVar.e(true);
            fVar.f = aoVar.w();
            fVar.f(true);
            fVar.g = aoVar.A();
            fVar.g(true);
            fVar.h = aoVar.z();
            fVar.h(true);
            fVar.i = aoVar.z();
            fVar.i(true);
            if (aoVar.b(1).get(0)) {
                fVar.j = aoVar.w();
                fVar.j(true);
            }
        }
    }
}
