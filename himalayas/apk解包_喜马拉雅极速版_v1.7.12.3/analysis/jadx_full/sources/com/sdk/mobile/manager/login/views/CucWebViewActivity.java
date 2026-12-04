package com.sdk.mobile.manager.login.views;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import com.sdk.base.framework.g.a.b;
import com.sdk.base.framework.g.f.a;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.sdk.mobile.manager.login.manager.UiConfig;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes.dex */
public class CucWebViewActivity extends Activity {
    private CucWebView cucWebView;
    private UiConfig uiConfig;

    private void init() {
        setContentView(a.a(this, "layout", "activity_cuc_web_view"));
        this.cucWebView = (CucWebView) findViewById(a.a(this, "id", ConstantCucc.CUC_WEB_VIEW));
        this.cucWebView.setWebViewClient(new WebViewClient());
        this.cucWebView.setWebChromeClient(new WebChromeClient());
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        this.uiConfig = (UiConfig) intent.getSerializableExtra("uiConfig");
        settingStatusBar();
        this.cucWebView.loadUrl(stringExtra);
    }

    private void settingStatusBar() {
        if (this.uiConfig.isAdapterSystemBar()) {
            b.a(this);
        }
        if (this.uiConfig.getNavigationBar() != null && this.uiConfig.getNavigationBar().isSystemBarTransparent() && Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(67108864);
        }
        if (this.uiConfig.getNavigationBar() == null || !this.uiConfig.getNavigationBar().isFullScreen()) {
            return;
        }
        getWindow().setFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        init();
    }
}
