package com.alipay.sdk.i;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public static void a(Context context, String str) {
        try {
            String strA = a(str);
            d.b("", "PayResultUtil::saveTradeToken > tradeToken:" + strA);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            k.a(context, "pref_trade_token", strA);
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("biz", "SaveTradeTokenError", th);
            d.a(th);
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";");
        String strSubstring = null;
        for (int i = 0; i < strArrSplit.length; i++) {
            if (strArrSplit[i].startsWith("result={") && strArrSplit[i].endsWith("}")) {
                String[] strArrSplit2 = strArrSplit[i].substring(8, strArrSplit[i].length() - 1).split("&");
                for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
                    if (strArrSplit2[i2].startsWith("trade_token=\"") && strArrSplit2[i2].endsWith("\"")) {
                        strSubstring = strArrSplit2[i2].substring(13, strArrSplit2[i2].length() - 1);
                        break;
                    }
                    if (strArrSplit2[i2].startsWith("trade_token=")) {
                        strSubstring = strArrSplit2[i2].substring(12);
                        break;
                    }
                }
            }
        }
        return strSubstring;
    }

    public static String a(Context context) {
        String strB = k.b(context, "pref_trade_token", "");
        d.b("", "PayResultUtil::fetchTradeToken > tradeToken:" + strB);
        return strB;
    }
}
