package android.support.v7.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ListPopupWindow implements android.support.v7.view.menu.v {
    private static Method akL;
    private static Method akM;
    private static Method akN;
    private ListAdapter EZ;
    private int aba;
    private Rect acE;
    private int agB;
    private boolean agm;
    ae akO;
    private int akP;
    private int akQ;
    private int akR;
    private int akS;
    private boolean akT;
    private boolean akU;
    private boolean akV;
    private boolean akW;
    private boolean akX;
    int akY;
    private View akZ;
    private int ala;
    private DataSetObserver alb;
    private View alc;
    private Drawable ald;
    private AdapterView.OnItemClickListener ale;
    private AdapterView.OnItemSelectedListener alf;
    final e alg;
    private final d alh;
    private final c ali;
    private final a alj;
    private Runnable alk;
    private boolean all;
    PopupWindow alm;
    private final Rect lp;
    private Context mContext;
    final Handler mHandler;

    static {
        try {
            akL = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
        } catch (NoSuchMethodException unused) {
            Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
        }
        try {
            akM = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
            Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
        }
        try {
            akN = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
        } catch (NoSuchMethodException unused3) {
            Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, android.support.v7.a.a.C0028a.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.a.a.C0028a.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        this.akP = -2;
        this.agB = -2;
        this.akS = 1002;
        this.akU = true;
        this.aba = 0;
        this.akW = false;
        this.akX = false;
        this.akY = Integer.MAX_VALUE;
        this.ala = 0;
        this.alg = new e();
        this.alh = new d();
        this.ali = new c();
        this.alj = new a();
        this.lp = new Rect();
        this.mContext = context;
        this.mHandler = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.ListPopupWindow, i, i2);
        this.akQ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(android.support.v7.a.a.j.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        this.akR = typedArrayObtainStyledAttributes.getDimensionPixelOffset(android.support.v7.a.a.j.ListPopupWindow_android_dropDownVerticalOffset, 0);
        if (this.akR != 0) {
            this.akT = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.alm = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.alm.setInputMethodMode(1);
    }

    public void setAdapter(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.alb;
        if (dataSetObserver == null) {
            this.alb = new b();
        } else {
            ListAdapter listAdapter2 = this.EZ;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.EZ = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.alb);
        }
        ae aeVar = this.akO;
        if (aeVar != null) {
            aeVar.setAdapter(this.EZ);
        }
    }

    public void setPromptPosition(int i) {
        this.ala = i;
    }

    public void setModal(boolean z) {
        this.all = z;
        this.alm.setFocusable(z);
    }

    public boolean isModal() {
        return this.all;
    }

    public Drawable getBackground() {
        return this.alm.getBackground();
    }

    public void setBackgroundDrawable(Drawable drawable) {
        this.alm.setBackgroundDrawable(drawable);
    }

    public void setAnimationStyle(int i) {
        this.alm.setAnimationStyle(i);
    }

    public View getAnchorView() {
        return this.alc;
    }

    public void setAnchorView(View view) {
        this.alc = view;
    }

    public int getHorizontalOffset() {
        return this.akQ;
    }

    public void setHorizontalOffset(int i) {
        this.akQ = i;
    }

    public int getVerticalOffset() {
        if (this.akT) {
            return this.akR;
        }
        return 0;
    }

    public void setVerticalOffset(int i) {
        this.akR = i;
        this.akT = true;
    }

    public void setEpicenterBounds(Rect rect) {
        this.acE = rect;
    }

    public void setDropDownGravity(int i) {
        this.aba = i;
    }

    public int getWidth() {
        return this.agB;
    }

    public void setWidth(int i) {
        this.agB = i;
    }

    public void setContentWidth(int i) {
        Drawable background = this.alm.getBackground();
        if (background != null) {
            background.getPadding(this.lp);
            this.agB = this.lp.left + this.lp.right + i;
        } else {
            setWidth(i);
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.ale = onItemClickListener;
    }

    @Override // android.support.v7.view.menu.v
    public void show() {
        int iOf = of();
        boolean zIsInputMethodNotNeeded = isInputMethodNotNeeded();
        android.support.v4.widget.l.a(this.alm, this.akS);
        if (this.alm.isShowing()) {
            if (android.support.v4.view.t.aH(getAnchorView())) {
                int width = this.agB;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = getAnchorView().getWidth();
                }
                int i = this.akP;
                if (i == -1) {
                    if (!zIsInputMethodNotNeeded) {
                        iOf = -1;
                    }
                    if (zIsInputMethodNotNeeded) {
                        this.alm.setWidth(this.agB == -1 ? -1 : 0);
                        this.alm.setHeight(0);
                    } else {
                        this.alm.setWidth(this.agB == -1 ? -1 : 0);
                        this.alm.setHeight(-1);
                    }
                } else if (i != -2) {
                    iOf = i;
                }
                this.alm.setOutsideTouchable((this.akX || this.akW) ? false : true);
                this.alm.update(getAnchorView(), this.akQ, this.akR, width < 0 ? -1 : width, iOf < 0 ? -1 : iOf);
                return;
            }
            return;
        }
        int width2 = this.agB;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = getAnchorView().getWidth();
        }
        int i2 = this.akP;
        if (i2 == -1) {
            iOf = -1;
        } else if (i2 != -2) {
            iOf = i2;
        }
        this.alm.setWidth(width2);
        this.alm.setHeight(iOf);
        aE(true);
        this.alm.setOutsideTouchable((this.akX || this.akW) ? false : true);
        this.alm.setTouchInterceptor(this.alh);
        if (this.akV) {
            android.support.v4.widget.l.a(this.alm, this.agm);
        }
        Method method = akN;
        if (method != null) {
            try {
                method.invoke(this.alm, this.acE);
            } catch (Exception e2) {
                Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
            }
        }
        android.support.v4.widget.l.a(this.alm, getAnchorView(), this.akQ, this.akR, this.aba);
        this.akO.setSelection(-1);
        if (!this.all || this.akO.isInTouchMode()) {
            clearListSelection();
        }
        if (this.all) {
            return;
        }
        this.mHandler.post(this.alj);
    }

    @Override // android.support.v7.view.menu.v
    public void dismiss() {
        this.alm.dismiss();
        oe();
        this.alm.setContentView(null);
        this.akO = null;
        this.mHandler.removeCallbacks(this.alg);
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.alm.setOnDismissListener(onDismissListener);
    }

    private void oe() {
        View view = this.akZ;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.akZ);
            }
        }
    }

    public void setInputMethodMode(int i) {
        this.alm.setInputMethodMode(i);
    }

    public void setSelection(int i) {
        ae aeVar = this.akO;
        if (!isShowing() || aeVar == null) {
            return;
        }
        aeVar.setListSelectionHidden(false);
        aeVar.setSelection(i);
        if (aeVar.getChoiceMode() != 0) {
            aeVar.setItemChecked(i, true);
        }
    }

    public void clearListSelection() {
        ae aeVar = this.akO;
        if (aeVar != null) {
            aeVar.setListSelectionHidden(true);
            aeVar.requestLayout();
        }
    }

    @Override // android.support.v7.view.menu.v
    public boolean isShowing() {
        return this.alm.isShowing();
    }

    public boolean isInputMethodNotNeeded() {
        return this.alm.getInputMethodMode() == 2;
    }

    @Override // android.support.v7.view.menu.v
    public ListView getListView() {
        return this.akO;
    }

    ae g(Context context, boolean z) {
        return new ae(context, z);
    }

    private int of() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        View view;
        int i2;
        if (this.akO == null) {
            Context context = this.mContext;
            this.alk = new Runnable() { // from class: android.support.v7.widget.ListPopupWindow.1
                @Override // java.lang.Runnable
                public void run() {
                    View anchorView = ListPopupWindow.this.getAnchorView();
                    if (anchorView == null || anchorView.getWindowToken() == null) {
                        return;
                    }
                    ListPopupWindow.this.show();
                }
            };
            this.akO = g(context, !this.all);
            Drawable drawable = this.ald;
            if (drawable != null) {
                this.akO.setSelector(drawable);
            }
            this.akO.setAdapter(this.EZ);
            this.akO.setOnItemClickListener(this.ale);
            this.akO.setFocusable(true);
            this.akO.setFocusableInTouchMode(true);
            this.akO.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: android.support.v7.widget.ListPopupWindow.2
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view2, int i3, long j) {
                    ae aeVar;
                    if (i3 == -1 || (aeVar = ListPopupWindow.this.akO) == null) {
                        return;
                    }
                    aeVar.setListSelectionHidden(false);
                }
            });
            this.akO.setOnScrollListener(this.ali);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.alf;
            if (onItemSelectedListener != null) {
                this.akO.setOnItemSelectedListener(onItemSelectedListener);
            }
            ae aeVar = this.akO;
            View view2 = this.akZ;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                switch (this.ala) {
                    case 0:
                        linearLayout.addView(view2);
                        linearLayout.addView(aeVar, layoutParams);
                        break;
                    case 1:
                        linearLayout.addView(aeVar, layoutParams);
                        linearLayout.addView(view2);
                        break;
                    default:
                        Log.e("ListPopupWindow", "Invalid hint position " + this.ala);
                        break;
                }
                int i3 = this.agB;
                if (i3 >= 0) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    i3 = 0;
                    i2 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i3, i2), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = aeVar;
            }
            this.alm.setContentView(view);
        } else {
            View view3 = this.akZ;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.alm.getBackground();
        if (background != null) {
            background.getPadding(this.lp);
            i = this.lp.top + this.lp.bottom;
            if (!this.akT) {
                this.akR = -this.lp.top;
            }
        } else {
            this.lp.setEmpty();
            i = 0;
        }
        int maxAvailableHeight = getMaxAvailableHeight(getAnchorView(), this.akR, this.alm.getInputMethodMode() == 2);
        if (this.akW || this.akP == -1) {
            return maxAvailableHeight + i;
        }
        int i4 = this.agB;
        switch (i4) {
            case -2:
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mContext.getResources().getDisplayMetrics().widthPixels - (this.lp.left + this.lp.right), Integer.MIN_VALUE);
                break;
            case -1:
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mContext.getResources().getDisplayMetrics().widthPixels - (this.lp.left + this.lp.right), 1073741824);
                break;
            default:
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                break;
        }
        int iC = this.akO.c(iMakeMeasureSpec, 0, -1, maxAvailableHeight - measuredHeight, -1);
        if (iC > 0) {
            measuredHeight += i + this.akO.getPaddingTop() + this.akO.getPaddingBottom();
        }
        return iC + measuredHeight;
    }

    public void setOverlapAnchor(boolean z) {
        this.akV = true;
        this.agm = z;
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.isShowing()) {
                ListPopupWindow.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.clearListSelection();
        }
    }

    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ListPopupWindow.this.akO == null || !android.support.v4.view.t.aH(ListPopupWindow.this.akO) || ListPopupWindow.this.akO.getCount() <= ListPopupWindow.this.akO.getChildCount() || ListPopupWindow.this.akO.getChildCount() > ListPopupWindow.this.akY) {
                return;
            }
            ListPopupWindow.this.alm.setInputMethodMode(2);
            ListPopupWindow.this.show();
        }
    }

    private class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && ListPopupWindow.this.alm != null && ListPopupWindow.this.alm.isShowing() && x >= 0 && x < ListPopupWindow.this.alm.getWidth() && y >= 0 && y < ListPopupWindow.this.alm.getHeight()) {
                ListPopupWindow.this.mHandler.postDelayed(ListPopupWindow.this.alg, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow.this.mHandler.removeCallbacks(ListPopupWindow.this.alg);
            return false;
        }
    }

    private class c implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || ListPopupWindow.this.isInputMethodNotNeeded() || ListPopupWindow.this.alm.getContentView() == null) {
                return;
            }
            ListPopupWindow.this.mHandler.removeCallbacks(ListPopupWindow.this.alg);
            ListPopupWindow.this.alg.run();
        }
    }

    private void aE(boolean z) {
        Method method = akL;
        if (method != null) {
            try {
                method.invoke(this.alm, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int getMaxAvailableHeight(View view, int i, boolean z) {
        Method method = akM;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.alm, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.alm.getMaxAvailableHeight(view, i);
    }
}
