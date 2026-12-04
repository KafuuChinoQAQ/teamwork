package com.d.a;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    private static final long bbj = TimeUnit.SECONDS.toNanos(5);
    public final u.e aZE;
    int aZh;
    long bbk;
    public final String bbl;
    public final List<af> bbm;
    public final int bbn;
    public final int bbo;
    public final boolean bbp;
    public final int bbq;
    public final boolean bbr;
    public final boolean bbs;
    public final float bbt;
    public final float bbu;
    public final float bbv;
    public final boolean bbw;
    public final boolean bbx;
    public final Bitmap.Config bby;
    int id;
    public final int resourceId;
    public final Uri uri;

    private x(Uri uri, int i, String str, List<af> list, int i2, int i3, boolean z, boolean z2, int i4, boolean z3, float f, float f2, float f3, boolean z4, boolean z5, Bitmap.Config config, u.e eVar) {
        this.uri = uri;
        this.resourceId = i;
        this.bbl = str;
        if (list == null) {
            this.bbm = null;
        } else {
            this.bbm = Collections.unmodifiableList(list);
        }
        this.bbn = i2;
        this.bbo = i3;
        this.bbp = z;
        this.bbr = z2;
        this.bbq = i4;
        this.bbs = z3;
        this.bbt = f;
        this.bbu = f2;
        this.bbv = f3;
        this.bbw = z4;
        this.bbx = z5;
        this.bby = config;
        this.aZE = eVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{");
        int i = this.resourceId;
        if (i > 0) {
            sb.append(i);
        } else {
            sb.append(this.uri);
        }
        List<af> list = this.bbm;
        if (list != null && !list.isEmpty()) {
            for (af afVar : this.bbm) {
                sb.append(' ');
                sb.append(afVar.Cb());
            }
        }
        if (this.bbl != null) {
            sb.append(" stableKey(");
            sb.append(this.bbl);
            sb.append(')');
        }
        if (this.bbn > 0) {
            sb.append(" resize(");
            sb.append(this.bbn);
            sb.append(',');
            sb.append(this.bbo);
            sb.append(')');
        }
        if (this.bbp) {
            sb.append(" centerCrop");
        }
        if (this.bbr) {
            sb.append(" centerInside");
        }
        if (this.bbt != 0.0f) {
            sb.append(" rotation(");
            sb.append(this.bbt);
            if (this.bbw) {
                sb.append(" @ ");
                sb.append(this.bbu);
                sb.append(',');
                sb.append(this.bbv);
            }
            sb.append(')');
        }
        if (this.bbx) {
            sb.append(" purgeable");
        }
        if (this.bby != null) {
            sb.append(' ');
            sb.append(this.bby);
        }
        sb.append('}');
        return sb.toString();
    }

    String BE() {
        long jNanoTime = System.nanoTime() - this.bbk;
        if (jNanoTime > bbj) {
            return BF() + '+' + TimeUnit.NANOSECONDS.toSeconds(jNanoTime) + 's';
        }
        return BF() + '+' + TimeUnit.NANOSECONDS.toMillis(jNanoTime) + "ms";
    }

    String BF() {
        return "[R" + this.id + ']';
    }

    String getName() {
        Uri uri = this.uri;
        if (uri != null) {
            return String.valueOf(uri.getPath());
        }
        return Integer.toHexString(this.resourceId);
    }

    public boolean BG() {
        return (this.bbn == 0 && this.bbo == 0) ? false : true;
    }

    boolean BH() {
        return BI() || BJ();
    }

    boolean BI() {
        return BG() || this.bbt != 0.0f;
    }

    boolean BJ() {
        return this.bbm != null;
    }

    public static final class a {
        private u.e aZE;
        private String bbl;
        private List<af> bbm;
        private int bbn;
        private int bbo;
        private boolean bbp;
        private int bbq;
        private boolean bbr;
        private boolean bbs;
        private float bbt;
        private float bbu;
        private float bbv;
        private boolean bbw;
        private boolean bbx;
        private Bitmap.Config bby;
        private int resourceId;
        private Uri uri;

        a(Uri uri, int i, Bitmap.Config config) {
            this.uri = uri;
            this.resourceId = i;
            this.bby = config;
        }

        boolean BK() {
            return (this.uri == null && this.resourceId == 0) ? false : true;
        }

        boolean BG() {
            return (this.bbn == 0 && this.bbo == 0) ? false : true;
        }

        public a bf(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Width must be positive number or 0.");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Height must be positive number or 0.");
            }
            if (i2 == 0 && i == 0) {
                throw new IllegalArgumentException("At least one dimension has to be positive number.");
            }
            this.bbn = i;
            this.bbo = i2;
            return this;
        }

        public a gp(int i) {
            if (this.bbr) {
                throw new IllegalStateException("Center crop can not be used after calling centerInside");
            }
            this.bbp = true;
            this.bbq = i;
            return this;
        }

        public a BL() {
            if (this.bbp) {
                throw new IllegalStateException("Center inside can not be used after calling centerCrop");
            }
            this.bbr = true;
            return this;
        }

        public a BM() {
            if (this.bbo == 0 && this.bbn == 0) {
                throw new IllegalStateException("onlyScaleDown can not be applied without resize");
            }
            this.bbs = true;
            return this;
        }

        public a a(u.e eVar) {
            if (eVar == null) {
                throw new IllegalArgumentException("Priority invalid.");
            }
            if (this.aZE != null) {
                throw new IllegalStateException("Priority already set.");
            }
            this.aZE = eVar;
            return this;
        }

        public a a(af afVar) {
            if (afVar == null) {
                throw new IllegalArgumentException("Transformation must not be null.");
            }
            if (afVar.Cb() == null) {
                throw new IllegalArgumentException("Transformation key must not be null.");
            }
            if (this.bbm == null) {
                this.bbm = new ArrayList(2);
            }
            this.bbm.add(afVar);
            return this;
        }

        public x BN() {
            if (this.bbr && this.bbp) {
                throw new IllegalStateException("Center crop and center inside can not be used together.");
            }
            if (this.bbp && this.bbn == 0 && this.bbo == 0) {
                throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
            }
            if (this.bbr && this.bbn == 0 && this.bbo == 0) {
                throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
            }
            if (this.aZE == null) {
                this.aZE = u.e.NORMAL;
            }
            return new x(this.uri, this.resourceId, this.bbl, this.bbm, this.bbn, this.bbo, this.bbp, this.bbr, this.bbq, this.bbs, this.bbt, this.bbu, this.bbv, this.bbw, this.bbx, this.bby, this.aZE);
        }
    }
}
