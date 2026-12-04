package com.cm.base.infoc.e;

import android.content.ContentValues;
import android.text.TextUtils;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static String b() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        while (sb.length() < 6) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public static String a() {
        String str = System.currentTimeMillis() + b();
        h.a("产生sessionid:".concat(String.valueOf(str)));
        return str;
    }

    public static ContentValues bf(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("=")) {
            return null;
        }
        h.a("转换数据：".concat(String.valueOf(str)));
        ContentValues contentValues = new ContentValues();
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length > 1) {
                contentValues.put(strArrSplit[0], strArrSplit[1]);
            } else {
                contentValues.put(strArrSplit[0], "");
            }
        }
        return contentValues;
    }
}
