package com.cmic.sso.sdk.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.cmic.sso.sdk.auth.AuthnHelper;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a<String, String> f2750a = new a<>();

    private static class a<K, V> extends HashMap<K, V> {
        private a() {
        }

        public V a(Object obj, V v) {
            return (!containsKey(obj) || get(obj) == null) ? v : get(obj);
        }
    }

    public static void a() {
        String strValueOf = String.valueOf(0);
        f2750a.put("authPageIn", strValueOf);
        f2750a.put("authPageOut", strValueOf);
        f2750a.put("SMSIn", strValueOf);
        f2750a.put("SMSOut", strValueOf);
        f2750a.put("auth2SMS", strValueOf);
        f2750a.put("SMSClick", strValueOf);
        f2750a.put("authPageReturn", strValueOf);
        f2750a.put("authClickFailed", strValueOf);
        f2750a.put("authClickSuccess", strValueOf);
        f2750a.put("timeOnAuthPage", strValueOf);
        f2750a.put("getSMSCodeFailed", strValueOf);
        f2750a.put("getSMSCodeSuccess", strValueOf);
        f2750a.put("SMSVerifyFailed", strValueOf);
        f2750a.put("SMSVerifySuccess", strValueOf);
        f2750a.put("timeOnSMSPage", strValueOf);
        f2750a.put("authPrivacyState", strValueOf);
        f2750a.put("SMSPageReturn", strValueOf);
        f2750a.put("SMSPageOut", strValueOf);
    }

    public static void a(Context context, Bundle bundle) {
        String str;
        try {
            if (z.n()) {
                return;
            }
            com.cmic.sso.sdk.b.a.g gVar = new com.cmic.sso.sdk.b.a.g();
            String strValueOf = String.valueOf(0);
            gVar.o(!f2750a.a("authPageIn", strValueOf).equals(strValueOf) ? f2750a.get("authPageIn") : null);
            gVar.p(!f2750a.a("authPageOut", strValueOf).equals(strValueOf) ? f2750a.get("authPageOut") : null);
            gVar.m(!f2750a.a("SMSIn", strValueOf).equals(strValueOf) ? f2750a.get("SMSIn") : null);
            gVar.n(!f2750a.a("auth2SMS", strValueOf).equals(strValueOf) ? f2750a.get("auth2SMS") : null);
            gVar.l(!f2750a.a("authPageReturn", strValueOf).equals(strValueOf) ? f2750a.get("authPageReturn") : null);
            gVar.e(!f2750a.a("authClickSuccess", strValueOf).equals(strValueOf) ? f2750a.get("authClickSuccess") : null);
            gVar.d(!f2750a.a("authClickFailed", strValueOf).equals(strValueOf) ? f2750a.get("authClickFailed") : null);
            gVar.f(!f2750a.a("timeOnAuthPage", strValueOf).equals(strValueOf) ? f2750a.get("timeOnAuthPage") : null);
            gVar.h(!f2750a.a("getSMSCodeSuccess", strValueOf).equals(strValueOf) ? f2750a.get("getSMSCodeSuccess") : null);
            gVar.g(!f2750a.a("getSMSCodeFailed", strValueOf).equals(strValueOf) ? f2750a.get("getSMSCodeFailed") : null);
            gVar.j(!f2750a.a("SMSVerifySuccess", strValueOf).equals(strValueOf) ? f2750a.get("SMSVerifySuccess") : null);
            gVar.i(!f2750a.a("SMSVerifyFailed", strValueOf).equals(strValueOf) ? f2750a.get("SMSVerifyFailed") : null);
            gVar.k(!f2750a.a("timeOnSMSPage", strValueOf).equals(strValueOf) ? f2750a.get("timeOnSMSPage") : null);
            gVar.c(f2750a.a("authPrivacyState", strValueOf));
            gVar.b(!f2750a.a("SMSPageReturn", strValueOf).equals(strValueOf) ? f2750a.get("SMSPageReturn") : null);
            gVar.a(!f2750a.a("SMSPageOut", strValueOf).equals(strValueOf) ? f2750a.get("SMSPageOut") : null);
            JSONObject jSONObjectA = gVar.a();
            com.cmic.sso.sdk.c.a aVar = new com.cmic.sso.sdk.c.a();
            if (bundle != null) {
                aVar.K(bundle.getString("appid", ""));
            }
            aVar.F(bundle.getString("traceId"));
            aVar.K(bundle.getString("appid"));
            aVar.w(k.c(context));
            aVar.x(k.d(context));
            aVar.L(AuthnHelper.SDK_VERSION);
            aVar.u("android");
            aVar.v(com.cmic.sso.sdk.a.f2635a + "");
            String strA = f2750a.a("authPageInTime", "");
            if (TextUtils.isEmpty(strA)) {
                strA = f2750a.a("SMSInTime", "");
            }
            aVar.G(strA);
            String strA2 = f2750a.a("authPageOutTime", "");
            if (TextUtils.isEmpty(strA2)) {
                strA2 = f2750a.a("SMSOutTime", "");
            }
            aVar.I(strA2);
            aVar.J("eventTracking5");
            aVar.B(bundle.getString("operatorType", ""));
            if (bundle.getInt("startnetworkType", 0) == 0) {
                str = v.a(context) + "";
            } else {
                str = bundle.getInt("startnetworkType", 0) + "";
            }
            aVar.M(str);
            aVar.a(bundle.getBoolean("hsaReadPhoneStatePermission", false) ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            aVar.H(bundle.getString("networkClass"));
            aVar.q(v.a());
            aVar.C(v.b());
            aVar.D(v.c());
            aVar.z(s.a(context));
            aVar.y(s.b(context));
            aVar.o(aa.a(false));
            aVar.p(aa.b(false));
            aVar.n(p.a(context).c());
            aVar.A(bundle.getString("simCardNum"));
            aVar.m(p.a(context).a());
            aVar.l(p.a(context).c());
            aVar.i(s.a());
            aVar.j(p.a(context).b());
            aVar.h(s.b());
            if (Integer.parseInt(bundle.getString("simCardNum", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) <= 1) {
                aVar.k(null);
            } else {
                aVar.k(s.c());
            }
            aVar.a(jSONObjectA);
            aVar.d(m.a() ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            aVar.c(bundle.getString("imsiState", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT));
            aVar.t((System.currentTimeMillis() - bundle.getLong("methodTimes", 0L)) + "");
            g.a("EventUtils", "埋点日志上报" + aVar.a());
            new com.cmic.sso.sdk.c.b().a(context, aVar.a(), bundle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(String str) {
        try {
            String str2 = f2750a.get(str);
            f2750a.put(str, String.valueOf((TextUtils.isEmpty(str2) ? 0 : Integer.valueOf(str2).intValue()) + 1));
            f2750a.put(str + "Time", x.a());
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    public static void a(String str, String str2) {
        f2750a.put(str, str2);
    }
}
