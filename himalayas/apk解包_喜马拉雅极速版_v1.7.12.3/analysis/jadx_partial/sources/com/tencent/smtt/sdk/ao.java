package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;

/* JADX INFO: loaded from: classes.dex */
final class ao implements com.tencent.smtt.utils.n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TbsDownloadConfig f3719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f3720b;

    ao(TbsDownloadConfig tbsDownloadConfig, boolean z) {
        this.f3719a = tbsDownloadConfig;
        this.f3720b = z;
    }

    @Override // com.tencent.smtt.utils.n.a
    public void a(int i) {
        TbsDownloadConfig tbsDownloadConfig;
        int i2;
        this.f3719a.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
        this.f3719a.commit();
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i);
        if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i == 200) {
            this.f3719a.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
            this.f3719a.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L);
            this.f3719a.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
            this.f3719a.commit();
        }
        if (i >= 300) {
            if (this.f3720b) {
                tbsDownloadConfig = this.f3719a;
                i2 = -107;
            } else {
                tbsDownloadConfig = this.f3719a;
                i2 = -207;
            }
            tbsDownloadConfig.setDownloadInterruptCode(i2);
        }
    }
}
