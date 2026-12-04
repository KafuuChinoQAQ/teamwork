package com.cmic.sso.sdk.c;

import android.content.Context;
import android.os.Bundle;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.cmic.sso.sdk.b.a.f;
import com.cmic.sso.sdk.b.a.h;
import com.cmic.sso.sdk.utils.aa;
import com.cmic.sso.sdk.utils.ab;
import com.cmic.sso.sdk.utils.d;
import com.cmic.sso.sdk.utils.g;
import com.cmic.sso.sdk.utils.k;
import com.cmic.sso.sdk.utils.m;
import com.cmic.sso.sdk.utils.p;
import com.cmic.sso.sdk.utils.q;
import com.cmic.sso.sdk.utils.s;
import com.cmic.sso.sdk.utils.v;
import com.cmic.sso.sdk.utils.w;
import com.cmic.sso.sdk.utils.x;
import com.cmic.sso.sdk.utils.z;
import com.coloros.mcssdk.mode.Message;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bundle f2736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2737b;

    private void a(Context context, JSONArray jSONArray, com.cmic.sso.sdk.b.b.b bVar) throws Throwable {
        f fVar = new f();
        f.a aVar = new f.a();
        f.b bVar2 = new f.b();
        bVar2.d(ab.a());
        bVar2.e(x.a());
        bVar2.b(this.f2736a.getString("appid", ""));
        bVar2.a("2.0");
        bVar2.c(bVar2.f());
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        aVar.a(jSONArray);
        fVar.a(aVar);
        fVar.a(bVar2);
        String strI = z.i();
        com.cmic.sso.sdk.b.c.a.a(z.a(z.i()));
        a(strI, fVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, JSONObject jSONObject) throws Throwable {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        a(context, jSONArray, new com.cmic.sso.sdk.b.b.b() { // from class: com.cmic.sso.sdk.c.b.2
            @Override // com.cmic.sso.sdk.b.b.b
            public void a(String str, String str2, JSONObject jSONObject2) {
            }
        });
    }

    private <T extends h> void a(final String str, T t, final com.cmic.sso.sdk.b.b.b bVar) throws Throwable {
        if (z.p() == 0 || z.o() == 0 || System.currentTimeMillis() > q.b("logCloseTime", 0L) + ((long) z.p())) {
            g.a("SendLog", "request https url : " + z.i() + ">>>>>>> PARAMS : " + t.a().toString());
            new d().a(str, t, false, new d.a() { // from class: com.cmic.sso.sdk.c.b.3
                @Override // com.cmic.sso.sdk.utils.d.a
                public void a(String str2, String str3) {
                    g.a("SendLog", "request success , url : " + str + ">>>>result : " + str2);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        bVar.a(jSONObject.optString("resultCode"), jSONObject.optString("desc"), jSONObject);
                    } catch (Exception e) {
                        e.printStackTrace();
                        a("200021", "数据解析异常", str3);
                    }
                }

                @Override // com.cmic.sso.sdk.utils.d.a
                public void a(String str2, String str3, String str4) {
                    if (z.p() != 0 && z.o() != 0) {
                        int iB = q.b("logFailTimes", 0) + 1;
                        if (iB >= z.o()) {
                            q.a("logFailTimes", 0);
                            q.a("logCloseTime", System.currentTimeMillis());
                        } else {
                            q.a("logFailTimes", iB);
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("resultCode", str2);
                        jSONObject.put("desc", str3);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    g.a("SendLog", "request failed , url : " + str + ">>>>>errorMsg : " + jSONObject.toString());
                    com.cmic.sso.sdk.b.b.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.a(str2, str3, jSONObject);
                    }
                }
            }, "POST", "", this.f2736a);
        }
    }

    public void a(Context context, String str, Bundle bundle, Throwable th) {
        this.f2737b = context;
        try {
            a aVar = new a();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("resultCode", str);
            JSONArray jSONArray = null;
            jSONObject.put("PGWResultCode", bundle.getString("PGWResultCode", null));
            JSONObject jSONObject2 = new JSONObject();
            aVar.M(v.a(this.f2737b) + "");
            jSONObject2.put("timeOut", bundle.getString("timeOut"));
            jSONObject2.put("imsiState", bundle.getString("imsiState"));
            aVar.E((!bundle.getBoolean("isCacheScrip", false) || "sms".equals(bundle.getString("loginMethod", ""))) ? "sms".equals(bundle.getString("loginMethod")) ? "sms" : "pgw" : "scrip");
            aVar.J(("loginAuth".equals(bundle.getString("loginMethod")) || "sms".equals(bundle.getString("loginMethod"))) ? "loginAuth" : "mobileAuth".equals(bundle.getString("loginMethod")) ? "mobileAuth" : "preGetMobile");
            aVar.F(bundle.getString("traceId"));
            aVar.K(bundle.getString("appid"));
            aVar.w(k.c(this.f2737b));
            aVar.x(k.d(this.f2737b));
            aVar.L(AuthnHelper.SDK_VERSION);
            aVar.u("android");
            aVar.v(com.cmic.sso.sdk.a.f2635a + "");
            aVar.G(bundle.getString("starttime"));
            long jCurrentTimeMillis = System.currentTimeMillis();
            aVar.I(x.a(jCurrentTimeMillis));
            aVar.t((jCurrentTimeMillis - bundle.getLong("starttimemills")) + "");
            aVar.r(bundle.getString("interfacetype", ""));
            bundle.putString("interfacetype", "");
            aVar.f(bundle.getString("interfacecode", ""));
            bundle.putString("interfacecode", "");
            aVar.g(bundle.getString("interfaceelasped", ""));
            bundle.putString("interfaceelasped", "");
            aVar.B(bundle.getString("operatorType", ""));
            aVar.a(bundle.getBoolean("hsaReadPhoneStatePermission", false) ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            aVar.M(bundle.getInt("startnetworkType", 0) == 0 ? v.a(this.f2737b) + "" : bundle.getInt("startnetworkType", 0) + "");
            aVar.H(bundle.getString("networkClass"));
            aVar.q(v.a());
            aVar.C(v.b());
            aVar.D(v.c());
            aVar.z(s.a(this.f2737b));
            aVar.y(s.b(this.f2737b));
            aVar.o(aa.a(false));
            aVar.p(aa.b(false));
            aVar.n(p.a(this.f2737b).c());
            aVar.A(bundle.getString("simCardNum"));
            aVar.m(p.a(this.f2737b).a());
            aVar.l(p.a(this.f2737b).c());
            aVar.i(s.a());
            aVar.j(p.a(this.f2737b).b());
            aVar.h(s.b());
            if (Integer.parseInt(bundle.getString("simCardNum", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) <= 1) {
                aVar.k(null);
            } else {
                aVar.k(s.c());
            }
            aVar.e(str);
            aVar.d(m.a() ? "1" : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            aVar.c(bundle.getString("imsiState", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT));
            aVar.b(bundle.getString("transCode", null));
            aVar.t((System.currentTimeMillis() - bundle.getLong("methodTimes", 0L)) + "");
            if (th != null) {
                jSONArray = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                StringBuffer stringBuffer = new StringBuffer();
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    stringBuffer.append("\n");
                    stringBuffer.append(stackTraceElement.toString());
                }
                jSONObject3.put(Message.MESSAGE, th.toString());
                jSONObject3.put("stack", stringBuffer.toString());
                jSONArray.put(jSONObject3);
            }
            if (a.f2734a.size() > 0) {
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
                for (Throwable th2 : a.f2734a) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    JSONObject jSONObject4 = new JSONObject();
                    for (StackTraceElement stackTraceElement2 : th2.getStackTrace()) {
                        stringBuffer2.append("\n");
                        stringBuffer2.append(stackTraceElement2.toString());
                    }
                    jSONObject4.put(Message.MESSAGE, th2.toString());
                    jSONObject4.put("stack", stringBuffer2.toString());
                    jSONArray.put(jSONObject4);
                }
                a.f2734a.clear();
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                aVar.a(jSONArray);
            }
            g.a("SendLog", "登录日志" + aVar.a());
            a(this.f2737b, aVar.a(), bundle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(final Context context, final JSONObject jSONObject, Bundle bundle) {
        this.f2736a = bundle;
        this.f2737b = context;
        w.a(new w.a() { // from class: com.cmic.sso.sdk.c.b.1
            @Override // com.cmic.sso.sdk.utils.w.a
            protected void a() throws Throwable {
                b.this.a(context, jSONObject);
            }
        });
    }
}
