package com.alipay.sdk.widget;

import android.R;
import android.content.Context;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class WebViewWindow extends LinearLayout {
    private static Handler f = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f1170a;
    private ProgressBar aCu;
    private WebView aCv;
    private a aCw;
    private b aCx;
    private c aCy;
    private View.OnClickListener aCz;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f1171b;
    private ImageView c;
    private final float k;

    public interface a {
        void a(WebViewWindow webViewWindow, String str);

        boolean a(WebViewWindow webViewWindow, String str, String str2, String str3, JsPromptResult jsPromptResult);
    }

    public interface b {
        boolean a(WebViewWindow webViewWindow, int i, String str, String str2);

        boolean a(WebViewWindow webViewWindow, SslErrorHandler sslErrorHandler, SslError sslError);

        boolean b(WebViewWindow webViewWindow, String str);

        boolean c(WebViewWindow webViewWindow, String str);
    }

    public interface c {
        void g(WebViewWindow webViewWindow);

        void h(WebViewWindow webViewWindow);
    }

    public WebViewWindow(Context context) {
        this(context, null);
    }

    public WebViewWindow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.aCz = new q(this);
        this.k = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        a(context);
        b(context);
        c(context);
    }

    private void a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.f1170a = new ImageView(context);
        this.f1170a.setOnClickListener(this.aCz);
        this.f1170a.setScaleType(ImageView.ScaleType.CENTER);
        this.f1170a.setImageDrawable(com.alipay.sdk.i.l.c("iVBORw0KGgoAAAANSUhEUgAAAEgAAABIBAMAAACnw650AAAAFVBMVEUAAAARjusRkOkQjuoRkeoRj+oQjunya570AAAABnRSTlMAinWeSkk7CjRNAAAAZElEQVRIx+3MOw6AIBQF0YsrMDGx1obaLeGH/S9BQgkJ82rypp4ceTN1ilvyKizmZIAyU7FML0JVYig55BBAfQ2EU4V4CpZJ+2AiSj11C6rUoTannBpRn4W6xNQjLBSI2+TN0w/+3HT2wPClrQAAAABJRU5ErkJggg==", context));
        this.f1170a.setPadding(a(12), 0, a(12), 0);
        linearLayout.addView(this.f1170a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(a(1), a(25)));
        this.f1171b = new TextView(context);
        this.f1171b.setTextColor(-15658735);
        this.f1171b.setTextSize(17.0f);
        this.f1171b.setMaxLines(1);
        this.f1171b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f1171b, layoutParams);
        this.c = new ImageView(context);
        this.c.setOnClickListener(this.aCz);
        this.c.setScaleType(ImageView.ScaleType.CENTER);
        this.c.setImageDrawable(com.alipay.sdk.i.l.c("iVBORw0KGgoAAAANSUhEUgAAAEgAAABICAMAAABiM0N1AAAAmVBMVEUAAAARj+oQjuoRkOsVk/AQj+oRjuoQj+oSkO3///8Rj+kRj+oQkOsTk+whm/8Qj+oRj+oQj+oSkus2p/8QjuoQj+oQj+oQj+oQj+oRj+oTkuwRj+oQj+oRj+oRj+oSkOsSkO0ZlfMbk+8XnPgQj+oRj+oQj+oQj+sSj+sRkOoSkescqv8Rj+oQj+oSj+sXku4Rj+kQjuoQjumXGBCVAAAAMnRSTlMAxPtPF8ry7CoB9npbGwe6lm0wBODazb1+aSejm5GEYjcTDwvls6uJc0g/CdWfRCF20AXrk5QAAAJqSURBVFjD7ZfXmpswEIUFphmDCxi3talurGvm/R8uYSDe5FNBwlzsxf6XmvFBmiaZ/PCdWDk9CWn61OhHCMAaXfoRAth7wx6EkMXnWyrho4yg4bDpquI8Jy78Q7eoj9cmUFijsaLM0JsD9CD0uQAa9aNdPuCFvbA7B9t/Becap8Pu6Q/2jcyH81VHc/WCHDQZXwbvtUhQ61iDlqadncU6Rp31yGkZIzOAu7AjtPpYGREzq/pY5DRFHS1siyO6HfkOKTrMjdb2qevV4zosK7MbkFY2LmYk55hL6juCIFWMOI2KGzblmho3b18EIbxL1hs6r5m2Q2WaEElwS3NW4xh6ZZJuzTtUsBKT4G0h35s4y1mNgkNoS6TZ8SKBXTZQGBNYdPTozXGYKoyLAmOasttjThT4xT6Ch+2qIjRhV9Ja3NC87Kyo5We1vCNEMW1T+j1VLZ9UhE54Q1DL52r5piJ0YxdegvWlHOwTu76uKkJX+MOTHno4YFSEbHYdhViojsLrCTg/MKnhKWaEYzvkZFM8aOkPH7iTSvoFZKD7jGEJbarkRaxQyOeWvGVIbsji152jK7TbDgRzcIuz7SGj89BFU8d30TqWeDtrILxyTkD1IXfvmHseuU3lVHDz607bw0f3xDqejm5ncd0j8VDwfoibRy8RcgTkWHBvocbDbMlJsQAkGnAOHwGy90kLmQY1Wkob07/GaCNRIzdoWK7/+6y/XkLDJCcynOGFuUrKIMuCMonNr9VpSOQoIxBgJ0SacGbzZNy4ICrkscvU2fpElYz+U3sd+aQThjfVmjNa5i15kLcojM3Gz8kP34jf4VaV3X55gNEAAAAASUVORK5CYII=", context));
        this.c.setPadding(a(12), 0, a(12), 0);
        linearLayout.addView(this.c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, a(48)));
    }

    private void b(Context context) {
        this.aCu = new ProgressBar(context, null, R.style.Widget.ProgressBar.Horizontal);
        this.aCu.setProgressDrawable(context.getResources().getDrawable(R.drawable.progress_horizontal));
        this.aCu.setMax(100);
        this.aCu.setBackgroundColor(-218103809);
        addView(this.aCu, new LinearLayout.LayoutParams(-1, a(2)));
    }

    private void c(Context context) {
        this.aCv = new WebView(context);
        this.aCv.setVerticalScrollbarOverlay(true);
        a(this.aCv, context);
        WebSettings settings = this.aCv.getSettings();
        settings.setUseWideViewPort(true);
        settings.setAppCacheMaxSize(5242880L);
        settings.setAppCachePath(context.getCacheDir().getAbsolutePath());
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        try {
            this.aCv.removeJavascriptInterface("searchBoxJavaBridge_");
            this.aCv.removeJavascriptInterface("accessibility");
            this.aCv.removeJavascriptInterface("accessibilityTraversal");
        } catch (Exception unused) {
        }
        addView(this.aCv, new LinearLayout.LayoutParams(-1, -1));
    }

    protected void a(WebView webView, Context context) {
        webView.getSettings().setUserAgentString(webView.getSettings().getUserAgentString() + " AlipaySDK(" + context.getPackageName() + "/" + com.alipay.sdk.i.o.h(context) + "/15.6.4)");
    }

    public void setChromeProxy(a aVar) {
        this.aCw = aVar;
        if (aVar == null) {
            this.aCv.setWebChromeClient(null);
        } else {
            this.aCv.setWebChromeClient(new s(this));
        }
    }

    public void setWebClientProxy(b bVar) {
        this.aCx = bVar;
        if (bVar == null) {
            this.aCv.setWebViewClient(null);
        } else {
            this.aCv.setWebViewClient(new t(this));
        }
    }

    public void setWebEventProxy(c cVar) {
        this.aCy = cVar;
    }

    public String getUrl() {
        return this.aCv.getUrl();
    }

    public void a(String str) {
        this.aCv.loadUrl(str);
    }

    public void a(String str, byte[] bArr) {
        this.aCv.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.f1170a;
    }

    public TextView getTitle() {
        return this.f1171b;
    }

    public ImageView getRefreshButton() {
        return this.c;
    }

    public ProgressBar getProgressbar() {
        return this.aCu;
    }

    public WebView getWebView() {
        return this.aCv;
    }

    public void a() {
        removeAllViews();
        this.aCv.removeAllViews();
        this.aCv.setWebViewClient(null);
        this.aCv.setWebChromeClient(null);
        this.aCv.destroy();
    }

    private int a(int i) {
        return (int) (i * this.k);
    }
}
