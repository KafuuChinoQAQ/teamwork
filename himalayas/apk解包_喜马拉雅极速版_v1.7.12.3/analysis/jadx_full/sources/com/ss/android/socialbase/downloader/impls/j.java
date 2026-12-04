package com.ss.android.socialbase.downloader.impls;

import com.ss.android.socialbase.downloader.downloader.r;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class j implements r {
    @Override // com.ss.android.socialbase.downloader.downloader.r
    public long bi(int i, int i2) {
        if (i == 1) {
            return 3000L;
        }
        if (i == 2) {
            return 15000L;
        }
        if (i == 3) {
            return com.umeng.commonsdk.proguard.c.d;
        }
        if (i > 3) {
            return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        }
        return 0L;
    }
}
