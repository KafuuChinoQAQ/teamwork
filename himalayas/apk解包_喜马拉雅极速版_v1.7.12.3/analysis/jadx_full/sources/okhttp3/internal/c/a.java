package okhttp3.internal.c;

import b.n;
import java.io.IOException;
import java.util.List;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.ac;
import okhttp3.m;
import okhttp3.u;
import okhttp3.v;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements u {
    private final m dLE;

    public a(m mVar) {
        this.dLE = mVar;
    }

    @Override // okhttp3.u
    public ac a(u.a aVar) throws IOException {
        aa aaVarACa = aVar.aCa();
        aa.a aVarADx = aaVarACa.aDx();
        ab abVarADv = aaVarACa.aDv();
        if (abVarADv != null) {
            v vVarJy = abVarADv.Jy();
            if (vVarJy != null) {
                aVarADx.bz("Content-Type", vVarJy.toString());
            }
            long jContentLength = abVarADv.contentLength();
            if (jContentLength != -1) {
                aVarADx.bz("Content-Length", Long.toString(jContentLength));
                aVarADx.oy("Transfer-Encoding");
            } else {
                aVarADx.bz("Transfer-Encoding", "chunked");
                aVarADx.oy("Content-Length");
            }
        }
        boolean z = false;
        if (aaVarACa.ov("Host") == null) {
            aVarADx.bz("Host", okhttp3.internal.e.a(aaVarACa.aBA(), false));
        }
        if (aaVarACa.ov("Connection") == null) {
            aVarADx.bz("Connection", "Keep-Alive");
        }
        if (aaVarACa.ov("Accept-Encoding") == null && aaVarACa.ov("Range") == null) {
            z = true;
            aVarADx.bz("Accept-Encoding", "gzip");
        }
        List<okhttp3.l> listB = this.dLE.b(aaVarACa.aBA());
        if (!listB.isEmpty()) {
            aVarADx.bz("Cookie", bb(listB));
        }
        if (aaVarACa.ov("User-Agent") == null) {
            aVarADx.bz("User-Agent", okhttp3.internal.f.aDR());
        }
        ac acVarH = aVar.h(aVarADx.aDB());
        e.a(this.dLE, aaVarACa.aBA(), acVarH.aDu());
        ac.a aVarI = acVarH.aDF().i(aaVarACa);
        if (z && "gzip".equalsIgnoreCase(acVarH.ov("Content-Encoding")) && e.n(acVarH)) {
            b.l lVar = new b.l(acVarH.aDE().Jz());
            aVarI.c(acVarH.aDu().aCw().of("Content-Encoding").of("Content-Length").aCy());
            aVarI.a(new h(acVarH.ov("Content-Type"), -1L, n.c(lVar)));
        }
        return aVarI.aDL();
    }

    private String bb(List<okhttp3.l> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            okhttp3.l lVar = list.get(i);
            sb.append(lVar.name());
            sb.append('=');
            sb.append(lVar.value());
        }
        return sb.toString();
    }
}
