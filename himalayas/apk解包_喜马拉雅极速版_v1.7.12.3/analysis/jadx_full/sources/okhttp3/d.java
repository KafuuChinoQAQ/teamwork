package okhttp3;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d dHq = new a().aBW().aBZ();
    public static final d dHr = new a().aBY().a(Integer.MAX_VALUE, TimeUnit.SECONDS).aBZ();
    private final boolean dHA;

    @Nullable
    String dHB;
    private final int dHs;
    private final int dHt;
    private final boolean dHu;
    private final boolean dHv;
    private final int dHw;
    private final int dHx;
    private final boolean dHy;
    private final boolean dHz;
    private final boolean dbL;
    private final boolean dbN;
    private final boolean isPublic;

    private d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.dbL = z;
        this.dbN = z2;
        this.dHs = i;
        this.dHt = i2;
        this.dHu = z3;
        this.isPublic = z4;
        this.dHv = z5;
        this.dHw = i3;
        this.dHx = i4;
        this.dHy = z6;
        this.dHz = z7;
        this.dHA = z8;
        this.dHB = str;
    }

    d(a aVar) {
        this.dbL = aVar.dbL;
        this.dbN = aVar.dbN;
        this.dHs = aVar.dHs;
        this.dHt = -1;
        this.dHu = false;
        this.isPublic = false;
        this.dHv = false;
        this.dHw = aVar.dHw;
        this.dHx = aVar.dHx;
        this.dHy = aVar.dHy;
        this.dHz = aVar.dHz;
        this.dHA = aVar.dHA;
    }

    public boolean aBO() {
        return this.dbL;
    }

    public boolean aBP() {
        return this.dbN;
    }

    public int aBQ() {
        return this.dHs;
    }

    public boolean isPrivate() {
        return this.dHu;
    }

    public boolean isPublic() {
        return this.isPublic;
    }

    public boolean aBR() {
        return this.dHv;
    }

    public int aBS() {
        return this.dHw;
    }

    public int aBT() {
        return this.dHx;
    }

    public boolean aBU() {
        return this.dHy;
    }

    public static d a(s sVar) {
        int i;
        String strTrim;
        int size = sVar.size();
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iB = -1;
        int iB2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iB3 = -1;
        int iB4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        for (int i2 = 0; i2 < size; i2++) {
            String strOs = sVar.os(i2);
            String strOt = sVar.ot(i2);
            if (!strOs.equalsIgnoreCase("Cache-Control")) {
                if (strOs.equalsIgnoreCase("Pragma")) {
                    z = false;
                }
            } else if (str != null) {
                z = false;
            } else {
                str = strOt;
            }
            for (int i3 = 0; i3 < strOt.length(); i3 = i) {
                int i4 = okhttp3.internal.c.e.i(strOt, i3, "=,;");
                String strTrim2 = strOt.substring(i3, i4).trim();
                if (i4 == strOt.length() || strOt.charAt(i4) == ',' || strOt.charAt(i4) == ';') {
                    i = i4 + 1;
                    strTrim = null;
                } else {
                    int iA = okhttp3.internal.c.e.A(strOt, i4 + 1);
                    if (iA < strOt.length() && strOt.charAt(iA) == '\"') {
                        int i5 = iA + 1;
                        int i6 = okhttp3.internal.c.e.i(strOt, i5, "\"");
                        strTrim = strOt.substring(i5, i6);
                        i = i6 + 1;
                    } else {
                        i = okhttp3.internal.c.e.i(strOt, iA, ",;");
                        strTrim = strOt.substring(iA, i).trim();
                    }
                }
                if ("no-cache".equalsIgnoreCase(strTrim2)) {
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(strTrim2)) {
                    z3 = true;
                } else if ("max-age".equalsIgnoreCase(strTrim2)) {
                    iB = okhttp3.internal.c.e.B(strTrim, -1);
                } else if ("s-maxage".equalsIgnoreCase(strTrim2)) {
                    iB2 = okhttp3.internal.c.e.B(strTrim, -1);
                } else if ("private".equalsIgnoreCase(strTrim2)) {
                    z4 = true;
                } else if ("public".equalsIgnoreCase(strTrim2)) {
                    z5 = true;
                } else if ("must-revalidate".equalsIgnoreCase(strTrim2)) {
                    z6 = true;
                } else if ("max-stale".equalsIgnoreCase(strTrim2)) {
                    iB3 = okhttp3.internal.c.e.B(strTrim, Integer.MAX_VALUE);
                } else if ("min-fresh".equalsIgnoreCase(strTrim2)) {
                    iB4 = okhttp3.internal.c.e.B(strTrim, -1);
                } else if ("only-if-cached".equalsIgnoreCase(strTrim2)) {
                    z7 = true;
                } else if ("no-transform".equalsIgnoreCase(strTrim2)) {
                    z8 = true;
                } else if ("immutable".equalsIgnoreCase(strTrim2)) {
                    z9 = true;
                }
            }
        }
        return new d(z2, z3, iB, iB2, z4, z5, z6, iB3, iB4, z7, z8, z9, !z ? null : str);
    }

    public String toString() {
        String str = this.dHB;
        if (str != null) {
            return str;
        }
        String strABV = aBV();
        this.dHB = strABV;
        return strABV;
    }

    private String aBV() {
        StringBuilder sb = new StringBuilder();
        if (this.dbL) {
            sb.append("no-cache, ");
        }
        if (this.dbN) {
            sb.append("no-store, ");
        }
        if (this.dHs != -1) {
            sb.append("max-age=");
            sb.append(this.dHs);
            sb.append(", ");
        }
        if (this.dHt != -1) {
            sb.append("s-maxage=");
            sb.append(this.dHt);
            sb.append(", ");
        }
        if (this.dHu) {
            sb.append("private, ");
        }
        if (this.isPublic) {
            sb.append("public, ");
        }
        if (this.dHv) {
            sb.append("must-revalidate, ");
        }
        if (this.dHw != -1) {
            sb.append("max-stale=");
            sb.append(this.dHw);
            sb.append(", ");
        }
        if (this.dHx != -1) {
            sb.append("min-fresh=");
            sb.append(this.dHx);
            sb.append(", ");
        }
        if (this.dHy) {
            sb.append("only-if-cached, ");
        }
        if (this.dHz) {
            sb.append("no-transform, ");
        }
        if (this.dHA) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        boolean dHA;
        int dHs = -1;
        int dHw = -1;
        int dHx = -1;
        boolean dHy;
        boolean dHz;
        boolean dbL;
        boolean dbN;

        public a aBW() {
            this.dbL = true;
            return this;
        }

        public a aBX() {
            this.dbN = true;
            return this;
        }

        public a a(int i, TimeUnit timeUnit) {
            if (i < 0) {
                throw new IllegalArgumentException("maxStale < 0: " + i);
            }
            long seconds = timeUnit.toSeconds(i);
            this.dHw = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        public a aBY() {
            this.dHy = true;
            return this;
        }

        public d aBZ() {
            return new d(this);
        }
    }
}
