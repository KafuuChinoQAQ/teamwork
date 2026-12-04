package com.sdk.mobile.manager.login.ctc;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.sdk.base.api.CallBack;
import com.sdk.base.api.OnCustomViewListener;
import com.sdk.base.framework.bean.OauthResultMode;
import com.sdk.base.framework.d.f;
import com.sdk.mobile.handler.a.e;
import com.sdk.mobile.manager.login.manager.RegisterManager;
import com.sdk.mobile.manager.login.manager.TextViewManager;
import com.sdk.mobile.manager.login.manager.UiConfig;
import com.sdk.mobile.manager.login.manager.ViewManager;
import com.sdk.mobile.manager.login.views.CucWebViewActivity;
import com.sdk.mobile.manager.login.views.Loading;
import com.sdk.mobile.manager.login.views.LoginButton;
import com.sdk.mobile.manager.login.views.Protocol;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.host.model.ad.c;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.a.a.a;
import org.a.b.b.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OauthActivityCtc extends Activity implements View.OnClickListener {
    private static final String TAG;
    private static final a.InterfaceC0333a ajc$tjp_0 = null;
    private static final a.InterfaceC0333a ajc$tjp_1 = null;
    private static Boolean isDebug;
    private TextView appName;
    private TextView authorizeApp;
    private TextView brand;
    private String customProtocol1Id;
    private String customProtocol1Link;
    private String customProtocol2Id;
    private String customProtocol2Link;
    private Map<String, OnCustomViewListener> customViewListeners;
    private com.sdk.base.framework.g.m.a dialogUtils;
    private e handler;
    private CheckBox isAgreeCtc;
    private boolean isCheck;
    private TextView loginBeforeText;
    private LinearLayout navigationBar;
    private TextView navigationBarLine;
    private Button oauthBack;
    private LinearLayout oauthContent;
    private Button oauthLogin;
    private ImageView oauthLogo;
    private EditText oauthMobileEt;
    private TextView oauthTitle;
    private TextView otherLogin;
    private LinearLayout protocolLl;
    private OauthResultMode resultMode;
    private TextView serviceAndPrivacy;
    private String starMessage;
    private UiConfig uiConfig;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            OauthActivityCtc.onClick_aroundBody0((OauthActivityCtc) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
            return null;
        }
    }

    static {
        ajc$preClinit();
        TAG = OauthActivityCtc.class.getSimpleName();
        isDebug = Boolean.valueOf(f.f3030b);
    }

    private static void ajc$preClinit() {
        b bVar = new b("<Unknown>", OauthActivityCtc.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.sdk.mobile.manager.login.ctc.OauthActivityCtc", "android.view.View", "arg0", "", "void"), 0);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", c.TYPE_TOUTIAO_SHOW, "com.sdk.base.framework.g.m.a", "", "", "", "void"), 0);
    }

    private HashMap<String, View> getViews() {
        HashMap<String, View> map = new HashMap<>(20);
        map.put(ConstantCtc.APP_NAME, this.appName);
        map.put(ConstantCtc.BRAND, this.brand);
        map.put(ConstantCtc.OAUTH_MOBILE_ET, this.oauthMobileEt);
        map.put(ConstantCtc.OAUTH_LOGO, this.oauthLogo);
        map.put(ConstantCtc.NAVIGATION_BAR, this.navigationBar);
        map.put(ConstantCtc.OAUTH_BACK, this.oauthBack);
        map.put(ConstantCtc.OAUTH_TITLE, this.oauthTitle);
        map.put(ConstantCtc.NAVIGATION_BAR_LINE, this.navigationBarLine);
        map.put(ConstantCtc.PROTOCOL, this.protocolLl);
        map.put(ConstantCtc.SERVICE_AND_PRIVACY, this.serviceAndPrivacy);
        map.put(ConstantCtc.OAUTH_LOGIN, this.oauthLogin);
        map.put(ConstantCtc.OTHER_LOGIN, this.otherLogin);
        map.put(ConstantCtc.LOGIN_BEFORE_TEXT, this.loginBeforeText);
        map.put(ConstantCtc.AUTHORIZE_APP, this.authorizeApp);
        map.put(ConstantCtc.IS_AGREE, this.isAgreeCtc);
        return map;
    }

    private void init() {
        Intent intent = getIntent();
        this.uiConfig = (UiConfig) intent.getSerializableExtra("uiConfig");
        this.resultMode = (OauthResultMode) intent.getSerializableExtra("resultMode");
        settingStatusBar();
    }

    @SuppressLint({"SetTextI18n"})
    private void initListener() {
        final int protocolUnCheckRes;
        this.oauthBack.setOnClickListener(this);
        this.oauthLogin.setOnClickListener(this);
        this.serviceAndPrivacy.setOnClickListener(this);
        this.otherLogin.setOnClickListener(this);
        Iterator<String> it = this.customViewListeners.keySet().iterator();
        while (it.hasNext()) {
            View viewFindViewById = findViewById(com.sdk.base.framework.g.f.a.a(this, "id", it.next()));
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.handler = new e(this);
        String strD = com.sdk.base.framework.g.a.a.d(this);
        this.authorizeApp.setText("并授权" + strD + "获得本机号码");
        this.appName.setText(strD);
        if (this.uiConfig.isShowProtocolBox()) {
            final int protocolCheckRes = 0;
            this.isAgreeCtc.setVisibility(0);
            LoginButton loginButton = this.uiConfig.getLoginButton();
            if (loginButton != null) {
                protocolCheckRes = loginButton.getProtocolCheckRes();
                protocolUnCheckRes = loginButton.getProtocolUnCheckRes();
            } else {
                protocolUnCheckRes = 0;
            }
            this.oauthLogin.setBackgroundResource(selectResource(this.isCheck, protocolCheckRes, protocolUnCheckRes));
            this.isAgreeCtc.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.sdk.mobile.manager.login.ctc.OauthActivityCtc.1
                private static final a.InterfaceC0333a ajc$tjp_0 = null;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    b bVar = new b("<Unknown>", AnonymousClass1.class);
                    ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.sdk.mobile.manager.login.ctc.OauthActivityCtc$1", "android.widget.CompoundButton:boolean", "arg0:arg1", "", "void"), 0);
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    PluginAgent.aspectOf().onCheckedChanged(b.a(ajc$tjp_0, this, this, compoundButton, org.a.b.a.b.gJ(z)));
                    Log.e(OauthActivityCtc.TAG, "onCheckedChanged: " + z);
                    OauthActivityCtc.this.oauthLogin.setBackgroundResource(OauthActivityCtc.this.selectResource(z, protocolCheckRes, protocolUnCheckRes));
                }
            });
        }
    }

    private void initView() {
        TextView textView;
        TextView textView2;
        setContentView(com.sdk.base.framework.g.f.a.a(this, "layout", "activity_oauth_ctc"));
        this.oauthBack = (Button) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.OAUTH_BACK));
        this.isAgreeCtc = (CheckBox) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.IS_AGREE));
        this.oauthTitle = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.OAUTH_TITLE));
        this.oauthMobileEt = (EditText) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.OAUTH_MOBILE_ET));
        this.oauthLogin = (Button) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.OAUTH_LOGIN));
        this.serviceAndPrivacy = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.SERVICE_AND_PRIVACY));
        this.authorizeApp = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.AUTHORIZE_APP));
        this.brand = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.BRAND));
        this.appName = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.APP_NAME));
        this.navigationBarLine = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.NAVIGATION_BAR_LINE));
        this.oauthLogo = (ImageView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.OAUTH_LOGO));
        this.navigationBar = (LinearLayout) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.NAVIGATION_BAR));
        this.protocolLl = (LinearLayout) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.PROTOCOL));
        this.oauthContent = (LinearLayout) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.OAUTH_CONTENT_CTC));
        this.otherLogin = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.OTHER_LOGIN));
        this.loginBeforeText = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", ConstantCtc.LOGIN_BEFORE_TEXT));
        HashMap<String, View> views = getViews();
        UiConfig uiConfig = this.uiConfig;
        if (uiConfig != null) {
            List<ViewManager> viewManagers = uiConfig.getViewManagers();
            if (viewManagers != null) {
                for (ViewManager viewManager : viewManagers) {
                    if (viewManager instanceof TextViewManager) {
                        new com.sdk.mobile.handler.b.a(this, views, (TextViewManager) viewManager).a();
                    } else {
                        new com.sdk.mobile.handler.b.b(this, views, viewManager).a();
                    }
                }
            }
            this.starMessage = this.uiConfig.getStarMessage();
            try {
                this.oauthMobileEt.setText(new JSONObject((String) this.resultMode.getObject()).optString("fakeMobile"));
            } catch (Exception unused) {
                com.sdk.base.framework.b.a.c.b(TAG, "获取脱敏手机号失败！（解密失败）", isDebug);
            }
        }
        this.customViewListeners = RegisterManager.getInstance().getCustomViewListeners();
        Protocol protocol = this.uiConfig.getProtocol();
        if (protocol != null) {
            this.isCheck = protocol.isCheck();
            this.customProtocol1Id = protocol.getCustomProtocol1_id();
            this.customProtocol1Link = protocol.getCustomProtocol1_Link();
            if (com.sdk.base.framework.b.a.c.b(this.customProtocol1Id).booleanValue() && (textView2 = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", this.customProtocol1Id))) != null) {
                views.put(this.customProtocol1Id, textView2);
                textView2.setOnClickListener(this);
            }
            this.customProtocol2Id = protocol.getCustomProtocol2_id();
            this.customProtocol2Link = protocol.getCustomProtocol2_Link();
            if (com.sdk.base.framework.b.a.c.b(this.customProtocol2Id).booleanValue() && (textView = (TextView) findViewById(com.sdk.base.framework.g.f.a.a(this, "id", this.customProtocol2Id))) != null) {
                views.put(this.customProtocol2Id, textView);
                textView.setOnClickListener(this);
            }
        }
        new com.sdk.mobile.handler.f(this.uiConfig, views).a();
        int background = this.uiConfig.getBackground();
        if (background != 0) {
            this.oauthContent.setBackgroundResource(background);
        }
        this.dialogUtils = new com.sdk.base.framework.g.m.a(this, this.starMessage);
        Loading loading = this.uiConfig.getLoading();
        if (loading != null) {
            this.dialogUtils.a(loading.getWidth(), loading.getHeight());
            this.dialogUtils.b(loading.getTextColor());
            this.dialogUtils.a(loading.getTextSize());
            this.dialogUtils.a(loading.isShow());
            this.dialogUtils.c(loading.getBackgroundResource());
        }
    }

    private boolean isActive() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected();
    }

    private void loadProtocol(String str) {
        if (com.sdk.base.framework.b.a.c.a(str).booleanValue()) {
            return;
        }
        if (!isActive()) {
            Toast.makeText(this, "请检查网络！", 0).show();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) CucWebViewActivity.class);
        intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
        intent.putExtra("uiConfig", this.uiConfig);
        startActivity(intent);
    }

    static final void onClick_aroundBody0(OauthActivityCtc oauthActivityCtc, View view, a aVar) {
        OnCustomViewListener otherLoginListener;
        int id = view.getId();
        for (String str : oauthActivityCtc.customViewListeners.keySet()) {
            if (com.sdk.base.framework.g.f.a.a(oauthActivityCtc, "id", str) == id) {
                oauthActivityCtc.customViewListeners.get(str).onClick(view, oauthActivityCtc.handler);
                return;
            }
        }
        if (id == com.sdk.base.framework.g.f.a.a(oauthActivityCtc, "id", ConstantCtc.OAUTH_BACK)) {
            oauthActivityCtc.resultMode.setCode(1);
            oauthActivityCtc.resultMode.setMsg("用户取消登录");
            oauthActivityCtc.resultMode.setStatus(101007);
            UiOauthManagerCtc.getInstance(oauthActivityCtc).setOauthResult(oauthActivityCtc.resultMode, oauthActivityCtc);
            oauthActivityCtc.finish();
            return;
        }
        if (id == com.sdk.base.framework.g.f.a.a(oauthActivityCtc, "id", ConstantCtc.SERVICE_AND_PRIVACY)) {
            if (oauthActivityCtc.isActive()) {
                oauthActivityCtc.loadProtocol("https://e.189.cn/sdk/agreement/detail.do?hidetop=true");
                return;
            } else {
                Toast.makeText(oauthActivityCtc, "请检查网络！", 0).show();
                return;
            }
        }
        if (id == com.sdk.base.framework.g.f.a.a(oauthActivityCtc, "id", ConstantCtc.OAUTH_LOGIN)) {
            if (oauthActivityCtc.isAgreeCtc.isChecked() || !oauthActivityCtc.uiConfig.isShowProtocolBox()) {
                oauthActivityCtc.login();
                return;
            } else {
                Toast.makeText(oauthActivityCtc, "请先勾选协议！", 0).show();
                return;
            }
        }
        if (com.sdk.base.framework.b.a.c.b(oauthActivityCtc.customProtocol1Id).booleanValue() && id == com.sdk.base.framework.g.f.a.a(oauthActivityCtc, "id", oauthActivityCtc.customProtocol1Id)) {
            oauthActivityCtc.loadProtocol(oauthActivityCtc.customProtocol1Link);
            return;
        }
        if (com.sdk.base.framework.b.a.c.b(oauthActivityCtc.customProtocol2Id).booleanValue() && id == com.sdk.base.framework.g.f.a.a(oauthActivityCtc, "id", oauthActivityCtc.customProtocol2Id)) {
            oauthActivityCtc.loadProtocol(oauthActivityCtc.customProtocol2Link);
        } else {
            if (id != com.sdk.base.framework.g.f.a.a(oauthActivityCtc, "id", ConstantCtc.OTHER_LOGIN) || (otherLoginListener = UiOauthManagerCtc.getInstance(oauthActivityCtc).getOtherLoginListener()) == null) {
                return;
            }
            otherLoginListener.onClick(view, oauthActivityCtc.handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int selectResource(boolean z, int i, int i2) {
        String str;
        String str2;
        if (z) {
            if (i != 0) {
                return i;
            }
            str = "drawable";
            str2 = "selector_button_ctc";
        } else {
            if (i2 != 0) {
                return i2;
            }
            str = "drawable";
            str2 = "login_bg_gray";
        }
        return com.sdk.base.framework.g.f.a.a(this, str, str2);
    }

    private void settingStatusBar() {
        if (this.uiConfig.isAdapterSystemBar()) {
            com.sdk.base.framework.g.a.b.a(this);
        }
        if (this.uiConfig.getNavigationBar() != null && this.uiConfig.getNavigationBar().isSystemBarTransparent() && Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(67108864);
        }
        if (this.uiConfig.getNavigationBar() == null || !this.uiConfig.getNavigationBar().isFullScreen()) {
            return;
        }
        getWindow().setFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
    }

    public void disMiss() {
        this.dialogUtils.dismiss();
    }

    public String getMobile() {
        return this.oauthMobileEt.getText().toString();
    }

    public void login() {
        if (this.uiConfig.isShowLoading()) {
            com.sdk.base.framework.g.m.a aVar = this.dialogUtils;
            a aVarA = b.a(ajc$tjp_1, this, aVar);
            try {
                aVar.show();
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            } catch (Throwable th) {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
                throw th;
            }
        }
        if (!com.sdk.base.framework.g.l.a.a((String) this.resultMode.getObject())) {
            UiOauthManagerCtc.getInstance(this).setOauthResult(this.resultMode, this, true);
        } else {
            com.sdk.base.framework.b.a.c.a(TAG, "电信授权码置换时已过期,开始自动重新获取。", isDebug);
            new com.sdk.mobile.handler.a.a(this, 10, new CallBack<Object>() { // from class: com.sdk.mobile.manager.login.ctc.OauthActivityCtc.2
                @Override // com.sdk.base.api.CallBack
                public void onFailed(int i, int i2, String str, String str2) {
                    UiOauthManagerCtc.getInstance(OauthActivityCtc.this).setOauthResult(new OauthResultMode(i, str, i2), OauthActivityCtc.this, true);
                }

                @Override // com.sdk.base.api.CallBack
                public void onSuccess(int i, String str, int i2, Object obj, String str2) {
                    UiOauthManagerCtc.getInstance(OauthActivityCtc.this).setOauthResult(new OauthResultMode(i, str, i2, obj, str2), OauthActivityCtc.this, true);
                }
            }).a(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        a aVarA = b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        init();
        super.onCreate(bundle);
        initView();
        initListener();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        com.sdk.base.framework.b.a.a.a(this);
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            OnCustomViewListener onCustomViewListener = RegisterManager.getInstance().getCustomViewListeners().get(ConstantCtc.OAUTH_BACK);
            if (onCustomViewListener != null) {
                onCustomViewListener.onClick(null, this.handler);
                return true;
            }
            this.resultMode.setCode(1);
            this.resultMode.setMsg("用户取消登录");
            this.resultMode.setStatus(101007);
            UiOauthManagerCtc.getInstance(this).setOauthResult(this.resultMode, this);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
