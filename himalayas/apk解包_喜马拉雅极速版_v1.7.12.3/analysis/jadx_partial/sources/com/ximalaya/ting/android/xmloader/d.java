package com.ximalaya.ting.android.xmloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes.dex */
public class d implements Closeable {
    private final FileOutputStream cSL;
    private final FileLock cSM;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private d(File file) throws IOException {
        this.cSL = new FileOutputStream(file);
        FileLock fileLockLock = null;
        Exception e = null;
        int i = 0;
        while (i < 3) {
            i++;
            try {
                fileLockLock = this.cSL.getChannel().lock();
                if (fileLockLock != null) {
                    break;
                } else {
                    Thread.sleep(10L);
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        if (fileLockLock == null) {
            throw new IOException("Exception:FileLockHelper lock file failed: " + file.getAbsolutePath(), e);
        }
        this.cSM = fileLockLock;
    }

    public static d O(File file) throws IOException {
        return new d(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            if (this.cSM != null) {
                this.cSM.release();
            }
        } finally {
            FileOutputStream fileOutputStream = this.cSL;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        }
    }
}
