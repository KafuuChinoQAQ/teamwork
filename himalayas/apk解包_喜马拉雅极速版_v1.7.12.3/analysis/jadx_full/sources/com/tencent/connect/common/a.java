package com.tencent.connect.common;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.connect.b.c;
import com.tencent.open.d.d;
import com.tencent.open.d.g;
import com.umeng.commonsdk.proguard.e;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    public static String bjv;
    public static String bjw;
    public static String bjx;
    public static boolean bjy;
    protected com.tencent.connect.b.b bjs;
    protected c bju;

    private static /* synthetic */ void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ProGuard", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.tencent.open.TDialog", "", "", "", "void"), 257);
    }

    static {
        ajc$preClinit();
        bjv = null;
        bjw = null;
        bjx = null;
        bjy = false;
    }

    public a(c cVar, com.tencent.connect.b.b bVar) {
        this.bju = cVar;
        this.bjs = bVar;
    }

    public a(com.tencent.connect.b.b bVar) {
        this(null, bVar);
    }

    protected Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("format", "json");
        bundle.putString("status_os", Build.VERSION.RELEASE);
        bundle.putString("status_machine", Build.MODEL);
        bundle.putString("status_version", Build.VERSION.SDK);
        bundle.putString("sdkv", "3.3.0.lite");
        bundle.putString("sdkp", e.al);
        com.tencent.connect.b.b bVar = this.bjs;
        if (bVar != null && bVar.isSessionValid()) {
            bundle.putString("access_token", this.bjs.getAccessToken());
            bundle.putString("oauth_consumer_key", this.bjs.getAppId());
            bundle.putString("openid", this.bjs.getOpenId());
            bundle.putString("appid_for_getting_config", this.bjs.getAppId());
        }
        SharedPreferences sharedPreferences = d.a().getSharedPreferences("pfStore", 0);
        if (bjy) {
            bundle.putString("pf", "desktop_m_qq-" + bjw + Constants.ACCEPT_TIME_SEPARATOR_SERVER + "android" + Constants.ACCEPT_TIME_SEPARATOR_SERVER + bjv + Constants.ACCEPT_TIME_SEPARATOR_SERVER + bjx);
        } else {
            bundle.putString("pf", sharedPreferences.getString("pf", "openmobile_android"));
        }
        return bundle;
    }

    protected String a(String str) {
        Bundle bundleA = a();
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            bundleA.putString("need_version", str);
        }
        sb.append("http://openmobile.qq.com/oauth2.0/m_jump_by_version?");
        sb.append(com.tencent.open.d.a.z(bundleA));
        return sb.toString();
    }

    private Intent d(Activity activity, Intent intent) {
        Intent intent2 = new Intent(activity.getApplicationContext(), (Class<?>) AssistActivity.class);
        intent2.putExtra("is_login", true);
        intent2.putExtra("openSDK_LOG.AssistActivity.ExtraIntent", intent);
        return intent2;
    }

    protected void a(Activity activity, int i, Intent intent, boolean z) {
        Intent intent2 = new Intent(activity.getApplicationContext(), (Class<?>) AssistActivity.class);
        if (z) {
            intent2.putExtra("is_qq_mobile_share", true);
        }
        intent2.putExtra("openSDK_LOG.AssistActivity.ExtraIntent", intent);
        activity.startActivityForResult(intent2, i);
    }

    protected void a(Activity activity, Intent intent, int i) {
        intent.putExtra("key_request_code", i);
        activity.startActivityForResult(d(activity, intent), i);
    }

    protected boolean a(Intent intent) {
        if (intent != null) {
            return g.a(d.a(), intent);
        }
        return false;
    }
}
