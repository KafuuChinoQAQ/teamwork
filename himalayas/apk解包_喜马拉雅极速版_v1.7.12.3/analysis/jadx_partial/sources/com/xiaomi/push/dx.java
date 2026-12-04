package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class dx extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f4600a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Context f267a;

    public dx(Context context, int i) {
        this.f4600a = i;
        this.f267a = context;
    }

    public static void a(Context context, ho hoVar) {
        dk dkVarM195a = dl.a().m195a();
        String strA = dkVarM195a == null ? "" : dkVarM195a.a();
        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(hoVar.a())) {
            return;
        }
        a(context, hoVar, strA);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0096 A[Catch: all -> 0x00a6, TRY_LEAVE, TryCatch #1 {all -> 0x00a6, blocks: (B:15:0x0056, B:17:0x005c, B:18:0x005f, B:19:0x0062, B:44:0x008f, B:50:0x0096, B:52:0x009c, B:53:0x009f, B:54:0x00a5, B:40:0x0082, B:42:0x0088, B:43:0x008b), top: B:62:0x0013 }] */
    private static void a(Context context, ho hoVar, String str) {
        FileLock fileLockLock;
        RandomAccessFile randomAccessFile;
        BufferedOutputStream bufferedOutputStream;
        byte[] bArrB = dp.b(str, iq.a(hoVar));
        if (bArrB == null || bArrB.length == 0) {
            return;
        }
        synchronized (dq.f4594a) {
            BufferedOutputStream bufferedOutputStream2 = null;
            bufferedOutputStream2 = null;
            fileLock = null;
            bufferedOutputStream2 = null;
            FileLock fileLock = null;
            try {
                try {
                    File file = new File(context.getExternalFilesDir(null), "push_cdata.lock");
                    y.m595a(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        fileLockLock = randomAccessFile.getChannel().lock();
                        try {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(context.getExternalFilesDir(null), "push_cdata.data"), true));
                            try {
                                bufferedOutputStream.write(ac.a(bArrB.length));
                                bufferedOutputStream.write(bArrB);
                                bufferedOutputStream.flush();
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException unused) {
                                    }
                                }
                                y.a(bufferedOutputStream);
                            } catch (IOException e) {
                                e = e;
                                fileLock = fileLockLock;
                                try {
                                    e.printStackTrace();
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    y.a(bufferedOutputStream);
                                } catch (Throwable th) {
                                    th = th;
                                    fileLockLock = fileLock;
                                    bufferedOutputStream2 = bufferedOutputStream;
                                    if (fileLockLock != null && fileLockLock.isValid()) {
                                        try {
                                            fileLockLock.release();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    y.a(bufferedOutputStream2);
                                    y.a(randomAccessFile);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedOutputStream2 = bufferedOutputStream;
                                if (fileLockLock != null) {
                                    fileLockLock.release();
                                }
                                y.a(bufferedOutputStream2);
                                y.a(randomAccessFile);
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            bufferedOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            y.a(bufferedOutputStream2);
                            y.a(randomAccessFile);
                            throw th;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        bufferedOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        fileLockLock = null;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            } catch (IOException e4) {
                e = e4;
                bufferedOutputStream = null;
                randomAccessFile = null;
            } catch (Throwable th6) {
                th = th6;
                fileLockLock = null;
                randomAccessFile = null;
            }
            y.a(randomAccessFile);
        }
    }

    public abstract hi a();

    /* JADX INFO: renamed from: a */
    public abstract String mo198a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean m199a() {
        return ag.a(this.f267a, String.valueOf(a()), this.f4600a);
    }

    protected boolean b() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (m199a()) {
            dk dkVarM195a = dl.a().m195a();
            String strA = dkVarM195a == null ? "" : dkVarM195a.a();
            if (!TextUtils.isEmpty(strA) && b()) {
                String strMo198a = mo198a();
                if (TextUtils.isEmpty(strMo198a)) {
                    return;
                }
                ho hoVar = new ho();
                hoVar.a(strMo198a);
                hoVar.a(System.currentTimeMillis());
                hoVar.a(a());
                a(this.f267a, hoVar, strA);
            }
        }
    }
}
