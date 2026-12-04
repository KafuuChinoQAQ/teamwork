package okhttp3.internal.e;

import com.xiaomi.mipush.sdk.Constants;
import okhttp3.s;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static final b.f dOY = b.f.pa(Constants.COLON_SEPARATOR);
    public static final b.f dOZ = b.f.pa(":status");
    public static final b.f dPa = b.f.pa(":method");
    public static final b.f dPb = b.f.pa(":path");
    public static final b.f dPc = b.f.pa(":scheme");
    public static final b.f dPd = b.f.pa(":authority");
    public final b.f dPe;
    public final b.f dPf;
    final int dPg;

    interface a {
        void g(s sVar);
    }

    public c(String str, String str2) {
        this(b.f.pa(str), b.f.pa(str2));
    }

    public c(b.f fVar, String str) {
        this(fVar, b.f.pa(str));
    }

    public c(b.f fVar, b.f fVar2) {
        this.dPe = fVar;
        this.dPf = fVar2;
        this.dPg = fVar.size() + 32 + fVar2.size();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.dPe.equals(cVar.dPe) && this.dPf.equals(cVar.dPf);
    }

    public int hashCode() {
        return ((527 + this.dPe.hashCode()) * 31) + this.dPf.hashCode();
    }

    public String toString() {
        return okhttp3.internal.e.format("%s: %s", this.dPe.aFU(), this.dPf.aFU());
    }
}
