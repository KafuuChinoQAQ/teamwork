package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.a.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.widget.webview.c;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.concurrent.atomic.AtomicBoolean;
import org.a.a.a;
import org.a.b.b.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTPlayableLandingPageActivity extends Activity implements d, ak.a {
    private static final a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RelativeLayout f1393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ak f1394b;
    private SSWebView c;
    private SSWebView d;
    private Context g;
    private int h;
    private ProgressBar i;
    private String j;
    private String k;
    private w l;
    private w m;
    private int n;
    private String o;
    private String p;
    private String q;
    private k r;
    private boolean s;
    private boolean t;
    private com.bytedance.sdk.openadsdk.downloadnew.core.a u;
    private int w;
    private boolean e = true;
    private boolean f = true;
    private AtomicBoolean v = new AtomicBoolean(false);

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("TTPlayableLandingPageActivity.java", TTPlayableLandingPageActivity.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onBackPressed", "com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity", "", "", "", "void"), 435);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (h.b().k()) {
            getWindow().addFlags(2621440);
        }
        try {
            requestWindowFeature(1);
            getWindow().addFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            getWindow().addFlags(16777216);
            n.a(this);
        } catch (Throwable unused) {
        }
        a(bundle);
        setContentView(ab.f(this, "tt_activity_ttlandingpage_playable"));
        a();
        this.g = this;
        k kVar = this.r;
        if (kVar == null) {
            return;
        }
        this.w = kVar.N();
        f();
        this.c.setWebViewClient(new c(this.g, this.l, this.j, null) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTPlayableLandingPageActivity.this.i != null && !TTPlayableLandingPageActivity.this.isFinishing()) {
                        TTPlayableLandingPageActivity.this.i.setVisibility(8);
                    }
                    if (TTPlayableLandingPageActivity.this.e) {
                        TTPlayableLandingPageActivity.this.b();
                        TTPlayableLandingPageActivity.this.a("py_loading_success");
                    }
                } catch (Throwable unused2) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (TTPlayableLandingPageActivity.this.o != null && webResourceRequest != null && webResourceRequest.getUrl() != null && TTPlayableLandingPageActivity.this.o.equals(webResourceRequest.getUrl().toString())) {
                    TTPlayableLandingPageActivity.this.e = false;
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTPlayableLandingPageActivity.this.e = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                TTPlayableLandingPageActivity.this.e = false;
            }
        });
        a(this.c);
        a(this.d);
        c();
        this.c.loadUrl(this.o);
        this.c.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.l, null) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.b, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTPlayableLandingPageActivity.this.i == null || TTPlayableLandingPageActivity.this.isFinishing()) {
                    return;
                }
                if (i != 100 || !TTPlayableLandingPageActivity.this.i.isShown()) {
                    TTPlayableLandingPageActivity.this.i.setProgress(i);
                } else {
                    TTPlayableLandingPageActivity.this.i.setVisibility(8);
                    TTPlayableLandingPageActivity.this.b();
                }
            }
        });
        this.f1394b = new ak(Looper.getMainLooper(), this);
        if (this.r.y() == 4) {
            this.u = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.g, this.r, this.q);
        }
    }

    private void a(Bundle bundle) {
        Intent intent = getIntent();
        this.h = intent.getIntExtra("sdk_version", 1);
        this.j = intent.getStringExtra("adid");
        this.k = intent.getStringExtra("log_extra");
        this.n = intent.getIntExtra("source", -1);
        this.s = intent.getBooleanExtra("ad_pending_download", false);
        this.o = intent.getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        this.p = intent.getStringExtra("web_title");
        this.q = intent.getStringExtra("event_tag");
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
            if (stringExtra != null) {
                try {
                    this.r = com.bytedance.sdk.openadsdk.core.c.a(new JSONObject(stringExtra));
                } catch (Exception e) {
                    t.c("TTPlayableLandingPageActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                }
            }
        } else {
            this.r = com.bytedance.sdk.openadsdk.core.t.a().c();
            com.bytedance.sdk.openadsdk.core.t.a().g();
        }
        if (bundle != null) {
            try {
                this.h = bundle.getInt("sdk_version", 1);
                this.j = bundle.getString("adid");
                this.k = bundle.getString("log_extra");
                this.n = bundle.getInt("source", -1);
                this.s = bundle.getBoolean("ad_pending_download", false);
                this.o = bundle.getString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
                this.p = bundle.getString("web_title");
                this.q = bundle.getString("event_tag");
                String string = bundle.getString("material_meta", null);
                if (!TextUtils.isEmpty(string)) {
                    this.r = com.bytedance.sdk.openadsdk.core.c.a(new JSONObject(string));
                }
            } catch (Throwable unused) {
            }
        }
        if (this.r == null) {
            t.e("TTPlayableLandingPageActivity", "material is null, no data to display");
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString("material_meta", this.r != null ? this.r.aa().toString() : null);
            bundle.putInt("sdk_version", this.h);
            bundle.putString("adid", this.j);
            bundle.putString("log_extra", this.k);
            bundle.putInt("source", this.n);
            bundle.putBoolean("ad_pending_download", this.s);
            bundle.putString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, this.o);
            bundle.putString("web_title", this.p);
            bundle.putString("event_tag", this.q);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    private void a() {
        this.c = (SSWebView) findViewById(ab.e(this, "tt_browser_webview"));
        this.d = (SSWebView) findViewById(ab.e(this, "tt_browser_webview_loading"));
        this.f1393a = (RelativeLayout) findViewById(ab.e(this, "tt_playable_ad_close_layout"));
        RelativeLayout relativeLayout = this.f1393a;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new AnonymousClass3());
        }
        this.i = (ProgressBar) findViewById(ab.e(this, "tt_browser_progress"));
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity$3$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass3.onClick_aroundBody0((AnonymousClass3) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            b bVar = new b("TTPlayableLandingPageActivity.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity$3", "android.view.View", "arg0", "", "void"), 270);
        }

        AnonymousClass3() {
        }

        static final void onClick_aroundBody0(AnonymousClass3 anonymousClass3, View view, a aVar) {
            TTPlayableLandingPageActivity.this.a("playable_close");
            TTPlayableLandingPageActivity.this.finish();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            a aVarA = b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        SSWebView sSWebView;
        if (this.v.getAndSet(true) || (sSWebView = this.c) == null || this.d == null) {
            return;
        }
        ai.a(sSWebView, 0);
        ai.a(this.d, 8);
        int i = n.h().r(String.valueOf(ah.d(this.r.M()))).s;
        if (i >= 0) {
            this.f1394b.sendEmptyMessageDelayed(1, i * 1000);
        } else {
            ai.a(this.f1393a, 0);
        }
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.g).a(false).b(false).a(sSWebView);
        sSWebView.getSettings().setUserAgentString(q.a(sSWebView, this.h));
        if (Build.VERSION.SDK_INT >= 21) {
            sSWebView.getSettings().setMixedContentMode(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        com.bytedance.sdk.openadsdk.c.d.b(this, this.r, this.q, str, (JSONObject) null);
    }

    private boolean c() {
        if (this.d == null) {
            return false;
        }
        String strD = d();
        if (TextUtils.isEmpty(strD)) {
            return false;
        }
        this.d.setWebViewClient(new c(this.g, this.m, this.j, null) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (TTPlayableLandingPageActivity.this.f) {
                    TTPlayableLandingPageActivity.this.a("loading_h5_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                TTPlayableLandingPageActivity.this.f = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTPlayableLandingPageActivity.this.f = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                TTPlayableLandingPageActivity.this.f = false;
            }
        });
        this.d.loadUrl(strD);
        return true;
    }

    private String d() {
        k kVar;
        String strN = n.h().n();
        if (TextUtils.isEmpty(strN) || (kVar = this.r) == null || kVar.K() == null) {
            return strN;
        }
        String strC = this.r.K().c();
        int iE = this.r.K().e();
        int iF = this.r.K().f();
        String strA = this.r.z().a();
        String strJ = this.r.J();
        String strD = this.r.K().d();
        String strB = this.r.K().b();
        String strC2 = this.r.K().c();
        StringBuffer stringBuffer = new StringBuffer(strN);
        stringBuffer.append("?appname=");
        stringBuffer.append(strC);
        stringBuffer.append("&stars=");
        stringBuffer.append(iE);
        stringBuffer.append("&comments=");
        stringBuffer.append(iF);
        stringBuffer.append("&icon=");
        stringBuffer.append(strA);
        stringBuffer.append("&downloading=");
        stringBuffer.append(false);
        stringBuffer.append("&id=");
        stringBuffer.append(strJ);
        stringBuffer.append("&pkg_name=");
        stringBuffer.append(strD);
        stringBuffer.append("&download_url=");
        stringBuffer.append(strB);
        stringBuffer.append("&name=");
        stringBuffer.append(strC2);
        return stringBuffer.toString();
    }

    private void e() {
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar;
        if (this.t || !this.s || (aVar = this.u) == null) {
            return;
        }
        aVar.h();
    }

    private void f() {
        this.l = new w(this);
        this.l.a(this.c).a(this.r).a(this.j).b(this.k).a(this.n).a(this).c(ah.g(this.r));
        this.m = new w(this);
        this.m.a(this.d).a(this.r).a(this.j).b(this.k).a(this).a(this.n).c(false).c(ah.g(this.r));
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        w wVar = this.l;
        if (wVar != null) {
            wVar.c();
        }
        w wVar2 = this.m;
        if (wVar2 != null) {
            wVar2.c();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        com.bytedance.sdk.openadsdk.core.t.a().b(true);
        w wVar = this.l;
        if (wVar != null) {
            wVar.d();
        }
        w wVar2 = this.m;
        if (wVar2 != null) {
            wVar2.d();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.ximalaya.ting.android.firework.a.HT().a(b.a(ajc$tjp_0, this, this));
        super.onBackPressed();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        try {
            if (getWindow() != null && (viewGroup = (ViewGroup) getWindow().getDecorView()) != null) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable unused) {
        }
        z.a(this.g, this.c);
        z.a(this.c);
        this.c = null;
        w wVar = this.l;
        if (wVar != null) {
            wVar.e();
        }
        w wVar2 = this.m;
        if (wVar2 != null) {
            wVar2.e();
        }
        e();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        if (message.what == 1) {
            ai.a(this.f1393a, 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.a.d
    public void a(boolean z) {
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar;
        this.s = true;
        this.t = z;
        if (!z) {
            Toast.makeText(this.g, "稍后开始下载", 0).show();
        }
        if (!this.t || (aVar = this.u) == null) {
            return;
        }
        aVar.h();
    }
}
