package com.ximalaya.ting.android.hybridview.h;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    public static String kV(String str) {
        String host;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Uri uri = Uri.parse(str);
        return (uri == null || (host = uri.getHost()) == null) ? str : host;
    }
}
