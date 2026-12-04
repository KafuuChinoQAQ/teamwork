package okhttp3.internal.c;

import javax.annotation.Nullable;
import okhttp3.ad;
import okhttp3.v;

/* JADX INFO: loaded from: classes.dex */
public final class h extends ad {
    private final long baf;
    private final b.e dNU;

    @Nullable
    private final String dOC;

    public h(@Nullable String str, long j, b.e eVar) {
        this.dOC = str;
        this.baf = j;
        this.dNU = eVar;
    }

    @Override // okhttp3.ad
    public v Jy() {
        String str = this.dOC;
        if (str != null) {
            return v.ot(str);
        }
        return null;
    }

    @Override // okhttp3.ad
    public long contentLength() {
        return this.baf;
    }

    @Override // okhttp3.ad
    public b.e Jz() {
        return this.dNU;
    }
}
