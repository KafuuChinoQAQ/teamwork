package okhttp3.internal.a;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.s;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @Nullable
    public final ac dMn;

    @Nullable
    public final aa dNb;

    c(aa aaVar, ac acVar) {
        this.dNb = aaVar;
        this.dMn = acVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r3.aDy().isPrivate() == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(okhttp3.ac r3, okhttp3.aa r4) {
        /*
            int r0 = r3.aDD()
            r1 = 0
            switch(r0) {
                case 200: goto L30;
                case 203: goto L30;
                case 204: goto L30;
                case 300: goto L30;
                case 301: goto L30;
                case 302: goto L9;
                case 307: goto L9;
                case 308: goto L30;
                case 404: goto L30;
                case 405: goto L30;
                case 410: goto L30;
                case 414: goto L30;
                case 501: goto L30;
                default: goto L8;
            }
        L8:
            goto L46
        L9:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.ov(r0)
            if (r0 != 0) goto L30
            okhttp3.d r0 = r3.aDy()
            int r0 = r0.aBQ()
            r2 = -1
            if (r0 != r2) goto L30
            okhttp3.d r0 = r3.aDy()
            boolean r0 = r0.isPublic()
            if (r0 != 0) goto L30
            okhttp3.d r0 = r3.aDy()
            boolean r0 = r0.isPrivate()
            if (r0 == 0) goto L46
        L30:
            okhttp3.d r3 = r3.aDy()
            boolean r3 = r3.aBP()
            if (r3 != 0) goto L45
            okhttp3.d r3 = r4.aDy()
            boolean r3 = r3.aBP()
            if (r3 != 0) goto L45
            r1 = 1
        L45:
            return r1
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.a.c.a(okhttp3.ac, okhttp3.aa):boolean");
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class a {
        private long dHo;
        private long dHp;
        final aa dMk;
        final ac dMn;
        final long dNc;
        private Date dNd;
        private String dNe;
        private Date dNf;
        private String dNg;
        private Date dNh;
        private String dNi;
        private int dNj;

        public a(long j, aa aaVar, ac acVar) {
            this.dNj = -1;
            this.dNc = j;
            this.dMk = aaVar;
            this.dMn = acVar;
            if (acVar != null) {
                this.dHo = acVar.aDJ();
                this.dHp = acVar.aDK();
                s sVarADu = acVar.aDu();
                int size = sVarADu.size();
                for (int i = 0; i < size; i++) {
                    String strOs = sVarADu.os(i);
                    String strOt = sVarADu.ot(i);
                    if ("Date".equalsIgnoreCase(strOs)) {
                        this.dNd = okhttp3.internal.c.d.parse(strOt);
                        this.dNe = strOt;
                    } else if ("Expires".equalsIgnoreCase(strOs)) {
                        this.dNh = okhttp3.internal.c.d.parse(strOt);
                    } else if ("Last-Modified".equalsIgnoreCase(strOs)) {
                        this.dNf = okhttp3.internal.c.d.parse(strOt);
                        this.dNg = strOt;
                    } else if ("ETag".equalsIgnoreCase(strOs)) {
                        this.dNi = strOt;
                    } else if ("Age".equalsIgnoreCase(strOs)) {
                        this.dNj = okhttp3.internal.c.e.B(strOt, -1);
                    }
                }
            }
        }

        public c aDT() {
            c cVarADU = aDU();
            return (cVarADU.dNb == null || !this.dMk.aDy().aBU()) ? cVarADU : new c(null, null);
        }

        private c aDU() {
            String str;
            if (this.dMn == null) {
                return new c(this.dMk, null);
            }
            if (this.dMk.aBN() && this.dMn.aCf() == null) {
                return new c(this.dMk, null);
            }
            if (!c.a(this.dMn, this.dMk)) {
                return new c(this.dMk, null);
            }
            okhttp3.d dVarADy = this.dMk.aDy();
            if (dVarADy.aBO() || j(this.dMk)) {
                return new c(this.dMk, null);
            }
            okhttp3.d dVarADy2 = this.dMn.aDy();
            long jADW = aDW();
            long jADV = aDV();
            if (dVarADy.aBQ() != -1) {
                jADV = Math.min(jADV, TimeUnit.SECONDS.toMillis(dVarADy.aBQ()));
            }
            long millis = 0;
            long millis2 = dVarADy.aBT() != -1 ? TimeUnit.SECONDS.toMillis(dVarADy.aBT()) : 0L;
            if (!dVarADy2.aBR() && dVarADy.aBS() != -1) {
                millis = TimeUnit.SECONDS.toMillis(dVarADy.aBS());
            }
            if (!dVarADy2.aBO()) {
                long j = millis2 + jADW;
                if (j < millis + jADV) {
                    ac.a aVarADF = this.dMn.aDF();
                    if (j >= jADV) {
                        aVarADF.bD("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jADW > 86400000 && aDX()) {
                        aVarADF.bD("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, aVarADF.aDL());
                }
            }
            String str2 = this.dNi;
            if (str2 != null) {
                str = "If-None-Match";
            } else if (this.dNf != null) {
                str = "If-Modified-Since";
                str2 = this.dNg;
            } else if (this.dNd != null) {
                str = "If-Modified-Since";
                str2 = this.dNe;
            } else {
                return new c(this.dMk, null);
            }
            s.a aVarACw = this.dMk.aDu().aCw();
            okhttp3.internal.a.dMB.a(aVarACw, str, str2);
            return new c(this.dMk.aDx().b(aVarACw.aCy()).aDB(), this.dMn);
        }

        private long aDV() {
            long time;
            long time2;
            okhttp3.d dVarADy = this.dMn.aDy();
            if (dVarADy.aBQ() != -1) {
                return TimeUnit.SECONDS.toMillis(dVarADy.aBQ());
            }
            if (this.dNh != null) {
                Date date = this.dNd;
                if (date != null) {
                    time2 = date.getTime();
                } else {
                    time2 = this.dHp;
                }
                long time3 = this.dNh.getTime() - time2;
                if (time3 > 0) {
                    return time3;
                }
                return 0L;
            }
            if (this.dNf == null || this.dMn.aCa().aBA().aCJ() != null) {
                return 0L;
            }
            Date date2 = this.dNd;
            if (date2 != null) {
                time = date2.getTime();
            } else {
                time = this.dHo;
            }
            long time4 = time - this.dNf.getTime();
            if (time4 > 0) {
                return time4 / 10;
            }
            return 0L;
        }

        private long aDW() {
            Date date = this.dNd;
            long jMax = date != null ? Math.max(0L, this.dHp - date.getTime()) : 0L;
            if (this.dNj != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(this.dNj));
            }
            long j = this.dHp;
            return jMax + (j - this.dHo) + (this.dNc - j);
        }

        private boolean aDX() {
            return this.dMn.aDy().aBQ() == -1 && this.dNh == null;
        }

        private static boolean j(aa aaVar) {
            return (aaVar.ov("If-Modified-Since") == null && aaVar.ov("If-None-Match") == null) ? false : true;
        }
    }
}
