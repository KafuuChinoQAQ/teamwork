package android.support.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
class g extends View implements i {
    private final Matrix mMatrix;
    final View mV;
    ViewGroup xO;
    View xP;
    int xQ;
    private int xR;
    private int xS;
    Matrix xT;
    private final ViewTreeObserver.OnPreDrawListener xU;

    static class a implements i.a {
        a() {
        }

        @Override // android.support.transition.i.a
        public i a(View view, ViewGroup viewGroup, Matrix matrix) {
            g gVarK = g.K(view);
            if (gVarK == null) {
                FrameLayout frameLayoutF = f(viewGroup);
                if (frameLayoutF == null) {
                    return null;
                }
                gVarK = new g(view);
                frameLayoutF.addView(gVarK);
            }
            gVarK.xQ++;
            return gVarK;
        }

        @Override // android.support.transition.i.a
        public void L(View view) {
            g gVarK = g.K(view);
            if (gVarK != null) {
                gVarK.xQ--;
                if (gVarK.xQ <= 0) {
                    ViewParent parent = gVarK.getParent();
                    if (parent instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) parent;
                        viewGroup.endViewTransition(gVarK);
                        viewGroup.removeView(gVarK);
                    }
                }
            }
        }

        private static FrameLayout f(ViewGroup viewGroup) {
            while (!(viewGroup instanceof FrameLayout)) {
                ViewParent parent = viewGroup.getParent();
                if (!(parent instanceof ViewGroup)) {
                    return null;
                }
                viewGroup = (ViewGroup) parent;
            }
            return (FrameLayout) viewGroup;
        }
    }

    g(View view) {
        super(view.getContext());
        this.mMatrix = new Matrix();
        this.xU = new ViewTreeObserver.OnPreDrawListener() { // from class: android.support.transition.g.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                g gVar = g.this;
                gVar.xT = gVar.mV.getMatrix();
                android.support.v4.view.t.aj(g.this);
                if (g.this.xO == null || g.this.xP == null) {
                    return true;
                }
                g.this.xO.endViewTransition(g.this.xP);
                android.support.v4.view.t.aj(g.this.xO);
                g gVar2 = g.this;
                gVar2.xO = null;
                gVar2.xP = null;
                return true;
            }
        };
        this.mV = view;
        setLayerType(2, null);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(this.mV, this);
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr);
        this.mV.getLocationOnScreen(iArr2);
        iArr2[0] = (int) (iArr2[0] - this.mV.getTranslationX());
        iArr2[1] = (int) (iArr2[1] - this.mV.getTranslationY());
        this.xR = iArr2[0] - iArr[0];
        this.xS = iArr2[1] - iArr[1];
        this.mV.getViewTreeObserver().addOnPreDrawListener(this.xU);
        this.mV.setVisibility(4);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.mV.getViewTreeObserver().removeOnPreDrawListener(this.xU);
        this.mV.setVisibility(0);
        a(this.mV, (g) null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.mMatrix.set(this.xT);
        this.mMatrix.postTranslate(this.xR, this.xS);
        canvas.setMatrix(this.mMatrix);
        this.mV.draw(canvas);
    }

    @Override // android.view.View, android.support.transition.i
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.mV.setVisibility(i == 0 ? 4 : 0);
    }

    @Override // android.support.transition.i
    public void a(ViewGroup viewGroup, View view) {
        this.xO = viewGroup;
        this.xP = view;
    }

    private static void a(View view, g gVar) {
        view.setTag(y.a.ghost_view, gVar);
    }

    static g K(View view) {
        return (g) view.getTag(y.a.ghost_view);
    }
}
