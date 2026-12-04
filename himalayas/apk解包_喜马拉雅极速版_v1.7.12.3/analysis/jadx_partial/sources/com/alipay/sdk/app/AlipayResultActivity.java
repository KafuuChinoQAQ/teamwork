package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AlipayResultActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap<String, a> f1124a = new ConcurrentHashMap<>();

    public interface a {
        void a(int i, String str, String str2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.alipay.sdk.app.a.a.a("biz", "BSPReturned", "");
        Intent intent = getIntent();
        try {
            String stringExtra = intent.getStringExtra(com.umeng.analytics.pro.b.at);
            Bundle bundleExtra = intent.getBundleExtra("result");
            String stringExtra2 = intent.getStringExtra("scene");
            com.alipay.sdk.app.a.a.a("biz", "BSPSession", stringExtra);
            if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                a(stringExtra, bundleExtra);
                return;
            }
            if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                    JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                    stringExtra = jSONObject.getString(com.umeng.analytics.pro.b.at);
                    com.alipay.sdk.app.a.a.a("biz", "BSPUriSession", stringExtra);
                    Bundle bundle2 = new Bundle();
                    try {
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            bundle2.putString(next, jSONObject2.getString(next));
                        }
                        bundleExtra = bundle2;
                    } catch (Throwable th) {
                        bundleExtra = bundle2;
                        th = th;
                        com.alipay.sdk.app.a.a.a("biz", "BSPResEx", th);
                        com.alipay.sdk.app.a.a.a("biz", "ParseSchemeQueryError", th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                com.alipay.sdk.app.a.a.b(this, "");
                finish();
            } else {
                try {
                    a(stringExtra, bundleExtra);
                } finally {
                    com.alipay.sdk.app.a.a.b(this, "");
                    finish();
                }
            }
        } catch (Throwable th3) {
            com.alipay.sdk.app.a.a.a("biz", "BSPSerError", th3);
            com.alipay.sdk.app.a.a.a("biz", "ParseBundleSerializableError", th3);
            finish();
        }
    }

    private void a(String str, Bundle bundle) {
        a aVarRemove = f1124a.remove(str);
        if (aVarRemove == null) {
            finish();
            return;
        }
        try {
            aVarRemove.a(bundle.getInt("endCode"), bundle.getString("memo"), bundle.getString("result"));
        } finally {
            finish();
        }
    }
}
