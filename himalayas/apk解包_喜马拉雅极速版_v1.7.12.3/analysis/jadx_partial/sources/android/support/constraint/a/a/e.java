package android.support.constraint.a.a;

import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class e {
    final f gQ;
    final c gR;
    e gS;
    android.support.constraint.a.h gY;
    private m gP = new m(this);
    public int gT = 0;
    int gU = -1;
    private b gV = b.NONE;
    private a gW = a.RELAXED;
    private int gX = 0;

    public enum a {
        RELAXED,
        STRICT
    }

    public enum b {
        NONE,
        STRONG,
        WEAK
    }

    public enum c {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public m aW() {
        return this.gP;
    }

    public e(f fVar, c cVar) {
        this.gQ = fVar;
        this.gR = cVar;
    }

    public android.support.constraint.a.h aX() {
        return this.gY;
    }

    public void a(android.support.constraint.a.c cVar) {
        android.support.constraint.a.h hVar = this.gY;
        if (hVar == null) {
            this.gY = new android.support.constraint.a.h(android.support.constraint.a.h.a.UNRESTRICTED, null);
        } else {
            hVar.reset();
        }
    }

    public f aY() {
        return this.gQ;
    }

    public c aZ() {
        return this.gR;
    }

    public int ba() {
        e eVar;
        if (this.gQ.getVisibility() == 8) {
            return 0;
        }
        if (this.gU > -1 && (eVar = this.gS) != null && eVar.gQ.getVisibility() == 8) {
            return this.gU;
        }
        return this.gT;
    }

    public b bb() {
        return this.gV;
    }

    public e bc() {
        return this.gS;
    }

    public int bd() {
        return this.gX;
    }

    public void reset() {
        this.gS = null;
        this.gT = 0;
        this.gU = -1;
        this.gV = b.STRONG;
        this.gX = 0;
        this.gW = a.RELAXED;
        this.gP.reset();
    }

    public boolean a(e eVar, int i, b bVar, int i2) {
        return a(eVar, i, -1, bVar, i2, false);
    }

    public boolean a(e eVar, int i, int i2, b bVar, int i3, boolean z) {
        if (eVar == null) {
            this.gS = null;
            this.gT = 0;
            this.gU = -1;
            this.gV = b.NONE;
            this.gX = 2;
            return true;
        }
        if (!z && !b(eVar)) {
            return false;
        }
        this.gS = eVar;
        if (i > 0) {
            this.gT = i;
        } else {
            this.gT = 0;
        }
        this.gU = i2;
        this.gV = bVar;
        this.gX = i3;
        return true;
    }

    public boolean isConnected() {
        return this.gS != null;
    }

    public boolean b(e eVar) {
        if (eVar == null) {
            return false;
        }
        c cVarAZ = eVar.aZ();
        c cVar = this.gR;
        if (cVarAZ == cVar) {
            return cVar != c.BASELINE || (eVar.aY().bt() && aY().bt());
        }
        switch (this.gR) {
            case CENTER:
                return (cVarAZ == c.BASELINE || cVarAZ == c.CENTER_X || cVarAZ == c.CENTER_Y) ? false : true;
            case LEFT:
            case RIGHT:
                boolean z = cVarAZ == c.LEFT || cVarAZ == c.RIGHT;
                if (eVar.aY() instanceof i) {
                    return z || cVarAZ == c.CENTER_X;
                }
                return z;
            case TOP:
            case BOTTOM:
                boolean z2 = cVarAZ == c.TOP || cVarAZ == c.BOTTOM;
                if (eVar.aY() instanceof i) {
                    return z2 || cVarAZ == c.CENTER_Y;
                }
                return z2;
            case BASELINE:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return false;
            default:
                throw new AssertionError(this.gR.name());
        }
    }

    public String toString() {
        return this.gQ.bm() + Constants.COLON_SEPARATOR + this.gR.toString();
    }
}
