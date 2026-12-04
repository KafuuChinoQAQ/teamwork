package android.support.v4.view;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Display;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class t {
    static final j MB;

    static class j {
        private static Field MF;
        private static boolean MG;
        private static Field MH;
        private static boolean MI;
        private static WeakHashMap<View, String> MJ;
        static Field MM;
        WeakHashMap<View, x> ML = null;
        private static final AtomicInteger MK = new AtomicInteger(1);
        static boolean MN = false;

        public ab a(View view, ab abVar) {
            return abVar;
        }

        public void a(View view, n nVar) {
        }

        public void a(View view, r rVar) {
        }

        public Rect aG(View view) {
            return null;
        }

        public boolean aI(View view) {
            return false;
        }

        public boolean ai(View view) {
            return false;
        }

        public int ak(View view) {
            return 0;
        }

        public int al(View view) {
            return 0;
        }

        public float as(View view) {
            return 0.0f;
        }

        public float at(View view) {
            return 0.0f;
        }

        public int av(View view) {
            return 0;
        }

        public void aw(View view) {
        }

        public boolean ax(View view) {
            return false;
        }

        public boolean ay(View view) {
            return true;
        }

        public boolean az(View view) {
            return false;
        }

        public ab b(View view, ab abVar) {
            return abVar;
        }

        public void e(View view, boolean z) {
        }

        public void f(View view, float f) {
        }

        public void f(View view, Rect rect) {
        }

        public void g(View view, float f) {
        }

        public void i(View view, int i, int i2) {
        }

        public void r(View view, int i) {
        }

        public void s(View view, int i) {
        }

        j() {
        }

        public void a(View view, android.support.v4.view.a aVar) {
            view.setAccessibilityDelegate(aVar == null ? null : aVar.hC());
        }

        public boolean ah(View view) {
            if (MN) {
                return false;
            }
            if (MM == null) {
                try {
                    MM = View.class.getDeclaredField("mAccessibilityDelegate");
                    MM.setAccessible(true);
                } catch (Throwable unused) {
                    MN = true;
                    return false;
                }
            }
            try {
                return MM.get(view) != null;
            } catch (Throwable unused2) {
                MN = true;
                return false;
            }
        }

        public void aj(View view) {
            view.postInvalidate();
        }

        public void g(View view, int i, int i2, int i3, int i4) {
            view.postInvalidate(i, i2, i3, i4);
        }

        public void postOnAnimation(View view, Runnable runnable) {
            view.postDelayed(runnable, hF());
        }

        public void a(View view, Runnable runnable, long j) {
            view.postDelayed(runnable, hF() + j);
        }

        long hF() {
            return ValueAnimator.getFrameDelay();
        }

        public void a(View view, Paint paint) {
            view.setLayerType(view.getLayerType(), paint);
            view.invalidate();
        }

        public ViewParent am(View view) {
            return view.getParent();
        }

        public int an(View view) {
            return view.getPaddingLeft();
        }

        public int ao(View view) {
            return view.getPaddingRight();
        }

        public void h(View view, int i, int i2, int i3, int i4) {
            view.setPadding(i, i2, i3, i4);
        }

        public int ap(View view) {
            if (!MG) {
                try {
                    MF = View.class.getDeclaredField("mMinWidth");
                    MF.setAccessible(true);
                } catch (NoSuchFieldException unused) {
                }
                MG = true;
            }
            Field field = MF;
            if (field == null) {
                return 0;
            }
            try {
                return ((Integer) field.get(view)).intValue();
            } catch (Exception unused2) {
                return 0;
            }
        }

        public int aq(View view) {
            if (!MI) {
                try {
                    MH = View.class.getDeclaredField("mMinHeight");
                    MH.setAccessible(true);
                } catch (NoSuchFieldException unused) {
                }
                MI = true;
            }
            Field field = MH;
            if (field == null) {
                return 0;
            }
            try {
                return ((Integer) field.get(view)).intValue();
            } catch (Exception unused2) {
                return 0;
            }
        }

        public x ar(View view) {
            if (this.ML == null) {
                this.ML = new WeakHashMap<>();
            }
            x xVar = this.ML.get(view);
            if (xVar != null) {
                return xVar;
            }
            x xVar2 = new x(view);
            this.ML.put(view, xVar2);
            return xVar2;
        }

        public void b(View view, String str) {
            if (MJ == null) {
                MJ = new WeakHashMap<>();
            }
            MJ.put(view, str);
        }

        public String au(View view) {
            WeakHashMap<View, String> weakHashMap = MJ;
            if (weakHashMap == null) {
                return null;
            }
            return weakHashMap.get(view);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean aC(View view) {
            if (view instanceof android.support.v4.view.h) {
                return ((android.support.v4.view.h) view).isNestedScrollingEnabled();
            }
            return false;
        }

        public void setBackground(View view, Drawable drawable) {
            view.setBackgroundDrawable(drawable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ColorStateList aA(View view) {
            if (view instanceof s) {
                return ((s) view).getSupportBackgroundTintList();
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(View view, ColorStateList colorStateList) {
            if (view instanceof s) {
                ((s) view).setSupportBackgroundTintList(colorStateList);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(View view, PorterDuff.Mode mode) {
            if (view instanceof s) {
                ((s) view).setSupportBackgroundTintMode(mode);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PorterDuff.Mode aB(View view) {
            if (view instanceof s) {
                return ((s) view).getSupportBackgroundTintMode();
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void aD(View view) {
            if (view instanceof android.support.v4.view.h) {
                ((android.support.v4.view.h) view).stopNestedScroll();
            }
        }

        public boolean aE(View view) {
            return view.getWidth() > 0 && view.getHeight() > 0;
        }

        public float aF(View view) {
            return at(view) + as(view);
        }

        public boolean aH(View view) {
            return view.getWindowToken() != null;
        }

        public void u(View view, int i) {
            view.offsetLeftAndRight(i);
            if (view.getVisibility() == 0) {
                aK(view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    aK((View) parent);
                }
            }
        }

        public void t(View view, int i) {
            view.offsetTopAndBottom(i);
            if (view.getVisibility() == 0) {
                aK(view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    aK((View) parent);
                }
            }
        }

        private static void aK(View view) {
            float translationY = view.getTranslationY();
            view.setTranslationY(1.0f + translationY);
            view.setTranslationY(translationY);
        }

        public Display aJ(View view) {
            if (aH(view)) {
                return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
            }
            return null;
        }
    }

    static class a extends j {
        a() {
        }

        @Override // android.support.v4.view.t.j
        public boolean aI(View view) {
            return view.hasOnClickListeners();
        }
    }

    static class b extends a {
        b() {
        }

        @Override // android.support.v4.view.t.j
        public boolean ai(View view) {
            return view.hasTransientState();
        }

        @Override // android.support.v4.view.t.j
        public void e(View view, boolean z) {
            view.setHasTransientState(z);
        }

        @Override // android.support.v4.view.t.j
        public void aj(View view) {
            view.postInvalidateOnAnimation();
        }

        @Override // android.support.v4.view.t.j
        public void g(View view, int i, int i2, int i3, int i4) {
            view.postInvalidateOnAnimation(i, i2, i3, i4);
        }

        @Override // android.support.v4.view.t.j
        public void postOnAnimation(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        @Override // android.support.v4.view.t.j
        public void a(View view, Runnable runnable, long j) {
            view.postOnAnimationDelayed(runnable, j);
        }

        @Override // android.support.v4.view.t.j
        public int ak(View view) {
            return view.getImportantForAccessibility();
        }

        @Override // android.support.v4.view.t.j
        public void r(View view, int i) {
            if (i == 4) {
                i = 2;
            }
            view.setImportantForAccessibility(i);
        }

        @Override // android.support.v4.view.t.j
        public ViewParent am(View view) {
            return view.getParentForAccessibility();
        }

        @Override // android.support.v4.view.t.j
        public int ap(View view) {
            return view.getMinimumWidth();
        }

        @Override // android.support.v4.view.t.j
        public int aq(View view) {
            return view.getMinimumHeight();
        }

        @Override // android.support.v4.view.t.j
        public void aw(View view) {
            view.requestFitSystemWindows();
        }

        @Override // android.support.v4.view.t.j
        public boolean ax(View view) {
            return view.getFitsSystemWindows();
        }

        @Override // android.support.v4.view.t.j
        public boolean ay(View view) {
            return view.hasOverlappingRendering();
        }

        @Override // android.support.v4.view.t.j
        public void setBackground(View view, Drawable drawable) {
            view.setBackground(drawable);
        }
    }

    static class c extends b {
        c() {
        }

        @Override // android.support.v4.view.t.j
        public void a(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        @Override // android.support.v4.view.t.j
        public int al(View view) {
            return view.getLayoutDirection();
        }

        @Override // android.support.v4.view.t.j
        public int an(View view) {
            return view.getPaddingStart();
        }

        @Override // android.support.v4.view.t.j
        public int ao(View view) {
            return view.getPaddingEnd();
        }

        @Override // android.support.v4.view.t.j
        public void h(View view, int i, int i2, int i3, int i4) {
            view.setPaddingRelative(i, i2, i3, i4);
        }

        @Override // android.support.v4.view.t.j
        public int av(View view) {
            return view.getWindowSystemUiVisibility();
        }

        @Override // android.support.v4.view.t.j
        public boolean az(View view) {
            return view.isPaddingRelative();
        }

        @Override // android.support.v4.view.t.j
        public Display aJ(View view) {
            return view.getDisplay();
        }
    }

    static class d extends c {
        d() {
        }

        @Override // android.support.v4.view.t.j
        public void f(View view, Rect rect) {
            view.setClipBounds(rect);
        }

        @Override // android.support.v4.view.t.j
        public Rect aG(View view) {
            return view.getClipBounds();
        }
    }

    static class e extends d {
        e() {
        }

        @Override // android.support.v4.view.t.j
        public void s(View view, int i) {
            view.setAccessibilityLiveRegion(i);
        }

        @Override // android.support.v4.view.t.b, android.support.v4.view.t.j
        public void r(View view, int i) {
            view.setImportantForAccessibility(i);
        }

        @Override // android.support.v4.view.t.j
        public boolean aE(View view) {
            return view.isLaidOut();
        }

        @Override // android.support.v4.view.t.j
        public boolean aH(View view) {
            return view.isAttachedToWindow();
        }
    }

    static class f extends e {
        private static ThreadLocal<Rect> MC;

        f() {
        }

        @Override // android.support.v4.view.t.j
        public void b(View view, String str) {
            view.setTransitionName(str);
        }

        @Override // android.support.v4.view.t.j
        public String au(View view) {
            return view.getTransitionName();
        }

        @Override // android.support.v4.view.t.b, android.support.v4.view.t.j
        public void aw(View view) {
            view.requestApplyInsets();
        }

        @Override // android.support.v4.view.t.j
        public void f(View view, float f) {
            view.setElevation(f);
        }

        @Override // android.support.v4.view.t.j
        public float as(View view) {
            return view.getElevation();
        }

        @Override // android.support.v4.view.t.j
        public void g(View view, float f) {
            view.setTranslationZ(f);
        }

        @Override // android.support.v4.view.t.j
        public float at(View view) {
            return view.getTranslationZ();
        }

        @Override // android.support.v4.view.t.j
        public void a(View view, final n nVar) {
            if (nVar == null) {
                view.setOnApplyWindowInsetsListener(null);
            } else {
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: android.support.v4.view.t.f.1
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                        return (WindowInsets) ab.f(nVar.a(view2, ab.au(windowInsets)));
                    }
                });
            }
        }

        @Override // android.support.v4.view.t.j
        public boolean aC(View view) {
            return view.isNestedScrollingEnabled();
        }

        @Override // android.support.v4.view.t.j
        public void aD(View view) {
            view.stopNestedScroll();
        }

        @Override // android.support.v4.view.t.j
        public ColorStateList aA(View view) {
            return view.getBackgroundTintList();
        }

        @Override // android.support.v4.view.t.j
        public void a(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
            if (Build.VERSION.SDK_INT == 21) {
                Drawable background = view.getBackground();
                boolean z = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
                if (background == null || !z) {
                    return;
                }
                if (background.isStateful()) {
                    background.setState(view.getDrawableState());
                }
                view.setBackground(background);
            }
        }

        @Override // android.support.v4.view.t.j
        public void a(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
            if (Build.VERSION.SDK_INT == 21) {
                Drawable background = view.getBackground();
                boolean z = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
                if (background == null || !z) {
                    return;
                }
                if (background.isStateful()) {
                    background.setState(view.getDrawableState());
                }
                view.setBackground(background);
            }
        }

        @Override // android.support.v4.view.t.j
        public PorterDuff.Mode aB(View view) {
            return view.getBackgroundTintMode();
        }

        @Override // android.support.v4.view.t.j
        public ab a(View view, ab abVar) {
            WindowInsets windowInsets = (WindowInsets) ab.f(abVar);
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
            if (windowInsetsOnApplyWindowInsets != windowInsets) {
                windowInsets = new WindowInsets(windowInsetsOnApplyWindowInsets);
            }
            return ab.au(windowInsets);
        }

        @Override // android.support.v4.view.t.j
        public ab b(View view, ab abVar) {
            WindowInsets windowInsets = (WindowInsets) ab.f(abVar);
            WindowInsets windowInsetsDispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsets);
            if (windowInsetsDispatchApplyWindowInsets != windowInsets) {
                windowInsets = new WindowInsets(windowInsetsDispatchApplyWindowInsets);
            }
            return ab.au(windowInsets);
        }

        @Override // android.support.v4.view.t.j
        public float aF(View view) {
            return view.getZ();
        }

        @Override // android.support.v4.view.t.j
        public void u(View view, int i) {
            boolean z;
            Rect rectHE = hE();
            Object parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                rectHE.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !rectHE.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            } else {
                z = false;
            }
            super.u(view, i);
            if (z && rectHE.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(rectHE);
            }
        }

        @Override // android.support.v4.view.t.j
        public void t(View view, int i) {
            boolean z;
            Rect rectHE = hE();
            Object parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                rectHE.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !rectHE.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            } else {
                z = false;
            }
            super.t(view, i);
            if (z && rectHE.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(rectHE);
            }
        }

        private static Rect hE() {
            if (MC == null) {
                MC = new ThreadLocal<>();
            }
            Rect rect = MC.get();
            if (rect == null) {
                rect = new Rect();
                MC.set(rect);
            }
            rect.setEmpty();
            return rect;
        }
    }

    static class g extends f {
        g() {
        }

        @Override // android.support.v4.view.t.j
        public void i(View view, int i, int i2) {
            view.setScrollIndicators(i, i2);
        }

        @Override // android.support.v4.view.t.f, android.support.v4.view.t.j
        public void u(View view, int i) {
            view.offsetLeftAndRight(i);
        }

        @Override // android.support.v4.view.t.f, android.support.v4.view.t.j
        public void t(View view, int i) {
            view.offsetTopAndBottom(i);
        }
    }

    static class h extends g {
        h() {
        }

        @Override // android.support.v4.view.t.j
        public void a(View view, r rVar) {
            view.setPointerIcon((PointerIcon) (rVar != null ? rVar.hD() : null));
        }
    }

    static class i extends h {
        i() {
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 26) {
            MB = new i();
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            MB = new h();
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            MB = new g();
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            MB = new f();
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            MB = new e();
            return;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            MB = new d();
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            MB = new c();
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            MB = new b();
        } else if (Build.VERSION.SDK_INT >= 15) {
            MB = new a();
        } else {
            MB = new j();
        }
    }

    public static void a(View view, android.support.v4.view.a aVar) {
        MB.a(view, aVar);
    }

    public static boolean ah(View view) {
        return MB.ah(view);
    }

    public static boolean ai(View view) {
        return MB.ai(view);
    }

    public static void e(View view, boolean z) {
        MB.e(view, z);
    }

    public static void aj(View view) {
        MB.aj(view);
    }

    public static void g(View view, int i2, int i3, int i4, int i5) {
        MB.g(view, i2, i3, i4, i5);
    }

    public static void postOnAnimation(View view, Runnable runnable) {
        MB.postOnAnimation(view, runnable);
    }

    public static void a(View view, Runnable runnable, long j2) {
        MB.a(view, runnable, j2);
    }

    public static int ak(View view) {
        return MB.ak(view);
    }

    public static void r(View view, int i2) {
        MB.r(view, i2);
    }

    public static void a(View view, Paint paint) {
        MB.a(view, paint);
    }

    public static int al(View view) {
        return MB.al(view);
    }

    public static ViewParent am(View view) {
        return MB.am(view);
    }

    public static void s(View view, int i2) {
        MB.s(view, i2);
    }

    public static int an(View view) {
        return MB.an(view);
    }

    public static int ao(View view) {
        return MB.ao(view);
    }

    public static void h(View view, int i2, int i3, int i4, int i5) {
        MB.h(view, i2, i3, i4, i5);
    }

    public static int ap(View view) {
        return MB.ap(view);
    }

    public static int aq(View view) {
        return MB.aq(view);
    }

    public static x ar(View view) {
        return MB.ar(view);
    }

    public static void f(View view, float f2) {
        MB.f(view, f2);
    }

    public static float as(View view) {
        return MB.as(view);
    }

    public static void g(View view, float f2) {
        MB.g(view, f2);
    }

    public static float at(View view) {
        return MB.at(view);
    }

    public static void b(View view, String str) {
        MB.b(view, str);
    }

    public static String au(View view) {
        return MB.au(view);
    }

    public static int av(View view) {
        return MB.av(view);
    }

    public static void aw(View view) {
        MB.aw(view);
    }

    public static boolean ax(View view) {
        return MB.ax(view);
    }

    @Deprecated
    public static void f(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    public static void a(View view, n nVar) {
        MB.a(view, nVar);
    }

    public static ab a(View view, ab abVar) {
        return MB.a(view, abVar);
    }

    public static ab b(View view, ab abVar) {
        return MB.b(view, abVar);
    }

    public static boolean ay(View view) {
        return MB.ay(view);
    }

    public static boolean az(View view) {
        return MB.az(view);
    }

    public static void setBackground(View view, Drawable drawable) {
        MB.setBackground(view, drawable);
    }

    public static ColorStateList aA(View view) {
        return MB.aA(view);
    }

    public static void a(View view, ColorStateList colorStateList) {
        MB.a(view, colorStateList);
    }

    public static PorterDuff.Mode aB(View view) {
        return MB.aB(view);
    }

    public static void a(View view, PorterDuff.Mode mode) {
        MB.a(view, mode);
    }

    public static boolean aC(View view) {
        return MB.aC(view);
    }

    public static void aD(View view) {
        MB.aD(view);
    }

    public static boolean aE(View view) {
        return MB.aE(view);
    }

    public static float aF(View view) {
        return MB.aF(view);
    }

    public static void t(View view, int i2) {
        MB.t(view, i2);
    }

    public static void u(View view, int i2) {
        MB.u(view, i2);
    }

    public static void f(View view, Rect rect) {
        MB.f(view, rect);
    }

    public static Rect aG(View view) {
        return MB.aG(view);
    }

    public static boolean aH(View view) {
        return MB.aH(view);
    }

    public static boolean aI(View view) {
        return MB.aI(view);
    }

    public static void i(View view, int i2, int i3) {
        MB.i(view, i2, i3);
    }

    public static void a(View view, r rVar) {
        MB.a(view, rVar);
    }

    public static Display aJ(View view) {
        return MB.aJ(view);
    }
}
