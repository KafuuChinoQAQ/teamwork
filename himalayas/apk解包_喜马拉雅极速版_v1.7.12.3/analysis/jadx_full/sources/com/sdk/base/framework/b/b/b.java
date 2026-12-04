package com.sdk.base.framework.b.b;

import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:105:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0 A[LOOP:0: B:71:0x00da->B:73:0x00e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x0103 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x00e0, please report this as an issue */
    public static File a(HttpURLConnection httpURLConnection, c cVar, String str, boolean z, String str2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        File file;
        FileOutputStream fileOutputStream;
        BufferedInputStream bufferedInputStream = null;
        if (httpURLConnection == null || TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = new File(str);
        if (!file2.exists()) {
            File parentFile = file2.getParentFile();
            if (parentFile.exists() || parentFile.mkdirs()) {
                file2.createNewFile();
            }
        }
        long length = 0;
        try {
            if (z) {
                length = file2.length();
                fileOutputStream = new FileOutputStream(str, true);
            } else {
                fileOutputStream = new FileOutputStream(str);
            }
            long j = length;
            long contentLength = ((long) httpURLConnection.getContentLength()) + j;
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                if (cVar != null) {
                    try {
                        if (!cVar.a(contentLength, j, true)) {
                            try {
                                bufferedInputStream2.close();
                            } catch (Throwable unused) {
                            }
                            try {
                                bufferedOutputStream.close();
                            } catch (Throwable unused2) {
                            }
                            return file2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = bufferedInputStream2;
                        try {
                            th.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Throwable unused3) {
                                }
                            }
                            if (bufferedOutputStream != null) {
                                break;
                            }
                            if (file2.exists()) {
                                file = new File(file2.getParent(), str2);
                                while (file.exists()) {
                                    file = new File(file2.getParent(), System.currentTimeMillis() + str2);
                                }
                                if (file2.renameTo(file)) {
                                    return file;
                                }
                            }
                            return file2;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            if (bufferedOutputStream != null) {
                                throw th;
                            }
                            bufferedOutputStream.close();
                            throw th;
                        }
                    }
                }
                byte[] bArr = new byte[Message.MESSAGE_BASE];
                while (true) {
                    long j2 = j;
                    int i = bufferedInputStream2.read(bArr);
                    if (i == -1) {
                        bufferedOutputStream.flush();
                        if (cVar != null) {
                            cVar.a(contentLength, j2, true);
                        }
                        try {
                            bufferedInputStream2.close();
                            break;
                        } catch (Throwable unused4) {
                            break;
                        }
                    }
                    bufferedOutputStream.write(bArr, 0, i);
                    j = j2 + ((long) i);
                    if (cVar != null && !cVar.a(contentLength, j, false)) {
                        try {
                            bufferedInputStream2.close();
                        } catch (Throwable unused5) {
                        }
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable unused6) {
                        }
                        return file2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
        try {
            bufferedOutputStream.close();
        } catch (Throwable unused7) {
        }
        if (file2.exists() && !TextUtils.isEmpty(str2)) {
            file = new File(file2.getParent(), str2);
            while (file.exists()) {
                file = new File(file2.getParent(), System.currentTimeMillis() + str2);
            }
            if (file2.renameTo(file)) {
                return file;
            }
        }
        return file2;
    }
}
