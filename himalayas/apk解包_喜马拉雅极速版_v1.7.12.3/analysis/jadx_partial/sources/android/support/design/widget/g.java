package android.support.design.widget;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.support.v4.view.t;
import android.support.v7.widget.be;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
final class g {
    private static final boolean ns;
    private static final Paint nt;
    private boolean gK;
    private final View mV;
    private ColorStateList nD;
    private ColorStateList nE;
    private float nF;
    private float nG;
    private float nH;
    private float nI;
    private float nJ;
    private float nK;
    private Typeface nL;
    private Typeface nM;
    private Typeface nN;
    private CharSequence nO;
    private CharSequence nP;
    private boolean nQ;
    private Bitmap nR;
    private Paint nS;
    private float nT;
    private float nU;
    private float nV;
    private float nW;
    private int[] nX;
    private boolean nY;
    private boolean nu;
    private float nv;
    private Interpolator oa;
    private Interpolator ob;
    private float oc;
    private float od;
    private float oe;
    private int of;
    private float og;
    private float oh;
    private float oi;
    private int oj;
    private int nz = 16;
    private int nA = 16;
    private float nB = 15.0f;
    private float nC = 15.0f;
    private final TextPaint nZ = new TextPaint(129);
    private final Rect nx = new Rect();
    private final Rect nw = new Rect();
    private final RectF ny = new RectF();

    static {
        ns = Build.VERSION.SDK_INT < 18;
        nt = null;
        Paint paint = nt;
        if (paint != null) {
            paint.setAntiAlias(true);
            nt.setColor(-65281);
        }
    }

    public g(View view) {
        this.mV = view;
    }

    void a(Interpolator interpolator) {
        this.ob = interpolator;
        cK();
    }

    void b(Interpolator interpolator) {
        this.oa = interpolator;
        cK();
    }

    void j(float f) {
        if (this.nB != f) {
            this.nB = f;
            cK();
        }
    }

    void b(ColorStateList colorStateList) {
        if (this.nE != colorStateList) {
            this.nE = colorStateList;
            cK();
        }
    }

    void c(ColorStateList colorStateList) {
        if (this.nD != colorStateList) {
            this.nD = colorStateList;
            cK();
        }
    }

    void d(int i, int i2, int i3, int i4) {
        if (a(this.nw, i, i2, i3, i4)) {
            return;
        }
        this.nw.set(i, i2, i3, i4);
        this.nY = true;
        cy();
    }

    void e(int i, int i2, int i3, int i4) {
        if (a(this.nx, i, i2, i3, i4)) {
            return;
        }
        this.nx.set(i, i2, i3, i4);
        this.nY = true;
        cy();
    }

    void cy() {
        this.nu = this.nx.width() > 0 && this.nx.height() > 0 && this.nw.width() > 0 && this.nw.height() > 0;
    }

    void an(int i) {
        if (this.nz != i) {
            this.nz = i;
            cK();
        }
    }

    int cz() {
        return this.nz;
    }

    void ao(int i) {
        if (this.nA != i) {
            this.nA = i;
            cK();
        }
    }

    int cA() {
        return this.nA;
    }

    void ap(int i) {
        be beVarA = be.a(this.mV.getContext(), i, android.support.v7.a.a.j.TextAppearance);
        if (beVarA.hasValue(android.support.v7.a.a.j.TextAppearance_android_textColor)) {
            this.nE = beVarA.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColor);
        }
        if (beVarA.hasValue(android.support.v7.a.a.j.TextAppearance_android_textSize)) {
            this.nC = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.TextAppearance_android_textSize, (int) this.nC);
        }
        this.of = beVarA.getInt(android.support.v7.a.a.j.TextAppearance_android_shadowColor, 0);
        this.od = beVarA.getFloat(android.support.v7.a.a.j.TextAppearance_android_shadowDx, 0.0f);
        this.oe = beVarA.getFloat(android.support.v7.a.a.j.TextAppearance_android_shadowDy, 0.0f);
        this.oc = beVarA.getFloat(android.support.v7.a.a.j.TextAppearance_android_shadowRadius, 0.0f);
        beVarA.recycle();
        if (Build.VERSION.SDK_INT >= 16) {
            this.nL = ar(i);
        }
        cK();
    }

    void aq(int i) {
        be beVarA = be.a(this.mV.getContext(), i, android.support.v7.a.a.j.TextAppearance);
        if (beVarA.hasValue(android.support.v7.a.a.j.TextAppearance_android_textColor)) {
            this.nD = beVarA.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColor);
        }
        if (beVarA.hasValue(android.support.v7.a.a.j.TextAppearance_android_textSize)) {
            this.nB = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.TextAppearance_android_textSize, (int) this.nB);
        }
        this.oj = beVarA.getInt(android.support.v7.a.a.j.TextAppearance_android_shadowColor, 0);
        this.oh = beVarA.getFloat(android.support.v7.a.a.j.TextAppearance_android_shadowDx, 0.0f);
        this.oi = beVarA.getFloat(android.support.v7.a.a.j.TextAppearance_android_shadowDy, 0.0f);
        this.og = beVarA.getFloat(android.support.v7.a.a.j.TextAppearance_android_shadowRadius, 0.0f);
        beVarA.recycle();
        if (Build.VERSION.SDK_INT >= 16) {
            this.nM = ar(i);
        }
        cK();
    }

    private Typeface ar(int i) {
        TypedArray typedArrayObtainStyledAttributes = this.mV.getContext().obtainStyledAttributes(i, new int[]{R.attr.fontFamily});
        try {
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                return Typeface.create(string, 0);
            }
            return null;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    void a(Typeface typeface) {
        if (a(this.nL, typeface)) {
            this.nL = typeface;
            cK();
        }
    }

    void b(Typeface typeface) {
        if (a(this.nM, typeface)) {
            this.nM = typeface;
            cK();
        }
    }

    void c(Typeface typeface) {
        this.nM = typeface;
        this.nL = typeface;
        cK();
    }

    Typeface cB() {
        Typeface typeface = this.nL;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    Typeface cC() {
        Typeface typeface = this.nM;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    void k(float f) {
        float fB = android.support.v4.c.a.b(f, 0.0f, 1.0f);
        if (fB != this.nv) {
            this.nv = fB;
            cF();
        }
    }

    final boolean setState(int[] iArr) {
        this.nX = iArr;
        if (!isStateful()) {
            return false;
        }
        cK();
        return true;
    }

    final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.nE;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.nD) != null && colorStateList.isStateful());
    }

    float cD() {
        return this.nv;
    }

    float cE() {
        return this.nC;
    }

    private void cF() {
        l(this.nv);
    }

    private void l(float f) {
        m(f);
        this.nJ = a(this.nH, this.nI, f, this.oa);
        this.nK = a(this.nF, this.nG, f, this.oa);
        n(a(this.nB, this.nC, f, this.ob));
        if (this.nE != this.nD) {
            this.nZ.setColor(b(cG(), cH(), f));
        } else {
            this.nZ.setColor(cH());
        }
        this.nZ.setShadowLayer(a(this.og, this.oc, f, null), a(this.oh, this.od, f, null), a(this.oi, this.oe, f, null), b(this.oj, this.of, f));
        t.aj(this.mV);
    }

    private int cG() {
        int[] iArr = this.nX;
        if (iArr != null) {
            return this.nD.getColorForState(iArr, 0);
        }
        return this.nD.getDefaultColor();
    }

    private int cH() {
        int[] iArr = this.nX;
        if (iArr != null) {
            return this.nE.getColorForState(iArr, 0);
        }
        return this.nE.getDefaultColor();
    }

    private void cI() {
        float f = this.nW;
        o(this.nC);
        CharSequence charSequence = this.nP;
        float fMeasureText = charSequence != null ? this.nZ.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(this.nA, this.gK ? 1 : 0);
        int i = absoluteGravity & 112;
        if (i == 48) {
            this.nG = this.nx.top - this.nZ.ascent();
        } else if (i == 80) {
            this.nG = this.nx.bottom;
        } else {
            this.nG = this.nx.centerY() + (((this.nZ.descent() - this.nZ.ascent()) / 2.0f) - this.nZ.descent());
        }
        int i2 = absoluteGravity & 8388615;
        if (i2 == 1) {
            this.nI = this.nx.centerX() - (fMeasureText / 2.0f);
        } else if (i2 == 5) {
            this.nI = this.nx.right - fMeasureText;
        } else {
            this.nI = this.nx.left;
        }
        o(this.nB);
        CharSequence charSequence2 = this.nP;
        float fMeasureText2 = charSequence2 != null ? this.nZ.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int absoluteGravity2 = android.support.v4.view.c.getAbsoluteGravity(this.nz, this.gK ? 1 : 0);
        int i3 = absoluteGravity2 & 112;
        if (i3 == 48) {
            this.nF = this.nw.top - this.nZ.ascent();
        } else if (i3 == 80) {
            this.nF = this.nw.bottom;
        } else {
            this.nF = this.nw.centerY() + (((this.nZ.descent() - this.nZ.ascent()) / 2.0f) - this.nZ.descent());
        }
        int i4 = absoluteGravity2 & 8388615;
        if (i4 == 1) {
            this.nH = this.nw.centerX() - (fMeasureText2 / 2.0f);
        } else if (i4 == 5) {
            this.nH = this.nw.right - fMeasureText2;
        } else {
            this.nH = this.nw.left;
        }
        cL();
        n(f);
    }

    private void m(float f) {
        this.ny.left = a(this.nw.left, this.nx.left, f, this.oa);
        this.ny.top = a(this.nF, this.nG, f, this.oa);
        this.ny.right = a(this.nw.right, this.nx.right, f, this.oa);
        this.ny.bottom = a(this.nw.bottom, this.nx.bottom, f, this.oa);
    }

    public void draw(Canvas canvas) {
        float fAscent;
        int iSave = canvas.save();
        if (this.nP != null && this.nu) {
            float f = this.nJ;
            float f2 = this.nK;
            boolean z = this.nQ && this.nR != null;
            if (z) {
                fAscent = this.nT * this.nV;
                float f3 = this.nU;
            } else {
                fAscent = this.nZ.ascent() * this.nV;
                this.nZ.descent();
                float f4 = this.nV;
            }
            float f5 = z ? f2 + fAscent : f2;
            float f6 = this.nV;
            if (f6 != 1.0f) {
                canvas.scale(f6, f6, f, f5);
            }
            if (z) {
                canvas.drawBitmap(this.nR, f, f5, this.nS);
            } else {
                CharSequence charSequence = this.nP;
                canvas.drawText(charSequence, 0, charSequence.length(), f, f5, this.nZ);
            }
        }
        canvas.restoreToCount(iSave);
    }

    private boolean a(CharSequence charSequence) {
        return (t.al(this.mV) == 1 ? android.support.v4.e.c.KF : android.support.v4.e.c.KE).isRtl(charSequence, 0, charSequence.length());
    }

    private void n(float f) {
        o(f);
        this.nQ = ns && this.nV != 1.0f;
        if (this.nQ) {
            cJ();
        }
        t.aj(this.mV);
    }

    private boolean a(Typeface typeface, Typeface typeface2) {
        return !(typeface == null || typeface.equals(typeface2)) || (typeface == null && typeface2 != null);
    }

    private void o(float f) {
        float f2;
        boolean z;
        boolean z2;
        if (this.nO == null) {
            return;
        }
        float fWidth = this.nx.width();
        float fWidth2 = this.nw.width();
        if (b(f, this.nC)) {
            float f3 = this.nC;
            this.nV = 1.0f;
            if (a(this.nN, this.nL)) {
                this.nN = this.nL;
                z2 = true;
            } else {
                z2 = false;
            }
            f2 = f3;
            z = z2;
        } else {
            f2 = this.nB;
            if (a(this.nN, this.nM)) {
                this.nN = this.nM;
                z = true;
            } else {
                z = false;
            }
            if (b(f, this.nB)) {
                this.nV = 1.0f;
            } else {
                this.nV = f / this.nB;
            }
            float f4 = this.nC / this.nB;
            fWidth = fWidth2 * f4 > fWidth ? Math.min(fWidth / f4, fWidth2) : fWidth2;
        }
        if (fWidth > 0.0f) {
            z = this.nW != f2 || this.nY || z;
            this.nW = f2;
            this.nY = false;
        }
        if (this.nP == null || z) {
            this.nZ.setTextSize(this.nW);
            this.nZ.setTypeface(this.nN);
            this.nZ.setLinearText(this.nV != 1.0f);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.nO, this.nZ, fWidth, TextUtils.TruncateAt.END);
            if (TextUtils.equals(charSequenceEllipsize, this.nP)) {
                return;
            }
            this.nP = charSequenceEllipsize;
            this.gK = a(this.nP);
        }
    }

    private void cJ() {
        if (this.nR != null || this.nw.isEmpty() || TextUtils.isEmpty(this.nP)) {
            return;
        }
        l(0.0f);
        this.nT = this.nZ.ascent();
        this.nU = this.nZ.descent();
        TextPaint textPaint = this.nZ;
        CharSequence charSequence = this.nP;
        int iRound = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
        int iRound2 = Math.round(this.nU - this.nT);
        if (iRound <= 0 || iRound2 <= 0) {
            return;
        }
        this.nR = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.nR);
        CharSequence charSequence2 = this.nP;
        canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, iRound2 - this.nZ.descent(), this.nZ);
        if (this.nS == null) {
            this.nS = new Paint(3);
        }
    }

    public void cK() {
        if (this.mV.getHeight() <= 0 || this.mV.getWidth() <= 0) {
            return;
        }
        cI();
        cF();
    }

    void setText(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.nO)) {
            this.nO = charSequence;
            this.nP = null;
            cL();
            cK();
        }
    }

    CharSequence getText() {
        return this.nO;
    }

    private void cL() {
        Bitmap bitmap = this.nR;
        if (bitmap != null) {
            bitmap.recycle();
            this.nR = null;
        }
    }

    private static boolean b(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    ColorStateList cM() {
        return this.nE;
    }

    private static int b(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    private static float a(float f, float f2, float f3, Interpolator interpolator) {
        if (interpolator != null) {
            f3 = interpolator.getInterpolation(f3);
        }
        return a.a(f, f2, f3);
    }

    private static boolean a(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }
}
