package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;

/* JADX INFO: loaded from: classes.dex */
final class o implements TbsListener {
    o() {
    }

    @Override // com.tencent.smtt.sdk.TbsListener
    public void onDownloadFinish(int i) {
        if (TbsDownloader.needDownloadDecoupleCore()) {
            TbsLog.i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is true", true);
            TbsDownloader.f3626a = true;
            return;
        }
        TbsLog.i("QbSdk", "onDownloadFinish needDownloadDecoupleCore is false", true);
        TbsDownloader.f3626a = false;
        if (QbSdk.D != null) {
            QbSdk.D.onDownloadFinish(i);
        }
        if (QbSdk.E != null) {
            QbSdk.E.onDownloadFinish(i);
        }
    }

    @Override // com.tencent.smtt.sdk.TbsListener
    public void onDownloadProgress(int i) {
        if (QbSdk.E != null) {
            QbSdk.E.onDownloadProgress(i);
        }
        if (QbSdk.D != null) {
            QbSdk.D.onDownloadProgress(i);
        }
    }

    @Override // com.tencent.smtt.sdk.TbsListener
    public void onInstallFinish(int i) {
        if (i != 200) {
        }
        QbSdk.setTBSInstallingStatus(false);
        TbsDownloader.f3626a = false;
        TbsDownloader.f3626a = TbsDownloader.startDecoupleCoreIfNeeded();
        if (QbSdk.D != null) {
            QbSdk.D.onInstallFinish(i);
        }
        if (QbSdk.E != null) {
            QbSdk.E.onInstallFinish(i);
        }
    }
}
