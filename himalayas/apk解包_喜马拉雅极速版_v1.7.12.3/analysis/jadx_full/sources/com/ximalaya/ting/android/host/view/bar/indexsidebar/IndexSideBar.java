package com.ximalaya.ting.android.host.view.bar.indexsidebar;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class IndexSideBar extends View {
    public static String[] ctU = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};
    private ListView TK;
    private com.ximalaya.ting.android.host.view.bar.indexsidebar.a ctT;
    private boolean ctV;
    private List<String> ctW;
    private List<? extends b> ctX;
    private int ctY;
    private boolean ctZ;
    private int cua;
    private int cub;
    private int cuc;
    private int cud;
    private TextView cue;
    private a cuf;
    private Paint ng;

    public interface a {
        void D(int i, String str);

        void agM();
    }

    public IndexSideBar(Context context) {
        this(context, null);
    }

    public IndexSideBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IndexSideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ctV = true;
        this.ctY = com.ximalaya.ting.android.framework.g.b.d(getContext(), 5.0f);
        this.ctZ = false;
        b(context, attributeSet, i);
    }

    private void b(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.host.a.j.IndexSideBar);
        int iApplyDimension = (int) TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ximalaya.ting.android.host.a.j.IndexSideBar_indexTextSize, iApplyDimension);
        this.ctY = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ximalaya.ting.android.host.a.j.IndexSideBar_indexGap, iApplyDimension2);
        this.cud = typedArrayObtainStyledAttributes.getColor(com.ximalaya.ting.android.host.a.j.IndexSideBar_indexBackgroundColor, WebView.NIGHT_MODE_COLOR);
        typedArrayObtainStyledAttributes.recycle();
        agK();
        this.ng = new Paint();
        this.ng.setAntiAlias(true);
        this.ng.setTextSize(dimensionPixelSize);
        this.ng.setColor(android.support.v4.content.a.m(getContext(), com.ximalaya.ting.android.host.a.b.host_color_111111));
        setOnPressIndexListener(new a() { // from class: com.ximalaya.ting.android.host.view.bar.indexsidebar.IndexSideBar.1
            @Override // com.ximalaya.ting.android.host.view.bar.indexsidebar.IndexSideBar.a
            public void D(int i2, String str) {
                if (IndexSideBar.this.cue != null) {
                    IndexSideBar.this.cue.setVisibility(0);
                    IndexSideBar.this.cue.setText(str);
                }
                if (IndexSideBar.this.TK != null) {
                    IndexSideBar.this.TK.setSelection(IndexSideBar.this.kd(str));
                }
            }

            @Override // com.ximalaya.ting.android.host.view.bar.indexsidebar.IndexSideBar.a
            public void agM() {
                if (IndexSideBar.this.cue != null) {
                    IndexSideBar.this.cue.setVisibility(8);
                }
            }
        });
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        Rect rect = new Rect();
        int iMax = 0;
        int iMax2 = 0;
        for (String str : this.ctW) {
            this.ng.getTextBounds(str, 0, str.length(), rect);
            iMax2 = Math.max(rect.width(), iMax2);
            iMax = Math.max(rect.height(), iMax);
        }
        int size3 = this.ctW.size() * (iMax + this.ctY);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(iMax2, size);
        } else if (mode != 1073741824) {
            size = iMax2;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size3, size2);
        } else if (mode2 != 1073741824) {
            size2 = size3;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.cua = i;
        this.cub = i2;
        List<String> list = this.ctW;
        if (list == null || list.size() == 0) {
            return;
        }
        this.cuc = ((this.cub - getPaddingTop()) - getPaddingBottom()) / this.ctW.size();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int paddingRight = getPaddingRight();
        Iterator<String> it = this.ctW.iterator();
        float fMax = 0.0f;
        while (it.hasNext()) {
            fMax = Math.max(fMax, this.ng.measureText(it.next()));
        }
        for (int i = 0; i < this.ctW.size(); i++) {
            String str = this.ctW.get(i);
            Paint.FontMetrics fontMetrics = this.ng.getFontMetrics();
            canvas.drawText(str, (this.cua - (fMax - ((fMax - this.ng.measureText(str)) / 2.0f))) - paddingRight, (this.cuc * i) + ((int) (((this.cuc - fontMetrics.bottom) - fontMetrics.top) / 2.0f)), this.ng);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 2) {
                setBackgroundResource(R.color.transparent);
                a aVar = this.cuf;
                if (aVar != null) {
                    aVar.agM();
                }
            }
            return true;
        }
        setBackgroundColor(this.cud);
        int y = (int) ((motionEvent.getY() - getPaddingTop()) / this.cuc);
        if (y < 0) {
            y = 0;
        } else if (y >= this.ctW.size()) {
            y = this.ctW.size() - 1;
        }
        String str = this.ctW.get(y);
        a aVar2 = this.cuf;
        if (aVar2 != null) {
            aVar2.D(y, str);
        }
        return true;
    }

    private void agK() {
        if (this.ctV) {
            this.ctW = new ArrayList();
        } else {
            this.ctW = Arrays.asList(ctU);
        }
    }

    public void setNeedRealIndex(boolean z) {
        this.ctV = z;
        agK();
    }

    public void setSourceDatas(List<? extends b> list) {
        this.ctX = list;
        agL();
    }

    private void agL() {
        List<? extends b> list = this.ctX;
        if (list == null || list.isEmpty()) {
            setVisibility(4);
            return;
        }
        setVisibility(0);
        if (!this.ctZ) {
            this.ctT.ao(this.ctX);
        } else {
            this.ctT.al(this.ctX);
            this.ctT.an(this.ctX);
        }
        if (this.ctV) {
            this.ctT.f(this.ctX, this.ctW);
            this.cuc = ((this.cub - getPaddingTop()) - getPaddingBottom()) / this.ctW.size();
        }
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int kd(String str) {
        List<? extends b> list = this.ctX;
        if (list == null || list.isEmpty() || TextUtils.isEmpty(str)) {
            return -1;
        }
        for (int i = 0; i < this.ctX.size(); i++) {
            if (str.equals(this.ctX.get(i).ctR)) {
                return i;
            }
        }
        return -1;
    }

    public void setDataHelper(com.ximalaya.ting.android.host.view.bar.indexsidebar.a aVar) {
        this.ctT = aVar;
    }

    public void setListViewWithIndexBar(ListView listView) {
        this.TK = listView;
    }

    public void setmPressedShowTextView(TextView textView) {
        this.cue = textView;
    }

    public void setOnPressIndexListener(a aVar) {
        this.cuf = aVar;
    }

    public void setSourceDatasAlreadySorted(boolean z) {
        this.ctZ = z;
    }
}
