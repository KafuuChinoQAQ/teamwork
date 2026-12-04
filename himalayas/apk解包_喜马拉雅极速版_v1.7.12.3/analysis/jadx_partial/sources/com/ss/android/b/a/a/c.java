package com.ss.android.b.a.a;

import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.ss.android.a.a.c.f;
import com.ss.android.socialbase.downloader.c.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.ss.android.a.a.b.c {
    private boolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f3141a;
    private Map<String, String> aFl;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3142b;
    private JSONObject bbW;
    private com.ss.android.a.a.c.b bce;
    private JSONObject bcf;
    private f bcg;
    private w bch;
    private boolean c;
    private int d;
    private String e;
    private String f;
    private String g;
    private List<String> i;
    private String k;
    private List<String> l;
    private String m;
    private String n;
    private String o;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean u;
    private String v;
    private String w;
    private boolean x;
    private int y;
    private String z;

    private c(a aVar) {
        this.f3141a = aVar.f3143a;
        this.f3142b = aVar.f3144b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.bce = aVar.bce;
        this.i = aVar.i;
        this.bbW = aVar.bbW;
        this.k = aVar.k;
        this.l = aVar.z;
        this.m = aVar.A;
        this.n = aVar.l;
        this.o = aVar.m;
        this.aFl = aVar.n;
        this.q = aVar.o;
        this.r = aVar.p;
        this.s = aVar.q;
        this.bcf = aVar.r;
        this.u = aVar.s;
        this.v = aVar.t;
        this.w = aVar.u;
        this.x = aVar.v;
        this.y = aVar.w;
        this.z = aVar.x;
        this.bcg = aVar.bci;
        this.B = aVar.B;
        this.bch = aVar.bch;
    }

    @Override // com.ss.android.a.a.b.c
    public long b() {
        return this.f3141a;
    }

    @Override // com.ss.android.a.a.b.c
    public long c() {
        return this.f3142b;
    }

    @Override // com.ss.android.a.a.b.c
    public String a() {
        return this.k;
    }

    @Override // com.ss.android.a.a.b.c
    public String d() {
        return this.n;
    }

    @Override // com.ss.android.a.a.b.c
    public String e() {
        return this.o;
    }

    @Override // com.ss.android.a.a.b.c
    public Map<String, String> Cf() {
        return this.aFl;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean g() {
        return this.q;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean h() {
        return this.r;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean i() {
        return this.s;
    }

    @Override // com.ss.android.a.a.b.c
    public String j() {
        return this.v;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean k() {
        return this.x;
    }

    @Override // com.ss.android.a.a.b.c
    public int l() {
        return this.y;
    }

    @Override // com.ss.android.a.a.b.c
    public String m() {
        return this.z;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean n() {
        return this.c;
    }

    @Override // com.ss.android.a.a.b.c
    public String o() {
        return this.e;
    }

    @Override // com.ss.android.a.a.b.c
    public String p() {
        return this.f;
    }

    @Override // com.ss.android.a.a.b.c
    public com.ss.android.a.a.c.b Cg() {
        return this.bce;
    }

    @Override // com.ss.android.a.a.b.c
    public List<String> Ch() {
        return this.i;
    }

    @Override // com.ss.android.a.a.b.c
    public JSONObject s() {
        return this.bbW;
    }

    @Override // com.ss.android.a.a.b.c
    public int t() {
        return this.d;
    }

    @Override // com.ss.android.a.a.b.c
    public f Ci() {
        return this.bcg;
    }

    @Override // com.ss.android.a.a.b.c
    public boolean v() {
        return this.B;
    }

    @Override // com.ss.android.a.a.b.c
    public w Cj() {
        return this.bch;
    }

    public static c x(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a aVar = new a();
        try {
            aVar.Q(com.ss.android.a.a.d.a.d(jSONObject, "ad_id")).gx(jSONObject.optInt("model_type")).R(com.ss.android.a.a.d.a.d(jSONObject, "ext_value")).dF(jSONObject.optString("log_extra")).dG(jSONObject.optString("package_name")).dI(jSONObject.optString("download_url")).dK(jSONObject.optString(ConstantCucc.APP_NAME)).dH(jSONObject.optString("app_icon")).a(new com.ss.android.a.a.c.b(jSONObject.optString("open_url"), "", "")).dL(jSONObject.optString("mime_type")).bI(jSONObject.optInt("show_toast") == 1).bJ(jSONObject.optInt("show_notification") == 1).bK(jSONObject.optInt("need_wifi") == 1).z(jSONObject.optJSONObject("download_settings")).dJ(jSONObject.optString("notification_jump_url")).y(jSONObject.optJSONObject("extra"));
            a(jSONObject, aVar);
            b(jSONObject, aVar);
            c(jSONObject, aVar);
            return aVar.Cq();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static void a(JSONObject jSONObject, a aVar) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_url");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            aVar.z(arrayList);
        }
    }

    private static void b(JSONObject jSONObject, a aVar) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("header_keys");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("header_values");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray2 == null) {
            return;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            map.put(jSONArrayOptJSONArray.optString(i), jSONArrayOptJSONArray2.optString(i));
        }
        aVar.p(map);
    }

    private static void c(JSONObject jSONObject, a aVar) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("backup_urls");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(jSONArrayOptJSONArray.optString(i));
        }
        aVar.A(arrayList);
    }

    public void a(long j) {
        this.f3142b = j;
    }

    public static final class a {
        private String A;
        private boolean B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3144b;
        private JSONObject bbW;
        private com.ss.android.a.a.c.b bce;
        private w bch;
        private f bci;
        private int d;
        private String e;
        private String f;
        private String g;
        private List<String> i;
        private String k;
        private String l;
        private String m;
        private Map<String, String> n;
        private JSONObject r;
        private String t;
        private String u;
        private boolean v;
        private int w;
        private String x;
        private List<String> z;
        private boolean c = true;
        private boolean o = true;
        private boolean p = true;
        private boolean q = false;
        private boolean s = true;

        public a Q(long j) {
            this.f3143a = j;
            return this;
        }

        public a R(long j) {
            this.f3144b = j;
            return this;
        }

        public a bH(boolean z) {
            this.c = z;
            return this;
        }

        public a gx(int i) {
            this.d = i;
            return this;
        }

        public a dF(String str) {
            this.e = str;
            return this;
        }

        public a dG(String str) {
            this.f = str;
            return this;
        }

        public a dH(String str) {
            this.g = str;
            return this;
        }

        public a a(com.ss.android.a.a.c.b bVar) {
            this.bce = bVar;
            return this;
        }

        public a z(List<String> list) {
            this.i = list;
            return this;
        }

        public a y(JSONObject jSONObject) {
            this.bbW = jSONObject;
            return this;
        }

        public a dI(String str) {
            this.k = str;
            return this;
        }

        public a A(List<String> list) {
            this.z = list;
            return this;
        }

        public a dJ(String str) {
            this.A = str;
            return this;
        }

        public a dK(String str) {
            this.l = str;
            return this;
        }

        public a dL(String str) {
            this.m = str;
            return this;
        }

        public a p(Map<String, String> map) {
            this.n = map;
            return this;
        }

        public a bI(boolean z) {
            this.o = z;
            return this;
        }

        public a bJ(boolean z) {
            this.p = z;
            return this;
        }

        public a bK(boolean z) {
            this.q = z;
            return this;
        }

        public a z(JSONObject jSONObject) {
            this.r = jSONObject;
            return this;
        }

        public a dM(String str) {
            this.t = str;
            return this;
        }

        public a bL(boolean z) {
            this.v = z;
            return this;
        }

        public a bM(boolean z) {
            this.B = z;
            return this;
        }

        public c Cq() {
            return new c(this);
        }
    }
}
