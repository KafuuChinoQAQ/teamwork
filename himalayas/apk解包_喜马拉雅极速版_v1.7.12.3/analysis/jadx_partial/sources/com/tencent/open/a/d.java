package com.tencent.open.a;

import android.annotation.SuppressLint;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public class d {

    public static final class a {
        public static final boolean a(int i, int i2) {
            return i2 == (i & i2);
        }
    }

    /* JADX INFO: renamed from: com.tencent.open.a.d$d, reason: collision with other inner class name */
    public static final class C0162d {
        @SuppressLint({"SimpleDateFormat"})
        public static SimpleDateFormat ev(String str) {
            return new SimpleDateFormat(str);
        }
    }

    public static final class b {
        public static boolean a() {
            String externalStorageState = Environment.getExternalStorageState();
            return "mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState);
        }

        public static c FR() {
            if (a()) {
                return c.v(Environment.getExternalStorageDirectory());
            }
            return null;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private File f3537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3538b;
        private long c;

        public File a() {
            return this.f3537a;
        }

        public void a(File file) {
            this.f3537a = file;
        }

        public long b() {
            return this.f3538b;
        }

        public void a(long j) {
            this.f3538b = j;
        }

        public long c() {
            return this.c;
        }

        public void b(long j) {
            this.c = j;
        }

        public static c v(File file) {
            c cVar = new c();
            cVar.a(file);
            StatFs statFs = new StatFs(file.getAbsolutePath());
            long blockSize = statFs.getBlockSize();
            long blockCount = statFs.getBlockCount();
            long availableBlocks = statFs.getAvailableBlocks();
            cVar.a(blockCount * blockSize);
            cVar.b(availableBlocks * blockSize);
            return cVar;
        }

        public String toString() {
            return String.format("[%s : %d / %d]", a().getAbsolutePath(), Long.valueOf(c()), Long.valueOf(b()));
        }
    }
}
