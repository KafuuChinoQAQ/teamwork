package com.huawei.hms.c;

import com.coloros.mcssdk.mode.Message;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static byte[] a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            com.huawei.hms.support.log.a.d("SHA256", "NoSuchAlgorithmException" + e.getMessage());
            return new byte[0];
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static byte[] a(File file) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    byte[] bArr = new byte[Message.MESSAGE_BASE];
                    int i = 0;
                    while (true) {
                        int i2 = bufferedInputStream2.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        i += i2;
                        messageDigest.update(bArr, 0, i2);
                    }
                    if (i > 0) {
                        byte[] bArrDigest = messageDigest.digest();
                        c.a((InputStream) bufferedInputStream2);
                        return bArrDigest;
                    }
                    c.a((InputStream) bufferedInputStream2);
                } catch (IOException | NoSuchAlgorithmException unused) {
                    bufferedInputStream = bufferedInputStream2;
                    com.huawei.hms.support.log.a.d("SHA256", "An exception occurred while computing file 'SHA-256'.");
                    c.a((InputStream) bufferedInputStream);
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    c.a((InputStream) bufferedInputStream);
                    throw th;
                }
            } catch (IOException | NoSuchAlgorithmException unused2) {
            }
            return new byte[0];
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
