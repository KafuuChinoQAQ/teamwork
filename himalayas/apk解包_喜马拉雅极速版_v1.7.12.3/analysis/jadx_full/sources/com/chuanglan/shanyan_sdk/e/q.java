package com.chuanglan.shanyan_sdk.e;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class q {
    private static volatile q aJD;
    private a aJE;
    private String d;
    private Context e;

    public interface a {
        void a(int i);

        void a(int i, int i2, String str, String str2, String str3, String str4, long j, long j2);

        void a(int i, int i2, String str, String str2, boolean z, long j, long j2);
    }

    private q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        try {
            return new JSONObject(str).optString("retMsg");
        } catch (JSONException e) {
            e.printStackTrace();
            com.chuanglan.shanyan_sdk.c.j.b("ExceptionTask", "getResMsg()Exception == " + e.toString());
            return str;
        }
    }

    private void a(int i) {
        a aVar = this.aJE;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, boolean z, String str2, long j, long j2) {
        a aVar = this.aJE;
        if (aVar != null) {
            aVar.a(1022, i, str2, str, z, j, j2);
        }
    }

    private void a(String str, String str2, String str3, String str4, String str5, String str6, final int i, String str7, final long j, final long j2) {
        new com.chuanglan.shanyan_sdk.b.a("https://flash.253.com/flash/accountInit/v3", this.e).a(com.chuanglan.shanyan_sdk.b.g.vF().a(str2, "2.3.0.0", str, str3, str4, str5, "", str6, str7), new com.chuanglan.shanyan_sdk.b.e() { // from class: com.chuanglan.shanyan_sdk.e.q.1
            @Override // com.chuanglan.shanyan_sdk.b.e
            public void a(String str8) {
                q qVar;
                int i2;
                int i3;
                String str9;
                String str10;
                long jUptimeMillis;
                long j3;
                q qVar2;
                int i4;
                int i5;
                String str11;
                String str12;
                String strA;
                long jUptimeMillis2;
                long j4;
                Context context;
                String str13;
                long jValueOf;
                Context context2;
                String str14;
                String str15;
                Context context3;
                String str16;
                Integer numValueOf;
                try {
                    if (com.chuanglan.shanyan_sdk.c.f.b(str8)) {
                        JSONObject jSONObject = new JSONObject(str8);
                        String strOptString = jSONObject.optString("retCode");
                        if (com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(strOptString)) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString2 = jSONObjectOptJSONObject.optString("cmccAppid");
                                String strOptString3 = jSONObjectOptJSONObject.optString("cmccAppkey");
                                String strOptString4 = jSONObjectOptJSONObject.optString("cuccAppid");
                                String strOptString5 = jSONObjectOptJSONObject.optString("cuccAppkey");
                                String strOptString6 = jSONObjectOptJSONObject.optString("ctccAppid");
                                String strOptString7 = jSONObjectOptJSONObject.optString("ctccAppkey");
                                String strOptString8 = jSONObjectOptJSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.a.cIc);
                                String strOptString9 = jSONObjectOptJSONObject.optString("reportFlag");
                                String strOptString10 = jSONObjectOptJSONObject.optString("reportCount");
                                String strOptString11 = jSONObjectOptJSONObject.optString("reportMax");
                                String strOptString12 = jSONObjectOptJSONObject.optString("cmccPreFlag");
                                String strOptString13 = jSONObjectOptJSONObject.optString("cuccPreFlag");
                                String strOptString14 = jSONObjectOptJSONObject.optString("ctccPreFlag");
                                String strOptString15 = jSONObjectOptJSONObject.optString("initFlag");
                                String strOptString16 = jSONObjectOptJSONObject.optString("authPageFlag");
                                String strOptString17 = jSONObjectOptJSONObject.optString("preFailFlag");
                                String strOptString18 = jSONObjectOptJSONObject.optString("ispStatus");
                                String strOptString19 = jSONObjectOptJSONObject.optString("pks");
                                String strOptString20 = jSONObjectOptJSONObject.optString("ssl");
                                String strOptString21 = jSONObjectOptJSONObject.optString("cmccfn");
                                String strOptString22 = jSONObjectOptJSONObject.optString("accOff");
                                String strOptString23 = jSONObjectOptJSONObject.optString("accountFlag");
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString21)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "cmccfn", strOptString21);
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString20)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "ssl", strOptString20);
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString23)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "accountFlag", strOptString23);
                                }
                                String strOptString24 = jSONObjectOptJSONObject.optString("sto");
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString24) && strOptString24.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                                    String[] strArrSplit = strOptString24.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    String str17 = strArrSplit[0];
                                    String str18 = strArrSplit[1];
                                    String str19 = strArrSplit[2];
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "initTimeOut", Integer.valueOf(Integer.parseInt(String.valueOf(str17))));
                                    if (4 == com.chuanglan.shanyan_sdk.b.w) {
                                        context3 = q.this.e;
                                        str16 = "getPhoneInfoTimeOut";
                                        numValueOf = Integer.valueOf(Integer.parseInt(String.valueOf(str18)));
                                    } else {
                                        context3 = q.this.e;
                                        str16 = "getPhoneInfoTimeOut";
                                        numValueOf = Integer.valueOf(com.chuanglan.shanyan_sdk.b.w);
                                    }
                                    com.chuanglan.shanyan_sdk.c.q.a(context3, str16, numValueOf);
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "openLoginAuthTimeOut", Integer.valueOf(Integer.parseInt(String.valueOf(str19))));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString16)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "authPageFlag", Long.valueOf(Long.parseLong(strOptString16)));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString9)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "reportFlag", Long.valueOf(Long.parseLong(strOptString9)));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString10)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "reportCount", Long.valueOf(Long.parseLong(strOptString10)));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString11)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "reportMax", Integer.valueOf(Integer.parseInt(strOptString11)));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString12)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "cmccPreFlag", Long.valueOf(Long.parseLong(strOptString12)));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString13)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "cuccPreFlag", Long.valueOf(Long.parseLong(strOptString13)));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString14)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "ctccPreFlag", Long.valueOf(Long.parseLong(strOptString14)));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.a(strOptString15) || com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(strOptString15)) {
                                    context = q.this.e;
                                    str13 = "initFlag";
                                    jValueOf = 3600L;
                                } else {
                                    context = q.this.e;
                                    str13 = "initFlag";
                                    jValueOf = Long.valueOf(Long.parseLong(strOptString15));
                                }
                                com.chuanglan.shanyan_sdk.c.q.a(context, str13, jValueOf);
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString17)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "preFailFlag", Long.valueOf(Long.parseLong(strOptString17)));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString19)) {
                                    context2 = q.this.e;
                                    str14 = "pks";
                                    str15 = strOptString19;
                                } else {
                                    context2 = q.this.e;
                                    str14 = "pks";
                                    str15 = "0MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAJaqWkyQhbQ6EbYBFaxhfblDc3wmzSV27D/CncV6b1dG9DW/9rPqKLP9TvpcxA8OTgQR/WZ1YKwtcHJurR83spkCAwEAAQ==";
                                }
                                com.chuanglan.shanyan_sdk.c.q.a(context2, str14, str15);
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString18) && strOptString18.length() == 3) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "cmccSwitch", Integer.valueOf(Integer.parseInt(String.valueOf(strOptString18.charAt(0)))));
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "cuccSwitch", Integer.valueOf(Integer.parseInt(String.valueOf(strOptString18.charAt(1)))));
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "ctccSwitch", Integer.valueOf(Integer.parseInt(String.valueOf(strOptString18.charAt(2)))));
                                }
                                if (com.chuanglan.shanyan_sdk.c.f.b(strOptString2) && com.chuanglan.shanyan_sdk.c.f.b(strOptString3) && com.chuanglan.shanyan_sdk.c.f.b(strOptString6) && com.chuanglan.shanyan_sdk.c.f.b(strOptString7) && com.chuanglan.shanyan_sdk.c.f.b(strOptString4) && com.chuanglan.shanyan_sdk.c.f.b(strOptString5)) {
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "initTimestart", Long.valueOf(System.currentTimeMillis()));
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "cmccAppid", strOptString2);
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "cmccAppkey", strOptString3);
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "ctccAppid", strOptString6);
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "ctccAppkey", strOptString7);
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "cuccAppid", strOptString4);
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "cuccAppkey", strOptString5);
                                    com.chuanglan.shanyan_sdk.c.q.a(q.this.e, com.ximalaya.ting.android.hybridview.e.a.a.cIc, strOptString8);
                                    if (com.chuanglan.shanyan_sdk.c.f.b(strOptString22)) {
                                        com.chuanglan.shanyan_sdk.c.q.a(q.this.e, "accOff", Integer.valueOf(Integer.parseInt(String.valueOf(strOptString22))));
                                        if (Integer.parseInt(String.valueOf(strOptString22)) == 1) {
                                            q.this.a(1032, i, "getOperatorData（）用户被禁用", "-1", "1032", "check_error", SystemClock.uptimeMillis() - j, j2);
                                            return;
                                        }
                                    }
                                    q.this.a(i, "初始化成功", false, "初始化成功", SystemClock.uptimeMillis() - j, j2);
                                    return;
                                }
                                qVar2 = q.this;
                                i4 = 1002;
                                i5 = i;
                                str11 = "flash/v2/accountInit";
                                str12 = strOptString + "";
                                strA = q.this.a(str8);
                                jUptimeMillis2 = SystemClock.uptimeMillis() - j;
                                j4 = j2;
                            } else {
                                qVar2 = q.this;
                                i4 = 1002;
                                i5 = i;
                                str11 = "flash/v2/accountInit";
                                str12 = strOptString + "";
                                strA = q.this.a(str8);
                                jUptimeMillis2 = SystemClock.uptimeMillis() - j;
                                j4 = j2;
                            }
                            qVar2.a(i4, i5, str8, str11, str12, strA, jUptimeMillis2, j4);
                            return;
                        }
                        qVar = q.this;
                        i2 = 1019;
                        i3 = i;
                        str9 = "flash/v2/accountInit";
                        str10 = strOptString + "";
                        jUptimeMillis = SystemClock.uptimeMillis() - j;
                        j3 = j2;
                    } else {
                        qVar = q.this;
                        i2 = 1002;
                        i3 = i;
                        str9 = "flash/v2/accountInit";
                        str10 = "1002";
                        jUptimeMillis = SystemClock.uptimeMillis() - j;
                        j3 = j2;
                    }
                    qVar.a(i2, i3, str8, str9, str10, str8, jUptimeMillis, j3);
                } catch (JSONException e) {
                    e.printStackTrace();
                    q.this.a(1014, i, "getOperatorInfo()" + e.toString(), "flash/v2/accountInit", "1014", e.getClass().getName(), SystemClock.uptimeMillis() - j, j2);
                }
            }

            @Override // com.chuanglan.shanyan_sdk.b.b
            public void a(String str8, String str9) {
                q.this.a(1007, i, "getOperatorInfo()" + str8, "flash/v2/accountInit", "1007", str9, SystemClock.uptimeMillis() - j, j2);
            }
        }, false, "");
    }

    private void d(int i, long j, long j2) {
        String strA = com.chuanglan.shanyan_sdk.c.d.a();
        String strA2 = p.a(this.e);
        String strB = p.b(this.e);
        String str = com.chuanglan.shanyan_sdk.c.g.a() + "|" + Build.VERSION.RELEASE + "|" + com.chuanglan.shanyan_sdk.c.g.b();
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, this.d);
        map.put("client", "2");
        map.put("bundleld", "");
        map.put("packageName", strA2);
        map.put("randoms", strA);
        map.put("device", str);
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, "2.3.0.0");
        map.put("packageSign", strB);
        a(this.d, strB, strA, "2", strA2, com.chuanglan.shanyan_sdk.c.b.c(map, com.chuanglan.shanyan_sdk.c.b.a(this.d)), i, str, j, j2);
    }

    public static q wM() {
        if (aJD == null) {
            synchronized (q.class) {
                if (aJD == null) {
                    aJD = new q();
                }
            }
        }
        return aJD;
    }

    public q a(a aVar) {
        this.aJE = aVar;
        return aJD;
    }

    public void a(int i, int i2, String str, String str2, String str3, String str4, long j, long j2) {
        a aVar = this.aJE;
        if (aVar != null) {
            aVar.a(i, i2, str, str2, str3, str4, j, j2);
        }
    }

    public void a(Context context, String str) {
        this.d = str;
        this.e = context;
    }

    public void c(int i, long j, long j2) {
        int i2;
        String str;
        String str2;
        String str3;
        String str4;
        long jUptimeMillis;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("initStart===processName=");
            try {
                sb.append(i);
                com.chuanglan.shanyan_sdk.c.j.b("ProcessLogger", sb.toString());
                a(i);
                String str5 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cmccAppid", "");
                String str6 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cmccAppkey", "");
                String str7 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "ctccAppid", "");
                String str8 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "ctccAppkey", "");
                String str9 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cuccAppid", "");
                String str10 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "cuccAppkey", "");
                String str11 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, com.ximalaya.ting.android.hybridview.e.a.a.cIc, "");
                String str12 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.e, "clientAppId", "");
                if (!com.chuanglan.shanyan_sdk.c.f.a(this.d)) {
                    if (com.chuanglan.shanyan_sdk.c.f.a(str5) || com.chuanglan.shanyan_sdk.c.f.a(str6) || com.chuanglan.shanyan_sdk.c.f.a(str7) || com.chuanglan.shanyan_sdk.c.f.a(str8) || com.chuanglan.shanyan_sdk.c.f.a(str9) || com.chuanglan.shanyan_sdk.c.f.a(str10) || com.chuanglan.shanyan_sdk.c.f.a(str11) || !this.d.equals(str12)) {
                        com.chuanglan.shanyan_sdk.c.q.a(this.e, "clientAppId", this.d);
                    } else {
                        if ((System.currentTimeMillis() - ((Long) com.chuanglan.shanyan_sdk.c.q.b(this.e, "initTimestart", 1L)).longValue()) / 1000 < ((Long) com.chuanglan.shanyan_sdk.c.q.b(this.e, "initFlag", 3600L)).longValue()) {
                            if (1 != ((Integer) com.chuanglan.shanyan_sdk.c.q.b(this.e, "accOff", 0)).intValue()) {
                                a(i, "cache", true, "初始化成功", SystemClock.uptimeMillis() - j, j2);
                                return;
                            }
                            i2 = 1032;
                            str = "用户被禁用";
                            str2 = "-1";
                            str3 = "1032";
                            str4 = "check_error";
                            jUptimeMillis = SystemClock.uptimeMillis();
                        }
                    }
                    d(i, j, j2);
                    return;
                }
                i2 = 1016;
                str = "AppId为空，请配置AppId";
                str2 = "-1";
                str3 = "1016";
                str4 = "check_error";
                jUptimeMillis = SystemClock.uptimeMillis();
                a(i2, i, str, str2, str3, str4, jUptimeMillis - j, j2);
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                a(1014, i, "initSYSDK()" + e.toString(), "-1", "", e.getClass().getName(), SystemClock.uptimeMillis() - j, j2);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
