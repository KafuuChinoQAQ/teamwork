package com.ss.android.socialbase.downloader.impls;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.ad;
import okhttp3.x;

/* JADX INFO: loaded from: classes.dex */
public class g implements com.ss.android.socialbase.downloader.h.f {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.socialbase.downloader.h.f
    public com.ss.android.socialbase.downloader.h.e a(int i, String str, List<com.ss.android.socialbase.downloader.f.e> list) throws IOException {
        x xVarDG = com.ss.android.socialbase.downloader.downloader.b.DG();
        if (xVarDG == null) {
            throw new IOException("can't get httpClient");
        }
        aa.a aVarOx = new aa.a().ox(str);
        if (list != null && list.size() > 0) {
            for (com.ss.android.socialbase.downloader.f.e eVar : list) {
                aVarOx.bA(eVar.a(), com.ss.android.socialbase.downloader.j.d.e(eVar.b()));
            }
        }
        final okhttp3.e eVarG = xVarDG.g(aVarOx.aDB());
        final ac acVarACb = eVarG.aCb();
        if (acVarACb == null) {
            throw new IOException("can't get response");
        }
        final ad adVarADE = acVarACb.aDE();
        if (adVarADE == null) {
            return null;
        }
        InputStream inputStreamByteStream = adVarADE.byteStream();
        String strOv = acVarACb.ov("Content-Encoding");
        final InputStream gZIPInputStream = (strOv == null || !"gzip".equalsIgnoreCase(strOv) || (inputStreamByteStream instanceof GZIPInputStream)) ? inputStreamByteStream : new GZIPInputStream(inputStreamByteStream);
        return new com.ss.android.socialbase.downloader.h.e() { // from class: com.ss.android.socialbase.downloader.impls.g.1
            @Override // com.ss.android.socialbase.downloader.h.e
            public InputStream a() throws IOException {
                return gZIPInputStream;
            }

            @Override // com.ss.android.socialbase.downloader.h.c
            public String a(String str2) {
                return acVarACb.ov(str2);
            }

            @Override // com.ss.android.socialbase.downloader.h.c
            public int b() throws IOException {
                return acVarACb.aDD();
            }

            @Override // com.ss.android.socialbase.downloader.h.c
            public void c() {
                okhttp3.e eVar2 = eVarG;
                if (eVar2 == null || eVar2.isCanceled()) {
                    return;
                }
                eVarG.cancel();
            }

            @Override // com.ss.android.socialbase.downloader.h.e
            public void d() {
                try {
                    if (adVarADE != null) {
                        adVarADE.close();
                    }
                    if (eVarG == null || eVarG.isCanceled()) {
                        return;
                    }
                    eVarG.cancel();
                } catch (Throwable unused) {
                }
            }
        };
    }
}
