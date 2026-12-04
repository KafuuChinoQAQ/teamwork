package android.support.transition;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class ar implements at {
    protected a Al;

    ar(Context context, ViewGroup viewGroup, View view) {
        this.Al = new a(context, viewGroup, view, this);
    }

    static ViewGroup U(View view) {
        while (view != null) {
            if (view.getId() == 16908290 && (view instanceof ViewGroup)) {
                return (ViewGroup) view;
            }
            if (view.getParent() instanceof ViewGroup) {
                view = (ViewGroup) view.getParent();
            }
        }
        return null;
    }

    static ar V(View view) {
        ViewGroup viewGroupU = U(view);
        if (viewGroupU == null) {
            return null;
        }
        int childCount = viewGroupU.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroupU.getChildAt(i);
            if (childAt instanceof a) {
                return ((a) childAt).Aq;
            }
        }
        return new ak(viewGroupU.getContext(), viewGroupU, view);
    }

    @Override // android.support.transition.at
    public void add(Drawable drawable) {
        this.Al.add(drawable);
    }

    @Override // android.support.transition.at
    public void remove(Drawable drawable) {
        this.Al.remove(drawable);
    }

    static class a extends ViewGroup {
        static Method Am;
        ViewGroup An;
        View Ao;
        ArrayList<Drawable> Ap;
        ar Aq;

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        static {
            try {
                Am = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", Integer.TYPE, Integer.TYPE, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        a(Context context, ViewGroup viewGroup, View view, ar arVar) {
            super(context);
            this.Ap = null;
            this.An = viewGroup;
            this.Ao = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.Aq = arVar;
        }

        public void add(Drawable drawable) {
            if (this.Ap == null) {
                this.Ap = new ArrayList<>();
            }
            if (this.Ap.contains(drawable)) {
                return;
            }
            this.Ap.add(drawable);
            invalidate(drawable.getBounds());
            drawable.setCallback(this);
        }

        public void remove(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.Ap;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
            }
        }

        @Override // android.view.View
        protected boolean verifyDrawable(Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.Ap) != null && arrayList.contains(drawable));
        }

        public void add(View view) {
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != this.An && viewGroup.getParent() != null && android.support.v4.view.t.aH(viewGroup)) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.An.getLocationOnScreen(iArr2);
                    android.support.v4.view.t.u(view, iArr[0] - iArr2[0]);
                    android.support.v4.view.t.t(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view, getChildCount() - 1);
        }

        public void remove(View view) {
            super.removeView(view);
            if (isEmpty()) {
                this.An.removeView(this);
            }
        }

        boolean isEmpty() {
            ArrayList<Drawable> arrayList;
            return getChildCount() == 0 && ((arrayList = this.Ap) == null || arrayList.size() == 0);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.An.getLocationOnScreen(iArr);
            this.Ao.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.Ao.getWidth(), this.Ao.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.Ap;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.Ap.get(i).draw(canvas);
            }
        }

        private void g(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.An.getLocationOnScreen(iArr2);
            this.Ao.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.An == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.An instanceof ViewGroup) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                g(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            invalidate(rect);
            return null;
        }
    }
}
