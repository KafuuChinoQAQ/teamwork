package com.ximalaya.ting.android.host.manager.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.google.gson.Gson;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.c.h;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.c.ab;
import com.ximalaya.ting.android.host.manager.login.e;
import com.ximalaya.ting.android.host.manager.login.f;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.b.g;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.loginservice.LoginRequest;
import com.ximalaya.ting.android.loginservice.LoginService;
import com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.MultiProcessSharedPreferences;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.quicklogin.d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c implements SharedPreferences.OnSharedPreferenceChangeListener {
    private static Object bWM = new Object();
    private static volatile c bWN = new c();
    public static boolean bWO = false;
    public static boolean bWP = false;
    public static String bWQ = null;
    public static String bWR = "fromUri";
    private static boolean bWS = false;
    private volatile boolean bTP;
    private volatile LoginInfoModelNew bWK;
    private List<i> lH = new CopyOnWriteArrayList();
    private MultiProcessSharedPreferences bWL = new MultiProcessSharedPreferences(BaseApplication.getMyApplicationContext(), "loginforesult");

    private c() {
        this.bWL.registerOnSharedPreferenceChangeListener(this);
        j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.this.SG();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SG() {
        String string = m.fr(MainApplication.getMyApplicationContext()).getString("loginforesult");
        if (!TextUtils.isEmpty(string)) {
            this.bWL.edit().putString("loginforesult_new", string).apply();
            m.fr(MainApplication.getMyApplicationContext()).jW("loginforesult");
        }
        LoginInfoModelNew loginInfoModelNewA = null;
        String string2 = this.bWL.getString("loginforesult", "");
        if (!TextUtils.isEmpty(string2)) {
            g gVarJQ = l.jQ(string2);
            if (gVarJQ != null) {
                loginInfoModelNewA = com.ximalaya.ting.android.host.manager.login.c.a(gVarJQ);
                new com.ximalaya.ting.android.opensdk.util.a().a(loginInfoModelNewA, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.host.manager.a.c.3
                    @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                    public void j(Exception exc) {
                    }

                    @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                    /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
                    public void bg(String str) {
                        c.this.bWL.edit().putString("loginforesult_new", str).apply();
                        c.this.bWL.edit().remove("loginforesult").apply();
                    }
                });
                this.bWK = loginInfoModelNewA;
            }
        } else {
            String string3 = this.bWL.getString("loginforesult_new", "");
            if (!TextUtils.isEmpty(string3)) {
                this.bWK = (LoginInfoModelNew) new Gson().fromJson(string3, LoginInfoModelNew.class);
            }
        }
        if (loginInfoModelNewA != null) {
            CrashReport.setUserId(loginInfoModelNewA.getUid() + "");
        } else {
            CrashReport.setUserId(com.ximalaya.ting.android.host.util.a.c.getDeviceToken(MainApplication.getMyApplicationContext()));
        }
        synchronized (bWM) {
            this.bTP = true;
            bWM.notifyAll();
        }
    }

    public static c SH() {
        return bWN;
    }

    public static String getToken() {
        return SH().SL() != null ? SH().SL().getToken() : "";
    }

    public static boolean SI() {
        LoginInfoModelNew loginInfoModelNewSL = SH().SL();
        return (loginInfoModelNewSL == null || TextUtils.isEmpty(loginInfoModelNewSL.getToken())) ? false : true;
    }

    public static void SJ() {
        if (SI()) {
            CommonRequestM.getIsVip(new com.ximalaya.ting.android.opensdk.b.c<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.a.c.4
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Boolean bool) {
                    if (bool == null || c.SH().SL() == null) {
                        return;
                    }
                    c.SH().SL().setVip(bool.booleanValue());
                }
            });
        }
    }

    public static void dd(Context context) {
        H(context, 0);
    }

    public static void H(Context context, int i) {
        a(context, i, null);
    }

    public static void a(Context context, int i, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        com.ximalaya.ting.android.host.manager.login.b.a(bundle2, i);
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        h.QZ().ke(com.ximalaya.ting.android.host.manager.login.b.K(bundle2));
        if (f.XB()) {
            b(context, i, bundle2);
        } else {
            c(context, i, bundle2);
        }
    }

    private static void b(final Context context, final int i, final Bundle bundle) {
        e.log("拉起授权页面");
        bWS = true;
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity instanceof MainActivity) {
            ((MainActivity) topActivity).fW("正在加载....");
        }
        com.ximalaya.ting.android.quicklogin.e.a(new com.ximalaya.ting.android.quicklogin.b() { // from class: com.ximalaya.ting.android.host.manager.a.c.5
            @Override // com.ximalaya.ting.android.quicklogin.b
            public Object SP() {
                e.log("获取==getUiConfig");
                f.a aVar = new f.a() { // from class: com.ximalaya.ting.android.host.manager.a.c.5.1
                    @Override // com.ximalaya.ting.android.host.manager.login.f.a
                    public void SQ() {
                        e.log("获取==getUiConfig=+onReady");
                        com.ximalaya.ting.android.quicklogin.e.vD();
                        c.c(BaseApplication.getMyApplicationContext(), i, bundle);
                    }
                };
                if (i == 1) {
                    return f.a(context, aVar, bundle);
                }
                return f.b(context, aVar, bundle);
            }
        }, new d() { // from class: com.ximalaya.ting.android.host.manager.a.c.6
            @Override // com.ximalaya.ting.android.quicklogin.d
            public void SR() {
                e.log("openSuccess=");
                boolean unused = c.bWS = false;
                Activity topActivity2 = BaseApplication.getTopActivity();
                if (topActivity2 instanceof MainActivity) {
                    ((MainActivity) topActivity2).MG();
                }
                ab.bYh = false;
                new com.ximalaya.ting.android.xmtrace.g.j().J(11509, "logIn").bj("currPage", "logIn").bj("oneKeyLogin", "true").bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, i == 1 ? "fullScreen" : "halfScreen").ath();
            }

            @Override // com.ximalaya.ting.android.quicklogin.d
            public void x(int i2, String str) {
                e.log("openFail=" + i2 + "  " + str);
                boolean unused = c.bWS = false;
                Activity topActivity2 = BaseApplication.getTopActivity();
                if (topActivity2 instanceof MainActivity) {
                    ((MainActivity) topActivity2).MG();
                }
                com.ximalaya.ting.android.quicklogin.e.vD();
                e.log("openFail=" + i2 + "  " + str);
                c.c(context, i, bundle);
            }

            @Override // com.ximalaya.ting.android.quicklogin.d
            public void a(com.ximalaya.ting.android.quicklogin.a aVar) {
                e.log("getRequestParamsSuccess=" + aVar);
                final boolean z = i == 1;
                new com.ximalaya.ting.android.xmtrace.g.j().nl(11513).mO("oneClickLoginResult").bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, z ? "fullScreen" : "halfScreen").bj("oneClickLoginResult", "1000").ath();
                LoginRequest.oneKeyLogin(LoginService.getInstance().getRquestData(), aVar.getRequestParams(), new IDataCallBackUseLogin<LoginInfoModelNew>() { // from class: com.ximalaya.ting.android.host.manager.a.c.6.1
                    @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                    public void onSuccess(LoginInfoModelNew loginInfoModelNew) {
                        e.log("oneKeyLogin=onSuccess" + loginInfoModelNew);
                        f.a(context, loginInfoModelNew, 0, "一键登录页", false);
                        com.ximalaya.ting.android.quicklogin.e.vD();
                        new com.ximalaya.ting.android.xmtrace.g.j().nl(11513).mO("oneClickLoginResult").bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, z ? "fullScreen" : "halfScreen").bj("oneClickLoginResult", "登录成功").ath();
                    }

                    @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                    public void onError(int i2, String str) {
                        e.log("oneKeyLogin=onError" + i2 + "  " + str);
                        com.ximalaya.ting.android.quicklogin.e.vD();
                        if (TextUtils.isEmpty(str)) {
                            str = "登录失败，已自动切换为验证码登录";
                        }
                        com.ximalaya.ting.android.framework.g.g.fz(str);
                        c.c(context, i, bundle);
                        new com.ximalaya.ting.android.xmtrace.g.j().nl(11513).mO("oneClickLoginResult").bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, z ? "fullScreen" : "halfScreen").bj("oneClickLoginResult", i2 + "").ath();
                    }
                });
            }

            @Override // com.ximalaya.ting.android.quicklogin.d
            public void y(int i2, String str) {
                e.log("getRequestParamsFail=" + i2 + "  " + str);
                if (i2 != 1011 && i2 != 1031) {
                    com.ximalaya.ting.android.quicklogin.e.vD();
                    com.ximalaya.ting.android.framework.g.g.fz("登录失败，已自动切换为验证码登录");
                    c.c(context, i, bundle);
                }
                new com.ximalaya.ting.android.xmtrace.g.j().nl(11513).mO("oneClickLoginResult").bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, i == 1 ? "fullScreen" : "halfScreen").bj("oneClickLoginResult", i2 + "").ath();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int i, Bundle bundle) {
        Class clsUa = null;
        if (i == 1) {
            try {
                clsUa = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UG().Ua();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (clsUa != null) {
                Intent intent = new Intent(context, (Class<?>) clsUa);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                } else if (((Activity) context).isFinishing()) {
                    return;
                }
                intent.putExtra("login_by", i);
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                bWO = l.b(context, intent, false);
                return;
            }
            return;
        }
        try {
            clsUa = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UG().Ub();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (clsUa != null) {
            Intent intent2 = new Intent(context, (Class<?>) clsUa);
            if (!(context instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            intent2.putExtra("login_by", i);
            if (bundle != null) {
                intent2.putExtras(bundle);
            }
            bWP = true;
            Activity topActivity = BaseApplication.getTopActivity();
            l.j(context, intent2);
            if (topActivity == null || topActivity.isFinishing()) {
                return;
            }
            topActivity.overridePendingTransition(0, 0);
        }
    }

    public static long getUid() {
        LoginInfoModelNew loginInfoModelNewSL = SH().SL();
        if (loginInfoModelNewSL != null) {
            return loginInfoModelNewSL.getUid();
        }
        return 0L;
    }

    public static void de(Context context) {
        if (context == null) {
            return;
        }
        m mVarFr = m.fr(context);
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(context).alh();
        if (playableModelAlh != null && (playableModelAlh instanceof Track) && ((Track) playableModelAlh).isPaid()) {
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(context);
            aVarES.stop();
            aVarES.alO();
            com.ximalaya.ting.android.routeservice.service.c.b bVar = (com.ximalaya.ting.android.routeservice.service.c.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.b.class);
            if (bVar != null) {
                bVar.JY();
            }
        }
        mVarFr.jW("will_post_dynamic_list");
        mVarFr.jW("sina_access_token");
        try {
            CookieSyncManager.createInstance(context);
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.removeExpiredCookie();
            cookieManager.setAcceptCookie(true);
            cookieManager.removeSessionCookie();
            if (Build.VERSION.SDK_INT >= 21) {
                cookieManager.flush();
            } else {
                CookieSyncManager.getInstance().sync();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        mVarFr.jW("loginforesult");
        mVarFr.jW("loginforesult_new");
        mVarFr.jW("password");
        mVarFr.jW("timeline");
        mVarFr.jW("TINGMAIN_KEY_BINDPHONE_JSON");
        mVarFr.jW("TINGMAIN_KEY_BINDPHONE_JSON_NEW");
        mVarFr.m("category_content_gender", 9);
        if (SI()) {
            CommonRequestM.logoutYouzan();
            CommonRequestM.logout();
        }
        SH().d(null);
    }

    public void SK() {
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(Oauth2AccessToken.KEY_UID, getUid() + "");
        try {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().d(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.l.c>() { // from class: com.ximalaya.ting.android.host.manager.a.c.7
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.l.c cVar) {
                    if (cVar == null) {
                        c.this.SN();
                    } else {
                        c.this.b(cVar);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    c.this.SN();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            SN();
        }
    }

    public void b(com.ximalaya.ting.android.host.model.l.c cVar) {
        SM();
        if (this.bWK != null) {
            a(this.bWK, cVar);
            SN();
        }
    }

    private void a(LoginInfoModelNew loginInfoModelNew, com.ximalaya.ting.android.host.model.l.c cVar) {
        if (!TextUtils.isEmpty(cVar.nickname)) {
            loginInfoModelNew.setNickname(cVar.nickname);
        }
        if (!TextUtils.isEmpty(cVar.mobileLargeLogo)) {
            loginInfoModelNew.setMobileLargeLogo(cVar.mobileLargeLogo);
        }
        if (!TextUtils.isEmpty(cVar.mobileMiddleLogo)) {
            loginInfoModelNew.setMobileMiddleLogo(cVar.mobileMiddleLogo);
        }
        if (!TextUtils.isEmpty(cVar.mobileSmallLogo)) {
            loginInfoModelNew.setMobileSmallLogo(cVar.mobileSmallLogo);
        }
        loginInfoModelNew.setVip(cVar.isVip);
    }

    public synchronized LoginInfoModelNew SL() {
        SM();
        return this.bWK;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void SM() {
        synchronized (bWM) {
            while (!this.bTP) {
                try {
                    bWM.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void d(LoginInfoModelNew loginInfoModelNew) {
        SM();
        if (BaseApplication.getMyApplicationContext() == null) {
            return;
        }
        if (loginInfoModelNew != null && loginInfoModelNew.getUid() > 0) {
            CrashReport.setUserId(loginInfoModelNew.getUid() + "");
        } else {
            CrashReport.setUserId(com.ximalaya.ting.android.host.util.a.c.getDeviceToken(MainApplication.getMyApplicationContext()));
        }
        if (!com.ximalaya.ting.android.framework.g.b.isMainProcess(BaseApplication.getMyApplicationContext())) {
            this.bWK = loginInfoModelNew;
            return;
        }
        if (this.bWK != null && loginInfoModelNew == null) {
            p.getDownloadService().userLogout(this.bWK.getUid(), true);
            if (this.lH != null) {
                LoginInfoModelNew loginInfoModelNew2 = this.bWK;
                this.bWK = null;
                Iterator<i> it = this.lH.iterator();
                while (it.hasNext()) {
                    i next = it.next();
                    if (next != null) {
                        next.a(loginInfoModelNew2);
                    } else {
                        it.remove();
                    }
                }
            }
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).eX(false);
        } else if (this.bWK == null && loginInfoModelNew != null) {
            com.ximalaya.ting.android.xmutil.d.i("login", "login");
            List<i> list = this.lH;
            if (list != null) {
                Iterator<i> it2 = list.iterator();
                this.bWK = loginInfoModelNew;
                while (it2.hasNext()) {
                    i next2 = it2.next();
                    if (next2 != null) {
                        com.ximalaya.ting.android.xmutil.d.i("login", "onLogin");
                        next2.b(loginInfoModelNew);
                    } else {
                        it2.remove();
                    }
                }
            }
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).eX(true);
            p.getDownloadService().userChange(loginInfoModelNew.getUid(), false);
        } else if (this.bWK != null && !this.bWK.equals(loginInfoModelNew)) {
            List<i> list2 = this.lH;
            if (list2 != null) {
                Iterator<i> it3 = list2.iterator();
                LoginInfoModelNew loginInfoModelNew3 = this.bWK;
                this.bWK = loginInfoModelNew;
                while (it3.hasNext()) {
                    i next3 = it3.next();
                    if (next3 != null) {
                        next3.a(loginInfoModelNew3, loginInfoModelNew);
                    } else {
                        it3.remove();
                    }
                }
            }
            p.getDownloadService().userChange(loginInfoModelNew.getUid(), false);
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).eX(true);
        }
        this.bWK = loginInfoModelNew;
        if (loginInfoModelNew != null && !TextUtils.isEmpty(loginInfoModelNew.getToken())) {
            df(BaseApplication.getMyApplicationContext());
        }
        com.ximalaya.ting.android.host.manager.statistic.j.i(BaseApplication.getMyApplicationContext(), loginInfoModelNew != null ? loginInfoModelNew.getUid() : 0L);
        if (loginInfoModelNew != null) {
            b.dc(BaseApplication.getMyApplicationContext());
            SK();
        } else {
            SN();
        }
    }

    public void a(i iVar) {
        if (this.lH == null) {
            this.lH = new CopyOnWriteArrayList();
        }
        if (this.lH.contains(iVar)) {
            return;
        }
        this.lH.add(iVar);
    }

    public void b(i iVar) {
        List<i> list = this.lH;
        if (list != null && list.contains(iVar)) {
            this.lH.remove(iVar);
        }
    }

    public void df(final Context context) {
        new j<Object, Void, Integer>() { // from class: com.ximalaya.ting.android.host.manager.a.c.8
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public Integer doInBackground(Object... objArr) {
                try {
                    CommonRequestM.bindAppForQQ(context);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                com.ximalaya.ting.android.xmpushservice.g.asf().m(context, c.getUid());
                CommonRequestM.getInstanse().getStringRequest(com.ximalaya.ting.android.host.util.b.e.aad().acQ(), new HashMap(), null);
                com.ximalaya.ting.android.routeservice.service.c.a aVar = (com.ximalaya.ting.android.routeservice.service.c.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.a.class);
                if (aVar != null) {
                    aVar.el(true);
                }
                return null;
            }
        }.o(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SN() {
        if (this.bWK != null) {
            com.ximalaya.ting.android.host.util.a.g.a(SH().SL(), new com.ximalaya.ting.android.host.util.a.g.a() { // from class: com.ximalaya.ting.android.host.manager.a.c.9
                @Override // com.ximalaya.ting.android.host.util.a.g.a
                public void hs(String str) {
                    c.this.bWL.edit().putString("loginforesult_new", str).commit();
                }
            });
        } else {
            this.bWL.edit().putString("loginforesult_new", "").commit();
        }
    }

    public static void j(final MainActivity mainActivity) {
        if (com.ximalaya.ting.android.host.e.c.dT(mainActivity)) {
            com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.host.a.h.host_upgrade_and_retry);
            return;
        }
        try {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.g(new com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a() { // from class: com.ximalaya.ting.android.host.manager.a.c.10
                @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
                public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar) {
                    if (com.ximalaya.ting.android.host.manager.bundleframework.a.bZD.bundleName.equals(aVar.bundleName)) {
                        com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a(this);
                        String strAeF = com.ximalaya.ting.android.host.util.b.e.aad().aeF();
                        Bundle bundle = new Bundle();
                        bundle.putString("extra_url", strAeF);
                        mainActivity.a(NativeHybridFragment.class, bundle);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (!com.ximalaya.ting.android.framework.g.b.fk(BaseApplication.getMyApplicationContext())) {
            com.ximalaya.ting.android.xmutil.d.i("cf_test", "main_______更新userinfo");
            return;
        }
        com.ximalaya.ting.android.xmutil.d.i("cf_test", "player_______更新userinfo");
        if ("loginforesult_new".equals(str)) {
            String string = this.bWL.getString(str, "");
            if (!TextUtils.isEmpty(string)) {
                new com.ximalaya.ting.android.opensdk.util.a().a(string, LoginInfoModelNew.class, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a() { // from class: com.ximalaya.ting.android.host.manager.a.c.2
                    @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                    public void j(Exception exc) {
                    }

                    @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                    public void bg(Object obj) {
                        if (obj instanceof LoginInfoModelNew) {
                            c.this.bWK = (LoginInfoModelNew) obj;
                        }
                        com.ximalaya.ting.android.routeservice.service.c.a aVar = (com.ximalaya.ting.android.routeservice.service.c.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.a.class);
                        if (aVar != null) {
                            aVar.el(true);
                        }
                    }
                });
            } else {
                this.bWK = null;
            }
        }
    }

    public static String hr(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(bWQ)) {
            try {
                return Uri.parse(str).buildUpon().appendQueryParameter(bWR, bWQ).build().toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return str;
    }

    public static boolean SO() {
        if (SH().SL() != null) {
            return SH().SL().isVip();
        }
        return false;
    }
}
