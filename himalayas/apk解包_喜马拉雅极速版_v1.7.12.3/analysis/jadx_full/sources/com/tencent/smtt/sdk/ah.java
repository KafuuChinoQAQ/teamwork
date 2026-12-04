package com.tencent.smtt.sdk;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.WebResourceError;
import com.tencent.smtt.export.external.interfaces.ClientCertRequest;
import com.tencent.smtt.export.external.interfaces.HttpAuthHandler;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.utils.TbsLog;
import java.io.InputStream;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi", "Override"})
class ah extends android.webkit.WebViewClient {
    private static String c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebViewClient f3701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f3702b;

    private static class a extends ClientCertRequest {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private android.webkit.ClientCertRequest f3703a;

        public a(android.webkit.ClientCertRequest clientCertRequest) {
            this.f3703a = clientCertRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void cancel() {
            this.f3703a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String getHost() {
            return this.f3703a.getHost();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String[] getKeyTypes() {
            return this.f3703a.getKeyTypes();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public int getPort() {
            return this.f3703a.getPort();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public Principal[] getPrincipals() {
            return this.f3703a.getPrincipals();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void ignore() {
            this.f3703a.ignore();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
            this.f3703a.proceed(privateKey, x509CertificateArr);
        }
    }

    private static class b implements HttpAuthHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private android.webkit.HttpAuthHandler f3704a;

        b(android.webkit.HttpAuthHandler httpAuthHandler) {
            this.f3704a = httpAuthHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void cancel() {
            this.f3704a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void proceed(String str, String str2) {
            this.f3704a.proceed(str, str2);
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public boolean useHttpAuthUsernamePassword() {
            return this.f3704a.useHttpAuthUsernamePassword();
        }
    }

    private static class c implements SslErrorHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        android.webkit.SslErrorHandler f3705a;

        c(android.webkit.SslErrorHandler sslErrorHandler) {
            this.f3705a = sslErrorHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void cancel() {
            this.f3705a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void proceed() {
            this.f3705a.proceed();
        }
    }

    private static class d implements SslError {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        android.net.http.SslError f3706a;

        d(android.net.http.SslError sslError) {
            this.f3706a = sslError;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean addError(int i) {
            return this.f3706a.addError(i);
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public SslCertificate getCertificate() {
            return this.f3706a.getCertificate();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public int getPrimaryError() {
            return this.f3706a.getPrimaryError();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean hasError(int i) {
            return this.f3706a.hasError(i);
        }
    }

    private class e implements WebResourceRequest {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3708b;
        private boolean c;
        private boolean d;
        private boolean e;
        private String f;
        private Map<String, String> g;

        public e(String str, boolean z, boolean z2, boolean z3, String str2, Map<String, String> map) {
            this.f3708b = str;
            this.c = z;
            this.d = z2;
            this.e = z3;
            this.f = str2;
            this.g = map;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.g;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return Uri.parse(this.f3708b);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.e;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.c;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            return this.d;
        }
    }

    private static class f implements WebResourceRequest {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        android.webkit.WebResourceRequest f3709a;

        f(android.webkit.WebResourceRequest webResourceRequest) {
            this.f3709a = webResourceRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f3709a.getMethod();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.f3709a.getRequestHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return this.f3709a.getUrl();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.f3709a.hasGesture();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.f3709a.isForMainFrame();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            if (Build.VERSION.SDK_INT >= 24) {
                Object objA = com.tencent.smtt.utils.r.a(this.f3709a, "isRedirect");
                if (objA instanceof Boolean) {
                    return ((Boolean) objA).booleanValue();
                }
            }
            return false;
        }
    }

    private static class g extends WebResourceResponse {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        android.webkit.WebResourceResponse f3710a;

        public g(android.webkit.WebResourceResponse webResourceResponse) {
            this.f3710a = webResourceResponse;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public InputStream getData() {
            return this.f3710a.getData();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getEncoding() {
            return this.f3710a.getEncoding();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getMimeType() {
            return this.f3710a.getMimeType();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getReasonPhrase() {
            return this.f3710a.getReasonPhrase();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public Map<String, String> getResponseHeaders() {
            return this.f3710a.getResponseHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public int getStatusCode() {
            return this.f3710a.getStatusCode();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setData(InputStream inputStream) {
            this.f3710a.setData(inputStream);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setEncoding(String str) {
            this.f3710a.setEncoding(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setMimeType(String str) {
            this.f3710a.setMimeType(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setResponseHeaders(Map<String, String> map) {
            this.f3710a.setResponseHeaders(map);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setStatusCodeAndReasonPhrase(int i, String str) {
            this.f3710a.setStatusCodeAndReasonPhrase(i, str);
        }
    }

    ah(WebView webView, WebViewClient webViewClient) {
        this.f3702b = webView;
        this.f3701a = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(android.webkit.WebView webView, String str, boolean z) {
        this.f3702b.a(webView);
        this.f3701a.doUpdateVisitedHistory(this.f3702b, str, z);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(android.webkit.WebView webView, Message message, Message message2) {
        this.f3702b.a(webView);
        this.f3701a.onFormResubmission(this.f3702b, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(android.webkit.WebView webView, String str) {
        this.f3702b.a(webView);
        this.f3701a.onLoadResource(this.f3702b, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(android.webkit.WebView webView, String str) throws Throwable {
        com.tencent.smtt.utils.w wVarA;
        if (c == null && (wVarA = com.tencent.smtt.utils.w.a()) != null) {
            wVarA.a(true);
            c = Boolean.toString(true);
        }
        this.f3702b.a(webView);
        this.f3702b.f3663a++;
        this.f3701a.onPageFinished(this.f3702b, str);
        if (TbsConfig.APP_QZONE.equals(webView.getContext().getApplicationInfo().packageName)) {
            this.f3702b.a(webView.getContext());
        }
        TbsLog.app_extra("SystemWebViewClient", webView.getContext());
        WebView.d();
        if (!TbsShareManager.mHasQueryed && this.f3702b.getContext() != null && TbsShareManager.isThirdPartyApp(this.f3702b.getContext())) {
            TbsShareManager.mHasQueryed = true;
            new Thread(new ai(this)).start();
        }
        if (this.f3702b.getContext() == null || TbsLogReport.getInstance(this.f3702b.getContext()).getShouldUploadEventReport()) {
            return;
        }
        TbsLogReport.getInstance(this.f3702b.getContext()).setShouldUploadEventReport(true);
        TbsLogReport.getInstance(this.f3702b.getContext()).dailyReport();
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(android.webkit.WebView webView, String str, Bitmap bitmap) {
        this.f3702b.a(webView);
        this.f3701a.onPageStarted(this.f3702b, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(android.webkit.WebView webView, android.webkit.ClientCertRequest clientCertRequest) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3702b.a(webView);
            this.f3701a.onReceivedClientCertRequest(this.f3702b, new a(clientCertRequest));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(android.webkit.WebView webView, int i, String str, String str2) {
        this.f3702b.a(webView);
        this.f3701a.onReceivedError(this.f3702b, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.f3702b.a(webView);
        this.f3701a.onReceivedError(this.f3702b, webResourceRequest != null ? new f(webResourceRequest) : null, webResourceError != null ? new aj(this, webResourceError) : null);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(android.webkit.WebView webView, android.webkit.HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f3702b.a(webView);
        this.f3701a.onReceivedHttpAuthRequest(this.f3702b, new b(httpAuthHandler), str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest, android.webkit.WebResourceResponse webResourceResponse) {
        this.f3702b.a(webView);
        this.f3701a.onReceivedHttpError(this.f3702b, new f(webResourceRequest), new g(webResourceResponse));
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(12)
    public void onReceivedLoginRequest(android.webkit.WebView webView, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 12) {
            this.f3702b.a(webView);
            this.f3701a.onReceivedLoginRequest(this.f3702b, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(8)
    public void onReceivedSslError(android.webkit.WebView webView, android.webkit.SslErrorHandler sslErrorHandler, android.net.http.SslError sslError) {
        if (Build.VERSION.SDK_INT >= 8) {
            this.f3702b.a(webView);
            this.f3701a.onReceivedSslError(this.f3702b, new c(sslErrorHandler), new d(sslError));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(android.webkit.WebView webView, float f2, float f3) {
        this.f3702b.a(webView);
        this.f3701a.onScaleChanged(this.f3702b, f2, f3);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(android.webkit.WebView webView, Message message, Message message2) {
        this.f3702b.a(webView);
        this.f3701a.onTooManyRedirects(this.f3702b, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(android.webkit.WebView webView, KeyEvent keyEvent) {
        this.f3702b.a(webView);
        this.f3701a.onUnhandledKeyEvent(this.f3702b, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    @Override // android.webkit.WebViewClient
    public android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest) {
        boolean zBooleanValue;
        if (Build.VERSION.SDK_INT < 21 || webResourceRequest == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Object objA = com.tencent.smtt.utils.r.a(webResourceRequest, "isRedirect");
            if (objA instanceof Boolean) {
                zBooleanValue = ((Boolean) objA).booleanValue();
            } else {
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = false;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = this.f3701a.shouldInterceptRequest(this.f3702b, new e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), zBooleanValue, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
        if (webResourceResponseShouldInterceptRequest == null) {
            return null;
        }
        android.webkit.WebResourceResponse webResourceResponse = new android.webkit.WebResourceResponse(webResourceResponseShouldInterceptRequest.getMimeType(), webResourceResponseShouldInterceptRequest.getEncoding(), webResourceResponseShouldInterceptRequest.getData());
        webResourceResponse.setResponseHeaders(webResourceResponseShouldInterceptRequest.getResponseHeaders());
        int statusCode = webResourceResponseShouldInterceptRequest.getStatusCode();
        String reasonPhrase = webResourceResponseShouldInterceptRequest.getReasonPhrase();
        if (statusCode != webResourceResponse.getStatusCode() || (reasonPhrase != null && !reasonPhrase.equals(webResourceResponse.getReasonPhrase()))) {
            webResourceResponse.setStatusCodeAndReasonPhrase(statusCode, reasonPhrase);
        }
        return webResourceResponse;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, String str) {
        WebResourceResponse webResourceResponseShouldInterceptRequest;
        if (Build.VERSION.SDK_INT >= 11 && (webResourceResponseShouldInterceptRequest = this.f3701a.shouldInterceptRequest(this.f3702b, str)) != null) {
            return new android.webkit.WebResourceResponse(webResourceResponseShouldInterceptRequest.getMimeType(), webResourceResponseShouldInterceptRequest.getEncoding(), webResourceResponseShouldInterceptRequest.getData());
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(android.webkit.WebView webView, KeyEvent keyEvent) {
        this.f3702b.a(webView);
        return this.f3701a.shouldOverrideKeyEvent(this.f3702b, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String str) {
        if (str == null || this.f3702b.showDebugView(str)) {
            return true;
        }
        this.f3702b.a(webView);
        return this.f3701a.shouldOverrideUrlLoading(this.f3702b, str);
    }
}
