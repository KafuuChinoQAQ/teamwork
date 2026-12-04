package okhttp3.internal.b;

import java.io.IOException;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.u;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements u {
    public final x dLV;

    public a(x xVar) {
        this.dLV = xVar;
    }

    @Override // okhttp3.u
    public ac a(u.a aVar) throws IOException {
        okhttp3.internal.c.g gVar = (okhttp3.internal.c.g) aVar;
        aa aaVarACa = gVar.aCa();
        g gVarAEy = gVar.aEy();
        return gVar.a(aaVarACa, gVarAEy, gVarAEy.a(this.dLV, aVar, !aaVarACa.aDt().equals("GET")), gVarAEy.aEs());
    }
}
