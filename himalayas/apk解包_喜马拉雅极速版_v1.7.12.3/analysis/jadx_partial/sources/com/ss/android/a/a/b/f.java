package com.ss.android.a.a.b;

import com.ss.android.socialbase.downloader.c.w;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3113b;
    private JSONObject bbW;
    private com.ss.android.a.a.c.f bbX;
    private w bbY;
    private long c;
    private String d;
    private String e;
    private Map<String, String> f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean k;
    private boolean l;
    private String m;
    private String n;
    private String o;
    private boolean p;
    private int q;
    private String r;
    private boolean t;

    @Override // com.ss.android.a.a.b.c
    public com.ss.android.a.a.c.b Cg() {
        return null;
    }

    @Override // com.ss.android.a.a.b.c
    public List<String> Ch() {
        return null;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean n() {
        return false;
    }

    @Override // com.ss.android.a.a.b.c
    public String o() {
        return null;
    }

    @Override // com.ss.android.a.a.b.c
    public JSONObject s() {
        return null;
    }

    @Override // com.ss.android.a.a.b.c
    public int t() {
        return 0;
    }

    private f(a aVar) {
        this.f3113b = aVar.f3114a;
        this.c = aVar.f3115b;
        this.f3112a = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.bbW = aVar.bbW;
        this.k = aVar.k;
        this.l = aVar.l;
        this.m = aVar.m;
        this.n = aVar.n;
        this.o = aVar.o;
        this.p = aVar.p;
        this.q = aVar.q;
        this.r = aVar.r;
        this.bbX = aVar.bbX;
        this.t = aVar.t;
        this.bbY = aVar.bbY;
    }

    @Override // com.ss.android.a.a.b.c
    public long b() {
        return this.f3113b;
    }

    @Override // com.ss.android.a.a.b.c
    public long c() {
        return this.c;
    }

    @Override // com.ss.android.a.a.b.c
    public String a() {
        return this.f3112a;
    }

    @Override // com.ss.android.a.a.b.c
    public String d() {
        return this.d;
    }

    @Override // com.ss.android.a.a.b.c
    public String e() {
        return this.e;
    }

    @Override // com.ss.android.a.a.b.c
    public Map<String, String> Cf() {
        return this.f;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean g() {
        return this.g;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean h() {
        return this.h;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean i() {
        return this.i;
    }

    @Override // com.ss.android.a.a.b.c
    public String j() {
        return this.m;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean k() {
        return this.p;
    }

    @Override // com.ss.android.a.a.b.c
    public int l() {
        return this.q;
    }

    @Override // com.ss.android.a.a.b.c
    public String m() {
        return this.r;
    }

    @Override // com.ss.android.a.a.b.c
    public String p() {
        return this.o;
    }

    @Override // com.ss.android.a.a.b.c
    public com.ss.android.a.a.c.f Ci() {
        return this.bbX;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean v() {
        return this.t;
    }

    @Override // com.ss.android.a.a.b.c
    public w Cj() {
        return this.bbY;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3115b;
        private JSONObject bbW;
        private com.ss.android.a.a.c.f bbX;
        private w bbY;
        private String c;
        private String d;
        private String e;
        private Map<String, String> f;
        private boolean g = true;
        private boolean h = true;
        private boolean i = false;
        private boolean k = true;
        private boolean l = true;
        private String m;
        private String n;
        private String o;
        private boolean p;
        private int q;
        private String r;
        private boolean t;

        public a cZ(String str) {
            this.c = str;
            return this;
        }

        public a bs(boolean z) {
            this.g = z;
            return this;
        }

        public a bt(boolean z) {
            this.h = z;
            return this;
        }

        public a da(String str) {
            this.m = str;
            return this;
        }

        public a bu(boolean z) {
            this.p = z;
            return this;
        }

        public a bv(boolean z) {
            this.t = z;
            return this;
        }

        public f Ck() {
            return new f(this);
        }
    }
}
