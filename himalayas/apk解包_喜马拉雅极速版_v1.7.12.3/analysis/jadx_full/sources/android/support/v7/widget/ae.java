package android.support.v7.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
class ae extends ListView {
    private boolean aiA;
    private boolean aiB;
    private boolean aiC;
    private android.support.v4.view.x aiD;
    private android.support.v4.widget.j aiE;
    private b aiF;
    private final Rect ais;
    private int ait;
    private int aiu;
    private int aiv;
    private int aiw;
    private int aix;
    private Field aiy;
    private a aiz;

    ae(Context context, boolean z) {
        super(context, null, android.support.v7.a.a.C0028a.dropDownListViewStyle);
        this.ais = new Rect();
        this.ait = 0;
        this.aiu = 0;
        this.aiv = 0;
        this.aiw = 0;
        this.aiB = z;
        setCacheColorHint(0);
        try {
            this.aiy = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.aiy.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.aiB && this.aiA) || super.isInTouchMode();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.aiB || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.aiB || super.isFocused();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.aiB || super.hasFocus();
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        this.aiz = drawable != null ? new a(drawable) : null;
        super.setSelector(this.aiz);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.ait = rect.left;
        this.aiu = rect.top;
        this.aiv = rect.right;
        this.aiw = rect.bottom;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.aiF != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        np();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        e(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.aix = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        b bVar = this.aiF;
        if (bVar != null) {
            bVar.cancel();
        }
        return super.onTouchEvent(motionEvent);
    }

    public int c(int i, int i2, int i3, int i4, int i5) {
        int iMakeMeasureSpec;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        getListPaddingLeft();
        getListPaddingRight();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i6 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int measuredHeight = i6;
        View view = null;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < count) {
            int itemViewType = adapter.getItemViewType(i7);
            if (itemViewType != i8) {
                view = null;
                i8 = itemViewType;
            }
            view = adapter.getView(i7, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            if (layoutParams.height > 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i, iMakeMeasureSpec);
            view.forceLayout();
            if (i7 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i4) {
                return (i5 < 0 || i7 <= i5 || i9 <= 0 || measuredHeight == i4) ? i4 : i9;
            }
            if (i5 >= 0 && i7 >= i5) {
                i9 = measuredHeight;
            }
            i7++;
        }
        return measuredHeight;
    }

    private void setSelectorEnabled(boolean z) {
        a aVar = this.aiz;
        if (aVar != null) {
            aVar.setEnabled(z);
        }
    }

    private static class a extends android.support.v7.d.a.a {
        private boolean Pk;

        a(Drawable drawable) {
            super(drawable);
            this.Pk = true;
        }

        void setEnabled(boolean z) {
            this.Pk = z;
        }

        @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.Pk) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.Pk) {
                super.draw(canvas);
            }
        }

        @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            if (this.Pk) {
                super.setHotspot(f, f2);
            }
        }

        @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            if (this.Pk) {
                super.setHotspotBounds(i, i2, i3, i4);
            }
        }

        @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            if (this.Pk) {
                return super.setVisible(z, z2);
            }
            return false;
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.aiF == null) {
            this.aiF = new b();
            this.aiF.ns();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                np();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.aiF = null;
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    public boolean f(MotionEvent motionEvent, int i) {
        boolean z;
        int iFindPointerIndex;
        int x;
        int y;
        int iPointToPosition;
        View childAt;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        switch (actionMasked) {
            case 1:
                z = false;
                iFindPointerIndex = motionEvent.findPointerIndex(i);
                if (iFindPointerIndex < 0) {
                    x = (int) motionEvent.getX(iFindPointerIndex);
                    y = (int) motionEvent.getY(iFindPointerIndex);
                    iPointToPosition = pointToPosition(x, y);
                    if (iPointToPosition == -1) {
                        childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                        a(childAt, iPointToPosition, x, y);
                        if (actionMasked == 1) {
                            B(childAt, iPointToPosition);
                        }
                        z2 = false;
                        z = true;
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                    z = false;
                }
                break;
            case 2:
                z = true;
                iFindPointerIndex = motionEvent.findPointerIndex(i);
                if (iFindPointerIndex < 0) {
                    x = (int) motionEvent.getX(iFindPointerIndex);
                    y = (int) motionEvent.getY(iFindPointerIndex);
                    iPointToPosition = pointToPosition(x, y);
                    if (iPointToPosition == -1) {
                        childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                        a(childAt, iPointToPosition, x, y);
                        if (actionMasked == 1) {
                            B(childAt, iPointToPosition);
                        }
                        z2 = false;
                        z = true;
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                    z = false;
                }
                break;
            case 3:
                z2 = false;
                z = false;
                break;
            default:
                z2 = false;
                z = true;
                break;
        }
        if (!z || z2) {
            nq();
        }
        if (z) {
            if (this.aiE == null) {
                this.aiE = new android.support.v4.widget.j(this);
            }
            this.aiE.aa(true);
            this.aiE.onTouch(this, motionEvent);
        } else {
            android.support.v4.widget.j jVar = this.aiE;
            if (jVar != null) {
                jVar.aa(false);
            }
        }
        return z;
    }

    private void B(View view, int i) {
        performItemClick(view, i, getItemIdAtPosition(i));
    }

    void setListSelectionHidden(boolean z) {
        this.aiA = z;
    }

    private void np() {
        Drawable selector = getSelector();
        if (selector != null && nr() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void e(Canvas canvas) {
        Drawable selector;
        if (this.ais.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.ais);
        selector.draw(canvas);
    }

    private void a(int i, View view, float f, float f2) {
        a(i, view);
        Drawable selector = getSelector();
        if (selector == null || i == -1) {
            return;
        }
        android.support.v4.a.a.a.a(selector, f, f2);
    }

    private void a(int i, View view) {
        Drawable selector = getSelector();
        boolean z = (selector == null || i == -1) ? false : true;
        if (z) {
            selector.setVisible(false, false);
        }
        b(i, view);
        if (z) {
            Rect rect = this.ais;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            android.support.v4.a.a.a.a(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void b(int i, View view) {
        Rect rect = this.ais;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.ait;
        rect.top -= this.aiu;
        rect.right += this.aiv;
        rect.bottom += this.aiw;
        try {
            boolean z = this.aiy.getBoolean(this);
            if (view.isEnabled() != z) {
                this.aiy.set(this, Boolean.valueOf(!z));
                if (i != -1) {
                    refreshDrawableState();
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    private void nq() {
        this.aiC = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.aix - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        android.support.v4.view.x xVar = this.aiD;
        if (xVar != null) {
            xVar.cancel();
            this.aiD = null;
        }
    }

    private void a(View view, int i, float f, float f2) {
        View childAt;
        this.aiC = true;
        if (Build.VERSION.SDK_INT >= 21) {
            drawableHotspotChanged(f, f2);
        }
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i2 = this.aix;
        if (i2 != -1 && (childAt = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.aix = i;
        float left = f - view.getLeft();
        float top = f2 - view.getTop();
        if (Build.VERSION.SDK_INT >= 21) {
            view.drawableHotspotChanged(left, top);
        }
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        a(i, view, f, f2);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean nr() {
        return this.aiC;
    }

    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ae.this.aiF = null;
            ae.this.drawableStateChanged();
        }

        public void cancel() {
            ae.this.aiF = null;
            ae.this.removeCallbacks(this);
        }

        public void ns() {
            ae.this.post(this);
        }
    }
}
