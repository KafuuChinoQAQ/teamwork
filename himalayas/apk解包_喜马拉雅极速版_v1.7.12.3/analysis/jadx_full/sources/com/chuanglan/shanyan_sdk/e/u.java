package com.chuanglan.shanyan_sdk.e;

import android.content.Context;
import android.os.SystemClock;
import cn.com.chinatelecom.account.api.CtAuth;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.ResultListener;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.cmic.sso.sdk.auth.TokenListener;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.sdk.base.api.CallBack;
import com.sdk.base.module.manager.SDKManager;
import com.sdk.mobile.manager.login.cucc.UiOauthManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class u {
    private static volatile u aJP;
    private a aJQ;
    private Context e;
    private AuthnHelper f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2478a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2479b = null;
    private String c = null;

    public interface a {
        void a();

        void a(int i, String str, int i2, String str2, String str3, long j, long j2, long j3, boolean z);

        void a(int i, String str, String str2, String str3, int i2, long j, long j2, long j3, boolean z, String str4, String str5, String str6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, String str2, String str3, int i2, long j, long j2, long j3, boolean z, String str4) {
        a aVar = this.aJQ;
        if (aVar != null) {
            aVar.a(i, str, str2, str3, i2, j, j2, j3, z, str4, this.f2479b, this.c);
        }
    }

    private void a(final String str, String str2, String str3, final int i, final long j, final long j2) {
        c();
        final long jUptimeMillis = SystemClock.uptimeMillis();
        com.chuanglan.shanyan_sdk.c.q.a(this.e, "uuid", System.currentTimeMillis() + "");
        Integer num = (Integer) com.chuanglan.shanyan_sdk.c.q.b(this.e, "getPhoneInfoTimeOut", 4);
        if (num == null) {
            num = 4;
        }
        switch (str) {
            case "CMCC":
                this.f.getPhoneInfo(str2, str3, num.intValue() * 1000, new TokenListener() { // from class: com.chuanglan.shanyan_sdk.e.u.1
                    @Override // com.cmic.sso.sdk.auth.TokenListener
                    public void onGetTokenComplete(int i2, JSONObject jSONObject) {
                        if (jSONObject != null) {
                            try {
                                if (jSONObject.has("resultCode")) {
                                    int iOptInt = jSONObject.optInt("resultCode");
                                    if (iOptInt == 103000) {
                                        u.this.a(1022, "预取号成功", "", str, i, SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false, "预取号成功");
                                        com.chuanglan.shanyan_sdk.c.q.a(u.this.e, "timeend", Long.valueOf(System.currentTimeMillis() + (((Long) com.chuanglan.shanyan_sdk.c.q.b(u.this.e, "cmccPreFlag", 3600L)).longValue() * 1000)));
                                        return;
                                    }
                                    u.this.a(1023, "getPhoneInfo()" + jSONObject.toString(), i, iOptInt + "", com.chuanglan.shanyan_sdk.c.a.v(jSONObject), SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                                    return;
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                u.this.a(1014, "getPhoneInfo()" + e.toString(), i, "1014", e.getClass().getName(), SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                                return;
                            }
                        }
                        u uVar = u.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append("getPhoneInfo()");
                        sb.append(jSONObject != null ? jSONObject.toString() : null);
                        uVar.a(1023, sb.toString(), i, "1023", jSONObject.toString(), SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                    }
                });
                break;
            case "CUCC":
                SDKManager.init(this.e, (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cuccAppkey", new String()), (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cuccAppid", new String()));
                UiOauthManager.getInstance(this.e).login(num.intValue(), new CallBack<Object>() { // from class: com.chuanglan.shanyan_sdk.e.u.2
                    @Override // com.sdk.base.api.CallBack
                    public void onFailed(int i2, int i3, String str4, String str5) {
                        try {
                            u.this.a(1023, "code=" + i2 + "msg=" + str4 + "status=" + i3, i, i3 + "", str4, SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                        } catch (Exception e) {
                            e.printStackTrace();
                            u.this.a(1014, e.toString(), i, "1014", e.getClass().getName(), SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                        }
                    }

                    @Override // com.sdk.base.api.CallBack
                    public void onSuccess(int i2, String str4, int i3, Object obj, String str5) {
                        try {
                            if (i2 == 0) {
                                u.this.a(1022, "预取号成功", "", str, i, SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false, "预取号成功");
                                com.chuanglan.shanyan_sdk.c.q.a(u.this.e, "timeend", Long.valueOf(System.currentTimeMillis() + (((Long) com.chuanglan.shanyan_sdk.c.q.b(u.this.e, "cuccPreFlag", 1800L)).longValue() * 1000)));
                            } else {
                                u.this.a(1023, "code=" + i2 + "msg=" + str4 + "status=" + i3 + "response=" + obj + "seq=" + str5, i, i3 + "", str4, SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            u.this.a(1014, e.toString(), i, "1014", e.getClass().getName(), SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                        }
                    }
                });
                break;
            case "CTCC":
                CtAuth.getInstance().requestPreLogin(new CtSetting((num.intValue() * 1000) / 2, (num.intValue() * 1000) / 2, num.intValue() * 1000), new ResultListener() { // from class: com.chuanglan.shanyan_sdk.e.u.3
                    @Override // cn.com.chinatelecom.account.api.ResultListener
                    public void onResult(String str4) {
                        try {
                            if (com.chuanglan.shanyan_sdk.c.f.b(str4)) {
                                JSONObject jSONObject = new JSONObject(str4);
                                int iOptInt = jSONObject.optInt("result");
                                if (iOptInt == 0) {
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                    if (jSONObjectOptJSONObject != null) {
                                        String strOptString = jSONObjectOptJSONObject.optString("number");
                                        String strOptString2 = jSONObjectOptJSONObject.optString("accessCode");
                                        String strOptString3 = jSONObjectOptJSONObject.optString("gwAuth");
                                        if (com.chuanglan.shanyan_sdk.c.f.b(strOptString) && com.chuanglan.shanyan_sdk.c.f.b(strOptString2) && com.chuanglan.shanyan_sdk.c.f.b(strOptString3)) {
                                            com.chuanglan.shanyan_sdk.c.q.a(u.this.e, "timeend", Long.valueOf(System.currentTimeMillis() + (((Long) com.chuanglan.shanyan_sdk.c.q.b(u.this.e, "ctccPreFlag", 600L)).longValue() * 1000)));
                                            com.chuanglan.shanyan_sdk.c.q.a(u.this.e, "ctcc_number", strOptString);
                                            com.chuanglan.shanyan_sdk.c.q.a(u.this.e, "ctcc_accessCode", strOptString2);
                                            com.chuanglan.shanyan_sdk.c.q.a(u.this.e, "ctcc_gwAuth", strOptString3);
                                            u.this.a(1022, "预取号成功", "", str, i, SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false, "预取号成功");
                                        } else {
                                            u.this.a(1023, "requestPreLogin()" + str4, i, iOptInt + "", com.chuanglan.shanyan_sdk.c.a.a(str4), SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                                        }
                                    } else {
                                        u.this.a(1023, "requestPreLogin()" + str4, i, iOptInt + "", com.chuanglan.shanyan_sdk.c.a.a(str4), SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                                    }
                                } else {
                                    u.this.a(1023, "requestPreLogin()" + str4, i, iOptInt + "", com.chuanglan.shanyan_sdk.c.a.a(str4), SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                                }
                            } else {
                                u.this.a(1023, "requestPreLogin():电信SDK未知异常", i, "1003", "电信SDK未知异常", SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            u.this.a(1014, "requestPreLogin()" + e.toString(), i, "1014", e.getClass().getName(), SystemClock.uptimeMillis() - jUptimeMillis, j, j2, false);
                        }
                    }
                });
                break;
        }
    }

    private void a(boolean z, int i, long j, long j2) {
        try {
            String str = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "SIMSerial", "");
            String str2 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "SIMOperator", "");
            if (!com.chuanglan.shanyan_sdk.c.f.b(com.chuanglan.shanyan_sdk.c.g.c(this.e)) || !com.chuanglan.shanyan_sdk.c.g.c(this.e).equals(str) || !com.chuanglan.shanyan_sdk.c.f.b(com.chuanglan.shanyan_sdk.c.g.d(this.e)) || !com.chuanglan.shanyan_sdk.c.g.d(this.e).equals(str2) || System.currentTimeMillis() > ((Long) com.chuanglan.shanyan_sdk.c.q.b(this.e, "timeend", 1L)).longValue()) {
                String str3 = this.f2478a;
                String str4 = this.f2479b;
                String str5 = this.c;
                a(str3, str4, str5, i, j, j2);
                return;
            }
            if (z) {
                if (com.chuanglan.shanyan_sdk.c.f.a((String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "uuid", ""))) {
                    com.chuanglan.shanyan_sdk.c.q.a(this.e, "uuid", System.currentTimeMillis() + "");
                }
                a(1022, "预取号成功", "", this.f2478a, i, 0L, j, j2, true, "cache");
                return;
            }
            if (com.chuanglan.shanyan_sdk.c.f.a((String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "uuid", ""))) {
                com.chuanglan.shanyan_sdk.c.q.a(this.e, "uuid", System.currentTimeMillis() + "");
            }
            a(1023, "预取号失败", i, "1023", "cache", 0L, j, j2, true);
        } catch (Exception e) {
            e.printStackTrace();
            a(1014, "getPhoneInfoMethod()" + e.toString(), i, "1014", e.getClass().getName(), 0L, j, j2, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void b() {
        byte b2;
        Context context;
        String str;
        this.f2478a = null;
        this.f2479b = null;
        this.c = null;
        String strD = com.chuanglan.shanyan_sdk.c.g.d(this.e);
        int iHashCode = strD.hashCode();
        if (iHashCode != 2072138) {
            if (iHashCode != 2078865) {
                if (iHashCode == 2079826 && strD.equals("CUCC")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (strD.equals("CTCC")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
        } else if (strD.equals("CMCC")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        switch (b2) {
            case 0:
            default:
                this.f2478a = "CMCC";
                this.f2479b = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cmccAppid", "");
                context = this.e;
                str = "cmccAppkey";
                break;
            case 1:
                this.f2478a = "CUCC";
                this.f2479b = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cuccAppid", "");
                context = this.e;
                str = "cuccAppkey";
                break;
            case 2:
                this.f2478a = "CTCC";
                this.f2479b = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "ctccAppid", "");
                context = this.e;
                str = "ctccAppkey";
                break;
        }
        this.c = (String) com.chuanglan.shanyan_sdk.c.q.b(context, str, "");
    }

    private void c() {
        a aVar = this.aJQ;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    private void c(int i, long j, long j2) {
        int i2;
        String str;
        switch (this.f2478a) {
            case "CMCC":
                if (1 != ((Integer) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cmccSwitch", 1)).intValue()) {
                    i2 = CommonCode.StatusCode.API_CLIENT_EXPIRED;
                    str = "preOperatorMethod（）移动运营商通道未开启";
                    a(i2, str, i, "1001", "check_error", 0L, j, j2, true);
                    return;
                }
                break;
            case "CUCC":
                if (1 != ((Integer) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cuccSwitch", 1)).intValue()) {
                    i2 = CommonCode.StatusCode.API_CLIENT_EXPIRED;
                    str = "preOperatorMethod（）联通运营商通道未开启";
                    a(i2, str, i, "1001", "check_error", 0L, j, j2, true);
                    return;
                }
                break;
            case "CTCC":
                if (1 != ((Integer) com.chuanglan.shanyan_sdk.c.q.b(this.e, "ctccSwitch", 1)).intValue()) {
                    i2 = CommonCode.StatusCode.API_CLIENT_EXPIRED;
                    str = "preOperatorMethod（）电信运营商通道未开启";
                    a(i2, str, i, "1001", "check_error", 0L, j, j2, true);
                    return;
                }
                break;
            default:
                return;
        }
        a(com.chuanglan.shanyan_sdk.b.aHT, i, j, j2);
    }

    public static u wQ() {
        if (aJP == null) {
            synchronized (u.class) {
                if (aJP == null) {
                    aJP = new u();
                }
            }
        }
        return aJP;
    }

    public void a(int i, String str, int i2, String str2, String str3, long j, long j2, long j3, boolean z) {
        a aVar = this.aJQ;
        if (aVar != null) {
            aVar.a(i, str, i2, str2, str3, j, j2, j3, z);
        }
    }

    public void a(Context context, AuthnHelper authnHelper) {
        this.e = context;
        this.f = authnHelper;
    }

    public void a(a aVar) {
        this.aJQ = aVar;
    }

    public void b(int i, String str, long j, long j2) {
        b();
        com.chuanglan.shanyan_sdk.c.j.b("ProcessLogger", "startGetPhoneInfo===processName=" + i);
        if (str != null) {
            a(str, this.f2479b, this.c, i, j, j2);
        } else {
            c(i, j, j2);
        }
    }
}
