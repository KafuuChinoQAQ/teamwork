package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.utils.TbsLog;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.DexClassLoader;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.Properties;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
class aq {
    private static aq d;
    private FileLock f;
    private FileOutputStream g;
    private static final ReentrantLock i = new ReentrantLock();
    private static final Lock j = new ReentrantLock();
    private static FileLock l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ThreadLocal<Integer> f3722a = new ar();
    private static Handler m = null;
    private static final Long[][] n = {new Long[]{44006L, 39094008L}, new Long[]{44005L, 39094008L}, new Long[]{43910L, 38917816L}, new Long[]{44027L, 39094008L}, new Long[]{44028L, 39094008L}, new Long[]{44029L, 39094008L}, new Long[]{44030L, 39094008L}, new Long[]{44032L, 39094008L}, new Long[]{44033L, 39094008L}, new Long[]{44034L, 39094008L}, new Long[]{43909L, 38917816L}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f3723b = false;
    static final FileFilter c = new as();
    private static int o = 0;
    private static boolean p = false;
    private int e = 0;
    private boolean h = false;
    private boolean k = false;

    private aq() {
        if (m == null) {
            m = new at(this, ap.a().getLooper());
        }
    }

    private void A(Context context) {
        TbsLogReport tbsLogReport;
        int i2;
        TbsLog.i("TbsInstaller", "TbsInstaller--renameShareDir");
        File fileF = f(context, 0);
        File fileQ = q(context);
        if (fileF == null || fileQ == null) {
            return;
        }
        boolean zRenameTo = fileF.renameTo(fileQ);
        if (context != null && "com.tencent.mm".equals(context.getApplicationContext().getApplicationInfo().packageName)) {
            if (zRenameTo) {
                tbsLogReport = TbsLogReport.getInstance(context);
                i2 = TbsListener.ErrorCode.RENAME_SUCCESS;
            } else {
                tbsLogReport = TbsLogReport.getInstance(context);
                i2 = TbsListener.ErrorCode.RENAME_FAIL;
            }
            tbsLogReport.setInstallErrorCode(i2, " ");
        }
        f(context, false);
    }

    private void B(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--renameTbsCoreCopyDir");
        File fileF = f(context, 1);
        File fileQ = q(context);
        if (fileF == null || fileQ == null) {
            return;
        }
        fileF.renameTo(fileQ);
        f(context, false);
    }

    private void C(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--clearNewTbsCore");
        File fileF = f(context, 0);
        if (fileF != null) {
            com.tencent.smtt.utils.k.a(fileF, false);
        }
        am.a(context).b(0, 5);
        am.a(context).c(-1);
        QbSdk.a(context, "TbsInstaller::clearNewTbsCore forceSysWebViewInner!");
    }

    static synchronized aq a() {
        if (d == null) {
            synchronized (aq.class) {
                if (d == null) {
                    d = new aq();
                }
            }
        }
        return d;
    }

    private void a(int i2, String str, Context context) throws Throwable {
        BufferedInputStream bufferedInputStream;
        new File(str).delete();
        TbsLog.i("TbsInstaller", "Local tbs apk(" + str + ") is deleted!", true);
        File file = new File(context.getDir("tbs", 0), "core_unzip_tmp");
        if (file.canRead()) {
            File file2 = new File(file, "tbs.conf");
            Properties properties = new Properties();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                    try {
                        try {
                            properties.load(bufferedInputStream);
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
                            try {
                                properties.setProperty("tbs_local_installation", "true");
                                properties.store(bufferedOutputStream2, (String) null);
                                TbsLog.i("TbsInstaller", "TBS_LOCAL_INSTALLATION is set!", true);
                                try {
                                    bufferedOutputStream2.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                bufferedInputStream.close();
                            } catch (Throwable th) {
                                th = th;
                                bufferedOutputStream = bufferedOutputStream2;
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                if (bufferedInputStream == null) {
                                    throw th;
                                }
                                try {
                                    bufferedInputStream.close();
                                    throw th;
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = null;
            }
        }
    }

    public static void a(Context context) {
        String str;
        String str2;
        if (v(context)) {
            return;
        }
        if (a(context, "core_unzip_tmp")) {
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_TBS_UNZIP_FOLDER_NAME"));
            str = "TbsInstaller";
            str2 = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_UNZIP_FOLDER_NAME";
        } else if (a(context, "core_share_backup_tmp")) {
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_BACKUP_TBSCORE_FOLDER_NAME"));
            str = "TbsInstaller";
            str2 = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_BACKUP_TBSCORE_FOLDER_NAME";
        } else {
            if (!a(context, "core_copy_tmp")) {
                return;
            }
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_TBS_COPY_FOLDER_NAME"));
            str = "TbsInstaller";
            str2 = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_COPY_FOLDER_NAME";
        }
        TbsLog.e(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:120:0x031f A[Catch: Exception -> 0x051d, all -> 0x0537, TryCatch #10 {Exception -> 0x051d, blocks: (B:76:0x023f, B:78:0x026f, B:79:0x0272, B:81:0x0290, B:83:0x0299, B:98:0x02f6, B:120:0x031f, B:121:0x032d, B:123:0x0330, B:125:0x033e, B:127:0x034a, B:129:0x0356, B:131:0x035c, B:134:0x0369, B:136:0x037f, B:138:0x0385, B:139:0x03a5, B:142:0x03db, B:145:0x03f5, B:148:0x041f, B:150:0x042f, B:152:0x0435, B:156:0x0442, B:157:0x0448, B:159:0x0453, B:160:0x0459, B:162:0x0464, B:164:0x0489, B:166:0x0499, B:171:0x04cc, B:170:0x04b2, B:165:0x0492, B:161:0x045d, B:140:0x03d6, B:102:0x02fc, B:176:0x04d5, B:181:0x04de, B:180:0x04db, B:113:0x0313, B:117:0x0319, B:182:0x04df, B:184:0x050a, B:188:0x0522), top: B:220:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0330 A[Catch: Exception -> 0x051d, all -> 0x0537, TryCatch #10 {Exception -> 0x051d, blocks: (B:76:0x023f, B:78:0x026f, B:79:0x0272, B:81:0x0290, B:83:0x0299, B:98:0x02f6, B:120:0x031f, B:121:0x032d, B:123:0x0330, B:125:0x033e, B:127:0x034a, B:129:0x0356, B:131:0x035c, B:134:0x0369, B:136:0x037f, B:138:0x0385, B:139:0x03a5, B:142:0x03db, B:145:0x03f5, B:148:0x041f, B:150:0x042f, B:152:0x0435, B:156:0x0442, B:157:0x0448, B:159:0x0453, B:160:0x0459, B:162:0x0464, B:164:0x0489, B:166:0x0499, B:171:0x04cc, B:170:0x04b2, B:165:0x0492, B:161:0x045d, B:140:0x03d6, B:102:0x02fc, B:176:0x04d5, B:181:0x04de, B:180:0x04db, B:113:0x0313, B:117:0x0319, B:182:0x04df, B:184:0x050a, B:188:0x0522), top: B:220:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03da  */
    /* JADX WARN: Code duplicated, block: B:154:0x043d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0440  */
    /* JADX WARN: Code duplicated, block: B:159:0x0453 A[Catch: Exception -> 0x051d, all -> 0x0537, TryCatch #10 {Exception -> 0x051d, blocks: (B:76:0x023f, B:78:0x026f, B:79:0x0272, B:81:0x0290, B:83:0x0299, B:98:0x02f6, B:120:0x031f, B:121:0x032d, B:123:0x0330, B:125:0x033e, B:127:0x034a, B:129:0x0356, B:131:0x035c, B:134:0x0369, B:136:0x037f, B:138:0x0385, B:139:0x03a5, B:142:0x03db, B:145:0x03f5, B:148:0x041f, B:150:0x042f, B:152:0x0435, B:156:0x0442, B:157:0x0448, B:159:0x0453, B:160:0x0459, B:162:0x0464, B:164:0x0489, B:166:0x0499, B:171:0x04cc, B:170:0x04b2, B:165:0x0492, B:161:0x045d, B:140:0x03d6, B:102:0x02fc, B:176:0x04d5, B:181:0x04de, B:180:0x04db, B:113:0x0313, B:117:0x0319, B:182:0x04df, B:184:0x050a, B:188:0x0522), top: B:220:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:161:0x045d A[Catch: Exception -> 0x051d, all -> 0x0537, TryCatch #10 {Exception -> 0x051d, blocks: (B:76:0x023f, B:78:0x026f, B:79:0x0272, B:81:0x0290, B:83:0x0299, B:98:0x02f6, B:120:0x031f, B:121:0x032d, B:123:0x0330, B:125:0x033e, B:127:0x034a, B:129:0x0356, B:131:0x035c, B:134:0x0369, B:136:0x037f, B:138:0x0385, B:139:0x03a5, B:142:0x03db, B:145:0x03f5, B:148:0x041f, B:150:0x042f, B:152:0x0435, B:156:0x0442, B:157:0x0448, B:159:0x0453, B:160:0x0459, B:162:0x0464, B:164:0x0489, B:166:0x0499, B:171:0x04cc, B:170:0x04b2, B:165:0x0492, B:161:0x045d, B:140:0x03d6, B:102:0x02fc, B:176:0x04d5, B:181:0x04de, B:180:0x04db, B:113:0x0313, B:117:0x0319, B:182:0x04df, B:184:0x050a, B:188:0x0522), top: B:220:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0489 A[Catch: Exception -> 0x051d, all -> 0x0537, TryCatch #10 {Exception -> 0x051d, blocks: (B:76:0x023f, B:78:0x026f, B:79:0x0272, B:81:0x0290, B:83:0x0299, B:98:0x02f6, B:120:0x031f, B:121:0x032d, B:123:0x0330, B:125:0x033e, B:127:0x034a, B:129:0x0356, B:131:0x035c, B:134:0x0369, B:136:0x037f, B:138:0x0385, B:139:0x03a5, B:142:0x03db, B:145:0x03f5, B:148:0x041f, B:150:0x042f, B:152:0x0435, B:156:0x0442, B:157:0x0448, B:159:0x0453, B:160:0x0459, B:162:0x0464, B:164:0x0489, B:166:0x0499, B:171:0x04cc, B:170:0x04b2, B:165:0x0492, B:161:0x045d, B:140:0x03d6, B:102:0x02fc, B:176:0x04d5, B:181:0x04de, B:180:0x04db, B:113:0x0313, B:117:0x0319, B:182:0x04df, B:184:0x050a, B:188:0x0522), top: B:220:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0492 A[Catch: Exception -> 0x051d, all -> 0x0537, TRY_LEAVE, TryCatch #10 {Exception -> 0x051d, blocks: (B:76:0x023f, B:78:0x026f, B:79:0x0272, B:81:0x0290, B:83:0x0299, B:98:0x02f6, B:120:0x031f, B:121:0x032d, B:123:0x0330, B:125:0x033e, B:127:0x034a, B:129:0x0356, B:131:0x035c, B:134:0x0369, B:136:0x037f, B:138:0x0385, B:139:0x03a5, B:142:0x03db, B:145:0x03f5, B:148:0x041f, B:150:0x042f, B:152:0x0435, B:156:0x0442, B:157:0x0448, B:159:0x0453, B:160:0x0459, B:162:0x0464, B:164:0x0489, B:166:0x0499, B:171:0x04cc, B:170:0x04b2, B:165:0x0492, B:161:0x045d, B:140:0x03d6, B:102:0x02fc, B:176:0x04d5, B:181:0x04de, B:180:0x04db, B:113:0x0313, B:117:0x0319, B:182:0x04df, B:184:0x050a, B:188:0x0522), top: B:220:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:206:0x04d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0313 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x03da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:? A[Catch: Exception -> 0x051d, all -> 0x0537, SYNTHETIC, TryCatch #10 {Exception -> 0x051d, blocks: (B:76:0x023f, B:78:0x026f, B:79:0x0272, B:81:0x0290, B:83:0x0299, B:98:0x02f6, B:120:0x031f, B:121:0x032d, B:123:0x0330, B:125:0x033e, B:127:0x034a, B:129:0x0356, B:131:0x035c, B:134:0x0369, B:136:0x037f, B:138:0x0385, B:139:0x03a5, B:142:0x03db, B:145:0x03f5, B:148:0x041f, B:150:0x042f, B:152:0x0435, B:156:0x0442, B:157:0x0448, B:159:0x0453, B:160:0x0459, B:162:0x0464, B:164:0x0489, B:166:0x0499, B:171:0x04cc, B:170:0x04b2, B:165:0x0492, B:161:0x045d, B:140:0x03d6, B:102:0x02fc, B:176:0x04d5, B:181:0x04de, B:180:0x04db, B:113:0x0313, B:117:0x0319, B:182:0x04df, B:184:0x050a, B:188:0x0522), top: B:220:0x023b }] */
    @TargetApi(11)
    public void a(Context context, Context context2, int i2) {
        Exception exc;
        File fileF;
        Exception exc2;
        Properties properties;
        Throwable th;
        BufferedInputStream bufferedInputStream;
        boolean z;
        boolean z2;
        File fileB;
        TbsLogReport tbsLogReport;
        String str;
        int i3;
        SharedPreferences sharedPreferences;
        String str2;
        File[] fileArrListFiles;
        int i4;
        File file;
        String strA;
        String property;
        BufferedInputStream bufferedInputStream2;
        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-524);
        if (c(context2)) {
            return;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread start!  tbsCoreTargetVer is " + i2);
        if ((Build.VERSION.SDK_INT >= 11 ? context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).getInt("tbs_precheck_disable_version", -1) == i2) {
            TbsLog.e("TbsInstaller", "TbsInstaller-copyTbsCoreInThread -- version:" + i2 + " is disabled by preload_x5_check!");
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-525);
            return;
        }
        if (!t(context2)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-526);
            return;
        }
        boolean zTryLock = j.tryLock();
        TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread #1 locked is " + zTryLock);
        if (!zTryLock) {
            b();
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-538);
            return;
        }
        i.lock();
        try {
            try {
                int iC = am.a(context2).c("copy_core_ver");
                int iB = am.a(context2).b("copy_status");
                if (iC == i2) {
                    QbSdk.m.onInstallFinish(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS);
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-528);
                    i.unlock();
                    j.unlock();
                    b();
                    return;
                }
                int i5 = i(context2);
                TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread tbsCoreInstalledVer=" + i5);
                if (i5 == i2) {
                    QbSdk.m.onInstallFinish(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS);
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-528);
                    TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread return have same version is " + i5);
                    i.unlock();
                    j.unlock();
                    b();
                    return;
                }
                int iB2 = am.a(context2).b();
                if ((iB2 > 0 && i2 > iB2) || (iC > 0 && i2 > iC)) {
                    o(context2);
                }
                if (iB == 3 && i5 > 0 && (i2 > i5 || i2 == 88888888)) {
                    o(context2);
                    TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread -- update TBS.....", true);
                    iB = -1;
                }
                if (!com.tencent.smtt.utils.k.b(context2)) {
                    long jA = com.tencent.smtt.utils.y.a();
                    long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context2).getDownloadMinFreeSpace();
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-529);
                    TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "rom is not enough when copying tbs core! curAvailROM=" + jA + ",minReqRom=" + downloadMinFreeSpace);
                    i.unlock();
                    j.unlock();
                    b();
                    return;
                }
                if (iB > 0 && (TbsShareManager.isThirdPartyApp(context2) || TbsDownloadConfig.getInstance(context2).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) != 1 || i2 == h(context2))) {
                    TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread return have copied is " + h(context2));
                    i.unlock();
                    j.unlock();
                    b();
                    return;
                }
                if (iB == 0) {
                    int iC2 = am.a(context2).c("copy_retry_num");
                    if (iC2 > 2) {
                        TbsLogReport.getInstance(context2).setInstallErrorCode(211, "exceed copy retry num!");
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-530);
                        i.unlock();
                        j.unlock();
                        b();
                        return;
                    }
                    am.a(context2).a("copy_retry_num", iC2 + 1);
                }
                File fileQ = q(context);
                fileF = (TbsShareManager.isThirdPartyApp(context2) || TbsDownloadConfig.getInstance(context2).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) != 1) ? f(context2, 1) : p(context2);
                try {
                    if (fileQ == null || fileF == null) {
                        if (fileQ == null) {
                            TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "src-dir is null when copying tbs core!");
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-535);
                        }
                        if (fileF == null) {
                            TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_TMPDIR_ERROR, "dst-dir is null when copying tbs core!");
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-536);
                        }
                    } else {
                        am.a(context2).a(i2, 0);
                        com.tencent.smtt.utils.x xVar = new com.tencent.smtt.utils.x();
                        xVar.a(fileQ);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-551);
                        boolean zA = com.tencent.smtt.utils.k.a(fileQ, fileF, c);
                        if (TbsDownloadConfig.getInstance(context2).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                            TbsShareManager.b(context2);
                        }
                        TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        if (zA) {
                            xVar.b(fileQ);
                            if (!xVar.a()) {
                                TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread copy-verify fail!");
                                com.tencent.smtt.utils.k.a(fileF, true);
                                TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "TbsCopy-Verify fail after copying tbs core!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-531);
                                i.unlock();
                                j.unlock();
                                b();
                                return;
                            }
                            try {
                                try {
                                    File file2 = new File(fileF, "1");
                                    properties = new Properties();
                                    try {
                                        if (file2.exists()) {
                                            BufferedInputStream bufferedInputStream3 = new BufferedInputStream(new FileInputStream(file2));
                                            try {
                                                properties.load(bufferedInputStream3);
                                                bufferedInputStream2 = bufferedInputStream3;
                                                z = true;
                                            } catch (Exception e) {
                                                bufferedInputStream = bufferedInputStream3;
                                                exc2 = e;
                                                try {
                                                    exc2.printStackTrace();
                                                    if (bufferedInputStream != null) {
                                                        try {
                                                            bufferedInputStream.close();
                                                        } catch (IOException e2) {
                                                            e2.printStackTrace();
                                                        }
                                                    }
                                                    z = true;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    if (bufferedInputStream != null) {
                                                        throw th;
                                                    }
                                                    try {
                                                        bufferedInputStream.close();
                                                        throw th;
                                                    } catch (IOException e3) {
                                                        e3.printStackTrace();
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                bufferedInputStream = bufferedInputStream3;
                                                if (bufferedInputStream != null) {
                                                    throw th;
                                                }
                                                bufferedInputStream.close();
                                                throw th;
                                            }
                                        } else {
                                            z = false;
                                            bufferedInputStream2 = null;
                                        }
                                        if (bufferedInputStream2 != null) {
                                            try {
                                                bufferedInputStream2.close();
                                            } catch (IOException e4) {
                                                e4.printStackTrace();
                                            }
                                        }
                                    } catch (Exception e5) {
                                        exc2 = e5;
                                        bufferedInputStream = null;
                                        exc2.printStackTrace();
                                        if (bufferedInputStream != null) {
                                            bufferedInputStream.close();
                                        }
                                        z = true;
                                        if (z) {
                                            fileArrListFiles = fileF.listFiles();
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-552);
                                            i4 = 0;
                                            while (true) {
                                                if (i4 < fileArrListFiles.length) {
                                                    file = fileArrListFiles[i4];
                                                    if (!"1".equals(file.getName())) {
                                                        strA = com.tencent.smtt.utils.a.a(file);
                                                        property = properties.getProperty(file.getName(), "");
                                                        if (property.equals("")) {
                                                        }
                                                        TbsLog.e("TbsInstaller", "md5_check_failure for (" + file.getName() + ") targetMd5:" + property + ", realMd5:" + strA);
                                                        z2 = false;
                                                    }
                                                    i4++;
                                                } else {
                                                    z2 = true;
                                                }
                                            }
                                        } else {
                                            z2 = true;
                                        }
                                        TbsLog.i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                        if (!z) {
                                        }
                                        TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                        f(context2, true);
                                        fileB = ak.b(context);
                                        if (fileB != null) {
                                            if (TbsDownloader.getOverSea(context2)) {
                                                str2 = "x5.oversea.tbs.org";
                                            } else {
                                                str2 = "x5.tbs.org";
                                            }
                                            ak.a(new File(fileB, str2), context2);
                                        }
                                        am.a(context2).a(i2, 1);
                                        if (this.k) {
                                            tbsLogReport = TbsLogReport.getInstance(context2);
                                            str = "continueInstallWithout core success";
                                        } else {
                                            tbsLogReport = TbsLogReport.getInstance(context2);
                                            str = "success";
                                        }
                                        tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, str);
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                                        TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i2);
                                        if (Build.VERSION.SDK_INT >= 11) {
                                            sharedPreferences = context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4);
                                            i3 = 0;
                                        } else {
                                            i3 = 0;
                                            sharedPreferences = context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
                                        }
                                        try {
                                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                            editorEdit.putInt("tbs_preload_x5_counter", i3);
                                            editorEdit.putInt("tbs_preload_x5_recorder", i3);
                                            editorEdit.putInt("tbs_preload_x5_version", i2);
                                            editorEdit.commit();
                                        } catch (Throwable th4) {
                                            TbsLog.e("TbsInstaller", "Init tbs_preload_x5_counter#2 exception:" + Log.getStackTraceString(th4));
                                        }
                                        com.tencent.smtt.utils.y.a(context2);
                                        i.unlock();
                                        j.unlock();
                                        b();
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    bufferedInputStream = null;
                                }
                            } catch (Exception e6) {
                                exc2 = e6;
                                properties = null;
                            }
                            if (z) {
                                fileArrListFiles = fileF.listFiles();
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-552);
                                i4 = 0;
                                while (true) {
                                    if (i4 < fileArrListFiles.length) {
                                        file = fileArrListFiles[i4];
                                        if (!"1".equals(file.getName()) && !file.getName().endsWith(".dex") && !"tbs.conf".equals(file.getName()) && !file.isDirectory() && !file.getName().endsWith(".prof")) {
                                            strA = com.tencent.smtt.utils.a.a(file);
                                            property = properties.getProperty(file.getName(), "");
                                            if (property.equals("") && strA.equals(property)) {
                                                TbsLog.i("TbsInstaller", "md5_check_success for (" + file.getName() + ")");
                                            } else {
                                                TbsLog.e("TbsInstaller", "md5_check_failure for (" + file.getName() + ") targetMd5:" + property + ", realMd5:" + strA);
                                                z2 = false;
                                            }
                                        }
                                        i4++;
                                    } else {
                                        z2 = true;
                                    }
                                }
                            } else {
                                z2 = true;
                            }
                            TbsLog.i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                            if (!z && !z2) {
                                TbsLog.e("TbsInstaller", "copyTbsCoreInThread - md5 incorrect -> delete destTmpDir!");
                                com.tencent.smtt.utils.k.a(fileF, true);
                                TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "TbsCopy-Verify md5 fail after copying tbs core!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-532);
                                i.unlock();
                                j.unlock();
                                b();
                                return;
                            }
                            TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                            f(context2, true);
                            fileB = ak.b(context);
                            if (fileB != null && fileB.exists()) {
                                if (TbsDownloader.getOverSea(context2)) {
                                    str2 = "x5.oversea.tbs.org";
                                } else {
                                    str2 = "x5.tbs.org";
                                }
                                ak.a(new File(fileB, str2), context2);
                            }
                            am.a(context2).a(i2, 1);
                            if (this.k) {
                                tbsLogReport = TbsLogReport.getInstance(context2);
                                str = "continueInstallWithout core success";
                            } else {
                                tbsLogReport = TbsLogReport.getInstance(context2);
                                str = "success";
                            }
                            tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, str);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                            TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i2);
                            if (Build.VERSION.SDK_INT >= 11) {
                                sharedPreferences = context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                sharedPreferences = context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
                            }
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            editorEdit2.putInt("tbs_preload_x5_counter", i3);
                            editorEdit2.putInt("tbs_preload_x5_recorder", i3);
                            editorEdit2.putInt("tbs_preload_x5_version", i2);
                            editorEdit2.commit();
                            com.tencent.smtt.utils.y.a(context2);
                        } else {
                            TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread fail!");
                            am.a(context2).a(i2, 2);
                            com.tencent.smtt.utils.k.a(fileF, false);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-534);
                            TbsLogReport.getInstance(context2).setInstallErrorCode(212, "copy fail!");
                        }
                    }
                } catch (Exception e7) {
                    exc = e7;
                    TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_EXCEPTION, exc.toString());
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-537);
                    try {
                        com.tencent.smtt.utils.k.a(fileF, false);
                        am.a(context2).a(0, -1);
                    } catch (Exception e8) {
                        TbsLog.e("TbsInstaller", "[TbsInstaller-copyTbsCoreInThread] delete dstTmpDir throws exception:" + e8.getMessage() + Constants.ACCEPT_TIME_SEPARATOR_SP + e8.getCause());
                    }
                }
                i.unlock();
                j.unlock();
                b();
            } catch (Exception e9) {
                exc = e9;
                fileF = null;
            }
        } catch (Throwable th6) {
            i.unlock();
            j.unlock();
            b();
            throw th6;
        }
    }

    private boolean a(Context context, File file) {
        return a(context, file, false);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private boolean a(Context context, File file, boolean z) {
        TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs start");
        if (!com.tencent.smtt.utils.k.c(file)) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_INVALID, "apk is invalid!");
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-520);
            return false;
        }
        try {
            File dir = context.getDir("tbs", 0);
            File file2 = z ? new File(dir, "core_share_decouple") : new File(dir, "core_unzip_tmp");
            if (file2.exists() && TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) != 1) {
                com.tencent.smtt.utils.k.b(file2);
            }
        } catch (Throwable th) {
            TbsLog.e("TbsInstaller", "TbsInstaller-unzipTbs -- delete unzip folder if exists exception" + Log.getStackTraceString(th));
        }
        File fileF = z ? f(context, 2) : f(context, 0);
        if (fileF == null) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_DIR_ERROR, "tmp unzip dir is null!");
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-521);
            return false;
        }
        try {
            try {
                try {
                    com.tencent.smtt.utils.k.a(fileF);
                    if (z) {
                        com.tencent.smtt.utils.k.a(fileF, true);
                    }
                    boolean zA = com.tencent.smtt.utils.k.a(file, fileF);
                    if (zA) {
                        zA = a(fileF, context);
                    }
                    if (z) {
                        for (String str : fileF.list()) {
                            File file3 = new File(fileF, str);
                            if (file3.getName().endsWith(".dex")) {
                                file3.delete();
                            }
                        }
                        try {
                            new File(s(context), "x5.tbs").delete();
                        } catch (Exception unused) {
                        }
                    }
                    if (zA) {
                        f(context, true);
                        if (z) {
                            File fileP = p(context);
                            com.tencent.smtt.utils.k.a(fileP, true);
                            fileF.renameTo(fileP);
                            TbsShareManager.b(context);
                        }
                    } else {
                        com.tencent.smtt.utils.k.b(fileF);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-522);
                        TbsLog.e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#1! exist:" + fileF.exists());
                    }
                    TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs done");
                    return zA;
                } catch (Exception e) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, e);
                    if ((fileF != null && fileF.exists()) && fileF != null) {
                        try {
                            com.tencent.smtt.utils.k.b(fileF);
                            TbsLog.e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + fileF.exists());
                        } catch (Throwable th2) {
                            TbsLog.e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:" + Log.getStackTraceString(th2));
                        }
                    }
                    TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs done");
                    return false;
                }
            } catch (IOException e2) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_IO_ERROR, e2);
                if ((fileF != null && fileF.exists()) && fileF != null) {
                    try {
                        com.tencent.smtt.utils.k.b(fileF);
                        TbsLog.e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + fileF.exists());
                    } catch (Throwable th3) {
                        TbsLog.e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:" + Log.getStackTraceString(th3));
                    }
                }
                TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs done");
                return false;
            }
        } catch (Throwable th4) {
            TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs done");
            throw th4;
        }
    }

    static boolean a(Context context, String str) {
        String str2;
        String str3;
        File file = new File(context.getDir("tbs", 0), str);
        if (!file.exists()) {
            str2 = "TbsInstaller";
            str3 = "TbsInstaller-isPrepareTbsCore, #1";
        } else {
            if (new File(file, "tbs.conf").exists()) {
                TbsLog.i("TbsInstaller", "TbsInstaller-isPrepareTbsCore, #3");
                return true;
            }
            str2 = "TbsInstaller";
            str3 = "TbsInstaller-isPrepareTbsCore, #2";
        }
        TbsLog.i(str2, str3);
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private boolean a(File file, Context context) throws Throwable {
        Properties properties;
        boolean z;
        boolean z2;
        TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity - " + file + ", " + context);
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file2 = new File(file, "1");
                properties = new Properties();
                try {
                    if (file2.exists()) {
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
                        try {
                            properties.load(bufferedInputStream2);
                            bufferedInputStream = bufferedInputStream2;
                            z = true;
                        } catch (Exception e) {
                            e = e;
                            bufferedInputStream = bufferedInputStream2;
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            z = true;
                        } catch (Throwable th) {
                            th = th;
                            bufferedInputStream = bufferedInputStream2;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } else {
                        z = false;
                    }
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            } catch (Exception e6) {
                e = e6;
                properties = null;
            }
            TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity - need_check:" + z);
            if (z) {
                File[] fileArrListFiles = file.listFiles();
                int i2 = 0;
                while (true) {
                    if (i2 < fileArrListFiles.length) {
                        File file3 = fileArrListFiles[i2];
                        if (!"1".equals(file3.getName()) && !file3.getName().endsWith(".dex") && !"tbs.conf".equals(file3.getName()) && !file3.isDirectory() && !file3.getName().endsWith(".prof")) {
                            String strA = com.tencent.smtt.utils.a.a(file3);
                            String property = properties.getProperty(file3.getName(), "");
                            if (property.equals("") || !property.equals(strA)) {
                                TbsLog.e("TbsInstaller", "md5_check_failure for (" + file3.getName() + ") targetMd5:" + property + ", realMd5:" + strA);
                                z2 = false;
                            } else {
                                TbsLog.i("TbsInstaller", "md5_check_success for (" + file3.getName() + ")");
                            }
                        }
                        i2++;
                    } else {
                        z2 = true;
                    }
                }
            } else {
                z2 = true;
            }
            TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity - md5_check_success:" + z2);
            if (!z || z2) {
                TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity success!");
                return true;
            }
            TbsLog.e("TbsInstaller", "finalCheckForTbsCoreValidity - Verify failed after unzipping!");
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:263:0x04e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @TargetApi(11)
    public void b(Context context, String str, int i2) throws Throwable {
        Throwable th;
        boolean z;
        int iC;
        String strD;
        TbsLogReport tbsLogReport;
        int iU;
        String str2;
        String strD2;
        String str3;
        String absolutePath;
        boolean z2;
        TbsLogReport tbsLogReport2;
        String str4;
        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-501);
        boolean z3 = true;
        if (c(context)) {
            TbsLog.i("TbsInstaller", "isTbsLocalInstalled --> no installation!", true);
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-502);
            return;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsApkPath=" + str);
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreTargetVer=" + i2);
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread currentProcessId=" + Process.myPid());
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread currentThreadName=" + Thread.currentThread().getName());
        boolean z4 = false;
        if ((Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).getInt("tbs_precheck_disable_version", -1) == i2) {
            TbsLog.e("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- version:" + i2 + " is disabled by preload_x5_check!");
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-503);
            return;
        }
        if (!com.tencent.smtt.utils.k.b(context)) {
            long jA = com.tencent.smtt.utils.y.a();
            long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-504);
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "rom is not enough when installing tbs core! curAvailROM=" + jA + ",minReqRom=" + downloadMinFreeSpace);
            return;
        }
        if (!t(context)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-505);
            return;
        }
        boolean zTryLock = j.tryLock();
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread locked =" + zTryLock);
        if (!zTryLock) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-519);
            b();
            return;
        }
        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-507);
        i.lock();
        try {
            int iC2 = am.a(context).c("copy_core_ver");
            int iB = am.a(context).b();
            TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreCopyVer =" + iC2);
            TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreInstallVer =" + iB);
            TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreTargetVer =" + i2);
            if ((iB > 0 && i2 > iB) || (iC2 > 0 && i2 > iC2)) {
                o(context);
            }
            int iC3 = am.a(context).c();
            int i3 = i(context);
            TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread installStatus1=" + iC3);
            TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreInstalledVer=" + i3);
            if (iC3 < 0 || iC3 >= 2) {
                if (iC3 == 3 && i3 > 0 && (i2 > i3 || i2 == 88888888)) {
                    o(context);
                    TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- update TBS.....", true);
                    iC3 = -1;
                }
                z = false;
            } else {
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- retry.....", true);
                z = true;
            }
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-508);
            TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread installStatus2=" + iC3);
            if (iC3 < 1) {
                TbsLog.i("TbsInstaller", "STEP 2/2 begin installation.....", true);
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-509);
                if (z) {
                    int iC4 = am.a(context).c("unzip_retry_num");
                    if (iC4 > 10) {
                        TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, "exceed unzip retry num!");
                        C(context);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-510);
                        try {
                            i.unlock();
                            j.unlock();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        try {
                            b();
                            return;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                    am.a(context).b(iC4 + 1);
                }
                if (str == null) {
                    strD2 = am.a(context).d("install_apk_path");
                    if (strD2 == null) {
                        TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_PATH_ERROR, "apk path is null!");
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                        try {
                            i.unlock();
                            j.unlock();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        try {
                            b();
                            return;
                        } catch (Exception e4) {
                            e4.printStackTrace();
                            return;
                        }
                    }
                } else {
                    strD2 = str;
                }
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread apkPath =" + strD2);
                iC = c(context, strD2);
                if (iC == 0) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-512);
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_VERSION_ERROR, "apk version is 0!");
                    try {
                        i.unlock();
                        j.unlock();
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                    try {
                        b();
                        return;
                    } catch (Exception e6) {
                        e6.printStackTrace();
                        return;
                    }
                }
                am.a(context).a("install_apk_path", strD2);
                am.a(context).b(iC, 0);
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-548);
                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                    if (!a(context, new File(strD2), true)) {
                        TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, "unzipTbsApk failed", TbsLogReport.EventType.TYPE_INSTALL_DECOUPLE);
                        try {
                            i.unlock();
                            j.unlock();
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                        try {
                            b();
                            return;
                        } catch (Exception e8) {
                            e8.printStackTrace();
                            return;
                        }
                    }
                } else if (!a(context, new File(strD2))) {
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, "unzipTbsApk failed");
                    try {
                        i.unlock();
                        j.unlock();
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                    try {
                        b();
                        return;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        return;
                    }
                }
                if (z) {
                    int iB2 = am.a(context).b("unlzma_status");
                    if (iB2 > 5) {
                        TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, "exceed unlzma retry num!");
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-553);
                        C(context);
                        ak.c(context);
                        TbsDownloadConfig.getInstance(context).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                        TbsDownloadConfig.getInstance(context).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, true);
                        TbsDownloadConfig.getInstance(context).commit();
                        try {
                            i.unlock();
                            j.unlock();
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        try {
                            b();
                            return;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            return;
                        }
                    }
                    am.a(context).d(iB2 + 1);
                }
                TbsLog.i("TbsInstaller", "unlzma begin");
                int i4 = TbsDownloadConfig.getInstance().mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                if (i(context) != 0) {
                    Object objA = QbSdk.a(context, "can_unlzma", (Bundle) null);
                    if ((objA == null || !(objA instanceof Boolean)) ? false : ((Boolean) objA).booleanValue()) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("responseCode", i4);
                        if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                            str3 = "unzip_temp_path";
                            absolutePath = p(context).getAbsolutePath();
                        } else {
                            str3 = "unzip_temp_path";
                            absolutePath = f(context, 0).getAbsolutePath();
                        }
                        bundle.putString(str3, absolutePath);
                        Object objA2 = QbSdk.a(context, "unlzma", bundle);
                        if (objA2 == null) {
                            TbsLog.i("TbsInstaller", "unlzma return null");
                            tbsLogReport2 = TbsLogReport.getInstance(context);
                            str4 = "unlzma is null";
                        } else {
                            if (!(objA2 instanceof Boolean)) {
                                if (!(objA2 instanceof Bundle)) {
                                    if (objA2 instanceof Throwable) {
                                        TbsLog.i("TbsInstaller", "unlzma failure because Throwable" + Log.getStackTraceString((Throwable) objA2));
                                        TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNLZMA_FAIURE, (Throwable) objA2);
                                    }
                                    z2 = false;
                                }
                                if (!z2) {
                                    try {
                                        i.unlock();
                                        j.unlock();
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                    }
                                    try {
                                        b();
                                        return;
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                        return;
                                    }
                                }
                            } else if (((Boolean) objA2).booleanValue()) {
                                TbsLog.i("TbsInstaller", "unlzma success");
                            } else {
                                TbsLog.i("TbsInstaller", "unlzma return false");
                                tbsLogReport2 = TbsLogReport.getInstance(context);
                                str4 = "unlzma return false";
                            }
                            z2 = true;
                            if (!z2) {
                                i.unlock();
                                j.unlock();
                                b();
                                return;
                            }
                        }
                        tbsLogReport2.setInstallErrorCode(TbsListener.ErrorCode.UNLZMA_FAIURE, str4);
                        z2 = false;
                        if (!z2) {
                            i.unlock();
                            j.unlock();
                            b();
                            return;
                        }
                    }
                }
                TbsLog.i("TbsInstaller", "unlzma finished");
                am.a(context).b(iC, 1);
            } else {
                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                    if (str == null) {
                        strD = am.a(context).d("install_apk_path");
                        if (strD == null) {
                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_PATH_ERROR, "apk path is null!");
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                            try {
                                i.unlock();
                                j.unlock();
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                            try {
                                b();
                                return;
                            } catch (Exception e16) {
                                e16.printStackTrace();
                                return;
                            }
                        }
                    } else {
                        strD = str;
                    }
                    a(context, new File(strD), true);
                }
                iC = 0;
            }
            if (iC3 < 2) {
                if (z) {
                    int iC5 = am.a(context).c("dexopt_retry_num");
                    if (iC5 > 10) {
                        TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, "exceed dexopt retry num!");
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-514);
                        C(context);
                        try {
                            i.unlock();
                            j.unlock();
                        } catch (Exception e17) {
                            e17.printStackTrace();
                        }
                        try {
                            b();
                            return;
                        } catch (Exception e18) {
                            e18.printStackTrace();
                            return;
                        }
                    }
                    am.a(context).a(iC5 + 1);
                }
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-549);
                if (!h(context, 0)) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-515);
                    try {
                        i.unlock();
                        j.unlock();
                    } catch (Exception e19) {
                        e19.printStackTrace();
                    }
                    try {
                        b();
                        return;
                    } catch (Exception e20) {
                        e20.printStackTrace();
                        return;
                    }
                }
                am.a(context).b(iC, 2);
                TbsLog.i("TbsInstaller", "STEP 2/2 installation completed! you can restart!", true);
                TbsLog.i("TbsInstaller", "STEP 2/2 installation completed! you can restart! version:" + i2);
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-516);
                try {
                    SharedPreferences.Editor editorEdit = (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit();
                    editorEdit.putInt("tbs_preload_x5_counter", 0);
                    editorEdit.putInt("tbs_preload_x5_recorder", 0);
                    editorEdit.putInt("tbs_preload_x5_version", i2);
                    editorEdit.commit();
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-517);
                } catch (Throwable th2) {
                    TbsLog.e("TbsInstaller", "Init tbs_preload_x5_counter#1 exception:" + Log.getStackTraceString(th2));
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-518);
                }
                if (i2 == 88888888) {
                    a(i2, str, context);
                }
                if (this.k) {
                    tbsLogReport = TbsLogReport.getInstance(context);
                    iU = u(context);
                    str2 = "continueInstallWithout core success";
                } else {
                    tbsLogReport = TbsLogReport.getInstance(context);
                    iU = u(context);
                    str2 = "success";
                }
                tbsLogReport.setInstallErrorCode(iU, str2);
                try {
                    i.unlock();
                    j.unlock();
                } catch (Exception e21) {
                    e21.printStackTrace();
                }
                try {
                    b();
                } catch (Exception e22) {
                    e22.printStackTrace();
                }
                if (!z4) {
                    throw th;
                }
                QbSdk.m.onInstallFinish(TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
                throw th;
            }
            if (iC3 == 2) {
                try {
                    QbSdk.m.onInstallFinish(200);
                } catch (Throwable th3) {
                    th = th3;
                    z4 = true;
                }
            } else {
                z3 = false;
            }
            try {
                i.unlock();
                j.unlock();
            } catch (Exception e23) {
                e23.printStackTrace();
            }
            try {
                b();
            } catch (Exception e24) {
                e24.printStackTrace();
            }
            if (z3) {
                QbSdk.m.onInstallFinish(TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private boolean b(Context context, File file) {
        try {
            File[] fileArrListFiles = file.listFiles(new ay(this));
            int length = fileArrListFiles.length;
            if (Build.VERSION.SDK_INT < 16 && context.getPackageName() != null && context.getPackageName().equalsIgnoreCase(TbsConfig.APP_DEMO)) {
                try {
                    Thread.sleep(5000L);
                } catch (Exception unused) {
                }
            }
            ClassLoader classLoader = context.getClassLoader();
            for (int i2 = 0; i2 < length; i2++) {
                TbsLog.i("TbsInstaller", "jarFile: " + fileArrListFiles[i2].getAbsolutePath());
                new DexClassLoader(fileArrListFiles[i2].getAbsolutePath(), file.getAbsolutePath(), null, classLoader);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOPT_EXCEPTION, e.toString());
            TbsLog.i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return false;
        }
    }

    private boolean c(Context context, File file) {
        try {
            File file2 = new File(file, "tbs_sdk_extension_dex.jar");
            File file3 = new File(file, "tbs_sdk_extension_dex.dex");
            new DexClassLoader(file2.getAbsolutePath(), file.getAbsolutePath(), null, context.getClassLoader());
            String strA = g.a(context, file3.getAbsolutePath());
            if (TextUtils.isEmpty(strA)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, "can not find oat command");
                return false;
            }
            for (File file4 : file.listFiles(new az(this))) {
                String strSubstring = file4.getName().substring(0, file4.getName().length() - 4);
                Runtime.getRuntime().exec("/system/bin/dex2oat " + strA.replaceAll("tbs_sdk_extension_dex", strSubstring) + " --dex-location=" + a().q(context) + File.separator + strSubstring + ".jar").waitFor();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, e);
            return false;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized boolean c(Context context, boolean z) {
        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy");
        boolean z2 = false;
        try {
            if (!t(context)) {
                return false;
            }
            boolean zTryLock = i.tryLock();
            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy Locked =" + zTryLock);
            if (zTryLock) {
                try {
                    int iB = am.a(context).b("copy_status");
                    int iA = a(false, context);
                    TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy copyStatus =" + iB);
                    TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer =" + iA);
                    if (iB == 1) {
                        if (iA == 0) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer = 0", true);
                        } else if (z) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer != 0", true);
                        }
                        y(context);
                        z2 = true;
                    }
                    i.unlock();
                } catch (Throwable th) {
                    i.unlock();
                    throw th;
                }
            }
            b();
            return z2;
        } catch (Throwable th2) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.COPY_EXCEPTION, th2.toString());
            QbSdk.a(context, "TbsInstaller::enableTbsCoreFromCopy exception:" + Log.getStackTraceString(th2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0044 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:13:0x0046 A[Catch: Exception -> 0x00c1, all -> 0x00db, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x00c1, blocks: (B:9:0x003e, B:13:0x0046, B:24:0x00b0, B:28:0x00bd, B:26:0x00b7, B:27:0x00bc), top: B:41:0x003e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0091 A[Catch: all -> 0x00b6, TryCatch #0 {all -> 0x00b6, blocks: (B:15:0x006b, B:17:0x0091, B:19:0x009a, B:20:0x00a1, B:22:0x00a8), top: B:38:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:19:0x009a A[Catch: all -> 0x00b6, TryCatch #0 {all -> 0x00b6, blocks: (B:15:0x006b, B:17:0x0091, B:19:0x009a, B:20:0x00a1, B:22:0x00a8), top: B:38:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a8 A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #0 {all -> 0x00b6, blocks: (B:15:0x006b, B:17:0x0091, B:19:0x009a, B:20:0x00a1, B:22:0x00a8), top: B:38:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0044, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0046, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized boolean d(Context context, boolean z) {
        boolean z2;
        boolean zTryLock;
        int iC;
        int iA;
        if (context == null) {
            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip canRenameTmpDir =" + z);
            TbsLog.i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #1 ");
            z2 = false;
            if (!t(context)) {
                return false;
            }
            TbsLog.i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #2 ");
            zTryLock = i.tryLock();
            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip locked=" + zTryLock);
            if (zTryLock) {
                iC = am.a(context).c();
                TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip installStatus=" + iC);
                iA = a(false, context);
                if (iC == 2) {
                    TbsLog.i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #4 ");
                    if (iA == 0) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer = 0", false);
                    } else if (z) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer != 0", false);
                    }
                    x(context);
                    z2 = true;
                }
                i.unlock();
            }
            b();
            return z2;
        }
        if ("com.tencent.mm".equals(context.getApplicationContext().getApplicationInfo().packageName)) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INSTALL_FROM_UNZIP, " ");
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip canRenameTmpDir =" + z);
        TbsLog.i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #1 ");
        z2 = false;
        try {
            if (!t(context)) {
                return false;
            }
            TbsLog.i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #2 ");
            zTryLock = i.tryLock();
            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip locked=" + zTryLock);
            if (zTryLock) {
                try {
                    iC = am.a(context).c();
                    TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip installStatus=" + iC);
                    iA = a(false, context);
                    if (iC == 2) {
                        TbsLog.i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #4 ");
                        if (iA == 0) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer = 0", false);
                        } else if (z) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer != 0", false);
                        }
                        x(context);
                        z2 = true;
                    }
                    i.unlock();
                } catch (Throwable th) {
                    i.unlock();
                    throw th;
                }
            }
            b();
            return z2;
        } catch (Exception e) {
            QbSdk.a(context, "TbsInstaller::enableTbsCoreFromUnzip Exception: " + e);
            e.printStackTrace();
        }
        throw th;
    }

    private boolean e(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    private synchronized boolean e(Context context, boolean z) {
        return false;
    }

    private void f(Context context, boolean z) {
        if (context == null) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, "setTmpFolderCoreToRead context is null");
            return;
        }
        try {
            File file = new File(context.getDir("tbs", 0), "tmp_folder_core_to_read.conf");
            if (!z) {
                com.tencent.smtt.utils.k.b(file);
            } else if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, "setTmpFolderCoreToRead Exception message is " + e.getMessage() + " Exception cause is " + e.getCause());
        }
    }

    private boolean h(Context context, int i2) {
        File fileF;
        boolean z;
        TbsLog.i("TbsInstaller", "TbsInstaller-doTbsDexOpt start - dirMode: " + i2);
        boolean z2 = false;
        try {
            switch (i2) {
                case 0:
                    if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                        return true;
                    }
                    fileF = f(context, 0);
                    break;
                case 1:
                    fileF = f(context, 1);
                    break;
                case 2:
                    fileF = q(context);
                    break;
                default:
                    TbsLog.e("TbsInstaller", "doDexoptOrDexoat mode error: " + i2);
                    return false;
            }
            try {
                String property = System.getProperty("java.vm.version");
                z = property != null && property.startsWith("2");
            } catch (Throwable th) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, th);
            }
            boolean z3 = Build.VERSION.SDK_INT == 23;
            boolean z4 = TbsDownloadConfig.getInstance(context).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, false);
            if (z && z3 && !z4) {
                z2 = true;
            }
            if (z2 && c(context, fileF)) {
                TbsLog.i("TbsInstaller", "doTbsDexOpt -- doDexoatForArtVm");
                return true;
            }
            if (!z) {
                TbsLog.i("TbsInstaller", "doTbsDexOpt -- doDexoptForDavlikVM");
                return b(context, fileF);
            }
            TbsLog.i("TbsInstaller", "doTbsDexOpt -- is ART mode, skip!");
            TbsLog.i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOPT_EXCEPTION, e.toString());
        }
    }

    static File s(Context context) {
        File file = new File(context.getDir("tbs", 0), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    private int u(Context context) {
        boolean z = am.a(context).d() == 1;
        boolean z2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
        if (z) {
            return z2 ? TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS : TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS;
        }
        if (z2) {
            return TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS;
        }
        return 200;
    }

    private static boolean v(Context context) {
        String str;
        String str2;
        if (context == null) {
            str = "TbsInstaller";
            str2 = "TbsInstaller-getTmpFolderCoreToRead, #1";
        } else {
            try {
                if (new File(context.getDir("tbs", 0), "tmp_folder_core_to_read.conf").exists()) {
                    TbsLog.i("TbsInstaller", "TbsInstaller-getTmpFolderCoreToRead, #2");
                    return true;
                }
                TbsLog.i("TbsInstaller", "TbsInstaller-getTmpFolderCoreToRead, #3");
                return false;
            } catch (Exception unused) {
                str = "TbsInstaller";
                str2 = "TbsInstaller-getTmpFolderCoreToRead, #4";
            }
        }
        TbsLog.i(str, str2);
        return true;
    }

    private boolean w(Context context) {
        boolean tbsCoreLoadRenameFileLockEnable;
        TbsLog.i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #1 ");
        try {
            tbsCoreLoadRenameFileLockEnable = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            tbsCoreLoadRenameFileLockEnable = true;
        }
        TbsLog.i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #2  enabled is " + tbsCoreLoadRenameFileLockEnable);
        l = !tbsCoreLoadRenameFileLockEnable ? ca.a().b(context) : com.tencent.smtt.utils.k.f(context);
        if (l == null) {
            TbsLog.i("TbsInstaller", "getTbsCoreRenameFileLock## failed!");
            return false;
        }
        TbsLog.i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock true ");
        return true;
    }

    private void x(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip");
        if (!w(context)) {
            TbsLog.i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            z(context);
            A(context);
            TbsLog.i("TbsInstaller", "after renameTbsCoreShareDir");
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.i("TbsInstaller", "is thirdapp and not chmod");
            } else {
                TbsLog.i("TbsInstaller", "prepare to shareTbsCore");
                TbsShareManager.a(context);
            }
            am.a(context).a(0);
            am.a(context).b(0);
            am.a(context).d(0);
            am.a(context).a("incrupdate_retry_num", 0);
            am.a(context).b(0, 3);
            am.a(context).a("");
            am.a(context).c(-1);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i2 <= 0 || i2 == a().h(context) || i2 != a().i(context)) {
                    TbsLog.i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip #1 deCoupleCoreVersion is " + i2 + " getTbsCoreShareDecoupleCoreVersion is " + a().h(context) + " getTbsCoreInstalledVerInNolock is " + a().i(context));
                } else {
                    n(context);
                }
            }
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsShareManager.writeCoreInfoForThirdPartyApp(context, m(context), true);
            }
            f3722a.set(0);
            o = 0;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from unzip:" + th.toString());
            TbsLog.e("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip Exception", true);
        }
        g(context);
    }

    private void y(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy");
        if (!w(context)) {
            TbsLog.i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            z(context);
            B(context);
            TbsShareManager.a(context);
            am.a(context).a(0, 3);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i2 <= 0 || i2 == a().h(context) || i2 != a().i(context)) {
                    TbsLog.i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy #1 deCoupleCoreVersion is " + i2 + " getTbsCoreShareDecoupleCoreVersion is " + a().h(context) + " getTbsCoreInstalledVerInNolock is " + a().i(context));
                } else {
                    n(context);
                }
            }
            f3722a.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from copy:" + e.toString());
        }
        g(context);
    }

    private void z(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--deleteOldCore");
        com.tencent.smtt.utils.k.a(q(context), false);
    }

    int a(String str) throws Throwable {
        if (str == null) {
            return 0;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(new File(str), "tbs.conf");
            if (!file.exists()) {
                return 0;
            }
            Properties properties = new Properties();
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream2);
                bufferedInputStream2.close();
                String property = properties.getProperty("tbs_core_version");
                if (property == null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return 0;
                }
                int i2 = Integer.parseInt(property);
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
                return i2;
            } catch (Exception unused3) {
                bufferedInputStream = bufferedInputStream2;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (IOException unused6) {
            }
        }
        return 0;
    }

    public int a(boolean z, Context context) {
        if (z || f3722a.get().intValue() <= 0) {
            f3722a.set(Integer.valueOf(i(context)));
        }
        return f3722a.get().intValue();
    }

    File a(Context context, int i2, boolean z) {
        File dir = context.getDir("tbs", 0);
        String str = "";
        switch (i2) {
            case 0:
                str = "core_unzip_tmp";
                break;
            case 1:
                str = "core_copy_tmp";
                break;
            case 2:
                str = "core_unzip_tmp_decouple";
                break;
            case 3:
                str = "core_share_backup";
                break;
            case 4:
                str = "core_share_backup_tmp";
                break;
        }
        File file = new File(dir, str);
        if (file.isDirectory() || (z && file.mkdir())) {
            return file;
        }
        return null;
    }

    public void a(Context context, int i2) {
        f(context, true);
        am.a(context).b(i2, 2);
    }

    void a(Context context, Bundle bundle) {
        if (bundle == null || context == null) {
            return;
        }
        Object[] objArr = {context, bundle};
        Message message = new Message();
        message.what = 3;
        message.obj = objArr;
        m.sendMessage(message);
    }

    void a(Context context, File file, int i2) {
        TbsLog.i("TbsInstaller", "unzipTbsCoreToThirdAppTmp,ctx=" + context + "File=" + file + "coreVersion=" + i2);
        if (file == null || context == null) {
            return;
        }
        Object[] objArr = {context, file, Integer.valueOf(i2)};
        Message message = new Message();
        message.what = 4;
        message.obj = objArr;
        m.sendMessage(message);
    }

    void a(Context context, String str, int i2) {
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCore tbsApkPath=" + str);
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCore tbsCoreTargetVer=" + i2);
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCore currentProcessId=" + Process.myPid());
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCore currentThreadName=" + Thread.currentThread().getName());
        Object[] objArr = {context, str, Integer.valueOf(i2)};
        Message message = new Message();
        message.what = 1;
        message.obj = objArr;
        m.sendMessage(message);
    }

    void a(Context context, boolean z) throws Throwable {
        int iC;
        int iB;
        String strD;
        int iC2;
        int iB2;
        boolean z2 = true;
        if (z) {
            this.k = true;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessId=" + Process.myPid());
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentThreadName=" + Thread.currentThread().getName());
        if (t(context)) {
            if (i.tryLock()) {
                try {
                    iC = am.a(context).c();
                    iB = am.a(context).b();
                    strD = am.a(context).d("install_apk_path");
                    iC2 = am.a(context).c("copy_core_ver");
                    iB2 = am.a(context).b("copy_status");
                    i.unlock();
                } catch (Throwable th) {
                    i.unlock();
                    throw th;
                }
            } else {
                strD = null;
                iC = -1;
                iB = 0;
                iC2 = 0;
                iB2 = -1;
            }
            b();
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore installStatus=" + iC);
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreInstallVer=" + iB);
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsApkPath=" + strD);
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreCopyVer=" + iC2);
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore copyStatus=" + iB2);
            if (TbsShareManager.isThirdPartyApp(context)) {
                c(context, TbsShareManager.a(context, false));
                return;
            }
            int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            if (i2 != 1 && i2 != 2 && i2 != 4) {
                z2 = false;
            }
            if (!z2 && i2 != 0) {
                Bundle bundle = new Bundle();
                bundle.putInt("operation", 10001);
                a(context, bundle);
            }
            if (iC > -1 && iC < 2) {
                a(context, strD, iB);
            }
            if (iB2 == 0) {
                b(context, iC2);
            }
        }
    }

    public synchronized boolean a(Context context, Context context2) {
        TbsLog.i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp");
        if (p) {
            return true;
        }
        p = true;
        new au(this, context2, context).start();
        return true;
    }

    public boolean a(Context context, File[] fileArr) {
        return false;
    }

    Context b(Context context, String str) {
        try {
            if (context.getPackageName() == str || !TbsPVConfig.getInstance(context).isEnableNoCoreGray()) {
                return context.createPackageContext(str, 2);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    File b(Context context, Context context2) {
        File file = new File(context2.getDir("tbs", 0), "core_share");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        return null;
    }

    synchronized void b() {
        int i2 = this.e;
        this.e = i2 - 1;
        if (i2 <= 1 && this.h) {
            TbsLog.i("TbsInstaller", "releaseTbsInstallingFileLock without skip");
            com.tencent.smtt.utils.k.a(this.f, this.g);
            this.h = false;
            return;
        }
        TbsLog.i("TbsInstaller", "releaseTbsInstallingFileLock with skip");
    }

    public void b(Context context) {
        f(context, true);
        am.a(context).b(h(context), 2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:102:0x03ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:105:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:106:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:107:0x0414  */
    /* JADX WARN: Code duplicated, block: B:66:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0326  */
    /* JADX WARN: Code duplicated, block: B:93:0x0339  */
    /* JADX WARN: Code duplicated, block: B:99:0x035a  */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x03e0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x03f9, please report this as an issue */
    void b(Context context, Bundle bundle) throws Throwable {
        int i2;
        TbsLogReport tbsLogReport;
        StringBuilder sb;
        TbsLogReport tbsLogReport2;
        StringBuilder sb2;
        TbsDownloadConfig tbsDownloadConfig;
        int i3;
        if (c(context)) {
            tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            i3 = -539;
        } else {
            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread");
            if (bundle == null || context == null) {
                return;
            }
            if (!com.tencent.smtt.utils.k.b(context)) {
                long jA = com.tencent.smtt.utils.y.a();
                long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "rom is not enough when patching tbs core! curAvailROM=" + jA + ",minReqRom=" + downloadMinFreeSpace);
                tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
                i3 = -540;
            } else if (t(context)) {
                boolean zTryLock = j.tryLock();
                TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread locked=" + zTryLock);
                if (!zTryLock) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-547);
                    b();
                    return;
                }
                Bundle bundleA = null;
                try {
                    QbSdk.setTBSInstallingStatus(true);
                    if (i(context) > 0 && am.a(context).d() != 1) {
                        int i4 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                        if ((i4 == 1 || i4 == 2 || i4 == 4) || i4 == 0) {
                            i2 = 2;
                        } else {
                            int iC = am.a(context).c("incrupdate_retry_num");
                            if (iC > 5) {
                                TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread exceed incrupdate num");
                                String string = bundle.getString("old_apk_location");
                                String string2 = bundle.getString("new_apk_location");
                                String string3 = bundle.getString("diff_file_location");
                                if (!TextUtils.isEmpty(string)) {
                                    com.tencent.smtt.utils.k.b(new File(string));
                                }
                                if (!TextUtils.isEmpty(string2)) {
                                    com.tencent.smtt.utils.k.b(new File(string2));
                                }
                                if (!TextUtils.isEmpty(string3)) {
                                    com.tencent.smtt.utils.k.b(new File(string3));
                                }
                                TbsDownloadConfig.getInstance(context).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                TbsDownloadConfig.getInstance(context).commit();
                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_INCR_UPDATE, "incrUpdate exceed retry max num");
                                j.unlock();
                                b();
                                TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                QbSdk.setTBSInstallingStatus(false);
                                return;
                            }
                            am.a(context).a("incrupdate_retry_num", iC + 1);
                            File fileS = s(context);
                            if (fileS == null || !new File(fileS, "x5.tbs").exists()) {
                                i2 = 2;
                            } else {
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-550);
                                bundleA = QbSdk.a(context, bundle);
                                if (bundleA == null) {
                                    try {
                                        try {
                                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_ERROR_DETAIL, "result null : " + bundle.getInt("new_core_ver"));
                                            i2 = 1;
                                        } catch (Exception e) {
                                            e = e;
                                            i2 = 1;
                                            TbsLog.i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                            e.printStackTrace();
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, e.toString());
                                            j.unlock();
                                            b();
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                            TbsDownloadConfig.getInstance(context).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                            TbsDownloadConfig.getInstance(context).commit();
                                            if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                                tbsLogReport = TbsLogReport.getInstance(context);
                                                sb = new StringBuilder();
                                                sb.append("incrUpdate fail! patch ret=");
                                                sb.append(1);
                                                tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_FAIL, sb.toString());
                                                QbSdk.setTBSInstallingStatus(false);
                                                return;
                                            }
                                            tbsLogReport2 = TbsLogReport.getInstance(context);
                                            sb2 = new StringBuilder();
                                            sb2.append("decouple incrUpdate fail! patch ret=");
                                            sb2.append(1);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        i2 = 1;
                                        j.unlock();
                                        b();
                                        if (i2 == 0) {
                                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                            am.a(context).a("incrupdate_retry_num", 0);
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                            am.a(context).b(0, -1);
                                            am.a(context).c(1);
                                            String string4 = bundleA.getString("apk_path");
                                            ak.a(new File(string4), context);
                                            b(context, string4, bundleA.getInt("tbs_core_ver"));
                                            if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                                am.a(context).c(-1);
                                            }
                                        } else if (i2 != 2) {
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                            TbsDownloadConfig.getInstance(context).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                            TbsDownloadConfig.getInstance(context).commit();
                                            if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, "decouple incrUpdate fail! patch ret=" + i2);
                                            } else {
                                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_FAIL, "incrUpdate fail! patch ret=" + i2);
                                            }
                                        } else {
                                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                        }
                                        QbSdk.setTBSInstallingStatus(false);
                                        throw th;
                                    }
                                } else {
                                    i2 = bundleA.getInt("patch_result");
                                    if (i2 != 0) {
                                        try {
                                            try {
                                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_ERROR_DETAIL, "result " + i2 + " : " + bundle.getInt("new_core_ver"));
                                            } catch (Exception e2) {
                                                e = e2;
                                                TbsLog.i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                                e.printStackTrace();
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, e.toString());
                                                j.unlock();
                                                b();
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                                TbsDownloadConfig.getInstance(context).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                TbsDownloadConfig.getInstance(context).commit();
                                                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                                    tbsLogReport = TbsLogReport.getInstance(context);
                                                    sb = new StringBuilder();
                                                    sb.append("incrUpdate fail! patch ret=");
                                                    sb.append(1);
                                                    tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_FAIL, sb.toString());
                                                    QbSdk.setTBSInstallingStatus(false);
                                                    return;
                                                }
                                                tbsLogReport2 = TbsLogReport.getInstance(context);
                                                sb2 = new StringBuilder();
                                                sb2.append("decouple incrUpdate fail! patch ret=");
                                                sb2.append(1);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j.unlock();
                                            b();
                                            if (i2 == 0) {
                                                TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                am.a(context).a("incrupdate_retry_num", 0);
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                am.a(context).b(0, -1);
                                                am.a(context).c(1);
                                                String string5 = bundleA.getString("apk_path");
                                                ak.a(new File(string5), context);
                                                b(context, string5, bundleA.getInt("tbs_core_ver"));
                                                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                                    am.a(context).c(-1);
                                                }
                                            } else if (i2 != 2) {
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                                TbsDownloadConfig.getInstance(context).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                TbsDownloadConfig.getInstance(context).commit();
                                                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, "decouple incrUpdate fail! patch ret=" + i2);
                                                } else {
                                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_FAIL, "incrUpdate fail! patch ret=" + i2);
                                                }
                                            } else {
                                                TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                            }
                                            QbSdk.setTBSInstallingStatus(false);
                                            throw th;
                                        }
                                    }
                                }
                            }
                        }
                        j.unlock();
                        b();
                        if (i2 == 0) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                            am.a(context).a("incrupdate_retry_num", 0);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                            am.a(context).b(0, -1);
                            am.a(context).c(1);
                            String string6 = bundleA.getString("apk_path");
                            ak.a(new File(string6), context);
                            b(context, string6, bundleA.getInt("tbs_core_ver"));
                            if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                am.a(context).c(-1);
                            }
                        } else if (i2 == 2) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                        } else {
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                            TbsDownloadConfig.getInstance(context).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                            TbsDownloadConfig.getInstance(context).commit();
                            if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                tbsLogReport2 = TbsLogReport.getInstance(context);
                                sb2 = new StringBuilder();
                                sb2.append("decouple incrUpdate fail! patch ret=");
                                sb2.append(i2);
                                tbsLogReport2.setInstallErrorCode(TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, sb2.toString());
                            } else {
                                tbsLogReport = TbsLogReport.getInstance(context);
                                sb = new StringBuilder();
                                sb.append("incrUpdate fail! patch ret=");
                                sb.append(i2);
                                tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_FAIL, sb.toString());
                            }
                        }
                        QbSdk.setTBSInstallingStatus(false);
                        return;
                    }
                    QbSdk.setTBSInstallingStatus(false);
                    j.unlock();
                    b();
                    TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                    QbSdk.setTBSInstallingStatus(false);
                    return;
                } catch (Exception e3) {
                    e = e3;
                    i2 = 2;
                } catch (Throwable th3) {
                    th = th3;
                    i2 = 2;
                    j.unlock();
                    b();
                    if (i2 == 0) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                        am.a(context).a("incrupdate_retry_num", 0);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                        am.a(context).b(0, -1);
                        am.a(context).c(1);
                        String string7 = bundleA.getString("apk_path");
                        ak.a(new File(string7), context);
                        b(context, string7, bundleA.getInt("tbs_core_ver"));
                        if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                            am.a(context).c(-1);
                        }
                    } else if (i2 != 2) {
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                        TbsDownloadConfig.getInstance(context).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                        TbsDownloadConfig.getInstance(context).commit();
                        if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, "decouple incrUpdate fail! patch ret=" + i2);
                        } else {
                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_FAIL, "incrUpdate fail! patch ret=" + i2);
                        }
                    } else {
                        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                    }
                    QbSdk.setTBSInstallingStatus(false);
                    throw th;
                }
            } else {
                tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
                i3 = -541;
            }
        }
        tbsDownloadConfig.setInstallInterruptCode(i3);
    }

    void b(Context context, boolean z) {
        String str;
        String str2;
        File fileF;
        if (QbSdk.f3599b) {
            return;
        }
        if (Build.VERSION.SDK_INT < 8) {
            TbsLog.e("TbsInstaller", "android version < 2.1 no need install X5 core", true);
            return;
        }
        try {
            if (!TbsShareManager.isThirdPartyApp(context) && (fileF = f(context, 2)) != null && fileF.exists()) {
                com.tencent.smtt.utils.k.a(fileF, false);
            }
        } catch (Throwable unused) {
        }
        TbsLog.i("TbsInstaller", "Tbsinstaller installTbsCoreIfNeeded #1 ");
        if (v(context)) {
            TbsLog.i("TbsInstaller", "Tbsinstaller installTbsCoreIfNeeded #2 ");
            if (a(context, "core_unzip_tmp") && d(context, z)) {
                str = "TbsInstaller";
                str2 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromUnzip!!";
            } else if (a(context, "core_share_backup_tmp") && e(context, z)) {
                str = "TbsInstaller";
                str2 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromBackup!!";
            } else if (!a(context, "core_copy_tmp") || !c(context, z)) {
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, error !!", true);
                return;
            } else {
                str = "TbsInstaller";
                str2 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromCopy!!";
            }
            TbsLog.i(str, str2, true);
        }
    }

    boolean b(Context context, int i2) throws Throwable {
        if (TbsDownloader.getOverSea(context)) {
            return false;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTbsCore targetTbsCoreVer=" + i2);
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentProcessId=" + Process.myPid());
        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentThreadName=" + Thread.currentThread().getName());
        Context contextD = d(context, i2);
        if (contextD == null) {
            TbsLog.i("TbsInstaller", "TbsInstaller--installLocalTbsCore copy from null");
            return false;
        }
        Object[] objArr = {contextD, context, Integer.valueOf(i2)};
        Message message = new Message();
        message.what = 2;
        message.obj = objArr;
        m.sendMessage(message);
        return true;
    }

    public boolean b(Context context, File file, int i2) {
        TbsLog.i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread #1");
        boolean zA = a(context, file, false);
        TbsLog.i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread result is " + zA);
        if (zA) {
            a().a(context, i2);
        }
        return zA;
    }

    int c(Context context, String str) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
        if (packageArchiveInfo != null) {
            return packageArchiveInfo.versionCode;
        }
        return 0;
    }

    File c(Context context, Context context2) {
        File file = new File(context2.getDir("tbs", 0), "core_share_decouple");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        return null;
    }

    void c(Context context, int i2) {
        int i3;
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreForThirdPartyApp");
        if (i2 > 0 && (i3 = i(context)) != i2) {
            Context contextE = TbsShareManager.e(context);
            if (contextE != null || TbsShareManager.getHostCorePathAppDefined() != null) {
                TbsLog.i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp hostContext != null");
                a(context, contextE);
            } else if (i3 <= 0) {
                TbsLog.i("TbsInstaller", "TbsInstaller--installTbsCoreForThirdPartyApp hostContext == null");
                QbSdk.a(context, "TbsInstaller::installTbsCoreForThirdPartyApp forceSysWebViewInner #2");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086 A[Catch: IOException -> 0x006f, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x006f, blocks: (B:15:0x006b, B:31:0x0086), top: B:44:0x0019 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    boolean c(Context context) throws Throwable {
        BufferedInputStream bufferedInputStream;
        File file = new File(q(context), "tbs.conf");
        boolean z = 0;
        z = 0;
        if (!file.exists()) {
            return false;
        }
        boolean properties = new Properties();
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        try {
                            properties.load(bufferedInputStream);
                            boolean zBooleanValue = Boolean.valueOf(properties.getProperty("tbs_local_installation", Bugly.SDK_IS_DEV)).booleanValue();
                            if (zBooleanValue) {
                                try {
                                    if (System.currentTimeMillis() - file.lastModified() > 259200000) {
                                        z = 1;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedInputStream2 = bufferedInputStream;
                                    properties = zBooleanValue;
                                    th.printStackTrace();
                                    if (bufferedInputStream2 != null) {
                                        bufferedInputStream2.close();
                                        properties = properties;
                                    }
                                    return properties;
                                }
                            }
                            TbsLog.i("TbsInstaller", "TBS_LOCAL_INSTALLATION is:" + zBooleanValue + " expired=" + z);
                            boolean z2 = (zBooleanValue ? 1 : 0) & ((z ^ 1) == true ? 1 : 0);
                            bufferedInputStream.close();
                            properties = z2;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream2 = bufferedInputStream;
                        properties = 0;
                        th.printStackTrace();
                        if (bufferedInputStream2 != null) {
                            bufferedInputStream2.close();
                            properties = properties;
                        }
                        return properties;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                return properties;
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = bufferedInputStream2;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public Context d(Context context, int i2) throws Throwable {
        Context contextB;
        TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreHostContext tbsCoreTargetVer=" + i2);
        if (i2 <= 0) {
            return null;
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        for (int i3 = 0; i3 < coreProviderAppList.length; i3++) {
            if (!context.getPackageName().equalsIgnoreCase(coreProviderAppList[i3]) && e(context, coreProviderAppList[i3]) && (contextB = b(context, coreProviderAppList[i3])) != null) {
                if (f(contextB)) {
                    int i4 = i(contextB);
                    TbsLog.i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext hostTbsCoreVer=" + i4);
                    if (i4 != 0 && i4 == i2) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext targetApp=" + coreProviderAppList[i3]);
                        return contextB;
                    }
                } else {
                    TbsLog.e("TbsInstaller", "TbsInstaller--getTbsCoreHostContext " + coreProviderAppList[i3] + " illegal signature go on next");
                }
            }
        }
        return null;
    }

    public String d(Context context, String str) throws Throwable {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File file = new File(q(context), "tbs.conf");
            if (!file.exists()) {
                return null;
            }
            Properties properties = new Properties();
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream);
                bufferedInputStream.close();
                String property = properties.getProperty(str);
                try {
                    bufferedInputStream.close();
                } catch (IOException unused) {
                }
                return property;
            } catch (Exception unused2) {
            } catch (Throwable th) {
                th = th;
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception unused4) {
            bufferedInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (IOException unused5) {
            }
        }
        return null;
    }

    public void d(Context context) {
        BufferedInputStream bufferedInputStream;
        try {
            File file = new File(q(context), "tbs.conf");
            Properties properties = new Properties();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    properties.load(bufferedInputStream);
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                    try {
                        properties.setProperty("tbs_local_installation", Bugly.SDK_IS_DEV);
                        properties.store(bufferedOutputStream2, (String) null);
                        try {
                            bufferedOutputStream2.close();
                        } catch (IOException unused) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        if (bufferedInputStream == null) {
                            throw th;
                        }
                        try {
                            bufferedInputStream.close();
                            throw th;
                        } catch (IOException unused3) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable unused4) {
                bufferedInputStream = null;
            }
            bufferedInputStream.close();
        } catch (Throwable unused5) {
        }
    }

    int e(Context context, int i2) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            File fileF = f(context, i2);
            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsVersion  tbsShareDir is " + fileF);
            File file = new File(fileF, "tbs.conf");
            if (!file.exists()) {
                return 0;
            }
            Properties properties = new Properties();
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream2);
                bufferedInputStream2.close();
                String property = properties.getProperty("tbs_core_version");
                if (property == null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return 0;
                }
                int i3 = Integer.parseInt(property);
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
                return i3;
            } catch (Exception unused3) {
                bufferedInputStream = bufferedInputStream2;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (IOException unused6) {
            }
        }
        return 0;
    }

    public boolean e(Context context) {
        try {
            File file = new File(com.tencent.smtt.utils.k.a(context, 4), "x5.tbs.decouple");
            File fileF = a().f(context, 2);
            com.tencent.smtt.utils.k.a(fileF);
            com.tencent.smtt.utils.k.a(fileF, true);
            com.tencent.smtt.utils.k.a(file, fileF);
            for (String str : fileF.list()) {
                File file2 = new File(fileF, str);
                if (file2.getName().endsWith(".dex")) {
                    file2.delete();
                }
            }
            a().f(context, true);
            File fileP = p(context);
            com.tencent.smtt.utils.k.a(fileP, true);
            fileF.renameTo(fileP);
            TbsShareManager.b(context);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    File f(Context context, int i2) {
        return a(context, i2, true);
    }

    boolean f(Context context) {
        if (TbsShareManager.getHostCorePathAppDefined() != null) {
            return true;
        }
        try {
            Signature signature = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0];
            if (context.getPackageName().equals(TbsConfig.APP_QB)) {
                if (!signature.toCharsString().equals("3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a")) {
                    return false;
                }
            } else if (context.getPackageName().equals("com.tencent.mm")) {
                if (!signature.toCharsString().equals("308202eb30820254a00302010202044d36f7a4300d06092a864886f70d01010505003081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e74301e170d3131303131393134333933325a170d3431303131313134333933325a3081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e7430819f300d06092a864886f70d010101050003818d0030818902818100c05f34b231b083fb1323670bfbe7bdab40c0c0a6efc87ef2072a1ff0d60cc67c8edb0d0847f210bea6cbfaa241be70c86daf56be08b723c859e52428a064555d80db448cdcacc1aea2501eba06f8bad12a4fa49d85cacd7abeb68945a5cb5e061629b52e3254c373550ee4e40cb7c8ae6f7a8151ccd8df582d446f39ae0c5e930203010001300d06092a864886f70d0101050500038181009c8d9d7f2f908c42081b4c764c377109a8b2c70582422125ce545842d5f520aea69550b6bd8bfd94e987b75a3077eb04ad341f481aac266e89d3864456e69fba13df018acdc168b9a19dfd7ad9d9cc6f6ace57c746515f71234df3a053e33ba93ece5cd0fc15f3e389a3f365588a9fcb439e069d3629cd7732a13fff7b891499")) {
                    return false;
                }
            } else if (context.getPackageName().equals(TbsConfig.APP_QQ)) {
                if (!signature.toCharsString().equals("30820253308201bca00302010202044bbb0361300d06092a864886f70d0101050500306d310e300c060355040613054368696e61310f300d06035504080c06e58c97e4baac310f300d06035504070c06e58c97e4baac310f300d060355040a0c06e885bee8aeaf311b3019060355040b0c12e697a0e7babfe4b89ae58aa1e7b3bbe7bb9f310b30090603550403130251513020170d3130303430363039343831375a180f32323834303132303039343831375a306d310e300c060355040613054368696e61310f300d06035504080c06e58c97e4baac310f300d06035504070c06e58c97e4baac310f300d060355040a0c06e885bee8aeaf311b3019060355040b0c12e697a0e7babfe4b89ae58aa1e7b3bbe7bb9f310b300906035504031302515130819f300d06092a864886f70d010101050003818d0030818902818100a15e9756216f694c5915e0b529095254367c4e64faeff07ae13488d946615a58ddc31a415f717d019edc6d30b9603d3e2a7b3de0ab7e0cf52dfee39373bc472fa997027d798d59f81d525a69ecf156e885fd1e2790924386b2230cc90e3b7adc95603ddcf4c40bdc72f22db0f216a99c371d3bf89cba6578c60699e8a0d536950203010001300d06092a864886f70d01010505000381810094a9b80e80691645dd42d6611775a855f71bcd4d77cb60a8e29404035a5e00b21bcc5d4a562482126bd91b6b0e50709377ceb9ef8c2efd12cc8b16afd9a159f350bb270b14204ff065d843832720702e28b41491fbc3a205f5f2f42526d67f17614d8a974de6487b2c866efede3b4e49a0f916baa3c1336fd2ee1b1629652049")) {
                    return false;
                }
            } else if (context.getPackageName().equals(TbsConfig.APP_DEMO)) {
                if (!signature.toCharsString().equals("3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a")) {
                    return false;
                }
            } else if (context.getPackageName().equals(TbsConfig.APP_QZONE)) {
                if (!signature.toCharsString().equals("308202ad30820216a00302010202044c26cea2300d06092a864886f70d010105050030819a310b3009060355040613023836311530130603550408130c4265696a696e672043697479311530130603550407130c4265696a696e67204369747931263024060355040a131d515a6f6e65205465616d206f662054656e63656e7420436f6d70616e7931183016060355040b130f54656e63656e7420436f6d70616e79311b301906035504031312416e64726f696420515a6f6e65205465616d301e170d3130303632373034303830325a170d3335303632313034303830325a30819a310b3009060355040613023836311530130603550408130c4265696a696e672043697479311530130603550407130c4265696a696e67204369747931263024060355040a131d515a6f6e65205465616d206f662054656e63656e7420436f6d70616e7931183016060355040b130f54656e63656e7420436f6d70616e79311b301906035504031312416e64726f696420515a6f6e65205465616d30819f300d06092a864886f70d010101050003818d003081890281810082d6aca037a9843fbbe88b6dd19f36e9c24ce174c1b398f3a529e2a7fe02de99c27539602c026edf96ad8d43df32a85458bca1e6fbf11958658a7d6751a1d9b782bf43a8c19bd1c06bdbfd94c0516326ae3cf638ac42bb470580e340c46e6f306a772c1ef98f10a559edf867f3f31fe492808776b7bd953b2cba2d2b2d66a44f0203010001300d06092a864886f70d0101050500038181006003b04a8a8c5be9650f350cda6896e57dd13e6e83e7f891fc70f6a3c2eaf75cfa4fc998365deabbd1b9092159edf4b90df5702a0d101f8840b5d4586eb92a1c3cd19d95fbc1c2ac956309eda8eef3944baf08c4a49d3b9b3ffb06bc13dab94ecb5b8eb74e8789aa0ba21cb567f538bbc59c2a11e6919924a24272eb79251677")) {
                    return false;
                }
            } else if (context.getPackageName().equals("com.tencent.qqpimsecure") && !signature.toCharsString().equals("30820239308201a2a00302010202044c96f48f300d06092a864886f70d01010505003060310b300906035504061302434e310b300906035504081302474431123010060355040713094775616e677a686f753110300e060355040a130754656e63656e74310b3009060355040b130233473111300f0603550403130857696c736f6e57753020170d3130303932303035343334335a180f32303635303632333035343334335a3060310b300906035504061302434e310b300906035504081302474431123010060355040713094775616e677a686f753110300e060355040a130754656e63656e74310b3009060355040b130233473111300f0603550403130857696c736f6e577530819f300d06092a864886f70d010101050003818d0030818902818100b56e79dbb1185a79e52d792bb3d0bb3da8010d9b87da92ec69f7dc5ad66ab6bfdff2a6a1ed285dd2358f28b72a468be7c10a2ce30c4c27323ed4edcc936080e5bedc2cbbca0b7e879c08a631182793f44bb3ea284179b263410c298e5f6831032c9702ba4a74e2ccfc9ef857f12201451602fc8e774ac59d6398511586c83d1d0203010001300d06092a864886f70d0101050500038181002475615bb65b8d8786b890535802948840387d06b1692ff3ea47ef4c435719ba1865b81e6bfa6293ce31747c3cd6b34595b485cc1563fd90107ba5845c28b95c79138f0dec288940395bc10f92f2b69d8dc410999deb38900974ce9984b678030edfba8816582f56160d87e38641288d8588d2a31e20b89f223d788dd35cc9c8")) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTbsCore getPackageInfo fail");
            return false;
        }
    }

    public void g(Context context) {
        boolean tbsCoreLoadRenameFileLockEnable;
        FileLock fileLock;
        try {
            tbsCoreLoadRenameFileLockEnable = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            tbsCoreLoadRenameFileLockEnable = true;
        }
        if (tbsCoreLoadRenameFileLockEnable && (fileLock = l) != null) {
            com.tencent.smtt.utils.k.a(context, fileLock);
        }
    }

    boolean g(Context context, int i2) {
        File fileQ;
        String str;
        String str2;
        try {
            boolean zIsThirdPartyApp = TbsShareManager.isThirdPartyApp(context);
            if (!zIsThirdPartyApp) {
                fileQ = q(context);
            } else {
                if (!TbsShareManager.j(context)) {
                    TbsLog.e("TbsInstaller", "321");
                    return false;
                }
                fileQ = new File(TbsShareManager.c(context));
                if (fileQ.getAbsolutePath().contains(TbsConfig.APP_DEMO)) {
                    return true;
                }
            }
            if (fileQ != null) {
                for (Long[] lArr : n) {
                    if (i2 == lArr[0].intValue()) {
                        File file = new File(fileQ, "libmttwebview.so");
                        if (file.exists() && file.length() == lArr[1].longValue()) {
                            TbsLog.d("TbsInstaller", "check so success: " + i2 + "; file: " + file);
                            break;
                        }
                        if (!zIsThirdPartyApp) {
                            com.tencent.smtt.utils.k.b(context.getDir("tbs", 0));
                        }
                        f3722a.set(0);
                        str = "TbsInstaller";
                        str2 = "322";
                    }
                }
                return true;
            }
            str = "TbsInstaller";
            str2 = "323";
            TbsLog.e(str, str2);
            return false;
        } catch (Throwable th) {
            TbsLog.e("TbsInstaller", "ISTBSCORELEGAL exception getMessage is " + th.getMessage());
            TbsLog.e("TbsInstaller", "ISTBSCORELEGAL exception getCause is " + th.getCause());
            return false;
        }
    }

    int h(Context context) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(p(context), "tbs.conf");
            if (!file.exists()) {
                return 0;
            }
            Properties properties = new Properties();
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream2);
                bufferedInputStream2.close();
                String property = properties.getProperty("tbs_core_version");
                if (property == null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return 0;
                }
                int i2 = Integer.parseInt(property);
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
                return i2;
            } catch (Exception unused3) {
                bufferedInputStream = bufferedInputStream2;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (IOException unused6) {
            }
        }
        return 0;
    }

    int i(Context context) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(q(context), "tbs.conf");
                if (!file.exists()) {
                    return 0;
                }
                Properties properties = new Properties();
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    properties.load(bufferedInputStream2);
                    bufferedInputStream2.close();
                    String property = properties.getProperty("tbs_core_version");
                    if (property == null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e) {
                            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e.toString());
                        }
                        return 0;
                    }
                    int i2 = Integer.parseInt(property);
                    if (o == 0) {
                        o = i2;
                    }
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e2) {
                        TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e2.toString());
                    }
                    return i2;
                } catch (Exception e3) {
                    e = e3;
                    bufferedInputStream = bufferedInputStream2;
                    TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock Exception=" + e.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e4) {
                            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e4.toString());
                        }
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (IOException e6) {
                TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e6.toString());
            }
        }
        throw th;
    }

    int j(Context context) {
        int i2 = o;
        return i2 != 0 ? i2 : i(context);
    }

    void k(Context context) {
        if (o != 0) {
            return;
        }
        o = i(context);
    }

    boolean l(Context context) {
        return new File(q(context), "tbs.conf").exists();
    }

    int m(Context context) throws Throwable {
        if (!t(context)) {
            return -1;
        }
        boolean zTryLock = i.tryLock();
        TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock locked=" + zTryLock);
        if (!zTryLock) {
            b();
            return 0;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(q(context), "tbs.conf");
                if (!file.exists()) {
                    try {
                        if (i.isHeldByCurrentThread()) {
                            i.unlock();
                        }
                    } catch (Throwable th) {
                        TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th);
                    }
                    b();
                    return 0;
                }
                Properties properties = new Properties();
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    properties.load(bufferedInputStream2);
                    bufferedInputStream2.close();
                    String property = properties.getProperty("tbs_core_version");
                    if (property == null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e) {
                            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e.toString());
                        }
                        try {
                            if (i.isHeldByCurrentThread()) {
                                i.unlock();
                            }
                        } catch (Throwable th2) {
                            TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th2);
                        }
                        b();
                        return 0;
                    }
                    f3722a.set(Integer.valueOf(Integer.parseInt(property)));
                    int iIntValue = f3722a.get().intValue();
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e2) {
                        TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e2.toString());
                    }
                    try {
                        if (i.isHeldByCurrentThread()) {
                            i.unlock();
                        }
                    } catch (Throwable th3) {
                        TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th3);
                    }
                    b();
                    return iIntValue;
                } catch (Exception e3) {
                    e = e3;
                    bufferedInputStream = bufferedInputStream2;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e4) {
                            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e4.toString());
                        }
                    }
                    try {
                        if (i.isHeldByCurrentThread()) {
                            i.unlock();
                        }
                    } catch (Throwable th5) {
                        TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th5);
                    }
                    b();
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock Exception=" + e.toString());
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (IOException e6) {
                TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e6.toString());
            }
        }
        try {
            if (i.isHeldByCurrentThread()) {
                i.unlock();
            }
        } catch (Throwable th7) {
            TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th7);
        }
        b();
        return 0;
    }

    public boolean n(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--coreShareCopyToDecouple #0");
        File fileQ = q(context);
        File fileP = p(context);
        try {
            com.tencent.smtt.utils.k.a(fileP, true);
            com.tencent.smtt.utils.k.a(fileQ, fileP, new ax(this));
            TbsShareManager.b(context);
            TbsLog.i("TbsInstaller", "TbsInstaller--coreShareCopyToDecouple success!!!");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    void o(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--cleanStatusAndTmpDir");
        am.a(context).a(0);
        am.a(context).b(0);
        am.a(context).d(0);
        am.a(context).a("incrupdate_retry_num", 0);
        if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) != 1) {
            am.a(context).b(0, -1);
            am.a(context).a("");
            am.a(context).a("copy_retry_num", 0);
            am.a(context).c(-1);
            am.a(context).a(0, -1);
            com.tencent.smtt.utils.k.a(f(context, 0), true);
            com.tencent.smtt.utils.k.a(f(context, 1), true);
        }
    }

    File p(Context context) {
        File file = new File(context.getDir("tbs", 0), "core_share_decouple");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    File q(Context context) {
        return b((Context) null, context);
    }

    File r(Context context) {
        File file = new File(context.getDir("tbs", 0), "share");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    synchronized boolean t(Context context) {
        this.e++;
        if (this.h) {
            TbsLog.i("TbsInstaller", "getTbsInstallingFileLock success,is cached= true");
            return true;
        }
        this.g = com.tencent.smtt.utils.k.b(context, true, "tbslock.txt");
        if (this.g == null) {
            return false;
        }
        this.f = com.tencent.smtt.utils.k.a(context, this.g);
        if (this.f == null) {
            return false;
        }
        TbsLog.i("TbsInstaller", "getTbsInstallingFileLock success,is cached= false");
        this.h = true;
        return true;
    }
}
