package com.ximalaya.ting.android.host.view.list.draglist;

import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class a extends d implements GestureDetector.OnGestureListener, View.OnTouchListener {
    private boolean cyA;
    private float cyB;
    private int cyC;
    private int cyD;
    private int cyE;
    private boolean cyF;
    private DragSortListView cyG;
    private int cyH;
    private GestureDetector.OnGestureListener cyI;
    private int cym;
    private boolean cyn;
    private int cyo;
    private boolean cyp;
    private boolean cyq;
    private GestureDetector cyr;
    private GestureDetector cys;
    private int cyt;
    private int cyu;
    private int cyv;
    private int cyw;
    private int cyx;
    private int cyy;
    private int cyz;
    private int mTouchSlop;
    private int[] xB;

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    public a(DragSortListView dragSortListView) {
        this(dragSortListView, 0, 0, 1);
    }

    public a(DragSortListView dragSortListView, int i, int i2, int i3) {
        this(dragSortListView, i, i2, i3, 0);
    }

    public a(DragSortListView dragSortListView, int i, int i2, int i3, int i4) {
        this(dragSortListView, i, i2, i3, i4, 0);
    }

    public a(DragSortListView dragSortListView, int i, int i2, int i3, int i4, int i5) {
        super(dragSortListView);
        this.cym = 0;
        this.cyn = true;
        this.cyp = false;
        this.cyq = false;
        this.cyt = -1;
        this.cyu = -1;
        this.cyv = -1;
        this.xB = new int[2];
        this.cyA = false;
        this.cyB = 500.0f;
        this.cyI = new GestureDetector.SimpleOnGestureListener() { // from class: com.ximalaya.ting.android.host.view.list.draglist.a.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (a.this.cyp && a.this.cyq) {
                    int width = a.this.cyG.getWidth() / 5;
                    if (f > a.this.cyB) {
                        if (a.this.cyH > (-width)) {
                            a.this.cyG.a(true, f);
                        }
                    } else if (f < (-a.this.cyB) && a.this.cyH < width) {
                        a.this.cyG.a(true, f);
                    }
                    a.this.cyq = false;
                }
                return false;
            }
        };
        this.cyG = dragSortListView;
        this.cyr = new GestureDetector(dragSortListView.getContext(), this);
        this.cys = new GestureDetector(dragSortListView.getContext(), this.cyI);
        this.cys.setIsLongpressEnabled(false);
        this.mTouchSlop = ViewConfiguration.get(dragSortListView.getContext()).getScaledTouchSlop();
        this.cyC = i;
        this.cyD = i4;
        this.cyE = i5;
        lG(i3);
        lF(i2);
    }

    public void lF(int i) {
        this.cym = i;
    }

    public void eE(boolean z) {
        this.cyn = z;
    }

    public void lG(int i) {
        this.cyo = i;
    }

    public void eF(boolean z) {
        this.cyp = z;
    }

    public void lH(int i) {
        this.cyC = i;
    }

    public boolean x(int i, int i2, int i3) {
        int i4 = (!this.cyn || this.cyq) ? 0 : 12;
        if (this.cyp && this.cyq) {
            i4 = i4 | 1 | 2;
        }
        DragSortListView dragSortListView = this.cyG;
        this.cyA = dragSortListView.t(i - dragSortListView.getHeaderViewsCount(), i4, i2, i3);
        return this.cyA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.cyG.aia() || this.cyG.ahU()) {
            return false;
        }
        this.cyr.onTouchEvent(motionEvent);
        if (this.cyp && this.cyA && this.cyo == 1) {
            this.cys.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction() & 255;
        if (action != 3) {
            switch (action) {
                case 0:
                    this.cyy = (int) motionEvent.getX();
                    this.cyz = (int) motionEvent.getY();
                    break;
                case 1:
                    if (this.cyp && this.cyq) {
                        int i = this.cyH;
                        if (i < 0) {
                            i = -i;
                        }
                        if (i > this.cyG.getWidth() / 2) {
                            this.cyG.a(true, 0.0f);
                        }
                    }
                    this.cyq = false;
                    this.cyA = false;
                    break;
            }
        } else {
            this.cyq = false;
            this.cyA = false;
        }
        return false;
    }

    @Override // com.ximalaya.ting.android.host.view.list.draglist.d, com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.i
    public void a(View view, Point point, Point point2) {
        if (this.cyp && this.cyq) {
            this.cyH = point.x;
        }
    }

    public int t(MotionEvent motionEvent) {
        return v(motionEvent);
    }

    public int u(MotionEvent motionEvent) {
        if (this.cyo == 1) {
            return w(motionEvent);
        }
        return -1;
    }

    public int v(MotionEvent motionEvent) {
        return g(motionEvent, this.cyC);
    }

    public int w(MotionEvent motionEvent) {
        return g(motionEvent, this.cyE);
    }

    public int g(MotionEvent motionEvent, int i) {
        int iPointToPosition = this.cyG.pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        int headerViewsCount = this.cyG.getHeaderViewsCount();
        int footerViewsCount = this.cyG.getFooterViewsCount();
        int count = this.cyG.getCount();
        if (iPointToPosition != -1 && iPointToPosition >= headerViewsCount && iPointToPosition < count - footerViewsCount) {
            DragSortListView dragSortListView = this.cyG;
            View childAt = dragSortListView.getChildAt(iPointToPosition - dragSortListView.getFirstVisiblePosition());
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            View viewFindViewById = i == 0 ? childAt : childAt.findViewById(i);
            if (viewFindViewById != null) {
                viewFindViewById.getLocationOnScreen(this.xB);
                int[] iArr = this.xB;
                if (rawX > iArr[0] && rawY > iArr[1] && rawX < iArr[0] + viewFindViewById.getWidth() && rawY < this.xB[1] + viewFindViewById.getHeight()) {
                    this.cyw = childAt.getLeft();
                    this.cyx = childAt.getTop();
                    return iPointToPosition;
                }
            }
        }
        return -1;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        if (this.cyp && this.cyo == 0) {
            this.cyv = g(motionEvent, this.cyD);
        }
        this.cyt = t(motionEvent);
        int i = this.cyt;
        if (i != -1 && this.cym == 0) {
            x(i, ((int) motionEvent.getX()) - this.cyw, ((int) motionEvent.getY()) - this.cyx);
        }
        this.cyq = false;
        this.cyF = true;
        this.cyH = 0;
        this.cyu = u(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int x2 = (int) motionEvent2.getX();
        int y2 = (int) motionEvent2.getY();
        int i = x2 - this.cyw;
        int i2 = y2 - this.cyx;
        if (this.cyF && !this.cyA && (this.cyt != -1 || this.cyu != -1)) {
            if (this.cyt != -1) {
                if (this.cym == 1 && Math.abs(y2 - y) > this.mTouchSlop && this.cyn) {
                    x(this.cyt, i, i2);
                } else if (this.cym != 0 && Math.abs(x2 - x) > this.mTouchSlop && this.cyp) {
                    this.cyq = true;
                    x(this.cyu, i, i2);
                }
            } else if (this.cyu != -1) {
                if (Math.abs(x2 - x) > this.mTouchSlop && this.cyp) {
                    this.cyq = true;
                    x(this.cyu, i, i2);
                } else if (Math.abs(y2 - y) > this.mTouchSlop) {
                    this.cyF = false;
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        if (this.cyt == -1 || this.cym != 2) {
            return;
        }
        this.cyG.performHapticFeedback(0);
        x(this.cyt, this.cyy - this.cyw, this.cyz - this.cyx);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        int i;
        if (!this.cyp || this.cyo != 0 || (i = this.cyv) == -1) {
            return true;
        }
        DragSortListView dragSortListView = this.cyG;
        dragSortListView.removeItem(i - dragSortListView.getHeaderViewsCount());
        return true;
    }
}
