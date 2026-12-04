package com.ximalaya.ting.android.host.fragment.other.web;

import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.s;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static final String DEFAULT_CHARSET = Charset.defaultCharset().name();
    private x aXl;

    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        com.sina.util.dnscache.c.c cVarCg = com.sina.util.dnscache.a.Ag().cg(url.toString());
        if (cVarCg == null || cVarCg.aWK == null || cVarCg.aWK.size() == 0) {
            return null;
        }
        if ("no".equals(url.getQueryParameter("sonic")) || com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(url.getQueryParameter("_sonic"))) {
            return null;
        }
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        aa.a aVar = new aa.a();
        if (requestHeaders != null && requestHeaders.size() > 0) {
            for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                aVar.bA(entry.getKey(), entry.getValue());
            }
        }
        aVar.ox(url.toString());
        CookieManager cookieManager = CookieManager.getInstance();
        if (!TextUtils.isEmpty(cookieManager.getCookie(url.toString()))) {
            aVar.bA("Cookie", cookieManager.getCookie(url.toString()));
        }
        aVar.bA("WEB_VIEW_DNS_PROXY", "yes");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        try {
            if (this.aXl == null) {
                this.aXl = com.ximalaya.ting.android.opensdk.httputil.b.akQ().akR();
            }
            ac acVarACb = this.aXl.g(aVar.aDB()).aCb();
            if (acVarACb.aDD() != 200) {
                return null;
            }
            String strOv = acVarACb.ov("Content-Type");
            if (TextUtils.isEmpty(strOv)) {
                return null;
            }
            HashMap map = new HashMap();
            s sVarADu = acVarACb.aDu();
            if (sVarADu != null && sVarADu.size() > 0) {
                for (String str : sVarADu.aCv()) {
                    map.put(str, sVarADu.get(str));
                }
            }
            String str2 = "";
            String str3 = "";
            String[] strArrSplit = strOv.split(";");
            if (strArrSplit.length <= 0) {
                return null;
            }
            if (strArrSplit.length == 2) {
                for (String str4 : strArrSplit) {
                    if (str4.contains("=") && str4.contains("charset")) {
                        String[] strArrSplit2 = str4.split("=");
                        if (strArrSplit2.length == 2) {
                            str2 = strArrSplit2[1];
                        }
                    } else if (str4.contains("/")) {
                        str3 = str4;
                    }
                }
            } else if (strArrSplit.length == 1 && strArrSplit[0].contains("/")) {
                str3 = strArrSplit[0];
            }
            if (TextUtils.isEmpty(str3)) {
                return null;
            }
            InputStream inputStreamByteStream = acVarACb.aDE().byteStream();
            if (TextUtils.isEmpty(str2)) {
                str2 = DEFAULT_CHARSET;
            }
            WebResourceResponse webResourceResponseA = a(str3, str2, inputStreamByteStream);
            if (map.size() > 0) {
                webResourceResponseA.setResponseHeaders(map);
            }
            return webResourceResponseA;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static WebResourceResponse a(String str, String str2, InputStream inputStream) {
        return new WebResourceResponse(str, str2, inputStream) { // from class: com.ximalaya.ting.android.host.fragment.other.web.d.1
            @Override // android.webkit.WebResourceResponse
            public String getMimeType() {
                return super.getMimeType();
            }

            @Override // android.webkit.WebResourceResponse
            public Map<String, String> getResponseHeaders() {
                return super.getResponseHeaders();
            }
        };
    }
}
