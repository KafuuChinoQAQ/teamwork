package com.d.a;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class s implements j {
    private final okhttp3.c baA;
    private boolean baB;
    private final okhttp3.e.a baz;

    public s(Context context) {
        this(ah.bh(context));
    }

    public s(File file) {
        this(file, ah.u(file));
    }

    public s(File file, long j) {
        this(new okhttp3.x.a().a(new okhttp3.c(file, j)).aDl());
        this.baB = false;
    }

    public s(okhttp3.x xVar) {
        this.baB = true;
        this.baz = xVar;
        this.baA = xVar.aCZ();
    }

    @Override // com.d.a.j
    public j.a a(Uri uri, int i) throws IOException {
        okhttp3.d dVarABZ;
        if (i == 0) {
            dVarABZ = null;
        } else if (q.gn(i)) {
            dVarABZ = okhttp3.d.dHr;
        } else {
            okhttp3.d.a aVar = new okhttp3.d.a();
            if (!q.gl(i)) {
                aVar.aBW();
            }
            if (!q.gm(i)) {
                aVar.aBX();
            }
            dVarABZ = aVar.aBZ();
        }
        okhttp3.aa.a aVarOx = new okhttp3.aa.a().ox(uri.toString());
        if (dVarABZ != null) {
            aVarOx.a(dVarABZ);
        }
        okhttp3.ac acVarACb = this.baz.g(aVarOx.aDB()).aCb();
        int iADD = acVarACb.aDD();
        if (iADD >= 300) {
            acVarACb.aDE().close();
            throw new j.b(iADD + " " + acVarACb.message(), i, iADD);
        }
        boolean z = acVarACb.aDH() != null;
        okhttp3.ad adVarADE = acVarACb.aDE();
        return new j.a(adVarADE.byteStream(), z, adVarADE.contentLength());
    }

    @Override // com.d.a.j
    public void shutdown() {
        okhttp3.c cVar;
        if (this.baB || (cVar = this.baA) == null) {
            return;
        }
        try {
            cVar.close();
        } catch (IOException unused) {
        }
    }
}
