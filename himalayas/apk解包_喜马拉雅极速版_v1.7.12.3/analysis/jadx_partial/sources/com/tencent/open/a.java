package com.tencent.open;

import android.R;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.open.a.f;
import com.tencent.open.b.g;
import com.tencent.open.d.i;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.tencent.open.c {
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    static final FrameLayout.LayoutParams bjK;
    static Toast bjQ;
    private static WeakReference<ProgressDialog> f;
    private c bjL;
    private com.tencent.tauth.b bjM;
    private FrameLayout bjN;
    private com.tencent.open.c.b bjO;
    private com.tencent.connect.b.b bjP;
    private WeakReference<Context> e;
    private String g;
    private Handler l;
    private boolean m;

    private static /* synthetic */ void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ProGuard", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.ProgressDialog", "", "", "", "void"), 518);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.ProgressDialog", "", "", "", "void"), 522);
    }

    static {
        ajc$preClinit();
        bjK = new FrameLayout.LayoutParams(-1, -1);
        bjQ = null;
    }

    private class d extends Handler {
        private c bjT;

        public d(c cVar, Looper looper) {
            super(looper);
            this.bjT = cVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            f.b("openSDK_LOG.TDialog", "--handleMessage--msg.WHAT = " + message.what);
            switch (message.what) {
                case 1:
                    this.bjT.a((String) message.obj);
                    break;
                case 2:
                    this.bjT.onCancel();
                    break;
                case 3:
                    if (a.this.e != null && a.this.e.get() != null) {
                        a.c((Context) a.this.e.get(), (String) message.obj);
                        break;
                    }
                    break;
                case 5:
                    if (a.this.e != null && a.this.e.get() != null) {
                        a.d((Context) a.this.e.get(), (String) message.obj);
                        break;
                    }
                    break;
            }
        }
    }

    private static class c implements com.tencent.tauth.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f3531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f3532b;
        private com.tencent.tauth.b bjS;
        private WeakReference<Context> c;
        private String d;

        public c(Context context, String str, String str2, String str3, com.tencent.tauth.b bVar) {
            this.c = new WeakReference<>(context);
            this.d = str;
            this.f3531a = str2;
            this.f3532b = str3;
            this.bjS = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str) {
            try {
                aX(i.aL(str));
            } catch (JSONException e) {
                e.printStackTrace();
                a(new com.tencent.tauth.d(-4, "服务器返回数据格式有误!", str));
            }
        }

        @Override // com.tencent.tauth.b
        public void aX(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            g.FX().a(this.d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, jSONObject.optInt("ret", -6), this.f3531a, false);
            com.tencent.tauth.b bVar = this.bjS;
            if (bVar != null) {
                bVar.aX(jSONObject);
                this.bjS = null;
            }
        }

        @Override // com.tencent.tauth.b
        public void a(com.tencent.tauth.d dVar) {
            String str;
            if (dVar.errorMessage != null) {
                str = dVar.errorMessage + this.f3531a;
            } else {
                str = this.f3531a;
            }
            g gVarFX = g.FX();
            gVarFX.a(this.d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, dVar.errorCode, str, false);
            com.tencent.tauth.b bVar = this.bjS;
            if (bVar != null) {
                bVar.a(dVar);
                this.bjS = null;
            }
        }

        @Override // com.tencent.tauth.b
        public void onCancel() {
            com.tencent.tauth.b bVar = this.bjS;
            if (bVar != null) {
                bVar.onCancel();
                this.bjS = null;
            }
        }
    }

    public a(Context context, String str, String str2, com.tencent.tauth.b bVar, com.tencent.connect.b.b bVar2) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.m = false;
        this.bjP = null;
        this.e = new WeakReference<>(context);
        this.g = str2;
        this.bjL = new c(context, str, str2, bVar2.getAppId(), bVar);
        this.l = new d(this.bjL, context.getMainLooper());
        this.bjM = bVar;
        this.bjP = bVar2;
    }

    @Override // com.tencent.open.c, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        a();
        b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        c cVar = this.bjL;
        if (cVar != null) {
            cVar.onCancel();
        }
        super.onBackPressed();
    }

    private void a() {
        new TextView(this.e.get()).setText("test");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.bjO = new com.tencent.open.c.b(this.e.get());
        this.bjO.setLayoutParams(layoutParams);
        this.bjN = new FrameLayout(this.e.get());
        layoutParams.gravity = 17;
        this.bjN.setLayoutParams(layoutParams);
        this.bjN.addView(this.bjO);
        setContentView(this.bjN);
    }

    @Override // com.tencent.open.c
    protected void a(String str) {
        f.b("openSDK_LOG.TDialog", "--onConsoleMessage--");
        try {
            this.bkh.d(this.bjO, str);
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void b() {
        this.bjO.setVerticalScrollBarEnabled(false);
        this.bjO.setHorizontalScrollBarEnabled(false);
        this.bjO.setWebViewClient(new C0161a());
        this.bjO.setWebChromeClient(this.bki);
        this.bjO.clearFormData();
        WebSettings settings = this.bjO.getSettings();
        if (settings == null) {
            return;
        }
        settings.setSavePassword(false);
        settings.setSaveFormData(false);
        settings.setCacheMode(-1);
        settings.setNeedInitialFocus(false);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setJavaScriptEnabled(true);
        WeakReference<Context> weakReference = this.e;
        if (weakReference != null && weakReference.get() != null) {
            settings.setDatabaseEnabled(true);
            settings.setDatabasePath(this.e.get().getApplicationContext().getDir("databases", 0).getPath());
        }
        settings.setDomStorageEnabled(true);
        this.bkh.a(new b(), "sdk_js_if");
        this.bjO.loadUrl(this.g);
        this.bjO.setLayoutParams(bjK);
        this.bjO.setVisibility(4);
        this.bjO.getSettings().setSavePassword(false);
    }

    private class b extends com.tencent.open.b.C0163b {
        private b() {
        }
    }

    /* JADX INFO: renamed from: com.tencent.open.a$a, reason: collision with other inner class name */
    private class C0161a extends WebViewClient {
        private C0161a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            f.a("openSDK_LOG.TDialog", "Redirect URL: " + str);
            if (str.startsWith(com.tencent.open.d.f.Ga().a((Context) a.this.e.get(), "auth://tauth.qq.com/"))) {
                a.this.bjL.aX(i.aT(str));
                if (a.this.isShowing()) {
                    a.this.dismiss();
                }
                return true;
            }
            if (str.startsWith("auth://cancel")) {
                a.this.bjL.onCancel();
                if (a.this.isShowing()) {
                    a.this.dismiss();
                }
                return true;
            }
            if (str.startsWith("auth://close")) {
                if (a.this.isShowing()) {
                    a.this.dismiss();
                }
                return true;
            }
            if (!str.startsWith("download://")) {
                return str.startsWith("auth://progress");
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(Uri.decode(str.substring(11))));
                intent.addFlags(268435456);
                if (a.this.e != null && a.this.e.get() != null) {
                    ((Context) a.this.e.get()).startActivity(intent);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            a.this.bjL.a(new com.tencent.tauth.d(i, str, str2));
            if (a.this.e != null && a.this.e.get() != null) {
                Toast.makeText((Context) a.this.e.get(), "网络连接异常或系统错误", 0).show();
            }
            a.this.dismiss();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            f.a("openSDK_LOG.TDialog", "Webview loading URL: " + str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            a.this.bjO.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, String str) {
        try {
            JSONObject jSONObjectAL = i.aL(str);
            int i = jSONObjectAL.getInt("type");
            String string = jSONObjectAL.getString("msg");
            if (i == 0) {
                if (bjQ == null) {
                    bjQ = Toast.makeText(context, string, 0);
                } else {
                    bjQ.setView(bjQ.getView());
                    bjQ.setText(string);
                    bjQ.setDuration(0);
                }
                bjQ.show();
                return;
            }
            if (i == 1) {
                if (bjQ == null) {
                    bjQ = Toast.makeText(context, string, 1);
                } else {
                    bjQ.setView(bjQ.getView());
                    bjQ.setText(string);
                    bjQ.setDuration(1);
                }
                bjQ.show();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            JSONObject jSONObjectAL = i.aL(str);
            int i = jSONObjectAL.getInt(com.ximalaya.ting.android.hybridview.e.a.ACTION);
            String string = jSONObjectAL.getString("msg");
            if (i == 1) {
                if (f == null || f.get() == null) {
                    ProgressDialog progressDialog = new ProgressDialog(context);
                    progressDialog.setMessage(string);
                    f = new WeakReference<>(progressDialog);
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) null, progressDialog);
                    try {
                        progressDialog.show();
                        return;
                    } finally {
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                    }
                }
                f.get().setMessage(string);
                if (f.get().isShowing()) {
                    return;
                }
                ProgressDialog progressDialog2 = f.get();
                org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_1, (Object) null, progressDialog2);
                try {
                    progressDialog2.show();
                    return;
                } finally {
                    PluginAgent.aspectOf().afterDialogShow(aVarA2);
                }
                e.printStackTrace();
            }
            if (i != 0 || f == null || f.get() == null || !f.get().isShowing()) {
                return;
            }
            f.get().dismiss();
            f = null;
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
