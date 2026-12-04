package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.smtt.utils.TbsLog;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes.dex */
final class an extends Handler {
    an(Looper looper) {
        super(looper);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0242  */
    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        FileOutputStream fileOutputStreamB;
        String str;
        String str2;
        int i = message.what;
        if (i != 108) {
            switch (i) {
                case 100:
                    boolean z = message.arg1 == 1;
                    boolean zB = TbsDownloader.b(true, false, false, message.arg2 == 1);
                    if (message.obj != null && (message.obj instanceof TbsDownloader.TbsDownloaderCallback)) {
                        TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + zB);
                        String str3 = "";
                        if (TbsDownloader.c != null && TbsDownloader.c.getApplicationContext() != null && TbsDownloader.c.getApplicationContext().getApplicationInfo() != null) {
                            str3 = TbsDownloader.c.getApplicationContext().getApplicationInfo().packageName;
                        }
                        if (!zB || z) {
                            ((TbsDownloader.TbsDownloaderCallback) message.obj).onNeedDownloadFinish(zB, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                        } else if ("com.tencent.mm".equals(str3) || TbsConfig.APP_QQ.equals(str3)) {
                            TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + zB);
                            ((TbsDownloader.TbsDownloaderCallback) message.obj).onNeedDownloadFinish(zB, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                        }
                    }
                    if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && zB) {
                        TbsDownloader.startDownload(TbsDownloader.c);
                        break;
                    }
                    break;
                case 102:
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                    int iA = TbsShareManager.isThirdPartyApp(TbsDownloader.c) ? TbsShareManager.a(TbsDownloader.c, false) : aq.a().m(TbsDownloader.c);
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + iA);
                    TbsDownloader.g.a(iA);
                    TbsLogReport.getInstance(TbsDownloader.c).dailyReport();
                    break;
                case 103:
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_CONTINUEINSTALL_TBSCORE");
                    if (message.arg1 != 0) {
                        aq.a().a((Context) message.obj, false);
                    } else {
                        aq.a().a((Context) message.obj, true);
                    }
                    break;
                case 104:
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_UPLOAD_TBSLOG");
                    TbsLogReport.getInstance(TbsDownloader.c).reportTbsLog();
                    break;
            }
        }
        FileLock fileLockA = null;
        if (TbsShareManager.isThirdPartyApp(TbsDownloader.c)) {
            fileOutputStreamB = null;
        } else {
            fileOutputStreamB = com.tencent.smtt.utils.k.b(TbsDownloader.c, false, "tbs_download_lock_file" + TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + ".txt");
            if (fileOutputStreamB != null) {
                fileLockA = com.tencent.smtt.utils.k.a(TbsDownloader.c, fileOutputStreamB);
                if (fileLockA == null) {
                    QbSdk.m.onDownloadFinish(TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING);
                    TbsLog.i(TbsDownloader.LOGTAG, "file lock locked,wx or qq is downloading");
                    TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(-203);
                    str = TbsDownloader.LOGTAG;
                    str2 = "MSG_START_DOWNLOAD_DECOUPLECORE return #1";
                    TbsLog.i(str, str2);
                    return;
                }
            } else if (com.tencent.smtt.utils.k.a(TbsDownloader.c)) {
                TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(-204);
                str = TbsDownloader.LOGTAG;
                str2 = "MSG_START_DOWNLOAD_DECOUPLECORE return #2";
                TbsLog.i(str, str2);
                return;
            }
        }
        boolean z2 = message.arg1 == 1;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(TbsDownloader.c);
        if (!TbsDownloader.b(false, z2, 108 == message.what, true)) {
            QbSdk.m.onDownloadFinish(110);
        } else if (z2 && aq.a().b(TbsDownloader.c, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
            QbSdk.m.onDownloadFinish(TbsListener.ErrorCode.DOWNLOAD_HAS_COPY_TBS_ERROR);
            tbsDownloadConfig.setDownloadInterruptCode(-213);
        } else if (tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
            TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(-215);
            TbsDownloader.g.b(z2, 108 == message.what);
        } else {
            QbSdk.m.onDownloadFinish(110);
        }
        TbsLog.i(TbsDownloader.LOGTAG, "------freeFileLock called :");
        com.tencent.smtt.utils.k.a(fileLockA, fileOutputStreamB);
    }
}
