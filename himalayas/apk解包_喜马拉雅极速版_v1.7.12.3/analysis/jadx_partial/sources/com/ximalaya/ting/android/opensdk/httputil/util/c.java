package com.ximalaya.ting.android.opensdk.httputil.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static String cKA;
    private static String cKz;

    public static String L(Map<String, String> map) {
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

    public static Map<String, String> o(Map<String, String> map) {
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

    public static String cD(Context context) {
        if (TextUtils.isEmpty(cKz)) {
            StringBuilder sb = new StringBuilder();
            sb.append("ting_");
            sb.append(cA(context));
            sb.append("(");
            try {
                sb.append(URLEncoder.encode(Build.MODEL, "utf-8"));
            } catch (UnsupportedEncodingException unused) {
            }
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append("Android");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(")");
            cKz = sb.toString();
        }
        return cKz;
    }

    private static String cA(Context context) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(cKA)) {
            try {
                cKA = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                if (!TextUtils.isEmpty(cKA) && (strArrSplit = cKA.split("\\.")) != null && strArrSplit.length > 3) {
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
                        cKA = sb.toString();
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return cKA;
    }
}
