package android.support.v4.a;

import android.content.Context;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class d extends g {
    d() {
    }

    private File a(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
            return null;
        } catch (ErrnoException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0054 A[Catch: all -> 0x0058, Throwable -> 0x005b, TRY_ENTER, TryCatch #0 {Throwable -> 0x005b, blocks: (B:7:0x0018, B:9:0x001e, B:12:0x0025, B:16:0x002f, B:18:0x003c, B:31:0x0054, B:32:0x0057), top: B:48:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0069 A[Catch: IOException -> 0x006d, TRY_ENTER, TryCatch #6 {IOException -> 0x006d, blocks: (B:6:0x000e, B:14:0x002b, B:20:0x0041, B:41:0x0065, B:43:0x0069, B:44:0x006c), top: B:55:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[Catch: IOException -> 0x006d, SYNTHETIC, TRY_LEAVE, TryCatch #6 {IOException -> 0x006d, blocks: (B:6:0x000e, B:14:0x002b, B:20:0x0041, B:41:0x0065, B:43:0x0069, B:44:0x006c), top: B:55:0x000e }] */
    @Override // android.support.v4.a.g, android.support.v4.a.c.a
    public Typeface a(Context context, CancellationSignal cancellationSignal, android.support.v4.d.b.C0016b[] c0016bArr, int i) throws Throwable {
        Throwable th;
        Throwable th2;
        Throwable th3;
        if (c0016bArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(a(c0016bArr, i).getUri(), "r", cancellationSignal);
            try {
                try {
                    File fileA = a(parcelFileDescriptorOpenFileDescriptor);
                    if (fileA != null && fileA.canRead()) {
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(fileA);
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        return typefaceCreateFromFile;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        Typeface typefaceB = super.b(context, fileInputStream);
                        fileInputStream.close();
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        return typefaceB;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            th2 = th4;
                            th3 = th5;
                            if (th2 == null) {
                                fileInputStream.close();
                                throw th3;
                            }
                            fileInputStream.close();
                            throw th3;
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        th = th6;
                        th = th7;
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            throw th;
                        }
                        if (th == null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th;
                        }
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th;
                        } catch (Throwable unused) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                th = null;
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    throw th;
                }
                if (th == null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                throw th;
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
