package com.ximalaya.ting.android.host.view.other;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.gson.Gson;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.framework.g.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LocalTemplateWebView extends WebView {
    private ActionMode cBr;
    private List<String> cBs;
    private a cBt;
    private RichWebView.f cBu;
    private RichWebView.c cBv;
    private WebViewClient cBw;
    private int cBx;
    private b cBy;
    private Handler handler;

    public interface a {
        void aA(String str, String str2);
    }

    public interface b {
        void aip();
    }

    public LocalTemplateWebView(Context context) {
        super(context);
        this.cBs = new ArrayList();
        this.cBw = new WebViewClient() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                webView.loadUrl("javascript:JsInterface.resize(document.body.getBoundingClientRect().height)");
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return (LocalTemplateWebView.this.cBu == null || LocalTemplateWebView.this.cBu.kh(str)) ? true : true;
            }
        };
        this.cBx = 0;
        this.cBy = null;
        this.handler = new Handler() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.4
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1 && LocalTemplateWebView.this.cBy != null) {
                    LocalTemplateWebView.this.cBy.aip();
                }
            }
        };
    }

    public LocalTemplateWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cBs = new ArrayList();
        this.cBw = new WebViewClient() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                webView.loadUrl("javascript:JsInterface.resize(document.body.getBoundingClientRect().height)");
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return (LocalTemplateWebView.this.cBu == null || LocalTemplateWebView.this.cBu.kh(str)) ? true : true;
            }
        };
        this.cBx = 0;
        this.cBy = null;
        this.handler = new Handler() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.4
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1 && LocalTemplateWebView.this.cBy != null) {
                    LocalTemplateWebView.this.cBy.aip();
                }
            }
        };
    }

    public LocalTemplateWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cBs = new ArrayList();
        this.cBw = new WebViewClient() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                webView.loadUrl("javascript:JsInterface.resize(document.body.getBoundingClientRect().height)");
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return (LocalTemplateWebView.this.cBu == null || LocalTemplateWebView.this.cBu.kh(str)) ? true : true;
            }
        };
        this.cBx = 0;
        this.cBy = null;
        this.handler = new Handler() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.4
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1 && LocalTemplateWebView.this.cBy != null) {
                    LocalTemplateWebView.this.cBy.aip();
                }
            }
        };
    }

    @Override // android.webkit.WebView
    public void onPause() {
        super.onPause();
        ain();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        release();
        super.destroy();
    }

    public void setURLClickListener(RichWebView.f fVar) {
        this.cBu = fVar;
    }

    public void setActionSelectListener(a aVar) {
        this.cBt = aVar;
    }

    public void setOnImageClickListener(RichWebView.c cVar) {
        this.cBv = cVar;
    }

    @Override // android.webkit.WebView, android.view.View
    public void setOverScrollMode(int i) {
        try {
            super.setOverScrollMode(i);
        } catch (Throwable th) {
            CrashReport.postCatchedException(th);
        }
    }

    public void setData(String str) {
        if (Looper.myLooper() == null) {
            return;
        }
        setWebViewClient(this.cBw);
        WebSettings settings = getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            settings.setSavePassword(false);
            settings.setSupportZoom(false);
            settings.setBuiltInZoomControls(false);
            settings.setUseWideViewPort(true);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
            settings.setLoadWithOverviewMode(true);
            settings.setDomStorageEnabled(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            settings.setAppCacheEnabled(false);
            if (Build.VERSION.SDK_INT > 17) {
                try {
                    settings.setMediaPlaybackRequiresUserGesture(false);
                } catch (Throwable unused) {
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            setWebContentsDebuggingEnabled(true);
        }
        try {
            addJavascriptInterface(new JsInterface(), "JsInterface");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            loadDataWithBaseURL(null, str, "text/html", "utf-8", null);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        setFocusable(false);
        Nd();
    }

    class JsInterface {
        JsInterface() {
        }

        @JavascriptInterface
        public void click(final String str, final int i) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.JsInterface.1
                @Override // java.lang.Runnable
                public void run() {
                    if (LocalTemplateWebView.this.cBv != null) {
                        LocalTemplateWebView.this.cBv.e((List) new Gson().fromJson(str, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.view.f.c>>() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.JsInterface.1.1
                        }.getType()), i);
                    }
                }
            });
        }

        @JavascriptInterface
        public void callback(String str, String str2) {
            if (LocalTemplateWebView.this.cBt != null) {
                LocalTemplateWebView.this.cBt.aA(str2, str);
            }
        }

        @JavascriptInterface
        public void resize(float f) {
            com.ximalaya.ting.android.xmutil.d.i("mark123123", "value = " + f);
        }
    }

    private ActionMode a(ActionMode actionMode) {
        if (actionMode != null) {
            Menu menu = actionMode.getMenu();
            this.cBr = actionMode;
            menu.clear();
            for (int i = 0; i < this.cBs.size(); i++) {
                menu.add(this.cBs.get(i));
            }
            for (int i2 = 0; i2 < menu.size(); i2++) {
                menu.getItem(i2).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.2
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public boolean onMenuItemClick(MenuItem menuItem) {
                        LocalTemplateWebView.this.kf((String) menuItem.getTitle());
                        LocalTemplateWebView.this.aim();
                        return true;
                    }
                });
            }
        }
        this.cBr = actionMode;
        return actionMode;
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return a(super.startActionMode(callback));
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        ActionMode actionModeStartActionMode;
        try {
            actionModeStartActionMode = super.startActionMode(callback, i);
        } catch (Exception e) {
            e.printStackTrace();
            actionModeStartActionMode = null;
        }
        return a(actionModeStartActionMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aim() {
        ActionMode actionMode = this.cBr;
        if (actionMode != null) {
            actionMode.finish();
            this.cBr = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kf(String str) {
        kg("(function getSelectedText() {var txt;var title = \"" + str + "\";if (window.getSelection) {txt = window.getSelection().toString();} else if (window.document.getSelection) {txt = window.document.getSelection().toString();} else if (window.document.selection) {txt = window.document.selection.createRange().text;}JsInterface.callback(txt,title);})()");
    }

    private void kg(String str) {
        if (Build.VERSION.SDK_INT >= 19) {
            evaluateJavascript("javascript:" + str, null);
            return;
        }
        loadUrl("javascript:" + str);
    }

    public void setActionList(List<String> list) {
        this.cBs = list;
    }

    public void ain() {
        aim();
    }

    public void aio() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("复制");
        setActionList(arrayList);
        getSettings().setBuiltInZoomControls(true);
        getSettings().setDisplayZoomControls(false);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        setActionSelectListener(new a() { // from class: com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.3
            @Override // com.ximalaya.ting.android.host.view.other.LocalTemplateWebView.a
            public void aA(String str, String str2) {
                g.fA("已复制");
                ((ClipboardManager) LocalTemplateWebView.this.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str2));
            }
        });
    }

    private void release() {
        loadUrl("about:blank");
        aim();
        removeJavascriptInterface("JsInterface");
        if (getSettings() != null) {
            getSettings().setJavaScriptEnabled(false);
        }
        if (getParent() == null || !(getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) getParent()).removeView(this);
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getContentHeight() != this.cBx) {
            this.handler.sendEmptyMessage(1);
            this.cBx = getContentHeight();
            com.ximalaya.ting.android.xmutil.d.i("mark123123", "contentChange height=" + getContentHeight());
        }
    }

    public void setOnContentChangeListener(b bVar) {
        this.cBy = bVar;
    }

    private void Nd() {
        try {
            removeJavascriptInterface("searchBoxJavaBridge_");
            removeJavascriptInterface("accessibility");
            removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
