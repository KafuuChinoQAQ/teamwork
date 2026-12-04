package com.cmic.sso.sdk.utils;

import android.content.Context;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.coloros.mcssdk.mode.CommandMessage;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.cert.CertPathValidatorException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Network f2751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2752b;
    private String c = "";
    private int d = 1;
    private String e = null;
    private Bundle f;

    public interface a {
        void a(String str, String str2);

        void a(String str, String str2, String str3);
    }

    private void a(com.cmic.sso.sdk.b.a.e eVar, Bundle bundle) {
        String strA = aa.a(true);
        String strB = aa.b(true);
        bundle.putString("ipv4_list", strA);
        bundle.putString("ipv6_list", strB);
        com.cmic.sso.sdk.b.a.e.a aVarB = eVar.b();
        if (!bundle.getBoolean("isCloseIpv4", false)) {
            aVarB.a(strA);
        }
        if (!bundle.getBoolean("isCloseIpv6", true)) {
            aVarB.b(strB);
        }
        aVarB.v(aVarB.w(bundle.getString("appkey")));
        eVar.a(aVarB);
    }

    private void a(String str, int i, a aVar, HttpURLConnection httpURLConnection, Network network, String str2, String str3, String str4) throws Throwable {
        String str5;
        String str6;
        String str7;
        Bundle bundle;
        String str8;
        String str9;
        try {
            if (i == 302 || i == 301) {
                String string = this.f.getString("interfacecode", "");
                this.f.putString("interfacecode", string + String.valueOf(i) + ";");
                String headerField = httpURLConnection.getHeaderField("Location");
                g.b("HttpUtils", "Location head =" + headerField);
                if (this.e == null) {
                    this.e = httpURLConnection.getHeaderField("pplocation");
                }
                if (!TextUtils.isEmpty(headerField) && this.e != null) {
                    String string2 = this.f.getString("interfacetype", "");
                    if ("2".equals(this.f.getString("operatorType", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT))) {
                        bundle = this.f;
                        str8 = "interfacetype";
                        str9 = string2 + "getUnicomMobile;";
                    } else {
                        bundle = this.f;
                        str8 = "interfacetype";
                        str9 = string2 + "getTelecomMobile;";
                    }
                    bundle.putString(str8, str9);
                    a(headerField, "", aVar, network, "POST");
                    return;
                }
                str5 = "200021";
                str6 = "数据解析异常";
                str7 = this.c;
            } else if (i != 200) {
                g.a("HttpUtils", "http response code is not 200 ---" + i);
                this.d = this.d + 1;
                if (this.d <= 3 && (!j.a(this.f2752b) || str3.contains("logReport"))) {
                    a(str3, str2, aVar, network, str4);
                    return;
                }
                if (i == 0) {
                    str5 = i + "";
                    str6 = "请求出错";
                    str7 = this.c;
                } else if (i == Integer.valueOf("200050").intValue()) {
                    str5 = "200050";
                    str6 = "EOF异常";
                    str7 = this.c;
                } else if (i == Integer.valueOf("200072").intValue()) {
                    str5 = "200072";
                    str6 = "ca根证书校验失败";
                    str7 = this.c;
                } else {
                    if (i == Integer.valueOf("102507").intValue()) {
                        aVar.a(i + "", str, this.c);
                        return;
                    }
                    str5 = "200028";
                    str6 = TextUtils.isEmpty(str) ? "网络异常" : str;
                    str7 = this.c;
                }
            } else {
                if (TextUtils.isEmpty(this.e)) {
                    aVar.a(str, this.c);
                    return;
                }
                try {
                    g.c("HttpUtils", "异网取号结果 = " + str);
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("result", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                    String string3 = this.f.getString("interfacecode", "");
                    this.f.putString("interfacecode", string3 + strOptString + ";");
                    if (TextUtils.isEmpty(jSONObject.getString("result")) || !com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(jSONObject.getString("result"))) {
                        aVar.a("200039", "取号接口失败", this.c);
                    } else {
                        g.c("HttpUtils", "pplocation=" + this.e);
                        String strSubstring = this.e.substring(this.e.indexOf("?") + 1);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(strSubstring.split("=")[0], strSubstring.split("=")[1]);
                        jSONObject2.put("data", str);
                        this.e = this.e.substring(1, this.e.lastIndexOf("?"));
                        String str10 = "http://www.cmpassport.com/unisdk/" + this.e;
                        String string4 = this.f.getString("interfacetype", "");
                        this.f.putString("interfacetype", string4 + "getNewTelecomPhoneNumberNotify;");
                        this.e = null;
                        g.c("HttpUtils", "location" + str10);
                        a(str10, jSONObject2.toString(), aVar, network, "POST");
                    }
                    return;
                } catch (JSONException e) {
                    com.cmic.sso.sdk.c.a.f2734a.add(e);
                    str5 = "200039";
                    str6 = "取号接口失败";
                    str7 = this.c;
                }
            }
            aVar.a(str5, str6, str7);
        } catch (Exception e2) {
            com.cmic.sso.sdk.c.a.f2734a.add(e2);
            if (TextUtils.isEmpty(str)) {
                str = "网络异常";
            }
            aVar.a("200028", str, this.c);
        }
    }

    private <T extends com.cmic.sso.sdk.b.a.h> void a(String str, T t, a aVar, String str2) throws Throwable {
        String string;
        Network network;
        g.b("HttpUtils", "in  wifiNetwork");
        ac acVarA = ac.a((Context) null);
        int i = 0;
        if (Build.VERSION.SDK_INT >= 21) {
            this.f2751a = null;
            acVarA.a(new ac.a() { // from class: com.cmic.sso.sdk.utils.d.1
                @Override // com.cmic.sso.sdk.utils.ac.a
                public void a(Network network2) {
                    d.this.f2751a = network2;
                    g.b("HttpUtils", "onAvailable");
                }
            });
            while (this.f2751a == null) {
                i++;
                SystemClock.sleep(50L);
                g.b("HttpUtils", "waiting for newtwork");
                if (i > 60) {
                    aVar.a("200024", "数据网络切换失败", this.c);
                    return;
                }
            }
            this.c = x.a();
            if (str.contains("getPrePhonescrip")) {
                a((com.cmic.sso.sdk.b.a.e) t, this.f);
            }
            string = t.a().toString();
            network = this.f2751a;
            a(str, string, aVar, network, str2);
        }
        ac.f2745a.startUsingNetworkFeature(0, "enableHIPRI");
        while (i < 30) {
            try {
                if (ac.f2745a.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                    break;
                }
                Thread.sleep(1000L);
                i++;
            } catch (InterruptedException e) {
                com.cmic.sso.sdk.c.a.f2734a.add(e);
                g.a("HttpUtils", "check hipri failed");
            }
        }
        boolean zRequestRouteToHost = ac.f2745a.requestRouteToHost(5, ac.a(ac.b(str)));
        g.a("HttpUtils", "切换数据网络结果 >>> " + zRequestRouteToHost);
        if (!zRequestRouteToHost) {
            g.a("HttpUtils", "切换网络失败or无数据网络");
            aVar.a("200024", "数据网络切换失败", this.c);
            return;
        }
        g.a("HttpUtils", "切换网络成功");
        this.c = x.a();
        if (str.contains("getPrePhonescrip")) {
            a((com.cmic.sso.sdk.b.a.e) t, this.f);
        }
        string = t.a().toString();
        network = null;
        a(str, string, aVar, network, str2);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x023f A[Catch: IOException -> 0x023b, TRY_LEAVE, TryCatch #10 {IOException -> 0x023b, blocks: (B:103:0x0237, B:107:0x023f), top: B:123:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x021d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0237 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ad A[Catch: all -> 0x0232, TryCatch #0 {all -> 0x0232, blocks: (B:72:0x01a1, B:74:0x01ad, B:77:0x01d3, B:79:0x01d7, B:90:0x0218, B:76:0x01b1), top: B:112:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1 A[Catch: all -> 0x0232, TryCatch #0 {all -> 0x0232, blocks: (B:72:0x01a1, B:74:0x01ad, B:77:0x01d3, B:79:0x01d7, B:90:0x0218, B:76:0x01b1), top: B:112:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d7 A[Catch: all -> 0x0232, TRY_LEAVE, TryCatch #0 {all -> 0x0232, blocks: (B:72:0x01a1, B:74:0x01ad, B:77:0x01d3, B:79:0x01d7, B:90:0x0218, B:76:0x01b1), top: B:112:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01fc A[Catch: IOException -> 0x01f8, TRY_LEAVE, TryCatch #1 {IOException -> 0x01f8, blocks: (B:81:0x01f4, B:85:0x01fc), top: B:113:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0209  */
    /* JADX WARN: Code duplicated, block: B:96:0x0225 A[Catch: IOException -> 0x0221, TRY_LEAVE, TryCatch #5 {IOException -> 0x0221, blocks: (B:92:0x021d, B:96:0x0225), top: B:117:0x021d }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private void a(String str, String str2, a aVar, Network network, String str3) throws Throwable {
        DataOutputStream dataOutputStream;
        BufferedReader bufferedReader;
        DataOutputStream dataOutputStream2;
        Throwable th;
        HttpURLConnection httpURLConnection;
        String str4;
        String str5;
        if (j.a(this.f2752b) && !str.contains("logReport") && !str.contains("Config")) {
            return;
        }
        try {
            try {
                g.a("HttpUtils", "try " + this.d + " http reqeust, url: " + str);
                URL url = new URL(str);
                if (Build.VERSION.SDK_INT < 21 || network == null) {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    str4 = "HttpUtils";
                    str5 = "is network null?为空";
                } else {
                    httpURLConnection = (HttpURLConnection) network.openConnection(url);
                    str4 = "HttpUtils";
                    str5 = "is network null?不为空";
                }
                g.c(str4, str5);
                HttpURLConnection httpURLConnection2 = httpURLConnection;
                if (str.startsWith("https")) {
                    a((HttpsURLConnection) httpURLConnection2, this.f, str);
                }
                httpURLConnection2.setConnectTimeout(15000);
                httpURLConnection2.setReadTimeout(19000);
                httpURLConnection2.addRequestProperty("traceId", this.f2752b);
                if (this.f != null) {
                    httpURLConnection2.addRequestProperty("appid", this.f.getString("appid", ""));
                    httpURLConnection2.addRequestProperty("interfaceVersion", this.f.getString("interfaceVersion", ""));
                }
                httpURLConnection2.addRequestProperty(CommandMessage.SDK_VERSION, AuthnHelper.SDK_VERSION);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                if (str.contains("preGetMobile")) {
                    httpURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                }
                if (str.contains("getPrePhonescrip")) {
                    httpURLConnection2.setRequestProperty("defendEOF", "1");
                }
                httpURLConnection2.setRequestProperty("Charset", "UTF-8");
                httpURLConnection2.setDoInput(true);
                httpURLConnection2.setInstanceFollowRedirects(false);
                if (str3.equals("POST")) {
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setDoOutput(true);
                    dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                    try {
                        byte[] bytes = str2.getBytes("UTF-8");
                        dataOutputStream.write(bytes, 0, bytes.length);
                        dataOutputStream.flush();
                    } catch (Exception e) {
                        e = e;
                        bufferedReader = null;
                        dataOutputStream2 = dataOutputStream;
                        try {
                            e.printStackTrace();
                            com.cmic.sso.sdk.c.a.f2734a.add(e);
                            if (e instanceof SSLHandshakeException) {
                                this.f.putBoolean("isNeedToGetCert", true);
                                a(null, Integer.valueOf("200072").intValue(), aVar, null, network, str2, str, str3);
                            } else {
                                this.f.putBoolean("isNeedToGetCert", true);
                                a(null, Integer.valueOf("200072").intValue(), aVar, null, network, str2, str, str3);
                            }
                            if (e instanceof EOFException) {
                                a(null, Integer.valueOf("200050").intValue(), aVar, null, network, str2, str, str3);
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e2) {
                                        com.cmic.sso.sdk.c.a.f2734a.add(e2);
                                        e2.printStackTrace();
                                        return;
                                    }
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                    return;
                                }
                                return;
                            }
                            a(null, -1, aVar, null, network, str2, str, str3);
                            if (dataOutputStream2 != null) {
                                try {
                                    dataOutputStream2.close();
                                } catch (IOException e3) {
                                    com.cmic.sso.sdk.c.a.f2734a.add(e3);
                                    e3.printStackTrace();
                                    return;
                                }
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream = dataOutputStream2;
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e4) {
                                    com.cmic.sso.sdk.c.a.f2734a.add(e4);
                                    e4.printStackTrace();
                                    throw th;
                                }
                            }
                            if (bufferedReader == null) {
                                throw th;
                            }
                            bufferedReader.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                        th = th;
                        if (dataOutputStream != null) {
                            dataOutputStream.close();
                        }
                        if (bufferedReader == null) {
                            throw th;
                        }
                        bufferedReader.close();
                        throw th;
                    }
                } else {
                    try {
                        if (str3.equals("GET")) {
                            httpURLConnection2.setRequestMethod("GET");
                        }
                        dataOutputStream = null;
                    } catch (Exception e5) {
                        e = e5;
                        dataOutputStream2 = null;
                        bufferedReader = null;
                        e.printStackTrace();
                        com.cmic.sso.sdk.c.a.f2734a.add(e);
                        if ((e instanceof SSLHandshakeException) || (e instanceof CertPathValidatorException)) {
                            this.f.putBoolean("isNeedToGetCert", true);
                            a(null, Integer.valueOf("200072").intValue(), aVar, null, network, str2, str, str3);
                        }
                        if (e instanceof EOFException) {
                            a(null, Integer.valueOf("200050").intValue(), aVar, null, network, str2, str, str3);
                            if (dataOutputStream2 != null) {
                                dataOutputStream2.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                                return;
                            }
                            return;
                        }
                        a(null, -1, aVar, null, network, str2, str, str3);
                        if (dataOutputStream2 != null) {
                            dataOutputStream2.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                    }
                }
                int responseCode = httpURLConnection2.getResponseCode();
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
                try {
                    StringBuilder sb = new StringBuilder("");
                    while (true) {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(new String(line.getBytes(), "utf-8"));
                        }
                    }
                    String string = sb.toString();
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e6) {
                            com.cmic.sso.sdk.c.a.f2734a.add(e6);
                            e6.printStackTrace();
                        }
                    }
                    bufferedReader2.close();
                    a(string, responseCode, aVar, httpURLConnection2, network, str2, str, str3);
                } catch (Exception e7) {
                    e = e7;
                    dataOutputStream2 = dataOutputStream;
                    bufferedReader = bufferedReader2;
                    e.printStackTrace();
                    com.cmic.sso.sdk.c.a.f2734a.add(e);
                    if (e instanceof SSLHandshakeException) {
                        this.f.putBoolean("isNeedToGetCert", true);
                        a(null, Integer.valueOf("200072").intValue(), aVar, null, network, str2, str, str3);
                    } else {
                        this.f.putBoolean("isNeedToGetCert", true);
                        a(null, Integer.valueOf("200072").intValue(), aVar, null, network, str2, str, str3);
                    }
                    if (e instanceof EOFException) {
                        a(null, Integer.valueOf("200050").intValue(), aVar, null, network, str2, str, str3);
                        if (dataOutputStream2 != null) {
                            dataOutputStream2.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                            return;
                        }
                        return;
                    }
                    a(null, -1, aVar, null, network, str2, str, str3);
                    if (dataOutputStream2 != null) {
                        dataOutputStream2.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = bufferedReader2;
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (bufferedReader == null) {
                        throw th;
                    }
                    bufferedReader.close();
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                dataOutputStream = null;
                bufferedReader = null;
            }
        } catch (Exception e8) {
            e = e8;
        }
    }

    private static void a(HttpsURLConnection httpsURLConnection, Bundle bundle, String str) {
        if (bundle.getBoolean("CLOSE_CERT_VERIFY", true) || str.contains("https://config.cmpassport.com/client/uniConfig")) {
            return;
        }
        httpsURLConnection.setSSLSocketFactory(new com.cmic.sso.sdk.b.c.a(bundle).a().getSocketFactory());
    }

    public <T extends com.cmic.sso.sdk.b.a.h> void a(String str, T t, boolean z, a aVar, String str2, String str3, Bundle bundle) throws Throwable {
        this.f = bundle;
        this.f2752b = str3;
        if (!j.a(str3) || str.contains("logReport") || str.contains("Config")) {
            g.c("HttpUtils", "使用wifi下取号？？？？？？？" + z);
            if (z) {
                a(str, t, aVar, str2);
                return;
            }
            if (str.contains("getPrePhonescrip")) {
                a((com.cmic.sso.sdk.b.a.e) t, bundle);
            }
            a(str, t.a().toString(), aVar, null, str2);
        }
    }
}
