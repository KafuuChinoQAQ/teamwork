package com.ximalaya.ting.android.host.manager.n;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.player.n;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g implements f {
    private e cdD;
    private Context mContext;
    private String mUserAgent = "";
    private String mVersion = "";

    /* JADX INFO: Access modifiers changed from: private */
    public int kz(int i) {
        if (i == 0) {
            return 1;
        }
        return i == 2 ? 2 : -1;
    }

    public g(Context context, e eVar) {
        this.mContext = context;
        this.cdD = eVar;
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public void hO(String str) {
        e eVar;
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str) && (eVar = this.cdD) != null) {
            str = eVar.Xm()[0];
        }
        map.put("mdn", str);
        map.put("package_id", "135000000000000238882");
        map.put("is_count_down_num", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        e.a("http://api.118100.cn/openapi/services/v2/package/packageservice/querypackagelist.json", map, new e.a() { // from class: com.ximalaya.ting.android.host.manager.n.g.1
            @Override // com.ximalaya.ting.android.host.manager.n.e.a
            public void onSuccess(String str2) {
                e.as("Telecom", "request_page_info  == " + str2);
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("UserPackageListResp");
                    String[] strArrXm = g.this.cdD.Xm();
                    String strOptString = jSONObjectOptJSONObject.optString("mdn");
                    if (!TextUtils.isEmpty(strOptString) && strOptString.length() == 11) {
                        c.dH(g.this.mContext).hR(strOptString);
                    }
                    c.dH(g.this.mContext).hQ(strArrXm[0]);
                    if ("0000".equals(jSONObjectOptJSONObject.optString("res_code"))) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("user_package_list");
                        if (jSONObjectOptJSONObject2 != null) {
                            g.this.ku(g.this.kz(jSONObjectOptJSONObject2.getJSONObject("user_package").optInt("status", -1)));
                            return;
                        }
                        return;
                    }
                    if ("0004".equals(jSONObjectOptJSONObject.optString("res_code"))) {
                        g.this.ku(0);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ximalaya.ting.android.host.manager.n.e.a
            public void onError(int i, String str2) {
                e.as("Telecom", "request_page_info error === " + str2);
            }
        }, i("http://api.118100.cn/openapi/services/v2/package/packageservice/querypackagelist.json", map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ku(int i) {
        e eVar;
        switch (i) {
            case -1:
                if (c.dH(this.mContext).WW() == -1 && (eVar = this.cdD) != null) {
                    eVar.hV(c.dH(this.mContext).WV());
                    break;
                }
                break;
            case 0:
                e eVar2 = this.cdD;
                if (eVar2 != null) {
                    eVar2.kw(i);
                }
                break;
            case 1:
            case 2:
                if (TextUtils.isEmpty(c.dH(this.mContext).WV())) {
                    e eVar3 = this.cdD;
                    if (eVar3 != null) {
                        eVar3.Xl();
                        this.cdD.kw(0);
                    }
                } else {
                    e eVar4 = this.cdD;
                    if (eVar4 != null) {
                        eVar4.kv(2);
                        this.cdD.kw(i);
                    }
                    c.dH(this.mContext).hP("14.146.228.46");
                    e eVar5 = this.cdD;
                    if (eVar5 != null) {
                        eVar5.Xf();
                    }
                }
                break;
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public void WI() {
        e eVar = this.cdD;
        if (eVar != null) {
            eVar.Xf();
        }
    }

    private Map<String, String> i(String str, Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("auth-deviceid", "1000010405303");
        map2.put("auth-channelid", "5571");
        map2.put("auth-timestamp", e.Xo());
        map2.put("auth-signature-method", "HmacSHA1");
        map2.put("auth-signature", at("iCuJqQeXomh9", j(str, map)));
        return map2;
    }

    public String at(String str, String str2) {
        byte[] bArrDoFinal;
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(str.getBytes(), "HmacSHA1"));
            bArrDoFinal = mac.doFinal(str2.getBytes());
        } catch (InvalidKeyException e) {
            e.printStackTrace();
            bArrDoFinal = null;
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            bArrDoFinal = null;
        }
        return com.ximalaya.ting.android.opensdk.httputil.util.a.o(bArrDoFinal);
    }

    private String j(String str, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return str;
        }
        return str + "?" + com.ximalaya.ting.android.opensdk.httputil.util.c.L(com.ximalaya.ting.android.opensdk.httputil.util.c.o(map));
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
        map.put("spid", "8819");
        String host = null;
        String str = dVar.url;
        if (!TextUtils.isEmpty((CharSequence) map.get("host"))) {
            host = (String) map.get("host");
        } else if (!TextUtils.isEmpty((CharSequence) map.get("Host"))) {
            host = (String) map.get("Host");
        }
        if (TextUtils.isEmpty(host) && !TextUtils.isEmpty(str)) {
            host = Uri.parse(str).getHost();
        }
        if (TextUtils.isEmpty(host)) {
            host = "ximalaya.com";
        }
        map.put("Host", host);
        map.put("x-up-calling-line-id", c.dH(this.mContext).WV());
        String strCD = cD(this.mContext.getApplicationContext());
        if (TextUtils.isEmpty(strCD)) {
            StringBuilder sb = new StringBuilder();
            sb.append("ting_");
            try {
                sb.append(this.mContext.getApplicationContext().getPackageManager().getPackageInfo(this.mContext.getApplicationContext().getPackageName(), 0).versionName);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
            sb.append("(");
            sb.append(Build.MODEL);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append("Android" + Build.VERSION.SDK_INT);
            sb.append(")");
            strCD = sb.toString();
        }
        map.put("User-Agent", strCD);
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, System.currentTimeMillis() + "");
        String strWX = c.dH(this.mContext).WX();
        if (!TextUtils.isEmpty(strWX)) {
            map.put("imsi", strWX);
        }
        map.put("token", n.jr(((String) map.get("spid")) + "d50h5c2cpho889kby48fl5nzm16jonh8" + host + ((String) map.get(com.ximalaya.ting.android.hybridview.e.a.a.cIf)) + ((String) map.get("x-up-calling-line-id"))));
        return map;
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public Config WF() {
        Config config = new Config();
        config.cKd = true;
        config.cKe = "14.146.228.46";
        config.cKf = 80;
        config.cKm = 2;
        return config;
    }

    private String cD(Context context) {
        if (context != null && TextUtils.isEmpty(this.mUserAgent)) {
            StringBuilder sb = new StringBuilder();
            sb.append("ting_");
            sb.append(cA(context));
            sb.append("(");
            try {
                sb.append(URLEncoder.encode(Build.MODEL, "utf-8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append("Android" + Build.VERSION.SDK_INT);
            sb.append(")");
            this.mUserAgent = sb.toString();
        }
        return this.mUserAgent;
    }

    private String cA(Context context) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(this.mVersion)) {
            return this.mVersion;
        }
        if (context == null) {
            return this.mVersion;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0)) != null) {
                this.mVersion = packageInfo.versionName;
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.mVersion = "";
        }
        return this.mVersion;
    }
}
