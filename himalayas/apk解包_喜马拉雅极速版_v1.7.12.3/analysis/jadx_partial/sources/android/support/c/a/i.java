package android.support.c.a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class i extends h {

    /* JADX INFO: renamed from: uk, reason: collision with root package name */
    static final PorterDuff.Mode f973uk = PorterDuff.Mode.SRC_IN;
    private f ul;
    private PorterDuffColorFilter um;
    private ColorFilter un;
    private boolean uo;
    private boolean uq;
    private Drawable.ConstantState ur;
    private final float[] us;
    private final Matrix ut;
    private final Rect uu;

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f2, float f3) {
        super.setHotspot(f2, f3);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    i() {
        this.uq = true;
        this.us = new float[9];
        this.ut = new Matrix();
        this.uu = new Rect();
        this.ul = new f();
    }

    i(f fVar) {
        this.uq = true;
        this.us = new float[9];
        this.ut = new Matrix();
        this.uu = new Rect();
        this.ul = fVar;
        this.um = a(this.um, fVar.vk, fVar.vl);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.uj != null) {
            this.uj.mutate();
            return this;
        }
        if (!this.uo && super.mutate() == this) {
            this.ul = new f(this.ul);
            this.uo = true;
        }
        return this;
    }

    Object U(String str) {
        return this.ul.vj.vi.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.uj != null && Build.VERSION.SDK_INT >= 24) {
            return new g(this.uj.getConstantState());
        }
        this.ul.tZ = getChangingConfigurations();
        return this.ul;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.uj != null) {
            this.uj.draw(canvas);
            return;
        }
        copyBounds(this.uu);
        if (this.uu.width() <= 0 || this.uu.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.un;
        if (colorFilter == null) {
            colorFilter = this.um;
        }
        canvas.getMatrix(this.ut);
        this.ut.getValues(this.us);
        float fAbs = Math.abs(this.us[0]);
        float fAbs2 = Math.abs(this.us[4]);
        float fAbs3 = Math.abs(this.us[1]);
        float fAbs4 = Math.abs(this.us[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.uu.width() * fAbs);
        int iHeight = (int) (this.uu.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.uu.left, this.uu.top);
        if (ec()) {
            canvas.translate(this.uu.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.uu.offsetTo(0, 0);
        this.ul.u(iMin, iMin2);
        if (!this.uq) {
            this.ul.t(iMin, iMin2);
        } else if (!this.ul.eg()) {
            this.ul.t(iMin, iMin2);
            this.ul.eh();
        }
        this.ul.a(canvas, colorFilter, this.uu);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.uj != null) {
            return android.support.v4.a.a.a.g(this.uj);
        }
        return this.ul.vj.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.uj != null) {
            this.uj.setAlpha(i);
        } else if (this.ul.vj.getRootAlpha() != i) {
            this.ul.vj.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.uj != null) {
            this.uj.setColorFilter(colorFilter);
        } else {
            this.un = colorFilter;
            invalidateSelf();
        }
    }

    PorterDuffColorFilter a(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable, android.support.v4.a.a.e
    public void setTint(int i) {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.v4.a.a.e
    public void setTintList(ColorStateList colorStateList) {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, colorStateList);
            return;
        }
        f fVar = this.ul;
        if (fVar.vk != colorStateList) {
            fVar.vk = colorStateList;
            this.um = a(this.um, colorStateList, fVar.vl);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.v4.a.a.e
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, mode);
            return;
        }
        f fVar = this.ul;
        if (fVar.vl != mode) {
            fVar.vl = mode;
            this.um = a(this.um, fVar.vk, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        f fVar;
        if (this.uj != null) {
            return this.uj.isStateful();
        }
        return super.isStateful() || !((fVar = this.ul) == null || fVar.vk == null || !this.ul.vk.isStateful());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.uj != null) {
            return this.uj.setState(iArr);
        }
        f fVar = this.ul;
        if (fVar.vk == null || fVar.vl == null) {
            return false;
        }
        this.um = a(this.um, fVar.vk, fVar.vl);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.uj != null) {
            return this.uj.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.uj != null) {
            return this.uj.getIntrinsicWidth();
        }
        return (int) this.ul.vj.vc;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.uj != null) {
            return this.uj.getIntrinsicHeight();
        }
        return (int) this.ul.vj.vd;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.uj == null) {
            return false;
        }
        android.support.v4.a.a.a.h(this.uj);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.uj != null) {
            return android.support.v4.a.a.a.f(this.uj);
        }
        return this.ul.vm;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, z);
        } else {
            this.ul.vm = z;
        }
    }

    public static i a(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            i iVar = new i();
            iVar.uj = android.support.v4.content.a.b.b(resources, i, theme);
            iVar.ur = new g(iVar.uj.getConstantState());
            return iVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            return a(resources, xml, attributeSetAsAttributeSet, theme);
        } catch (IOException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        } catch (XmlPullParserException e3) {
            Log.e("VectorDrawableCompat", "parser error", e3);
            return null;
        }
    }

    public static i a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        i iVar = new i();
        iVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return iVar;
    }

    static int c(int i, float f2) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f2)) << 24);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        if (this.uj != null) {
            this.uj.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        f fVar = this.ul;
        fVar.vj = new e();
        TypedArray typedArrayA = android.support.v4.content.a.c.a(resources, theme, attributeSet, android.support.c.a.a.tH);
        b(typedArrayA, xmlPullParser);
        typedArrayA.recycle();
        fVar.tZ = getChangingConfigurations();
        fVar.vs = true;
        b(resources, xmlPullParser, attributeSet, theme);
        this.um = a(this.um, fVar.vk, fVar.vl);
    }

    private static PorterDuff.Mode b(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void b(TypedArray typedArray, XmlPullParser xmlPullParser) throws XmlPullParserException {
        f fVar = this.ul;
        e eVar = fVar.vj;
        fVar.vl = b(android.support.v4.content.a.c.a(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateList = typedArray.getColorStateList(1);
        if (colorStateList != null) {
            fVar.vk = colorStateList;
        }
        fVar.vm = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "autoMirrored", 5, fVar.vm);
        eVar.ve = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "viewportWidth", 7, eVar.ve);
        eVar.vf = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "viewportHeight", 8, eVar.vf);
        if (eVar.ve <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (eVar.vf <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        eVar.vc = typedArray.getDimension(3, eVar.vc);
        eVar.vd = typedArray.getDimension(2, eVar.vd);
        if (eVar.vc <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (eVar.vd <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        eVar.setAlpha(android.support.v4.content.a.c.a(typedArray, xmlPullParser, "alpha", 4, eVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            eVar.vh = string;
            eVar.vi.put(string, eVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        f fVar = this.ul;
        e eVar = fVar.vj;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(eVar.vb);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                c cVar = (c) arrayDeque.peek();
                if ("path".equals(name)) {
                    b bVar = new b();
                    bVar.a(resources, attributeSet, theme, xmlPullParser);
                    cVar.jY.add(bVar);
                    if (bVar.getPathName() != null) {
                        eVar.vi.put(bVar.getPathName(), bVar);
                    }
                    z = false;
                    fVar.tZ = bVar.tZ | fVar.tZ;
                } else if ("clip-path".equals(name)) {
                    a aVar = new a();
                    aVar.a(resources, attributeSet, theme, xmlPullParser);
                    cVar.jY.add(aVar);
                    if (aVar.getPathName() != null) {
                        eVar.vi.put(aVar.getPathName(), aVar);
                    }
                    fVar.tZ = aVar.tZ | fVar.tZ;
                } else if ("group".equals(name)) {
                    c cVar2 = new c();
                    cVar2.a(resources, attributeSet, theme, xmlPullParser);
                    cVar.jY.add(cVar2);
                    arrayDeque.push(cVar2);
                    if (cVar2.getGroupName() != null) {
                        eVar.vi.put(cVar2.getGroupName(), cVar2);
                    }
                    fVar.tZ = cVar2.tZ | fVar.tZ;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    void E(boolean z) {
        this.uq = z;
    }

    private boolean ec() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && android.support.v4.a.a.a.m(this) == 1;
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.uj != null) {
            this.uj.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.uj != null) {
            return this.uj.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.ul.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.uj != null) {
            this.uj.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        if (this.uj != null) {
            this.uj.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.uj != null) {
            return this.uj.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        if (this.uj != null) {
            this.uj.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    private static class g extends Drawable.ConstantState {
        private final Drawable.ConstantState ue;

        public g(Drawable.ConstantState constantState) {
            this.ue = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            i iVar = new i();
            iVar.uj = (VectorDrawable) this.ue.newDrawable();
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            i iVar = new i();
            iVar.uj = (VectorDrawable) this.ue.newDrawable(resources);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            i iVar = new i();
            iVar.uj = (VectorDrawable) this.ue.newDrawable(resources, theme);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.ue.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.ue.getChangingConfigurations();
        }
    }

    private static class f extends Drawable.ConstantState {
        int tZ;
        e vj;
        ColorStateList vk;
        PorterDuff.Mode vl;
        boolean vm;
        Bitmap vn;
        ColorStateList vo;
        PorterDuff.Mode vp;
        int vq;
        boolean vr;
        boolean vs;
        Paint vt;

        public f(f fVar) {
            this.vk = null;
            this.vl = i.f973uk;
            if (fVar != null) {
                this.tZ = fVar.tZ;
                this.vj = new e(fVar.vj);
                if (fVar.vj.uZ != null) {
                    this.vj.uZ = new Paint(fVar.vj.uZ);
                }
                if (fVar.vj.uY != null) {
                    this.vj.uY = new Paint(fVar.vj.uY);
                }
                this.vk = fVar.vk;
                this.vl = fVar.vl;
                this.vm = fVar.vm;
            }
        }

        public void a(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.vn, (Rect) null, rect, a(colorFilter));
        }

        public boolean ef() {
            return this.vj.getRootAlpha() < 255;
        }

        public Paint a(ColorFilter colorFilter) {
            if (!ef() && colorFilter == null) {
                return null;
            }
            if (this.vt == null) {
                this.vt = new Paint();
                this.vt.setFilterBitmap(true);
            }
            this.vt.setAlpha(this.vj.getRootAlpha());
            this.vt.setColorFilter(colorFilter);
            return this.vt;
        }

        public void t(int i, int i2) {
            this.vn.eraseColor(0);
            this.vj.a(new Canvas(this.vn), i, i2, null);
        }

        public void u(int i, int i2) {
            if (this.vn == null || !v(i, i2)) {
                this.vn = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.vs = true;
            }
        }

        public boolean v(int i, int i2) {
            return i == this.vn.getWidth() && i2 == this.vn.getHeight();
        }

        public boolean eg() {
            return !this.vs && this.vo == this.vk && this.vp == this.vl && this.vr == this.vm && this.vq == this.vj.getRootAlpha();
        }

        public void eh() {
            this.vo = this.vk;
            this.vp = this.vl;
            this.vq = this.vj.getRootAlpha();
            this.vr = this.vm;
            this.vs = false;
        }

        public f() {
            this.vk = null;
            this.vl = i.f973uk;
            this.vj = new e();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new i(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new i(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.tZ;
        }
    }

    private static class e {
        private static final Matrix uW = new Matrix();
        private int tZ;
        private final Path uU;
        private final Path uV;
        private final Matrix uX;
        private Paint uY;
        private Paint uZ;
        private PathMeasure va;
        final c vb;
        float vc;
        float vd;
        float ve;
        float vf;
        int vg;
        String vh;
        final android.support.v4.f.a<String, Object> vi;

        private static float b(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public e() {
            this.uX = new Matrix();
            this.vc = 0.0f;
            this.vd = 0.0f;
            this.ve = 0.0f;
            this.vf = 0.0f;
            this.vg = 255;
            this.vh = null;
            this.vi = new android.support.v4.f.a<>();
            this.vb = new c();
            this.uU = new Path();
            this.uV = new Path();
        }

        public void setRootAlpha(int i) {
            this.vg = i;
        }

        public int getRootAlpha() {
            return this.vg;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public e(e eVar) {
            this.uX = new Matrix();
            this.vc = 0.0f;
            this.vd = 0.0f;
            this.ve = 0.0f;
            this.vf = 0.0f;
            this.vg = 255;
            this.vh = null;
            this.vi = new android.support.v4.f.a<>();
            this.vb = new c(eVar.vb, this.vi);
            this.uU = new Path(eVar.uU);
            this.uV = new Path(eVar.uV);
            this.vc = eVar.vc;
            this.vd = eVar.vd;
            this.ve = eVar.ve;
            this.vf = eVar.vf;
            this.tZ = eVar.tZ;
            this.vg = eVar.vg;
            this.vh = eVar.vh;
            String str = eVar.vh;
            if (str != null) {
                this.vi.put(str, this);
            }
        }

        private void a(c cVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            cVar.uI.set(matrix);
            cVar.uI.preConcat(cVar.uQ);
            canvas.save();
            for (int i3 = 0; i3 < cVar.jY.size(); i3++) {
                Object obj = cVar.jY.get(i3);
                if (!(obj instanceof c)) {
                    if (obj instanceof d) {
                        a(cVar, (d) obj, canvas, i, i2, colorFilter);
                    }
                } else {
                    a((c) obj, cVar.uI, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        public void a(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            a(this.vb, uW, canvas, i, i2, colorFilter);
        }

        private void a(c cVar, d dVar, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.ve;
            float f2 = i2 / this.vf;
            float fMin = Math.min(f, f2);
            Matrix matrix = cVar.uI;
            this.uX.set(matrix);
            this.uX.postScale(f, f2);
            float fA = a(matrix);
            if (fA == 0.0f) {
                return;
            }
            dVar.b(this.uU);
            Path path = this.uU;
            this.uV.reset();
            if (dVar.ed()) {
                this.uV.addPath(path, this.uX);
                canvas.clipPath(this.uV);
                return;
            }
            b bVar = (b) dVar;
            if (bVar.uC != 0.0f || bVar.uD != 1.0f) {
                float f3 = (bVar.uC + bVar.uE) % 1.0f;
                float f4 = (bVar.uD + bVar.uE) % 1.0f;
                if (this.va == null) {
                    this.va = new PathMeasure();
                }
                this.va.setPath(this.uU, false);
                float length = this.va.getLength();
                float f5 = f3 * length;
                float f6 = f4 * length;
                path.reset();
                if (f5 > f6) {
                    this.va.getSegment(f5, length, path, true);
                    this.va.getSegment(0.0f, f6, path, true);
                } else {
                    this.va.getSegment(f5, f6, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.uV.addPath(path, this.uX);
            if (bVar.uy != 0) {
                if (this.uZ == null) {
                    this.uZ = new Paint();
                    this.uZ.setStyle(Paint.Style.FILL);
                    this.uZ.setAntiAlias(true);
                }
                Paint paint = this.uZ;
                paint.setColor(i.c(bVar.uy, bVar.uB));
                paint.setColorFilter(colorFilter);
                this.uV.setFillType(bVar.uA == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.uV, paint);
            }
            if (bVar.uw != 0) {
                if (this.uY == null) {
                    this.uY = new Paint();
                    this.uY.setStyle(Paint.Style.STROKE);
                    this.uY.setAntiAlias(true);
                }
                Paint paint2 = this.uY;
                if (bVar.uG != null) {
                    paint2.setStrokeJoin(bVar.uG);
                }
                if (bVar.uF != null) {
                    paint2.setStrokeCap(bVar.uF);
                }
                paint2.setStrokeMiter(bVar.uH);
                paint2.setColor(i.c(bVar.uw, bVar.uz));
                paint2.setColorFilter(colorFilter);
                paint2.setStrokeWidth(bVar.ux * fMin * fA);
                canvas.drawPath(this.uV, paint2);
            }
        }

        private float a(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fB = b(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fB) / fMax;
            }
            return 0.0f;
        }
    }

    private static class c {
        final ArrayList<Object> jY;
        int tZ;
        private final Matrix uI;
        float uJ;
        private float uK;
        private float uL;
        private float uM;
        private float uN;
        private float uO;
        private float uP;
        private final Matrix uQ;
        private String uR;
        private int[] uv;

        public c(c cVar, android.support.v4.f.a<String, Object> aVar) {
            d aVar2;
            this.uI = new Matrix();
            this.jY = new ArrayList<>();
            this.uJ = 0.0f;
            this.uK = 0.0f;
            this.uL = 0.0f;
            this.uM = 1.0f;
            this.uN = 1.0f;
            this.uO = 0.0f;
            this.uP = 0.0f;
            this.uQ = new Matrix();
            this.uR = null;
            this.uJ = cVar.uJ;
            this.uK = cVar.uK;
            this.uL = cVar.uL;
            this.uM = cVar.uM;
            this.uN = cVar.uN;
            this.uO = cVar.uO;
            this.uP = cVar.uP;
            this.uv = cVar.uv;
            this.uR = cVar.uR;
            this.tZ = cVar.tZ;
            String str = this.uR;
            if (str != null) {
                aVar.put(str, this);
            }
            this.uQ.set(cVar.uQ);
            ArrayList<Object> arrayList = cVar.jY;
            for (int i = 0; i < arrayList.size(); i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof c) {
                    this.jY.add(new c((c) obj, aVar));
                } else {
                    if (obj instanceof b) {
                        aVar2 = new b((b) obj);
                    } else if (obj instanceof a) {
                        aVar2 = new a((a) obj);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.jY.add(aVar2);
                    if (aVar2.uT != null) {
                        aVar.put(aVar2.uT, aVar2);
                    }
                }
            }
        }

        public c() {
            this.uI = new Matrix();
            this.jY = new ArrayList<>();
            this.uJ = 0.0f;
            this.uK = 0.0f;
            this.uL = 0.0f;
            this.uM = 1.0f;
            this.uN = 1.0f;
            this.uO = 0.0f;
            this.uP = 0.0f;
            this.uQ = new Matrix();
            this.uR = null;
        }

        public String getGroupName() {
            return this.uR;
        }

        public Matrix getLocalMatrix() {
            return this.uQ;
        }

        public void a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayA = android.support.v4.content.a.c.a(resources, theme, attributeSet, android.support.c.a.a.tI);
            b(typedArrayA, xmlPullParser);
            typedArrayA.recycle();
        }

        private void b(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.uv = null;
            this.uJ = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "rotation", 5, this.uJ);
            this.uK = typedArray.getFloat(1, this.uK);
            this.uL = typedArray.getFloat(2, this.uL);
            this.uM = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "scaleX", 3, this.uM);
            this.uN = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "scaleY", 4, this.uN);
            this.uO = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "translateX", 6, this.uO);
            this.uP = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "translateY", 7, this.uP);
            String string = typedArray.getString(0);
            if (string != null) {
                this.uR = string;
            }
            ee();
        }

        private void ee() {
            this.uQ.reset();
            this.uQ.postTranslate(-this.uK, -this.uL);
            this.uQ.postScale(this.uM, this.uN);
            this.uQ.postRotate(this.uJ, 0.0f, 0.0f);
            this.uQ.postTranslate(this.uO + this.uK, this.uP + this.uL);
        }

        public float getRotation() {
            return this.uJ;
        }

        public void setRotation(float f) {
            if (f != this.uJ) {
                this.uJ = f;
                ee();
            }
        }

        public float getPivotX() {
            return this.uK;
        }

        public void setPivotX(float f) {
            if (f != this.uK) {
                this.uK = f;
                ee();
            }
        }

        public float getPivotY() {
            return this.uL;
        }

        public void setPivotY(float f) {
            if (f != this.uL) {
                this.uL = f;
                ee();
            }
        }

        public float getScaleX() {
            return this.uM;
        }

        public void setScaleX(float f) {
            if (f != this.uM) {
                this.uM = f;
                ee();
            }
        }

        public float getScaleY() {
            return this.uN;
        }

        public void setScaleY(float f) {
            if (f != this.uN) {
                this.uN = f;
                ee();
            }
        }

        public float getTranslateX() {
            return this.uO;
        }

        public void setTranslateX(float f) {
            if (f != this.uO) {
                this.uO = f;
                ee();
            }
        }

        public float getTranslateY() {
            return this.uP;
        }

        public void setTranslateY(float f) {
            if (f != this.uP) {
                this.uP = f;
                ee();
            }
        }
    }

    private static class d {
        int tZ;
        protected android.support.v4.a.b.C0013b[] uS;
        String uT;

        public boolean ed() {
            return false;
        }

        public d() {
            this.uS = null;
        }

        public d(d dVar) {
            this.uS = null;
            this.uT = dVar.uT;
            this.tZ = dVar.tZ;
            this.uS = android.support.v4.a.b.a(dVar.uS);
        }

        public void b(Path path) {
            path.reset();
            android.support.v4.a.b.C0013b[] c0013bArr = this.uS;
            if (c0013bArr != null) {
                android.support.v4.a.b.C0013b.a(c0013bArr, path);
            }
        }

        public String getPathName() {
            return this.uT;
        }

        public android.support.v4.a.b.C0013b[] getPathData() {
            return this.uS;
        }

        public void setPathData(android.support.v4.a.b.C0013b[] c0013bArr) {
            if (!android.support.v4.a.b.a(this.uS, c0013bArr)) {
                this.uS = android.support.v4.a.b.a(c0013bArr);
            } else {
                android.support.v4.a.b.b(this.uS, c0013bArr);
            }
        }
    }

    private static class a extends d {
        @Override // android.support.c.a.i.d
        public boolean ed() {
            return true;
        }

        public a() {
        }

        public a(a aVar) {
            super(aVar);
        }

        public void a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (android.support.v4.content.a.c.a(xmlPullParser, "pathData")) {
                TypedArray typedArrayA = android.support.v4.content.a.c.a(resources, theme, attributeSet, android.support.c.a.a.tK);
                a(typedArrayA);
                typedArrayA.recycle();
            }
        }

        private void a(TypedArray typedArray) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.uT = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.uS = android.support.v4.a.b.ad(string2);
            }
        }
    }

    private static class b extends d {
        int uA;
        float uB;
        float uC;
        float uD;
        float uE;
        Paint.Cap uF;
        Paint.Join uG;
        float uH;
        private int[] uv;
        int uw;
        float ux;
        int uy;
        float uz;

        public b() {
            this.uw = 0;
            this.ux = 0.0f;
            this.uy = 0;
            this.uz = 1.0f;
            this.uA = 0;
            this.uB = 1.0f;
            this.uC = 0.0f;
            this.uD = 1.0f;
            this.uE = 0.0f;
            this.uF = Paint.Cap.BUTT;
            this.uG = Paint.Join.MITER;
            this.uH = 4.0f;
        }

        public b(b bVar) {
            super(bVar);
            this.uw = 0;
            this.ux = 0.0f;
            this.uy = 0;
            this.uz = 1.0f;
            this.uA = 0;
            this.uB = 1.0f;
            this.uC = 0.0f;
            this.uD = 1.0f;
            this.uE = 0.0f;
            this.uF = Paint.Cap.BUTT;
            this.uG = Paint.Join.MITER;
            this.uH = 4.0f;
            this.uv = bVar.uv;
            this.uw = bVar.uw;
            this.ux = bVar.ux;
            this.uz = bVar.uz;
            this.uy = bVar.uy;
            this.uA = bVar.uA;
            this.uB = bVar.uB;
            this.uC = bVar.uC;
            this.uD = bVar.uD;
            this.uE = bVar.uE;
            this.uF = bVar.uF;
            this.uG = bVar.uG;
            this.uH = bVar.uH;
        }

        private Paint.Cap a(int i, Paint.Cap cap) {
            switch (i) {
                case 0:
                    return Paint.Cap.BUTT;
                case 1:
                    return Paint.Cap.ROUND;
                case 2:
                    return Paint.Cap.SQUARE;
                default:
                    return cap;
            }
        }

        private Paint.Join a(int i, Paint.Join join) {
            switch (i) {
                case 0:
                    return Paint.Join.MITER;
                case 1:
                    return Paint.Join.ROUND;
                case 2:
                    return Paint.Join.BEVEL;
                default:
                    return join;
            }
        }

        public void a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayA = android.support.v4.content.a.c.a(resources, theme, attributeSet, android.support.c.a.a.tJ);
            b(typedArrayA, xmlPullParser);
            typedArrayA.recycle();
        }

        private void b(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.uv = null;
            if (android.support.v4.content.a.c.a(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.uT = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.uS = android.support.v4.a.b.ad(string2);
                }
                this.uy = android.support.v4.content.a.c.b(typedArray, xmlPullParser, "fillColor", 1, this.uy);
                this.uB = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "fillAlpha", 12, this.uB);
                this.uF = a(android.support.v4.content.a.c.a(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.uF);
                this.uG = a(android.support.v4.content.a.c.a(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.uG);
                this.uH = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.uH);
                this.uw = android.support.v4.content.a.c.b(typedArray, xmlPullParser, "strokeColor", 3, this.uw);
                this.uz = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "strokeAlpha", 11, this.uz);
                this.ux = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "strokeWidth", 4, this.ux);
                this.uD = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "trimPathEnd", 6, this.uD);
                this.uE = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "trimPathOffset", 7, this.uE);
                this.uC = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "trimPathStart", 5, this.uC);
                this.uA = android.support.v4.content.a.c.a(typedArray, xmlPullParser, "fillType", 13, this.uA);
            }
        }

        int getStrokeColor() {
            return this.uw;
        }

        void setStrokeColor(int i) {
            this.uw = i;
        }

        float getStrokeWidth() {
            return this.ux;
        }

        void setStrokeWidth(float f) {
            this.ux = f;
        }

        float getStrokeAlpha() {
            return this.uz;
        }

        void setStrokeAlpha(float f) {
            this.uz = f;
        }

        int getFillColor() {
            return this.uy;
        }

        void setFillColor(int i) {
            this.uy = i;
        }

        float getFillAlpha() {
            return this.uB;
        }

        void setFillAlpha(float f) {
            this.uB = f;
        }

        float getTrimPathStart() {
            return this.uC;
        }

        void setTrimPathStart(float f) {
            this.uC = f;
        }

        float getTrimPathEnd() {
            return this.uD;
        }

        void setTrimPathEnd(float f) {
            this.uD = f;
        }

        float getTrimPathOffset() {
            return this.uE;
        }

        void setTrimPathOffset(float f) {
            this.uE = f;
        }
    }
}
