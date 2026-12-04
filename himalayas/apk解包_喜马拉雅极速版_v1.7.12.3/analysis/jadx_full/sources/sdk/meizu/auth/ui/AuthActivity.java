package sdk.meizu.auth.ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import sdk.meizu.auth.OAuthError;
import sdk.meizu.auth.a;
import sdk.meizu.auth.b;
import sdk.meizu.auth.c;
import sdk.meizu.auth.callback.AuthResponse;

/* JADX INFO: loaded from: classes2.dex */
public class AuthActivity extends Activity {
    private static final String TAG = "AuthActivity";
    private AuthResponse dVa;
    private a dVb;
    private boolean dVc = false;
    protected WebView mWebView;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Ba();
        aHf();
        aHg();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && i == 4) {
            if (this.mWebView.canGoBack()) {
                this.mWebView.goBack();
                return true;
            }
            b(new OAuthError("cancel"));
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    protected void Ba() {
        Log.v(TAG, "initWebView");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setFitsSystemWindows(true);
        this.mWebView = new WebView(this);
        this.mWebView.setLayoutParams(layoutParams);
        frameLayout.addView(this.mWebView);
        setContentView(frameLayout);
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(2);
        settings.setAppCacheEnabled(false);
        this.mWebView.setWebViewClient(new WebViewClient() { // from class: sdk.meizu.auth.ui.AuthActivity.1
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                Log.v(AuthActivity.TAG, "onPageStarted");
                if (AuthActivity.this.dVb != null && str.startsWith(AuthActivity.this.dVb.aGX())) {
                    switch (AnonymousClass2.dVe[AuthActivity.this.dVb.aGY().ordinal()]) {
                        case 1:
                            AuthActivity.this.pi(str);
                            break;
                        case 2:
                            AuthActivity.this.pj(str);
                            break;
                    }
                }
                super.onPageStarted(webView, str, bitmap);
            }
        });
    }

    /* JADX INFO: renamed from: sdk.meizu.auth.ui.AuthActivity$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] dVe = new int[b.values().length];

        static {
            try {
                dVe[b.AUTH_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                dVe[b.IMPLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void aHf() {
        Log.v(TAG, "parseIntent");
        Intent intent = getIntent();
        this.dVa = AuthResponse.u(intent);
        this.dVb = a.s(intent);
    }

    protected void aHg() {
        Log.v(TAG, "loadAuthPage isSysAuth : " + this.dVb.aGZ());
        sdk.meizu.auth.b.a.gc(this);
        if (this.dVb.aGZ()) {
            this.mWebView.loadUrl(this.dVb.aHb());
        } else {
            this.mWebView.loadUrl(this.dVb.aHa());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pi(String str) {
        Log.v(TAG, "handleCodeResponse");
        if (this.dVc) {
            return;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("code");
        if (!TextUtils.isEmpty(queryParameter)) {
            this.dVc = true;
            AuthResponse authResponse = this.dVa;
            if (authResponse != null) {
                authResponse.pg(queryParameter);
            }
            finish();
            return;
        }
        b(OAuthError.x(uri));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pj(String str) {
        Log.v(TAG, "handleImplictResponse");
        if (this.dVc) {
            return;
        }
        OAuthError oAuthErrorAHe = null;
        c cVar = new c(str);
        if (cVar.isSuccess()) {
            this.dVc = true;
            AuthResponse authResponse = this.dVa;
            if (authResponse != null) {
                authResponse.a(cVar.aHd());
            }
            finish();
        } else {
            oAuthErrorAHe = cVar.aHe();
        }
        if (oAuthErrorAHe != null) {
            b(oAuthErrorAHe);
        }
    }

    private void b(OAuthError oAuthError) {
        Log.v(TAG, "handleAuthError");
        this.dVc = true;
        AuthResponse authResponse = this.dVa;
        if (authResponse != null) {
            authResponse.a(oAuthError);
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.mWebView = null;
        this.dVa = null;
        this.dVb = null;
        super.onDestroy();
    }
}
