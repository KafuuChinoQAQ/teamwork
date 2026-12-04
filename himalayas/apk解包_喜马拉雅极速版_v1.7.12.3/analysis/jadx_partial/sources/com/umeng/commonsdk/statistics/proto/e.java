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
public class e implements j<e, EnumC0180e>, Serializable, Cloneable {
    public static final Map<EnumC0180e, v> d;
    private static final long e = 7501688097813630241L;
    private static final an f = new an("ImprintValue");
    private static final ad g = new ad("value", (byte) 11, 1);
    private static final ad h = new ad("ts", (byte) 10, 2);
    private static final ad i = new ad("guid", (byte) 11, 3);
    private static final Map<Class<? extends aq>, ar> j = new HashMap();
    private static final int k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4234b;
    public String c;
    private byte l;
    private EnumC0180e[] m;

    static {
        j.put(as.class, new b());
        j.put(at.class, new d());
        EnumMap enumMap = new EnumMap(EnumC0180e.class);
        enumMap.put(EnumC0180e.VALUE, new v("value", (byte) 2, new w((byte) 11)));
        enumMap.put(EnumC0180e.TS, new v("ts", (byte) 1, new w((byte) 10)));
        enumMap.put(EnumC0180e.GUID, new v("guid", (byte) 1, new w((byte) 11)));
        d = Collections.unmodifiableMap(enumMap);
        v.a(e.class, d);
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e$e, reason: collision with other inner class name */
    public enum EnumC0180e implements q {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");

        private static final Map<String, EnumC0180e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            for (EnumC0180e enumC0180e : EnumSet.allOf(EnumC0180e.class)) {
                d.put(enumC0180e.b(), enumC0180e);
            }
        }

        public static EnumC0180e a(int i) {
            switch (i) {
                case 1:
                    return VALUE;
                case 2:
                    return TS;
                case 3:
                    return GUID;
                default:
                    return null;
            }
        }

        public static EnumC0180e b(int i) {
            EnumC0180e enumC0180eA = a(i);
            if (enumC0180eA != null) {
                return enumC0180eA;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        public static EnumC0180e a(String str) {
            return d.get(str);
        }

        EnumC0180e(short s, String str) {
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

    public e() {
        this.l = (byte) 0;
        this.m = new EnumC0180e[]{EnumC0180e.VALUE};
    }

    public e(long j2, String str) {
        this();
        this.f4234b = j2;
        b(true);
        this.c = str;
    }

    public e(e eVar) {
        this.l = (byte) 0;
        this.m = new EnumC0180e[]{EnumC0180e.VALUE};
        this.l = eVar.l;
        if (eVar.d()) {
            this.f4233a = eVar.f4233a;
        }
        this.f4234b = eVar.f4234b;
        if (eVar.j()) {
            this.c = eVar.c;
        }
    }

    @Override // com.umeng.commonsdk.proguard.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e deepCopy() {
        return new e(this);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void clear() {
        this.f4233a = null;
        b(false);
        this.f4234b = 0L;
        this.c = null;
    }

    public String b() {
        return this.f4233a;
    }

    public e a(String str) {
        this.f4233a = str;
        return this;
    }

    public void c() {
        this.f4233a = null;
    }

    public boolean d() {
        return this.f4233a != null;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f4233a = null;
    }

    public long e() {
        return this.f4234b;
    }

    public e a(long j2) {
        this.f4234b = j2;
        b(true);
        return this;
    }

    public void f() {
        this.l = g.b(this.l, 0);
    }

    public boolean g() {
        return g.a(this.l, 0);
    }

    public void b(boolean z) {
        this.l = g.a(this.l, 0, z);
    }

    public String h() {
        return this.c;
    }

    public e b(String str) {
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

    @Override // com.umeng.commonsdk.proguard.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EnumC0180e fieldForId(int i2) {
        return EnumC0180e.a(i2);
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
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (d()) {
            sb.append("value:");
            String str = this.f4233a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.f4234b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    public void k() throws p {
        if (this.c != null) {
            return;
        }
        throw new aj("Required field 'guid' was not present! Struct: " + toString());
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
            this.l = (byte) 0;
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

    private static class a extends as<e> {
        private a() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(ai aiVar, e eVar) throws p {
            aiVar.j();
            while (true) {
                ad adVarL = aiVar.l();
                if (adVarL.f4072b != 0) {
                    switch (adVarL.c) {
                        case 1:
                            if (adVarL.f4072b == 11) {
                                eVar.f4233a = aiVar.z();
                                eVar.a(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 2:
                            if (adVarL.f4072b == 10) {
                                eVar.f4234b = aiVar.x();
                                eVar.b(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 3:
                            if (adVarL.f4072b == 11) {
                                eVar.c = aiVar.z();
                                eVar.c(true);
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
                    if (!eVar.g()) {
                        throw new aj("Required field 'ts' was not found in serialized data! Struct: " + toString());
                    }
                    eVar.k();
                    return;
                }
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ai aiVar, e eVar) throws p {
            eVar.k();
            aiVar.a(e.f);
            if (eVar.f4233a != null && eVar.d()) {
                aiVar.a(e.g);
                aiVar.a(eVar.f4233a);
                aiVar.c();
            }
            aiVar.a(e.h);
            aiVar.a(eVar.f4234b);
            aiVar.c();
            if (eVar.c != null) {
                aiVar.a(e.i);
                aiVar.a(eVar.c);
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

    private static class c extends at<e> {
        private c() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void a(ai aiVar, e eVar) throws p {
            ao aoVar = (ao) aiVar;
            aoVar.a(eVar.f4234b);
            aoVar.a(eVar.c);
            BitSet bitSet = new BitSet();
            if (eVar.d()) {
                bitSet.set(0);
            }
            aoVar.a(bitSet, 1);
            if (eVar.d()) {
                aoVar.a(eVar.f4233a);
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void b(ai aiVar, e eVar) throws p {
            ao aoVar = (ao) aiVar;
            eVar.f4234b = aoVar.x();
            eVar.b(true);
            eVar.c = aoVar.z();
            eVar.c(true);
            if (aoVar.b(1).get(0)) {
                eVar.f4233a = aoVar.z();
                eVar.a(true);
            }
        }
    }
}
