package android.support.rastermill;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements Animatable, Runnable {
    private static HandlerThread vF;
    private static Handler vG;
    private final Object bc;
    private int mE;
    private int mLoopCount;
    private final Paint ng;
    private final FrameSequence vI;
    private final FrameSequence.a vJ;
    private BitmapShader vK;
    private BitmapShader vL;
    private final Rect vM;
    private final InterfaceC0011a vN;
    private boolean vO;
    private Bitmap vP;
    private Bitmap vQ;
    private int vR;
    private int vS;
    private long vT;
    private long vU;
    private int vV;
    private b vW;
    private RectF vX;
    private Runnable vY;
    private Runnable vZ;
    private float wa;
    private float wb;
    private boolean wc;
    private ImageView.ScaleType wd;
    private RectF we;
    private Matrix wf;
    private static final Object vE = new Object();
    private static InterfaceC0011a vH = new InterfaceC0011a() { // from class: android.support.rastermill.a.1
        @Override // android.support.rastermill.a.InterfaceC0011a
        public void c(Bitmap bitmap) {
        }

        @Override // android.support.rastermill.a.InterfaceC0011a
        public Bitmap w(int i, int i2) {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
    };

    /* JADX INFO: renamed from: android.support.rastermill.a$a, reason: collision with other inner class name */
    public interface InterfaceC0011a {
        void c(Bitmap bitmap);

        Bitmap w(int i, int i2);
    }

    public interface b {
        void k(a aVar);
    }

    private static void ek() {
        synchronized (vE) {
            if (vF != null) {
                return;
            }
            vF = new HandlerThread("FrameSequence decoding thread", 10);
            vF.start();
            vG = new Handler(vF.getLooper());
        }
    }

    private static Bitmap a(InterfaceC0011a interfaceC0011a, int i, int i2) {
        Bitmap bitmapW = interfaceC0011a.w(i, i2);
        if (bitmapW.getWidth() < i || bitmapW.getHeight() < i2 || bitmapW.getConfig() != Bitmap.Config.ARGB_8888) {
            throw new IllegalArgumentException("Invalid bitmap provided");
        }
        return bitmapW;
    }

    public a(FrameSequence frameSequence) {
        this(frameSequence, vH);
    }

    public a(FrameSequence frameSequence, InterfaceC0011a interfaceC0011a) {
        this.bc = new Object();
        this.vO = false;
        this.vS = 2;
        this.mLoopCount = 1;
        this.vX = new RectF();
        this.vY = new Runnable() { // from class: android.support.rastermill.a.2
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                Bitmap bitmap;
                synchronized (a.this.bc) {
                    if (a.this.vO) {
                        return;
                    }
                    int i = a.this.vV;
                    if (i < 0) {
                        return;
                    }
                    Bitmap bitmap2 = a.this.vQ;
                    a.this.mE = 2;
                    long jA = 0;
                    boolean z2 = false;
                    try {
                        jA = a.this.vJ.a(i, bitmap2, i - 2);
                        z = false;
                    } catch (Exception e) {
                        Log.e("FrameSequence", "exception during decode: " + e);
                        z = true;
                    }
                    if (jA < 20) {
                        jA = 100;
                    }
                    synchronized (a.this.bc) {
                        bitmap = null;
                        if (a.this.vO) {
                            Bitmap bitmap3 = a.this.vQ;
                            a.this.vQ = null;
                            bitmap = bitmap3;
                        } else if (a.this.vV >= 0 && a.this.mE == 2) {
                            a.this.vU = z ? Long.MAX_VALUE : jA + a.this.vT;
                            a.this.mE = 3;
                            z2 = true;
                        }
                    }
                    if (z2) {
                        a aVar = a.this;
                        aVar.scheduleSelf(aVar, aVar.vU);
                    }
                    if (bitmap != null) {
                        a.this.vN.c(bitmap);
                    }
                }
            }
        };
        this.vZ = new Runnable() { // from class: android.support.rastermill.a.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (a.this.bc) {
                    a.this.vV = -1;
                    a.this.mE = 0;
                }
                if (a.this.vW != null) {
                    a.this.vW.k(a.this);
                }
            }
        };
        this.wc = true;
        this.wd = ImageView.ScaleType.CENTER_INSIDE;
        this.we = new RectF();
        if (frameSequence == null || interfaceC0011a == null) {
            throw new IllegalArgumentException();
        }
        this.vI = frameSequence;
        this.vJ = frameSequence.ej();
        int width = frameSequence.getWidth();
        int height = frameSequence.getHeight();
        this.vN = interfaceC0011a;
        this.vP = a(interfaceC0011a, width, height);
        this.vQ = a(interfaceC0011a, width, height);
        this.vM = new Rect(0, 0, width, height);
        this.ng = new Paint();
        this.ng.setFilterBitmap(true);
        this.ng.setAntiAlias(true);
        this.vK = new BitmapShader(this.vP, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        this.vL = new BitmapShader(this.vQ, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        this.vT = 0L;
        this.vV = -1;
        this.vJ.a(0, this.vP, -1);
        ek();
    }

    public final void f(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            return;
        }
        if (this.wa == f && this.wb == f2) {
            return;
        }
        this.wa = f;
        this.wb = f2;
        invalidateSelf();
    }

    public Bitmap el() {
        Bitmap bitmapW = this.vN.w(this.vI.getWidth(), this.vI.getHeight());
        this.vJ.a(0, bitmapW, -1);
        return bitmapW;
    }

    private void em() {
        if (this.vO) {
            throw new IllegalStateException("Cannot perform operation on recycled drawable");
        }
    }

    protected void finalize() throws Throwable {
        try {
            this.vJ.destroy();
        } finally {
            super.finalize();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        synchronized (this.bc) {
            em();
            if (this.mE == 3 && this.vU - SystemClock.uptimeMillis() <= 0) {
                this.mE = 4;
            }
            if (isRunning() && this.mE == 4) {
                Bitmap bitmap = this.vQ;
                this.vQ = this.vP;
                this.vP = bitmap;
                BitmapShader bitmapShader = this.vL;
                this.vL = this.vK;
                this.vK = bitmapShader;
                this.vT = SystemClock.uptimeMillis();
                boolean z = true;
                if (this.vV == this.vI.getFrameCount() - 1) {
                    this.vR++;
                    if ((this.vS == 1 && this.vR == this.mLoopCount) || ((this.vS == 3 && this.vR == this.vI.ei()) || getFrameCount() <= 1)) {
                        z = false;
                    }
                }
                if (z) {
                    en();
                } else {
                    scheduleSelf(this.vZ, 0L);
                }
            }
        }
        this.ng.setShader(this.vK);
        this.vX.set(getBounds());
        if (this.wf == null) {
            this.wf = new Matrix();
            a(getIntrinsicWidth(), getIntrinsicHeight(), this.vX);
        }
        this.vK.setLocalMatrix(this.wf);
        canvas.drawRoundRect(this.vX, this.wa, this.wb, this.ng);
    }

    private void en() {
        this.mE = 1;
        this.vV = (this.vV + 1) % this.vI.getFrameCount();
        vG.post(this.vY);
    }

    public int getFrameCount() {
        FrameSequence frameSequence = this.vI;
        if (frameSequence == null) {
            return 0;
        }
        return frameSequence.getFrameCount();
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        synchronized (this.bc) {
            if (this.vV < 0 || this.mE != 3) {
                z = false;
            } else {
                this.mE = 4;
                z = true;
            }
        }
        if (z) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (isRunning()) {
            return;
        }
        synchronized (this.bc) {
            em();
            if (this.mE == 1) {
                return;
            }
            this.vR = 0;
            en();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (isRunning()) {
            unscheduleSelf(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        boolean z;
        synchronized (this.bc) {
            z = this.vV > -1 && !this.vO;
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        synchronized (this.bc) {
            this.vV = -1;
            this.mE = 0;
        }
        super.unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (!this.wc) {
            return visible;
        }
        if (!z) {
            stop();
        } else if (z2 || visible) {
            stop();
            start();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.ng.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.ng.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ng.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.vI.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.vI.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.vI.isOpaque() ? -1 : -2;
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.wd != scaleType) {
            this.wd = scaleType;
            this.wf = null;
            invalidateSelf();
        }
    }

    private void a(int i, int i2, RectF rectF) {
        float fWidth;
        float fWidth2;
        if (this.wd == null) {
        }
        float f = i;
        float f2 = i2;
        float fHeight = 0.0f;
        this.we.set(0.0f, 0.0f, f, f2);
        switch (AnonymousClass4.wh[this.wd.ordinal()]) {
            case 1:
                this.wf.set(null);
                this.wf.setTranslate((int) (((rectF.width() - f) * 0.5f) + 0.5f), (int) (((rectF.height() - f2) * 0.5f) + 0.5f));
                break;
            case 2:
                this.wf.set(null);
                if (rectF.height() * f > rectF.width() * f2) {
                    fWidth = rectF.height() / f2;
                    fWidth2 = (rectF.width() - (f * fWidth)) * 0.5f;
                } else {
                    fWidth = rectF.width() / f;
                    fHeight = (rectF.height() - (f2 * fWidth)) * 0.5f;
                    fWidth2 = 0.0f;
                }
                this.wf.setScale(fWidth, fWidth);
                this.wf.postTranslate((int) (fWidth2 + 0.5f), (int) (fHeight + 0.5f));
                break;
            case 3:
                this.wf.set(null);
                float fMin = (f > rectF.width() || f2 > rectF.height()) ? Math.min(rectF.width() / f, rectF.height() / f2) : 1.0f;
                float fWidth3 = (int) (((rectF.width() - (f * fMin)) * 0.5f) + 0.5f);
                float fHeight2 = (int) (((rectF.height() - (f2 * fMin)) * 0.5f) + 0.5f);
                this.wf.setScale(fMin, fMin);
                this.wf.postTranslate(fWidth3, fHeight2);
                this.wf.mapRect(rectF);
                this.wf.setRectToRect(this.we, rectF, Matrix.ScaleToFit.FILL);
                break;
            case 4:
                this.wf.setRectToRect(this.we, rectF, Matrix.ScaleToFit.CENTER);
                this.wf.mapRect(rectF);
                this.wf.setRectToRect(this.we, rectF, Matrix.ScaleToFit.FILL);
                break;
            case 5:
                this.wf.setRectToRect(this.we, rectF, Matrix.ScaleToFit.END);
                this.wf.mapRect(rectF);
                this.wf.setRectToRect(this.we, rectF, Matrix.ScaleToFit.FILL);
                break;
            case 6:
                this.wf.setRectToRect(this.we, rectF, Matrix.ScaleToFit.START);
                this.wf.mapRect(rectF);
                this.wf.setRectToRect(this.we, rectF, Matrix.ScaleToFit.FILL);
                break;
            default:
                this.wf.set(null);
                this.wf.setRectToRect(this.we, rectF, Matrix.ScaleToFit.FILL);
                break;
        }
    }

    /* JADX INFO: renamed from: android.support.rastermill.a$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] wh = new int[ImageView.ScaleType.values().length];

        static {
            try {
                wh[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                wh[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                wh[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                wh[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                wh[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                wh[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                wh[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }
}
