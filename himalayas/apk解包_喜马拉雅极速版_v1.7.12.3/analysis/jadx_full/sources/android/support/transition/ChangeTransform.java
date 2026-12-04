package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class ChangeTransform extends Transition {
    private static final String[] wv = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    private static final Property<b, float[]> xg = new Property<b, float[]>(float[].class, "nonTranslations") { // from class: android.support.transition.ChangeTransform.1
        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] get(b bVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(b bVar, float[] fArr) {
            bVar.setValues(fArr);
        }
    };
    private static final Property<b, PointF> xh = new Property<b, PointF>(PointF.class, "translations") { // from class: android.support.transition.ChangeTransform.2
        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PointF get(b bVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(b bVar, PointF pointF) {
            bVar.c(pointF);
        }
    };
    private static final boolean xi;
    private boolean wE;
    private boolean xj;
    private Matrix xk;

    static {
        xi = Build.VERSION.SDK_INT >= 21;
    }

    public ChangeTransform() {
        this.xj = true;
        this.wE = true;
        this.xk = new Matrix();
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.xj = true;
        this.wE = true;
        this.xk = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.yJ);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.xj = android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.wE = android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.support.transition.Transition
    public String[] getTransitionProperties() {
        return wv;
    }

    private void c(ah ahVar) {
        View view = ahVar.view;
        if (view.getVisibility() == 8) {
            return;
        }
        ahVar.values.put("android:changeTransform:parent", view.getParent());
        ahVar.values.put("android:changeTransform:transforms", new c(view));
        Matrix matrix = view.getMatrix();
        ahVar.values.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.wE) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            au.a(viewGroup, matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            ahVar.values.put("android:changeTransform:parentMatrix", matrix2);
            ahVar.values.put("android:changeTransform:intermediateMatrix", view.getTag(y.a.transition_transform));
            ahVar.values.put("android:changeTransform:intermediateParentMatrix", view.getTag(y.a.parent_matrix));
        }
    }

    @Override // android.support.transition.Transition
    public void a(ah ahVar) {
        c(ahVar);
        if (xi) {
            return;
        }
        ((ViewGroup) ahVar.view.getParent()).startViewTransition(ahVar.view);
    }

    @Override // android.support.transition.Transition
    public void b(ah ahVar) {
        c(ahVar);
    }

    @Override // android.support.transition.Transition
    public Animator a(ViewGroup viewGroup, ah ahVar, ah ahVar2) {
        if (ahVar == null || ahVar2 == null || !ahVar.values.containsKey("android:changeTransform:parent") || !ahVar2.values.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) ahVar.values.get("android:changeTransform:parent");
        boolean z = this.wE && !a(viewGroup2, (ViewGroup) ahVar2.values.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) ahVar.values.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            ahVar.values.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) ahVar.values.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            ahVar.values.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z) {
            a(ahVar, ahVar2);
        }
        ObjectAnimator objectAnimatorA = a(ahVar, ahVar2, z);
        if (z && objectAnimatorA != null && this.xj) {
            b(viewGroup, ahVar, ahVar2);
        } else if (!xi) {
            viewGroup2.endViewTransition(ahVar.view);
        }
        return objectAnimatorA;
    }

    private ObjectAnimator a(ah ahVar, ah ahVar2, final boolean z) {
        Matrix matrix = (Matrix) ahVar.values.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) ahVar2.values.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = o.uW;
        }
        final Matrix matrix3 = matrix2 == null ? o.uW : matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        final c cVar = (c) ahVar2.values.get("android:changeTransform:transforms");
        final View view = ahVar2.view;
        H(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        final b bVar = new b(view, fArr);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bVar, PropertyValuesHolder.ofObject(xg, new f(new float[9]), fArr, fArr2), u.a(xh, eC().getPath(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeTransform.3
            private boolean wN;
            private Matrix xk = new Matrix();

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.wN = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.wN) {
                    if (z && ChangeTransform.this.xj) {
                        b(matrix3);
                    } else {
                        view.setTag(y.a.transition_transform, null);
                        view.setTag(y.a.parent_matrix, null);
                    }
                }
                au.c(view, null);
                cVar.J(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                b(bVar.getMatrix());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                ChangeTransform.H(view);
            }

            private void b(Matrix matrix4) {
                this.xk.set(matrix4);
                view.setTag(y.a.transition_transform, this.xk);
                cVar.J(view);
            }
        };
        objectAnimatorOfPropertyValuesHolder.addListener(animatorListenerAdapter);
        android.support.transition.a.a(objectAnimatorOfPropertyValuesHolder, animatorListenerAdapter);
        return objectAnimatorOfPropertyValuesHolder;
    }

    private boolean a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (!N(viewGroup) || !N(viewGroup2)) {
            return viewGroup == viewGroup2;
        }
        ah ahVarD = d(viewGroup, true);
        return ahVarD != null && viewGroup2 == ahVarD.view;
    }

    private void b(ViewGroup viewGroup, ah ahVar, ah ahVar2) {
        View view = ahVar2.view;
        Matrix matrix = new Matrix((Matrix) ahVar2.values.get("android:changeTransform:parentMatrix"));
        au.b(viewGroup, matrix);
        i iVarA = j.a(view, viewGroup, matrix);
        if (iVarA == null) {
            return;
        }
        iVarA.a((ViewGroup) ahVar.values.get("android:changeTransform:parent"), ahVar.view);
        Transition transition = this;
        while (transition.zf != null) {
            transition = transition.zf;
        }
        transition.a(new a(view, iVarA));
        if (xi) {
            if (ahVar.view != ahVar2.view) {
                au.e(ahVar.view, 0.0f);
            }
            au.e(view, 1.0f);
        }
    }

    private void a(ah ahVar, ah ahVar2) {
        Matrix matrix = (Matrix) ahVar2.values.get("android:changeTransform:parentMatrix");
        ahVar2.view.setTag(y.a.parent_matrix, matrix);
        Matrix matrix2 = this.xk;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) ahVar.values.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            ahVar.values.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) ahVar.values.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void H(View view) {
        a(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        android.support.v4.view.t.g(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    private static class c {
        final float uM;
        final float uN;
        final float xs;
        final float xt;
        final float xu;
        final float xv;
        final float xw;
        final float xx;

        c(View view) {
            this.xs = view.getTranslationX();
            this.xt = view.getTranslationY();
            this.xu = android.support.v4.view.t.at(view);
            this.uM = view.getScaleX();
            this.uN = view.getScaleY();
            this.xv = view.getRotationX();
            this.xw = view.getRotationY();
            this.xx = view.getRotation();
        }

        public void J(View view) {
            ChangeTransform.a(view, this.xs, this.xt, this.xu, this.uM, this.uN, this.xv, this.xw, this.xx);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.xs == this.xs && cVar.xt == this.xt && cVar.xu == this.xu && cVar.uM == this.uM && cVar.uN == this.uN && cVar.xv == this.xv && cVar.xw == this.xw && cVar.xx == this.xx;
        }

        public int hashCode() {
            float f = this.xs;
            int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.xt;
            int iFloatToIntBits2 = (iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.xu;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.uM;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.uN;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.xv;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.xw;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.xx;
            return iFloatToIntBits7 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0);
        }
    }

    private static class a extends ad {
        private View mV;
        private i xq;

        a(View view, i iVar) {
            this.mV = view;
            this.xq = iVar;
        }

        @Override // android.support.transition.ad, android.support.transition.Transition.c
        public void a(Transition transition) {
            transition.b(this);
            j.L(this.mV);
            this.mV.setTag(y.a.transition_transform, null);
            this.mV.setTag(y.a.parent_matrix, null);
        }

        @Override // android.support.transition.ad, android.support.transition.Transition.c
        public void b(Transition transition) {
            this.xq.setVisibility(4);
        }

        @Override // android.support.transition.ad, android.support.transition.Transition.c
        public void c(Transition transition) {
            this.xq.setVisibility(0);
        }
    }

    private static class b {
        private final Matrix mMatrix = new Matrix();
        private final View mV;
        private final float[] xr;
        private float xs;
        private float xt;

        b(View view, float[] fArr) {
            this.mV = view;
            this.xr = (float[]) fArr.clone();
            float[] fArr2 = this.xr;
            this.xs = fArr2[2];
            this.xt = fArr2[5];
            eq();
        }

        void setValues(float[] fArr) {
            System.arraycopy(fArr, 0, this.xr, 0, fArr.length);
            eq();
        }

        void c(PointF pointF) {
            this.xs = pointF.x;
            this.xt = pointF.y;
            eq();
        }

        private void eq() {
            float[] fArr = this.xr;
            fArr[2] = this.xs;
            fArr[5] = this.xt;
            this.mMatrix.setValues(fArr);
            au.c(this.mV, this.mMatrix);
        }

        Matrix getMatrix() {
            return this.mMatrix;
        }
    }
}
