package com.ximalaya.ting.android.host.view.list.draglist;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Checkable;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.smtt.sdk.WebView;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class DragSortListView extends ListView {
    private int Tl;
    private DataSetObserver alb;
    private View cyM;
    private Point cyN;
    private Point cyO;
    private int cyP;
    private boolean cyQ;
    private float cyR;
    private float cyS;
    private int cyT;
    private int cyU;
    private int cyV;
    private boolean cyW;
    private int cyX;
    private int cyY;
    private int cyZ;
    private i czA;
    private MotionEvent czB;
    private int czC;
    private float czD;
    private float czE;
    private a czF;
    private boolean czG;
    private f czH;
    private boolean czI;
    private boolean czJ;
    private j czK;
    private l czL;
    private k czM;
    private g czN;
    private boolean czO;
    private float czP;
    private boolean czQ;
    private boolean czR;
    private b cza;
    private h czb;
    private m czc;
    private boolean czd;
    private int cze;
    private int czf;
    private int czg;
    private int czh;
    private View[] czi;
    private d czj;
    private float czk;
    private float czl;
    private int czm;
    private int czn;
    private float czo;
    private float czp;
    private float czq;
    private float czr;
    private float czs;
    private c czt;
    private int czu;
    private int czv;
    private int czw;
    private int czx;
    private boolean czy;
    private boolean czz;
    private int hZ;
    private int ia;
    private int ik;
    private int il;

    public interface b {
        void cf(int i, int i2);
    }

    public interface c {
        float a(float f, long j);
    }

    public interface e extends b, h, m {
    }

    public interface h {
        void ce(int i, int i2);
    }

    public interface i {
        void a(View view, Point point, Point point2);

        void ds(View view);

        View lM(int i);
    }

    public interface m {
        void remove(int i);
    }

    public DragSortListView(Context context, AttributeSet attributeSet) {
        int i2;
        super(context, attributeSet);
        this.cyN = new Point();
        this.cyO = new Point();
        this.cyQ = false;
        this.cyR = 1.0f;
        this.cyS = 1.0f;
        this.cyW = false;
        this.czd = true;
        this.Tl = 0;
        this.cze = 1;
        this.czh = 0;
        this.czi = new View[1];
        this.czk = 0.33333334f;
        this.czl = 0.33333334f;
        this.czs = 0.5f;
        this.czt = new c() { // from class: com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.1
            @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.c
            public float a(float f2, long j2) {
                return DragSortListView.this.czs * f2;
            }
        };
        this.czx = 0;
        this.czy = false;
        this.czz = false;
        this.czA = null;
        this.czC = 0;
        this.czD = 0.25f;
        this.czE = 0.0f;
        this.czG = false;
        this.czI = false;
        this.czJ = false;
        this.czK = new j(3);
        this.czP = 0.0f;
        this.czQ = false;
        this.czR = false;
        int i3 = 150;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.host.a.j.DragSortListView, 0, 0);
            this.cze = Math.max(1, typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ximalaya.ting.android.host.a.j.DragSortListView_collapsed_height, 1));
            this.czG = typedArrayObtainStyledAttributes.getBoolean(com.ximalaya.ting.android.host.a.j.DragSortListView_track_drag_sort, false);
            if (this.czG) {
                this.czH = new f();
            }
            this.cyR = typedArrayObtainStyledAttributes.getFloat(com.ximalaya.ting.android.host.a.j.DragSortListView_float_alpha, this.cyR);
            this.cyS = this.cyR;
            this.czd = typedArrayObtainStyledAttributes.getBoolean(com.ximalaya.ting.android.host.a.j.DragSortListView_drag_enabled, this.czd);
            this.czD = Math.max(0.0f, Math.min(1.0f, 1.0f - typedArrayObtainStyledAttributes.getFloat(com.ximalaya.ting.android.host.a.j.DragSortListView_slide_shuffle_speed, 0.75f)));
            this.cyW = this.czD > 0.0f;
            setDragScrollStart(typedArrayObtainStyledAttributes.getFloat(com.ximalaya.ting.android.host.a.j.DragSortListView_drag_scroll_start, this.czk));
            this.czs = typedArrayObtainStyledAttributes.getFloat(com.ximalaya.ting.android.host.a.j.DragSortListView_max_drag_scroll_speed, this.czs);
            int i4 = typedArrayObtainStyledAttributes.getInt(com.ximalaya.ting.android.host.a.j.DragSortListView_remove_animation_duration, 150);
            i2 = typedArrayObtainStyledAttributes.getInt(com.ximalaya.ting.android.host.a.j.DragSortListView_drop_animation_duration, 150);
            if (typedArrayObtainStyledAttributes.getBoolean(com.ximalaya.ting.android.host.a.j.DragSortListView_use_default_controller, true)) {
                boolean z = typedArrayObtainStyledAttributes.getBoolean(com.ximalaya.ting.android.host.a.j.DragSortListView_remove_enabled, false);
                int i5 = typedArrayObtainStyledAttributes.getInt(com.ximalaya.ting.android.host.a.j.DragSortListView_remove_mode, 1);
                boolean z2 = typedArrayObtainStyledAttributes.getBoolean(com.ximalaya.ting.android.host.a.j.DragSortListView_sort_enabled, true);
                int i6 = typedArrayObtainStyledAttributes.getInt(com.ximalaya.ting.android.host.a.j.DragSortListView_drag_start_mode, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.ximalaya.ting.android.host.a.j.DragSortListView_drag_handle_id, 0);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(com.ximalaya.ting.android.host.a.j.DragSortListView_fling_handle_id, 0);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(com.ximalaya.ting.android.host.a.j.DragSortListView_click_remove_id, 0);
                int color = typedArrayObtainStyledAttributes.getColor(com.ximalaya.ting.android.host.a.j.DragSortListView_float_background_color, WebView.NIGHT_MODE_COLOR);
                com.ximalaya.ting.android.host.view.list.draglist.a aVar = new com.ximalaya.ting.android.host.view.list.draglist.a(this, resourceId, i6, i5, resourceId3, resourceId2);
                aVar.eF(z);
                aVar.eE(z2);
                aVar.setBackgroundColor(color);
                this.czA = aVar;
                setOnTouchListener(aVar);
            }
            typedArrayObtainStyledAttributes.recycle();
            i3 = i4;
        } else {
            i2 = 150;
        }
        this.czj = new d();
        if (i3 > 0) {
            this.czL = new l(0.5f, i3);
        }
        if (i2 > 0) {
            this.czN = new g(0.5f, i2);
        }
        this.czB = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        this.alb = new DataSetObserver() { // from class: com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.2
            private void cancel() {
                if (DragSortListView.this.Tl == 4) {
                    DragSortListView.this.ahO();
                }
            }

            @Override // android.database.DataSetObserver
            public void onChanged() {
                cancel();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                cancel();
            }
        };
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
    }

    public void setFloatAlpha(float f2) {
        this.cyS = f2;
    }

    public float getFloatAlpha() {
        return this.cyS;
    }

    public void setMaxScrollSpeed(float f2) {
        this.czs = f2;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        if (listAdapter != null) {
            this.czF = new a(listAdapter);
            listAdapter.registerDataSetObserver(this.alb);
            if (listAdapter instanceof h) {
                setDropListener((h) listAdapter);
            }
            if (listAdapter instanceof b) {
                setDragListener((b) listAdapter);
            }
            if (listAdapter instanceof m) {
                setRemoveListener((m) listAdapter);
            }
        } else {
            this.czF = null;
        }
        super.setAdapter((ListAdapter) this.czF);
    }

    public ListAdapter getInputAdapter() {
        a aVar = this.czF;
        if (aVar == null) {
            return null;
        }
        return aVar.getAdapter();
    }

    private class a extends BaseAdapter {
        private ListAdapter EZ;

        public a(ListAdapter listAdapter) {
            this.EZ = listAdapter;
            this.EZ.registerDataSetObserver(new DataSetObserver() { // from class: com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.a.1
                @Override // android.database.DataSetObserver
                public void onChanged() {
                    if (Looper.myLooper() != Looper.getMainLooper()) {
                        com.ximalaya.ting.android.xmutil.d.e("ERROR", "不能在线程中调用notifyDataSetChanged方法" + getClass().getName());
                        return;
                    }
                    a.this.notifyDataSetChanged();
                }

                @Override // android.database.DataSetObserver
                public void onInvalidated() {
                    if (Looper.myLooper() != Looper.getMainLooper()) {
                        com.ximalaya.ting.android.xmutil.d.e("ERROR", "不能在线程中调用notifyDataSetInvalidated方法" + getClass().getName());
                        return;
                    }
                    a.this.notifyDataSetInvalidated();
                }
            });
        }

        public ListAdapter getAdapter() {
            return this.EZ;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return this.EZ.getItemId(i);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.EZ.getItem(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.EZ.getCount();
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return this.EZ.areAllItemsEnabled();
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            try {
                return this.EZ.isEnabled(i);
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return this.EZ.getItemViewType(i);
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return this.EZ.getViewTypeCount();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return this.EZ.hasStableIds();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean isEmpty() {
            return this.EZ.isEmpty();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            DragSortItemView dragSortItemView;
            DragSortItemView dragSortItemView2;
            if (view != null) {
                dragSortItemView2 = (DragSortItemView) view;
                View childAt = dragSortItemView2.getChildAt(0);
                View view2 = this.EZ.getView(i, childAt, DragSortListView.this);
                if (view2 != childAt) {
                    if (childAt != null) {
                        dragSortItemView2.removeViewAt(0);
                    }
                    dragSortItemView2.addView(view2);
                }
            } else {
                View view3 = this.EZ.getView(i, null, DragSortListView.this);
                if (view3 instanceof Checkable) {
                    dragSortItemView = new DragSortItemViewCheckable(DragSortListView.this.getContext());
                } else {
                    dragSortItemView = new DragSortItemView(DragSortListView.this.getContext());
                }
                dragSortItemView.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
                dragSortItemView.addView(view3);
                dragSortItemView2 = dragSortItemView;
            }
            DragSortListView dragSortListView = DragSortListView.this;
            dragSortListView.a(i + dragSortListView.getHeaderViewsCount(), (View) dragSortItemView2, true);
            return dragSortItemView2;
        }
    }

    private void a(int i2, Canvas canvas) {
        ViewGroup viewGroup;
        int i3;
        int top;
        Drawable divider = getDivider();
        int dividerHeight = getDividerHeight();
        if (divider == null || dividerHeight == 0 || (viewGroup = (ViewGroup) getChildAt(i2 - getFirstVisiblePosition())) == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int height = viewGroup.getChildAt(0).getHeight();
        if (i2 > this.cyX) {
            top = viewGroup.getTop() + height;
            i3 = dividerHeight + top;
        } else {
            int bottom = viewGroup.getBottom() - height;
            int i4 = bottom - dividerHeight;
            i3 = bottom;
            top = i4;
        }
        canvas.save();
        canvas.clipRect(paddingLeft, top, width, i3);
        divider.setBounds(paddingLeft, top, width, i3);
        divider.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        float f2;
        super.dispatchDraw(canvas);
        if (this.Tl != 0) {
            int i2 = this.cyU;
            if (i2 != this.cyX) {
                a(i2, canvas);
            }
            int i3 = this.cyV;
            if (i3 != this.cyU && i3 != this.cyX) {
                a(i3, canvas);
            }
        }
        View view = this.cyM;
        if (view != null) {
            int width = view.getWidth();
            int height = this.cyM.getHeight();
            int i4 = this.cyN.x;
            int width2 = getWidth();
            if (i4 < 0) {
                i4 = -i4;
            }
            if (i4 < width2) {
                float f3 = (width2 - i4) / width2;
                f2 = f3 * f3;
            } else {
                f2 = 0.0f;
            }
            int i5 = (int) (this.cyS * 255.0f * f2);
            canvas.save();
            canvas.translate(this.cyN.x, this.cyN.y);
            canvas.clipRect(0, 0, width, height);
            canvas.saveLayerAlpha(0.0f, 0.0f, width, height, i5, 31);
            this.cyM.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int lI(int i2) {
        View childAt = getChildAt(i2 - getFirstVisiblePosition());
        if (childAt != null) {
            return childAt.getHeight();
        }
        return ci(i2, lK(i2));
    }

    private class j {
        private SparseIntArray cAl;
        private ArrayList<Integer> cAm;
        private int cAn;

        public j(int i) {
            this.cAl = new SparseIntArray(i);
            this.cAm = new ArrayList<>(i);
            this.cAn = i;
        }

        public void add(int i, int i2) {
            int i3 = this.cAl.get(i, -1);
            if (i3 != i2) {
                if (i3 == -1) {
                    if (this.cAl.size() == this.cAn) {
                        this.cAl.delete(this.cAm.remove(0).intValue());
                    }
                } else {
                    this.cAm.remove(Integer.valueOf(i));
                }
                this.cAl.put(i, i2);
                this.cAm.add(Integer.valueOf(i));
            }
        }

        public int get(int i) {
            return this.cAl.get(i, -1);
        }

        public void clear() {
            this.cAl.clear();
            this.cAm.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int cg(int i2, int i3) {
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        if (i2 <= headerViewsCount || i2 >= getCount() - footerViewsCount) {
            return i3;
        }
        int dividerHeight = getDividerHeight();
        int i4 = this.czf - this.cze;
        int iLK = lK(i2);
        int iLI = lI(i2);
        int i5 = this.cyV;
        int i6 = this.cyX;
        if (i5 <= i6) {
            if (i2 == i5 && this.cyU != i5) {
                i3 = i2 == i6 ? (i3 + iLI) - this.czf : (i3 + (iLI - iLK)) - i4;
            } else if (i2 > this.cyV && i2 <= this.cyX) {
                i3 -= i4;
            }
        } else if (i2 <= i6 || i2 > this.cyU) {
            int i7 = this.cyV;
            if (i2 == i7 && this.cyU != i7) {
                i3 += iLI - iLK;
            }
        } else {
            i3 += i4;
        }
        if (i2 <= this.cyX) {
            return i3 + (((this.czf - dividerHeight) - lK(i2 - 1)) / 2);
        }
        return i3 + (((iLK - dividerHeight) - this.czf) / 2);
    }

    private boolean ahN() {
        int i2;
        int firstVisiblePosition = getFirstVisiblePosition();
        int count = this.cyU;
        View childAt = getChildAt(count - firstVisiblePosition);
        if (childAt == null) {
            count = (getChildCount() / 2) + firstVisiblePosition;
            childAt = getChildAt(count - firstVisiblePosition);
        }
        int top = childAt.getTop();
        int height = childAt.getHeight();
        int iCg = cg(count, top);
        int dividerHeight = getDividerHeight();
        if (this.cyP >= iCg) {
            int count2 = getCount();
            while (true) {
                if (count >= count2) {
                    i2 = iCg;
                    break;
                }
                if (count == count2 - 1) {
                    i2 = top + dividerHeight + height;
                    break;
                }
                top += height + dividerHeight;
                int i3 = count + 1;
                int iLI = lI(i3);
                int iCg2 = cg(i3, top);
                if (this.cyP < iCg2) {
                    i2 = iCg2;
                    break;
                }
                count = i3;
                height = iLI;
                iCg = iCg2;
            }
        } else {
            while (true) {
                if (count < 0) {
                    i2 = iCg;
                    break;
                }
                count--;
                int iLI2 = lI(count);
                if (count == 0) {
                    i2 = (top - dividerHeight) - iLI2;
                    break;
                }
                top -= iLI2 + dividerHeight;
                int iCg3 = cg(count, top);
                if (this.cyP >= iCg3) {
                    i2 = iCg3;
                    break;
                }
                iCg = iCg3;
            }
        }
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        int i4 = this.cyU;
        int i5 = this.cyV;
        float f2 = this.czE;
        if (this.cyW) {
            int iAbs = Math.abs(i2 - iCg);
            if (this.cyP < i2) {
                int i6 = iCg;
                iCg = i2;
                i2 = i6;
            }
            int i7 = (int) (this.czD * 0.5f * iAbs);
            float f3 = i7;
            int i8 = i2 + i7;
            int i9 = iCg - i7;
            int i10 = this.cyP;
            if (i10 < i8) {
                this.cyU = count - 1;
                this.cyV = count;
                this.czE = ((i8 - i10) * 0.5f) / f3;
            } else if (i10 < i9) {
                this.cyU = count;
                this.cyV = count;
            } else {
                this.cyU = count;
                this.cyV = count + 1;
                this.czE = (((iCg - i10) / f3) + 1.0f) * 0.5f;
            }
        } else {
            this.cyU = count;
            this.cyV = count;
        }
        if (this.cyU < headerViewsCount) {
            this.cyU = headerViewsCount;
            this.cyV = headerViewsCount;
            count = headerViewsCount;
        } else if (this.cyV >= getCount() - footerViewsCount) {
            count = (getCount() - footerViewsCount) - 1;
            this.cyU = count;
            this.cyV = count;
        }
        boolean z = (this.cyU == i4 && this.cyV == i5 && this.czE == f2) ? false : true;
        int i11 = this.cyT;
        if (count == i11) {
            return z;
        }
        b bVar = this.cza;
        if (bVar != null) {
            bVar.cf(i11 - headerViewsCount, count - headerViewsCount);
        }
        this.cyT = count;
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.czG) {
            this.czH.aid();
        }
    }

    private class n implements Runnable {
        private float cAA;
        private float cAB;
        private float cAx;
        private float cAy;
        private float cAz;
        private float mAlpha;
        protected long mStartTime;
        private boolean wT;

        public void D(float f, float f2) {
        }

        public void onStart() {
        }

        public void onStop() {
        }

        public n(float f, int i) {
            this.mAlpha = f;
            this.cAx = i;
            float f2 = this.mAlpha;
            float f3 = 1.0f / ((f2 * 2.0f) * (1.0f - f2));
            this.cAB = f3;
            this.cAy = f3;
            this.cAz = f2 / ((f2 - 1.0f) * 2.0f);
            this.cAA = 1.0f / (1.0f - f2);
        }

        public float ai(float f) {
            float f2 = this.mAlpha;
            if (f < f2) {
                return this.cAy * f * f;
            }
            if (f < 1.0f - f2) {
                return this.cAz + (this.cAA * f);
            }
            float f3 = f - 1.0f;
            return 1.0f - ((this.cAB * f3) * f3);
        }

        public void start() {
            this.mStartTime = SystemClock.uptimeMillis();
            this.wT = false;
            onStart();
            DragSortListView.this.post(this);
        }

        public void cancel() {
            this.wT = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.wT) {
                return;
            }
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.mStartTime) / this.cAx;
            if (fUptimeMillis >= 1.0f) {
                D(1.0f, 1.0f);
                onStop();
            } else {
                D(fUptimeMillis, ai(fUptimeMillis));
                DragSortListView.this.post(this);
            }
        }
    }

    private class k extends n {
        private float cAo;
        private float cAp;
        final /* synthetic */ DragSortListView czS;

        @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.n
        public void onStart() {
            this.cAo = this.czS.cyZ;
            this.cAp = this.czS.czg;
        }

        @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.n
        public void D(float f, float f2) {
            if (this.czS.Tl != 4) {
                cancel();
                return;
            }
            this.czS.cyZ = (int) ((this.cAp * f2) + ((1.0f - f2) * this.cAo));
            this.czS.cyN.y = this.czS.ia - this.czS.cyZ;
            this.czS.eH(true);
        }
    }

    private class g extends n {
        private int cAh;
        private int cAi;
        private float cAj;
        private float cAk;

        public g(float f, int i) {
            super(f, i);
        }

        @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.n
        public void onStart() {
            this.cAh = DragSortListView.this.cyT;
            this.cAi = DragSortListView.this.cyX;
            DragSortListView.this.Tl = 2;
            this.cAj = DragSortListView.this.cyN.y - aif();
            this.cAk = DragSortListView.this.cyN.x - DragSortListView.this.getPaddingLeft();
        }

        private int aif() {
            int firstVisiblePosition = DragSortListView.this.getFirstVisiblePosition();
            int dividerHeight = (DragSortListView.this.cze + DragSortListView.this.getDividerHeight()) / 2;
            View childAt = DragSortListView.this.getChildAt(this.cAh - firstVisiblePosition);
            if (childAt != null) {
                int i = this.cAh;
                int i2 = this.cAi;
                if (i == i2) {
                    return childAt.getTop();
                }
                if (i >= i2) {
                    return (childAt.getBottom() + dividerHeight) - DragSortListView.this.czf;
                }
                return childAt.getTop() - dividerHeight;
            }
            cancel();
            return -1;
        }

        @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.n
        public void D(float f, float f2) {
            int iAif = aif();
            int paddingLeft = DragSortListView.this.getPaddingLeft();
            float f3 = DragSortListView.this.cyN.y - iAif;
            float f4 = DragSortListView.this.cyN.x - paddingLeft;
            float f5 = 1.0f - f2;
            if (f5 < Math.abs(f3 / this.cAj) || f5 < Math.abs(f4 / this.cAk)) {
                DragSortListView.this.cyN.y = iAif + ((int) (this.cAj * f5));
                DragSortListView.this.cyN.x = DragSortListView.this.getPaddingLeft() + ((int) (this.cAk * f5));
                DragSortListView.this.eH(true);
            }
        }

        @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.n
        public void onStop() {
            DragSortListView.this.ahQ();
        }
    }

    private class l extends n {
        private int cAi;
        private float cAq;
        private float cAr;
        private float cAs;
        private int cAt;
        private int cAu;
        private int cAv;
        private int cAw;

        public l(float f, int i) {
            super(f, i);
            this.cAt = -1;
            this.cAu = -1;
        }

        @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.n
        public void onStart() {
            this.cAt = -1;
            this.cAu = -1;
            this.cAv = DragSortListView.this.cyU;
            this.cAw = DragSortListView.this.cyV;
            this.cAi = DragSortListView.this.cyX;
            DragSortListView.this.Tl = 1;
            this.cAq = DragSortListView.this.cyN.x;
            if (!DragSortListView.this.czO) {
                DragSortListView.this.ahZ();
                return;
            }
            float width = DragSortListView.this.getWidth() * 2.0f;
            if (DragSortListView.this.czP == 0.0f) {
                DragSortListView.this.czP = (this.cAq >= 0.0f ? 1 : -1) * width;
                return;
            }
            float f = width * 2.0f;
            if (DragSortListView.this.czP < 0.0f) {
                float f2 = -f;
                if (DragSortListView.this.czP > f2) {
                    DragSortListView.this.czP = f2;
                    return;
                }
            }
            if (DragSortListView.this.czP <= 0.0f || DragSortListView.this.czP >= f) {
                return;
            }
            DragSortListView.this.czP = f;
        }

        @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.n
        public void D(float f, float f2) {
            View childAt;
            float f3 = 1.0f - f2;
            int firstVisiblePosition = DragSortListView.this.getFirstVisiblePosition();
            View childAt2 = DragSortListView.this.getChildAt(this.cAv - firstVisiblePosition);
            if (DragSortListView.this.czO) {
                float fUptimeMillis = (SystemClock.uptimeMillis() - this.mStartTime) / 1000.0f;
                if (fUptimeMillis == 0.0f) {
                    return;
                }
                float f4 = DragSortListView.this.czP * fUptimeMillis;
                int width = DragSortListView.this.getWidth();
                DragSortListView dragSortListView = DragSortListView.this;
                float f5 = dragSortListView.czP;
                float f6 = (DragSortListView.this.czP > 0.0f ? 1 : -1) * fUptimeMillis;
                float f7 = width;
                dragSortListView.czP = f5 + (f6 * f7);
                this.cAq += f4;
                Point point = DragSortListView.this.cyN;
                float f8 = this.cAq;
                point.x = (int) f8;
                if (f8 < f7 && f8 > (-width)) {
                    this.mStartTime = SystemClock.uptimeMillis();
                    DragSortListView.this.eH(true);
                    return;
                }
            }
            if (childAt2 != null) {
                if (this.cAt == -1) {
                    this.cAt = DragSortListView.this.b(this.cAv, childAt2, false);
                    this.cAr = childAt2.getHeight() - this.cAt;
                }
                int iMax = Math.max((int) (this.cAr * f3), 1);
                ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                layoutParams.height = this.cAt + iMax;
                childAt2.setLayoutParams(layoutParams);
            }
            int i = this.cAw;
            if (i == this.cAv || (childAt = DragSortListView.this.getChildAt(i - firstVisiblePosition)) == null) {
                return;
            }
            if (this.cAu == -1) {
                this.cAu = DragSortListView.this.b(this.cAw, childAt, false);
                this.cAs = childAt.getHeight() - this.cAu;
            }
            int iMax2 = Math.max((int) (f3 * this.cAs), 1);
            ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
            layoutParams2.height = this.cAu + iMax2;
            childAt.setLayoutParams(layoutParams2);
        }

        @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.n
        public void onStop() {
            DragSortListView.this.ahR();
        }
    }

    public void removeItem(int i2) {
        this.czO = false;
        g(i2, 0.0f);
    }

    public void g(int i2, float f2) {
        int i3 = this.Tl;
        if (i3 == 0 || i3 == 4) {
            if (this.Tl == 0) {
                this.cyX = getHeaderViewsCount() + i2;
                int i4 = this.cyX;
                this.cyU = i4;
                this.cyV = i4;
                this.cyT = i4;
                View childAt = getChildAt(i4 - getFirstVisiblePosition());
                if (childAt != null) {
                    childAt.setVisibility(4);
                }
            }
            this.Tl = 1;
            this.czP = f2;
            if (this.czz) {
                switch (this.czC) {
                    case 1:
                        super.onTouchEvent(this.czB);
                        break;
                    case 2:
                        super.onInterceptTouchEvent(this.czB);
                        break;
                }
            }
            l lVar = this.czL;
            if (lVar != null) {
                lVar.start();
            } else {
                lJ(i2);
            }
        }
    }

    public void ahO() {
        if (this.Tl == 4) {
            this.czj.eI(true);
            ahZ();
            ahP();
            ahW();
            if (this.czz) {
                this.Tl = 3;
            } else {
                this.Tl = 0;
            }
        }
    }

    private void ahP() {
        this.cyX = -1;
        this.cyU = -1;
        this.cyV = -1;
        this.cyT = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ahQ() {
        int i2;
        this.Tl = 2;
        if (this.czb != null && (i2 = this.cyT) >= 0 && i2 < getCount()) {
            int headerViewsCount = getHeaderViewsCount();
            this.czb.ce(this.cyX - headerViewsCount, this.cyT - headerViewsCount);
        }
        ahZ();
        ahS();
        ahP();
        ahW();
        if (this.czz) {
            this.Tl = 3;
        } else {
            this.Tl = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ahR() {
        lJ(this.cyX - getHeaderViewsCount());
    }

    private void lJ(int i2) {
        this.Tl = 1;
        m mVar = this.czc;
        if (mVar != null) {
            mVar.remove(i2);
        }
        ahZ();
        ahS();
        ahP();
        if (this.czz) {
            this.Tl = 3;
        } else {
            this.Tl = 0;
        }
    }

    private void ahS() {
        int firstVisiblePosition = getFirstVisiblePosition();
        if (this.cyX < firstVisiblePosition) {
            View childAt = getChildAt(0);
            setSelectionFromTop(firstVisiblePosition - 1, (childAt != null ? childAt.getTop() : 0) - getPaddingTop());
        }
    }

    public boolean eG(boolean z) {
        this.czO = false;
        return b(z, 0.0f);
    }

    public boolean a(boolean z, float f2) {
        this.czO = true;
        return b(z, f2);
    }

    public boolean b(boolean z, float f2) {
        if (this.cyM == null) {
            return false;
        }
        this.czj.eI(true);
        if (z) {
            g(this.cyX - getHeaderViewsCount(), f2);
        } else {
            g gVar = this.czN;
            if (gVar != null) {
                gVar.start();
            } else {
                ahQ();
            }
        }
        if (this.czG) {
            this.czH.aie();
        }
        return true;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.czJ) {
            this.czJ = false;
            return false;
        }
        if (!this.czd) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z2 = this.czy;
        this.czy = false;
        if (!z2) {
            x(motionEvent);
        }
        int i2 = this.Tl;
        if (i2 == 4) {
            y(motionEvent);
            return true;
        }
        if (i2 == 0 && super.onTouchEvent(motionEvent)) {
            z = true;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 1 || action == 3) {
            ahT();
            return z;
        }
        if (!z) {
            return z;
        }
        this.czC = 1;
        return z;
    }

    private void ahT() {
        this.czC = 0;
        this.czz = false;
        if (this.Tl == 3) {
            this.Tl = 0;
        }
        this.cyS = this.cyR;
        this.czQ = false;
        this.czK.clear();
    }

    private void x(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            this.czu = this.hZ;
            this.czv = this.ia;
        }
        this.hZ = (int) motionEvent.getX();
        this.ia = (int) motionEvent.getY();
        if (action == 0) {
            this.czu = this.hZ;
            this.czv = this.ia;
        }
        this.ik = ((int) motionEvent.getRawX()) - this.hZ;
        this.il = ((int) motionEvent.getRawY()) - this.ia;
    }

    public boolean ahU() {
        return this.czQ;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.czd) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        x(motionEvent);
        this.czy = true;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (this.Tl != 0) {
                this.czJ = true;
                return true;
            }
            this.czz = true;
        }
        if (this.cyM != null) {
            z = true;
        } else {
            if (super.onInterceptTouchEvent(motionEvent)) {
                this.czQ = true;
                z = true;
            } else {
                z = false;
            }
            if (action == 1 || action == 3) {
                ahT();
            } else if (z) {
                this.czC = 1;
            } else {
                this.czC = 2;
            }
        }
        if (action == 1 || action == 3) {
            this.czz = false;
        }
        return z;
    }

    public void setDragScrollStart(float f2) {
        setDragScrollStarts(f2, f2);
    }

    public void setDragScrollStarts(float f2, float f3) {
        if (f3 > 0.5f) {
            this.czl = 0.5f;
        } else {
            this.czl = f3;
        }
        if (f2 > 0.5f) {
            this.czk = 0.5f;
        } else {
            this.czk = f2;
        }
        if (getHeight() != 0) {
            ahV();
        }
    }

    private void ch(int i2, int i3) {
        Point point = this.cyN;
        point.x = i2 - this.cyY;
        point.y = i3 - this.cyZ;
        eH(true);
        int iMin = Math.min(i3, this.cyP + this.czg);
        int iMax = Math.max(i3, this.cyP - this.czg);
        int iAic = this.czj.aic();
        if (iMin > this.czv && iMin > this.czn && iAic != 1) {
            if (iAic != -1) {
                this.czj.eI(true);
            }
            this.czj.lL(1);
        } else if (iMax < this.czv && iMax < this.czm && iAic != 0) {
            if (iAic != -1) {
                this.czj.eI(true);
            }
            this.czj.lL(0);
        } else {
            if (iMax < this.czm || iMin > this.czn || !this.czj.aib()) {
                return;
            }
            this.czj.eI(true);
        }
    }

    private void ahV() {
        int paddingTop = getPaddingTop();
        int height = (getHeight() - paddingTop) - getPaddingBottom();
        float f2 = height;
        float f3 = paddingTop;
        this.czp = (this.czk * f2) + f3;
        this.czo = ((1.0f - this.czl) * f2) + f3;
        float f4 = this.czp;
        this.czm = (int) f4;
        float f5 = this.czo;
        this.czn = (int) f5;
        this.czq = f4 - f3;
        this.czr = (paddingTop + height) - f5;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        ahV();
    }

    private void ahW() {
        int firstVisiblePosition = getFirstVisiblePosition();
        int lastVisiblePosition = getLastVisiblePosition();
        int iMin = Math.min(lastVisiblePosition - firstVisiblePosition, ((getCount() - 1) - getFooterViewsCount()) - firstVisiblePosition);
        for (int iMax = Math.max(0, getHeaderViewsCount() - firstVisiblePosition); iMax <= iMin; iMax++) {
            View childAt = getChildAt(iMax);
            if (childAt != null) {
                a(firstVisiblePosition + iMax, childAt, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iC = (i2 == this.cyX || i2 == this.cyU || i2 == this.cyV) ? c(i2, view, z) : -2;
        if (iC != layoutParams.height) {
            layoutParams.height = iC;
            view.setLayoutParams(layoutParams);
        }
        if (i2 == this.cyU || i2 == this.cyV) {
            int i3 = this.cyX;
            if (i2 < i3) {
                ((DragSortItemView) view).setGravity(80);
            } else if (i2 > i3) {
                ((DragSortItemView) view).setGravity(48);
            }
        }
        int visibility = view.getVisibility();
        int i4 = 0;
        if (i2 == this.cyX && this.cyM != null) {
            i4 = 4;
        }
        if (i4 != visibility) {
            view.setVisibility(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int lK(int i2) {
        View view;
        if (i2 == this.cyX) {
            return 0;
        }
        View childAt = getChildAt(i2 - getFirstVisiblePosition());
        if (childAt != null) {
            return b(i2, childAt, false);
        }
        int i3 = this.czK.get(i2);
        if (i3 != -1) {
            return i3;
        }
        ListAdapter adapter = getAdapter();
        int itemViewType = adapter.getItemViewType(i2);
        int viewTypeCount = adapter.getViewTypeCount();
        if (viewTypeCount != this.czi.length) {
            this.czi = new View[viewTypeCount];
        }
        if (itemViewType >= 0) {
            View[] viewArr = this.czi;
            if (viewArr[itemViewType] == null) {
                view = adapter.getView(i2, null, this);
                this.czi[itemViewType] = view;
            } else {
                view = adapter.getView(i2, viewArr[itemViewType], this);
            }
        } else {
            view = adapter.getView(i2, null, this);
        }
        int iB = b(i2, view, true);
        this.czK.add(i2, iB);
        return iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(int i2, View view, boolean z) {
        if (i2 == this.cyX) {
            return 0;
        }
        if (i2 >= getHeaderViewsCount() && i2 < getCount() - getFooterViewsCount()) {
            view = ((ViewGroup) view).getChildAt(0);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.height > 0) {
            return layoutParams.height;
        }
        int height = view.getHeight();
        if (height != 0 && !z) {
            return height;
        }
        dr(view);
        return view.getMeasuredHeight();
    }

    private int c(int i2, View view, boolean z) {
        return ci(i2, b(i2, view, z));
    }

    private int ci(int i2, int i3) {
        getDividerHeight();
        boolean z = this.cyW && this.cyU != this.cyV;
        int i4 = this.czf;
        int i5 = this.cze;
        int i6 = i4 - i5;
        int i7 = (int) (this.czE * i6);
        int i8 = this.cyX;
        if (i2 == i8) {
            if (i8 == this.cyU) {
                return z ? i7 + i5 : i4;
            }
            return i8 == this.cyV ? i4 - i7 : i5;
        }
        if (i2 == this.cyU) {
            return z ? i3 + i7 : i3 + i6;
        }
        return i2 == this.cyV ? (i3 + i6) - i7 : i3;
    }

    @Override // android.widget.AbsListView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.czI) {
            return;
        }
        super.requestLayout();
    }

    private int a(int i2, View view, int i3, int i4) {
        int i5;
        int i6;
        int iLK = lK(i2);
        int height = view.getHeight();
        int iCi = ci(i2, iLK);
        if (i2 != this.cyX) {
            i5 = height - iLK;
            i6 = iCi - iLK;
        } else {
            i5 = height;
            i6 = iCi;
        }
        int i7 = this.czf;
        int i8 = this.cyX;
        if (i8 != this.cyU && i8 != this.cyV) {
            i7 -= this.cze;
        }
        if (i2 <= i3) {
            if (i2 > this.cyU) {
                return 0 + (i7 - i6);
            }
            return 0;
        }
        if (i2 == i4) {
            if (i2 <= this.cyU) {
                return 0 + (i5 - i7);
            }
            return i2 == this.cyV ? 0 + (height - iCi) : 0 + i5;
        }
        if (i2 <= this.cyU) {
            return 0 - i7;
        }
        if (i2 == this.cyV) {
            return 0 - i6;
        }
        return 0;
    }

    private void dr(View view) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new AbsListView.LayoutParams(-1, -2);
            view.setLayoutParams(layoutParams);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.czh, getListPaddingLeft() + getListPaddingRight(), layoutParams.width);
        if (layoutParams.height > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, iMakeMeasureSpec);
    }

    private void ahX() {
        View view = this.cyM;
        if (view != null) {
            dr(view);
            this.czf = this.cyM.getMeasuredHeight();
            this.czg = this.czf / 2;
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        View view = this.cyM;
        if (view != null) {
            if (view.isLayoutRequested()) {
                ahX();
            }
            this.cyQ = true;
        }
        this.czh = i2;
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    protected void layoutChildren() {
        super.layoutChildren();
        View view = this.cyM;
        if (view != null) {
            if (view.isLayoutRequested() && !this.cyQ) {
                ahX();
            }
            View view2 = this.cyM;
            view2.layout(0, 0, view2.getMeasuredWidth(), this.cyM.getMeasuredHeight());
            this.cyQ = false;
        }
    }

    protected boolean y(MotionEvent motionEvent) {
        motionEvent.getAction();
        switch (motionEvent.getAction() & 255) {
            case 1:
                if (this.Tl == 4) {
                    eG(false);
                }
                ahT();
                break;
            case 2:
                ch((int) motionEvent.getX(), (int) motionEvent.getY());
                break;
            case 3:
                if (this.Tl == 4) {
                    ahO();
                }
                ahT();
                break;
        }
        return true;
    }

    public boolean t(int i2, int i3, int i4, int i5) {
        i iVar;
        View viewLM;
        if (!this.czz || (iVar = this.czA) == null || (viewLM = iVar.lM(i2)) == null) {
            return false;
        }
        return a(i2, viewLM, i3, i4, i5);
    }

    public boolean a(int i2, View view, int i3, int i4, int i5) {
        if (this.Tl != 0 || !this.czz || this.cyM != null || view == null || !this.czd) {
            return false;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        int headerViewsCount = i2 + getHeaderViewsCount();
        this.cyU = headerViewsCount;
        this.cyV = headerViewsCount;
        this.cyX = headerViewsCount;
        this.cyT = headerViewsCount;
        this.Tl = 4;
        this.czx = 0;
        this.czx = i3 | this.czx;
        this.cyM = view;
        ahX();
        this.cyY = i4;
        this.cyZ = i5;
        int i6 = this.ia;
        this.czw = i6;
        Point point = this.cyN;
        point.x = this.hZ - this.cyY;
        point.y = i6 - this.cyZ;
        View childAt = getChildAt(this.cyX - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setVisibility(4);
        }
        if (this.czG) {
            this.czH.startTracking();
        }
        switch (this.czC) {
            case 1:
                super.onTouchEvent(this.czB);
                break;
            case 2:
                super.onInterceptTouchEvent(this.czB);
                break;
        }
        requestLayout();
        k kVar = this.czM;
        if (kVar != null) {
            kVar.start();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eH(boolean z) {
        int firstVisiblePosition = getFirstVisiblePosition() + (getChildCount() / 2);
        View childAt = getChildAt(getChildCount() / 2);
        if (childAt == null) {
            return;
        }
        d(firstVisiblePosition, childAt, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i2, View view, boolean z) {
        this.czI = true;
        ahY();
        int i3 = this.cyU;
        int i4 = this.cyV;
        boolean zAhN = ahN();
        if (zAhN) {
            ahW();
            setSelectionFromTop(i2, (view.getTop() + a(i2, view, i3, i4)) - getPaddingTop());
            layoutChildren();
        }
        if (zAhN || z) {
            invalidate();
        }
        this.czI = false;
    }

    private void ahY() {
        int i2;
        int i3;
        if (this.czA != null) {
            this.cyO.set(this.hZ, this.ia);
            this.czA.a(this.cyM, this.cyN, this.cyO);
        }
        int i4 = this.cyN.x;
        int i5 = this.cyN.y;
        int paddingLeft = getPaddingLeft();
        if ((this.czx & 1) == 0 && i4 > paddingLeft) {
            this.cyN.x = paddingLeft;
        } else if ((this.czx & 2) == 0 && i4 < paddingLeft) {
            this.cyN.x = paddingLeft;
        }
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        int firstVisiblePosition = getFirstVisiblePosition();
        int lastVisiblePosition = getLastVisiblePosition();
        int paddingTop = getPaddingTop();
        if (firstVisiblePosition < headerViewsCount) {
            paddingTop = getChildAt((headerViewsCount - firstVisiblePosition) - 1).getBottom();
        }
        if ((this.czx & 8) == 0 && firstVisiblePosition <= (i3 = this.cyX)) {
            paddingTop = Math.max(getChildAt(i3 - firstVisiblePosition).getTop(), paddingTop);
        }
        int height = getHeight() - getPaddingBottom();
        if (lastVisiblePosition >= (getCount() - footerViewsCount) - 1) {
            height = getChildAt(((getCount() - footerViewsCount) - 1) - firstVisiblePosition).getBottom();
        }
        if ((this.czx & 4) == 0 && lastVisiblePosition >= (i2 = this.cyX)) {
            height = Math.min(getChildAt(i2 - firstVisiblePosition).getBottom(), height);
        }
        if (i5 < paddingTop) {
            this.cyN.y = paddingTop;
        } else {
            int i6 = this.czf;
            if (i5 + i6 > height) {
                this.cyN.y = height - i6;
            }
        }
        this.cyP = this.cyN.y + this.czg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ahZ() {
        View view = this.cyM;
        if (view != null) {
            view.setVisibility(8);
            i iVar = this.czA;
            if (iVar != null) {
                iVar.ds(this.cyM);
            }
            this.cyM = null;
            invalidate();
        }
    }

    public void setFloatViewManager(i iVar) {
        this.czA = iVar;
    }

    public void setDragListener(b bVar) {
        this.cza = bVar;
    }

    public void setDragEnabled(boolean z) {
        this.czd = z;
    }

    public boolean aia() {
        return this.czd;
    }

    public void setDropListener(h hVar) {
        this.czb = hVar;
    }

    public void setRemoveListener(m mVar) {
        this.czc = mVar;
    }

    public void setDragSortListener(e eVar) {
        setDropListener(eVar);
        setDragListener(eVar);
        setRemoveListener(eVar);
    }

    public void setDragScrollProfile(c cVar) {
        if (cVar != null) {
            this.czt = cVar;
        }
    }

    private class d implements Runnable {
        private long cAa;
        private int cAb;
        private float cAc;
        private boolean cAd = false;
        private boolean czV;
        private long czW;
        private long czX;
        private int czY;
        private float czZ;

        public boolean aib() {
            return this.cAd;
        }

        public int aic() {
            if (this.cAd) {
                return this.cAb;
            }
            return -1;
        }

        public d() {
        }

        public void lL(int i) {
            if (this.cAd) {
                return;
            }
            this.czV = false;
            this.cAd = true;
            this.cAa = SystemClock.uptimeMillis();
            this.czW = this.cAa;
            this.cAb = i;
            DragSortListView.this.post(this);
        }

        public void eI(boolean z) {
            if (z) {
                DragSortListView.this.removeCallbacks(this);
                this.cAd = false;
            } else {
                this.czV = true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.czV) {
                this.cAd = false;
                return;
            }
            int firstVisiblePosition = DragSortListView.this.getFirstVisiblePosition();
            int lastVisiblePosition = DragSortListView.this.getLastVisiblePosition();
            int count = DragSortListView.this.getCount();
            int paddingTop = DragSortListView.this.getPaddingTop();
            int height = (DragSortListView.this.getHeight() - paddingTop) - DragSortListView.this.getPaddingBottom();
            int iMin = Math.min(DragSortListView.this.ia, DragSortListView.this.cyP + DragSortListView.this.czg);
            int iMax = Math.max(DragSortListView.this.ia, DragSortListView.this.cyP - DragSortListView.this.czg);
            if (this.cAb == 0) {
                View childAt = DragSortListView.this.getChildAt(0);
                if (childAt == null) {
                    this.cAd = false;
                    return;
                } else {
                    if (firstVisiblePosition == 0 && childAt.getTop() == paddingTop) {
                        this.cAd = false;
                        return;
                    }
                    this.cAc = DragSortListView.this.czt.a((DragSortListView.this.czp - iMax) / DragSortListView.this.czq, this.czW);
                }
            } else {
                View childAt2 = DragSortListView.this.getChildAt(lastVisiblePosition - firstVisiblePosition);
                if (childAt2 == null) {
                    this.cAd = false;
                    return;
                } else {
                    if (lastVisiblePosition == count - 1 && childAt2.getBottom() <= height + paddingTop) {
                        this.cAd = false;
                        return;
                    }
                    this.cAc = -DragSortListView.this.czt.a((iMin - DragSortListView.this.czo) / DragSortListView.this.czr, this.czW);
                }
            }
            this.czX = SystemClock.uptimeMillis();
            this.czZ = this.czX - this.czW;
            this.czY = Math.round(this.cAc * this.czZ);
            int i = this.czY;
            if (i >= 0) {
                this.czY = Math.min(height, i);
                lastVisiblePosition = firstVisiblePosition;
            } else {
                this.czY = Math.max(-height, i);
            }
            View childAt3 = DragSortListView.this.getChildAt(lastVisiblePosition - firstVisiblePosition);
            int top = childAt3.getTop() + this.czY;
            if (lastVisiblePosition == 0 && top > paddingTop) {
                top = paddingTop;
            }
            DragSortListView.this.czI = true;
            DragSortListView.this.setSelectionFromTop(lastVisiblePosition, top - paddingTop);
            DragSortListView.this.layoutChildren();
            DragSortListView.this.invalidate();
            DragSortListView.this.czI = false;
            DragSortListView.this.d(lastVisiblePosition, childAt3, false);
            this.czW = this.czX;
            DragSortListView.this.post(this);
        }
    }

    private class f {
        StringBuilder Ld = new StringBuilder();
        private int cAe = 0;
        private int cAf = 0;
        private boolean cAg = false;
        File crQ = new File(Environment.getExternalStorageDirectory(), "dslv_state.txt");

        public f() {
            if (this.crQ.exists()) {
                return;
            }
            try {
                this.crQ.createNewFile();
                com.ximalaya.ting.android.xmutil.d.d("mobeta", "file created");
            } catch (IOException e) {
                com.ximalaya.ting.android.xmutil.d.w("mobeta", "Could not create dslv_state.txt");
                com.ximalaya.ting.android.xmutil.d.d("mobeta", e.getMessage());
            }
        }

        public void startTracking() {
            this.Ld.append("<DSLVStates>\n");
            this.cAf = 0;
            this.cAg = true;
        }

        public void aid() {
            if (this.cAg) {
                this.Ld.append("<DSLVState>\n");
                int childCount = DragSortListView.this.getChildCount();
                int firstVisiblePosition = DragSortListView.this.getFirstVisiblePosition();
                this.Ld.append("    <Positions>");
                for (int i = 0; i < childCount; i++) {
                    StringBuilder sb = this.Ld;
                    sb.append(firstVisiblePosition + i);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                this.Ld.append("</Positions>\n");
                this.Ld.append("    <Tops>");
                for (int i2 = 0; i2 < childCount; i2++) {
                    StringBuilder sb2 = this.Ld;
                    sb2.append(DragSortListView.this.getChildAt(i2).getTop());
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                this.Ld.append("</Tops>\n");
                this.Ld.append("    <Bottoms>");
                for (int i3 = 0; i3 < childCount; i3++) {
                    StringBuilder sb3 = this.Ld;
                    sb3.append(DragSortListView.this.getChildAt(i3).getBottom());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                this.Ld.append("</Bottoms>\n");
                StringBuilder sb4 = this.Ld;
                sb4.append("    <FirstExpPos>");
                sb4.append(DragSortListView.this.cyU);
                sb4.append("</FirstExpPos>\n");
                StringBuilder sb5 = this.Ld;
                sb5.append("    <FirstExpBlankHeight>");
                DragSortListView dragSortListView = DragSortListView.this;
                int iLI = dragSortListView.lI(dragSortListView.cyU);
                DragSortListView dragSortListView2 = DragSortListView.this;
                sb5.append(iLI - dragSortListView2.lK(dragSortListView2.cyU));
                sb5.append("</FirstExpBlankHeight>\n");
                StringBuilder sb6 = this.Ld;
                sb6.append("    <SecondExpPos>");
                sb6.append(DragSortListView.this.cyV);
                sb6.append("</SecondExpPos>\n");
                StringBuilder sb7 = this.Ld;
                sb7.append("    <SecondExpBlankHeight>");
                DragSortListView dragSortListView3 = DragSortListView.this;
                int iLI2 = dragSortListView3.lI(dragSortListView3.cyV);
                DragSortListView dragSortListView4 = DragSortListView.this;
                sb7.append(iLI2 - dragSortListView4.lK(dragSortListView4.cyV));
                sb7.append("</SecondExpBlankHeight>\n");
                StringBuilder sb8 = this.Ld;
                sb8.append("    <SrcPos>");
                sb8.append(DragSortListView.this.cyX);
                sb8.append("</SrcPos>\n");
                StringBuilder sb9 = this.Ld;
                sb9.append("    <SrcHeight>");
                sb9.append(DragSortListView.this.czf + DragSortListView.this.getDividerHeight());
                sb9.append("</SrcHeight>\n");
                StringBuilder sb10 = this.Ld;
                sb10.append("    <ViewHeight>");
                sb10.append(DragSortListView.this.getHeight());
                sb10.append("</ViewHeight>\n");
                StringBuilder sb11 = this.Ld;
                sb11.append("    <LastY>");
                sb11.append(DragSortListView.this.czv);
                sb11.append("</LastY>\n");
                StringBuilder sb12 = this.Ld;
                sb12.append("    <FloatY>");
                sb12.append(DragSortListView.this.cyP);
                sb12.append("</FloatY>\n");
                this.Ld.append("    <ShuffleEdges>");
                for (int i4 = 0; i4 < childCount; i4++) {
                    StringBuilder sb13 = this.Ld;
                    DragSortListView dragSortListView5 = DragSortListView.this;
                    sb13.append(dragSortListView5.cg(firstVisiblePosition + i4, dragSortListView5.getChildAt(i4).getTop()));
                    sb13.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                this.Ld.append("</ShuffleEdges>\n");
                this.Ld.append("</DSLVState>\n");
                this.cAe++;
                if (this.cAe > 1000) {
                    flush();
                    this.cAe = 0;
                }
            }
        }

        public void flush() {
            if (this.cAg) {
                try {
                    FileWriter fileWriter = new FileWriter(this.crQ, this.cAf != 0);
                    fileWriter.write(this.Ld.toString());
                    this.Ld.delete(0, this.Ld.length());
                    fileWriter.flush();
                    fileWriter.close();
                    this.cAf++;
                } catch (IOException unused) {
                }
            }
        }

        public void aie() {
            if (this.cAg) {
                this.Ld.append("</DSLVStates>\n");
                flush();
                this.cAg = false;
            }
        }
    }
}
