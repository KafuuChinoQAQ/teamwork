package com.airbnb.lottie.d;

import android.content.Context;
import android.support.v4.f.j;
import com.airbnb.lottie.d;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
class b {
    private final Context appContext;
    private final String url;

    b(Context context, String str) {
        this.appContext = context.getApplicationContext();
        this.url = str;
    }

    j<a, InputStream> tI() {
        a aVar;
        try {
            File fileAE = aE(this.url);
            if (fileAE == null) {
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(fileAE);
                if (fileAE.getAbsolutePath().endsWith(".zip")) {
                    aVar = a.Zip;
                } else {
                    aVar = a.Json;
                }
                d.aq("Cache hit for " + this.url + " at " + fileAE.getAbsolutePath());
                return new j<>(aVar, fileInputStream);
            } catch (FileNotFoundException unused) {
                return null;
            }
        } catch (FileNotFoundException unused2) {
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    File a(InputStream inputStream, a aVar) throws IOException {
        File file = new File(this.appContext.getCacheDir(), a(this.url, aVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    void a(a aVar) {
        File file = new File(this.appContext.getCacheDir(), a(this.url, aVar, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        d.aq("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        d.ar("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    private File aE(String str) throws FileNotFoundException {
        File file = new File(this.appContext.getCacheDir(), a(str, a.Json, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(this.appContext.getCacheDir(), a(str, a.Zip, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    private static String a(String str, a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? aVar.aAq : aVar.tH());
        return sb.toString();
    }
}
