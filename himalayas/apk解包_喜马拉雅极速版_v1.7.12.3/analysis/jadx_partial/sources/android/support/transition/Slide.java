package android.support.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class Slide extends Visibility {
    private a yv;
    private int yw;
    private static final TimeInterpolator xz = new DecelerateInterpolator();
    private static final TimeInterpolator xA = new AccelerateInterpolator();
    private static final a yx = new b() { // from class: android.support.transition.Slide.1
        @Override // android.support.transition.Slide.a
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };
    private static final a yy = new b() { // from class: android.support.transition.Slide.2
        @Override // android.support.transition.Slide.a
        public float b(ViewGroup viewGroup, View view) {
            if (android.support.v4.view.t.al(viewGroup) == 1) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };
    private static final a yz = new c() { // from class: android.support.transition.Slide.3
        @Override // android.support.transition.Slide.a
        public float c(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };
    private static final a yA = new b() { // from class: android.support.transition.Slide.4
        @Override // android.support.transition.Slide.a
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };
    private static final a yB = new b() { // from class: android.support.transition.Slide.5
        @Override // android.support.transition.Slide.a
        public float b(ViewGroup viewGroup, View view) {
            if (android.support.v4.view.t.al(viewGroup) == 1) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };
    private static final a yC = new c() { // from class: android.support.transition.Slide.6
        @Override // android.support.transition.Slide.a
        public float c(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    private interface a {
        float b(ViewGroup viewGroup, View view);

        float c(ViewGroup viewGroup, View view);
    }

    private static abstract class b implements a {
        private b() {
        }

        @Override // android.support.transition.Slide.a
        public float c(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    private static abstract class c implements a {
        private c() {
        }

        @Override // android.support.transition.Slide.a
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        this.yv = yC;
        this.yw = 80;
        setSlideEdge(80);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.yv = yC;
        this.yw = 80;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.yK);
        int iA = android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        typedArrayObtainStyledAttributes.recycle();
        setSlideEdge(iA);
    }

    private void c(ah ahVar) {
        int[] iArr = new int[2];
        ahVar.view.getLocationOnScreen(iArr);
        ahVar.values.put("android:slide:screenPosition", iArr);
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    public void a(ah ahVar) {
        super.a(ahVar);
        c(ahVar);
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    public void b(ah ahVar) {
        super.b(ahVar);
        c(ahVar);
    }

    public void setSlideEdge(int i) {
        if (i == 3) {
            this.yv = yx;
        } else if (i == 5) {
            this.yv = yA;
        } else if (i == 48) {
            this.yv = yz;
        } else if (i == 80) {
            this.yv = yC;
        } else if (i == 8388611) {
            this.yv = yy;
        } else if (i == 8388613) {
            this.yv = yB;
        } else {
            throw new IllegalArgumentException("Invalid slide direction");
        }
        this.yw = i;
        ab abVar = new ab();
        abVar.setSide(i);
        a(abVar);
    }

    @Override // android.support.transition.Visibility
    public Animator a(ViewGroup viewGroup, View view, ah ahVar, ah ahVar2) {
        if (ahVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) ahVar2.values.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return aj.a(view, ahVar2, iArr[0], iArr[1], this.yv.b(viewGroup, view), this.yv.c(viewGroup, view), translationX, translationY, xz);
    }

    @Override // android.support.transition.Visibility
    public Animator b(ViewGroup viewGroup, View view, ah ahVar, ah ahVar2) {
        if (ahVar == null) {
            return null;
        }
        int[] iArr = (int[]) ahVar.values.get("android:slide:screenPosition");
        return aj.a(view, ahVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.yv.b(viewGroup, view), this.yv.c(viewGroup, view), xA);
    }
}
