package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ee {

    public static final class a extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f276a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f278b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f280c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f282d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f284e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f285f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4609a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private long f274a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f275a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f277b = "";

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f279c = "";

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f281d = "";

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private String f283e = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4610b = 1;
        private int c = 0;
        private int d = 0;
        private String f = "";
        private int e = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.e < 0) {
                b();
            }
            return this.e;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public long m209a() {
            return this.f274a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public a m210a() {
            this.f285f = false;
            this.f281d = "";
            return this;
        }

        public a a(int i) {
            this.f276a = true;
            this.f4609a = i;
            return this;
        }

        public a a(long j) {
            this.f278b = true;
            this.f274a = j;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                switch (iM113a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.m122b());
                        break;
                    case 16:
                        a(bVar.m123b());
                        break;
                    case 26:
                        a(bVar.m116a());
                        break;
                    case 34:
                        b(bVar.m116a());
                        break;
                    case 42:
                        c(bVar.m116a());
                        break;
                    case 50:
                        d(bVar.m116a());
                        break;
                    case 58:
                        e(bVar.m116a());
                        break;
                    case 64:
                        b(bVar.m122b());
                        break;
                    case 72:
                        c(bVar.m122b());
                        break;
                    case 80:
                        d(bVar.m122b());
                        break;
                    case 90:
                        f(bVar.m116a());
                        break;
                    default:
                        if (!a(bVar, iM113a)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        public a a(String str) {
            this.f280c = true;
            this.f275a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m211a() {
            return this.f275a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m212a()) {
                cVar.m144a(1, c());
            }
            if (m214b()) {
                cVar.m158b(2, m209a());
            }
            if (m216c()) {
                cVar.m148a(3, m211a());
            }
            if (m218d()) {
                cVar.m148a(4, m213b());
            }
            if (m220e()) {
                cVar.m148a(5, m215c());
            }
            if (m222f()) {
                cVar.m148a(6, m217d());
            }
            if (g()) {
                cVar.m148a(7, m219e());
            }
            if (h()) {
                cVar.m144a(8, d());
            }
            if (i()) {
                cVar.m144a(9, e());
            }
            if (j()) {
                cVar.m144a(10, f());
            }
            if (k()) {
                cVar.m148a(11, m221f());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m212a() {
            return this.f276a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m212a() ? 0 + com.xiaomi.push.c.a(1, c()) : 0;
            if (m214b()) {
                iA += com.xiaomi.push.c.b(2, m209a());
            }
            if (m216c()) {
                iA += com.xiaomi.push.c.a(3, m211a());
            }
            if (m218d()) {
                iA += com.xiaomi.push.c.a(4, m213b());
            }
            if (m220e()) {
                iA += com.xiaomi.push.c.a(5, m215c());
            }
            if (m222f()) {
                iA += com.xiaomi.push.c.a(6, m217d());
            }
            if (g()) {
                iA += com.xiaomi.push.c.a(7, m219e());
            }
            if (h()) {
                iA += com.xiaomi.push.c.a(8, d());
            }
            if (i()) {
                iA += com.xiaomi.push.c.a(9, e());
            }
            if (j()) {
                iA += com.xiaomi.push.c.a(10, f());
            }
            if (k()) {
                iA += com.xiaomi.push.c.a(11, m221f());
            }
            this.e = iA;
            return iA;
        }

        public a b(int i) {
            this.h = true;
            this.f4610b = i;
            return this;
        }

        public a b(String str) {
            this.f282d = true;
            this.f277b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m213b() {
            return this.f277b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m214b() {
            return this.f278b;
        }

        public int c() {
            return this.f4609a;
        }

        public a c(int i) {
            this.i = true;
            this.c = i;
            return this;
        }

        public a c(String str) {
            this.f284e = true;
            this.f279c = str;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m215c() {
            return this.f279c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m216c() {
            return this.f280c;
        }

        public int d() {
            return this.f4610b;
        }

        public a d(int i) {
            this.j = true;
            this.d = i;
            return this;
        }

        public a d(String str) {
            this.f285f = true;
            this.f281d = str;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m217d() {
            return this.f281d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m218d() {
            return this.f282d;
        }

        public int e() {
            return this.c;
        }

        public a e(String str) {
            this.g = true;
            this.f283e = str;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m219e() {
            return this.f283e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m220e() {
            return this.f284e;
        }

        public int f() {
            return this.d;
        }

        public a f(String str) {
            this.k = true;
            this.f = str;
            return this;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public String m221f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m222f() {
            return this.f285f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }

        public boolean k() {
            return this.k;
        }
    }

    public static final class b extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f286a;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f288c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f289d;
        private boolean e;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f287b = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4611a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4612b = 0;
        private int c = 0;
        private int d = -1;

        public static b a(byte[] bArr) {
            return (b) new b().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        public b a(int i) {
            this.f288c = true;
            this.f4611a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public b a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 8) {
                    a(bVar.m119a());
                } else if (iM113a == 24) {
                    a(bVar.m122b());
                } else if (iM113a == 32) {
                    b(bVar.m122b());
                } else if (iM113a == 40) {
                    c(bVar.m122b());
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        public b a(boolean z) {
            this.f286a = true;
            this.f287b = z;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m224b()) {
                cVar.m149a(1, m223a());
            }
            if (m225c()) {
                cVar.m144a(3, c());
            }
            if (m226d()) {
                cVar.m144a(4, d());
            }
            if (m227e()) {
                cVar.m144a(5, e());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m223a() {
            return this.f287b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m224b() ? 0 + com.xiaomi.push.c.a(1, m223a()) : 0;
            if (m225c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m226d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m227e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            this.d = iA;
            return iA;
        }

        public b b(int i) {
            this.f289d = true;
            this.f4612b = i;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m224b() {
            return this.f286a;
        }

        public int c() {
            return this.f4611a;
        }

        public b c(int i) {
            this.e = true;
            this.c = i;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m225c() {
            return this.f288c;
        }

        public int d() {
            return this.f4612b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m226d() {
            return this.f289d;
        }

        public int e() {
            return this.c;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m227e() {
            return this.e;
        }
    }

    public static final class c extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f291a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f292b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f293c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f294d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f295e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f296f;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f290a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4614b = "";
        private String c = "";
        private String d = "";
        private String e = "";
        private String f = "";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4613a = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f4613a < 0) {
                b();
            }
            return this.f4613a;
        }

        @Override // com.xiaomi.push.e
        public c a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 10) {
                    a(bVar.m116a());
                } else if (iM113a == 18) {
                    b(bVar.m116a());
                } else if (iM113a == 26) {
                    c(bVar.m116a());
                } else if (iM113a == 34) {
                    d(bVar.m116a());
                } else if (iM113a == 42) {
                    e(bVar.m116a());
                } else if (iM113a == 50) {
                    f(bVar.m116a());
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        public c a(String str) {
            this.f291a = true;
            this.f290a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m228a() {
            return this.f290a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m229a()) {
                cVar.m148a(1, m228a());
            }
            if (m231b()) {
                cVar.m148a(2, m230b());
            }
            if (m232c()) {
                cVar.m148a(3, c());
            }
            if (m233d()) {
                cVar.m148a(4, d());
            }
            if (m234e()) {
                cVar.m148a(5, e());
            }
            if (m235f()) {
                cVar.m148a(6, f());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m229a() {
            return this.f291a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m229a() ? 0 + com.xiaomi.push.c.a(1, m228a()) : 0;
            if (m231b()) {
                iA += com.xiaomi.push.c.a(2, m230b());
            }
            if (m232c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m233d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m234e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            if (m235f()) {
                iA += com.xiaomi.push.c.a(6, f());
            }
            this.f4613a = iA;
            return iA;
        }

        public c b(String str) {
            this.f292b = true;
            this.f4614b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m230b() {
            return this.f4614b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m231b() {
            return this.f292b;
        }

        public c c(String str) {
            this.f293c = true;
            this.c = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m232c() {
            return this.f293c;
        }

        public c d(String str) {
            this.f294d = true;
            this.d = str;
            return this;
        }

        public String d() {
            return this.d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m233d() {
            return this.f294d;
        }

        public c e(String str) {
            this.f295e = true;
            this.e = str;
            return this;
        }

        public String e() {
            return this.e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m234e() {
            return this.f295e;
        }

        public c f(String str) {
            this.f296f = true;
            this.f = str;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m235f() {
            return this.f296f;
        }
    }

    public static final class d extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f298a;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f300c;
        private boolean d;
        private boolean e;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f299b = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f297a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4616b = "";
        private String c = "";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4615a = -1;

        public static d a(byte[] bArr) {
            return (d) new d().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f4615a < 0) {
                b();
            }
            return this.f4615a;
        }

        @Override // com.xiaomi.push.e
        public d a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 8) {
                    a(bVar.m119a());
                } else if (iM113a == 18) {
                    a(bVar.m116a());
                } else if (iM113a == 26) {
                    b(bVar.m116a());
                } else if (iM113a == 34) {
                    c(bVar.m116a());
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        public d a(String str) {
            this.f300c = true;
            this.f297a = str;
            return this;
        }

        public d a(boolean z) {
            this.f298a = true;
            this.f299b = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m236a() {
            return this.f297a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m239b()) {
                cVar.m149a(1, m237a());
            }
            if (m240c()) {
                cVar.m148a(2, m236a());
            }
            if (d()) {
                cVar.m148a(3, m238b());
            }
            if (e()) {
                cVar.m148a(4, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m237a() {
            return this.f299b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m239b() ? 0 + com.xiaomi.push.c.a(1, m237a()) : 0;
            if (m240c()) {
                iA += com.xiaomi.push.c.a(2, m236a());
            }
            if (d()) {
                iA += com.xiaomi.push.c.a(3, m238b());
            }
            if (e()) {
                iA += com.xiaomi.push.c.a(4, c());
            }
            this.f4615a = iA;
            return iA;
        }

        public d b(String str) {
            this.d = true;
            this.f4616b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m238b() {
            return this.f4616b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m239b() {
            return this.f298a;
        }

        public d c(String str) {
            this.e = true;
            this.c = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m240c() {
            return this.f300c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.e;
        }
    }

    public static final class e extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f303a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f305b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f307c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f309d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f310e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f311f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4617a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f302a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f304b = "";

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f306c = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4618b = 0;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f308d = "";
        private String e = "";
        private String f = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f301a = null;
        private int c = 0;
        private int d = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m241a() {
            return this.f301a;
        }

        public e a(int i) {
            this.f303a = true;
            this.f4617a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                switch (iM113a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.c());
                        break;
                    case 18:
                        a(bVar.m116a());
                        break;
                    case 26:
                        b(bVar.m116a());
                        break;
                    case 34:
                        c(bVar.m116a());
                        break;
                    case 40:
                        b(bVar.m122b());
                        break;
                    case 50:
                        d(bVar.m116a());
                        break;
                    case 58:
                        e(bVar.m116a());
                        break;
                    case 66:
                        f(bVar.m116a());
                        break;
                    case 74:
                        b bVar2 = new b();
                        bVar.a(bVar2);
                        a(bVar2);
                        break;
                    case 80:
                        c(bVar.m122b());
                        break;
                    default:
                        if (!a(bVar, iM113a)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        public e a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException();
            }
            this.i = true;
            this.f301a = bVar;
            return this;
        }

        public e a(String str) {
            this.f305b = true;
            this.f302a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m242a() {
            return this.f302a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m243a()) {
                cVar.m157b(1, c());
            }
            if (m245b()) {
                cVar.m148a(2, m242a());
            }
            if (m247c()) {
                cVar.m148a(3, m244b());
            }
            if (m249d()) {
                cVar.m148a(4, m246c());
            }
            if (m251e()) {
                cVar.m144a(5, d());
            }
            if (m252f()) {
                cVar.m148a(6, m248d());
            }
            if (g()) {
                cVar.m148a(7, m250e());
            }
            if (h()) {
                cVar.m148a(8, f());
            }
            if (i()) {
                cVar.m147a(9, (com.xiaomi.push.e) m241a());
            }
            if (j()) {
                cVar.m144a(10, e());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m243a() {
            return this.f303a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iB = m243a() ? 0 + com.xiaomi.push.c.b(1, c()) : 0;
            if (m245b()) {
                iB += com.xiaomi.push.c.a(2, m242a());
            }
            if (m247c()) {
                iB += com.xiaomi.push.c.a(3, m244b());
            }
            if (m249d()) {
                iB += com.xiaomi.push.c.a(4, m246c());
            }
            if (m251e()) {
                iB += com.xiaomi.push.c.a(5, d());
            }
            if (m252f()) {
                iB += com.xiaomi.push.c.a(6, m248d());
            }
            if (g()) {
                iB += com.xiaomi.push.c.a(7, m250e());
            }
            if (h()) {
                iB += com.xiaomi.push.c.a(8, f());
            }
            if (i()) {
                iB += com.xiaomi.push.c.a(9, (com.xiaomi.push.e) m241a());
            }
            if (j()) {
                iB += com.xiaomi.push.c.a(10, e());
            }
            this.d = iB;
            return iB;
        }

        public e b(int i) {
            this.f310e = true;
            this.f4618b = i;
            return this;
        }

        public e b(String str) {
            this.f307c = true;
            this.f304b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m244b() {
            return this.f304b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m245b() {
            return this.f305b;
        }

        public int c() {
            return this.f4617a;
        }

        public e c(int i) {
            this.j = true;
            this.c = i;
            return this;
        }

        public e c(String str) {
            this.f309d = true;
            this.f306c = str;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m246c() {
            return this.f306c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m247c() {
            return this.f307c;
        }

        public int d() {
            return this.f4618b;
        }

        public e d(String str) {
            this.f311f = true;
            this.f308d = str;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m248d() {
            return this.f308d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m249d() {
            return this.f309d;
        }

        public int e() {
            return this.c;
        }

        public e e(String str) {
            this.g = true;
            this.e = str;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m250e() {
            return this.e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m251e() {
            return this.f310e;
        }

        public e f(String str) {
            this.h = true;
            this.f = str;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m252f() {
            return this.f311f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }
    }

    public static final class f extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f314a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f315b;
        private boolean c;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f313a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4620b = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f312a = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4619a = -1;

        public static f a(byte[] bArr) {
            return (f) new f().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f4619a < 0) {
                b();
            }
            return this.f4619a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m253a() {
            return this.f312a;
        }

        @Override // com.xiaomi.push.e
        public f a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 10) {
                    a(bVar.m116a());
                } else if (iM113a == 18) {
                    b(bVar.m116a());
                } else if (iM113a == 26) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        public f a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException();
            }
            this.c = true;
            this.f312a = bVar;
            return this;
        }

        public f a(String str) {
            this.f314a = true;
            this.f313a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m254a() {
            return this.f313a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m255a()) {
                cVar.m148a(1, m254a());
            }
            if (m257b()) {
                cVar.m148a(2, m256b());
            }
            if (c()) {
                cVar.m147a(3, (com.xiaomi.push.e) m253a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m255a() {
            return this.f314a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m255a() ? 0 + com.xiaomi.push.c.a(1, m254a()) : 0;
            if (m257b()) {
                iA += com.xiaomi.push.c.a(2, m256b());
            }
            if (c()) {
                iA += com.xiaomi.push.c.a(3, (com.xiaomi.push.e) m253a());
            }
            this.f4619a = iA;
            return iA;
        }

        public f b(String str) {
            this.f315b = true;
            this.f4620b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m256b() {
            return this.f4620b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m257b() {
            return this.f315b;
        }

        public boolean c() {
            return this.c;
        }
    }

    public static final class g extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f317a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f318b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f319c;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f316a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4622b = "";
        private String c = "";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4621a = -1;

        public static g a(byte[] bArr) {
            return (g) new g().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f4621a < 0) {
                b();
            }
            return this.f4621a;
        }

        @Override // com.xiaomi.push.e
        public g a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 10) {
                    a(bVar.m116a());
                } else if (iM113a == 18) {
                    b(bVar.m116a());
                } else if (iM113a == 26) {
                    c(bVar.m116a());
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        public g a(String str) {
            this.f317a = true;
            this.f316a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m258a() {
            return this.f316a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m259a()) {
                cVar.m148a(1, m258a());
            }
            if (m261b()) {
                cVar.m148a(2, m260b());
            }
            if (m262c()) {
                cVar.m148a(3, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m259a() {
            return this.f317a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m259a() ? 0 + com.xiaomi.push.c.a(1, m258a()) : 0;
            if (m261b()) {
                iA += com.xiaomi.push.c.a(2, m260b());
            }
            if (m262c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            this.f4621a = iA;
            return iA;
        }

        public g b(String str) {
            this.f318b = true;
            this.f4622b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m260b() {
            return this.f4622b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m261b() {
            return this.f318b;
        }

        public g c(String str) {
            this.f319c = true;
            this.c = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m262c() {
            return this.f319c;
        }
    }

    public static final class h extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f321a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f322b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4623a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f320a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4624b = -1;

        public static h a(byte[] bArr) {
            return (h) new h().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f4624b < 0) {
                b();
            }
            return this.f4624b;
        }

        public h a(int i) {
            this.f321a = true;
            this.f4623a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public h a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 8) {
                    a(bVar.m122b());
                } else if (iM113a == 18) {
                    a(bVar.m116a());
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        public h a(String str) {
            this.f322b = true;
            this.f320a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m263a() {
            return this.f320a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m264a()) {
                cVar.m144a(1, c());
            }
            if (m265b()) {
                cVar.m148a(2, m263a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m264a() {
            return this.f321a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m264a() ? 0 + com.xiaomi.push.c.a(1, c()) : 0;
            if (m265b()) {
                iA += com.xiaomi.push.c.a(2, m263a());
            }
            this.f4624b = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m265b() {
            return this.f322b;
        }

        public int c() {
            return this.f4623a;
        }
    }

    public static final class i extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f324a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f323a = com.xiaomi.push.a.f4487a;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4625a = -1;

        public static i a(byte[] bArr) {
            return (i) new i().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f4625a < 0) {
                b();
            }
            return this.f4625a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m266a() {
            return this.f323a;
        }

        public i a(com.xiaomi.push.a aVar) {
            this.f324a = true;
            this.f323a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public i a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 10) {
                    a(bVar.m115a());
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m267a()) {
                cVar.m146a(1, m266a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m267a() {
            return this.f324a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m267a() ? 0 + com.xiaomi.push.c.a(1, m266a()) : 0;
            this.f4625a = iA;
            return iA;
        }
    }

    public static final class j extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4627b;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f325a = com.xiaomi.push.a.f4487a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f326a = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4626a = -1;

        public static j a(byte[] bArr) {
            return (j) new j().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f4626a < 0) {
                b();
            }
            return this.f4626a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m268a() {
            return this.f325a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m269a() {
            return this.f326a;
        }

        public j a(com.xiaomi.push.a aVar) {
            this.f327a = true;
            this.f325a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public j a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 10) {
                    a(bVar.m115a());
                } else if (iM113a == 18) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        public j a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException();
            }
            this.f4627b = true;
            this.f326a = bVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m270a()) {
                cVar.m146a(1, m268a());
            }
            if (m271b()) {
                cVar.m147a(2, (com.xiaomi.push.e) m269a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m270a() {
            return this.f327a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m270a() ? 0 + com.xiaomi.push.c.a(1, m268a()) : 0;
            if (m271b()) {
                iA += com.xiaomi.push.c.a(2, (com.xiaomi.push.e) m269a());
            }
            this.f4626a = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m271b() {
            return this.f4627b;
        }
    }

    public static final class k extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f330a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f333b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean g;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f329a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f332b = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private long f328a = 0;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private long f331b = 0;
        private boolean f = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4628a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4629b = -1;

        public static k a(byte[] bArr) {
            return (k) new k().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.f4629b < 0) {
                b();
            }
            return this.f4629b;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public long m272a() {
            return this.f328a;
        }

        public k a(int i) {
            this.g = true;
            this.f4628a = i;
            return this;
        }

        public k a(long j) {
            this.c = true;
            this.f328a = j;
            return this;
        }

        @Override // com.xiaomi.push.e
        public k a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 10) {
                    a(bVar.m116a());
                } else if (iM113a == 18) {
                    b(bVar.m116a());
                } else if (iM113a == 24) {
                    a(bVar.m114a());
                } else if (iM113a == 32) {
                    b(bVar.m114a());
                } else if (iM113a == 40) {
                    a(bVar.m119a());
                } else if (iM113a == 48) {
                    a(bVar.m122b());
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        public k a(String str) {
            this.f330a = true;
            this.f329a = str;
            return this;
        }

        public k a(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m273a() {
            return this.f329a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m274a()) {
                cVar.m148a(1, m273a());
            }
            if (m277b()) {
                cVar.m148a(2, m276b());
            }
            if (m278c()) {
                cVar.m145a(3, m272a());
            }
            if (d()) {
                cVar.m145a(4, m275b());
            }
            if (f()) {
                cVar.m149a(5, e());
            }
            if (g()) {
                cVar.m144a(6, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m274a() {
            return this.f330a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m274a() ? 0 + com.xiaomi.push.c.a(1, m273a()) : 0;
            if (m277b()) {
                iA += com.xiaomi.push.c.a(2, m276b());
            }
            if (m278c()) {
                iA += com.xiaomi.push.c.a(3, m272a());
            }
            if (d()) {
                iA += com.xiaomi.push.c.a(4, m275b());
            }
            if (f()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            if (g()) {
                iA += com.xiaomi.push.c.a(6, c());
            }
            this.f4629b = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public long m275b() {
            return this.f331b;
        }

        public k b(long j) {
            this.d = true;
            this.f331b = j;
            return this;
        }

        public k b(String str) {
            this.f333b = true;
            this.f332b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m276b() {
            return this.f332b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m277b() {
            return this.f333b;
        }

        public int c() {
            return this.f4628a;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m278c() {
            return this.c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }

        public boolean g() {
            return this.g;
        }
    }
}
