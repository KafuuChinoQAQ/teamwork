package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NativeExpressView extends FrameLayout implements f, ak.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ak f1786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TTAdDislike f1787b;
    private TTDislikeDialogAbstract c;
    private String d;
    protected final AtomicBoolean e;
    protected final Context f;
    protected SSWebView g;
    protected w h;
    protected String i;
    protected AdSlot j;
    protected k k;
    protected TTNativeExpressAd.ExpressVideoAdListener l;
    protected FrameLayout m;
    protected boolean n;
    protected boolean o;
    private String p;
    private int q;
    private int r;
    private TTNativeExpressAd.ExpressAdInteractionListener s;
    private b t;
    private c u;
    private final Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> v;
    private final AtomicBoolean w;
    private String x;
    private String y;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("NativeExpressView.java", NativeExpressView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract", "", "", "", "void"), 440);
    }

    private void l() {
    }

    public NativeExpressView(Context context, k kVar, AdSlot adSlot, String str) {
        super(context);
        this.e = new AtomicBoolean(false);
        this.i = "embeded_ad";
        this.v = Collections.synchronizedMap(new HashMap());
        this.w = new AtomicBoolean(true);
        this.x = null;
        this.o = false;
        this.y = "{\"id\":0,\"tplId\":0,\"title\":\"\",\"data\":{\"id\":\"root\",\"type\":\"vessel\",\"values\":{\"widthMode\":\"fixed\",\"width\":320,\"height\":320},\"children\":[[{\"type\":\"text\",\"values\":{\"fontSize\":19,\"fontWeight\":500,\"color\":\"#222222\",\"lineHeight\":1.3,\"data\":\"title\"}}],[{\"type\":\"text\",\"values\":{\"fontSize\":15,\"fontWeight\":500,\"color\":\"#999999\",\"lineHeight\":1,\"data\":\"subtitle\"}}],[{\"type\":\"image\",\"values\":{},\"children\":[]}],[{\"type\":\"vessel\",\"values\":{\"height\":40,\"paddingTop\":10,\"paddingRight\":15,\"paddingBottom\":10,\"paddingLeft\":15},\"children\":[[{\"type\":\"logo\",\"values\":{}},{\"type\":\"text\",\"values\":{\"widthMode\":\"auto\",\"paddingTop\":3,\"paddingRight\":0,\"paddingBottom\":3,\"paddingLeft\":6,\"fontSize\":12,\"color\":\"#999999\",\"lineHeight\":1,\"data\":\"source\"}},{\"type\":\"text\",\"values\":{\"widthMode\":\"auto\",\"paddingTop\":3,\"paddingRight\":0,\"paddingBottom\":3,\"paddingLeft\":10,\"fontSize\":12,\"color\":\"#999999\",\"lineHeight\":1,\"data\":\"time\"}},{\"type\":\"empty\",\"values\":{\"height\":18}},{\"type\":\"dislike\",\"values\":{}}]]}]]}}";
        this.i = str;
        this.f = context;
        this.k = kVar;
        this.j = adSlot;
        a();
    }

    protected void a() {
        try {
            HandlerThread handlerThread = new HandlerThread("tt-express-render");
            handlerThread.start();
            this.f1786a = new ak(handlerThread.getLooper(), this);
        } catch (Throwable unused) {
            this.f1786a = new ak(Looper.getMainLooper(), this);
        }
        setBackgroundColor(0);
        this.g = new SSWebView(this.f);
        this.g.setBackgroundColor(0);
        addView(this.g, new FrameLayout.LayoutParams(-1, -1));
        c();
        b();
        d();
    }

    private void c() {
        this.d = this.k.J();
        this.p = this.k.M();
        this.r = 2802;
        this.q = ah.a(this.i);
        this.x = this.j.getCodeId();
    }

    protected void b() {
        this.h = new w(this.f);
        this.h.a(this.g).a(this.k).a(this.d).b(this.p).a(this.q).c(ah.g(this.k)).a(this).a(getTemplateInfo());
    }

    public WebView getWebView() {
        return this.g;
    }

    private void d() {
        a(this.g);
        this.g.setWebViewClient(new d(this.f, this.h, this.k));
        this.g.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.h, null));
        this.g.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                if (NativeExpressView.this.v.containsKey(str)) {
                    com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = (com.bytedance.sdk.openadsdk.downloadnew.core.a) NativeExpressView.this.v.get(str);
                    if (aVar != null) {
                        aVar.f();
                        return;
                    }
                    return;
                }
                String strA = null;
                if (NativeExpressView.this.k != null && NativeExpressView.this.k.z() != null) {
                    strA = NativeExpressView.this.k.z().a();
                }
                com.bytedance.sdk.openadsdk.downloadnew.core.a aVarA = com.bytedance.sdk.openadsdk.downloadnew.a.a(NativeExpressView.this.f, str, strA);
                NativeExpressView.this.v.put(str, aVarA);
                aVarA.f();
            }
        });
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.f).a(true).a(sSWebView);
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            sSWebView.clearCache(true);
            sSWebView.clearHistory();
            WebSettings settings = sSWebView.getSettings();
            settings.setUserAgentString(q.a(sSWebView, this.r));
            if (Build.VERSION.SDK_INT >= 21) {
                settings.setMixedContentMode(0);
            }
            settings.setJavaScriptEnabled(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setCacheMode(2);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setAppCacheEnabled(true);
            settings.setAllowFileAccess(true);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            settings.setUseWideViewPort(true);
        } catch (Exception e) {
            t.e("NativeExpressView", e.toString());
        }
    }

    public void setVideoAdListener(TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener) {
        this.l = expressVideoAdListener;
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        this.c = tTDislikeDialogAbstract;
    }

    public void setDislike(TTAdDislike tTAdDislike) {
        this.f1787b = tTAdDislike;
    }

    public void setExpressInteractionListener(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        this.s = expressAdInteractionListener;
    }

    public void setClickCreativeListener(b bVar) {
        this.t = bVar;
    }

    public void setClickListener(c cVar) {
        this.u = cVar;
    }

    public void g() {
        if (this.h == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.h.a("expressShow", jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void h() {
        this.f1786a.sendEmptyMessageDelayed(1, 5000L);
        if (!com.bytedance.sdk.openadsdk.core.widget.webview.a.a.f()) {
            a(false, 0.0f, 0.0f, 102);
            return;
        }
        p pVarB = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(this.k);
        if (pVarB == null && !e()) {
            a(false, 0.0f, 0.0f, 103);
            return;
        }
        String strF = pVarB != null ? pVarB.f() : null;
        if (e() && !TextUtils.isEmpty(this.k.u().a())) {
            strF = this.k.u().a();
        }
        if (com.bytedance.sdk.openadsdk.core.widget.webview.a.f.b(strF)) {
            a(false, 0.0f, 0.0f, 103);
            return;
        }
        if (this.g == null) {
            this.g = new SSWebView(this.f);
            this.g.setBackgroundColor(0);
            addView(this.g, new FrameLayout.LayoutParams(-1, -1));
            b();
            d();
        }
        this.g.loadUrl(com.bytedance.sdk.openadsdk.core.widget.webview.a.a.e().c());
    }

    private boolean e() {
        k kVar = this.k;
        return (kVar == null || kVar.u() == null || TextUtils.isEmpty(this.k.u().e())) ? false : true;
    }

    private JSONObject getTemplateInfo() {
        String strE;
        String strF;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "android");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.j.getExpressViewAcceptedWidth());
            jSONObject2.put("height", this.j.getExpressViewAcceptedHeight());
            if (this.o) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            jSONObject.put("creative", getCreativeJson());
            if (this.k.u() != null) {
                strE = this.k.u().e();
                strF = this.k.u().f();
            } else {
                strE = null;
                strF = null;
            }
            if (!TextUtils.isEmpty(strE)) {
                this.y = strE;
            } else if (com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(this.k) != null) {
                this.y = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(this.k).e();
            }
            jSONObject.put("template_Plugin", this.y);
            jSONObject.put("diff_template_Plugin", strF);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject getCreativeJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", this.k.I());
            if (this.k.z() != null) {
                jSONObject.put("icon", this.k.z().a());
            }
            JSONArray jSONArray = new JSONArray();
            if (this.k.C() != null) {
                for (int i = 0; i < this.k.C().size(); i++) {
                    com.bytedance.sdk.openadsdk.core.e.j jVar = this.k.C().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", jVar.c());
                    jSONObject2.put("width", jVar.b());
                    jSONObject2.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, jVar.a());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", this.k.N());
            jSONObject.put("interaction_type", this.k.y());
            jSONObject.put(Message.TITLE, this.k.G());
            jSONObject.put(Message.DESCRIPTION, this.k.H());
            jSONObject.put("source", this.k.x());
            if (this.k.K() != null) {
                jSONObject.put("comment_num", this.k.K().f());
                jSONObject.put("score", this.k.K().e());
                jSONObject.put("app_size", this.k.K().g());
                jSONObject.put("app", this.k.K().h());
            }
            if (this.k.w() != null) {
                jSONObject.put("video", this.k.w().k());
            }
            if (this.k.u() != null) {
                jSONObject.put("dynamic_creative", this.k.u().g());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void a(m mVar) {
        if (mVar == null) {
            a(false, 0.0f, 0.0f, 105);
            return;
        }
        if (mVar.a()) {
            double dB = mVar.b();
            double dC = mVar.c();
            float f = (float) dB;
            int iA = (int) ai.a(this.f, f);
            float f2 = (float) dC;
            int iA2 = (int) ai.a(this.f, f2);
            t.e("ExpressView", "width:" + iA);
            t.e("ExpressView", "height:" + iA2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.g.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(iA, iA2);
            }
            layoutParams.width = iA;
            layoutParams.height = iA2;
            this.g.setLayoutParams(layoutParams);
            a(true, f, f2, 0);
            return;
        }
        a(false, 0.0f, 0.0f, mVar.h());
    }

    public void a(int i, com.bytedance.sdk.openadsdk.core.e.i iVar) {
        if (i == -1 || iVar == null) {
            return;
        }
        int i2 = iVar.f1666a;
        int i3 = iVar.f1667b;
        int i4 = iVar.c;
        int i5 = iVar.d;
        switch (i) {
            case 1:
                FrameLayout frameLayout = this.m;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                c cVar = this.u;
                if (cVar != null) {
                    cVar.a(iVar);
                    this.u.a(this, i2, i3, i4, i5);
                }
                TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.s;
                if (expressAdInteractionListener != null) {
                    expressAdInteractionListener.onAdClicked(this, this.k.y());
                    return;
                }
                return;
            case 2:
                b bVar = this.t;
                if (bVar != null) {
                    bVar.a(iVar);
                    this.t.a(this, i2, i3, i4, i5);
                }
                TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener2 = this.s;
                if (expressAdInteractionListener2 != null) {
                    expressAdInteractionListener2.onAdClicked(this, this.k.y());
                    return;
                }
                return;
            case 3:
                TTDislikeDialogAbstract tTDislikeDialogAbstract = this.c;
                if (tTDislikeDialogAbstract != null) {
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, tTDislikeDialogAbstract);
                    try {
                        tTDislikeDialogAbstract.show();
                        return;
                    } finally {
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                    }
                }
                TTAdDislike tTAdDislike = this.f1787b;
                if (tTAdDislike != null) {
                    tTAdDislike.showDislikeDialog();
                    return;
                }
                return;
            case 4:
                FrameLayout frameLayout2 = this.m;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                StringBuilder sb = new StringBuilder();
                sb.append("创意....mAdType=");
                sb.append(this.i);
                sb.append(",!mVideoPause=");
                sb.append(!this.n);
                sb.append("，isAutoPlay=");
                sb.append(ah.h(this.k));
                t.b("ClickCreativeListener", sb.toString());
                if ("embeded_ad".equals(this.i) && f() && !this.n && ah.h(this.k)) {
                    t.b("ClickCreativeListener", "创意....");
                    b bVar2 = this.t;
                    if (bVar2 != null) {
                        bVar2.a(iVar);
                        this.t.a(this, i2, i3, i4, i5);
                    }
                } else {
                    t.b("ClickCreativeListener", "普通....");
                    c cVar2 = this.u;
                    if (cVar2 != null) {
                        cVar2.a(iVar);
                        this.u.a(this, i2, i3, i4, i5);
                    }
                }
                TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener3 = this.s;
                if (expressAdInteractionListener3 != null) {
                    expressAdInteractionListener3.onAdClicked(this, this.k.y());
                    return;
                }
                return;
            default:
                return;
        }
    }

    private boolean f() {
        k kVar = this.k;
        return kVar != null && kVar.e() == 1 && (this.k.N() == 5 || this.k.N() == 15);
    }

    private void a(int i) {
        com.bytedance.sdk.openadsdk.f.a.a().h(com.bytedance.sdk.openadsdk.f.a.d.b().a(getAdSlotType()).c(this.x).f(ah.h(this.p)).b(i).g(com.bytedance.sdk.openadsdk.core.g.a(i)));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    private int getAdSlotType() {
        byte b2;
        String str = this.i;
        int iHashCode = str.hashCode();
        if (iHashCode != -1364000502) {
            if (iHashCode != -764631662) {
                if (iHashCode != -712491894) {
                    if (iHashCode == 1912999166 && str.equals("draw_ad")) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                } else if (str.equals("embeded_ad")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("fullscreen_interstitial_ad")) {
                b2 = 3;
            } else {
                b2 = -1;
            }
        } else if (str.equals("rewarded_video")) {
            b2 = 2;
        } else {
            b2 = -1;
        }
        switch (b2) {
            case 0:
                return 5;
            case 1:
                return 9;
            case 2:
                return 7;
            case 3:
                return 8;
            default:
                return 5;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        k();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        k();
    }

    private void k() {
        this.w.getAndSet(false);
    }

    public void i() {
        SSWebView sSWebView = this.g;
        if (sSWebView != null) {
            sSWebView.resumeTimers();
        }
    }

    public void j() {
        try {
            if (this.g != null) {
                z.a(this.f, this.g);
                z.a(this.g);
                this.g = null;
            }
            this.h = null;
            this.f1787b = null;
            this.c = null;
            this.j = null;
            this.k = null;
            this.s = null;
            this.t = null;
            this.u = null;
            this.v.clear();
            this.l = null;
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            m();
        } catch (Throwable th) {
            t.c("NativeExpressView", "detach error", th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        l();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(android.os.Message message) {
        if (message.what == 1) {
            this.f1786a.removeCallbacksAndMessages(null);
            a(false, 0.0f, 0.0f, 107);
        }
    }

    protected void a(final boolean z, final float f, final float f2, final int i) {
        if (this.e.getAndSet(true)) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            b(z, f, f2, i);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.2
                @Override // java.lang.Runnable
                public void run() {
                    NativeExpressView.this.b(z, f, f2, i);
                }
            });
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z, float f, float f2, int i) {
        if (z) {
            TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.s;
            if (expressAdInteractionListener != null) {
                expressAdInteractionListener.onRenderSuccess(this, f, f2);
                return;
            }
            return;
        }
        TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener2 = this.s;
        if (expressAdInteractionListener2 != null) {
            expressAdInteractionListener2.onRenderFail(this, com.bytedance.sdk.openadsdk.core.g.a(i), i);
        }
        a(i);
    }

    private void m() {
        ak akVar = this.f1786a;
        if (akVar == null || akVar.getLooper() == null || this.f1786a.getLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            t.b("NativeExpressView", "mRenderTimeOutHandler onLooperQuit............");
            this.f1786a.getLooper().quit();
        } catch (Throwable th) {
            t.a("NativeExpressView", "mRenderTimeOutHandler onLooperQuit error: ", th);
        }
    }
}
