package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteCallbackList;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.ITTAppDownloadListener;
import com.bytedance.sdk.openadsdk.c.j;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeToast;
import com.bytedance.sdk.openadsdk.core.a.e;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.b.b;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.e.c;
import com.bytedance.sdk.openadsdk.e.d;
import com.bytedance.sdk.openadsdk.utils.HomeWatcherReceiver;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.WebView;
import com.vivo.push.util.VivoPushException;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.a.a.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class TTBaseVideoActivity extends Activity implements b, c, HomeWatcherReceiver.a, ak.a {
    protected static RemoteCallbackList<ITTAppDownloadListener> Z;
    private static final a.InterfaceC0333a ajc$tjp_0 = null;
    com.bytedance.sdk.openadsdk.downloadnew.core.a A;
    w B;
    w C;
    HomeWatcherReceiver D;
    String G;
    String H;
    int I;
    int J;
    String K;
    int M;
    int P;
    protected com.bytedance.sdk.openadsdk.core.widget.a X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TopProxyLayout f1340a;
    protected com.bytedance.sdk.openadsdk.e.b aA;
    private e aB;
    private boolean aC;
    private d aD;
    private boolean aE;
    private AtomicBoolean aF;
    private View.OnClickListener aG;
    private boolean aH;
    private ExecutorService aI;
    private int aJ;
    protected IListenerManager aa;
    protected String ab;
    LinearLayout af;
    TTRoundRectImageView ag;
    TextView ah;
    TTRatingBar ai;
    TextView aj;
    TextView ak;
    boolean ap;
    TextView aq;
    String aw;
    boolean ax;
    View ay;
    protected com.bytedance.sdk.openadsdk.e.a az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    RelativeLayout f1341b;
    Context c;
    SSWebView d;
    SSWebView e;
    ImageView f;
    RelativeLayout g;
    TTRoundRectImageView h;
    TextView i;
    TextView j;
    TextView k;
    FrameLayout l;
    FrameLayout m;
    FrameLayout n;
    TTRatingBar o;
    k p;
    j q;
    String r;
    long t;
    String u;
    int v;
    RewardDislikeDialog x;
    RewardDislikeToast y;
    com.bytedance.sdk.openadsdk.core.video.nativevideo.c z;
    boolean s = true;
    boolean w = false;
    final ak E = new ak(Looper.getMainLooper(), this);
    final Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> F = Collections.synchronizedMap(new HashMap());
    boolean L = false;
    int N = 5;
    int O = 3;
    final AtomicBoolean Q = new AtomicBoolean(false);
    final AtomicBoolean R = new AtomicBoolean(false);
    final AtomicBoolean S = new AtomicBoolean(false);
    final AtomicBoolean T = new AtomicBoolean(false);
    final AtomicBoolean U = new AtomicBoolean(false);
    final AtomicBoolean V = new AtomicBoolean(false);
    protected final AtomicBoolean W = new AtomicBoolean(false);
    protected final String Y = Build.MODEL;
    protected boolean ac = false;
    protected boolean ad = false;
    protected int ae = 0;
    AtomicBoolean al = new AtomicBoolean(true);
    int am = 0;
    String an = "";
    int ao = 7;
    long ar = 0;
    int as = 0;
    long at = 0;
    long au = 0;
    AtomicBoolean av = new AtomicBoolean(false);

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("TTBaseVideoActivity.java", TTBaseVideoActivity.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onBackPressed", "com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity", "", "", "", "void"), 1654);
    }

    public TTBaseVideoActivity() {
        this.aw = this instanceof TTRewardVideoActivity ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.ax = false;
        this.aE = true;
        this.aF = new AtomicBoolean(false);
        this.ay = null;
        this.aG = new AnonymousClass2();
        this.aH = false;
        this.az = new com.bytedance.sdk.openadsdk.e.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.e.a
            public int a() {
                int measuredHeight = TTBaseVideoActivity.this.d != null ? TTBaseVideoActivity.this.d.getMeasuredHeight() : -1;
                t.c("TTAndroidObject", "mWebView>>>>height=" + measuredHeight);
                return measuredHeight <= 0 ? ai.d(TTBaseVideoActivity.this.c) : measuredHeight;
            }

            @Override // com.bytedance.sdk.openadsdk.e.a
            public int b() {
                int measuredWidth = TTBaseVideoActivity.this.d != null ? TTBaseVideoActivity.this.d.getMeasuredWidth() : -1;
                t.c("TTAndroidObject", "mWebView>>>>width=" + measuredWidth);
                return measuredWidth <= 0 ? ai.c(TTBaseVideoActivity.this.c) : measuredWidth;
            }
        };
        this.aA = new com.bytedance.sdk.openadsdk.e.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.e.b
            public void a() {
                TTBaseVideoActivity.this.O();
            }
        };
        this.aJ = -1;
    }

    static {
        ajc$preClinit();
        Z = null;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        if (bundle != null) {
            this.aC = bundle.getBoolean("is_bar_click_first");
        }
        super.onCreate(bundle);
        if (h.b().k()) {
            getWindow().addFlags(2621440);
        }
        try {
            requestWindowFeature(1);
            getWindow().addFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            n.a(this);
        } catch (Throwable unused2) {
        }
        if (bundle != null && bundle.getLong("video_current") > 0) {
            this.t = bundle.getLong("video_current", 0L);
        }
        this.c = this;
        this.aD = new d(getApplicationContext());
        this.aD.a(this);
        this.aJ = this.aD.c();
        t.b("onVolumeChanged", "onCreate >>>>>> mVolume = " + this.aJ);
    }

    void a() {
        if (this.N == 15) {
            TextView textView = this.i;
            if (textView != null) {
                textView.setMaxWidth((int) ai.a(this, 153.0f));
            }
        } else {
            TextView textView2 = this.i;
            if (textView2 != null) {
                textView2.setMaxWidth((int) ai.a(this, 404.0f));
            }
            d(false);
        }
        if (this instanceof TTFullScreenVideoActivity) {
            ai.a(this.f1341b, 0);
        }
    }

    void b() {
        this.O = this.p.n();
        if (this.O == -200) {
            this.O = n.h().k(this.P + "");
        }
        if (this.O == -1 && this.s) {
            ai.a(this.f1341b, 0);
        }
    }

    protected void c() {
        this.f1340a = (TopProxyLayout) findViewById(ab.e(this, "tt_top_layout_proxy"));
        TopProxyLayout topProxyLayout = this.f1340a;
        if (topProxyLayout != null) {
            topProxyLayout.a(this instanceof TTRewardVideoActivity, this.p);
        }
        this.e = (SSWebView) findViewById(ab.e(this, "tt_browser_webview_loading"));
        this.d = (SSWebView) findViewById(ab.e(this, "tt_reward_browser_webview"));
        this.g = (RelativeLayout) findViewById(ab.e(this, "tt_video_ad_close_layout"));
        this.f = (ImageView) findViewById(ab.e(this, "tt_video_ad_close"));
        this.aq = (TextView) findViewById(ab.e(this, "tt_ad_logo"));
        this.l = (FrameLayout) findViewById(ab.e(this, "tt_video_reward_container"));
        this.m = (FrameLayout) findViewById(ab.e(this, "tt_click_upper_non_content_layout"));
        this.n = (FrameLayout) findViewById(ab.e(this, "tt_click_lower_non_content_layout"));
        this.af = (LinearLayout) findViewById(ab.e(this, "tt_reward_full_endcard_backup"));
        this.k = (TextView) findViewById(ab.e(this, "tt_reward_ad_download"));
        this.f1341b = (RelativeLayout) findViewById(ab.e(this, "tt_video_reward_bar"));
        this.h = (TTRoundRectImageView) findViewById(ab.e(this, "tt_reward_ad_icon"));
        this.i = (TextView) findViewById(ab.e(this, "tt_reward_ad_appname"));
        this.j = (TextView) findViewById(ab.e(this, "tt_comment_vertical"));
        this.o = (TTRatingBar) findViewById(ab.e(this, "tt_rb_score"));
        TTRatingBar tTRatingBar = this.o;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.o.setStarFillNum(4);
            this.o.setStarImageWidth(ai.c(this, 15.0f));
            this.o.setStarImageHeight(ai.c(this, 14.0f));
            this.o.setStarImagePadding(ai.c(this, 4.0f));
            this.o.a();
        }
        k kVar = this.p;
        if (kVar != null && kVar.o()) {
            this.d.setBackgroundColor(WebView.NIGHT_MODE_COLOR);
            this.e.setBackgroundColor(WebView.NIGHT_MODE_COLOR);
            if (this.p.c() == 1) {
                ai.a(this.l, 8);
                ai.a(this.m, 8);
                ai.a(this.n, 8);
                ai.a(this.f1341b, 8);
                ai.a(this.i, 8);
                ai.a(this.h, 8);
                ai.a(this.j, 8);
                ai.a(this.o, 8);
                ai.a(this.f, 8);
                ai.a(this.g, 8);
                ai.a(this.d, 4);
                ai.a(this.e, 0);
                ai.a(this.k, 8);
                ai.a(this.aq, 8);
                TopProxyLayout topProxyLayout2 = this.f1340a;
                if (topProxyLayout2 != null) {
                    topProxyLayout2.setShowSound(false);
                }
            }
        }
        SSWebView sSWebView = this.d;
        if (sSWebView != null) {
            sSWebView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (Build.VERSION.SDK_INT >= 16) {
                        TTBaseVideoActivity.this.d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    } else {
                        TTBaseVideoActivity.this.d.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }
                    int measuredWidth = TTBaseVideoActivity.this.d.getMeasuredWidth();
                    int measuredHeight = TTBaseVideoActivity.this.d.getMeasuredHeight();
                    if (TTBaseVideoActivity.this.d.getVisibility() == 0) {
                        TTBaseVideoActivity.this.a(measuredWidth, measuredHeight);
                    }
                }
            });
        }
        I();
        if (!this.s) {
            ai.a(this.f1341b, 4);
        }
        try {
            if (this.ac && this.p != null && this.p.N() == 5) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.k.getLayoutParams();
                layoutParams.height = (int) ai.a(this, 55.0f);
                layoutParams.topMargin = (int) ai.a(this, 20.0f);
                this.k.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f1341b.getLayoutParams();
                layoutParams2.bottomMargin = (int) ai.a(this, 12.0f);
                this.f1341b.setLayoutParams(layoutParams2);
            }
        } catch (Throwable unused) {
        }
        if (this.p == null || !this.ac || this.l == null) {
            return;
        }
        int iC = ai.c((Context) this);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.l.getLayoutParams();
        layoutParams3.width = iC;
        int i = (iC * 9) / 16;
        layoutParams3.height = i;
        this.l.setLayoutParams(layoutParams3);
        this.ae = (ai.d(this) - i) / 2;
        t.e("TTBaseVideoActivity", "NonContentAreaHeight:" + this.ae);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        com.bytedance.sdk.openadsdk.c.d.b(this, this.p, str, str2, (JSONObject) null);
    }

    private String G() {
        k kVar;
        String strO = n.h().o();
        t.c("Playable", "getPlayableLoadH5Url->loadH5Url=" + strO);
        if (TextUtils.isEmpty(strO) || (kVar = this.p) == null || kVar.K() == null) {
            return strO;
        }
        String str = this.N == 15 ? "portrait" : "landscape";
        String strC = this.p.K().c();
        int iE = this.p.K().e();
        int iF = this.p.K().f();
        String strA = this.p.z().a();
        String strJ = this.p.J();
        String strD = this.p.K().d();
        String strB = this.p.K().b();
        String strC2 = this.p.K().c();
        String strG = this.p.G();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("appname=");
        stringBuffer.append(URLEncoder.encode(strC));
        stringBuffer.append("&stars=");
        stringBuffer.append(iE);
        stringBuffer.append("&comments=");
        stringBuffer.append(iF);
        stringBuffer.append("&icon=");
        stringBuffer.append(URLEncoder.encode(strA));
        stringBuffer.append("&downloading=");
        stringBuffer.append(true);
        stringBuffer.append("&id=");
        stringBuffer.append(URLEncoder.encode(strJ));
        stringBuffer.append("&pkg_name=");
        stringBuffer.append(URLEncoder.encode(strD));
        stringBuffer.append("&download_url=");
        stringBuffer.append(URLEncoder.encode(strB));
        stringBuffer.append("&name=");
        stringBuffer.append(URLEncoder.encode(strC2));
        stringBuffer.append("&orientation=");
        stringBuffer.append(str);
        stringBuffer.append("&apptitle=");
        stringBuffer.append(URLEncoder.encode(strG));
        String str2 = strO + "?" + stringBuffer.toString();
        t.c("Playable", "Playable-loadH5Url=" + str2);
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        SSWebView sSWebView;
        if (this.aF.getAndSet(true) || (sSWebView = this.d) == null || this.e == null) {
            return;
        }
        ai.a(sSWebView, 0);
        ai.a(this.e, 8);
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.c).a(false).b(false).a(sSWebView);
        sSWebView.getSettings().setUserAgentString(q.a(sSWebView, this.J));
        if (Build.VERSION.SDK_INT >= 21) {
            sSWebView.getSettings().setMixedContentMode(0);
        }
    }

    protected boolean d() {
        if (this.e == null) {
            return false;
        }
        String strG = G();
        if (TextUtils.isEmpty(strG)) {
            return false;
        }
        this.e.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.webview.c(this.c, this.C, this.p.J(), null) { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(android.webkit.WebView webView, String str) {
                if (TTBaseVideoActivity.this.aE) {
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    tTBaseVideoActivity.a(tTBaseVideoActivity.aw, "loading_h5_success");
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedHttpError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                TTBaseVideoActivity.this.aE = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTBaseVideoActivity.this.aE = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(android.webkit.WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                TTBaseVideoActivity.this.aE = false;
            }
        });
        this.e.loadUrl(strG);
        this.e.getSettings().setDisplayZoomControls(false);
        this.e.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.C, this.q));
        this.e.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.8
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                if (TTBaseVideoActivity.this.F.containsKey(str)) {
                    com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = TTBaseVideoActivity.this.F.get(str);
                    if (aVar != null) {
                        aVar.f();
                    }
                } else {
                    String strA = null;
                    if (TTBaseVideoActivity.this.p != null && TTBaseVideoActivity.this.p.z() != null) {
                        strA = TTBaseVideoActivity.this.p.z().a();
                    }
                    com.bytedance.sdk.openadsdk.downloadnew.core.a aVarA = com.bytedance.sdk.openadsdk.downloadnew.a.a(TTBaseVideoActivity.this, str, strA);
                    TTBaseVideoActivity.this.F.put(str, aVarA);
                    aVarA.f();
                }
                TTBaseVideoActivity.this.N();
            }
        });
        return true;
    }

    protected void a(String str) {
        SSWebView sSWebView = this.d;
        if (sSWebView == null) {
            return;
        }
        this.q = new j(this, this.p, sSWebView).a(true);
        this.q.a(str);
        this.d.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.webview.c(this.c, this.B, this.G, this.q) { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.9
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, String str2) {
                if (TTBaseVideoActivity.this.p.o()) {
                    String strH = TTBaseVideoActivity.this.p.w().h();
                    return com.bytedance.sdk.openadsdk.core.h.a.a().a(TTBaseVideoActivity.this.p.w().i(), strH, str2);
                }
                return super.shouldInterceptRequest(webView, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            @TargetApi(21)
            public WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                } catch (Throwable th) {
                    t.c("TTBaseVideoActivity", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(android.webkit.WebView webView, int i, String str2, String str3) {
                TTBaseVideoActivity.this.al.set(false);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.am = i;
                tTBaseVideoActivity.an = str2;
                super.onReceivedError(webView, i, str2, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                TTBaseVideoActivity.this.al.set(false);
                if (webResourceError != null && webResourceError.getDescription() != null) {
                    TTBaseVideoActivity.this.am = webResourceError.getErrorCode();
                    TTBaseVideoActivity.this.an = webResourceError.getDescription().toString();
                }
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest != null && webResourceRequest.getUrl() != null && TTBaseVideoActivity.this.K.equals(webResourceRequest.getUrl().toString())) {
                    TTBaseVideoActivity.this.al.set(false);
                    if (webResourceResponse != null) {
                        TTBaseVideoActivity.this.am = webResourceResponse.getStatusCode();
                        TTBaseVideoActivity.this.an = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(android.webkit.WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                try {
                    if (TTBaseVideoActivity.this.al.get() && TTBaseVideoActivity.this.p.c() == 1 && TTBaseVideoActivity.this.p.o()) {
                        TTBaseVideoActivity.this.H();
                        TTBaseVideoActivity.this.b(true);
                        if (this.f1962b != null) {
                            this.f1962b.b(true);
                        }
                        TTBaseVideoActivity.this.a(TTBaseVideoActivity.this.aw, "py_loading_success");
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageStarted(android.webkit.WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
                if (TTBaseVideoActivity.this.p != null && TTBaseVideoActivity.this.p.o() && TTBaseVideoActivity.this.p.c() == 1) {
                    boolean z = TTBaseVideoActivity.this instanceof TTRewardVideoActivity;
                    int iO = n.h().o(String.valueOf(TTBaseVideoActivity.this.P));
                    int iA = n.h().a(String.valueOf(TTBaseVideoActivity.this.P), z);
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    long j = iA;
                    tTBaseVideoActivity.at = j;
                    tTBaseVideoActivity.au = j;
                    tTBaseVideoActivity.E.sendEmptyMessageDelayed(600, iA * 1000);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 700;
                    messageObtain.arg1 = iO;
                    TTBaseVideoActivity.this.E.sendMessage(messageObtain);
                    TTBaseVideoActivity.this.ar = System.currentTimeMillis();
                    HashMap map = null;
                    if (!TextUtils.isEmpty(TTBaseVideoActivity.this.ab)) {
                        map = new HashMap();
                        map.put("rit_scene", TTBaseVideoActivity.this.ab);
                    }
                    if (z) {
                        com.bytedance.sdk.openadsdk.c.d.a(this.c, TTBaseVideoActivity.this.p, "rewarded_video", map);
                    } else {
                        com.bytedance.sdk.openadsdk.c.d.a(this.c, TTBaseVideoActivity.this.p, "fullscreen_interstitial_ad", map);
                    }
                    TTBaseVideoActivity.this.L();
                    TTBaseVideoActivity.this.av.set(true);
                }
            }
        });
        a(this.d);
        if (this.p.c() == 1 && this.p.o()) {
            a(this.e);
            d();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            SSWebView sSWebView2 = this.d;
            SSWebView.setWebContentsDebuggingEnabled(this.ap);
            if (this.ap) {
                this.d.getSettings().setDomStorageEnabled(true);
            }
        }
        this.d.loadUrl(this.K);
        if ("reward_endcard".equals(str)) {
            this.d.setLayerType(1, null);
            this.d.setBackgroundColor(-1);
        }
        this.d.getSettings().setDisplayZoomControls(false);
        this.d.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.B, this.q));
        this.d.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.10
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                if (TTBaseVideoActivity.this.F.containsKey(str2)) {
                    com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = TTBaseVideoActivity.this.F.get(str2);
                    if (aVar != null) {
                        aVar.f();
                    }
                } else {
                    String strA = null;
                    if (TTBaseVideoActivity.this.p != null && TTBaseVideoActivity.this.p.z() != null) {
                        strA = TTBaseVideoActivity.this.p.z().a();
                    }
                    com.bytedance.sdk.openadsdk.downloadnew.core.a aVarA = com.bytedance.sdk.openadsdk.downloadnew.a.a(TTBaseVideoActivity.this, str2, strA);
                    TTBaseVideoActivity.this.F.put(str2, aVarA);
                    aVarA.f();
                }
                TTBaseVideoActivity.this.N();
            }
        });
    }

    protected void b(String str) {
        if (this.p.c() == 1 && this.p.o()) {
            return;
        }
        boolean zA = a(this.t, false);
        this.R.set(true);
        if (zA) {
            return;
        }
        n();
        HashMap map = new HashMap();
        map.put("vbtt_skip_type", 1);
        a(str, map);
    }

    protected void e() {
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(this.ad ? u() : t());
        }
    }

    protected void f() {
        String str;
        if (this.j == null) {
            return;
        }
        int iF = this.p.K() != null ? this.p.K().f() : 6870;
        String strA = ab.a(this, "tt_comment_num");
        if (iF > 10000) {
            str = (iF / VivoPushException.REASON_CODE_ACCESS) + "万";
        } else {
            str = iF + "";
        }
        this.j.setText(String.format(strA, str));
    }

    protected void g() {
        if (this.h != null) {
            if (this.p.z() != null && !TextUtils.isEmpty(this.p.z().a())) {
                com.bytedance.sdk.openadsdk.g.e.a(this.c).a(this.p.z().a(), this.h);
            } else {
                this.h.setImageResource(ab.d(this, "tt_ad_logo_small"));
            }
        }
        if (this.i != null) {
            if (this.N == 15 && this.p.K() != null && !TextUtils.isEmpty(this.p.K().c())) {
                this.i.setText(this.p.K().c());
            } else {
                this.i.setText(this.p.G());
            }
        }
    }

    protected void h() {
        this.K = this.p.w() != null ? this.p.w().h() : null;
        if (TextUtils.isEmpty(this.K) || this.N != 15) {
            return;
        }
        if (this.K.contains("?")) {
            this.K += "&orientation=portrait";
            return;
        }
        this.K += "?orientation=portrait";
    }

    protected void a(boolean z) {
        TopProxyLayout topProxyLayout = this.f1340a;
        if (topProxyLayout != null) {
            topProxyLayout.setSoundMute(z);
        }
    }

    protected void i() {
        if (this.p.o() && this.p.c() == 1) {
            TextView textView = this.aq;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.aq;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
    }

    protected void j() {
        TextView textView = this.aq;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void I() {
        this.af = (LinearLayout) findViewById(ab.e(this, "tt_reward_full_endcard_backup"));
        this.ag = (TTRoundRectImageView) findViewById(ab.e(this, "tt_reward_ad_icon_backup"));
        this.ah = (TextView) findViewById(ab.e(this, "tt_reward_ad_appname_backup"));
        this.ai = (TTRatingBar) findViewById(ab.e(this, "tt_rb_score_backup"));
        this.aj = (TextView) findViewById(ab.e(this, "tt_comment_backup"));
        this.ak = (TextView) findViewById(ab.e(this, "tt_reward_ad_download_backup"));
        TTRatingBar tTRatingBar = this.ai;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.ai.setStarFillNum(4);
            this.ai.setStarImageWidth(ai.c(this, 16.0f));
            this.ai.setStarImageHeight(ai.c(this, 16.0f));
            this.ai.setStarImagePadding(ai.c(this, 4.0f));
            this.ai.a();
        }
    }

    private void d(boolean z) {
        if (z) {
            return;
        }
        TTRoundRectImageView tTRoundRectImageView = this.ag;
        if (tTRoundRectImageView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tTRoundRectImageView.getLayoutParams();
            layoutParams.setMargins(0, (int) ai.a(this, 50.0f), 0, 0);
            this.ag.setLayoutParams(layoutParams);
        }
        TextView textView = this.ak;
        if (textView != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
            layoutParams2.setMargins(0, (int) ai.a(this, 35.0f), 0, 0);
            layoutParams2.width = (int) ai.a(this, 342.0f);
            this.ak.setLayoutParams(layoutParams2);
        }
    }

    protected void k() {
        String str;
        if (this.ag != null) {
            if (this.p.z() != null && !TextUtils.isEmpty(this.p.z().a())) {
                com.bytedance.sdk.openadsdk.g.e.a(this.c).a(this.p.z().a(), this.ag);
            } else {
                this.ag.setImageResource(ab.d(this, "tt_ad_logo_small"));
            }
        }
        if (this.ah != null) {
            if (this.p.K() != null && !TextUtils.isEmpty(this.p.K().c())) {
                this.ah.setText(this.p.K().c());
            } else {
                this.ah.setText(this.p.G());
            }
        }
        if (this.aj != null) {
            int iF = this.p.K() != null ? this.p.K().f() : 6870;
            String strA = ab.a(this, "tt_comment_num_backup");
            if (iF > 10000) {
                str = (iF / VivoPushException.REASON_CODE_ACCESS) + "万";
            } else {
                str = iF + "";
            }
            this.aj.setText(String.format(strA, str));
        }
        TextView textView = this.ak;
        if (textView != null) {
            textView.setText(t());
        }
    }

    private void J() {
        k kVar = this.p;
        if (kVar == null) {
            return;
        }
        int iD = ah.d(kVar.M());
        com.bytedance.sdk.openadsdk.f.a.d dVarF = com.bytedance.sdk.openadsdk.f.a.d.b().a(this.ao).c(String.valueOf(iD)).f(ah.h(this.p.M()));
        dVarF.b(this.am).g(this.an);
        dVarF.h(this.p.M()).d(this.p.J());
        com.bytedance.sdk.openadsdk.f.a.a().l(dVarF);
    }

    protected void l() {
        if (this.f1341b == null) {
            return;
        }
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f1341b, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    void m() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.ab)) {
            map.put("rit_scene", this.ab);
        }
        this.B = new w(this.c);
        this.B.a(this.d).a(this.p).a(this.G).b(this.H).a(this.I).a(this.ap).a(this.az).a(this.aA).c(ah.g(this.p)).a(map);
        this.C = new w(this);
        this.C.a(this.e).a(this.p).a(this.G).b(this.H).a(this.I).c(ah.g(this.p));
    }

    void n() {
        k kVar;
        if ((Build.VERSION.SDK_INT < 17 || !isDestroyed()) && !isFinishing()) {
            com.bytedance.sdk.openadsdk.core.widget.a aVar = this.X;
            if (aVar != null && aVar.isShowing()) {
                this.X.dismiss();
            }
            RewardDislikeToast rewardDislikeToast = this.y;
            if (rewardDislikeToast != null) {
                rewardDislikeToast.a();
            }
            TopProxyLayout topProxyLayout = this.f1340a;
            if (topProxyLayout != null) {
                topProxyLayout.setShowSkip(false);
                this.f1340a.setShowCountDown(false);
                this.f1340a.setShowDislike(false);
            }
            if (this.Q.getAndSet(true)) {
                return;
            }
            if (!this.al.get() && (kVar = this.p) != null && !kVar.o()) {
                this.d.setVisibility(8);
                ai.a(this.af, 0);
                this.f.setVisibility(0);
                this.g.setVisibility(0);
                M();
                J();
                return;
            }
            this.d.setAlpha(0.0f);
            this.f.setAlpha(0.0f);
            this.g.setAlpha(0.0f);
            this.d.setVisibility(0);
            k kVar2 = this.p;
            if (kVar2 != null && kVar2.o()) {
                int iP = n.h().p(String.valueOf(this.P));
                if (iP == -1) {
                    this.f.setVisibility(0);
                    this.g.setVisibility(0);
                } else if (iP >= 0) {
                    this.E.sendEmptyMessageDelayed(600, iP);
                }
            } else {
                k kVar3 = this.p;
                if (kVar3 != null && !kVar3.o()) {
                    int iL = n.h().l(String.valueOf(this.P));
                    if (iL == -1) {
                        this.f.setVisibility(0);
                        this.g.setVisibility(0);
                    } else if (iL >= 0) {
                        this.E.sendEmptyMessageDelayed(600, iL);
                    }
                }
            }
            this.E.sendEmptyMessageDelayed(500, 20L);
            a(this.L, true);
            b(true);
            j();
            w wVar = this.B;
            if (wVar != null) {
                wVar.b(true);
            }
        }
    }

    boolean o() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        return (cVar == null || cVar.t() == null || !this.z.t().g()) ? false : true;
    }

    protected boolean p() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        return (cVar == null || cVar.t() == null || !this.z.t().i()) ? false : true;
    }

    protected boolean q() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        return cVar != null && cVar.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, JSONObject jSONObject) {
        if (this instanceof TTFullScreenVideoActivity) {
            com.bytedance.sdk.openadsdk.c.d.a(this.c, this.p, "fullscreen_interstitial_ad", str, (JSONObject) null);
        }
        if (this instanceof TTRewardVideoActivity) {
            com.bytedance.sdk.openadsdk.c.d.a(this.c, this.p, "rewarded_video", str, jSONObject);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    void r() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        k kVar;
        if (this.p == null) {
            return;
        }
        this.aB = new e(this, this.p, this instanceof TTRewardVideoActivity ? "rewarded_video" : "fullscreen_interstitial_ad", this.I) { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.11
            @Override // com.bytedance.sdk.openadsdk.core.a.e
            public void a_(View view, int i, int i2, int i3, int i4) {
                TTBaseVideoActivity.this.a(view, i, i2, i3, i4);
                TTBaseVideoActivity.this.aC = view.getId() == ab.e(TTBaseVideoActivity.this, "tt_video_reward_bar");
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.ay = view;
                if (tTBaseVideoActivity.A == null) {
                    TTBaseVideoActivity.this.a(view);
                    return;
                }
                if (view.getId() == ab.e(TTBaseVideoActivity.this, "tt_rb_score")) {
                    TTBaseVideoActivity.this.a("click_play_star_level", (JSONObject) null);
                    return;
                }
                if (view.getId() == ab.e(TTBaseVideoActivity.this, "tt_comment_vertical")) {
                    TTBaseVideoActivity.this.a("click_play_star_nums", (JSONObject) null);
                } else if (view.getId() == ab.e(TTBaseVideoActivity.this, "tt_reward_ad_appname")) {
                    TTBaseVideoActivity.this.a("click_play_source", (JSONObject) null);
                } else if (view.getId() == ab.e(TTBaseVideoActivity.this, "tt_reward_ad_icon")) {
                    TTBaseVideoActivity.this.a("click_play_logo", (JSONObject) null);
                }
            }
        };
        this.aB.a(this.f1341b);
        if (!TextUtils.isEmpty(this.ab)) {
            HashMap map = new HashMap();
            map.put("rit_scene", this.ab);
            this.aB.a(map);
        }
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.A;
        if (aVar != null) {
            this.aB.a(aVar);
            this.A.a(1, new com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.12
                @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a
                public boolean a(int i, k kVar2, String str, String str2, Object obj) {
                    if (i != 1 || kVar2 == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                        return true;
                    }
                    if (str.equals("rewarded_video") && str2.equals("click_start")) {
                        TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                        tTBaseVideoActivity.a(tTBaseVideoActivity.ay);
                        TTBaseVideoActivity.this.ay = null;
                        return false;
                    }
                    if (str.equals("fullscreen_interstitial_ad") && str2.equals("click_start")) {
                        TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                        tTBaseVideoActivity2.a(tTBaseVideoActivity2.ay);
                        TTBaseVideoActivity.this.ay = null;
                        return false;
                    }
                    if (str.equals("fullscreen_interstitial_ad") || str.equals("rewarded_video")) {
                        switch (str2) {
                            case "click_pause":
                                TTBaseVideoActivity tTBaseVideoActivity3 = TTBaseVideoActivity.this;
                                com.bytedance.sdk.openadsdk.c.d.a(tTBaseVideoActivity3, tTBaseVideoActivity3.p, str, "click_play_pause", (Map<String, Object>) null);
                                return false;
                            case "click_continue":
                                TTBaseVideoActivity tTBaseVideoActivity4 = TTBaseVideoActivity.this;
                                com.bytedance.sdk.openadsdk.c.d.a(tTBaseVideoActivity4, tTBaseVideoActivity4.p, str, "click_play_continue", (Map<String, Object>) null);
                                return false;
                            case "click_open":
                                com.bytedance.sdk.openadsdk.c.d.p(TTBaseVideoActivity.this.c, TTBaseVideoActivity.this.p, str, "click_play_open", null);
                                return false;
                        }
                    }
                    if (str.equals("rewarded_video_landingpage") && "click_open".equals(str2) && TTBaseVideoActivity.this.p.o() && TTBaseVideoActivity.this.p.c() == 1) {
                        com.bytedance.sdk.openadsdk.c.d.p(TTBaseVideoActivity.this.c, TTBaseVideoActivity.this.p, str, "click_play_open", null);
                        return false;
                    }
                    return true;
                }
            });
        }
        k kVar2 = this.p;
        if (kVar2 != null && kVar2.i() != null) {
            if (this.p.i().e) {
                this.k.setOnClickListener(this.aB);
                this.k.setOnTouchListener(this.aB);
            } else {
                this.k.setOnClickListener(this.aG);
            }
            if (this.ac) {
                if (this.p.i().f1654a) {
                    ai.a((View) this.f1341b, (View.OnClickListener) this.aB, "TTBaseVideoActivity#mRlDownloadBar");
                    ai.a((View) this.f1341b, (View.OnTouchListener) this.aB, "TTBaseVideoActivity#mRlDownloadBar");
                    this.i.setOnClickListener(this.aB);
                    this.i.setOnTouchListener(this.aB);
                    this.j.setOnClickListener(this.aB);
                    this.j.setOnTouchListener(this.aB);
                    this.o.setOnClickListener(this.aB);
                    this.o.setOnTouchListener(this.aB);
                    this.h.setOnClickListener(this.aB);
                    this.h.setOnTouchListener(this.aB);
                } else {
                    ai.a(this.f1341b, this.aG, "TTBaseVideoActivity#mRlDownloadBar");
                    this.i.setOnClickListener(this.aG);
                    this.j.setOnClickListener(this.aG);
                    this.o.setOnClickListener(this.aG);
                    this.h.setOnClickListener(this.aG);
                }
            } else if (this.p.i().c) {
                ai.a((View) this.f1341b, (View.OnClickListener) this.aB, "TTBaseVideoActivity#mRlDownloadBar");
                ai.a((View) this.f1341b, (View.OnTouchListener) this.aB, "TTBaseVideoActivity#mRlDownloadBar");
            } else {
                ai.a(this.f1341b, this.aG, "TTBaseVideoActivity#mRlDownloadBar");
            }
        }
        if (this.l != null && (kVar = this.p) != null && kVar.i() != null) {
            if (this.p.i().f) {
                this.l.setOnClickListener(this.aB);
            } else {
                this.l.setOnClickListener(new AnonymousClass13());
            }
        }
        if (this.ac) {
            if (this.p.i() != null && (frameLayout2 = this.m) != null) {
                frameLayout2.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.m.getLayoutParams();
                layoutParams.height = this.ae;
                this.m.setLayoutParams(layoutParams);
                if (this.p.i().f1655b) {
                    this.m.setOnClickListener(this.aB);
                    this.m.setOnTouchListener(this.aB);
                } else {
                    this.m.setOnClickListener(this.aG);
                }
            }
            if (this.p.i() != null && (frameLayout = this.n) != null) {
                frameLayout.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
                layoutParams2.height = this.ae;
                this.n.setLayoutParams(layoutParams2);
                if (this.p.i().d) {
                    this.n.setOnClickListener(this.aB);
                    this.n.setOnTouchListener(this.aB);
                } else {
                    this.n.setOnClickListener(this.aG);
                }
            }
        }
        ai.a(this.af, new AnonymousClass14(), "TTBaseVideoActivity#mLLEndCardBackup");
        this.ak.setOnClickListener(this.aB);
        this.ak.setOnTouchListener(this.aB);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$13, reason: invalid class name */
    class AnonymousClass13 implements View.OnClickListener {
        private static final a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$13$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass13.onClick_aroundBody0((AnonymousClass13) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("TTBaseVideoActivity.java", AnonymousClass13.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$13", "android.view.View", "arg0", "", "void"), 1169);
        }

        AnonymousClass13() {
        }

        static final void onClick_aroundBody0(AnonymousClass13 anonymousClass13, View view, a aVar) {
            TTBaseVideoActivity.this.a(view);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$14, reason: invalid class name */
    class AnonymousClass14 implements View.OnClickListener {
        private static final a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$14$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass14.onClick_aroundBody0((AnonymousClass14) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("TTBaseVideoActivity.java", AnonymousClass14.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$14", "android.view.View", "arg0", "", "void"), 1213);
        }

        static final void onClick_aroundBody0(AnonymousClass14 anonymousClass14, View view, a aVar) {
        }

        AnonymousClass14() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$2$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass2.onClick_aroundBody0((AnonymousClass2) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("TTBaseVideoActivity.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$2", "android.view.View", "arg0", "", "void"), 1225);
        }

        AnonymousClass2() {
        }

        static final void onClick_aroundBody0(AnonymousClass2 anonymousClass2, View view, a aVar) {
            TTBaseVideoActivity.this.a(view);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        if (view == null) {
            return;
        }
        if (view.getId() == ab.e(this, "tt_rb_score")) {
            a("click_play_star_level", (JSONObject) null);
            return;
        }
        if (view.getId() == ab.e(this, "tt_comment_vertical")) {
            a("click_play_star_nums", (JSONObject) null);
            return;
        }
        if (view.getId() == ab.e(this, "tt_reward_ad_appname")) {
            a("click_play_source", (JSONObject) null);
            return;
        }
        if (view.getId() == ab.e(this, "tt_reward_ad_icon")) {
            a("click_play_logo", (JSONObject) null);
            return;
        }
        if (view.getId() == ab.e(this, "tt_video_reward_bar") || view.getId() == ab.e(this, "tt_click_lower_non_content_layout") || view.getId() == ab.e(this, "tt_click_upper_non_content_layout")) {
            a("click_start_play_bar", s());
            return;
        }
        if (view.getId() == ab.e(this, "tt_reward_ad_download")) {
            a("click_start_play", s());
        } else if (view.getId() == ab.e(this, "tt_video_reward_container")) {
            a("click_video", s());
        } else if (view.getId() == ab.e(this, "tt_reward_ad_download_backup")) {
            a("click_start_play", s());
        }
    }

    protected JSONObject s() {
        long jP;
        int iQ;
        try {
            if (this.z != null) {
                jP = this.z.p();
                iQ = this.z.q();
            } else {
                jP = 0;
                iQ = 0;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", jP);
                jSONObject.put("percent", iQ);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    protected String t() {
        k kVar = this.p;
        if (kVar == null) {
            return "立即下载";
        }
        if (TextUtils.isEmpty(kVar.I())) {
            return this.p.y() != 4 ? "查看详情" : "立即下载";
        }
        return this.p.I();
    }

    protected String u() {
        boolean z;
        boolean zEquals;
        String strI = "下载";
        String strB = ah.b(this);
        if (strB == null) {
            strB = "";
        }
        try {
            z = strB.equals(Locale.CHINESE.getLanguage()) || strB.equals(Locale.CHINA.getLanguage()) || strB.equals(Locale.TRADITIONAL_CHINESE.getLanguage());
            try {
                zEquals = strB.equals(Locale.ENGLISH.getLanguage());
            } catch (Throwable unused) {
                zEquals = false;
            }
        } catch (Throwable unused2) {
            z = true;
        }
        if (z) {
            strI = "下载";
        } else if (zEquals) {
            strI = "Install";
        }
        k kVar = this.p;
        if (kVar == null) {
            return strI;
        }
        if (TextUtils.isEmpty(kVar.I())) {
            if (this.p.y() != 4) {
                if (z) {
                    strI = "查看";
                } else if (zEquals) {
                    strI = "View";
                }
            }
        } else {
            strI = this.p.I();
            if (strI == null || !ah.j(strI) || strI.length() <= 2) {
                if (strI != null && !ah.j(strI) && strI.length() > 7) {
                    if (z) {
                        strI = e(true);
                    } else if (zEquals) {
                        strI = e(false);
                    }
                }
            } else if (z) {
                strI = e(true);
            } else if (zEquals) {
                strI = e(false);
            }
        }
        if (zEquals && !ah.j(strI)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.k.getLayoutParams();
            layoutParams.bottomMargin = ai.c(this, 4.0f);
            this.k.setLayoutParams(layoutParams);
        }
        return strI;
    }

    private String e(boolean z) {
        k kVar = this.p;
        if (kVar == null) {
            return null;
        }
        if (z) {
            return kVar.y() != 4 ? "查看" : "下载";
        }
        return kVar.y() != 4 ? "View" : "Install";
    }

    void v() {
        if (this.ad) {
            int[] iArr = {Color.parseColor("#0070FF")};
            com.bytedance.sdk.openadsdk.core.widget.c.a((LinearLayout) findViewById(ab.e(this, "tt_reward_ad_download_layout")), new com.bytedance.sdk.openadsdk.core.widget.c.a().a(iArr[0]).b(Color.parseColor("#80000000")).a(iArr).c(ai.c(this, 17.0f)).d(0).e(ai.c(this, 3.0f)));
        }
    }

    void w() {
        if (this.x == null) {
            this.x = new RewardDislikeDialog(this, this.p);
            this.x.setCallback(new RewardDislikeDialog.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.3
                @Override // com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog.a
                public void c(View view) {
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog.a
                public void a(View view) {
                    TTBaseVideoActivity.this.U.set(true);
                    if (TTBaseVideoActivity.this.o()) {
                        TTBaseVideoActivity.this.z.h();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog.a
                public void b(View view) {
                    TTBaseVideoActivity.this.U.set(false);
                    if (TTBaseVideoActivity.this.p()) {
                        TTBaseVideoActivity.this.z.j();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog.a
                public void a(int i, FilterWord filterWord) {
                    if (TTBaseVideoActivity.this.V.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTBaseVideoActivity.this.V.set(true);
                    TTBaseVideoActivity.this.Q();
                }
            });
            ((FrameLayout) findViewById(R.id.content)).addView(this.x);
        }
        if (this.y == null) {
            this.y = new RewardDislikeToast(this);
            ((FrameLayout) findViewById(R.id.content)).addView(this.y);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        k kVar;
        if (this.N == 15) {
            setRequestedOrientation(1);
        } else {
            setRequestedOrientation(0);
        }
        super.onResume();
        d dVar = this.aD;
        if (dVar != null) {
            dVar.a(this);
            this.aD.a();
        }
        if (!this.Q.get()) {
            if (Build.VERSION.SDK_INT >= 26 || "C8817D".equals(this.Y) || "M5".equals(this.Y) || "R7t".equals(this.Y)) {
                x();
            } else if (p() && !this.U.get()) {
                this.z.j();
            }
        }
        w wVar = this.B;
        if (wVar != null) {
            wVar.c();
            SSWebView sSWebView = this.d;
            if (sSWebView != null) {
                if (sSWebView.getVisibility() == 0) {
                    this.B.b(true);
                    b(true);
                    a(false, true);
                } else {
                    this.B.b(false);
                    b(false);
                    a(true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.A;
        if (aVar != null) {
            aVar.a(this);
            this.A.b();
        }
        j jVar = this.q;
        if (jVar != null) {
            jVar.a();
        }
        if (this.av.get() && (kVar = this.p) != null && kVar.c() == 1 && this.p.o()) {
            c("return_foreground");
            this.E.sendEmptyMessageDelayed(600, this.at * 1000);
            Message messageObtain = Message.obtain();
            messageObtain.what = 700;
            messageObtain.arg1 = this.as;
            this.E.sendMessage(messageObtain);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        j jVar = this.q;
        if (jVar != null) {
            jVar.b();
        }
        k kVar = this.p;
        if (kVar != null && kVar.c() == 1 && this.p.o()) {
            this.E.removeMessages(700);
            this.E.removeMessages(600);
            c("go_background");
        }
    }

    protected void x() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar;
        if (this.R.getAndSet(false) || (cVar = this.z) == null) {
            return;
        }
        if (cVar.t() != null) {
            com.bytedance.sdk.openadsdk.core.video.c.d dVarT = this.z.t();
            if (dVarT.i() || dVarT.j()) {
                ((com.bytedance.sdk.openadsdk.core.video.b.a) this.z).x();
                a(this.t, true);
                return;
            }
            return;
        }
        if (this.aH) {
            ((com.bytedance.sdk.openadsdk.core.video.b.a) this.z).x();
            a(this.t, true);
            this.aH = false;
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        if (Build.VERSION.SDK_INT >= 26 || "C8817D".equals(this.Y) || "M5".equals(this.Y) || "R7t".equals(this.Y)) {
            K();
        } else {
            try {
                if (o() && !this.U.get()) {
                    this.z.h();
                }
            } catch (Throwable th) {
                t.e("TTBaseVideoActivity", "onPause throw Exception :" + th.getMessage());
            }
        }
        w wVar = this.B;
        if (wVar != null) {
            wVar.d();
            this.B.b(false);
            b(false);
            a(true, false);
        }
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.A;
        if (aVar != null) {
            aVar.c();
        }
    }

    private void K() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar == null || cVar.t() == null) {
            return;
        }
        this.t = this.z.m();
        if (this.z.t().h() || !this.z.t().l()) {
            this.z.h();
            this.z.k();
            this.aH = true;
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        RewardDislikeToast rewardDislikeToast = this.y;
        if (rewardDislikeToast != null) {
            rewardDislikeToast.b();
        }
        ak akVar = this.E;
        if (akVar != null) {
            akVar.removeCallbacksAndMessages(null);
        }
        z.a(this.c, this.d);
        z.a(this.d);
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar != null) {
            cVar.k();
            this.z = null;
        }
        this.d = null;
        w wVar = this.B;
        if (wVar != null) {
            wVar.e();
        }
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.A;
        if (aVar != null) {
            aVar.d();
        }
        j jVar = this.q;
        if (jVar != null) {
            jVar.c();
        }
        d dVar = this.aD;
        if (dVar != null) {
            dVar.b();
            this.aD.a(null);
        }
        b(getApplicationContext());
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            try {
                a("recycleRes", 0L, 0L, "", "");
            } catch (Throwable th) {
                t.c("TTBaseVideoActivity", "remove from ITTAppDownloadListener throw Exception : ", th);
            }
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString("material_meta", this.p != null ? this.p.aa().toString() : null);
            bundle.putString("multi_process_meta_md5", this.r);
            bundle.putLong("video_current", this.z == null ? this.t : this.z.m());
            bundle.putString("video_cache_url", this.u);
            bundle.putInt("orientation", this.v);
            bundle.putBoolean("is_mute", this.L);
            bundle.putBoolean("is_bar_click_first", this.aC);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.ximalaya.ting.android.firework.a.HT().a(org.a.b.b.b.a(ajc$tjp_0, this, this));
    }

    private void M() {
        TopProxyLayout topProxyLayout = this.f1340a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSound(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        if (message.what == 500) {
            M();
            TopProxyLayout topProxyLayout = this.f1340a;
            if (topProxyLayout != null) {
                topProxyLayout.setShowCountDown(false);
            }
            SSWebView sSWebView = this.d;
            if (sSWebView != null) {
                sSWebView.setAlpha(1.0f);
                this.f.setAlpha(1.0f);
                this.g.setAlpha(1.0f);
            }
            if ((this instanceof TTFullScreenVideoActivity) && this.z != null && o() && this.T.get()) {
                this.z.i();
                this.z.l();
                return;
            }
            return;
        }
        if (message.what == 600) {
            this.f.setVisibility(0);
            this.g.setVisibility(0);
            return;
        }
        if (message.what == 700 && this.p.c() == 1) {
            int i = message.arg1;
            if (i > 0) {
                TopProxyLayout topProxyLayout2 = this.f1340a;
                if (topProxyLayout2 != null) {
                    topProxyLayout2.setShowCountDown(true);
                    this.f1340a.a(String.valueOf(i), (CharSequence) null);
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                int i2 = i - 1;
                messageObtain.arg1 = i2;
                this.at--;
                this.E.sendMessageDelayed(messageObtain, 1000L);
                this.as = i2;
            } else {
                TopProxyLayout topProxyLayout3 = this.f1340a;
                if (topProxyLayout3 != null) {
                    topProxyLayout3.setShowCountDown(false);
                }
                if (this instanceof TTRewardVideoActivity) {
                    f(10001);
                } else {
                    f(10002);
                }
            }
            if (this instanceof TTRewardVideoActivity) {
                O();
            }
        }
    }

    protected void y() {
        ak akVar = this.E;
        if (akVar != null) {
            akVar.removeMessages(700);
        }
    }

    protected void z() {
        if (this.E != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 700;
            messageObtain.arg1 = this.as;
            this.E.sendMessageDelayed(messageObtain, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (!n.h().m(String.valueOf(this.P)) || this.B.b()) {
            if ((1.0f - (((float) this.as) / ((float) n.h().o(String.valueOf(this.P))))) * 100.0f >= ((float) n.h().r(String.valueOf(this.P)).g)) {
                f(VivoPushException.REASON_CODE_ACCESS);
            }
        }
    }

    protected ExecutorService A() {
        if (this.aI == null) {
            this.aI = Executors.newSingleThreadExecutor();
        }
        return this.aI;
    }

    private void a(final String str, final long j, final long j2, final String str2, final String str3) {
        A().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTBaseVideoActivity.this.a(3).executeAppDownloadCallback(TTBaseVideoActivity.this.r, str, j, j2, str2, str3);
                } catch (Throwable th) {
                    t.c("TTBaseVideoActivity", "executeAppDownloadCallback execute throw Exception : ", th);
                }
            }
        });
    }

    protected IListenerManager a(int i) {
        return com.bytedance.sdk.openadsdk.multipro.aidl.a.a.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(i));
    }

    protected IListenerManager b(int i) {
        if (this.aa == null) {
            this.aa = com.bytedance.sdk.openadsdk.multipro.aidl.a.a.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(i));
        }
        return this.aa;
    }

    void B() {
        k kVar;
        TopProxyLayout topProxyLayout = this.f1340a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSkip(false);
            this.f1340a.setShowCountDown(false);
            this.f1340a.setShowDislike(false);
        }
        RewardDislikeToast rewardDislikeToast = this.y;
        if (rewardDislikeToast != null) {
            rewardDislikeToast.a();
        }
        if (this.Q.getAndSet(true)) {
            return;
        }
        this.T.set(true);
        if (!this.al.get() && (kVar = this.p) != null && !kVar.o()) {
            this.d.setVisibility(8);
            ai.a(this.af, 0);
            this.f.setVisibility(0);
            this.g.setVisibility(0);
            M();
            J();
            if ((this instanceof TTFullScreenVideoActivity) && this.z != null && o() && this.T.get()) {
                this.z.i();
                this.z.l();
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 11) {
            this.d.setAlpha(0.0f);
            this.f.setAlpha(0.0f);
            this.g.setAlpha(0.0f);
        }
        this.d.setVisibility(0);
        k kVar2 = this.p;
        if (kVar2 != null && kVar2.o()) {
            int iP = n.h().p(String.valueOf(this.P));
            if (iP == -1) {
                this.f.setVisibility(0);
                this.g.setVisibility(0);
            } else if (iP >= 0) {
                this.E.sendEmptyMessageDelayed(600, iP);
            }
        } else {
            k kVar3 = this.p;
            if (kVar3 != null && !kVar3.o()) {
                int iL = n.h().l(String.valueOf(this.P));
                if (iL == -1) {
                    this.f.setVisibility(0);
                    this.g.setVisibility(0);
                } else if (iL >= 0) {
                    this.E.sendEmptyMessageDelayed(600, iL);
                }
            }
        }
        this.E.sendEmptyMessageDelayed(500, 100L);
        a(this.L, true);
        w wVar = this.B;
        if (wVar != null) {
            wVar.b(true);
            b(true);
        }
        j();
    }

    protected void a(boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put("endcard_show", z2);
            this.B.a("endcard_control_event", jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void b(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            this.B.a("viewableChange", jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void c(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            this.B.a("volumeChange", jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void a(int i, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            this.B.a("resize", jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void a(String str, String str2, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar != null) {
            Map<String, Object> mapA = ah.a(this.p, cVar.n(), this.z.t());
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    mapA.put(entry.getKey(), entry.getValue());
                }
            }
            com.bytedance.sdk.openadsdk.c.d.a(this.c, this.p, str, str2, this.z.o(), this.z.q(), mapA);
            t.b("TTBaseVideoActivity", "event tag:" + str + ", TotalPlayDuration=" + this.z.o() + ",mBasevideoController.getPct()=" + this.z.q());
        }
    }

    protected void a(String str, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar != null) {
            Map<String, Object> mapA = ah.a(this.p, cVar.n(), this.z.t());
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    mapA.put(entry.getKey(), entry.getValue());
                }
            }
            mapA.put("play_type", Integer.valueOf(ah.a(this.z, this.w)));
            com.bytedance.sdk.openadsdk.c.d.a(this.c, this.p, str, "endcard_skip", this.z.o(), this.z.q(), mapA);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.e.c
    public void c(int i) {
        if (i > 0) {
            if (this.aJ > 0) {
                this.aJ = i;
                return;
            }
            t.b("onVolumeChanged", "onVolumeChanged >>>> 变为非静音状态通知 h5");
            c(false);
            this.aJ = i;
            return;
        }
        if (this.aJ > 0) {
            t.b("onVolumeChanged", "onVolumeChanged >>>> 变为静音状态通知 h5");
            c(true);
            this.aJ = i;
            return;
        }
        this.aJ = i;
    }

    void c(String str) {
        if (this.ax) {
            String str2 = this instanceof TTRewardVideoActivity ? "rewarded_video" : "fullscreen_interstitial_ad";
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(System.currentTimeMillis() - this.ar));
            com.bytedance.sdk.openadsdk.c.d.o(this, this.p, str2, str, map);
            if ("return_foreground".equals(str)) {
                this.ax = false;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.HomeWatcherReceiver.a
    public void C() {
        this.ax = true;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.HomeWatcherReceiver.a
    public void D() {
        this.ax = true;
    }

    protected void a(Context context) {
        try {
            this.D = new HomeWatcherReceiver();
            this.D.a(this);
            context.registerReceiver(this.D, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        } catch (Throwable unused) {
        }
    }

    protected void b(Context context) {
        try {
            this.D.a(null);
            context.unregisterReceiver(this.D);
        } catch (Throwable unused) {
        }
    }

    public double E() {
        k kVar = this.p;
        if (kVar == null || kVar.w() == null) {
            return 0.0d;
        }
        return this.p.w().d();
    }

    protected float a(Activity activity) {
        return ai.b(activity, ai.g(activity));
    }

    protected float b(Activity activity) {
        return ai.b(activity, ai.h(activity));
    }

    protected void F() {
        if (isFinishing()) {
            return;
        }
        if (this.V.get()) {
            P();
            return;
        }
        if (this.x == null) {
            w();
        }
        this.x.a();
    }

    private void P() {
        this.y.a("您已成功提交反馈，请勿重复提交哦！");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        this.y.a("感谢您的反馈！\n我们将为您带来更优质的广告体验");
    }
}
