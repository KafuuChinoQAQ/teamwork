package com.cmic.sso.sdk.b.b;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.cmic.sso.sdk.b.a.e;
import com.cmic.sso.sdk.b.a.h;
import com.cmic.sso.sdk.utils.aa;
import com.cmic.sso.sdk.utils.ab;
import com.cmic.sso.sdk.utils.ac;
import com.cmic.sso.sdk.utils.d;
import com.cmic.sso.sdk.utils.g;
import com.cmic.sso.sdk.utils.j;
import com.cmic.sso.sdk.utils.m;
import com.cmic.sso.sdk.utils.n;
import com.cmic.sso.sdk.utils.p;
import com.cmic.sso.sdk.utils.q;
import com.cmic.sso.sdk.utils.s;
import com.cmic.sso.sdk.utils.v;
import com.cmic.sso.sdk.utils.x;
import com.cmic.sso.sdk.utils.z;
import com.ximalaya.ting.android.xmtrace.model.Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f2728b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2729a;

    protected a() {
    }

    protected a(Context context) {
        this.f2729a = context;
    }

    public static a a(Context context) {
        if (f2728b == null) {
            synchronized (a.class) {
                if (f2728b == null) {
                    f2728b = new a(context);
                }
            }
        }
        return f2728b;
    }

    public void a(Context context, Bundle bundle, b bVar) throws Throwable {
        boolean z;
        int i = bundle.getInt("networkType");
        String string = bundle.getString("authtype");
        e eVar = new e();
        e.a aVar = new e.a();
        aVar.e("1.0");
        aVar.f(AuthnHelper.SDK_VERSION);
        aVar.g(bundle.getString("appid"));
        aVar.h(string);
        aVar.i(bundle.getString("smskey", ""));
        aVar.j(bundle.getString("imsi", ""));
        aVar.k(p.a(context).c());
        aVar.d(s.a());
        aVar.c(p.a(this.f2729a).b());
        aVar.l(bundle.getString("operatorType"));
        aVar.m(i + "");
        aVar.n(v.a());
        aVar.o(v.b());
        aVar.p(v.c());
        aVar.q(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        aVar.r(ab.a());
        aVar.s(x.a());
        aVar.t(bundle.getString("apppackage"));
        aVar.u(bundle.getString("appsign"));
        if (!z.b()) {
            aVar.a(aa.a(true));
        }
        if (!z.c()) {
            aVar.b(aa.b(true));
        }
        aVar.t(bundle.getString("apppackage"));
        aVar.u(bundle.getString("appsign"));
        aVar.v(aVar.w(bundle.getString("appkey")));
        eVar.a(bundle.getString(com.cmic.sso.sdk.a.C0101a.f2636a));
        eVar.b(n.a().a(bundle.getString(com.cmic.sso.sdk.a.C0101a.f2636a)));
        eVar.a(aVar);
        bundle.putString("interfacetype", bundle.getString("interfacetype", "") + "getPrePhonescrip;");
        bundle.putString("interfaceVersion", "7.0");
        bundle.putBoolean("isCloseIpv4", z.b());
        bundle.putBoolean("isCloseIpv6", z.c());
        String str = z.g() + "rs/getPrePhonescrip";
        if (i == 3 && string.equals(Event.VALUE_TYPE_SOURCE_MODULE)) {
            ac.a(context);
            g.b("BaseRequest", "使用wifi下取号" + i);
            z = true;
        } else {
            g.b("BaseRequest", "不使用wifi下取号" + i);
            z = false;
        }
        a(str, eVar, z, bundle, bVar);
    }

    public void a(Bundle bundle, b bVar) throws Throwable {
        com.cmic.sso.sdk.b.a.b bVar2 = new com.cmic.sso.sdk.b.a.b();
        bVar2.c("1.0");
        bVar2.j("4.0");
        bVar2.d(AuthnHelper.SDK_VERSION);
        bVar2.e(bundle.getString("appid"));
        bVar2.f(ab.a());
        bVar2.g(x.a());
        bVar2.i(bundle.getString("keyid"));
        bVar2.b(bundle.getString("apppackage"));
        bVar2.a(bundle.getString("appsign"));
        bVar2.h(bVar2.k(bundle.getString("appkey")));
        a("https://onekey1.cmpassport.com:443/unisdk/rs/ckRequest", bVar2, false, bundle, bVar);
    }

    public <T extends h> void a(final String str, T t, boolean z, final Bundle bundle, final b bVar) throws Throwable {
        String string = bundle.getString("traceId");
        g.a("BaseRequest", "request https url : " + str + ">>>>>>> PARAMS : " + t.a().toString());
        if (v.a(this.f2729a) != 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeOut", bundle.getString("timeOut"));
                jSONObject.put("imsiState", bundle.getString("imsiState"));
            } catch (JSONException e) {
                e.printStackTrace();
            }
            new d().a(str, t, z, new d.a() { // from class: com.cmic.sso.sdk.b.b.a.1
                private boolean e = false;

                @Override // com.cmic.sso.sdk.utils.d.a
                public void a(String str2, String str3) {
                    if (this.e) {
                        return;
                    }
                    this.e = true;
                    g.a("BaseRequest", "request success , url : " + str + ">>>>result : " + str2);
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject(str2);
                        if (jSONObject3.has("resultCode")) {
                            jSONObject2.put("resultCode", jSONObject3.get("resultCode"));
                        }
                        if (!j.a(bundle.getString("traceId")) || str.contains("Config")) {
                            bVar.a(jSONObject3.optString("resultCode"), jSONObject3.optString("desc"), jSONObject3);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        a("200021", "数据解析异常", str3);
                    }
                }

                @Override // com.cmic.sso.sdk.utils.d.a
                public void a(String str2, String str3, String str4) {
                    if (this.e) {
                        return;
                    }
                    this.e = true;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("resultCode", str2);
                        jSONObject2.put("desc", str3);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                    g.a("BaseRequest", "request failed , url : " + str + ">>>>>errorMsg : " + jSONObject2.toString());
                    if (bVar != null) {
                        if (!j.a(bundle.getString("traceId")) || str.contains("Config")) {
                            bVar.a(str2, str3, jSONObject2);
                        }
                    }
                }
            }, "POST", string, bundle);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("resultCode", "200022");
            jSONObject2.put("desc", "网络未连接");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        g.a("BaseRequest", "request failed , url : " + str + ">>>>>errorMsg : " + jSONObject2.toString());
        if (bVar != null) {
            bVar.a("200022", "网络未连接", jSONObject2);
        }
    }

    public void a(boolean z, Bundle bundle, b bVar) throws Throwable {
        com.cmic.sso.sdk.b.a.d dVar = new com.cmic.sso.sdk.b.a.d();
        dVar.a("1.0");
        dVar.b("Android");
        dVar.c(bundle.getString("imei"));
        dVar.d(z ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        dVar.e(AuthnHelper.SDK_VERSION);
        dVar.f(bundle.getString("appid"));
        dVar.g(dVar.b());
        a("https://config.cmpassport.com/client/uniConfig", dVar, false, bundle, bVar);
    }

    public void b(Context context, Bundle bundle, b bVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("resultCode", "200046");
            jSONObject.put("desc", "没申请短信验证码登录能力");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        g.a("BaseRequest", "request failed , >>>>> " + jSONObject.toString());
        if (bVar != null) {
            bVar.a("200046", "没申请短信验证码登录能力", jSONObject);
        }
    }

    public void b(Bundle bundle, b bVar) throws Throwable {
        String str;
        String strH;
        com.cmic.sso.sdk.b.a.a aVar = new com.cmic.sso.sdk.b.a.a();
        String strA = ab.a();
        aVar.d("1.0");
        aVar.e(AuthnHelper.SDK_VERSION);
        aVar.f(bundle.getString("appid"));
        aVar.i("null");
        aVar.j(bundle.getString("authtype"));
        aVar.n(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        String string = bundle.getString("imei");
        String string2 = bundle.getString("imsi");
        if (TextUtils.isEmpty(string2)) {
            string2 = "null";
        }
        aVar.o(string2);
        if (TextUtils.isEmpty(string)) {
            string = "null";
        }
        aVar.p(string);
        aVar.g(ab.a());
        aVar.k(bundle.getString("account"));
        aVar.l(bundle.getString("passwd"));
        aVar.m(n.a().a(strA));
        String string3 = bundle.getString("capaids", "");
        if (TextUtils.isEmpty(string3)) {
            string3 = "aa";
        }
        aVar.q(string3);
        bundle.getInt("logintype");
        aVar.c("1");
        aVar.h(x.a());
        aVar.a("2.0");
        aVar.b(q.b("randomnum", ""));
        aVar.r(aVar.a(bundle.getString("appkey"), strA));
        if (bundle.getString("authtype", "").equals("2")) {
            str = z.j() + "rs/authRequest";
            strH = z.j();
        } else {
            str = z.h() + "rs/authRequest";
            strH = z.h();
        }
        com.cmic.sso.sdk.b.c.a.a(z.a(strH));
        String str2 = str;
        bundle.putString("interfacetype", bundle.getString("interfacetype", "") + "authRequest;");
        a(str2, aVar, false, bundle, bVar);
    }

    public void c(Bundle bundle, b bVar) throws Throwable {
        String str;
        String strH;
        com.cmic.sso.sdk.b.a.c cVar = new com.cmic.sso.sdk.b.a.c();
        com.cmic.sso.sdk.b.a.c.a aVar = new com.cmic.sso.sdk.b.a.c.a();
        cVar.f("0.1");
        cVar.i(bundle.getString("phonescrip"));
        cVar.h(bundle.getString("appid"));
        cVar.g(ab.a());
        cVar.c(x.a());
        cVar.d("2".equals(bundle.getString("authtype")) ? "2.0" : "6.0");
        cVar.e(bundle.getString("userCapaid", "50"));
        cVar.a(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        cVar.b(bundle.getString("sourceid"));
        cVar.k(bundle.getString("authenticated_appid"));
        cVar.l(bundle.getString("genTokenByAppid"));
        cVar.j(cVar.m(bundle.getString("appkey")));
        aVar.a(bundle.getString("traceId", ""));
        aVar.b(s.c(this.f2729a));
        aVar.c(v.c());
        aVar.d(v.b());
        aVar.e(v.a());
        aVar.f(bundle.getString("operatorType", ""));
        aVar.g(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        aVar.h(v.a(this.f2729a) + "");
        aVar.i(s.b());
        aVar.j(p.a(this.f2729a).c());
        aVar.k(p.a(this.f2729a).a());
        aVar.l(s.a());
        aVar.m(p.a(this.f2729a).b());
        aVar.n(s.b(this.f2729a));
        aVar.o((bundle.getInt("networkType", 0) == 3 || bundle.getInt("networkType", 0) == 2) ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        aVar.p(aa.a(true));
        aVar.q(aa.b(true));
        aVar.r(z.k() ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : "1");
        aVar.s(bundle.getString("authtype", "").equals("2") ? z.j() : z.h());
        aVar.t(m.a() ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        cVar.a(aVar.a());
        if (bundle.getString("authtype", "").equals("2")) {
            str = z.j() + "api/getAuthToken";
            strH = z.j();
        } else {
            str = z.h() + "api/getAuthToken";
            strH = z.h();
        }
        com.cmic.sso.sdk.b.c.a.a(z.a(strH));
        String str2 = str;
        bundle.putString("interfacetype", bundle.getString("interfacetype", "") + "getAuthToken;");
        bundle.putString("interfaceVersion", "6.0");
        a(str2, cVar, false, bundle, bVar);
    }
}
