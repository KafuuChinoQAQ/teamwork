package com.bytedance.embedapplog.b;

import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f1213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f1214b;
    boolean c;
    boolean d;

    protected abstract boolean q(JSONObject jSONObject);

    c(boolean z, boolean z2) {
        this.f1214b = z;
        this.c = z2;
        this.d = false;
    }

    c(boolean z, boolean z2, boolean z3) {
        this.f1214b = z;
        this.c = z2;
        this.d = z3;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3 */
    String a(String str, String str2) throws Throwable {
        Throwable th;
        IOException e;
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        int i;
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return str2;
        }
        String str3 = Environment.getExternalStorageDirectory().getPath() + "/Android/data/com.snssdk.api/cache";
        RandomAccessFile randomAccessFile2 = str3 + "/" + str;
        FileLock fileLockLock = null;
        try {
            try {
                File file = new File(str3);
                if (!file.exists() && !file.mkdirs()) {
                    return str2;
                }
                File file2 = new File((String) randomAccessFile2);
                randomAccessFile = new RandomAccessFile(file2, "rwd");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                    if (file2.isFile() && (i = randomAccessFile.read((bArr = new byte[129]), 0, 129)) > 0 && i < 129) {
                        String str4 = new String(bArr, 0, i, "UTF-8");
                        if (i.d(str4)) {
                            if (fileLockLock != null) {
                                try {
                                    fileLockLock.release();
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                randomAccessFile.close();
                            } catch (Exception unused2) {
                            }
                            return str4;
                        }
                    }
                    byte[] bytes = str2.getBytes("UTF-8");
                    randomAccessFile.setLength(0L);
                    randomAccessFile.write(bytes);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception unused3) {
                        }
                    }
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused4) {
                    }
                    return str2;
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused5) {
                    }
                }
                if (randomAccessFile2 != 0) {
                    throw th;
                }
                try {
                    randomAccessFile2.close();
                    throw th;
                } catch (Exception unused6) {
                    throw th;
                }
            }
        } catch (IOException e3) {
            e = e3;
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile2 = 0;
            if (0 != 0) {
                fileLockLock.release();
            }
            if (randomAccessFile2 != 0) {
                throw th;
            }
            randomAccessFile2.close();
            throw th;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (com.bytedance.embedapplog.a.e.uv().f1208a.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                throw new SecurityException(e);
            }
            com.bytedance.embedapplog.util.h.a(e);
        }
        if (fileLockLock != null) {
            try {
                fileLockLock.release();
            } catch (Exception unused7) {
            }
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception unused8) {
            }
        }
        return str2;
    }
}
