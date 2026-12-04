package com.ss.android.socialbase.downloader.impls;

import java.io.IOException;
import java.util.List;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.x;

/* JADX INFO: loaded from: classes.dex */
public class f implements com.ss.android.socialbase.downloader.h.d {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.socialbase.downloader.h.d
    public com.ss.android.socialbase.downloader.h.c d(String str, List<com.ss.android.socialbase.downloader.f.e> list) throws IOException {
        x xVarDG = com.ss.android.socialbase.downloader.downloader.b.DG();
        if (xVarDG == null) {
            throw new IOException("can't get httpClient");
        }
        aa.a aVarADA = new aa.a().ox(str).aDA();
        if (list != null && list.size() > 0) {
            for (com.ss.android.socialbase.downloader.f.e eVar : list) {
                aVarADA.bA(eVar.a(), com.ss.android.socialbase.downloader.j.d.e(eVar.b()));
            }
        }
        final okhttp3.e eVarG = xVarDG.g(aVarADA.aDB());
        final ac acVarACb = eVarG.aCb();
        if (acVarACb == null) {
            throw new IOException("can't get response");
        }
        return new com.ss.android.socialbase.downloader.h.c() { // from class: com.ss.android.socialbase.downloader.impls.f.1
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
        };
    }
}
