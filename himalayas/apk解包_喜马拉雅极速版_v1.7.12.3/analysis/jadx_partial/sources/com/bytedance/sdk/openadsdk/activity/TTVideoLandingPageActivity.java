package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.c.j;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.e.h;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.f;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.RoundImageView;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.d.d;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.q;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.a.a.a;
import org.a.b.b.b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTVideoLandingPageActivity extends Activity implements d {
    private static final a.InterfaceC0333a ajc$tjp_0 = null;
    private Button A;
    private ProgressBar B;
    private com.bytedance.sdk.openadsdk.downloadnew.core.a C;
    private h F;
    private String G;
    private int L;
    private com.bytedance.sdk.openadsdk.multipro.b.a M;
    private j N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSWebView f1412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f1413b;
    private ImageView c;
    private TextView d;
    private Context e;
    private int f;
    private String g;
    private String h;
    private w i;
    private int j;
    private RelativeLayout k;
    private FrameLayout l;
    private NativeVideoTsView n;
    private long o;
    private k p;
    private RelativeLayout u;
    private TextView v;
    private RoundImageView w;
    private TextView x;
    private TextView y;
    private ViewStub z;
    private int m = -1;
    private int q = 0;
    private int r = 0;
    private int s = 0;
    private int t = 0;
    private final Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> D = Collections.synchronizedMap(new HashMap());
    private boolean E = false;
    private boolean H = false;
    private boolean I = true;
    private boolean J = false;
    private String K = null;
    private AtomicBoolean O = new AtomicBoolean(true);
    private JSONArray P = null;
    private String Q = "立即下载";
    private TTAppDownloadListener R = new TTAppDownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onIdle() {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.a(tTVideoLandingPageActivity.d());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadActive(long j, long j2, String str, String str2) {
            TTVideoLandingPageActivity.this.a("下载中...");
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadPaused(long j, long j2, String str, String str2) {
            TTVideoLandingPageActivity.this.a("暂停");
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFailed(long j, long j2, String str, String str2) {
            TTVideoLandingPageActivity.this.a("下载失败");
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFinished(long j, String str, String str2) {
            TTVideoLandingPageActivity.this.a("点击安装");
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onInstalled(String str, String str2) {
            TTVideoLandingPageActivity.this.a("点击打开");
        }
    };
    private com.bytedance.sdk.openadsdk.core.a.a S = null;
    private final e T = new e() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.e
        public void a(boolean z) {
            TTVideoLandingPageActivity.this.E = z;
            if (TTVideoLandingPageActivity.this.isFinishing()) {
                return;
            }
            if (z) {
                ai.a(TTVideoLandingPageActivity.this.f1412a, 8);
                ai.a(TTVideoLandingPageActivity.this.k, 8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.l.getLayoutParams();
                TTVideoLandingPageActivity.this.r = marginLayoutParams.leftMargin;
                TTVideoLandingPageActivity.this.q = marginLayoutParams.topMargin;
                TTVideoLandingPageActivity.this.s = marginLayoutParams.width;
                TTVideoLandingPageActivity.this.t = marginLayoutParams.height;
                marginLayoutParams.width = -1;
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.leftMargin = 0;
                TTVideoLandingPageActivity.this.l.setLayoutParams(marginLayoutParams);
                return;
            }
            ai.a(TTVideoLandingPageActivity.this.f1412a, 0);
            ai.a(TTVideoLandingPageActivity.this.k, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.l.getLayoutParams();
            marginLayoutParams2.width = TTVideoLandingPageActivity.this.s;
            marginLayoutParams2.height = TTVideoLandingPageActivity.this.t;
            marginLayoutParams2.leftMargin = TTVideoLandingPageActivity.this.r;
            marginLayoutParams2.topMargin = TTVideoLandingPageActivity.this.q;
            TTVideoLandingPageActivity.this.l.setLayoutParams(marginLayoutParams2);
        }
    };
    private boolean U = false;
    private final BroadcastReceiver V = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                int iC = com.bytedance.sdk.openadsdk.utils.w.c(TTVideoLandingPageActivity.this.getApplicationContext());
                if (TTVideoLandingPageActivity.this.L == 0 && iC != 0 && TTVideoLandingPageActivity.this.f1412a != null && TTVideoLandingPageActivity.this.K != null) {
                    TTVideoLandingPageActivity.this.f1412a.loadUrl(TTVideoLandingPageActivity.this.K);
                }
                if (TTVideoLandingPageActivity.this.n != null && TTVideoLandingPageActivity.this.n.getNativeVideoController() != null && !TTVideoLandingPageActivity.this.H && TTVideoLandingPageActivity.this.L != iC) {
                    ((f) TTVideoLandingPageActivity.this.n.getNativeVideoController()).a(context);
                }
                TTVideoLandingPageActivity.this.L = iC;
            }
        }
    };

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("TTVideoLandingPageActivity.java", TTVideoLandingPageActivity.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onBackPressed", "com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity", "", "", "", "void"), 594);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.bytedance.sdk.openadsdk.core.h.b().k()) {
            getWindow().addFlags(2621440);
        }
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            n.a(this);
        } catch (Throwable unused2) {
        }
        this.L = com.bytedance.sdk.openadsdk.utils.w.c(getApplicationContext());
        setContentView(ab.f(this, "tt_activity_videolandingpage"));
        this.e = this;
        Intent intent = getIntent();
        this.f = intent.getIntExtra("sdk_version", 1);
        this.g = intent.getStringExtra("adid");
        this.h = intent.getStringExtra("log_extra");
        this.j = intent.getIntExtra("source", -1);
        this.K = intent.getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        String stringExtra = intent.getStringExtra("web_title");
        this.G = intent.getStringExtra("event_tag");
        this.J = intent.getBooleanExtra("video_is_auto_play", true);
        if (bundle != null && bundle.getLong("video_play_position") > 0) {
            this.o = bundle.getLong("video_play_position", 0L);
        }
        String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
            if (stringExtra3 != null) {
                try {
                    this.p = c.a(new JSONObject(stringExtra3));
                } catch (Exception unused3) {
                }
            }
            k kVar = this.p;
            if (kVar != null) {
                this.m = kVar.N();
            }
        } else {
            this.p = t.a().c();
            k kVar2 = this.p;
            if (kVar2 != null) {
                this.m = kVar2.N();
            }
            t.a().g();
        }
        if (stringExtra2 != null) {
            try {
                this.M = com.bytedance.sdk.openadsdk.multipro.b.a.a(new JSONObject(stringExtra2));
            } catch (Exception unused4) {
            }
            com.bytedance.sdk.openadsdk.multipro.b.a aVar = this.M;
            if (aVar != null) {
                this.o = aVar.g;
                this.H = this.M.f2268a;
            }
        }
        if (bundle != null) {
            String string = bundle.getString("material_meta");
            if (this.p == null) {
                try {
                    this.p = c.a(new JSONObject(string));
                } catch (Throwable unused5) {
                }
            }
            long j = bundle.getLong("video_play_position");
            boolean z = bundle.getBoolean("is_complete");
            if (j > 0) {
                this.o = j;
            }
            if (z) {
                this.H = z;
            }
        }
        this.F = new h(this.p, this.G);
        e();
        j();
        k();
        a(4);
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.e).a(Build.VERSION.SDK_INT >= 16).b(false).a(this.f1412a);
        this.N = new j(this, this.p, this.f1412a).a(true);
        this.f1412a.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.webview.c(this.e, this.i, this.g, this.N) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageActivity.this.B == null || TTVideoLandingPageActivity.this.isFinishing()) {
                        return;
                    }
                    TTVideoLandingPageActivity.this.B.setVisibility(8);
                } catch (Throwable unused6) {
                }
            }
        });
        this.f1412a.getSettings().setUserAgentString(q.a(this.f1412a, this.f));
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1412a.getSettings().setMixedContentMode(0);
        }
        this.f1412a.loadUrl(this.K);
        this.f1412a.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.i, this.N) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.b, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTVideoLandingPageActivity.this.B == null || TTVideoLandingPageActivity.this.isFinishing()) {
                    return;
                }
                if (i != 100 || !TTVideoLandingPageActivity.this.B.isShown()) {
                    TTVideoLandingPageActivity.this.B.setProgress(i);
                } else {
                    TTVideoLandingPageActivity.this.B.setVisibility(8);
                }
            }
        });
        this.f1412a.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                if (TTVideoLandingPageActivity.this.D.containsKey(str)) {
                    com.bytedance.sdk.openadsdk.downloadnew.core.a aVar2 = (com.bytedance.sdk.openadsdk.downloadnew.core.a) TTVideoLandingPageActivity.this.D.get(str);
                    if (aVar2 != null) {
                        aVar2.f();
                        return;
                    }
                    return;
                }
                String strA = null;
                if (TTVideoLandingPageActivity.this.p != null && TTVideoLandingPageActivity.this.p.z() != null) {
                    strA = TTVideoLandingPageActivity.this.p.z().a();
                }
                com.bytedance.sdk.openadsdk.downloadnew.core.a aVarA = com.bytedance.sdk.openadsdk.downloadnew.a.a(TTVideoLandingPageActivity.this, str, strA);
                TTVideoLandingPageActivity.this.D.put(str, aVarA);
                aVarA.f();
            }
        });
        TextView textView = this.d;
        if (textView != null) {
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = ab.a(this, "tt_web_title_default");
            }
            textView.setText(stringExtra);
        }
        a();
        f();
        c();
    }

    private void c() {
        k kVar = this.p;
        if (kVar == null || kVar.y() != 4) {
            return;
        }
        this.z.setVisibility(0);
        this.A = (Button) findViewById(ab.e(this, "tt_browser_download_btn"));
        if (this.A != null) {
            a(d());
            if (this.C != null) {
                if (TextUtils.isEmpty(this.G)) {
                    ah.a(this.j);
                } else {
                    String str = this.G;
                }
                this.C.a(this.R, false);
            }
            this.A.setOnClickListener(this.S);
            this.A.setOnTouchListener(this.S);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d() {
        k kVar = this.p;
        if (kVar != null && !TextUtils.isEmpty(kVar.I())) {
            this.Q = this.p.I();
        }
        return this.Q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.A) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
            @Override // java.lang.Runnable
            public void run() {
                if (TTVideoLandingPageActivity.this.A == null || TTVideoLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.A.setText(str);
            }
        });
    }

    private void e() {
        this.B = (ProgressBar) findViewById(ab.e(this, "tt_browser_progress"));
        this.z = (ViewStub) findViewById(ab.e(this, "tt_browser_download_btn_stub"));
        this.f1412a = (SSWebView) findViewById(ab.e(this, "tt_browser_webview"));
        this.f1413b = (ImageView) findViewById(ab.e(this, "tt_titlebar_back"));
        ImageView imageView = this.f1413b;
        if (imageView != null) {
            imageView.setOnClickListener(new AnonymousClass7());
        }
        this.c = (ImageView) findViewById(ab.e(this, "tt_titlebar_close"));
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new AnonymousClass8());
        }
        this.d = (TextView) findViewById(ab.e(this, "tt_titlebar_title"));
        this.l = (FrameLayout) findViewById(ab.e(this, "tt_native_video_container"));
        this.k = (RelativeLayout) findViewById(ab.e(this, "tt_native_video_titlebar"));
        this.u = (RelativeLayout) findViewById(ab.e(this, "tt_rl_download"));
        this.v = (TextView) findViewById(ab.e(this, "tt_video_btn_ad_image_tv"));
        this.x = (TextView) findViewById(ab.e(this, "tt_video_ad_name"));
        this.y = (TextView) findViewById(ab.e(this, "tt_video_ad_button"));
        this.w = (RoundImageView) findViewById(ab.e(this, "tt_video_ad_logo_image"));
        i();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$7, reason: invalid class name */
    class AnonymousClass7 implements View.OnClickListener {
        private static final a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$7$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass7.onClick_aroundBody0((AnonymousClass7) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            b bVar = new b("TTVideoLandingPageActivity.java", AnonymousClass7.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$7", "android.view.View", "arg0", "", "void"), TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE);
        }

        AnonymousClass7() {
        }

        static final void onClick_aroundBody0(AnonymousClass7 anonymousClass7, View view, a aVar) {
            if (TTVideoLandingPageActivity.this.f1412a != null) {
                if (TTVideoLandingPageActivity.this.f1412a.canGoBack()) {
                    TTVideoLandingPageActivity.this.f1412a.goBack();
                    return;
                }
                if (TTVideoLandingPageActivity.this.n()) {
                    TTVideoLandingPageActivity.this.onBackPressed();
                    return;
                }
                Map<String, Object> mapA = (TTVideoLandingPageActivity.this.n == null || TTVideoLandingPageActivity.this.n.getNativeVideoController() == null) ? null : ah.a(TTVideoLandingPageActivity.this.p, TTVideoLandingPageActivity.this.n.getNativeVideoController().n(), TTVideoLandingPageActivity.this.n.getNativeVideoController().t());
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                com.bytedance.sdk.openadsdk.c.d.a(tTVideoLandingPageActivity, tTVideoLandingPageActivity.p, "embeded_ad", "detail_back", TTVideoLandingPageActivity.this.g(), TTVideoLandingPageActivity.this.h(), mapA);
                TTVideoLandingPageActivity.this.finish();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            a aVarA = b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$8, reason: invalid class name */
    class AnonymousClass8 implements View.OnClickListener {
        private static final a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$8$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass8.onClick_aroundBody0((AnonymousClass8) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            b bVar = new b("TTVideoLandingPageActivity.java", AnonymousClass8.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$8", "android.view.View", "arg0", "", "void"), 440);
        }

        AnonymousClass8() {
        }

        static final void onClick_aroundBody0(AnonymousClass8 anonymousClass8, View view, a aVar) {
            if (TTVideoLandingPageActivity.this.n != null) {
                Map<String, Object> mapA = TTVideoLandingPageActivity.this.n.getNativeVideoController() != null ? ah.a(TTVideoLandingPageActivity.this.p, TTVideoLandingPageActivity.this.n.getNativeVideoController().n(), TTVideoLandingPageActivity.this.n.getNativeVideoController().t()) : null;
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                com.bytedance.sdk.openadsdk.c.d.a(tTVideoLandingPageActivity, tTVideoLandingPageActivity.p, "embeded_ad", "detail_skip", TTVideoLandingPageActivity.this.g(), TTVideoLandingPageActivity.this.h(), mapA);
            }
            TTVideoLandingPageActivity.this.finish();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            a aVarA = b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c();
    }

    private void f() {
        if (this.m == 5) {
            try {
                this.n = new NativeVideoTsView(this.e, this.p, true);
                if (this.n.getNativeVideoController() != null) {
                    this.n.getNativeVideoController().b(false);
                }
                if (this.H) {
                    this.l.setVisibility(0);
                    this.l.removeAllViews();
                    this.l.addView(this.n);
                    this.n.b(true);
                } else {
                    if (!this.J) {
                        this.o = 0L;
                    }
                    if (this.M != null && this.n.getNativeVideoController() != null) {
                        this.n.getNativeVideoController().b(this.M.g);
                        this.n.getNativeVideoController().c(this.M.e);
                    }
                    if (this.n.a(this.o, this.I, this.H)) {
                        this.l.setVisibility(0);
                        this.l.removeAllViews();
                        this.l.addView(this.n);
                    }
                    if (this.n.getNativeVideoController() != null) {
                        this.n.getNativeVideoController().b(false);
                        this.n.getNativeVideoController().a(this.T);
                        this.n.setIsQuiet(false);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (com.bytedance.sdk.openadsdk.utils.w.c(this) == 0) {
                Toast.makeText(this, ab.b(this, "tt_no_network"), 0).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long g() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0L;
        }
        return this.n.getNativeVideoController().o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0;
        }
        return this.n.getNativeVideoController().q();
    }

    private void i() {
        k kVar = this.p;
        if (kVar == null || kVar.y() != 4) {
            return;
        }
        ai.a(this.u, 0);
        String strX = "";
        if (!TextUtils.isEmpty(this.p.G())) {
            strX = this.p.G();
        } else if (!TextUtils.isEmpty(this.p.H())) {
            strX = this.p.H();
        } else if (!TextUtils.isEmpty(this.p.x())) {
            strX = this.p.x();
        }
        if (this.p.z() != null && this.p.z().a() != null) {
            ai.a(this.w, 0);
            ai.a(this.v, 4);
            com.bytedance.sdk.openadsdk.g.e.a(this.e).a(this.p.z().a(), this.w);
        } else if (!TextUtils.isEmpty(strX)) {
            ai.a(this.w, 4);
            ai.a(this.v, 0);
            this.v.setText(strX.substring(0, 1));
        }
        if (!TextUtils.isEmpty(strX)) {
            this.x.setText(strX);
        }
        ai.a(this.x, 0);
        ai.a(this.y, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void j() {
        k kVar = this.p;
        if (kVar == null || kVar.y() != 4) {
            return;
        }
        this.C = com.bytedance.sdk.openadsdk.downloadnew.a.a(this, this.p, this.G);
        this.C.a(this);
        this.S = new com.bytedance.sdk.openadsdk.core.a.a(this, this.p, this.G, this.j);
        this.S.a(false);
        this.y.setOnClickListener(this.S);
        this.y.setOnTouchListener(this.S);
        this.S.a(this.C);
    }

    private void k() {
        this.i = new w(this);
        this.i.a(this.f1412a).a(this.p).a(this.g).b(this.h).a(this.j).c(ah.g(this.p));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        NativeVideoTsView nativeVideoTsView;
        com.ximalaya.ting.android.firework.a.HT().a(b.a(ajc$tjp_0, this, this));
        if (this.E && (nativeVideoTsView = this.n) != null && nativeVideoTsView.getNativeVideoController() != null) {
            ((com.bytedance.sdk.openadsdk.core.video.nativevideo.a) this.n.getNativeVideoController()).e(null, null);
            this.E = false;
        } else if (n() && !this.O.getAndSet(true)) {
            a(true);
            a(0);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        k kVar = this.p;
        bundle.putString("material_meta", kVar != null ? kVar.aa().toString() : null);
        bundle.putLong("video_play_position", this.o);
        bundle.putBoolean("is_complete", this.H);
        long jM = this.o;
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            jM = this.n.getNativeVideoController().m();
        }
        bundle.putLong("video_play_position", jM);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.I = false;
        w wVar = this.i;
        if (wVar != null) {
            wVar.c();
        }
        l();
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.C;
        if (aVar != null) {
            aVar.b();
        }
        Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> map = this.D;
        if (map != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().b();
                }
            }
        }
        j jVar = this.N;
        if (jVar != null) {
            jVar.a();
        }
        o();
    }

    private void l() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return;
        }
        this.n.setIsQuiet(false);
        com.bytedance.sdk.openadsdk.core.video.c.d dVarT = this.n.getNativeVideoController().t();
        if (dVarT != null && dVarT.i()) {
            this.n.a(this.o, this.I, this.H);
            return;
        }
        if (!(dVarT == null && this.U) && (dVarT == null || !dVarT.j())) {
            return;
        }
        this.U = false;
        this.n.a(this.o, this.I, this.H);
    }

    @Override // android.app.Activity
    protected void onPause() {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsView2;
        super.onPause();
        w wVar = this.i;
        if (wVar != null) {
            wVar.d();
        }
        m();
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.C;
        if (aVar != null) {
            aVar.c();
        }
        Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> map = this.D;
        if (map != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().c();
                }
            }
        }
        if (this.H || ((nativeVideoTsView2 = this.n) != null && nativeVideoTsView2.getNativeVideoController() != null && this.n.getNativeVideoController().v())) {
            this.H = true;
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", (Boolean) true);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_native_video_complete", (Boolean) true);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", (Boolean) true);
        }
        if (this.H || (nativeVideoTsView = this.n) == null || nativeVideoTsView.getNativeVideoController() == null) {
            return;
        }
        a(this.n.getNativeVideoController());
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        j jVar = this.N;
        if (jVar != null) {
            jVar.b();
        }
    }

    private void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar) {
        com.bytedance.sdk.openadsdk.utils.t.e("mutilproces", "initFeedNaitiveControllerData-isComplete=" + cVar.v() + ",position=" + cVar.m() + ",totalPlayDuration=" + cVar.o() + ",duration=" + cVar.r());
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", (Boolean) true);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", (Boolean) true);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(cVar.v()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(cVar.m()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(cVar.o()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_duration", Long.valueOf(cVar.r()));
    }

    private void m() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView != null) {
            com.bytedance.sdk.openadsdk.core.video.c.d dVarT = nativeVideoTsView.getNativeVideoController().t();
            if (dVarT != null && dVarT.h()) {
                this.U = true;
                ((f) this.n.getNativeVideoController()).e(this.n.getNativeVideoController().o());
                this.n.getNativeVideoController().a(false);
            } else {
                if (dVarT == null || dVarT.l()) {
                    return;
                }
                ((f) this.n.getNativeVideoController()).e(this.n.getNativeVideoController().o());
                this.n.getNativeVideoController().a(false);
            }
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        b();
        try {
            if (getWindow() != null && (viewGroup = (ViewGroup) getWindow().getDecorView()) != null) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable unused) {
        }
        z.a(this.e, this.f1412a);
        z.a(this.f1412a);
        this.f1412a = null;
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.C;
        if (aVar != null) {
            aVar.d();
        }
        Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> map = this.D;
        if (map != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().d();
                }
            }
            this.D.clear();
        }
        w wVar = this.i;
        if (wVar != null) {
            wVar.e();
        }
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            this.n.getNativeVideoController().l();
        }
        this.n = null;
        this.p = null;
        j jVar = this.N;
        if (jVar != null) {
            jVar.c();
        }
    }

    protected void a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            this.e.registerReceiver(this.V, intentFilter);
        } catch (Exception unused) {
        }
    }

    protected void b() {
        try {
            this.e.unregisterReceiver(this.V);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        return !TextUtils.isEmpty(this.K) && this.K.contains("__luban_sdk");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (this.c == null || !n()) {
            return;
        }
        ai.a(this.c, i);
    }

    private void a(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", z);
            this.i.a("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void o() {
        if (this.p == null) {
            return;
        }
        JSONArray jSONArrayB = b(this.K);
        int iD = ah.d(this.h);
        int iC = ah.c(this.h);
        o<com.bytedance.sdk.openadsdk.c.a> oVarF = n.f();
        if (jSONArrayB == null || oVarF == null || iD <= 0 || iC <= 0) {
            return;
        }
        l lVar = new l();
        lVar.d = jSONArrayB;
        AdSlot adSlotJ = this.p.j();
        if (adSlotJ == null) {
            return;
        }
        adSlotJ.setAdCount(6);
        oVarF.a(adSlotJ, lVar, iC, new o.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                TTVideoLandingPageActivity.this.a(0);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar != null) {
                    try {
                        TTVideoLandingPageActivity.this.O.set(false);
                        TTVideoLandingPageActivity.this.i.b(new JSONObject(aVar.d()));
                    } catch (Exception unused) {
                        TTVideoLandingPageActivity.this.a(0);
                    }
                }
            }
        });
    }

    private JSONArray b(String str) {
        int i;
        JSONArray jSONArray = this.P;
        if (jSONArray != null && jSONArray.length() > 0) {
            return this.P;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?id=");
        int iIndexOf2 = str.indexOf("&");
        if (iIndexOf == -1 || iIndexOf2 == -1 || (i = iIndexOf + 4) >= iIndexOf2) {
            return null;
        }
        String strSubstring = str.substring(i, iIndexOf2);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(strSubstring);
        return jSONArray2;
    }

    @Override // com.bytedance.sdk.openadsdk.d.d
    public void a(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.P = jSONArray;
        o();
    }
}
