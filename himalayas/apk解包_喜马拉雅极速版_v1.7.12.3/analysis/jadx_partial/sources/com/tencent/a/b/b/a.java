package com.tencent.a.b.b;

import java.io.Closeable;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void aY(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Closeable) {
                ((Closeable) obj).close();
            } else if (obj instanceof AutoCloseable) {
                ((AutoCloseable) obj).close();
            } else if (obj instanceof ZipFile) {
                ((ZipFile) obj).close();
            }
        } catch (Throwable unused) {
        }
    }
}
