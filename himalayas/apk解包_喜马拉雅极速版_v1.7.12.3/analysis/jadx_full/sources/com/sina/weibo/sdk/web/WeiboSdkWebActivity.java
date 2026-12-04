package com.sina.weibo.sdk.web;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sina.weibo.sdk.b.h;
import com.sina.weibo.sdk.b.j;
import com.sina.weibo.sdk.b.l;
import com.sina.weibo.sdk.web.view.LoadingBar;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class WeiboSdkWebActivity extends Activity implements c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private TextView aYo;
    private TextView aYp;
    private WebView aYq;
    private LoadingBar aYr;
    private Button aYs;
    private TextView aYt;
    private LinearLayout aYu;
    private com.sina.weibo.sdk.web.b.b aYv;
    private com.sina.weibo.sdk.web.a.b aYw;
    private int aYx = 0;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("WeiboSdkWebActivity.java", WeiboSdkWebActivity.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), 382);
    }

    @Override // com.sina.weibo.sdk.web.c
    public void b(WebView webView, String str, Bitmap bitmap) {
    }

    @Override // com.sina.weibo.sdk.web.c
    public boolean b(WebView webView, String str) {
        return false;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        setContentView(AZ());
        AY();
    }

    private void AY() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            finish();
            return;
        }
        int i = extras.getInt("type", -1);
        if (i == -1) {
            finish();
            return;
        }
        switch (i) {
            case 0:
                this.aYv = new com.sina.weibo.sdk.web.b.c();
                this.aYw = new com.sina.weibo.sdk.web.a.c(this, this.aYv);
                break;
            case 1:
                this.aYv = new com.sina.weibo.sdk.web.b.d(this);
                this.aYw = new com.sina.weibo.sdk.web.a.d(this, this, this.aYv);
                break;
            case 2:
                this.aYv = new com.sina.weibo.sdk.web.b.a();
                this.aYw = new com.sina.weibo.sdk.web.a.a(this, this, this.aYv);
                break;
        }
        this.aYq.setWebViewClient(this.aYw);
        this.aYv.y(extras);
        Ba();
        if (this.aYv.Bg()) {
            this.aYv.a(new com.sina.weibo.sdk.web.b.b.a() { // from class: com.sina.weibo.sdk.web.WeiboSdkWebActivity.1
                @Override // com.sina.weibo.sdk.web.b.b.a
                public void onComplete(String str) {
                    WeiboSdkWebActivity.this.aYq.loadUrl(WeiboSdkWebActivity.this.aYv.Bh());
                }

                @Override // com.sina.weibo.sdk.web.b.b.a
                public void cQ(String str) {
                    WeiboSdkWebActivity.this.aYw.d(WeiboSdkWebActivity.this, "pic upload error");
                }
            });
        } else {
            this.aYq.loadUrl(this.aYv.Bh());
        }
    }

    private View AZ() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setBackgroundColor(-1);
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        this.aYo = new TextView(this);
        this.aYo.setTextSize(17.0f);
        this.aYo.setTextColor(h.q(-32256, 1728020992));
        this.aYo.setText(h.e(this, "Close", "关闭", "关闭"));
        this.aYo.setOnClickListener(new AnonymousClass2());
        this.aYp = new TextView(this);
        this.aYp.setTextSize(18.0f);
        this.aYp.setTextColor(-11382190);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        this.aYo.setPadding(j.a(10, this), 0, j.a(10, this), 0);
        layoutParams2.addRule(13);
        relativeLayout2.addView(this.aYo, layoutParams);
        relativeLayout2.addView(this.aYp, layoutParams2);
        relativeLayout.addView(relativeLayout2, new RelativeLayout.LayoutParams(-1, j.a(55, this)));
        this.aYq = new WebView(this);
        this.aYq.getSettings().setSavePassword(false);
        this.aYq.getSettings().setAllowFileAccess(false);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.topMargin = j.a(55, this);
        relativeLayout.addView(this.aYq, layoutParams3);
        this.aYr = new LoadingBar(this);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, j.a(3, this));
        layoutParams4.topMargin = j.a(55, this);
        relativeLayout.addView(this.aYr, layoutParams4);
        View view = new View(this);
        view.setBackgroundResource(getResources().getIdentifier("weibosdk_common_shadow_top", "drawable", getPackageName()));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, j.a(3, this));
        layoutParams5.topMargin = j.a(55, this);
        relativeLayout.addView(view, layoutParams5);
        this.aYu = new LinearLayout(this);
        this.aYu.setOrientation(1);
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(getResources().getIdentifier("weibosdk_empty_failed", "drawable", getPackageName()));
        this.aYu.addView(imageView);
        this.aYt = new TextView(this);
        this.aYt.setTextSize(14.0f);
        this.aYt.setTextColor(-4342339);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = j.a(18, this);
        layoutParams6.bottomMargin = j.a(20, this);
        this.aYu.addView(this.aYt, layoutParams6);
        this.aYs = new Button(this);
        this.aYs.setTextSize(16.0f);
        this.aYs.setTextColor(-8882056);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(j.a(TbsListener.ErrorCode.NEEDDOWNLOAD_3, this), j.a(46, this));
        layoutParams7.gravity = 17;
        this.aYu.addView(this.aYs, layoutParams7);
        this.aYs.setBackgroundResource(getResources().getIdentifier("retry_btn_selector", "drawable", getPackageName()));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(13);
        relativeLayout.addView(this.aYu, layoutParams8);
        this.aYu.setVisibility(8);
        this.aYq.setWebChromeClient(new a());
        this.aYs.setOnClickListener(new AnonymousClass3());
        this.aYt.setText(h.e(this, "A network error occurs, please tap the button to reload", "网络出错啦，请点击按钮重新加载", "網路出錯啦，請點擊按鈕重新載入"));
        this.aYs.setText(h.e(this, "channel_data_error", "重新加载", "重新載入"));
        return relativeLayout;
    }

    /* JADX INFO: renamed from: com.sina.weibo.sdk.web.WeiboSdkWebActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("WeiboSdkWebActivity.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.sina.weibo.sdk.web.WeiboSdkWebActivity$2", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.STARTDOWNLOAD_5);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            WeiboSdkWebActivity.this.aYw.Be();
            WeiboSdkWebActivity.this.Bb();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.sina.weibo.sdk.web.WeiboSdkWebActivity$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("WeiboSdkWebActivity.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.sina.weibo.sdk.web.WeiboSdkWebActivity$3", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            WeiboSdkWebActivity.this.aYx = 0;
            WeiboSdkWebActivity.this.Bd();
            WeiboSdkWebActivity.this.aYq.reload();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void Ba() {
        if (!TextUtils.isEmpty(this.aYv.Bi().AS())) {
            this.aYp.setText(this.aYv.Bi().AS());
        }
        this.aYq.getSettings().setJavaScriptEnabled(true);
        this.aYq.getSettings().setSavePassword(false);
        this.aYq.getSettings().setUserAgentString(l.K(this, this.aYv.Bi().getAuthInfo().getAppKey()));
        this.aYq.requestFocus();
        this.aYq.setScrollBarStyle(0);
        if (Build.VERSION.SDK_INT >= 11) {
            this.aYq.removeJavascriptInterface("searchBoxJavaBridge_");
        } else {
            c(this.aYq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bb() {
        finish();
    }

    private class a extends WebChromeClient {
        private a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            WeiboSdkWebActivity.this.aYr.gf(i);
            if (i == 100) {
                WeiboSdkWebActivity.this.aYr.setVisibility(4);
            } else {
                WeiboSdkWebActivity.this.aYr.setVisibility(0);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (TextUtils.isEmpty(WeiboSdkWebActivity.this.aYv.Bi().AS())) {
                WeiboSdkWebActivity.this.aYp.setText(str);
            }
        }
    }

    public void c(WebView webView) {
        if (Build.VERSION.SDK_INT < 11) {
            try {
                webView.getClass().getDeclaredMethod("removeJavascriptInterface", new Class[0]).invoke("searchBoxJavaBridge_", new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    private void Bc() {
        this.aYu.setVisibility(0);
        this.aYq.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bd() {
        this.aYu.setVisibility(8);
        this.aYq.setVisibility(0);
    }

    @Override // com.sina.weibo.sdk.web.c
    public void c(WebView webView, String str) {
        if (this.aYx == -1) {
            Bc();
        } else {
            Bd();
        }
    }

    @Override // com.sina.weibo.sdk.web.c
    public void b(WebView webView, int i, String str, String str2) {
        String url = webView.getUrl();
        try {
            if (TextUtils.isEmpty(url) || TextUtils.isEmpty(str2)) {
                return;
            }
            Uri uri = Uri.parse(url);
            Uri uri2 = Uri.parse(str2);
            if (uri.getHost().equals(uri2.getHost()) && uri.getScheme().equals(uri2.getScheme())) {
                this.aYx = -1;
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.sina.weibo.sdk.web.c
    public void a(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("警告");
        builder.setMessage("你访问的连接可能存在隐患，是否继续访问");
        builder.setPositiveButton("继续", new DialogInterface.OnClickListener() { // from class: com.sina.weibo.sdk.web.WeiboSdkWebActivity.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                sslErrorHandler.proceed();
            }
        });
        builder.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.sina.weibo.sdk.web.WeiboSdkWebActivity.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                sslErrorHandler.cancel();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, alertDialogCreate);
        try {
            alertDialogCreate.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    @Override // com.sina.weibo.sdk.web.c
    public void AV() {
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (this.aYw.Bf()) {
                return true;
            }
            if (this.aYq.canGoBack()) {
                this.aYq.goBack();
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }
}
