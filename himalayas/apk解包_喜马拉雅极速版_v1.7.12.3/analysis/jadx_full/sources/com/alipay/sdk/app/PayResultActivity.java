package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class PayResultActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, Object> f1128b = new HashMap<>();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static volatile String f1129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static volatile String f1130b;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!TextUtils.isEmpty(intent.getStringExtra("orderSuffix"))) {
            a.f1129a = intent.getStringExtra("phonecashier.pay.hash");
            a(this, a.f1129a, intent.getStringExtra("orderSuffix"), intent.getStringExtra("externalPkgName"));
            a(this, 300);
            return;
        }
        String stringExtra = intent.getStringExtra("phonecashier.pay.result");
        int intExtra = intent.getIntExtra("phonecashier.pay.resultOrderHash", 0);
        if (intExtra == 0 || !TextUtils.equals(a.f1129a, String.valueOf(intExtra))) {
            com.alipay.sdk.app.a.a.a("biz", "SchemePayWrongHashEx", "Expected " + a.f1129a + ", got " + intExtra);
            a(a.f1129a);
            a(this, 300);
            return;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            a(stringExtra, a.f1129a);
        } else {
            a(a.f1129a);
        }
        a.f1129a = "";
        a(this, 300);
    }

    private static void a(Activity activity, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        Intent intent = new Intent();
        try {
            intent.setPackage("hk.alipay.wallet");
            intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            com.alipay.sdk.i.d.b("msp", "PayTask:payReuslt: UnsupportedEncodingException:" + e);
        }
        if (activity != null) {
            activity.startActivity(intent);
        }
    }

    private static void a(String str) {
        a.f1130b = k.c();
        a(f1128b, str);
    }

    private static void a(String str, String str2) {
        a.f1130b = str;
        a(f1128b, str2);
    }

    private static void a(Activity activity, int i) {
        new Handler().postDelayed(new g(activity), i);
    }

    private static boolean a(HashMap<String, Object> map, String str) {
        Object obj;
        if (map == null || str == null || (obj = map.get(str)) == null) {
            return false;
        }
        synchronized (obj) {
            obj.notifyAll();
        }
        return true;
    }
}
