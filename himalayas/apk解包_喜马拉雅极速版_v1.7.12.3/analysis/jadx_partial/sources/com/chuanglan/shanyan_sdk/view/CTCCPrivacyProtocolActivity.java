package com.chuanglan.shanyan_sdk.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chuanglan.shanyan_sdk.c.k;
import com.coloros.mcssdk.mode.Message;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class CTCCPrivacyProtocolActivity extends Activity {
    private ProgressWebView aJX;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f2486b = false;

    /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.view.CTCCPrivacyProtocolActivity$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (CTCCPrivacyProtocolActivity.this.aJX == null || !CTCCPrivacyProtocolActivity.this.aJX.canGoBack()) {
                CTCCPrivacyProtocolActivity.this.finish();
            } else {
                CTCCPrivacyProtocolActivity.this.aJX.goBack();
            }
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.view.CTCCPrivacyProtocolActivity$1", "android.view.View", "arg0", "", "void"), 0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void a() {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT < 21) {
            if (Build.VERSION.SDK_INT >= 19) {
                getWindow().addFlags(67108864);
            }
        } else {
            window.clearFlags(67108864);
            window.getDecorView().setSystemUiVisibility(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            if (Build.VERSION.SDK_INT >= 23) {
                window.getDecorView().setSystemUiVisibility(9216);
            }
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    private void a(String str) {
        this.aJX.loadUrl(str);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
        setContentView(k.az(this).bb("activity_ctcc_privacy_protocol"));
        TextView textView = (TextView) findViewById(k.az(this).d(ConstantCucc.OAUTH_TITLE));
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(k.az(this).d("agreement_title"));
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        String stringExtra2 = intent.getStringExtra(Message.TITLE);
        textView.setText(stringExtra2);
        if ("中国联通认证服务协议".equals(stringExtra2)) {
            relativeLayout.setVisibility(8);
            this.f2486b = true;
        }
        findViewById(k.az(this).d("ctcc_agreement_back")).setOnClickListener(new AnonymousClass1());
        this.aJX = (ProgressWebView) findViewById(k.az(this).d("baseweb_webview"));
        this.aJX.getSettings().setJavaScriptEnabled(true);
        this.aJX.getSettings().setSupportZoom(true);
        this.aJX.getSettings().setBuiltInZoomControls(true);
        this.aJX.getSettings().setCacheMode(2);
        this.aJX.getSettings().setSupportMultipleWindows(true);
        this.aJX.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.aJX.setWebViewClient(new WebViewClient() { // from class: com.chuanglan.shanyan_sdk.view.CTCCPrivacyProtocolActivity.2
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (!CTCCPrivacyProtocolActivity.this.f2486b.booleanValue()) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                CTCCPrivacyProtocolActivity.this.finish();
                return true;
            }
        });
        if (com.chuanglan.shanyan_sdk.c.f.b(stringExtra)) {
            a(stringExtra);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.aJX.canGoBack()) {
            this.aJX.goBack();
            return true;
        }
        if (i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        finish();
        return true;
    }
}
