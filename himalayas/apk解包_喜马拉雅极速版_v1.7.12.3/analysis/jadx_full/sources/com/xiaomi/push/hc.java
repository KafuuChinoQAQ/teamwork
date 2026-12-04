package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4726a = false;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f4727a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private hf f470a;

        public a(Context context, hf hfVar) {
            this.f470a = hfVar;
            this.f4727a = context;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            hc.c(this.f4727a, this.f470a);
        }
    }

    private static void a(Context context) {
        File file = new File(context.getFilesDir() + "/tdReadTemp");
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static void a(Context context, hf hfVar) {
        ai.a(context).a(new a(context, hfVar));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void a(Context context, hf hfVar, File file, byte[] bArr) throws Throwable {
        BufferedInputStream bufferedInputStream;
        String str;
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[4];
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                bufferedInputStream2 = null;
                loop0: while (true) {
                    int i = 0;
                    int length = 0;
                    while (true) {
                        try {
                            int i2 = bufferedInputStream.read(bArr2);
                            if (i2 == -1) {
                                break loop0;
                            }
                            if (i2 != 4) {
                                str = "TinyData read from cache file failed cause lengthBuffer error. size:" + i2;
                            } else {
                                int iA = ac.a(bArr2);
                                if (iA < 1 || iA > 10240) {
                                    str = "TinyData read from cache file failed cause lengthBuffer < 1 || too big. length:" + iA;
                                } else {
                                    byte[] bArr3 = new byte[iA];
                                    int i3 = bufferedInputStream.read(bArr3);
                                    if (i3 != iA) {
                                        str = "TinyData read from cache file failed cause buffer size not equal length. size:" + i3 + "__length:" + iA;
                                    } else {
                                        byte[] bArrA = h.a(bArr, bArr3);
                                        if (bArrA == null || bArrA.length == 0) {
                                            com.xiaomi.channel.commonutils.logger.b.d("TinyData read from cache file failed cause decrypt fail");
                                        } else {
                                            hk hkVar = new hk();
                                            iq.a(hkVar, bArrA);
                                            arrayList.add(hkVar);
                                            i++;
                                            length += bArrA.length;
                                            if (i >= 8 || length >= 10240) {
                                                com.xiaomi.channel.commonutils.logger.b.m17a("TinyData readTinyDataFromFile upload tiny data by part. items:" + arrayList.size() + " ts:" + System.currentTimeMillis());
                                                hd.a(context, hfVar, arrayList);
                                                arrayList = new ArrayList();
                                            }
                                        }
                                    }
                                }
                            }
                            com.xiaomi.channel.commonutils.logger.b.d(str);
                            break loop0;
                        } catch (Exception e) {
                            e = e;
                            bufferedInputStream2 = bufferedInputStream;
                            com.xiaomi.channel.commonutils.logger.b.a(e);
                            y.a(bufferedInputStream2);
                        } catch (Throwable th) {
                            th = th;
                            y.a(bufferedInputStream);
                            throw th;
                        }
                    }
                }
                hd.a(context, hfVar, arrayList);
                com.xiaomi.channel.commonutils.logger.b.m17a("TinyData readTinyDataFromFile upload tiny data at last. items:" + arrayList.size() + " ts:" + System.currentTimeMillis());
                if (file != null && file.exists() && !file.delete()) {
                    com.xiaomi.channel.commonutils.logger.b.m17a("TinyData delete reading temp file failed");
                }
                y.a(bufferedInputStream);
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static void b(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 4).edit();
        editorEdit.putLong("last_tiny_data_upload_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    public static void c(Context context, hf hfVar) throws Throwable {
        RandomAccessFile randomAccessFile;
        File file;
        if (f4726a) {
            com.xiaomi.channel.commonutils.logger.b.m17a("TinyData extractTinyData is running");
            return;
        }
        f4726a = true;
        File file2 = new File(context.getFilesDir(), "tiny_data.data");
        if (!file2.exists()) {
            com.xiaomi.channel.commonutils.logger.b.m17a("TinyData no ready file to get data.");
            return;
        }
        a(context);
        byte[] bArrA = com.xiaomi.push.service.bf.a(context);
        FileLock fileLockLock = null;
        try {
            try {
                File file3 = new File(context.getFilesDir(), "tiny_data.lock");
                y.m595a(file3);
                randomAccessFile = new RandomAccessFile(file3, "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                    file2.renameTo(new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data"));
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e) {
                            e = e;
                            com.xiaomi.channel.commonutils.logger.b.a(e);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e3) {
                            e = e3;
                            com.xiaomi.channel.commonutils.logger.b.a(e);
                        }
                    }
                    y.a(randomAccessFile);
                    file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
                    if (!file.exists()) {
                        com.xiaomi.channel.commonutils.logger.b.m17a("TinyData no ready file to get data.");
                        return;
                    }
                    a(context, hfVar, file, bArrA);
                    hb.a(false);
                    b(context);
                    f4726a = false;
                }
            } catch (Throwable th) {
                th = th;
                if (fileLockLock != null && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException e4) {
                        com.xiaomi.channel.commonutils.logger.b.a(e4);
                    }
                }
                y.a(randomAccessFile);
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
            if (fileLockLock != null) {
                fileLockLock.release();
            }
            y.a(randomAccessFile);
            throw th;
        }
        y.a(randomAccessFile);
        file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
        if (!file.exists()) {
            com.xiaomi.channel.commonutils.logger.b.m17a("TinyData no ready file to get data.");
            return;
        }
        a(context, hfVar, file, bArrA);
        hb.a(false);
        b(context);
        f4726a = false;
    }
}
