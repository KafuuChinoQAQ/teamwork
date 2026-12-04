package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w implements com.bytedance.sdk.openadsdk.d.b, ak.a {
    private static final Map<String, Boolean> f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Map<String, Object> f1899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f1900b;
    private WeakReference<WebView> d;
    private WeakReference<Context> g;
    private com.bytedance.sdk.openadsdk.d.c h;
    private String i;
    private String j;
    private int k;
    private String l;
    private com.bytedance.sdk.openadsdk.core.e.k m;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.f o;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.e p;
    private JSONObject q;
    private com.bytedance.sdk.openadsdk.d.d r;
    private com.bytedance.sdk.openadsdk.e.a s;
    private com.bytedance.sdk.openadsdk.e.b t;
    private JSONObject u;
    private com.bytedance.sdk.openadsdk.core.a.d v;
    private boolean n = true;
    private boolean w = true;
    private boolean x = false;
    boolean c = false;
    private ak e = new ak(Looper.getMainLooper(), this);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f1901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f1902b;
        public String c;
        public JSONObject d;
        public int e;
    }

    static {
        f.put("log_event", Boolean.TRUE);
        f.put("private", Boolean.TRUE);
        f.put("dispatch_message", Boolean.TRUE);
        f.put("custom_event", Boolean.TRUE);
        f.put("log_event_v3", Boolean.TRUE);
    }

    public w(Context context) {
        this.g = new WeakReference<>(context);
    }

    private WebView f() {
        WeakReference<WebView> weakReference = this.d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public w a(WebView webView) {
        this.d = new WeakReference<>(webView);
        return this;
    }

    public w a(boolean z) {
        this.f1900b = z;
        return this;
    }

    public w b(boolean z) {
        this.x = z;
        return this;
    }

    public w a(String str) {
        this.i = str;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        this.m = kVar;
        return this;
    }

    public boolean a() {
        com.bytedance.sdk.openadsdk.core.e.k kVar = this.m;
        return kVar != null && kVar.b();
    }

    public w b(String str) {
        this.j = str;
        return this;
    }

    public w a(int i) {
        this.k = i;
        return this;
    }

    public w c(String str) {
        this.l = str;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.core.nativeexpress.f fVar) {
        this.o = fVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.core.nativeexpress.e eVar) {
        this.p = eVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.d.d dVar) {
        this.r = dVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.core.a.d dVar) {
        this.v = dVar;
        return this;
    }

    public w c(boolean z) {
        this.w = z;
        return this;
    }

    public w a(JSONObject jSONObject) {
        this.q = jSONObject;
        return this;
    }

    public w b(JSONObject jSONObject) {
        this.u = jSONObject;
        return this;
    }

    public w a(Map<String, Object> map) {
        this.f1899a = map;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.e.a aVar) {
        this.s = aVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.e.b bVar) {
        this.t = bVar;
        return this;
    }

    public boolean b() {
        return this.c;
    }

    private List<String> g() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    private void a(JSONObject jSONObject, int i) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = g().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.a.a.a());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.a.a.e());
        jSONObject.put("aid", com.bytedance.sdk.openadsdk.a.a.b());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.a.a.c());
        jSONObject.put("appVersion", com.bytedance.sdk.openadsdk.a.a.d());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.a.a.f());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.a.a.a(n.a()));
    }

    private void c(JSONObject jSONObject) throws Exception {
        if (!TextUtils.isEmpty(this.i)) {
            jSONObject.put("cid", this.i);
        }
        if (!TextUtils.isEmpty(this.j)) {
            jSONObject.put("log_extra", this.j);
        }
        if (TextUtils.isEmpty(this.l)) {
            return;
        }
        jSONObject.put("download_url", this.l);
    }

    private void d(JSONObject jSONObject) throws Exception {
        com.bytedance.sdk.openadsdk.core.e.k kVar = this.m;
        if (kVar == null || TextUtils.isEmpty(kVar.d())) {
            return;
        }
        jSONObject.put("playable_style", this.m.d());
    }

    private void a(a aVar) throws Exception {
        com.bytedance.sdk.openadsdk.e.a aVar2;
        if ("call".equals(aVar.f1901a)) {
            JSONObject jSONObject = new JSONObject();
            if ("appInfo".equals(aVar.c)) {
                if (TextUtils.isEmpty(aVar.f1902b)) {
                    return;
                }
                a(jSONObject, aVar.e);
                b(aVar.f1902b, jSONObject);
                return;
            }
            if ("adInfo".equals(aVar.c)) {
                if (TextUtils.isEmpty(aVar.f1902b)) {
                    return;
                }
                c(jSONObject);
                b(aVar.f1902b, jSONObject);
                return;
            }
            if ("playable_style".equals(aVar.c)) {
                if (TextUtils.isEmpty(aVar.f1902b)) {
                    return;
                }
                d(jSONObject);
                b(aVar.f1902b, jSONObject);
                return;
            }
            if ("getTemplateInfo".equals(aVar.c)) {
                if (TextUtils.isEmpty(aVar.f1902b)) {
                    return;
                }
                JSONObject jSONObject2 = this.q;
                if (jSONObject2 != null) {
                    jSONObject2.put("setting", i());
                }
                b(aVar.f1902b, this.q);
                return;
            }
            if ("getTeMaiAds".equals(aVar.c) && !TextUtils.isEmpty(aVar.f1902b) && this.u != null) {
                b(aVar.f1902b, this.u);
            }
            if ("isViewable".equals(aVar.c)) {
                if (TextUtils.isEmpty(aVar.f1902b)) {
                    return;
                }
                jSONObject.put("viewStatus", this.x ? 1 : 0);
                b(aVar.f1902b, jSONObject);
                return;
            }
            if ("getScreenSize".equals(aVar.c)) {
                if (TextUtils.isEmpty(aVar.f1902b) || (aVar2 = this.s) == null) {
                    return;
                }
                int iB = aVar2.b();
                int iA = this.s.a();
                jSONObject.put("width", iB);
                jSONObject.put("height", iA);
                b(aVar.f1902b, jSONObject);
                return;
            }
            if ("getVolume".equals(aVar.c)) {
                AudioManager audioManager = (AudioManager) n.a().getSystemService("audio");
                int streamVolume = -1;
                if (audioManager != null) {
                    streamVolume = audioManager.getStreamVolume(3);
                    com.bytedance.sdk.openadsdk.utils.t.b("TTAndroidObject", "音乐音量 >>>> AudioManager-->currentVolume=" + streamVolume);
                }
                if (TextUtils.isEmpty(aVar.f1902b)) {
                    return;
                }
                jSONObject.put("endcard_mute", streamVolume <= 0);
                b(aVar.f1902b, jSONObject);
                return;
            }
            if ("sendReward".equals(aVar.c)) {
                this.c = true;
                com.bytedance.sdk.openadsdk.e.b bVar = this.t;
                if (bVar != null) {
                    bVar.a();
                }
            }
            boolean zA = a(aVar, jSONObject);
            if (!TextUtils.isEmpty(aVar.f1902b) && zA) {
                b(aVar.f1902b, jSONObject);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean a(a aVar, JSONObject jSONObject) {
        Context context;
        WeakReference<Context> weakReference;
        Context context2;
        Object obj;
        if (this.f1900b) {
            try {
                JSONObject jSONObjectOptJSONObject = aVar.d.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    com.bytedance.sdk.openadsdk.utils.t.b("download_app_ad", "替换 download_url 前 appAdJson:" + jSONObjectOptJSONObject.toString());
                    jSONObjectOptJSONObject.put("download_url", this.m.K().b());
                    com.bytedance.sdk.openadsdk.utils.t.c("download_app_ad", "替换 download_url 后 appAdJson::" + jSONObjectOptJSONObject.toString());
                }
            } catch (Throwable unused) {
            }
        }
        switch (aVar.c) {
            case "subscribe_app_ad":
                j();
                WeakReference<Context> weakReference2 = this.g;
                if (weakReference2 != null && (context = weakReference2.get()) != null) {
                    this.h.a(context, aVar.d, this.j, this.k, this.n);
                }
                return false;
            case "download_app_ad":
                com.bytedance.sdk.openadsdk.core.a.d dVar = this.v;
                if (dVar != null) {
                    dVar.a(this.w);
                    return false;
                }
                if (this.h != null && (weakReference = this.g) != null && (context2 = weakReference.get()) != null) {
                    this.h.a(context2, aVar.d);
                }
                return false;
            case "cancel_download_app_ad":
                com.bytedance.sdk.openadsdk.d.c cVar = this.h;
                if (cVar == null) {
                    return false;
                }
                cVar.b(aVar.d);
                return false;
            case "unsubscribe_app_ad":
                com.bytedance.sdk.openadsdk.d.c cVar2 = this.h;
                if (cVar2 == null) {
                    return false;
                }
                cVar2.a(aVar.d);
                return false;
            case "landscape_click":
                WeakReference<Context> weakReference3 = this.g;
                if (weakReference3 != null && (obj = (Context) weakReference3.get()) != null && (obj instanceof com.bytedance.sdk.openadsdk.core.video.b.b)) {
                    ((com.bytedance.sdk.openadsdk.core.video.b.b) obj).N();
                }
                return false;
            case "clickEvent":
                h(aVar.d);
                return false;
            case "renderDidFinish":
                i(aVar.d);
                return false;
            case "dynamicTrack":
                j(aVar.d);
                return false;
            case "skipVideo":
                h();
                return false;
            case "muteVideo":
                e(aVar.d);
                return false;
            case "changeVideoState":
                f(aVar.d);
                return false;
            case "getCurrentVideoState":
                return g(jSONObject);
            case "send_temai_product_ids":
                k(aVar.d);
                return false;
            default:
                return false;
        }
    }

    private void h() {
        com.bytedance.sdk.openadsdk.core.nativeexpress.e eVar = this.p;
        if (eVar != null) {
            eVar.H();
        }
    }

    private void e(JSONObject jSONObject) {
        if (this.p == null || jSONObject == null) {
            return;
        }
        try {
            this.p.d(jSONObject.optBoolean("mute", false));
        } catch (Exception unused) {
        }
    }

    private void f(JSONObject jSONObject) {
        if (this.p == null || jSONObject == null) {
            return;
        }
        try {
            this.p.d(jSONObject.optInt("stateType", -1));
        } catch (Exception unused) {
        }
    }

    private boolean g(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.e eVar = this.p;
        if (eVar == null || jSONObject == null) {
            return false;
        }
        double dI = eVar.I();
        int iJ = this.p.J();
        Double.isNaN(dI);
        try {
            jSONObject.put("currentTime", dI / 1000.0d);
            jSONObject.put(XiaomiOAuthConstants.EXTRA_STATE_2, iJ);
            com.bytedance.sdk.openadsdk.utils.t.b("TTAndroidObject", "currentTime,state:" + iJ);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        if (n.h() == null) {
            return jSONObject;
        }
        try {
            int iD = ah.d(this.j);
            int iG = n.h().g(String.valueOf(iD));
            boolean zB = n.h().b(String.valueOf(iD));
            jSONObject.put("voice_control", n.h().b(iD));
            jSONObject.put("rv_skip_time", iG);
            jSONObject.put("fv_skip_show", zB);
            jSONObject.put("show_dislike", this.m != null && this.m.Y());
            jSONObject.put("video_adaptation", this.m != null ? this.m.f() : 0);
            return jSONObject;
        } catch (Exception unused) {
            return jSONObject;
        }
    }

    private void h(JSONObject jSONObject) {
        double d;
        double d2;
        double dOptDouble;
        double dOptDouble2;
        double dOptDouble3;
        double dOptDouble4;
        double d3;
        double d4;
        double dOptDouble5;
        if (this.o == null || jSONObject == null) {
            return;
        }
        try {
            int iOptInt = jSONObject.optInt("areaType", 1);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
            double d5 = 0.0d;
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble6 = jSONObjectOptJSONObject.optDouble("down_x", 0.0d);
                dOptDouble = jSONObjectOptJSONObject.optDouble("down_y", 0.0d);
                dOptDouble2 = jSONObjectOptJSONObject.optDouble("up_x", 0.0d);
                dOptDouble3 = jSONObjectOptJSONObject.optDouble("up_y", 0.0d);
                dOptDouble4 = jSONObjectOptJSONObject.optDouble("down_time", 0.0d);
                double dOptDouble7 = jSONObjectOptJSONObject.optDouble("up_time", 0.0d);
                double dOptDouble8 = jSONObjectOptJSONObject.optDouble("button_x", 0.0d);
                double dOptDouble9 = jSONObjectOptJSONObject.optDouble("button_y", 0.0d);
                double dOptDouble10 = jSONObjectOptJSONObject.optDouble("button_width", 0.0d);
                dOptDouble5 = jSONObjectOptJSONObject.optDouble("button_height", 0.0d);
                d2 = dOptDouble7;
                d5 = dOptDouble6;
                d = dOptDouble8;
                d3 = dOptDouble9;
                d4 = dOptDouble10;
            } else {
                d = 0.0d;
                d2 = 0.0d;
                dOptDouble = 0.0d;
                dOptDouble2 = 0.0d;
                dOptDouble3 = 0.0d;
                dOptDouble4 = 0.0d;
                d3 = 0.0d;
                d4 = 0.0d;
                dOptDouble5 = 0.0d;
            }
            this.o.a(iOptInt, new com.bytedance.sdk.openadsdk.core.e.i.a().d((int) d5).c((int) dOptDouble).b((int) dOptDouble2).a((int) dOptDouble3).b((long) dOptDouble4).a((long) d2).e((int) d).f((int) d3).g((int) d4).h((int) dOptDouble5).a());
        } catch (Exception unused) {
            this.o.a(-1, null);
        }
    }

    private void i(JSONObject jSONObject) {
        double dOptDouble;
        if (this.o == null || jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.e.m mVar = new com.bytedance.sdk.openadsdk.core.e.m();
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AdSize");
            double dOptDouble2 = 0.0d;
            if (jSONObjectOptJSONObject != null) {
                dOptDouble2 = jSONObjectOptJSONObject.optDouble("width");
                dOptDouble = jSONObjectOptJSONObject.optDouble("height");
            } else {
                dOptDouble = 0.0d;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject2 != null) {
                double dOptDouble3 = jSONObjectOptJSONObject2.optDouble(com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu);
                double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("y");
                double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("width");
                double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("height");
                mVar.c(dOptDouble3);
                mVar.d(dOptDouble4);
                mVar.e(dOptDouble5);
                mVar.f(dOptDouble6);
            }
            String strOptString = jSONObject.optString(Message.MESSAGE, g.a(101));
            int iOptInt = jSONObject.optInt("code", 101);
            mVar.a(zOptBoolean);
            mVar.a(dOptDouble2);
            mVar.b(dOptDouble);
            mVar.a(strOptString);
            mVar.a(iOptInt);
            this.o.a(mVar);
        } catch (Exception unused) {
            mVar.a(101);
            mVar.a(g.a(101));
            this.o.a(mVar);
        }
    }

    private void j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(uri.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.utils.q.a(uri, this);
            }
        } catch (Exception unused) {
        }
    }

    private void k(JSONObject jSONObject) {
        if (jSONObject == null || this.r == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                this.r.a(true, jSONArrayOptJSONArray);
            } else {
                this.r.a(false, null);
            }
        } catch (Exception unused) {
            this.r.a(false, null);
        }
    }

    private void b(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            l(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void l(JSONObject jSONObject) {
        WebView webViewF;
        if (jSONObject == null || (webViewF = f()) == null) {
            return;
        }
        String str = "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject.toString() + ")";
        com.bytedance.sdk.openadsdk.utils.s.a(webViewF, str);
        if (com.bytedance.sdk.openadsdk.utils.t.a()) {
            com.bytedance.sdk.openadsdk.utils.t.a("TTAndroidObject", "js_msg " + str);
        }
    }

    private void c(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT);
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            l(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void d(String str) {
        try {
            String str2 = new String(Base64.decode(str, 2));
            com.bytedance.sdk.openadsdk.utils.t.b("TTAndroidObject", str2);
            JSONArray jSONArray = new JSONArray(str2);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                a aVar = new a();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        aVar.f1901a = jSONObjectOptJSONObject.optString("__msg_type", null);
                        aVar.f1902b = jSONObjectOptJSONObject.optString("__callback_id", null);
                        aVar.c = jSONObjectOptJSONObject.optString("func");
                        aVar.d = jSONObjectOptJSONObject.optJSONObject(CommandMessage.PARAMS);
                        aVar.e = jSONObjectOptJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(aVar.f1901a) && !TextUtils.isEmpty(aVar.c)) {
                    android.os.Message messageObtainMessage = this.e.obtainMessage(11);
                    messageObtainMessage.obj = aVar;
                    this.e.sendMessage(messageObtainMessage);
                }
            }
        } catch (Exception unused2) {
            if (com.bytedance.sdk.openadsdk.utils.t.a()) {
                com.bytedance.sdk.openadsdk.utils.t.d("TTAndroidObject", "failed to parse jsbridge msg queue " + str);
                return;
            }
            com.bytedance.sdk.openadsdk.utils.t.d("TTAndroidObject", "failed to parse jsbridge msg queue");
        }
    }

    public boolean a(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (!"bytedance".equals(uri.getScheme())) {
                return false;
            }
            if (f.containsKey(uri.getHost())) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void b(Uri uri) {
        long j;
        long j2;
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if (!"private".equals(host) && !"dispatch_message".equals(host)) {
                    com.bytedance.sdk.openadsdk.utils.t.d("TTAndroidObject", "handlrUir: not match schema host");
                    return;
                }
                f(uri.toString());
                return;
            }
            String queryParameter = uri.getQueryParameter(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY);
            String queryParameter2 = uri.getQueryParameter("tag");
            String queryParameter3 = uri.getQueryParameter("label");
            try {
                j = Long.parseLong(uri.getQueryParameter("value"));
            } catch (Exception unused) {
                j = 0;
            }
            try {
                j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
            } catch (Exception unused2) {
                j2 = 0;
            }
            JSONObject jSONObject = null;
            String queryParameter4 = uri.getQueryParameter("extra");
            if (!TextUtils.isEmpty(queryParameter4)) {
                try {
                    jSONObject = new JSONObject(queryParameter4);
                } catch (Exception unused3) {
                }
            }
            com.bytedance.sdk.openadsdk.c.d.a(queryParameter, e(queryParameter2), queryParameter3, j, j2, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK.equals(queryParameter3) ? m(jSONObject) : jSONObject);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.utils.t.b("TTAndroidObject", "handleUri exception: ", e);
        }
    }

    private JSONObject m(JSONObject jSONObject) {
        if (this.f1899a != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString("ad_extra_data", null);
                if (strOptString != null) {
                    jSONObject2 = new JSONObject(strOptString);
                }
                for (Map.Entry<String, Object> entry : this.f1899a.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.utils.t.b(e.toString());
            }
        }
        return jSONObject;
    }

    private String e(String str) {
        return this.o == null ? ah.a(this.k) : str;
    }

    private void f(String str) {
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView webViewF = f();
                    if (webViewF != null) {
                        com.bytedance.sdk.openadsdk.utils.s.a(webViewF, "javascript:ToutiaoJSBridge._fetchQueue()");
                    }
                } else if (str.startsWith("bytedance://private/setresult/")) {
                    int iIndexOf = str.indexOf(38, 30);
                    if (iIndexOf <= 0) {
                        return;
                    }
                    String strSubstring = str.substring(30, iIndexOf);
                    String strSubstring2 = str.substring(iIndexOf + 1);
                    if (strSubstring.equals("SCENE_FETCHQUEUE") && strSubstring2.length() > 0) {
                        d(strSubstring2);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public void c() {
        com.bytedance.sdk.openadsdk.d.c cVar = this.h;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void d() {
        com.bytedance.sdk.openadsdk.d.c cVar = this.h;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void e() {
        com.bytedance.sdk.openadsdk.d.c cVar = this.h;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(android.os.Message message) {
        if (message != null && message.what == 11 && (message.obj instanceof a)) {
            try {
                a((a) message.obj);
            } catch (Exception unused) {
            }
        }
    }

    private void j() {
        if (this.h == null) {
            this.h = com.bytedance.sdk.openadsdk.d.a.a(this, this.m);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.b
    public void a(String str, JSONObject jSONObject) {
        c(str, jSONObject);
    }
}
