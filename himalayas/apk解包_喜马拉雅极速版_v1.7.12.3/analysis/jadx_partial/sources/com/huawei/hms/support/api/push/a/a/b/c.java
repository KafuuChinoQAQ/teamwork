package com.huawei.hms.support.api.push.a.a.b;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private static String a(char c, int i) {
        StringBuffer stringBuffer = new StringBuffer(i);
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append(c);
        }
        return stringBuffer.toString();
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() < 2) {
            return str;
        }
        try {
            double length = str.length() * 25;
            Double.isNaN(length);
            int iCeil = (int) Math.ceil(length / 100.0d);
            double length2 = str.length() * 50;
            Double.isNaN(length2);
            int iCeil2 = (int) Math.ceil(length2 / 100.0d);
            return str.substring(0, iCeil) + a('*', iCeil2) + str.substring(iCeil + iCeil2);
        } catch (IndexOutOfBoundsException unused) {
            return "";
        }
    }
}
