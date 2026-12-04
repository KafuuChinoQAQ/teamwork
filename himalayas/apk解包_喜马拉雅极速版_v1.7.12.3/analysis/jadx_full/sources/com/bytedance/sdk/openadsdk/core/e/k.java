package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.coloros.mcssdk.mode.Message;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private Map<String, Object> A;
    private a B;
    private boolean C;
    private int D;
    private String E;
    private AdSlot I;
    private int J;
    private String L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f1673b;
    private j c;
    private String d;
    private String f;
    private String i;
    private String j;
    private String k;
    private b m;
    private f n;
    private int o;
    private String p;
    private String q;
    private long t;
    private int u;
    private r v;
    private boolean w;
    private boolean x;
    private boolean y;
    private g z;
    private List<j> e = new ArrayList();
    private List<String> g = new ArrayList();
    private List<String> h = new ArrayList();
    private String l = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    private List<FilterWord> r = new ArrayList();
    private int s = 0;
    private int F = -200;
    private int G = 0;
    private d H = new d();
    private int K = 1;
    private int M = 0;
    private int N = 0;
    private int O = 0;

    public int a() {
        return this.M;
    }

    public void a(int i) {
        this.M = i;
    }

    public boolean b() {
        return this.M == 1;
    }

    public int c() {
        return this.D;
    }

    public void b(int i) {
        this.D = i;
    }

    public String d() {
        return this.E;
    }

    public void a(String str) {
        this.E = str;
    }

    public int e() {
        return this.O;
    }

    public void c(int i) {
        this.O = i;
    }

    public int f() {
        return this.N;
    }

    public void d(int i) {
        this.N = i;
    }

    public int g() {
        return this.K;
    }

    public void e(int i) {
        this.K = i;
    }

    public int h() {
        return this.G;
    }

    public void f(int i) {
        this.G = i;
    }

    public d i() {
        return this.H;
    }

    public void a(d dVar) {
        this.H = dVar;
    }

    public AdSlot j() {
        return this.I;
    }

    public void a(AdSlot adSlot) {
        this.I = adSlot;
    }

    public boolean k() {
        return l() == 1;
    }

    public int l() {
        g gVar = this.z;
        if (gVar == null) {
            return 0;
        }
        return gVar.g();
    }

    public int m() {
        return this.J;
    }

    public void g(int i) {
        this.J = i;
    }

    public int n() {
        return this.F;
    }

    public void h(int i) {
        this.F = i;
    }

    private int ab() {
        g gVar = this.z;
        if (gVar == null) {
            return 0;
        }
        return gVar.d();
    }

    public boolean o() {
        return this.C;
    }

    public void a(boolean z) {
        this.C = z;
    }

    public boolean p() {
        return q() == 1;
    }

    public int q() {
        g gVar = this.z;
        if (gVar == null) {
            return 1;
        }
        return gVar.a();
    }

    public boolean r() {
        g gVar = this.z;
        return gVar != null && gVar.c();
    }

    public int s() {
        g gVar = this.z;
        if (gVar == null) {
            return 1;
        }
        return gVar.e();
    }

    public int t() {
        g gVar = this.z;
        if (gVar == null) {
            return 0;
        }
        return gVar.f();
    }

    public a u() {
        return this.B;
    }

    public void a(a aVar) {
        this.B = aVar;
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(this);
    }

    public g v() {
        return this.z;
    }

    public void a(g gVar) {
        this.z = gVar;
    }

    public r w() {
        return this.v;
    }

    public void a(r rVar) {
        this.v = rVar;
    }

    public void b(String str) {
        this.p = str;
    }

    public String x() {
        return this.p;
    }

    public int y() {
        return this.f1672a;
    }

    public void i(int i) {
        this.f1672a = i;
    }

    public j z() {
        return this.f1673b;
    }

    public void a(j jVar) {
        this.f1673b = jVar;
    }

    public j A() {
        return this.c;
    }

    public void b(j jVar) {
        this.c = jVar;
    }

    public String B() {
        return this.d;
    }

    public void c(String str) {
        this.d = str;
    }

    public List<j> C() {
        return this.e;
    }

    public void c(j jVar) {
        this.e.add(jVar);
    }

    public String D() {
        return this.f;
    }

    public void d(String str) {
        this.f = str;
    }

    public List<String> E() {
        return this.g;
    }

    public List<String> F() {
        return this.h;
    }

    public String G() {
        return this.i;
    }

    public void e(String str) {
        this.i = str;
    }

    public String H() {
        return this.j;
    }

    public void f(String str) {
        this.j = str;
    }

    public String I() {
        return this.k;
    }

    public void g(String str) {
        this.k = str;
    }

    public String J() {
        return this.l;
    }

    public void h(String str) {
        this.l = str;
    }

    public b K() {
        return this.m;
    }

    public void a(b bVar) {
        this.m = bVar;
    }

    public f L() {
        return this.n;
    }

    public void a(f fVar) {
        this.n = fVar;
    }

    public String M() {
        return this.q;
    }

    public void i(String str) {
        this.q = str;
    }

    public int N() {
        return this.o;
    }

    public void j(int i) {
        this.o = i;
    }

    public List<FilterWord> O() {
        return this.r;
    }

    public void a(FilterWord filterWord) {
        this.r.add(filterWord);
    }

    public long P() {
        return this.t;
    }

    public void a(long j) {
        this.t = j;
    }

    public int Q() {
        return this.u;
    }

    public void k(int i) {
        this.u = i;
    }

    public boolean R() {
        return this.w;
    }

    public void b(boolean z) {
        this.w = z;
    }

    public boolean S() {
        return this.x;
    }

    public void c(boolean z) {
        this.x = z;
    }

    public boolean T() {
        return this.y;
    }

    public void d(boolean z) {
        this.y = z;
    }

    public Map<String, Object> U() {
        return this.A;
    }

    public void a(Map<String, Object> map) {
        this.A = map;
    }

    public String V() {
        return this.L;
    }

    public void j(String str) {
        this.L = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.l.equals(kVar.l) && this.q.equals(kVar.q);
    }

    public int hashCode() {
        return (this.l.hashCode() * 31) + this.q.hashCode();
    }

    public boolean W() {
        if (this.e.isEmpty()) {
            return false;
        }
        if (this.o == 4 && this.e.size() < 3) {
            return false;
        }
        Iterator<j> it = this.e.iterator();
        while (it.hasNext()) {
            if (!it.next().d()) {
                return false;
            }
        }
        return true;
    }

    public int X() {
        g gVar = this.z;
        if (gVar == null) {
            return -1;
        }
        return gVar.b();
    }

    public boolean Y() {
        return Z() == 1;
    }

    public int Z() {
        return this.s;
    }

    public void l(int i) {
        this.s = i;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f1672a = 4;
        this.l = jSONObject.optString("id");
        this.p = jSONObject.optString("source");
        this.m = new b();
        this.m.d(jSONObject.optString("pkg_name"));
        this.m.c(jSONObject.optString("name"));
        this.m.b(jSONObject.optString("download_url"));
    }

    public JSONObject aa() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interaction_type", y());
            jSONObject.put("target_url", B());
            jSONObject.put("ad_id", J());
            jSONObject.put("source", x());
            jSONObject.put("screenshot", R());
            jSONObject.put("dislike_control", Z());
            jSONObject.put("play_bar_show_time", n());
            jSONObject.put("is_playable", o());
            jSONObject.put("playable_type", c());
            jSONObject.put("playable_style", d());
            jSONObject.put("play_bar_style", h());
            jSONObject.put("if_block_lp", a());
            j jVarZ = z();
            if (jVarZ != null && !TextUtils.isEmpty(jVarZ.a())) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, jVarZ.a());
                jSONObject2.put("height", jVarZ.c());
                jSONObject2.put("width", jVarZ.b());
                jSONObject.put("icon", jSONObject2);
            }
            j jVarA = A();
            if (jVarA != null && !TextUtils.isEmpty(jVarA.a())) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, jVarA.a());
                jSONObject3.put("height", jVarA.c());
                jSONObject3.put("width", jVarA.b());
                jSONObject.put("cover_image", jSONObject3);
            }
            d dVarI = i();
            if (dVarI != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("click_upper_content_area", dVarI.f1654a);
                jSONObject4.put("click_upper_non_content_area", dVarI.f1655b);
                jSONObject4.put("click_lower_content_area", dVarI.c);
                jSONObject4.put("click_lower_non_content_area", dVarI.d);
                jSONObject4.put("click_button_area", dVarI.e);
                jSONObject4.put("click_video_area", dVarI.f);
                jSONObject.put("click_area", jSONObject4);
            }
            AdSlot adSlotJ = j();
            if (adSlotJ != null) {
                jSONObject.put("adslot", adSlotJ.toJsonObj());
            }
            List<j> listC = C();
            if (listC != null) {
                JSONArray jSONArray = new JSONArray();
                for (j jVar : listC) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, jVar.a());
                    jSONObject5.put("height", jVar.c());
                    jSONObject5.put("width", jVar.b());
                    jSONArray.put(jSONObject5);
                }
                jSONObject.put("image", jSONArray);
            }
            List<String> listE = E();
            if (listE != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = listE.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> listF = F();
            if (listF != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it2 = listF.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next());
                }
                jSONObject.put("click_url", jSONArray3);
            }
            jSONObject.put(Oauth2AccessToken.KEY_PHONE_NUM, D());
            jSONObject.put(Message.TITLE, G());
            jSONObject.put(Message.DESCRIPTION, H());
            jSONObject.put("ext", M());
            jSONObject.put("image_mode", N());
            jSONObject.put("is_playable", o());
            jSONObject.put("intercept_flag", m());
            jSONObject.put("button_text", I());
            jSONObject.put("ad_logo", g());
            jSONObject.put("video_adaptation", f());
            jSONObject.put("feed_video_opentype", e());
            b bVarK = K();
            if (bVarK != null) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put(ConstantCucc.APP_NAME, bVarK.c());
                jSONObject6.put("package_name", bVarK.d());
                jSONObject6.put("download_url", bVarK.b());
                jSONObject6.put("score", bVarK.e());
                jSONObject6.put("comment_num", bVarK.f());
                jSONObject6.put("quick_app_url", bVarK.a());
                jSONObject6.put("app_size", bVarK.g());
                jSONObject.put("app", jSONObject6);
            }
            f fVarL = L();
            if (fVarL != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("deeplink_url", fVarL.a());
                jSONObject7.put("fallback_url", fVarL.b());
                jSONObject7.put("fallback_type", fVarL.c());
                jSONObject.put("deep_link", jSONObject7);
            }
            List<FilterWord> listO = O();
            if (listO != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<FilterWord> it3 = listO.iterator();
                while (it3.hasNext()) {
                    JSONObject jSONObjectB = b(it3.next());
                    if (jSONObjectB != null) {
                        jSONArray4.put(jSONObjectB);
                    }
                }
                jSONObject.put("filter_words", jSONArray4);
            }
            jSONObject.put("count_down", Q());
            jSONObject.put("expiration_time", P());
            r rVarW = w();
            if (rVarW != null) {
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("cover_height", rVarW.a());
                jSONObject8.put("cover_width", rVarW.b());
                jSONObject8.put(com.umeng.commonsdk.proguard.e.y, rVarW.e());
                jSONObject8.put("size", rVarW.c());
                jSONObject8.put("video_duration", rVarW.d());
                jSONObject8.put("cover_url", rVarW.f());
                jSONObject8.put("video_url", rVarW.g());
                jSONObject8.put("endcard", rVarW.h());
                jSONObject8.put("playable_download_url", rVarW.i());
                jSONObject8.put("file_hash", rVarW.j());
                jSONObject.put("video", jSONObject8);
            }
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("auto_open", s());
            jSONObject9.put("download_mode", t());
            jSONObject9.put("support_multiple", ab());
            jSONObject9.put("download_type", X());
            jSONObject9.put("auto_control", l());
            jSONObject9.put("if_suspend_download", q());
            jSONObject.put("download_conf", jSONObject9);
            if (U() != null) {
                JSONObject jSONObject10 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = U().entrySet();
                if (setEntrySet != null && !setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject10.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject10);
            }
            a aVarU = u();
            if (aVarU != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("id", aVarU.b());
                jSONObject11.put("md5", aVarU.c());
                jSONObject11.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, aVarU.d());
                jSONObject11.put("data", aVarU.e());
                jSONObject11.put("diff_data", aVarU.f());
                jSONObject11.put(com.ximalaya.ting.android.hybridview.e.a.cHK, aVarU.a());
                jSONObject11.put("dynamic_creative", aVarU.g());
                jSONObject.put("tpl_info", jSONObject11);
            }
            jSONObject.put("market_url", V());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject b(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<FilterWord> it = filterWord.getOptions().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(b(it.next()));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1675b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;

        public String a() {
            return this.f;
        }

        public void a(String str) {
            this.f = str;
        }

        public String b() {
            return this.f1674a;
        }

        public void b(String str) {
            this.f1674a = str;
        }

        public String c() {
            return this.f1675b;
        }

        public void c(String str) {
            this.f1675b = str;
        }

        public String d() {
            return this.c;
        }

        public void d(String str) {
            this.c = str;
        }

        public String e() {
            return this.d;
        }

        public void e(String str) {
            this.d = str;
        }

        public String f() {
            return this.e;
        }

        public void f(String str) {
            this.e = str;
        }

        public String g() {
            return this.g;
        }

        public void g(String str) {
            this.g = str;
        }
    }
}
