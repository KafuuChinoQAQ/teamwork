package com.ss.android.socialbase.downloader.impls;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class i implements com.ss.android.socialbase.downloader.downloader.l {
    @Override // com.ss.android.socialbase.downloader.downloader.l
    public int a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        String strC = com.ss.android.socialbase.downloader.j.d.c(String.format("%s_%s", str, str2));
        if (TextUtils.isEmpty(strC)) {
            return 0;
        }
        return strC.hashCode();
    }
}
