package com.ximalaya.ting.android.hybridview.h;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    /* JADX WARN: Code duplicated, block: B:48:0x0086 A[ADDED_TO_REGION] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static boolean d(File file, File file2) throws Throwable {
        boolean z;
        int i;
        if (file == null || file2 == null || !file.exists()) {
            throw new IllegalArgumentException();
        }
        int i2 = 0;
        int i3 = 1;
        boolean zE = true;
        try {
            if (file.isDirectory()) {
                if (file2.exists() && !file2.isDirectory()) {
                    x(file2);
                }
                if (file2.exists()) {
                    i = 1;
                } else {
                    file2.mkdirs();
                    i = 0;
                }
                try {
                    File[] fileArrListFiles = file.listFiles();
                    int length = fileArrListFiles.length;
                    while (i2 < length) {
                        try {
                            File file3 = fileArrListFiles[i2];
                            zE = d(file3, new File(file2, file3.getName()));
                            if (!zE) {
                                if (i == 0 && !zE && file2.exists()) {
                                    x(file2);
                                }
                                return zE;
                            }
                            i2++;
                        } catch (Throwable th) {
                            th = th;
                            z = zE;
                            i3 = i;
                            if (i3 == 0 && !z && file2.exists()) {
                                x(file2);
                            }
                            throw th;
                        }
                    }
                    i2 = i;
                    if (i2 == 0 && !zE && file2.exists()) {
                        x(file2);
                    }
                    return zE;
                } catch (Throwable th2) {
                    th = th2;
                    i3 = i;
                    z = true;
                    if (i3 == 0) {
                        x(file2);
                    }
                    throw th;
                }
            }
            x(file2);
            try {
                file2.getParentFile().mkdirs();
                file2.createNewFile();
                zE = e(file, file2);
                if (i2 == 0) {
                    x(file2);
                }
                return zE;
            } catch (Throwable th3) {
                th = th3;
                z = true;
                i3 = 0;
                if (i3 == 0) {
                    x(file2);
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static boolean e(File file, File file2) throws Throwable {
        DataInputStream dataInputStream;
        if (file == null || file2 == null || file.isDirectory() || file2.isDirectory()) {
            throw new IllegalArgumentException();
        }
        DataOutputStream dataOutputStream = null;
        try {
            dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file)));
            try {
                byte[] bArr = new byte[dataInputStream.available()];
                dataInputStream.read(bArr);
                DataOutputStream dataOutputStream2 = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
                try {
                    dataOutputStream2.write(bArr);
                    com.ximalaya.ting.android.hybridview.component.a.b.b(dataInputStream);
                    com.ximalaya.ting.android.hybridview.component.a.b.b(dataOutputStream2);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    com.ximalaya.ting.android.hybridview.component.a.b.b(dataInputStream);
                    com.ximalaya.ting.android.hybridview.component.a.b.b(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            dataInputStream = null;
        }
    }

    public static void x(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        String[] list = file.list();
        if (list == null || list.length == 0) {
            file.delete();
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            file.delete();
            return;
        }
        for (int i = 0; i < fileArrListFiles.length; i++) {
            x(fileArrListFiles[i]);
            fileArrListFiles[i].delete();
        }
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    public static byte[] G(File file) throws Throwable {
        FileInputStream fileInputStream;
        ?? r0 = 0;
        if (file != null && file.exists()) {
            ?? IsDirectory = file.isDirectory();
            try {
                if (IsDirectory == 0) {
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            byte[] bArrN = com.ximalaya.ting.android.hybridview.component.a.b.n(fileInputStream);
                            com.ximalaya.ting.android.hybridview.component.a.b.b(fileInputStream);
                            return bArrN;
                        } catch (IOException e) {
                            e = e;
                            e.printStackTrace();
                            com.ximalaya.ting.android.hybridview.component.a.b.b(fileInputStream);
                            return null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        fileInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        com.ximalaya.ting.android.hybridview.component.a.b.b(r0);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = IsDirectory;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    public static String H(File file) throws Throwable {
        FileInputStream fileInputStream;
        ?? r0 = 0;
        if (file != null && file.exists()) {
            ?? IsDirectory = file.isDirectory();
            try {
                if (IsDirectory == 0) {
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            String strO = com.ximalaya.ting.android.hybridview.component.a.b.o(fileInputStream);
                            com.ximalaya.ting.android.hybridview.component.a.b.b(fileInputStream);
                            return strO;
                        } catch (IOException e) {
                            e = e;
                            e.printStackTrace();
                            com.ximalaya.ting.android.hybridview.component.a.b.b(fileInputStream);
                            return null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        fileInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        com.ximalaya.ting.android.hybridview.component.a.b.b(r0);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = IsDirectory;
            }
        }
        return null;
    }

    public static boolean akx() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static long aky() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static long akz() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
    }

    public static long akA() {
        if (!akx()) {
            return 0L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static long akB() {
        if (!akx()) {
            return 0L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
    }

    public static boolean hj(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.isFile() && file.exists();
    }
}
