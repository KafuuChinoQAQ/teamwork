package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ed {

    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f271a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f272b;
        private boolean d;
        private boolean e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4607a = 0;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f273c = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4608b = 0;
        private boolean f = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<String> f270a = Collections.emptyList();
        private int c = -1;

        public static a a(byte[] bArr) {
            return (a) new a().a(bArr);
        }

        public static a b(b bVar) {
            return new a().a(bVar);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.c < 0) {
                b();
            }
            return this.c;
        }

        public a a(int i) {
            this.f271a = true;
            this.f4607a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(b bVar) throws d {
            while (true) {
                int iM113a = bVar.m113a();
                if (iM113a == 0) {
                    return this;
                }
                if (iM113a == 8) {
                    a(bVar.c());
                } else if (iM113a == 16) {
                    a(bVar.m119a());
                } else if (iM113a == 24) {
                    b(bVar.m122b());
                } else if (iM113a == 32) {
                    b(bVar.m119a());
                } else if (iM113a == 42) {
                    a(bVar.m116a());
                } else if (!a(bVar, iM113a)) {
                    return this;
                }
            }
        }

        public a a(String str) {
            if (str == null) {
                throw new NullPointerException();
            }
            if (this.f270a.isEmpty()) {
                this.f270a = new ArrayList();
            }
            this.f270a.add(str);
            return this;
        }

        public a a(boolean z) {
            this.f272b = true;
            this.f273c = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public List<String> m203a() {
            return this.f270a;
        }

        @Override // com.xiaomi.push.e
        public void a(c cVar) {
            if (m204a()) {
                cVar.m157b(1, c());
            }
            if (m206c()) {
                cVar.m149a(2, m205b());
            }
            if (m207d()) {
                cVar.m144a(3, d());
            }
            if (f()) {
                cVar.m149a(4, m208e());
            }
            Iterator<String> it = m203a().iterator();
            while (it.hasNext()) {
                cVar.m148a(5, it.next());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m204a() {
            return this.f271a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            int iB = m204a() ? c.b(1, c()) + 0 : 0;
            if (m206c()) {
                iB += c.a(2, m205b());
            }
            if (m207d()) {
                iB += c.a(3, d());
            }
            if (f()) {
                iB += c.a(4, m208e());
            }
            Iterator<String> it = m203a().iterator();
            while (it.hasNext()) {
                iA += c.a(it.next());
            }
            int size = iB + iA + (m203a().size() * 1);
            this.c = size;
            return size;
        }

        public a b(int i) {
            this.d = true;
            this.f4608b = i;
            return this;
        }

        public a b(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m205b() {
            return this.f273c;
        }

        public int c() {
            return this.f4607a;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m206c() {
            return this.f272b;
        }

        public int d() {
            return this.f4608b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m207d() {
            return this.d;
        }

        public int e() {
            return this.f270a.size();
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m208e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }
    }
}
