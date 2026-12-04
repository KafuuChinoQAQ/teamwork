package pl.droidsonroids.gif;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
class l {
    private static final String dUJ = System.mapLibraryName("pl_droidsonroids_gif");

    private l() {
    }

    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    static void ga(Context context) {
        synchronized (l.class) {
            System.load(gb(context).getAbsolutePath());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static File gb(Context context) throws Throwable {
        ZipFile zipFileAb;
        Throwable th;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        String str = dUJ + "1.2.6";
        int i = 0;
        File file = new File(context.getDir("lib", 0), str);
        if (file.isFile()) {
            return file;
        }
        File file2 = new File(context.getCacheDir(), str);
        if (file2.isFile()) {
            return file2;
        }
        final String strMapLibraryName = System.mapLibraryName("pl_droidsonroids_gif_surface");
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: pl.droidsonroids.gif.l.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file3, String str2) {
                return str2.startsWith(l.dUJ) || str2.startsWith(strMapLibraryName);
            }
        };
        a(file, filenameFilter);
        a(file2, filenameFilter);
        File file3 = new File(context.getApplicationInfo().sourceDir);
        FileOutputStream fileOutputStream2 = null;
        try {
            zipFileAb = ab(file3);
            while (true) {
                int i2 = i + 1;
                if (i >= 5) {
                    break;
                }
                try {
                    ZipEntry zipEntryB = b(zipFileAb);
                    if (zipEntryB == null) {
                        throw new IllegalStateException("Library " + dUJ + " for supported ABIs not found in APK file");
                    }
                    try {
                        inputStream = zipFileAb.getInputStream(zipEntryB);
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                c(inputStream, fileOutputStream);
                                c(inputStream);
                                c(fileOutputStream);
                                ac(file);
                                break;
                            } catch (IOException unused) {
                                if (i2 > 2) {
                                    file = file2;
                                }
                                c(inputStream);
                                c(fileOutputStream);
                                i = i2;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream2 = fileOutputStream;
                                c(inputStream);
                                c(fileOutputStream2);
                                throw th;
                            }
                        } catch (IOException unused2) {
                            fileOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (IOException unused3) {
                        inputStream = null;
                        fileOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (zipFileAb != null) {
                        try {
                            zipFileAb.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
                c(inputStream);
                c(fileOutputStream);
                i = i2;
            }
            if (zipFileAb != null) {
                try {
                    zipFileAb.close();
                } catch (IOException unused5) {
                }
            }
            return file;
        } catch (Throwable th6) {
            zipFileAb = null;
            th = th6;
        }
    }

    private static ZipEntry b(ZipFile zipFile) {
        for (String str : aGW()) {
            ZipEntry zipEntryA = a(zipFile, str);
            if (zipEntryA != null) {
                return zipEntryA;
            }
        }
        return null;
    }

    private static String[] aGW() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Build.SUPPORTED_ABIS;
        }
        return new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }

    private static ZipEntry a(ZipFile zipFile, String str) {
        return zipFile.getEntry("lib/" + str + "/" + dUJ);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static ZipFile ab(File file) {
        ZipFile zipFile;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= 5) {
                zipFile = null;
                break;
            }
            try {
                zipFile = new ZipFile(file, 1);
                break;
            } catch (IOException unused) {
                i = i2;
            }
        }
        if (zipFile != null) {
            return zipFile;
        }
        throw new IllegalStateException("Could not open APK file: " + file.getAbsolutePath());
    }

    private static void a(File file, FilenameFilter filenameFilter) {
        File[] fileArrListFiles = file.getParentFile().listFiles(filenameFilter);
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
    }

    @SuppressLint({"SetWorldReadable"})
    private static void ac(File file) {
        file.setReadable(true, false);
        file.setExecutable(true, false);
        file.setWritable(true);
    }

    private static void c(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    private static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
