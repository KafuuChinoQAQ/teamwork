package com.alipay.sdk.i;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class n {
    public static String a(Context context) {
        if (com.alipay.sdk.app.a.uc()) {
            return "https://mobilegw.alipaydev.com/mgw.htm";
        }
        if (context == null) {
            return com.alipay.sdk.a.a.f1123a;
        }
        String str = com.alipay.sdk.a.a.f1123a;
        return TextUtils.isEmpty(str) ? com.alipay.sdk.a.a.f1123a : str;
    }
}
