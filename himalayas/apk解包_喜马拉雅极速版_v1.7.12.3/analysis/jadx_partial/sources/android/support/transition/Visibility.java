package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public abstract class Visibility extends Transition {
    private static final String[] wv = {"android:visibility:visibility", "android:visibility:parent"};
    private int rO;

    public Animator a(ViewGroup viewGroup, View view, ah ahVar, ah ahVar2) {
        return null;
    }

    public Animator b(ViewGroup viewGroup, View view, ah ahVar, ah ahVar2) {
        return null;
    }

    private static class b {
        boolean AS;
        boolean AT;
        int AU;
        int AV;
        ViewGroup AW;
        ViewGroup xO;

        private b() {
        }
    }

    public Visibility() {
        this.rO = 3;
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rO = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.yH);
        int iA = android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iA != 0) {
            setMode(iA);
        }
    }

    public void setMode(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.rO = i;
    }

    public int getMode() {
        return this.rO;
    }

    @Override // android.support.transition.Transition
    public String[] getTransitionProperties() {
        return wv;
    }

    private void c(ah ahVar) {
        ahVar.values.put("android:visibility:visibility", Integer.valueOf(ahVar.view.getVisibility()));
        ahVar.values.put("android:visibility:parent", ahVar.view.getParent());
        int[] iArr = new int[2];
        ahVar.view.getLocationOnScreen(iArr);
        ahVar.values.put("android:visibility:screenLocation", iArr);
    }

    @Override // android.support.transition.Transition
    public void a(ah ahVar) {
        c(ahVar);
    }

    @Override // android.support.transition.Transition
    public void b(ah ahVar) {
        c(ahVar);
    }

    private b c(ah ahVar, ah ahVar2) {
        b bVar = new b();
        bVar.AS = false;
        bVar.AT = false;
        if (ahVar != null && ahVar.values.containsKey("android:visibility:visibility")) {
            bVar.AU = ((Integer) ahVar.values.get("android:visibility:visibility")).intValue();
            bVar.xO = (ViewGroup) ahVar.values.get("android:visibility:parent");
        } else {
            bVar.AU = -1;
            bVar.xO = null;
        }
        if (ahVar2 != null && ahVar2.values.containsKey("android:visibility:visibility")) {
            bVar.AV = ((Integer) ahVar2.values.get("android:visibility:visibility")).intValue();
            bVar.AW = (ViewGroup) ahVar2.values.get("android:visibility:parent");
        } else {
            bVar.AV = -1;
            bVar.AW = null;
        }
        if (ahVar != null && ahVar2 != null) {
            if (bVar.AU == bVar.AV && bVar.xO == bVar.AW) {
                return bVar;
            }
            if (bVar.AU != bVar.AV) {
                if (bVar.AU == 0) {
                    bVar.AT = false;
                    bVar.AS = true;
                } else if (bVar.AV == 0) {
                    bVar.AT = true;
                    bVar.AS = true;
                }
            } else if (bVar.AW == null) {
                bVar.AT = false;
                bVar.AS = true;
            } else if (bVar.xO == null) {
                bVar.AT = true;
                bVar.AS = true;
            }
        } else if (ahVar == null && bVar.AV == 0) {
            bVar.AT = true;
            bVar.AS = true;
        } else if (ahVar2 == null && bVar.AU == 0) {
            bVar.AT = false;
            bVar.AS = true;
        }
        return bVar;
    }

    @Override // android.support.transition.Transition
    public Animator a(ViewGroup viewGroup, ah ahVar, ah ahVar2) {
        b bVarC = c(ahVar, ahVar2);
        if (!bVarC.AS) {
            return null;
        }
        if (bVarC.xO == null && bVarC.AW == null) {
            return null;
        }
        if (bVarC.AT) {
            return a(viewGroup, ahVar, bVarC.AU, ahVar2, bVarC.AV);
        }
        return b(viewGroup, ahVar, bVarC.AU, ahVar2, bVarC.AV);
    }

    public Animator a(ViewGroup viewGroup, ah ahVar, int i, ah ahVar2, int i2) {
        if ((this.rO & 1) != 1 || ahVar2 == null) {
            return null;
        }
        if (ahVar == null) {
            View view = (View) ahVar2.view.getParent();
            if (c(d(view, false), c(view, false)).AS) {
                return null;
            }
        }
        return a(viewGroup, ahVar2.view, ahVar, ahVar2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0033  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    public Animator b(ViewGroup viewGroup, ah ahVar, int i, ah ahVar2, int i2) {
        int id;
        if ((this.rO & 2) != 2) {
            return null;
        }
        final View viewA = ahVar != null ? ahVar.view : null;
        View view = ahVar2 != null ? ahVar2.view : null;
        if (view == null || view.getParent() == null) {
            if (view != null) {
                viewA = view;
                view = null;
            } else if (viewA == null) {
                viewA = null;
                view = null;
            } else if (viewA.getParent() == null) {
                view = null;
            } else if (viewA.getParent() instanceof View) {
                View view2 = (View) viewA.getParent();
                if (!c(c(view2, true), d(view2, true)).AS) {
                    viewA = ag.a(viewGroup, viewA, view2);
                } else if (view2.getParent() != null || (id = view2.getId()) == -1 || viewGroup.findViewById(id) == null || !this.zk) {
                    viewA = null;
                }
                view = null;
            } else {
                viewA = null;
                view = null;
            }
        } else if (i2 == 4 || viewA == view) {
            viewA = null;
        } else {
            view = null;
        }
        if (viewA == null || ahVar == null) {
            if (view == null) {
                return null;
            }
            int visibility = view.getVisibility();
            au.p(view, 0);
            Animator animatorB = b(viewGroup, view, ahVar, ahVar2);
            if (animatorB != null) {
                a aVar = new a(view, i2, true);
                animatorB.addListener(aVar);
                android.support.transition.a.a(animatorB, aVar);
                a(aVar);
            } else {
                au.p(view, visibility);
            }
            return animatorB;
        }
        int[] iArr = (int[]) ahVar.values.get("android:visibility:screenLocation");
        int i3 = iArr[0];
        int i4 = iArr[1];
        int[] iArr2 = new int[2];
        viewGroup.getLocationOnScreen(iArr2);
        viewA.offsetLeftAndRight((i3 - iArr2[0]) - viewA.getLeft());
        viewA.offsetTopAndBottom((i4 - iArr2[1]) - viewA.getTop());
        final am amVarJ = an.j(viewGroup);
        amVarJ.add(viewA);
        Animator animatorB2 = b(viewGroup, viewA, ahVar, ahVar2);
        if (animatorB2 == null) {
            amVarJ.remove(viewA);
        } else {
            animatorB2.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.Visibility.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    amVarJ.remove(viewA);
                }
            });
        }
        return animatorB2;
    }

    @Override // android.support.transition.Transition
    public boolean b(ah ahVar, ah ahVar2) {
        if (ahVar == null && ahVar2 == null) {
            return false;
        }
        if (ahVar != null && ahVar2 != null && ahVar2.values.containsKey("android:visibility:visibility") != ahVar.values.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarC = c(ahVar, ahVar2);
        if (bVarC.AS) {
            return bVarC.AU == 0 || bVarC.AV == 0;
        }
        return false;
    }

    private static class a extends AnimatorListenerAdapter implements Transition.c, android.support.transition.b.a {
        private final int AN;
        private final ViewGroup AO;
        private final boolean AP;
        private boolean AR;
        private final View mV;
        boolean wT = false;

        @Override // android.support.transition.Transition.c
        public void f(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        a(View view, int i, boolean z) {
            this.mV = view;
            this.AN = i;
            this.AO = (ViewGroup) view.getParent();
            this.AP = z;
            suppressLayout(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, android.support.transition.b.a
        public void onAnimationPause(Animator animator) {
            if (this.wT) {
                return;
            }
            au.p(this.mV, this.AN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, android.support.transition.b.a
        public void onAnimationResume(Animator animator) {
            if (this.wT) {
                return;
            }
            au.p(this.mV, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.wT = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            eQ();
        }

        @Override // android.support.transition.Transition.c
        public void a(Transition transition) {
            eQ();
            transition.b(this);
        }

        @Override // android.support.transition.Transition.c
        public void b(Transition transition) {
            suppressLayout(false);
        }

        @Override // android.support.transition.Transition.c
        public void c(Transition transition) {
            suppressLayout(true);
        }

        private void eQ() {
            if (!this.wT) {
                au.p(this.mV, this.AN);
                ViewGroup viewGroup = this.AO;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            suppressLayout(false);
        }

        private void suppressLayout(boolean z) {
            ViewGroup viewGroup;
            if (!this.AP || this.AR == z || (viewGroup = this.AO) == null) {
                return;
            }
            this.AR = z;
            an.c(viewGroup, z);
        }
    }
}
