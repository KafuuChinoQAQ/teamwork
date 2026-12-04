package com.d.a;

import android.graphics.Bitmap;
import android.net.NetworkInfo;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
class r extends z {
    private final j aZQ;
    private final ab aZu;

    @Override // com.d.a.z
    boolean Bt() {
        return true;
    }

    @Override // com.d.a.z
    int getRetryCount() {
        return 2;
    }

    public r(j jVar, ab abVar) {
        this.aZQ = jVar;
        this.aZu = abVar;
    }

    @Override // com.d.a.z
    public boolean a(x xVar) {
        String scheme = xVar.uri.getScheme();
        return "http".equals(scheme) || "https".equals(scheme);
    }

    @Override // com.d.a.z
    public z.a a(x xVar, int i) throws IOException {
        j.a aVarA = this.aZQ.a(xVar.uri, xVar.aZh);
        if (aVarA == null) {
            return null;
        }
        u.d dVar = aVarA.bae ? u.d.DISK : u.d.NETWORK;
        Bitmap bitmap = aVarA.getBitmap();
        if (bitmap != null) {
            return new z.a(bitmap, dVar);
        }
        InputStream inputStream = aVarA.getInputStream();
        if (inputStream == null) {
            return null;
        }
        if (dVar == u.d.DISK && aVarA.getContentLength() == 0) {
            ah.i(inputStream);
            throw new a("Received response with 0 content-length header.");
        }
        if (dVar == u.d.NETWORK && aVarA.getContentLength() > 0) {
            this.aZu.L(aVarA.getContentLength());
        }
        return new z.a(inputStream, dVar);
    }

    @Override // com.d.a.z
    boolean a(boolean z, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }
}
