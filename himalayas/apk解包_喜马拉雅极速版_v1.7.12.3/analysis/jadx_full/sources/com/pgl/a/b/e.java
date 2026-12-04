package com.pgl.a.b;

import android.content.Context;
import android.os.Build;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static List<String> f2953a = new ArrayList();

    private static File F(Context context, String str) {
        String strMapLibraryName = System.mapLibraryName(str);
        File fileA = a(context);
        if (fileA != null) {
            return new File(fileA, strMapLibraryName);
        }
        return null;
    }

    private static File a(Context context) {
        if (context == null || context.getFilesDir() == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "libso");
        if (!file.exists()) {
            b.a(file.getAbsolutePath());
        }
        return file;
    }

    public static synchronized boolean a(Context context, String str) {
        if (f2953a.contains(str)) {
            return true;
        }
        try {
            System.loadLibrary(str);
            f2953a.add(str);
        } catch (UnsatisfiedLinkError unused) {
            File fileF = F(context, str);
            if (fileF == null) {
                return false;
            }
            if (fileF.exists()) {
                fileF.delete();
            }
            if (b(context, str, fileF) != null) {
                return false;
            }
            try {
                System.load(fileF.getAbsolutePath());
                f2953a.add(str);
            } catch (Throwable unused2) {
                return false;
            }
        } catch (Throwable unused3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static String b(Context context, String str, File file) throws Throwable {
        InputStream inputStream;
        ZipFile zipFile;
        String message;
        FileOutputStream fileOutputStream = null;
        try {
            zipFile = new ZipFile(new File(context.getApplicationInfo().sourceDir), 1);
            try {
                ZipEntry entry = zipFile.getEntry("lib/" + Build.CPU_ABI + "/" + System.mapLibraryName(str));
                if (entry == null) {
                    int iIndexOf = Build.CPU_ABI.indexOf(45);
                    StringBuilder sb = new StringBuilder();
                    sb.append("lib/");
                    String str2 = Build.CPU_ABI;
                    if (iIndexOf <= 0) {
                        iIndexOf = Build.CPU_ABI.length();
                    }
                    sb.append(str2.substring(0, iIndexOf));
                    sb.append("/");
                    sb.append(System.mapLibraryName(str));
                    String string = sb.toString();
                    ZipEntry entry2 = zipFile.getEntry(string);
                    if (entry2 == null) {
                        message = "Library entry not found:" + string;
                        b.a((Closeable) null);
                        b.a((Closeable) null);
                        b.a(zipFile);
                        return message;
                    }
                    entry = entry2;
                }
                file.createNewFile();
                InputStream inputStream2 = zipFile.getInputStream(entry);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[16384];
                        while (true) {
                            int i = inputStream2.read(bArr);
                            if (i <= 0) {
                                b.a(file.getAbsolutePath(), 493);
                                b.a(fileOutputStream2);
                                b.a(inputStream2);
                                b.a(zipFile);
                                return null;
                            }
                            fileOutputStream2.write(bArr, 0, i);
                        }
                    } catch (Throwable th) {
                        fileOutputStream = fileOutputStream2;
                        inputStream = inputStream2;
                        th = th;
                        b.a(fileOutputStream);
                        b.a(inputStream);
                        b.a(zipFile);
                        throw th;
                    }
                } catch (Throwable th2) {
                    inputStream = inputStream2;
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            zipFile = null;
        }
    }
}
