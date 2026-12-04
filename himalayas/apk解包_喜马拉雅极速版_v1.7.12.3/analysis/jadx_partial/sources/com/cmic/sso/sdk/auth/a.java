package com.cmic.sso.sdk.auth;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.cmic.sso.sdk.utils.ab;
import com.cmic.sso.sdk.utils.g;
import com.cmic.sso.sdk.utils.i;
import com.cmic.sso.sdk.utils.m;
import com.cmic.sso.sdk.utils.p;
import com.cmic.sso.sdk.utils.q;
import com.cmic.sso.sdk.utils.r;
import com.cmic.sso.sdk.utils.v;
import com.umeng.commonsdk.proguard.e;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    @SuppressLint({"StaticFieldLeak"})
    private static a c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.cmic.sso.sdk.b.b.a f2693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2694b;
    private Runnable d = null;

    private a(Context context) {
        this.f2694b = context.getApplicationContext();
        this.f2693a = com.cmic.sso.sdk.b.b.a.a(this.f2694b);
    }

    public static a a(Context context) {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a(context);
                }
            }
        }
        return c;
    }

    private void a(final Bundle bundle, final String str, final int i, final b bVar) throws Throwable {
        q.a("phonetimes", System.currentTimeMillis());
        this.f2693a.a(this.f2694b, bundle, new com.cmic.sso.sdk.b.b.b() { // from class: com.cmic.sso.sdk.auth.a.1
            /* JADX WARN: Code duplicated, block: B:40:0x010f  */
            /* JADX WARN: Code duplicated, block: B:46:0x016f  */
            /* JADX WARN: Code duplicated, block: B:48:0x0179  */
            /* JADX WARN: Code duplicated, block: B:49:0x0185  */
            /* JADX WARN: Instruction removed from duplicated block: B:40:0x010f, please report this as an issue */
            @Override // com.cmic.sso.sdk.b.b.b
            public void a(String str2, String str3, JSONObject jSONObject) throws Throwable {
                b bVar2;
                String str4;
                String str5;
                String strOptString;
                String strOptString2;
                String strOptString3;
                String strOptString4;
                String strOptString5;
                String string = bundle.getString("interfacecode", "");
                bundle.putString("interfacecode", string + str2 + ";");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jB = jCurrentTimeMillis - q.b("phonetimes", 0L);
                q.a("phonebetweentimes", jB);
                String string2 = bundle.getString("interfaceelasped", "");
                bundle.putString("interfaceelasped", string2 + jB + ";");
                if ("103000".equals(str2)) {
                    String strOptString6 = jSONObject.optString("resultdata");
                    try {
                        JSONObject jSONObject2 = new JSONObject((TextUtils.isEmpty(strOptString6) || strOptString6.equals("")) ? jSONObject.toString() : com.cmic.sso.sdk.utils.a.b(bundle.getString(com.cmic.sso.sdk.a.C0101a.f2636a), strOptString6));
                        strOptString = jSONObject2.optString("phonescrip");
                        try {
                            a.this.a(jSONObject2, strOptString, bundle);
                            strOptString2 = jSONObject2.optString("securityphone");
                            try {
                                q.a("securityphone", strOptString2);
                                strOptString3 = jSONObject2.optString("openId");
                                try {
                                    strOptString4 = jSONObject2.optString("sourceid");
                                    try {
                                        q.a("sourceid", strOptString4);
                                        strOptString5 = strOptString3.isEmpty() ? jSONObject2.optString("pcid") : strOptString3;
                                        try {
                                            q.a("validated", true);
                                        } catch (JSONException e) {
                                            strOptString3 = strOptString5;
                                            e = e;
                                            e.printStackTrace();
                                            strOptString5 = strOptString3;
                                        }
                                    } catch (JSONException e2) {
                                        e = e2;
                                    }
                                } catch (JSONException e3) {
                                    e = e3;
                                    strOptString4 = null;
                                }
                            } catch (JSONException e4) {
                                e = e4;
                                strOptString3 = null;
                                strOptString4 = strOptString3;
                                e.printStackTrace();
                                strOptString5 = strOptString3;
                                bundle.putString("openId", strOptString5);
                                bundle.putString("phonescrip", strOptString);
                                bundle.putString("securityphone", strOptString2);
                                bundle.putString("sourceid", strOptString4);
                                if (bundle.getInt("logintype") == 3) {
                                    if (1 != bundle.getInt("logintype")) {
                                        a.this.a(bundle, bVar);
                                        return;
                                    }
                                    q.a("securityphone", strOptString2);
                                    bVar2 = bVar;
                                    str4 = "103000";
                                    str5 = "显示登录取号成功";
                                    bVar2.a(str4, str5, bundle, null);
                                }
                                g.a("AuthBusiness", "预取号==>");
                                q.a("preopenid", strOptString5);
                                q.a("prephonescrip", strOptString);
                                q.a("securityphone", strOptString2);
                                q.a("pretimestamp", System.currentTimeMillis());
                                g.a("AuthBusiness", "displayTimes : " + (jCurrentTimeMillis - q.b("phonetimes", 0L)));
                                JSONObject jSONObject3 = new JSONObject();
                                try {
                                    jSONObject3.put("resultCode", "103000");
                                    jSONObject3.put("desc", "true");
                                } catch (JSONException e5) {
                                    e5.printStackTrace();
                                }
                                bVar.a("103000", "true", bundle, jSONObject3);
                                return;
                            }
                        } catch (JSONException e6) {
                            e = e6;
                            strOptString2 = null;
                            strOptString3 = strOptString2;
                            strOptString4 = strOptString3;
                            e.printStackTrace();
                            strOptString5 = strOptString3;
                            bundle.putString("openId", strOptString5);
                            bundle.putString("phonescrip", strOptString);
                            bundle.putString("securityphone", strOptString2);
                            bundle.putString("sourceid", strOptString4);
                            if (bundle.getInt("logintype") == 3) {
                                if (1 != bundle.getInt("logintype")) {
                                    a.this.a(bundle, bVar);
                                    return;
                                }
                                q.a("securityphone", strOptString2);
                                bVar2 = bVar;
                                str4 = "103000";
                                str5 = "显示登录取号成功";
                                bVar2.a(str4, str5, bundle, null);
                            }
                            g.a("AuthBusiness", "预取号==>");
                            q.a("preopenid", strOptString5);
                            q.a("prephonescrip", strOptString);
                            q.a("securityphone", strOptString2);
                            q.a("pretimestamp", System.currentTimeMillis());
                            g.a("AuthBusiness", "displayTimes : " + (jCurrentTimeMillis - q.b("phonetimes", 0L)));
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("resultCode", "103000");
                            jSONObject4.put("desc", "true");
                            bVar.a("103000", "true", bundle, jSONObject4);
                            return;
                        }
                    } catch (JSONException e7) {
                        e = e7;
                        strOptString = null;
                        strOptString2 = null;
                    }
                    bundle.putString("openId", strOptString5);
                    bundle.putString("phonescrip", strOptString);
                    bundle.putString("securityphone", strOptString2);
                    bundle.putString("sourceid", strOptString4);
                    if (bundle.getInt("logintype") == 3) {
                        g.a("AuthBusiness", "预取号==>");
                        q.a("preopenid", strOptString5);
                        q.a("prephonescrip", strOptString);
                        q.a("securityphone", strOptString2);
                        q.a("pretimestamp", System.currentTimeMillis());
                        g.a("AuthBusiness", "displayTimes : " + (jCurrentTimeMillis - q.b("phonetimes", 0L)));
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("resultCode", "103000");
                        jSONObject5.put("desc", "true");
                        bVar.a("103000", "true", bundle, jSONObject5);
                        return;
                    }
                    if (1 != bundle.getInt("logintype")) {
                        a.this.a(bundle, bVar);
                        return;
                    }
                    q.a("securityphone", strOptString2);
                    bVar2 = bVar;
                    str4 = "103000";
                    str5 = "显示登录取号成功";
                } else {
                    if (i != 3 || !com.cmic.sso.sdk.b.a().contains("2") || !str.contains("2")) {
                        bVar.a(str2, str3, bundle, jSONObject);
                        return;
                    }
                    g.a("AuthBusiness", "取号失败， 跳到短信验证码登录");
                    bundle.putString("transCode", str2);
                    bVar2 = bVar;
                    str4 = "200012";
                    str5 = "取号失败，跳到短信验证码登录";
                }
                bVar2.a(str4, str5, bundle, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, String str, Bundle bundle) {
        m.a(this.f2694b, str, jSONObject.optLong("phonescripED"), bundle.getString(bundle.getBoolean("keyIsSimKeyICCID", false) ? e.Y : "imsi", ""));
    }

    public void a(final Bundle bundle, final b bVar) throws Throwable {
        q.a("tokentimes", System.currentTimeMillis());
        g.c("AuthBusiness", "获取平台token》》》》");
        m.a(true);
        if (bundle.getInt("logintype") == 1) {
            bundle.putString("userCapaid", "200");
        }
        this.f2693a.c(bundle, new com.cmic.sso.sdk.b.b.b() { // from class: com.cmic.sso.sdk.auth.a.2
            @Override // com.cmic.sso.sdk.b.b.b
            public void a(String str, String str2, JSONObject jSONObject) {
                g.c("AuthBusiness", "获取平台token 》》》》" + jSONObject.toString());
                String string = bundle.getString("interfacecode", "");
                bundle.putString("interfacecode", string + str + ";");
                if (str.equals("103000")) {
                    String strOptString = jSONObject.optString("phonescrip");
                    bundle.putString("phonescrip", strOptString);
                    a.this.a(jSONObject, strOptString, bundle);
                    bundle.putString("openId", jSONObject.optString("openId"));
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - q.b("tokentimes", 0L);
                q.a("tokenbetweentimes", jCurrentTimeMillis);
                String string2 = bundle.getString("interfaceelasped", "");
                bundle.putString("interfaceelasped", string2 + jCurrentTimeMillis + ";");
                bVar.a(str, str2, bundle, jSONObject);
            }
        });
    }

    public void a(Bundle bundle, String str, b bVar, boolean z) throws Throwable {
        g.c("AuthBusiness", "进行取号查询》》》》authtype=" + str);
        new com.cmic.sso.sdk.utils.e(this.f2694b);
        String packageName = this.f2694b.getPackageName();
        String strA = i.a(r.a(this.f2694b, packageName));
        bundle.putString("apppackage", packageName);
        bundle.putString("appsign", strA);
        bundle.putString(com.cmic.sso.sdk.a.C0101a.f2636a, UUID.randomUUID().toString().substring(0, 16));
        int iA = v.a(this.f2694b);
        bundle.putInt("networkType", iA);
        if (z || (com.cmic.sso.sdk.b.a().contains(Event.VALUE_TYPE_SOURCE_MODULE) && str.contains(Event.VALUE_TYPE_SOURCE_MODULE) && (iA == 1 || iA == 3))) {
            bundle.putString("authtype", Event.VALUE_TYPE_SOURCE_MODULE);
            bundle.putString("operatorType", p.a(this.f2694b).a(false));
            a(bundle, str, 3, bVar);
        } else {
            if (bundle.getInt("logintype") != 1) {
                bVar.a("200010", "不支持的认证方式", bundle, null);
                return;
            }
            if (com.cmic.sso.sdk.b.a().contains("2") && str.contains("2")) {
                g.a("AuthBusiness", "不支持的登录类型， 跳到短信验证码登录");
                bVar.a("200007", "不支持的认证方式 跳到短信验证码登录", bundle, null);
            } else {
                g.a("AuthBusiness", "不支持的登录类型,没有短信验证码登录功能");
                bVar.a("200008", "不支持的认证方式 没有短信验证码登录功能", bundle, null);
            }
        }
    }

    public void a(String str, Bundle bundle, b bVar) {
        int i = bundle.getInt("logintype", 0);
        if (!bundle.getBoolean("isCacheScrip", false)) {
            a(bundle, str, bVar, false);
            return;
        }
        if (i == 3) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("resultCode", "103000");
                jSONObject.put("desc", "true");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            bVar.a("103000", "true", bundle, jSONObject);
            return;
        }
        String strA = m.a(this.f2694b);
        bundle.putString("sourceid", q.b("sourceid", ""));
        bundle.putString("phonescrip", strA);
        if (1 != i) {
            a(bundle, bVar);
        } else {
            bundle.putString("securityphone", q.b("securityphone", ""));
            bVar.a("103000", "显示登录取号成功", bundle, null);
        }
    }

    public void b(final Bundle bundle, final b bVar) throws Throwable {
        q.a("authrequesttimes", System.currentTimeMillis());
        this.f2693a.b(bundle, new com.cmic.sso.sdk.b.b.b() { // from class: com.cmic.sso.sdk.auth.a.3
            @Override // com.cmic.sso.sdk.b.b.b
            public void a(String str, String str2, JSONObject jSONObject) throws Throwable {
                String string = bundle.getString("interfacecode", "");
                bundle.putString("interfacecode", string + str + ";");
                long jCurrentTimeMillis = System.currentTimeMillis() - q.b("authrequesttimes", 0L);
                q.a("tokenbetweentimes", jCurrentTimeMillis);
                String string2 = bundle.getString("interfaceelasped", "");
                bundle.putString("interfaceelasped", string2 + jCurrentTimeMillis + ";");
                if (!"103000".equals(str)) {
                    bVar.a(str, str2, bundle, jSONObject);
                    return;
                }
                String strOptString = jSONObject.optString("pcid", "");
                bundle.putString("phonescrip", jSONObject.optString("phonescrip", null));
                bundle.putString("openId", strOptString);
                bundle.putString("userCapaid", "200");
                a.this.a(bundle, bVar);
            }
        });
    }

    public void b(final String str, final Bundle bundle, final b bVar) throws Throwable {
        g.c("AuthBusiness", "进行获取应用信息查询》》》》");
        bundle.putString("keyid", p.a(this.f2694b).c() + ab.a());
        String packageName = this.f2694b.getPackageName();
        String strA = i.a(r.a(this.f2694b, packageName));
        bundle.putString("apppackage", packageName);
        bundle.putString("appsign", strA);
        q.a("authrequesttimes", System.currentTimeMillis());
        this.f2693a.a(bundle, new com.cmic.sso.sdk.b.b.b() { // from class: com.cmic.sso.sdk.auth.a.4
            @Override // com.cmic.sso.sdk.b.b.b
            public void a(String str2, String str3, JSONObject jSONObject) throws Throwable {
                String string = bundle.getString("interfacecode", "");
                bundle.putString("interfacecode", string + str2 + ";");
                long jCurrentTimeMillis = System.currentTimeMillis() - q.b("authrequesttimes", 0L);
                q.a("tokenbetweentimes", jCurrentTimeMillis);
                String string2 = bundle.getString("interfaceelasped", "");
                bundle.putString("interfaceelasped", string2 + jCurrentTimeMillis + ";");
                if ("103000".equals(str2)) {
                    try {
                        if (jSONObject.has("CTCC")) {
                            JSONObject jSONObject2 = new JSONObject(jSONObject.getString("CTCC"));
                            com.cmic.sso.sdk.b.g = "1".equals(jSONObject2.optString("wap"));
                            com.cmic.sso.sdk.b.h = "1".equals(jSONObject2.optString("sms"));
                            com.cmic.sso.sdk.b.i = "1".equals(jSONObject2.optString("upSms"));
                        }
                        if (jSONObject.has("CMCC")) {
                            JSONObject jSONObject3 = new JSONObject(jSONObject.getString("CMCC"));
                            com.cmic.sso.sdk.b.f2703a = "1".equals(jSONObject3.optString("wap"));
                            com.cmic.sso.sdk.b.f2704b = "1".equals(jSONObject3.optString("sms"));
                            com.cmic.sso.sdk.b.c = "1".equals(jSONObject3.optString("upSms"));
                        }
                        if (jSONObject.has("CUCC")) {
                            JSONObject jSONObject4 = new JSONObject(jSONObject.getString("CUCC"));
                            com.cmic.sso.sdk.b.d = "1".equals(jSONObject4.optString("wap"));
                            com.cmic.sso.sdk.b.e = "1".equals(jSONObject4.optString("sms"));
                            com.cmic.sso.sdk.b.f = "1".equals(jSONObject4.optString("upSms"));
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    String strOptString = jSONObject.optString("capaids", "acd");
                    bundle.putString("privateKey", jSONObject.optString("privateKey"));
                    bundle.putString("capaids", strOptString);
                    q.a("validated", true);
                    if (!str.equals("2")) {
                        a.this.a(bundle, str, bVar, false);
                        return;
                    }
                } else if (com.cmic.sso.sdk.b.a().contains(Event.VALUE_TYPE_SOURCE_MODULE) && str.contains(Event.VALUE_TYPE_SOURCE_MODULE)) {
                    bundle.putString("authtype", Event.VALUE_TYPE_SOURCE_MODULE);
                }
                bVar.a(str2, str3, bundle, jSONObject);
            }
        });
    }
}
