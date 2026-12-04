package com.umeng.commonsdk.statistics.proto;

import com.umeng.commonsdk.proguard.aa;
import com.umeng.commonsdk.proguard.ac;
import com.umeng.commonsdk.proguard.ad;
import com.umeng.commonsdk.proguard.ae;
import com.umeng.commonsdk.proguard.af;
import com.umeng.commonsdk.proguard.ai;
import com.umeng.commonsdk.proguard.aj;
import com.umeng.commonsdk.proguard.al;
import com.umeng.commonsdk.proguard.an;
import com.umeng.commonsdk.proguard.ao;
import com.umeng.commonsdk.proguard.ap;
import com.umeng.commonsdk.proguard.aq;
import com.umeng.commonsdk.proguard.ar;
import com.umeng.commonsdk.proguard.as;
import com.umeng.commonsdk.proguard.at;
import com.umeng.commonsdk.proguard.au;
import com.umeng.commonsdk.proguard.j;
import com.umeng.commonsdk.proguard.p;
import com.umeng.commonsdk.proguard.q;
import com.umeng.commonsdk.proguard.v;
import com.umeng.commonsdk.proguard.w;
import com.umeng.commonsdk.proguard.x;
import com.umeng.commonsdk.proguard.y;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c implements j<c, e>, Serializable, Cloneable {
    public static final Map<e, v> d;
    private static final long e = -5764118265293965743L;
    private static final an f = new an("IdTracking");
    private static final ad g = new ad("snapshots", ap.k, 1);
    private static final ad h = new ad("journals", ap.m, 2);
    private static final ad i = new ad("checksum", (byte) 11, 3);
    private static final Map<Class<? extends aq>, ar> j = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, com.umeng.commonsdk.statistics.proto.b> f4225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<com.umeng.commonsdk.statistics.proto.a> f4226b;
    public String c;
    private e[] k;

    static {
        j.put(as.class, new b());
        j.put(at.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.SNAPSHOTS, new v("snapshots", (byte) 1, new y(ap.k, new w((byte) 11), new aa((byte) 12, com.umeng.commonsdk.statistics.proto.b.class))));
        enumMap.put(e.JOURNALS, new v("journals", (byte) 2, new x(ap.m, new aa((byte) 12, com.umeng.commonsdk.statistics.proto.a.class))));
        enumMap.put(e.CHECKSUM, new v("checksum", (byte) 2, new w((byte) 11)));
        d = Collections.unmodifiableMap(enumMap);
        v.a(c.class, d);
    }

    public enum e implements q {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");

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
                    return SNAPSHOTS;
                case 2:
                    return JOURNALS;
                case 3:
                    return CHECKSUM;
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

    public c() {
        this.k = new e[]{e.JOURNALS, e.CHECKSUM};
    }

    public c(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this();
        this.f4225a = map;
    }

    public c(c cVar) {
        this.k = new e[]{e.JOURNALS, e.CHECKSUM};
        if (cVar.e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f4225a.entrySet()) {
                map.put(entry.getKey(), new com.umeng.commonsdk.statistics.proto.b(entry.getValue()));
            }
            this.f4225a = map;
        }
        if (cVar.j()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f4226b.iterator();
            while (it.hasNext()) {
                arrayList.add(new com.umeng.commonsdk.statistics.proto.a(it.next()));
            }
            this.f4226b = arrayList;
        }
        if (cVar.m()) {
            this.c = cVar.c;
        }
    }

    @Override // com.umeng.commonsdk.proguard.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c deepCopy() {
        return new c(this);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void clear() {
        this.f4225a = null;
        this.f4226b = null;
        this.c = null;
    }

    public int b() {
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f4225a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public void a(String str, com.umeng.commonsdk.statistics.proto.b bVar) {
        if (this.f4225a == null) {
            this.f4225a = new HashMap();
        }
        this.f4225a.put(str, bVar);
    }

    public Map<String, com.umeng.commonsdk.statistics.proto.b> c() {
        return this.f4225a;
    }

    public c a(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this.f4225a = map;
        return this;
    }

    public void d() {
        this.f4225a = null;
    }

    public boolean e() {
        return this.f4225a != null;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f4225a = null;
    }

    public int f() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f4226b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Iterator<com.umeng.commonsdk.statistics.proto.a> g() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f4226b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    public void a(com.umeng.commonsdk.statistics.proto.a aVar) {
        if (this.f4226b == null) {
            this.f4226b = new ArrayList();
        }
        this.f4226b.add(aVar);
    }

    public List<com.umeng.commonsdk.statistics.proto.a> h() {
        return this.f4226b;
    }

    public c a(List<com.umeng.commonsdk.statistics.proto.a> list) {
        this.f4226b = list;
        return this;
    }

    public void i() {
        this.f4226b = null;
    }

    public boolean j() {
        return this.f4226b != null;
    }

    public void b(boolean z) {
        if (z) {
            return;
        }
        this.f4226b = null;
    }

    public String k() {
        return this.c;
    }

    public c a(String str) {
        this.c = str;
        return this;
    }

    public void l() {
        this.c = null;
    }

    public boolean m() {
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
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f4225a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (j()) {
            sb.append(", ");
            sb.append("journals:");
            List<com.umeng.commonsdk.statistics.proto.a> list = this.f4226b;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.c;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void n() throws p {
        if (this.f4225a != null) {
            return;
        }
        throw new aj("Required field 'snapshots' was not present! Struct: " + toString());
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

    private static class a extends as<c> {
        private a() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(ai aiVar, c cVar) throws p {
            aiVar.j();
            while (true) {
                ad adVarL = aiVar.l();
                if (adVarL.f4072b != 0) {
                    int i = 0;
                    switch (adVarL.c) {
                        case 1:
                            if (adVarL.f4072b == 13) {
                                af afVarN = aiVar.n();
                                cVar.f4225a = new HashMap(afVarN.c * 2);
                                while (i < afVarN.c) {
                                    String strZ = aiVar.z();
                                    com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                                    bVar.read(aiVar);
                                    cVar.f4225a.put(strZ, bVar);
                                    i++;
                                }
                                aiVar.o();
                                cVar.a(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 2:
                            if (adVarL.f4072b == 15) {
                                ae aeVarP = aiVar.p();
                                cVar.f4226b = new ArrayList(aeVarP.f4074b);
                                while (i < aeVarP.f4074b) {
                                    com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                                    aVar.read(aiVar);
                                    cVar.f4226b.add(aVar);
                                    i++;
                                }
                                aiVar.q();
                                cVar.b(true);
                            } else {
                                al.a(aiVar, adVarL.f4072b);
                            }
                            break;
                        case 3:
                            if (adVarL.f4072b == 11) {
                                cVar.c = aiVar.z();
                                cVar.c(true);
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
                    cVar.n();
                    return;
                }
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ai aiVar, c cVar) throws p {
            cVar.n();
            aiVar.a(c.f);
            if (cVar.f4225a != null) {
                aiVar.a(c.g);
                aiVar.a(new af((byte) 11, (byte) 12, cVar.f4225a.size()));
                for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f4225a.entrySet()) {
                    aiVar.a(entry.getKey());
                    entry.getValue().write(aiVar);
                }
                aiVar.e();
                aiVar.c();
            }
            if (cVar.f4226b != null && cVar.j()) {
                aiVar.a(c.h);
                aiVar.a(new ae((byte) 12, cVar.f4226b.size()));
                Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f4226b.iterator();
                while (it.hasNext()) {
                    it.next().write(aiVar);
                }
                aiVar.f();
                aiVar.c();
            }
            if (cVar.c != null && cVar.m()) {
                aiVar.a(c.i);
                aiVar.a(cVar.c);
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
        public C0178c b() {
            return new C0178c();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c$c, reason: collision with other inner class name */
    private static class C0178c extends at<c> {
        private C0178c() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void a(ai aiVar, c cVar) throws p {
            ao aoVar = (ao) aiVar;
            aoVar.a(cVar.f4225a.size());
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f4225a.entrySet()) {
                aoVar.a(entry.getKey());
                entry.getValue().write(aoVar);
            }
            BitSet bitSet = new BitSet();
            if (cVar.j()) {
                bitSet.set(0);
            }
            if (cVar.m()) {
                bitSet.set(1);
            }
            aoVar.a(bitSet, 2);
            if (cVar.j()) {
                aoVar.a(cVar.f4226b.size());
                Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f4226b.iterator();
                while (it.hasNext()) {
                    it.next().write(aoVar);
                }
            }
            if (cVar.m()) {
                aoVar.a(cVar.c);
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        public void b(ai aiVar, c cVar) throws p {
            ao aoVar = (ao) aiVar;
            af afVar = new af((byte) 11, (byte) 12, aoVar.w());
            cVar.f4225a = new HashMap(afVar.c * 2);
            for (int i = 0; i < afVar.c; i++) {
                String strZ = aoVar.z();
                com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                bVar.read(aoVar);
                cVar.f4225a.put(strZ, bVar);
            }
            cVar.a(true);
            BitSet bitSetB = aoVar.b(2);
            if (bitSetB.get(0)) {
                ae aeVar = new ae((byte) 12, aoVar.w());
                cVar.f4226b = new ArrayList(aeVar.f4074b);
                for (int i2 = 0; i2 < aeVar.f4074b; i2++) {
                    com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                    aVar.read(aoVar);
                    cVar.f4226b.add(aVar);
                }
                cVar.b(true);
            }
            if (bitSetB.get(1)) {
                cVar.c = aoVar.z();
                cVar.c(true);
            }
        }
    }
}
