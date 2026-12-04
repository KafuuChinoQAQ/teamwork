package com.cmic.sso.sdk.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z {
    public static String a(String str) {
        String strB;
        synchronized (z.class) {
            try {
                try {
                    strB = q.b(str, "");
                } catch (Exception unused) {
                    return "";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strB;
    }

    public static void a(Context context, Bundle bundle) {
        com.cmic.sso.sdk.b.b.a.a(context).a("1".equals(q.b("isGetCert", "1")), bundle, new com.cmic.sso.sdk.b.b.b() { // from class: com.cmic.sso.sdk.utils.z.1
            @Override // com.cmic.sso.sdk.b.b.b
            public void a(String str, String str2, JSONObject jSONObject) {
                try {
                    if (jSONObject.has("resultcode") && "103000".equals(jSONObject.getString("resultcode"))) {
                        g.a("UmcConfigUtil", "uniConfig resultCode" + jSONObject.getString("resultcode"));
                        q.a("isGetCert", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                        z.b(jSONObject);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static boolean a() {
        synchronized (z.class) {
            boolean z = true;
            if (!x.b().equals(q.b("getConfigDate", ""))) {
                return true;
            }
            if (System.currentTimeMillis() < q.b("client_valid", 0L)) {
                z = false;
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea  */
    public static void b(JSONObject jSONObject) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String str;
        String string;
        String str2;
        String string2;
        String str3;
        String string3;
        String str4;
        String string4;
        String str5;
        String string5;
        String str6;
        String string6;
        String str7;
        String string7;
        String str8;
        String string8;
        String str9;
        String string9;
        String str10;
        String string10;
        String strSubstring4;
        String strSubstring5;
        String strSubstring6;
        String str11;
        String str12;
        String strSubstring7;
        try {
            synchronized (z.class) {
                try {
                    q.a("getConfigDate", x.b());
                    if (jSONObject.has("client_valid")) {
                        q.a("client_valid", System.currentTimeMillis() + (((long) Integer.valueOf(jSONObject.getString("client_valid")).intValue()) * 60 * 60 * 1000));
                    }
                    if (jSONObject.has("Configlist")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("Configlist");
                        String strSubstring8 = null;
                        if (jSONObject2.has("CHANGE_HOST")) {
                            String string11 = jSONObject2.getString("CHANGE_HOST");
                            if (string11.contains("M005")) {
                                String[] strArrSplit = string11.split("&");
                                int length = strArrSplit.length;
                                int i = 0;
                                while (true) {
                                    if (i >= length) {
                                        str12 = null;
                                        break;
                                    }
                                    str12 = strArrSplit[i];
                                    if (str12.contains("M005")) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                                if (TextUtils.isEmpty(str12)) {
                                    strSubstring7 = null;
                                    strSubstring2 = null;
                                } else if (str12.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                                    strSubstring7 = str12.substring(str12.indexOf("=") + 1, str12.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP));
                                    strSubstring2 = str12.substring(str12.lastIndexOf("=") + 1, str12.length());
                                } else if (str12.contains("https") || str12.contains("HTTPS")) {
                                    strSubstring2 = str12.substring(str12.lastIndexOf("=") + 1, str12.length());
                                    strSubstring7 = null;
                                } else if (str12.contains("http") || str12.contains("HTTP")) {
                                    strSubstring7 = str12.substring(str12.lastIndexOf("=") + 1, str12.length());
                                    strSubstring2 = null;
                                } else {
                                    strSubstring7 = null;
                                    strSubstring2 = null;
                                }
                                g.a("UmcConfigUtil", "HTTP:" + strSubstring7 + "||||||||HTTPS:" + strSubstring2);
                                q.a("httpHost", strSubstring7);
                                q.a("httpsHost", strSubstring2);
                            } else {
                                q.a("httpHost", "");
                                q.a("httpsHost", "");
                                strSubstring2 = null;
                            }
                            if (string11.contains("M007")) {
                                String[] strArrSplit2 = string11.split("&");
                                int length2 = strArrSplit2.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length2) {
                                        strSubstring3 = null;
                                        break;
                                    }
                                    strSubstring3 = strArrSplit2[i2];
                                    if (strSubstring3.contains("M007")) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                }
                                if (!TextUtils.isEmpty(strSubstring3)) {
                                    strSubstring3 = strSubstring3.substring(strSubstring3.lastIndexOf("=") + 1, strSubstring3.length());
                                }
                                g.a("UmcConfigUtil", "HTTPS:" + strSubstring3);
                                q.a("logHost", strSubstring3);
                            } else {
                                q.a("logHost", "");
                                strSubstring3 = null;
                            }
                            if (string11.contains("M003")) {
                                String[] strArrSplit3 = string11.split("&");
                                int length3 = strArrSplit3.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length3) {
                                        str11 = null;
                                        break;
                                    }
                                    str11 = strArrSplit3[i3];
                                    if (str11.contains("M003")) {
                                        break;
                                    } else {
                                        i3++;
                                    }
                                }
                                strSubstring = !TextUtils.isEmpty(str11) ? str11.substring(str11.lastIndexOf("=") + 1, str11.length()) : str11;
                                g.a("UmcConfigUtil", "HTTPS:" + strSubstring);
                                q.a("smsHost", strSubstring);
                            } else {
                                q.a("smsHost", "");
                                strSubstring = null;
                            }
                        } else {
                            q.a("httpHost", "");
                            q.a("httpsHost", "");
                            q.a("logHost", "");
                            q.a("smsHost", "");
                            strSubstring = null;
                            strSubstring2 = null;
                            strSubstring3 = null;
                        }
                        if (jSONObject2.has("HOST_CERT_INFO")) {
                            String string12 = jSONObject2.getString("HOST_CERT_INFO");
                            String[] strArrSplit4 = string12.split("&");
                            if (TextUtils.isEmpty(strSubstring3) || !strSubstring3.contains(Constants.COLON_SEPARATOR)) {
                                strSubstring4 = strSubstring3;
                            } else {
                                strSubstring4 = strSubstring3.substring(0, strSubstring3.indexOf(Constants.COLON_SEPARATOR));
                                g.a("UmcConfigUtil", "logHostWithoutHost:" + strSubstring4);
                            }
                            if (!TextUtils.isEmpty(strSubstring3) && string12.contains(strSubstring4)) {
                                for (String str13 : strArrSplit4) {
                                    if (!TextUtils.isEmpty(strSubstring3) && str13.contains(strSubstring4)) {
                                        strSubstring8 = str13;
                                        break;
                                    }
                                }
                                if (!TextUtils.isEmpty(strSubstring8)) {
                                    strSubstring8 = strSubstring8.substring(strSubstring8.indexOf(Constants.COLON_SEPARATOR), strSubstring8.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP));
                                }
                                g.a("UmcConfigUtil", "CERT:" + strSubstring8);
                                q.a("https://" + strSubstring3 + "/log/logReport", strSubstring8);
                            }
                            if (string12.contains("log1.cmpassport.com")) {
                                for (String str14 : strArrSplit4) {
                                    if (str14.contains("log1.cmpassport.com")) {
                                        strSubstring8 = str14;
                                        break;
                                    }
                                }
                                if (!TextUtils.isEmpty(strSubstring8)) {
                                    strSubstring8 = strSubstring8.substring(strSubstring8.indexOf(Constants.COLON_SEPARATOR), strSubstring8.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP));
                                }
                                g.a("UmcConfigUtil", "CERT:" + strSubstring8);
                                q.a("https://log1.cmpassport.com:9443/log/logReport", strSubstring8);
                            }
                            if (TextUtils.isEmpty(strSubstring2) || !strSubstring2.contains(Constants.COLON_SEPARATOR)) {
                                strSubstring5 = strSubstring2;
                            } else {
                                strSubstring5 = strSubstring2.substring(0, strSubstring2.indexOf(Constants.COLON_SEPARATOR));
                                g.a("UmcConfigUtil", "httpsHostWithoutPort:" + strSubstring5);
                            }
                            if (!TextUtils.isEmpty(strSubstring2) && string12.contains(strSubstring5)) {
                                for (String str15 : strArrSplit4) {
                                    if (!TextUtils.isEmpty(strSubstring2) && str15.contains(strSubstring5)) {
                                        strSubstring8 = str15;
                                        break;
                                    }
                                }
                                if (!TextUtils.isEmpty(strSubstring8)) {
                                    strSubstring8 = strSubstring8.substring(strSubstring8.indexOf(Constants.COLON_SEPARATOR), strSubstring8.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP));
                                }
                                g.a("UmcConfigUtil", "CERT:" + strSubstring8);
                                q.a("https://" + strSubstring2 + "/unisdk/", strSubstring8);
                            }
                            if (string12.contains("onekey1.cmpassport.com")) {
                                for (String str16 : strArrSplit4) {
                                    if (str16.contains("onekey1.cmpassport.com")) {
                                        strSubstring8 = str16;
                                        break;
                                    }
                                }
                                if (!TextUtils.isEmpty(strSubstring8)) {
                                    strSubstring8 = strSubstring8.substring(strSubstring8.indexOf(Constants.COLON_SEPARATOR), strSubstring8.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP));
                                }
                                g.a("UmcConfigUtil", "CERT:" + strSubstring8);
                                q.a("https://onekey1.cmpassport.com:443/unisdk/", strSubstring8);
                            }
                            if (TextUtils.isEmpty(strSubstring) || !strSubstring.contains(Constants.COLON_SEPARATOR)) {
                                strSubstring6 = strSubstring;
                            } else {
                                strSubstring6 = strSubstring.substring(0, strSubstring.indexOf(Constants.COLON_SEPARATOR));
                                g.a("UmcConfigUtil", "smsHttpsHostWithoutPort:" + strSubstring6);
                            }
                            if (!TextUtils.isEmpty(strSubstring) && string12.contains(strSubstring6)) {
                                for (String str17 : strArrSplit4) {
                                    if (!TextUtils.isEmpty(strSubstring) && str17.contains(strSubstring6)) {
                                        strSubstring8 = str17;
                                        break;
                                    }
                                }
                                if (!TextUtils.isEmpty(strSubstring8)) {
                                    strSubstring8 = strSubstring8.substring(strSubstring8.indexOf(Constants.COLON_SEPARATOR), strSubstring8.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP));
                                }
                                g.a("UmcConfigUtil", "CERT:" + strSubstring8);
                                q.a("https://" + strSubstring + "/unisdk/", strSubstring8);
                            }
                            if (string12.contains("smsks1.cmpassport.com")) {
                                for (String str18 : strArrSplit4) {
                                    if (str18.contains("smsks1.cmpassport.com")) {
                                        strSubstring8 = str18;
                                        break;
                                    }
                                }
                                if (!TextUtils.isEmpty(strSubstring8)) {
                                    strSubstring8 = strSubstring8.substring(strSubstring8.indexOf(Constants.COLON_SEPARATOR), strSubstring8.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP));
                                }
                                g.a("UmcConfigUtil", "CERT:" + strSubstring8);
                                q.a("https://smsks1.cmpassport.com:443/unisdk/", strSubstring8);
                            }
                        }
                        if (jSONObject2.has("CLOSE_CERT_VERIFY")) {
                            str = "CLOSE_CERT_VERIFY";
                            string = jSONObject2.getString("CLOSE_CERT_VERIFY");
                        } else {
                            str = "CLOSE_CERT_VERIFY";
                            string = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        }
                        q.a(str, string);
                        if (jSONObject2.has("CLOSE_FRIEND_WAPKS")) {
                            str2 = "CLOSE_FRIEND_WAPKS";
                            string2 = jSONObject2.getString("CLOSE_FRIEND_WAPKS");
                        } else {
                            str2 = "CLOSE_FRIEND_WAPKS";
                            string2 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        }
                        q.a(str2, string2);
                        if (jSONObject2.has("CLOSE_LOGS_VERSION")) {
                            str3 = "CLOSE_LOGS_VERSION";
                            string3 = jSONObject2.getString("CLOSE_LOGS_VERSION");
                        } else {
                            str3 = "CLOSE_LOGS_VERSION";
                            string3 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        }
                        q.a(str3, string3);
                        if (jSONObject2.has("LOGS_CONTROL")) {
                            String[] strArrSplit5 = jSONObject2.getString("LOGS_CONTROL").replace("h", "").split("&");
                            if (strArrSplit5.length > 0) {
                                q.a("maxFailedLogTimes", Integer.parseInt(strArrSplit5[0]));
                            }
                            if (1 < strArrSplit5.length) {
                                q.a("pauseTime", Integer.parseInt(strArrSplit5[1]));
                            }
                        } else {
                            q.a("maxFailedLogTimes", 0);
                            q.a("pauseTime", 0);
                        }
                        if (jSONObject2.has("CLOSE_IPV4_LIST")) {
                            str4 = "CLOSE_IPV4_LIST";
                            string4 = jSONObject2.getString("CLOSE_IPV4_LIST");
                        } else {
                            str4 = "CLOSE_IPV4_LIST";
                            string4 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        }
                        q.a(str4, string4);
                        if (jSONObject2.has("CLOSE_IPV6_LIST")) {
                            str5 = "CLOSE_IPV6_LIST";
                            string5 = jSONObject2.getString("CLOSE_IPV6_LIST");
                        } else {
                            str5 = "CLOSE_IPV6_LIST";
                            string5 = "1";
                        }
                        q.a(str5, string5);
                        if (jSONObject2.has("CLOSE_M001_SDKVERSION_LIST")) {
                            str6 = "CLOSE_M001_SDKVERSION_LIST";
                            string6 = jSONObject2.getString("CLOSE_M001_SDKVERSION_LIST");
                        } else {
                            str6 = "CLOSE_M001_SDKVERSION_LIST";
                            string6 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        }
                        q.a(str6, string6);
                        if (jSONObject2.has("CLOSE_M001_APPID_LIST")) {
                            str7 = "CLOSE_M001_APPID_LIST";
                            string7 = jSONObject2.getString("CLOSE_M001_APPID_LIST");
                        } else {
                            str7 = "CLOSE_M001_APPID_LIST";
                            string7 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        }
                        q.a(str7, string7);
                        if (jSONObject2.has("CLOSE_M003_SDKVERSION_LIST")) {
                            str8 = "CLOSE_M003_SDKVERSION_LIST";
                            string8 = jSONObject2.getString("CLOSE_M003_SDKVERSION_LIST");
                        } else {
                            str8 = "CLOSE_M003_SDKVERSION_LIST";
                            string8 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        }
                        q.a(str8, string8);
                        if (jSONObject2.has("CLOSE_M003_APPID_LIST")) {
                            str9 = "CLOSE_M003_APPID_LIST";
                            string9 = jSONObject2.getString("CLOSE_M003_APPID_LIST");
                        } else {
                            str9 = "CLOSE_M003_APPID_LIST";
                            string9 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        }
                        q.a(str9, string9);
                        if (jSONObject2.has("CLOSE_M005_SDKVERSION_LIST")) {
                            str10 = "CLOSE_M005_SDKVERSION_LIST";
                            string10 = jSONObject2.getString("CLOSE_M005_SDKVERSION_LIST");
                        } else {
                            str10 = "CLOSE_M005_SDKVERSION_LIST";
                            string10 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        }
                        q.a(str10, string10);
                        if (jSONObject2.has("CLOSE_M005_APPID_LIST")) {
                            q.a("CLOSE_M005_APPID_LIST", jSONObject2.getString("CLOSE_M005_APPID_LIST"));
                        } else {
                            q.a("CLOSE_M005_APPID_LIST", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean b() {
        boolean zEquals;
        synchronized (z.class) {
            try {
                try {
                    zEquals = "1".equals(q.b("CLOSE_IPV4_LIST", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT));
                } catch (Exception unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zEquals;
    }

    public static boolean c() {
        boolean zEquals;
        synchronized (z.class) {
            try {
                try {
                    zEquals = "1".equals(q.b("CLOSE_IPV6_LIST", "1"));
                } catch (Exception unused) {
                    return true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zEquals;
    }

    public static boolean d() {
        boolean z;
        synchronized (z.class) {
            try {
                try {
                    z = "1".equals(q.b("CLOSE_M001_SDKVERSION_LIST", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) || "1".equals(q.b("CLOSE_M001_APPID_LIST", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT));
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static boolean e() {
        boolean z;
        synchronized (z.class) {
            try {
                try {
                    z = "1".equals(q.b("CLOSE_M003_SDKVERSION_LIST", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) || "1".equals(q.b("CLOSE_M003_APPID_LIST", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT));
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static boolean f() {
        boolean z;
        synchronized (z.class) {
            try {
                try {
                    z = "1".equals(q.b("CLOSE_M005_SDKVERSION_LIST", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) || "1".equals(q.b("CLOSE_M005_APPID_LIST", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT));
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static String g() {
        String str;
        synchronized (z.class) {
            try {
                try {
                    String strB = q.b("httpHost", (String) null);
                    if (TextUtils.isEmpty(strB)) {
                        str = "http://www.cmpassport.com/unisdk/";
                    } else {
                        str = "http://" + strB + "/unisdk/";
                    }
                } catch (Exception e) {
                    g.a("UmcConfigUtil", "http:" + e.toString());
                    return "http://www.cmpassport.com/unisdk/";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static String h() {
        String str;
        synchronized (z.class) {
            try {
                try {
                    String strB = q.b("httpsHost", (String) null);
                    if (TextUtils.isEmpty(strB)) {
                        str = "https://onekey1.cmpassport.com:443/unisdk/";
                    } else {
                        str = "https://" + strB + "/unisdk/";
                    }
                } catch (Exception e) {
                    g.a("UmcConfigUtil", "https:" + e.toString());
                    return "https://onekey1.cmpassport.com:443/unisdk/";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static String i() {
        String str;
        synchronized (z.class) {
            try {
                try {
                    String strB = q.b("logHost", "");
                    if (TextUtils.isEmpty(strB)) {
                        str = "https://log1.cmpassport.com:9443/log/logReport";
                    } else {
                        str = "https://" + strB + "/log/logReport";
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return "https://log1.cmpassport.com:9443/log/logReport";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static String j() {
        String str;
        synchronized (z.class) {
            try {
                try {
                    String strB = q.b("smsHost", "");
                    if (TextUtils.isEmpty(strB)) {
                        str = "https://smsks1.cmpassport.com:443/unisdk/";
                    } else {
                        str = "https://" + strB + "/unisdk/";
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return "https://smsks1.cmpassport.com:443/unisdk/";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static boolean k() {
        boolean zEquals;
        synchronized (z.class) {
            try {
                try {
                    zEquals = "1".equals(q.b("CLOSE_CERT_VERIFY", "1"));
                } catch (Exception e) {
                    g.a("UmcConfigUtil", "isCloseCert:" + e.toString());
                    return true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zEquals;
    }

    public static boolean l() {
        boolean zContains;
        synchronized (z.class) {
            try {
                try {
                    zContains = q.b("CLOSE_FRIEND_WAPKS", "").contains("CU");
                } catch (Exception e) {
                    g.a("UmcConfigUtil", "isCloseCUCCWork:" + e.toString());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContains;
    }

    public static boolean m() {
        boolean zContains;
        synchronized (z.class) {
            try {
                try {
                    zContains = q.b("CLOSE_FRIEND_WAPKS", "").contains("CT");
                } catch (Exception unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContains;
    }

    public static boolean n() {
        boolean zEquals;
        synchronized (z.class) {
            try {
                try {
                    zEquals = "1".equals(q.b("CLOSE_LOGS_VERSION", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT));
                } catch (Exception unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zEquals;
    }

    public static int o() {
        int iB;
        synchronized (z.class) {
            iB = q.b("maxFailedLogTimes", 0);
        }
        return iB;
    }

    public static int p() {
        int iB;
        synchronized (z.class) {
            iB = q.b("pauseTime", 0) * 60 * 60 * 1000;
        }
        return iB;
    }
}
