package com.ximalaya.ting.android.host.manager.n;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.player.n;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h implements f {
    private e cdD;
    private String cef;
    private String ceg;
    private String ceh;
    private String cei;
    private Context mContext;
    private String key = "p10155cn";
    public AtomicInteger cee = new AtomicInteger(1);

    public h(Context context, e eVar) {
        this.mContext = context;
        this.cdD = eVar;
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public Map<String, String> a(d dVar) {
        HashMap map = new HashMap();
        Map<String, List<String>> map2 = dVar.cdJ;
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry<String, List<String>> entry : map2.entrySet()) {
                List<String> value = entry.getValue();
                if (value != null && value.size() != 0) {
                    map.put(entry.getKey(), value.get(value.size() - 1));
                }
            }
        }
        try {
            if (dVar.code == 407) {
                String strC = c(dVar);
                if (strC != null) {
                    map.put("Proxy-Authorization", strC);
                    map.put("Proxy-Connection", "Keep-Alive");
                    return map;
                }
            } else {
                String strB = b(dVar);
                if (strB != null) {
                    map.put("Authorization", strB);
                    map.put("Proxy-Connection", "Keep-Alive");
                    return map;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public synchronized Config WF() {
        Config config;
        String str = e.cdP;
        config = new Config();
        config.cKd = true;
        config.cKe = str;
        config.cKf = 8080;
        config.cKg = 8143;
        config.cKi = 5000;
        config.cKj = 5000;
        config.cKk = 5000;
        config.cKm = 1;
        return config;
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public void hO(final String str) {
        String strHY;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = "http://pv.p10155.cn/Xpro/checkVAC.aspx?";
        try {
            str2 = "http://pv.p10155.cn/Xpro/checkVAC.aspx?phonenum=" + com.ximalaya.ting.android.framework.g.h.S("phonenum=" + str + "&key=" + this.key + "&timestamp=" + e.Xo(), this.key);
            strHY = hY(str2);
        } catch (Exception e) {
            e.as("Unicom", " getIsOrderFlowPackage exception=" + e.getMessage());
            strHY = str2;
        }
        e.as("Unicom", " getIsOrderFlowPackage url=" + strHY);
        e.a(strHY, (Map<String, String>) null, new e.a() { // from class: com.ximalaya.ting.android.host.manager.n.h.1
            @Override // com.ximalaya.ting.android.host.manager.n.e.a
            public void onSuccess(String str3) {
                int iOptInt;
                if (TextUtils.isEmpty(str3) || "timeout".equals(str3)) {
                    iOptInt = -1;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(str3);
                        e.as("Unicom", " orderstatus = " + str3);
                        iOptInt = jSONObject.optInt("x_status");
                        try {
                            if (!"000000".equals(jSONObject.optString("x_returnCode"))) {
                            }
                        } catch (Exception e2) {
                            e = e2;
                            e.as("Unicom", " getUserOrderStatusByNet exception: " + e.getMessage());
                        }
                    } catch (Exception e3) {
                        e = e3;
                        iOptInt = -1;
                    }
                }
                switch (iOptInt) {
                    case -1:
                        if (c.dH(h.this.mContext).WW() == -1 && h.this.cdD != null) {
                            h.this.cdD.hV(str);
                            break;
                        }
                        break;
                    case 0:
                        if (h.this.cdD != null) {
                            h.this.cdD.kw(iOptInt);
                        }
                        break;
                    case 1:
                    case 2:
                        h.this.WI();
                        if (h.this.cdD != null) {
                            h.this.cdD.kw(iOptInt);
                        }
                        break;
                }
            }

            @Override // com.ximalaya.ting.android.host.manager.n.e.a
            public void onError(int i, String str3) {
                e.as("Unicom", " getUserOrderStatusByNet exception1: " + str3);
            }
        }, com.ximalaya.ting.android.opensdk.httputil.b.cJL);
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public void WI() {
        String strHY;
        String str = "http://test2.p10155.cn:8075/Xpro/checkProxyUser.aspx?";
        try {
            str = "http://test2.p10155.cn:8075/Xpro/checkProxyUser.aspx?phonenum=" + com.ximalaya.ting.android.framework.g.h.S("key=" + this.key + "&timestamp=" + e.Xo(), this.key);
            strHY = hY(str);
        } catch (Exception e) {
            e.printStackTrace();
            strHY = str;
        }
        e.as("Unicom", " requestProxyServerInfo url=" + strHY);
        e.a(strHY, (Map<String, String>) null, new e.a() { // from class: com.ximalaya.ting.android.host.manager.n.h.2
            @Override // com.ximalaya.ting.android.host.manager.n.e.a
            public void onSuccess(String str2) {
                if (!TextUtils.isEmpty(str2) && !"timeout".equals(str2)) {
                    e.as("Unicom", " ProxyServerModel =" + str2);
                    c.dH(h.this.mContext).hP(str2);
                    h.this.hX(str2);
                }
                if (h.this.cdD != null) {
                    h.this.cdD.kv(1);
                    h.this.cdD.Xf();
                }
            }

            @Override // com.ximalaya.ting.android.host.manager.n.e.a
            public void onError(int i, String str2) {
                e.as("Unicom", "requestProxyServerInfo onError = " + str2);
                h hVar = h.this;
                hVar.hX(c.dH(hVar.mContext).WZ());
                if (h.this.cdD != null) {
                    h.this.cdD.kv(1);
                    h.this.cdD.Xf();
                }
            }
        }, com.ximalaya.ting.android.opensdk.httputil.b.cJL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hX(String str) {
        e.as("Unicom", " info=" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!TextUtils.isEmpty(jSONObject.optString("DomainName"))) {
                e.cdP = jSONObject.optString("DomainName");
                e.cdQ = jSONObject.optString("DomainName");
                return;
            }
            if (!TextUtils.isEmpty(jSONObject.optString("NetIP"))) {
                e.cdP = jSONObject.optString("NetIP");
            }
            if (TextUtils.isEmpty(jSONObject.optString("WapIP"))) {
                return;
            }
            e.cdQ = jSONObject.optString("WapIP");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private String b(d dVar) {
        String strAu;
        String strAu2;
        String strAu3;
        String strAu4;
        String string;
        List<String> list;
        if (dVar == null) {
            return null;
        }
        if (dVar.cdK == null || (list = dVar.cdK.get("WWW-Authenticate")) == null) {
            strAu = null;
            strAu2 = null;
            strAu3 = null;
            strAu4 = null;
        } else {
            strAu = null;
            strAu2 = null;
            strAu3 = null;
            strAu4 = null;
            for (String str : list) {
                if (str.contains("Digest")) {
                    strAu3 = au(str, com.ximalaya.ting.android.hybridview.e.a.a.cIg);
                    strAu = au(str, "qop");
                    strAu2 = au(str, "realm");
                    strAu4 = au(str, "algorithm");
                    this.cef = strAu3;
                    this.ceg = strAu;
                    this.ceh = strAu2;
                    this.cei = strAu4;
                }
            }
        }
        if (strAu3 == null) {
            strAu3 = this.cef;
            strAu = this.ceg;
            strAu2 = this.ceh;
            strAu4 = this.cei;
            int iIncrementAndGet = this.cee.incrementAndGet();
            int length = 8 - (iIncrementAndGet + "").length();
            StringBuilder sb = new StringBuilder();
            if (length > 0) {
                for (int i = 0; i < length; i++) {
                    sb.append(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                }
            }
            sb.append(iIncrementAndGet);
            string = sb.toString();
        } else {
            this.cee.set(1);
            string = "00000001";
        }
        String str2 = dVar.method;
        String encodedPath = dVar.url != null ? Uri.parse(dVar.url).getEncodedPath() : "";
        String strJr = n.jr(String.valueOf(System.currentTimeMillis() / 1000));
        String str3 = "3000004628:" + strAu2 + Constants.COLON_SEPARATOR + "B8EC2F22856E58AC";
        String str4 = str2 + Constants.COLON_SEPARATOR + encodedPath;
        String strJr2 = n.jr(n.jr(str3) + Constants.COLON_SEPARATOR + strAu3 + Constants.COLON_SEPARATOR + string + Constants.COLON_SEPARATOR + strJr + Constants.COLON_SEPARATOR + strAu + Constants.COLON_SEPARATOR + n.jr(str4));
        if (strJr2 == null) {
            return null;
        }
        return String.format("Digest username=\"%s\",", "3000004628") + String.format("realm=\"%s\",", strAu2) + String.format("nonce=\"%s\",", strAu3) + String.format("uri=\"%s\",", encodedPath) + String.format("algorithm=\"%s\",", strAu4) + String.format("cnonce=\"%s\",", strJr) + String.format("nc=%s,", string) + String.format("qop=\"%s\",", strAu) + String.format("response=\"%s\"", strJr2);
    }

    private String c(d dVar) {
        String host;
        int port;
        if (dVar == null || dVar.cdK == null) {
            return null;
        }
        List<String> list = dVar.cdK.get("Proxy-Authenticate");
        if (dVar.url != null) {
            Uri uri = Uri.parse(dVar.url);
            host = uri.getHost();
            port = uri.getPort();
        } else {
            host = null;
            port = 0;
        }
        String strJr = n.jr(String.valueOf(System.currentTimeMillis() / 1000));
        String strAu = null;
        String str = null;
        String str2 = null;
        for (String str3 : list) {
            if (str3.contains("Digest")) {
                String strAu2 = au(str3, com.ximalaya.ting.android.hybridview.e.a.a.cIg);
                String strAu3 = au(str3, "qop");
                str = strAu2;
                strAu = au(str3, "realm");
                str2 = strAu3;
            }
        }
        String str4 = "3000004628:" + strAu + Constants.COLON_SEPARATOR + "B8EC2F22856E58AC";
        String str5 = "CONNECT:" + String.format("%s:%d", host, Integer.valueOf(port));
        String strJr2 = n.jr(n.jr(str4) + Constants.COLON_SEPARATOR + str + Constants.COLON_SEPARATOR + "00000001" + Constants.COLON_SEPARATOR + strJr + Constants.COLON_SEPARATOR + str2 + Constants.COLON_SEPARATOR + n.jr(str5));
        if (strJr2 == null) {
            return null;
        }
        return String.format("Digest username=\"%s\",", "3000004628") + String.format("realm=\"%s\",", strAu) + String.format("nonce=\"%s\",", str) + String.format("uri=\"%s:%d\",", host, Integer.valueOf(port)) + String.format("cnonce=\"%s\",", strJr) + String.format("nc=%s,", "00000001") + String.format("qop=\"%s\",", str2) + String.format("response=\"%s\"", strJr2);
    }

    private String au(String str, String str2) {
        Matcher matcher = Pattern.compile(str2 + "=\"[^\"]+\"").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        Matcher matcher2 = Pattern.compile("\"[^\"]+\"").matcher(matcher.group());
        if (!matcher2.find()) {
            return null;
        }
        String strGroup = matcher2.group();
        return strGroup.substring(1, strGroup.length() - 1);
    }

    public String hY(String str) {
        String strWT = c.dH(this.mContext).WT();
        String strWU = c.dH(this.mContext).WU();
        if (!TextUtils.isEmpty(strWT)) {
            str = str + "&token=" + strWT;
        }
        if (TextUtils.isEmpty(strWU)) {
            return str;
        }
        return str + "&partyId=" + strWU;
    }
}
