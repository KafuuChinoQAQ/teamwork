package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class ChangeBounds extends Transition {
    private int[] wC;
    private boolean wD;
    private boolean wE;
    private static final String[] wv = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<Drawable, PointF> ww = new Property<Drawable, PointF>(PointF.class, "boundsOrigin") { // from class: android.support.transition.ChangeBounds.1
        private Rect wG = new Rect();

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.wG);
            this.wG.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.wG);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.wG);
            return new PointF(this.wG.left, this.wG.top);
        }
    };
    private static final Property<a, PointF> wx = new Property<a, PointF>(PointF.class, "topLeft") { // from class: android.support.transition.ChangeBounds.3
        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(a aVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(a aVar, PointF pointF) {
            aVar.a(pointF);
        }
    };
    private static final Property<a, PointF> wy = new Property<a, PointF>(PointF.class, "bottomRight") { // from class: android.support.transition.ChangeBounds.4
        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(a aVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(a aVar, PointF pointF) {
            aVar.b(pointF);
        }
    };
    private static final Property<View, PointF> wz = new Property<View, PointF>(PointF.class, "bottomRight") { // from class: android.support.transition.ChangeBounds.5
        @Override // android.util.Property
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            au.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    };
    private static final Property<View, PointF> wA = new Property<View, PointF>(PointF.class, "topLeft") { // from class: android.support.transition.ChangeBounds.6
        @Override // android.util.Property
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            au.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    };
    private static final Property<View, PointF> wB = new Property<View, PointF>(PointF.class, "position") { // from class: android.support.transition.ChangeBounds.7
        @Override // android.util.Property
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            au.f(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    };
    private static z wF = new z();

    public ChangeBounds() {
        this.wC = new int[2];
        this.wD = false;
        this.wE = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.wC = new int[2];
        this.wD = false;
        this.wE = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.yG);
        boolean zA = android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "resizeClip", 0, false);
        typedArrayObtainStyledAttributes.recycle();
        setResizeClip(zA);
    }

    @Override // android.support.transition.Transition
    public String[] getTransitionProperties() {
        return wv;
    }

    public void setResizeClip(boolean z) {
        this.wD = z;
    }

    private void c(ah ahVar) {
        View view = ahVar.view;
        if (!android.support.v4.view.t.aE(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        ahVar.values.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        ahVar.values.put("android:changeBounds:parent", ahVar.view.getParent());
        if (this.wE) {
            ahVar.view.getLocationInWindow(this.wC);
            ahVar.values.put("android:changeBounds:windowX", Integer.valueOf(this.wC[0]));
            ahVar.values.put("android:changeBounds:windowY", Integer.valueOf(this.wC[1]));
        }
        if (this.wD) {
            ahVar.values.put("android:changeBounds:clip", android.support.v4.view.t.aG(view));
        }
    }

    @Override // android.support.transition.Transition
    public void a(ah ahVar) {
        c(ahVar);
    }

    @Override // android.support.transition.Transition
    public void b(ah ahVar) {
        c(ahVar);
    }

    private boolean b(View view, View view2) {
        if (!this.wE) {
            return true;
        }
        ah ahVarD = d(view, true);
        if (ahVarD == null) {
            return view == view2;
        }
        return view2 == ahVarD.view;
    }

    @Override // android.support.transition.Transition
    public Animator a(final ViewGroup viewGroup, ah ahVar, ah ahVar2) {
        int i;
        final View view;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorA;
        if (ahVar == null || ahVar2 == null) {
            return null;
        }
        Map<String, Object> map = ahVar.values;
        Map<String, Object> map2 = ahVar2.values;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view2 = ahVar2.view;
        if (b(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) ahVar.values.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) ahVar2.values.get("android:changeBounds:bounds");
            int i3 = rect2.left;
            final int i4 = rect3.left;
            int i5 = rect2.top;
            final int i6 = rect3.top;
            int i7 = rect2.right;
            final int i8 = rect3.right;
            int i9 = rect2.bottom;
            final int i10 = rect3.bottom;
            int i11 = i7 - i3;
            int i12 = i9 - i5;
            int i13 = i8 - i4;
            int i14 = i10 - i6;
            Rect rect4 = (Rect) ahVar.values.get("android:changeBounds:clip");
            final Rect rect5 = (Rect) ahVar2.values.get("android:changeBounds:clip");
            if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
                i = 0;
            } else {
                i = (i3 == i4 && i5 == i6) ? 0 : 1;
                if (i7 != i8 || i9 != i10) {
                    i++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i++;
            }
            if (i <= 0) {
                return null;
            }
            if (!this.wD) {
                view = view2;
                au.f(view, i3, i5, i7, i9);
                if (i == 2) {
                    if (i11 == i13 && i12 == i14) {
                        animatorA = p.a(view, wB, eC().getPath(i3, i5, i4, i6));
                    } else {
                        final a aVar = new a(view);
                        ObjectAnimator objectAnimatorA = p.a(aVar, wx, eC().getPath(i3, i5, i4, i6));
                        ObjectAnimator objectAnimatorA2 = p.a(aVar, wy, eC().getPath(i7, i9, i8, i10));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorA, objectAnimatorA2);
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeBounds.8
                            private a mViewBounds;

                            {
                                this.mViewBounds = aVar;
                            }
                        });
                        animatorA = animatorSet;
                    }
                } else if (i3 != i4 || i5 != i6) {
                    animatorA = p.a(view, wA, eC().getPath(i3, i5, i4, i6));
                } else {
                    animatorA = p.a(view, wz, eC().getPath(i7, i9, i8, i10));
                }
            } else {
                view = view2;
                au.f(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
                ObjectAnimator objectAnimatorA3 = (i3 == i4 && i5 == i6) ? null : p.a(view, wB, eC().getPath(i3, i5, i4, i6));
                if (rect4 == null) {
                    i2 = 0;
                    rect = new Rect(0, 0, i11, i12);
                } else {
                    i2 = 0;
                    rect = rect4;
                }
                Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
                if (rect.equals(rect6)) {
                    objectAnimatorOfObject = null;
                } else {
                    android.support.v4.view.t.f(view, rect);
                    z zVar = wF;
                    Object[] objArr = new Object[2];
                    objArr[i2] = rect;
                    objArr[1] = rect6;
                    objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", zVar, objArr);
                    objectAnimatorOfObject.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeBounds.9
                        private boolean wN;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator) {
                            this.wN = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            if (this.wN) {
                                return;
                            }
                            android.support.v4.view.t.f(view, rect5);
                            au.f(view, i4, i6, i8, i10);
                        }
                    });
                }
                animatorA = ag.a(objectAnimatorA3, objectAnimatorOfObject);
            }
            if (view.getParent() instanceof ViewGroup) {
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                an.c(viewGroup4, true);
                a(new ad() { // from class: android.support.transition.ChangeBounds.10
                    boolean wT = false;

                    @Override // android.support.transition.ad, android.support.transition.Transition.c
                    public void a(Transition transition) {
                        if (!this.wT) {
                            an.c(viewGroup4, false);
                        }
                        transition.b(this);
                    }

                    @Override // android.support.transition.ad, android.support.transition.Transition.c
                    public void b(Transition transition) {
                        an.c(viewGroup4, false);
                    }

                    @Override // android.support.transition.ad, android.support.transition.Transition.c
                    public void c(Transition transition) {
                        an.c(viewGroup4, true);
                    }
                });
            }
            return animatorA;
        }
        int iIntValue = ((Integer) ahVar.values.get("android:changeBounds:windowX")).intValue();
        int iIntValue2 = ((Integer) ahVar.values.get("android:changeBounds:windowY")).intValue();
        int iIntValue3 = ((Integer) ahVar2.values.get("android:changeBounds:windowX")).intValue();
        int iIntValue4 = ((Integer) ahVar2.values.get("android:changeBounds:windowY")).intValue();
        if (iIntValue == iIntValue3 && iIntValue2 == iIntValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.wC);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(bitmapCreateBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
        final float fY = au.Y(view2);
        au.e(view2, 0.0f);
        au.W(viewGroup).add(bitmapDrawable);
        PathMotion pathMotionEC = eC();
        int[] iArr = this.wC;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, u.a(ww, pathMotionEC.getPath(iIntValue - iArr[0], iIntValue2 - iArr[1], iIntValue3 - iArr[0], iIntValue4 - iArr[1])));
        objectAnimatorOfPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeBounds.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                au.W(viewGroup).remove(bitmapDrawable);
                au.e(view2, fY);
            }
        });
        return objectAnimatorOfPropertyValuesHolder;
    }

    private static class a {
        private View mV;
        private int wV;
        private int wW;
        private int wX;
        private int wY;
        private int wZ;
        private int xa;

        a(View view) {
            this.mV = view;
        }

        void a(PointF pointF) {
            this.wV = Math.round(pointF.x);
            this.wW = Math.round(pointF.y);
            this.wZ++;
            if (this.wZ == this.xa) {
                ep();
            }
        }

        void b(PointF pointF) {
            this.wX = Math.round(pointF.x);
            this.wY = Math.round(pointF.y);
            this.xa++;
            if (this.wZ == this.xa) {
                ep();
            }
        }

        private void ep() {
            au.f(this.mV, this.wV, this.wW, this.wX, this.wY);
            this.wZ = 0;
            this.xa = 0;
        }
    }
}
