package com.ximalaya.ting.android.host.view.list;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import com.ximalaya.ting.android.host.view.b.a;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class DragGridView extends GridView {
    private WindowManager bxe;
    private long cxA;
    private boolean cxB;
    private int cxC;
    private int cxD;
    private int cxE;
    private int cxF;
    private boolean cxG;
    private int cxH;
    private View cxI;
    private ImageView cxJ;
    private WindowManager.LayoutParams cxK;
    private Bitmap cxL;
    private int cxM;
    private int cxN;
    private int cxO;
    private int cxP;
    private int cxQ;
    private int cxR;
    private int cxS;
    private boolean cxT;
    private a cxU;
    private int cxV;
    private boolean cxW;
    private int cxX;
    private boolean cxY;
    private boolean cxZ;
    private Runnable cya;
    private Runnable cyb;
    private int fo;
    private Handler mHandler;

    public DragGridView(Context context) {
        this(context, null);
    }

    public DragGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cxA = 300L;
        this.cxB = false;
        this.cxI = null;
        this.cxT = true;
        this.cxY = false;
        this.cxZ = true;
        this.mHandler = new Handler();
        this.cya = new Runnable() { // from class: com.ximalaya.ting.android.host.view.list.DragGridView.1
            @Override // java.lang.Runnable
            public void run() {
                DragGridView.this.cxB = true;
                DragGridView.this.cxI.setVisibility(4);
                DragGridView dragGridView = DragGridView.this;
                dragGridView.b(dragGridView.cxL, DragGridView.this.cxC, DragGridView.this.cxD);
            }
        };
        this.cyb = new Runnable() { // from class: com.ximalaya.ting.android.host.view.list.DragGridView.2
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                if (DragGridView.this.getFirstVisiblePosition() == 0 || DragGridView.this.getLastVisiblePosition() == DragGridView.this.getCount() - 1) {
                    DragGridView.this.mHandler.removeCallbacks(DragGridView.this.cyb);
                }
                if (DragGridView.this.cxF > DragGridView.this.cxS) {
                    i2 = 20;
                    DragGridView.this.mHandler.postDelayed(DragGridView.this.cyb, 25L);
                } else if (DragGridView.this.cxF < DragGridView.this.cxR) {
                    i2 = -20;
                    DragGridView.this.mHandler.postDelayed(DragGridView.this.cyb, 25L);
                } else {
                    i2 = 0;
                    DragGridView.this.mHandler.removeCallbacks(DragGridView.this.cyb);
                }
                DragGridView.this.smoothScrollBy(i2, 10);
            }
        };
        this.bxe = (WindowManager) context.getSystemService("window");
        this.cxQ = eP(context);
        if (this.cxW) {
            return;
        }
        this.fo = -1;
    }

    private static int eP(Context context) {
        Rect rect = new Rect();
        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i = rect.top;
        if (i != 0) {
            return i;
        }
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    public void setDisposeLast(boolean z) {
        this.cxY = z;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        super.setAdapter(listAdapter);
        if (listAdapter instanceof a) {
            this.cxU = (a) listAdapter;
            return;
        }
        throw new IllegalStateException("the adapter must be implements DragGridAdapter");
    }

    @Override // android.widget.GridView
    public void setNumColumns(int i) {
        super.setNumColumns(i);
        this.cxW = true;
        this.fo = i;
    }

    @Override // android.widget.GridView
    public void setColumnWidth(int i) {
        super.setColumnWidth(i);
        this.cxV = i;
    }

    @Override // android.widget.GridView
    public void setHorizontalSpacing(int i) {
        super.setHorizontalSpacing(i);
        this.cxX = i;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        if (this.fo == -1) {
            if (this.cxV > 0) {
                int iMax = Math.max((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight(), 0);
                i3 = iMax / this.cxV;
                if (i3 > 0) {
                    while (i3 != 1 && (this.cxV * i3) + ((i3 - 1) * this.cxX) > iMax) {
                        i3--;
                    }
                } else {
                    i3 = 1;
                }
            } else {
                i3 = 2;
            }
            this.fo = i3;
        }
        if (this.cxG) {
            i2 = View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    public void setDragResponseMS(long j) {
        this.cxA = j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.cxZ) {
            return super.dispatchTouchEvent(motionEvent);
        }
        switch (motionEvent.getAction()) {
            case 0:
                this.cxC = (int) motionEvent.getX();
                this.cxD = (int) motionEvent.getY();
                this.cxH = pointToPosition(this.cxC, this.cxD);
                int i = this.cxH;
                if (i == -1 || (i == getAdapter().getCount() - 1 && this.cxY)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                this.mHandler.postDelayed(this.cya, this.cxA);
                this.cxI = getChildAt(this.cxH - getFirstVisiblePosition());
                this.cxM = this.cxD - this.cxI.getTop();
                this.cxN = this.cxC - this.cxI.getLeft();
                this.cxO = (int) (motionEvent.getRawY() - this.cxD);
                this.cxP = (int) (motionEvent.getRawX() - this.cxC);
                this.cxR = getHeight() / 5;
                this.cxS = (getHeight() * 4) / 5;
                this.cxI.setDrawingCacheEnabled(true);
                this.cxL = Bitmap.createBitmap(this.cxI.getDrawingCache());
                this.cxI.destroyDrawingCache();
                break;
                break;
            case 1:
                this.mHandler.removeCallbacks(this.cya);
                this.mHandler.removeCallbacks(this.cyb);
                break;
            case 2:
                if (!s(this.cxI, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    this.mHandler.removeCallbacks(this.cya);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private boolean s(View view, int i, int i2) {
        if (view == null) {
            return false;
        }
        int left = view.getLeft();
        int top = view.getTop();
        return i >= left && i <= left + view.getWidth() && i2 >= top && i2 <= top + view.getHeight();
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.cxB && this.cxJ != null) {
            switch (motionEvent.getAction()) {
                case 1:
                    ahK();
                    this.cxB = false;
                    return true;
                case 2:
                    this.cxE = (int) motionEvent.getX();
                    this.cxF = (int) motionEvent.getY();
                    cb(this.cxE, this.cxF);
                    return true;
                default:
                    return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Bitmap bitmap, int i, int i2) {
        this.cxK = new WindowManager.LayoutParams();
        WindowManager.LayoutParams layoutParams = this.cxK;
        layoutParams.format = -3;
        layoutParams.gravity = 8388659;
        layoutParams.x = (i - this.cxN) + this.cxP;
        layoutParams.y = ((i2 - this.cxM) + this.cxO) - this.cxQ;
        layoutParams.alpha = 0.55f;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.flags = 24;
        this.cxJ = new ImageView(getContext());
        this.cxJ.setImageBitmap(bitmap);
        this.bxe.addView(this.cxJ, this.cxK);
    }

    private void ahJ() {
        ImageView imageView = this.cxJ;
        if (imageView != null) {
            this.bxe.removeView(imageView);
            this.cxJ = null;
        }
    }

    private void cb(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.cxK;
        layoutParams.x = (i - this.cxN) + this.cxP;
        layoutParams.y = ((i2 - this.cxM) + this.cxO) - this.cxQ;
        this.bxe.updateViewLayout(this.cxJ, layoutParams);
        cc(i, i2);
        this.mHandler.post(this.cyb);
    }

    private void cc(int i, int i2) {
        final int iPointToPosition = pointToPosition(i, i2);
        int i3 = this.cxH;
        if (iPointToPosition == i3 || iPointToPosition == -1 || !this.cxT) {
            return;
        }
        if (i3 == getAdapter().getCount() - 1 && this.cxY) {
            return;
        }
        if (iPointToPosition == getAdapter().getCount() - 1 && this.cxY) {
            return;
        }
        this.cxU.bZ(this.cxH, iPointToPosition);
        this.cxU.lx(iPointToPosition);
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.ximalaya.ting.android.host.view.list.DragGridView.3
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                viewTreeObserver.removeOnPreDrawListener(this);
                DragGridView dragGridView = DragGridView.this;
                dragGridView.cd(dragGridView.cxH, iPointToPosition);
                DragGridView.this.cxH = iPointToPosition;
                return true;
            }
        });
    }

    private AnimatorSet a(View view, float f, float f2, float f3, float f4) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", f3, f4);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cd(int i, int i2) {
        boolean z = i2 > i;
        LinkedList linkedList = new LinkedList();
        if (z) {
            while (i < i2) {
                View childAt = getChildAt(i - getFirstVisiblePosition());
                System.out.println(i);
                i++;
                if (i % this.fo == 0) {
                    linkedList.add(a(childAt, (-childAt.getWidth()) * (this.fo - 1), 0.0f, childAt.getHeight(), 0.0f));
                } else {
                    linkedList.add(a(childAt, childAt.getWidth(), 0.0f, 0.0f, 0.0f));
                }
            }
        } else {
            while (i > i2) {
                View childAt2 = getChildAt(i - getFirstVisiblePosition());
                int i3 = this.fo;
                if ((i + i3) % i3 == 0) {
                    linkedList.add(a(childAt2, childAt2.getWidth() * (this.fo - 1), 0.0f, -childAt2.getHeight(), 0.0f));
                } else {
                    linkedList.add(a(childAt2, -childAt2.getWidth(), 0.0f, 0.0f, 0.0f));
                }
                i--;
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(linkedList);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.ximalaya.ting.android.host.view.list.DragGridView.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DragGridView.this.cxT = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DragGridView.this.cxT = true;
            }
        });
        animatorSet.start();
    }

    private void ahK() {
        View childAt = getChildAt(this.cxH - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setVisibility(0);
        }
        this.cxU.lx(-1);
        ahJ();
    }

    public void setCanDrag(boolean z) {
        this.cxZ = z;
    }

    public void setIsInScrollView(boolean z) {
        this.cxG = z;
    }
}
