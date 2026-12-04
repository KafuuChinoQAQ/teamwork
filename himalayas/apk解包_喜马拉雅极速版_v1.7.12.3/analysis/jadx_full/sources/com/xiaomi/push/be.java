package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class be {
    public static String a() {
        return Build.VERSION.RELEASE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL;
    }

    public static String a(Context context) {
        String strA = bh.a(context).a("sp_client_report_status", "sp_client_report_key", "");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strA2 = ay.a(20);
        bh.a(context).m132a("sp_client_report_status", "sp_client_report_key", strA2);
        return strA2;
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.xmsf.push.XMSF_UPLOAD_ACTIVE");
        intent.putExtra("pkgname", context.getPackageName());
        intent.putExtra(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY, "category_client_report_data");
        intent.putExtra("name", "quality_support");
        intent.putExtra("data", str);
        context.sendBroadcast(intent, "com.xiaomi.xmsf.permission.USE_XMSF_UPLOAD");
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0104  */
    /* JADX WARN: Code duplicated, block: B:85:0x011d  */
    public static void a(Context context, String str, String str2) throws Throwable {
        File file;
        RandomAccessFile randomAccessFile;
        Exception e;
        File externalFilesDir = context.getExternalFilesDir(str2);
        if (externalFilesDir != null) {
            if (!externalFilesDir.exists()) {
                externalFilesDir.mkdirs();
            }
            File externalFilesDir2 = context.getExternalFilesDir(str);
            if (externalFilesDir2 != null) {
                if (!externalFilesDir2.exists()) {
                    externalFilesDir2.mkdirs();
                    return;
                }
                File[] fileArrListFiles = externalFilesDir2.listFiles(new bf());
                if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                FileLock fileLockLock = null;
                RandomAccessFile randomAccessFile2 = null;
                File file2 = null;
                for (File file3 : fileArrListFiles) {
                    if (file3 != null) {
                        try {
                            if (TextUtils.isEmpty(file3.getAbsolutePath())) {
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e2) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                                    }
                                }
                                y.a(randomAccessFile2);
                                if (file2 != null) {
                                    file2.delete();
                                }
                            } else {
                                file = new File(file3.getAbsolutePath() + ".lock");
                                try {
                                    y.m595a(file);
                                    randomAccessFile = new RandomAccessFile(file, "rw");
                                    try {
                                        try {
                                            fileLockLock = randomAccessFile.getChannel().lock();
                                            File file4 = new File(externalFilesDir.getAbsolutePath() + File.separator + file3.getName() + jCurrentTimeMillis);
                                            try {
                                                y.b(file3, file4);
                                            } catch (IOException e3) {
                                                e3.printStackTrace();
                                                file3.delete();
                                                file4.delete();
                                            }
                                            file3.delete();
                                            if (fileLockLock != null && fileLockLock.isValid()) {
                                                try {
                                                    fileLockLock.release();
                                                } catch (IOException e4) {
                                                    com.xiaomi.channel.commonutils.logger.b.a(e4);
                                                }
                                            }
                                            y.a(randomAccessFile);
                                        } catch (Exception e5) {
                                            e = e5;
                                            com.xiaomi.channel.commonutils.logger.b.a(e);
                                            if (fileLockLock != null) {
                                                try {
                                                    fileLockLock.release();
                                                } catch (IOException e6) {
                                                    com.xiaomi.channel.commonutils.logger.b.a(e6);
                                                }
                                            }
                                            y.a(randomAccessFile);
                                            if (file != null) {
                                            }
                                            randomAccessFile2 = randomAccessFile;
                                            file2 = file;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        if (fileLockLock != null && fileLockLock.isValid()) {
                                            try {
                                                fileLockLock.release();
                                            } catch (IOException e7) {
                                                com.xiaomi.channel.commonutils.logger.b.a(e7);
                                            }
                                        }
                                        y.a(randomAccessFile);
                                        if (file != null) {
                                            throw th;
                                        }
                                        file.delete();
                                        throw th;
                                    }
                                } catch (Exception e8) {
                                    randomAccessFile = randomAccessFile2;
                                    e = e8;
                                } catch (Throwable th2) {
                                    th = th2;
                                    randomAccessFile = randomAccessFile2;
                                    if (fileLockLock != null) {
                                        fileLockLock.release();
                                    }
                                    y.a(randomAccessFile);
                                    if (file != null) {
                                        throw th;
                                    }
                                    file.delete();
                                    throw th;
                                }
                                file.delete();
                                randomAccessFile2 = randomAccessFile;
                                file2 = file;
                            }
                        } catch (Exception e9) {
                            file = file2;
                            randomAccessFile = randomAccessFile2;
                            e = e9;
                        } catch (Throwable th3) {
                            th = th3;
                            file = file2;
                        }
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        if (fileLockLock != null && fileLockLock.isValid()) {
                            fileLockLock.release();
                        }
                        y.a(randomAccessFile);
                        if (file != null) {
                            file.delete();
                        }
                        randomAccessFile2 = randomAccessFile;
                        file2 = file;
                    } else {
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        y.a(randomAccessFile2);
                        if (file2 != null) {
                            file2.delete();
                        }
                    }
                }
            }
        }
    }

    public static void a(Context context, List<String> list) {
        if (list == null || list.size() <= 0 || !m128a(context)) {
            return;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                a(context, str);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m128a(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode >= 108;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m129a(Context context, String str) {
        File file = new File(str);
        long maxFileLength = com.xiaomi.clientreport.manager.a.a(context).a().getMaxFileLength();
        if (file.exists()) {
            try {
                if (file.length() > maxFileLength) {
                    return false;
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                return false;
            }
        } else {
            y.m595a(file);
        }
        return true;
    }

    @TargetApi(9)
    public static byte[] a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(av.a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static File[] m130a(Context context, String str) {
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir != null) {
            return externalFilesDir.listFiles(new bg());
        }
        return null;
    }
}
