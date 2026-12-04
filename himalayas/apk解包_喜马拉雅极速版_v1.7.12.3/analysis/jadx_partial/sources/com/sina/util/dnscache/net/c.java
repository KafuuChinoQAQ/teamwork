package com.sina.util.dnscache.net;

import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.xmutil.d;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.ad;
import okhttp3.x;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static a aXm = null;
    private static volatile c aXn = null;
    private static String mUserAgent = "";
    private static String mVersionName = "";
    private x aXl = new x();

    public interface a {
        String getCommonCookieInner();
    }

    public static c Aw() {
        if (aXn == null) {
            synchronized (c.class) {
                if (aXn == null) {
                    aXn = new c();
                }
            }
        }
        return aXn;
    }

    private c() {
        this.aXl.aDk().c(new b()).aDl();
    }

    public String a(String str, Map<String, String> map, Map<String, String> map2) throws Exception {
        ad adVarADE;
        ac acVarB = b(str, map, map2);
        if (acVarB == null || !acVarB.isSuccessful() || (adVarADE = acVarB.aDE()) == null) {
            return "";
        }
        String strString = adVarADE.string();
        return !TextUtils.isEmpty(strString) ? strString : "";
    }

    public ac b(String str, Map<String, String> map, Map<String, String> map2) throws Exception {
        aa.a aVarD = d(str, map);
        a aVar = aXm;
        if (aVar != null) {
            String commonCookieInner = aVar.getCommonCookieInner();
            if (!TextUtils.isEmpty(commonCookieInner)) {
                aVarD.bz("Cookie", commonCookieInner);
            }
        }
        aVarD.bz("User-Agent", getUserAgent());
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                aVarD.bz(entry.getKey(), entry.getValue());
            }
        }
        return this.aXl.g(aVarD.aDB()).aCb();
    }

    public ac c(String str, Map<String, String> map) throws Exception {
        aa.a aVarD = d(str, map);
        aVarD.bz("User-Agent", getUserAgent());
        a aVar = aXm;
        if (aVar != null) {
            String commonCookieInner = aVar.getCommonCookieInner();
            if (!TextUtils.isEmpty(commonCookieInner)) {
                aVarD.bz("Cookie", commonCookieInner);
            }
        }
        return this.aXl.g(aVarD.aDB()).aCb();
    }

    private aa.a d(String str, Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            str = str + "?" + n(o(map));
        }
        d.i("url123", str);
        try {
            return new aa.a().ox(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String n(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        TreeMap treeMap = new TreeMap();
        treeMap.putAll(map);
        for (Map.Entry entry : treeMap.entrySet()) {
            String str = (String) entry.getValue();
            if (str != null) {
                sb.append((String) entry.getKey());
                sb.append("=");
                sb.append(str);
                sb.append("&");
            } else if (entry.getKey() != null) {
                map.remove(entry.getKey());
            }
        }
        if (!map.isEmpty() && sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private Map<String, String> o(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.equals("q") || key.equals("tag_name")) {
                String strEncode = null;
                try {
                    strEncode = URLEncoder.encode(entry.getValue(), "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
                map.put(key, strEncode);
                break;
            }
        }
        return map;
    }

    public String getVersionName() throws Exception {
        String[] strArrSplit;
        if (com.sina.util.dnscache.a.sContext == null) {
            return "";
        }
        if (TextUtils.isEmpty(mVersionName)) {
            try {
                mVersionName = com.sina.util.dnscache.a.sContext.getPackageManager().getPackageInfo(com.sina.util.dnscache.a.sContext.getPackageName(), 0).versionName;
                if (!TextUtils.isEmpty(mVersionName) && (strArrSplit = mVersionName.split("\\.")) != null && strArrSplit.length > 3) {
                    StringBuilder sb = null;
                    for (int i = 0; i < 3; i++) {
                        if (sb == null) {
                            sb = new StringBuilder();
                            sb.append(strArrSplit[i]);
                        } else {
                            sb.append(".");
                            sb.append(strArrSplit[i]);
                        }
                    }
                    if (sb != null) {
                        mVersionName = sb.toString();
                    }
                }
            } catch (Exception unused) {
                mVersionName = "";
            }
        }
        return mVersionName;
    }

    public String getUserAgent() throws Exception {
        if (com.sina.util.dnscache.a.sContext == null) {
            return "";
        }
        if (TextUtils.isEmpty(mUserAgent)) {
            StringBuilder sb = new StringBuilder();
            sb.append("ting_");
            sb.append(getVersionName());
            sb.append("(");
            try {
                sb.append(URLEncoder.encode(Build.MODEL, "utf-8"));
            } catch (UnsupportedEncodingException unused) {
            }
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append("Android");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(")");
            mUserAgent = sb.toString();
        }
        return mUserAgent;
    }
}
