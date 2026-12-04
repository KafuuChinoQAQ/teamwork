package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.i.m;
import com.alipay.sdk.i.o;
import com.coloros.mcssdk.mode.Message;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PayTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Object f1131a = com.alipay.sdk.i.f.class;
    private static long h = 0;
    private static long j = -1;
    private com.alipay.sdk.widget.a aBe;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f1132b;
    private String d = "wappaygw.alipay.com/service/rest.htm";
    private String e = "mclient.alipay.com/service/rest.htm";
    private String f = "mclient.alipay.com/home/exterfaceAssign.htm";
    private Map<String, a> g = new HashMap();

    public String getVersion() {
        return "15.6.4";
    }

    public PayTask(Activity activity) {
        this.f1132b = activity;
        com.alipay.sdk.g.b.uh().a(this.f1132b, com.alipay.sdk.b.c.ue());
        com.alipay.sdk.app.a.a.a(activity);
        this.aBe = new com.alipay.sdk.widget.a(activity, "去支付宝付款");
    }

    public synchronized String pay(String str, boolean z) {
        String strA;
        if (b()) {
            return k.d();
        }
        if (z) {
            showLoading();
        }
        if (str.contains("payment_inst=")) {
            String strSubstring = str.substring(str.indexOf("payment_inst=") + 13);
            int iIndexOf = strSubstring.indexOf(38);
            if (iIndexOf > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            j.a(strSubstring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            j.a("");
        }
        if (str.contains("service=alipay.acquire.mr.ord.createandpay")) {
            com.alipay.sdk.a.a.s = true;
        }
        if (com.alipay.sdk.a.a.s) {
            if (str.startsWith("https://wappaygw.alipay.com/home/exterfaceAssign.htm?")) {
                str = str.substring(str.indexOf("https://wappaygw.alipay.com/home/exterfaceAssign.htm?") + 53);
            } else if (str.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm?")) {
                str = str.substring(str.indexOf("https://mclient.alipay.com/home/exterfaceAssign.htm?") + 52);
            }
        }
        try {
            try {
                strA = a(str);
                com.alipay.sdk.i.j.a(this.f1132b.getApplicationContext(), strA);
                com.alipay.sdk.b.a.ud().a(this.f1132b.getApplicationContext());
                dismissLoading();
                com.alipay.sdk.app.a.a.b(this.f1132b.getApplicationContext(), str);
            } catch (Throwable th) {
                String strC = k.c();
                com.alipay.sdk.i.d.a(th);
                com.alipay.sdk.b.a.ud().a(this.f1132b.getApplicationContext());
                dismissLoading();
                com.alipay.sdk.app.a.a.b(this.f1132b.getApplicationContext(), str);
                strA = strC;
            }
            return strA;
        } catch (Throwable th2) {
            com.alipay.sdk.b.a.ud().a(this.f1132b.getApplicationContext());
            dismissLoading();
            com.alipay.sdk.app.a.a.b(this.f1132b.getApplicationContext(), str);
            throw th2;
        }
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        return m.aJ(pay(str, z));
    }

    public synchronized String fetchTradeToken() {
        return com.alipay.sdk.i.j.a(this.f1132b.getApplicationContext());
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String strFetchOrderInfoFromH5PayUrl;
        strFetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl)) {
            new Thread(new h(this, strFetchOrderInfoFromH5PayUrl, z, h5PayCallback)).start();
        }
        return !TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041 A[Catch: all -> 0x04ca, Throwable -> 0x04cd, TryCatch #0 {Throwable -> 0x04cd, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0028, B:15:0x00ac, B:17:0x00c5, B:24:0x0149, B:26:0x0162, B:40:0x01ed, B:42:0x0203, B:44:0x0211, B:46:0x023a, B:48:0x0271, B:58:0x02a6, B:64:0x02e7, B:51:0x0282, B:53:0x0288, B:55:0x0296, B:67:0x0354, B:69:0x035c, B:71:0x0362, B:74:0x036c, B:76:0x0376, B:78:0x0386, B:82:0x03eb, B:86:0x03fe, B:90:0x0411, B:92:0x0451, B:94:0x0457, B:96:0x045d, B:99:0x049c, B:28:0x017b, B:30:0x0183, B:32:0x018b, B:39:0x01ea, B:19:0x00de, B:21:0x0106, B:10:0x0041, B:12:0x0069), top: B:112:0x0005, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x0069 A[Catch: all -> 0x04ca, Throwable -> 0x04cd, TRY_LEAVE, TryCatch #0 {Throwable -> 0x04cd, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0028, B:15:0x00ac, B:17:0x00c5, B:24:0x0149, B:26:0x0162, B:40:0x01ed, B:42:0x0203, B:44:0x0211, B:46:0x023a, B:48:0x0271, B:58:0x02a6, B:64:0x02e7, B:51:0x0282, B:53:0x0288, B:55:0x0296, B:67:0x0354, B:69:0x035c, B:71:0x0362, B:74:0x036c, B:76:0x0376, B:78:0x0386, B:82:0x03eb, B:86:0x03fe, B:90:0x0411, B:92:0x0451, B:94:0x0457, B:96:0x045d, B:99:0x049c, B:28:0x017b, B:30:0x0183, B:32:0x018b, B:39:0x01ea, B:19:0x00de, B:21:0x0106, B:10:0x0041, B:12:0x0069), top: B:112:0x0005, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00de A[Catch: all -> 0x04ca, Throwable -> 0x04cd, TryCatch #0 {Throwable -> 0x04cd, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0028, B:15:0x00ac, B:17:0x00c5, B:24:0x0149, B:26:0x0162, B:40:0x01ed, B:42:0x0203, B:44:0x0211, B:46:0x023a, B:48:0x0271, B:58:0x02a6, B:64:0x02e7, B:51:0x0282, B:53:0x0288, B:55:0x0296, B:67:0x0354, B:69:0x035c, B:71:0x0362, B:74:0x036c, B:76:0x0376, B:78:0x0386, B:82:0x03eb, B:86:0x03fe, B:90:0x0411, B:92:0x0451, B:94:0x0457, B:96:0x045d, B:99:0x049c, B:28:0x017b, B:30:0x0183, B:32:0x018b, B:39:0x01ea, B:19:0x00de, B:21:0x0106, B:10:0x0041, B:12:0x0069), top: B:112:0x0005, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0106 A[Catch: all -> 0x04ca, Throwable -> 0x04cd, TRY_LEAVE, TryCatch #0 {Throwable -> 0x04cd, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0028, B:15:0x00ac, B:17:0x00c5, B:24:0x0149, B:26:0x0162, B:40:0x01ed, B:42:0x0203, B:44:0x0211, B:46:0x023a, B:48:0x0271, B:58:0x02a6, B:64:0x02e7, B:51:0x0282, B:53:0x0288, B:55:0x0296, B:67:0x0354, B:69:0x035c, B:71:0x0362, B:74:0x036c, B:76:0x0376, B:78:0x0386, B:82:0x03eb, B:86:0x03fe, B:90:0x0411, B:92:0x0451, B:94:0x0457, B:96:0x045d, B:99:0x049c, B:28:0x017b, B:30:0x0183, B:32:0x018b, B:39:0x01ea, B:19:0x00de, B:21:0x0106, B:10:0x0041, B:12:0x0069), top: B:112:0x0005, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x017b A[Catch: all -> 0x04ca, Throwable -> 0x04cd, TryCatch #0 {Throwable -> 0x04cd, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0028, B:15:0x00ac, B:17:0x00c5, B:24:0x0149, B:26:0x0162, B:40:0x01ed, B:42:0x0203, B:44:0x0211, B:46:0x023a, B:48:0x0271, B:58:0x02a6, B:64:0x02e7, B:51:0x0282, B:53:0x0288, B:55:0x0296, B:67:0x0354, B:69:0x035c, B:71:0x0362, B:74:0x036c, B:76:0x0376, B:78:0x0386, B:82:0x03eb, B:86:0x03fe, B:90:0x0411, B:92:0x0451, B:94:0x0457, B:96:0x045d, B:99:0x049c, B:28:0x017b, B:30:0x0183, B:32:0x018b, B:39:0x01ea, B:19:0x00de, B:21:0x0106, B:10:0x0041, B:12:0x0069), top: B:112:0x0005, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x018b A[Catch: all -> 0x04ca, Throwable -> 0x04cd, TRY_LEAVE, TryCatch #0 {Throwable -> 0x04cd, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0028, B:15:0x00ac, B:17:0x00c5, B:24:0x0149, B:26:0x0162, B:40:0x01ed, B:42:0x0203, B:44:0x0211, B:46:0x023a, B:48:0x0271, B:58:0x02a6, B:64:0x02e7, B:51:0x0282, B:53:0x0288, B:55:0x0296, B:67:0x0354, B:69:0x035c, B:71:0x0362, B:74:0x036c, B:76:0x0376, B:78:0x0386, B:82:0x03eb, B:86:0x03fe, B:90:0x0411, B:92:0x0451, B:94:0x0457, B:96:0x045d, B:99:0x049c, B:28:0x017b, B:30:0x0183, B:32:0x018b, B:39:0x01ea, B:19:0x00de, B:21:0x0106, B:10:0x0041, B:12:0x0069), top: B:112:0x0005, outer: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:10:0x0041, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x0069, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x00de, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0106, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x018b, please report this as an issue */
    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        String strTrim;
        String strTrim2;
        try {
            if (!TextUtils.isEmpty(str)) {
                String strTrim3 = str.trim();
                if (strTrim3.startsWith("https://" + this.d)) {
                    strTrim = strTrim3.replaceFirst("(http|https)://" + this.d + "\\?", "").trim();
                    if (!TextUtils.isEmpty(strTrim)) {
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + o.a("<request_token>", "</request_token>", o.aK(strTrim).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative") + "\"";
                    }
                } else {
                    if (strTrim3.startsWith("http://" + this.d)) {
                        strTrim = strTrim3.replaceFirst("(http|https)://" + this.d + "\\?", "").trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            return "_input_charset=\"utf-8\"&ordertoken=\"" + o.a("<request_token>", "</request_token>", o.aK(strTrim).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative") + "\"";
                        }
                    }
                }
                if (strTrim3.startsWith("https://" + this.e)) {
                    strTrim2 = strTrim3.replaceFirst("(http|https)://" + this.e + "\\?", "").trim();
                    if (!TextUtils.isEmpty(strTrim2)) {
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + o.a("<request_token>", "</request_token>", o.aK(strTrim2).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative") + "\"";
                    }
                } else {
                    if (strTrim3.startsWith("http://" + this.e)) {
                        strTrim2 = strTrim3.replaceFirst("(http|https)://" + this.e + "\\?", "").trim();
                        if (!TextUtils.isEmpty(strTrim2)) {
                            return "_input_charset=\"utf-8\"&ordertoken=\"" + o.a("<request_token>", "</request_token>", o.aK(strTrim2).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative") + "\"";
                        }
                    }
                }
                if (!strTrim3.startsWith("https://" + this.f)) {
                    if (strTrim3.startsWith("http://" + this.f)) {
                        if (!strTrim3.contains("alipay.wap.create.direct.pay.by.user") || strTrim3.contains("create_forex_trade_wap")) {
                            if (!TextUtils.isEmpty(strTrim3.replaceFirst("(http|https)://" + this.f + "\\?", "").trim())) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
                                    jSONObject.put("bizcontext", new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative"));
                                    return "new_external_info==" + jSONObject.toString();
                                } catch (Throwable th) {
                                    com.alipay.sdk.i.d.a(th);
                                }
                            }
                        }
                    }
                } else if (!strTrim3.contains("alipay.wap.create.direct.pay.by.user")) {
                    if (!TextUtils.isEmpty(strTrim3.replaceFirst("(http|https)://" + this.f + "\\?", "").trim())) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
                        jSONObject2.put("bizcontext", new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative"));
                        return "new_external_info==" + jSONObject2.toString();
                    }
                } else {
                    if (!TextUtils.isEmpty(strTrim3.replaceFirst("(http|https)://" + this.f + "\\?", "").trim())) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
                        jSONObject3.put("bizcontext", new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative"));
                        return "new_external_info==" + jSONObject3.toString();
                    }
                }
                h hVar = null;
                if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String strA = o.a("?", "", str);
                    if (!TextUtils.isEmpty(strA)) {
                        Map<String, String> mapAK = o.aK(strA);
                        StringBuilder sb = new StringBuilder();
                        if (a(false, true, "trade_no", sb, mapAK, "trade_no", "alipay_trade_no")) {
                            a(true, false, "pay_phase_id", sb, mapAK, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str2 = mapAK.get(ConstantCucc.APP_NAME);
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(mapAK.get("cid"))) {
                                str2 = "ali1688";
                            } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(mapAK.get("sid")) || !TextUtils.isEmpty(mapAK.get("s_id")))) {
                                str2 = "tb";
                            }
                            sb.append("&app_name=\"" + str2 + "\"");
                            if (!a(true, true, "extern_token", sb, mapAK, "extern_token", "cid", "sid", "s_id")) {
                                return "";
                            }
                            a(true, false, "appenv", sb, mapAK, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            a aVar = new a(this, hVar);
                            aVar.a(mapAK.get("return_url"));
                            aVar.c(mapAK.get("show_url"));
                            aVar.b(mapAK.get("pay_order_id"));
                            String str3 = sb.toString() + "&bizcontext=\"" + new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative") + "\"";
                            this.g.put(str3, aVar);
                            return str3;
                        }
                    }
                }
                if (!strTrim3.contains("mclient.alipay.com/cashier/mobilepay.htm") && (!com.alipay.sdk.app.a.uc() || !strTrim3.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    if (com.alipay.sdk.b.a.ud().c() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(strTrim3).find()) {
                        Uri uri = Uri.parse(strTrim3);
                        String queryParameter = uri.getQueryParameter("return_url");
                        String queryParameter2 = uri.getQueryParameter("show_url");
                        String queryParameter3 = uri.getQueryParameter("pay_order_id");
                        String strA2 = a(uri.getQueryParameter("trade_nos"), uri.getQueryParameter("alipay_trade_no"));
                        String strA3 = a(uri.getQueryParameter("payPhaseId"), uri.getQueryParameter("pay_phase_id"), uri.getQueryParameter("out_relation_id"));
                        String[] strArr = new String[4];
                        strArr[0] = uri.getQueryParameter(ConstantCucc.APP_NAME);
                        strArr[1] = !TextUtils.isEmpty(uri.getQueryParameter("cid")) ? "ali1688" : "";
                        strArr[2] = !TextUtils.isEmpty(uri.getQueryParameter("sid")) ? "tb" : "";
                        strArr[3] = !TextUtils.isEmpty(uri.getQueryParameter("s_id")) ? "tb" : "";
                        String strA4 = a(strArr);
                        String strA5 = a(uri.getQueryParameter("extern_token"), uri.getQueryParameter("cid"), uri.getQueryParameter("sid"), uri.getQueryParameter("s_id"));
                        String strA6 = a(uri.getQueryParameter("appenv"));
                        if (!TextUtils.isEmpty(strA2) && !TextUtils.isEmpty(strA4) && !TextUtils.isEmpty(strA5)) {
                            String str4 = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", strA2, strA3, strA4, strA5, strA6, new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative"));
                            a aVar2 = new a(this, null);
                            aVar2.a(queryParameter);
                            aVar2.c(queryParameter2);
                            aVar2.b(queryParameter3);
                            aVar2.d(strA2);
                            this.g.put(str4, aVar2);
                            return str4;
                        }
                    }
                }
                String strA7 = new com.alipay.sdk.g.a(this.f1132b).a("sc", "h5tonative");
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, strTrim3);
                jSONObject4.put("bizcontext", strA7);
                return String.format("new_external_info==%s", jSONObject4.toString());
            }
        } catch (Throwable th2) {
            com.alipay.sdk.i.d.a(th2);
        }
        return "";
    }

    private static final String a(String... strArr) {
        if (strArr == null) {
            return "";
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        try {
            com.alipay.sdk.g.b.uh().a(context, com.alipay.sdk.b.c.ue());
            long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (jElapsedRealtime - h < com.alipay.sdk.b.a.ud().e()) {
                return false;
            }
            h = jElapsedRealtime;
            com.alipay.sdk.b.a.ud().a(context.getApplicationContext());
            return true;
        } catch (Exception e) {
            com.alipay.sdk.i.d.a(e);
            return false;
        }
        throw th;
    }

    private class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1133b;
        private String c;
        private String d;
        private String e;

        private a() {
            this.f1133b = "";
            this.c = "";
            this.d = "";
            this.e = "";
        }

        /* synthetic */ a(PayTask payTask, h hVar) {
            this();
        }

        public String a() {
            return this.f1133b;
        }

        public void a(String str) {
            this.f1133b = str;
        }

        public String b() {
            return this.d;
        }

        public void b(String str) {
            this.d = str;
        }

        public String c() {
            return this.c;
        }

        public void c(String str) {
            this.c = str;
        }

        public String d() {
            return this.e;
        }

        public void d(String str) {
            this.e = str;
        }
    }

    private boolean a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2 = "";
        for (String str3 : strArr) {
            if (!TextUtils.isEmpty(map.get(str3))) {
                str2 = map.get(str3);
                break;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return !z2;
        }
        if (z) {
            sb.append("&");
            sb.append(str);
            sb.append("=\"");
            sb.append(str2);
            sb.append("\"");
            return true;
        }
        sb.append(str);
        sb.append("=\"");
        sb.append(str2);
        sb.append("\"");
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized com.alipay.sdk.i.a h5Pay(String str, boolean z) {
        com.alipay.sdk.i.a aVar;
        aVar = new com.alipay.sdk.i.a();
        try {
            String[] strArrSplit = pay(str, z).split(";");
            HashMap map = new HashMap();
            for (String str2 : strArrSplit) {
                int iIndexOf = str2.indexOf("={");
                if (iIndexOf >= 0) {
                    String strSubstring = str2.substring(0, iIndexOf);
                    map.put(strSubstring, a(str2, strSubstring));
                }
            }
            if (map.containsKey("resultStatus")) {
                aVar.aI(map.get("resultStatus"));
            }
            aVar.aH(b(str, map));
            if (TextUtils.isEmpty(aVar.uk())) {
                com.alipay.sdk.app.a.a.a("biz", "H5CbUrlEmpty", "");
            }
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("biz", "H5CbEx", th);
            com.alipay.sdk.i.d.a(th);
        }
        return aVar;
    }

    private String b(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean zEquals = "9000".equals(map.get("resultStatus"));
        String str2 = map.get("result");
        a aVarRemove = this.g.remove(str);
        String[] strArr = new String[2];
        strArr[0] = aVarRemove != null ? aVarRemove.b() : "";
        strArr[1] = aVarRemove != null ? aVarRemove.d() : "";
        a(strArr);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String strA = a(o.a("&callBackUrl=\"", "\"", str2), o.a("&call_back_url=\"", "\"", str2), o.a("&return_url=\"", "\"", str2), URLDecoder.decode(o.a("&return_url=", "&", str2), "utf-8"), URLDecoder.decode(o.a("&callBackUrl=", "&", str2), "utf-8"), o.a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        }
        if (aVarRemove != null) {
            String strA2 = zEquals ? aVarRemove.a() : aVarRemove.c();
            if (!TextUtils.isEmpty(strA2)) {
                return strA2;
            }
        }
        return aVarRemove != null ? com.alipay.sdk.b.a.ud().d() : "";
    }

    private String a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }

    private com.alipay.sdk.i.f.a ub() {
        return new i(this);
    }

    public void showLoading() {
        com.alipay.sdk.widget.a aVar = this.aBe;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void dismissLoading() {
        com.alipay.sdk.widget.a aVar = this.aBe;
        if (aVar != null) {
            aVar.c();
            this.aBe = null;
        }
    }

    private String a(String str) {
        String strA = new com.alipay.sdk.g.a(this.f1132b).a(str);
        if (strA.contains("paymethod=\"expressGateway\"")) {
            return b(strA);
        }
        List<com.alipay.sdk.b.a.C0043a> listF = com.alipay.sdk.b.a.ud().f();
        if (!com.alipay.sdk.b.a.ud().q || listF == null) {
            listF = j.f1143a;
        }
        if (o.d(this.f1132b, listF)) {
            com.alipay.sdk.i.f fVar = new com.alipay.sdk.i.f(this.f1132b, ub());
            String strA2 = fVar.a(strA);
            fVar.a();
            if (TextUtils.equals(strA2, "failed") || TextUtils.equals(strA2, "scheme_failed")) {
                com.alipay.sdk.app.a.a.a("biz", "LogBindCalledH5", "");
                return b(strA);
            }
            if (TextUtils.isEmpty(strA2)) {
                return k.c();
            }
            if (!strA2.contains("{\"isLogin\":\"false\"}")) {
                return strA2;
            }
            com.alipay.sdk.app.a.a.a("biz", "LogHkLoginByIntent", "");
            return a(strA, listF, strA2, this.f1132b);
        }
        com.alipay.sdk.app.a.a.a("biz", "LogCalledH5", "");
        return b(strA);
    }

    private static String a(String str, List<com.alipay.sdk.b.a.C0043a> list, String str2, Activity activity) {
        o.a aVarC = o.c(activity, list);
        if (aVarC == null || aVarC.a() || aVarC.b() || !TextUtils.equals(aVarC.aCt.packageName, "hk.alipay.wallet")) {
            return str2;
        }
        com.alipay.sdk.i.d.b("msp", "PayTask:payResult: NOT_LOGIN");
        String strValueOf = String.valueOf(str.hashCode());
        PayResultActivity.f1128b.put(strValueOf, new Object());
        Intent intent = new Intent(activity, (Class<?>) PayResultActivity.class);
        intent.putExtra("orderSuffix", str);
        intent.putExtra("externalPkgName", activity.getPackageName());
        intent.putExtra("phonecashier.pay.hash", strValueOf);
        activity.startActivity(intent);
        synchronized (PayResultActivity.f1128b.get(strValueOf)) {
            try {
                com.alipay.sdk.i.d.b("msp", "PayTask:payResult: wait");
                PayResultActivity.f1128b.get(strValueOf).wait();
            } catch (InterruptedException e) {
                com.alipay.sdk.i.d.b("msp", "PayTask:payResult: InterruptedException:" + e);
                return k.c();
            }
        }
        String str3 = PayResultActivity.a.f1130b;
        com.alipay.sdk.i.d.b("msp", "PayTask:payResult: result:" + str3);
        return str3;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private String b(String str) {
        showLoading();
        l lVarFe = null;
        try {
            try {
                try {
                    JSONObject jSONObjectC = new com.alipay.sdk.e.a.d().w(this.f1132b.getApplicationContext(), str).c();
                    String strOptString = jSONObjectC.optString("end_code", null);
                    List<com.alipay.sdk.f.b> listO = com.alipay.sdk.f.b.o(jSONObjectC.optJSONObject("form").optJSONObject("onload"));
                    for (int i = 0; i < listO.size(); i++) {
                        if (listO.get(i).uf() == com.alipay.sdk.f.a.Update) {
                            com.alipay.sdk.f.b.b(listO.get(i));
                        }
                    }
                    a(jSONObjectC);
                    dismissLoading();
                    for (int i2 = 0; i2 < listO.size(); i2++) {
                        com.alipay.sdk.f.b bVar = listO.get(i2);
                        if (bVar.uf() == com.alipay.sdk.f.a.WapPay) {
                            String strA = a(bVar);
                            dismissLoading();
                            return strA;
                        }
                        if (bVar.uf() == com.alipay.sdk.f.a.OpenWeb) {
                            String strA2 = a(bVar, strOptString);
                            dismissLoading();
                            return strA2;
                        }
                    }
                } catch (IOException e) {
                    lVarFe = l.fe(l.NETWORK_ERROR.a());
                    com.alipay.sdk.app.a.a.a("net", e);
                }
            } catch (Throwable th) {
                com.alipay.sdk.i.d.a(th);
                com.alipay.sdk.app.a.a.a("biz", "H5PayDataAnalysisError", th);
            }
            dismissLoading();
            if (lVarFe == null) {
                lVarFe = l.fe(l.FAILED.a());
            }
            return k.a(lVarFe.a(), lVarFe.b(), "");
        } catch (Throwable th2) {
            dismissLoading();
            throw th2;
        }
    }

    private void a(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("tid");
            String strOptString2 = jSONObject.optString("client_key");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return;
            }
            com.alipay.sdk.h.b.ag(com.alipay.sdk.g.b.uh().b()).a(strOptString, strOptString2);
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("biz", "ParserTidClientKeyEx", th);
        }
    }

    private String a(com.alipay.sdk.f.b bVar, String str) {
        boolean zB;
        String strA;
        String[] strArrUg = bVar.ug();
        Intent intent = new Intent(this.f1132b, (Class<?>) H5PayActivity.class);
        try {
            JSONObject jSONObjectAL = o.aL(new String(com.alipay.sdk.c.a.a(strArrUg[2])));
            intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, strArrUg[0]);
            intent.putExtra(Message.TITLE, strArrUg[1]);
            intent.putExtra(com.ximalaya.ting.android.hybridview.e.a.cHK, "v2");
            intent.putExtra("method", jSONObjectAL.optString("method", "POST"));
            k.a(false);
            k.a((String) null);
            this.f1132b.startActivity(intent);
            synchronized (f1131a) {
                try {
                    f1131a.wait();
                    zB = k.b();
                    strA = k.a();
                    k.a(false);
                    k.a((String) null);
                } catch (InterruptedException e) {
                    com.alipay.sdk.i.d.a(e);
                    return k.c();
                }
            }
            String strA2 = "";
            if (zB) {
                try {
                    List<com.alipay.sdk.f.b> listO = com.alipay.sdk.f.b.o(o.aL(new String(com.alipay.sdk.c.a.a(strA))));
                    for (int i = 0; i < listO.size(); i++) {
                        com.alipay.sdk.f.b bVar2 = listO.get(i);
                        if (bVar2.uf() == com.alipay.sdk.f.a.SetResult) {
                            String[] strArrUg2 = bVar2.ug();
                            strA2 = k.a(Integer.valueOf(strArrUg2[1]).intValue(), strArrUg2[0], o.e(strArrUg2[2]));
                            break;
                        }
                    }
                } catch (Throwable th) {
                    com.alipay.sdk.i.d.a(th);
                    com.alipay.sdk.app.a.a.a("biz", "H5PayDataAnalysisError", th, strA);
                }
            }
            if (!TextUtils.isEmpty(strA2)) {
                return strA2;
            }
            try {
                return k.a(Integer.valueOf(str).intValue(), "", "");
            } catch (Throwable th2) {
                com.alipay.sdk.app.a.a.a("biz", "H5PayDataAnalysisError", th2, "endCode: " + str);
                return k.a(8000, "", "");
            }
        } catch (Throwable th3) {
            com.alipay.sdk.i.d.a(th3);
            com.alipay.sdk.app.a.a.a("biz", "H5PayDataAnalysisError", th3, Arrays.toString(strArrUg));
            return k.c();
        }
    }

    private String a(com.alipay.sdk.f.b bVar) {
        String[] strArrUg = bVar.ug();
        Intent intent = new Intent(this.f1132b, (Class<?>) H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, strArrUg[0]);
        if (strArrUg.length == 2) {
            bundle.putString("cookie", strArrUg[1]);
        }
        intent.putExtras(bundle);
        this.f1132b.startActivity(intent);
        synchronized (f1131a) {
            try {
                f1131a.wait();
            } catch (InterruptedException e) {
                com.alipay.sdk.i.d.a(e);
                return k.c();
            }
        }
        String strA = k.a();
        return TextUtils.isEmpty(strA) ? k.c() : strA;
    }

    private static boolean b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - j < 3000) {
            return true;
        }
        j = jElapsedRealtime;
        return false;
    }
}
