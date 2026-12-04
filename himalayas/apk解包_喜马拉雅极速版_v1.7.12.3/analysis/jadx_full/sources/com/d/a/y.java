package com.d.a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class y {
    private static final AtomicInteger bbz = new AtomicInteger();
    private final u aZc;
    private boolean aZf;
    private int aZg;
    private int aZh;
    private int aZi;
    private Drawable aZj;
    private final x.a bbA;
    private boolean bbB;
    private boolean bbC;
    private int bbD;
    private Drawable bbE;
    private Object tag;

    y(u uVar, Uri uri, int i) {
        this.bbC = true;
        if (uVar.baP) {
            throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
        }
        this.aZc = uVar;
        this.bbA = new x.a(uri, i, uVar.baM);
    }

    y() {
        this.bbC = true;
        this.aZc = null;
        this.bbA = new x.a(null, 0, null);
    }

    public y gq(int i) {
        if (!this.bbC) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (i == 0) {
            throw new IllegalArgumentException("Placeholder image resource invalid.");
        }
        if (this.bbE != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.bbD = i;
        return this;
    }

    public y gr(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Error image resource invalid.");
        }
        if (this.aZj != null) {
            throw new IllegalStateException("Error image already set.");
        }
        this.aZi = i;
        return this;
    }

    public y aT(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Tag invalid.");
        }
        if (this.tag != null) {
            throw new IllegalStateException("Tag already set.");
        }
        this.tag = obj;
        return this;
    }

    y BO() {
        this.bbB = false;
        return this;
    }

    y BP() {
        this.tag = null;
        return this;
    }

    public y bg(int i, int i2) {
        this.bbA.bf(i, i2);
        return this;
    }

    public y BQ() {
        this.bbA.gp(17);
        return this;
    }

    public y BR() {
        this.bbA.BL();
        return this;
    }

    public y BS() {
        this.bbA.BM();
        return this;
    }

    public y b(u.e eVar) {
        this.bbA.a(eVar);
        return this;
    }

    public y b(af afVar) {
        this.bbA.a(afVar);
        return this;
    }

    public void b(ad adVar) {
        Bitmap bitmapCW;
        long jNanoTime = System.nanoTime();
        ah.Cc();
        if (adVar == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (this.bbB) {
            throw new IllegalStateException("Fit cannot be used with a Target.");
        }
        if (!this.bbA.BK()) {
            this.aZc.a(adVar);
            adVar.E(this.bbC ? BT() : null);
            return;
        }
        x xVarK = K(jNanoTime);
        String strG = ah.g(xVarK);
        if (p.gj(this.aZg) && (bitmapCW = this.aZc.cW(strG)) != null) {
            this.aZc.a(adVar);
            adVar.b(bitmapCW, u.d.MEMORY);
        } else {
            adVar.E(this.bbC ? BT() : null);
            this.aZc.h(new ae(this.aZc, adVar, xVarK, this.aZg, this.aZh, this.aZj, strG, this.tag, this.aZi));
        }
    }

    public void a(ImageView imageView, e eVar) {
        Bitmap bitmapCW;
        long jNanoTime = System.nanoTime();
        ah.Cc();
        if (imageView == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (!this.bbA.BK()) {
            this.aZc.i(imageView);
            if (this.bbC) {
                v.a(imageView, BT());
                return;
            }
            return;
        }
        if (this.bbB) {
            if (this.bbA.BG()) {
                throw new IllegalStateException("Fit cannot be used with resize.");
            }
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (width == 0 || height == 0 || imageView.isLayoutRequested()) {
                if (this.bbC) {
                    v.a(imageView, BT());
                }
                this.aZc.a(imageView, new h(this, imageView, eVar));
                return;
            }
            this.bbA.bf(width, height);
        }
        x xVarK = K(jNanoTime);
        String strG = ah.g(xVarK);
        if (p.gj(this.aZg) && (bitmapCW = this.aZc.cW(strG)) != null) {
            this.aZc.i(imageView);
            v.a(imageView, this.aZc.context, bitmapCW, u.d.MEMORY, this.aZf, this.aZc.baN);
            if (this.aZc.baO) {
                ah.f("Main", "completed", xVarK.BF(), "from " + u.d.MEMORY);
            }
            if (eVar != null) {
                eVar.onSuccess();
                return;
            }
            return;
        }
        if (this.bbC) {
            v.a(imageView, BT());
        }
        this.aZc.h(new l(this.aZc, imageView, xVarK, this.aZg, this.aZh, this.aZi, this.aZj, strG, this.tag, eVar, this.aZf));
    }

    private Drawable BT() {
        if (this.bbD != 0) {
            return this.aZc.context.getResources().getDrawable(this.bbD);
        }
        return this.bbE;
    }

    private x K(long j) {
        int andIncrement = bbz.getAndIncrement();
        x xVarBN = this.bbA.BN();
        xVarBN.id = andIncrement;
        xVarBN.bbk = j;
        boolean z = this.aZc.baO;
        if (z) {
            ah.f("Main", "created", xVarBN.BF(), xVarBN.toString());
        }
        x xVarE = this.aZc.e(xVarBN);
        if (xVarE != xVarBN) {
            xVarE.id = andIncrement;
            xVarE.bbk = j;
            if (z) {
                ah.f("Main", "changed", xVarE.BE(), "into " + xVarE);
            }
        }
        return xVarE;
    }
}
