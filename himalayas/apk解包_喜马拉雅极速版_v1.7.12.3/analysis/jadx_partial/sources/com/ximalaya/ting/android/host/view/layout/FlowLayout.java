package com.ximalaya.ting.android.host.view.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FlowLayout extends ViewGroup {
    private final LayoutConfiguration cwU;
    List<b> cwV;
    private int cwW;
    private int cwX;
    private a cwY;

    public interface a {
        void a(int i, View view, b bVar);

        void newLine();
    }

    public FlowLayout(Context context) {
        super(context);
        this.cwV = new ArrayList();
        this.cwX = Integer.MAX_VALUE;
        this.cwU = new LayoutConfiguration(context, null);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cwV = new ArrayList();
        this.cwX = Integer.MAX_VALUE;
        this.cwU = new LayoutConfiguration(context, attributeSet);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cwV = new ArrayList();
        this.cwX = Integer.MAX_VALUE;
        this.cwU = new LayoutConfiguration(context, attributeSet);
    }

    public void setLine(int i) {
        this.cwX = i;
    }

    public int getLine() {
        return this.cwX;
    }

    public int getValideViewNum() {
        return this.cwW;
    }

    public void setFLowListener(a aVar) {
        this.cwY = aVar;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        a aVar;
        int size = (View.MeasureSpec.getSize(i) - getPaddingRight()) - getPaddingLeft();
        int size2 = (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i5 = this.cwU.getOrientation() == 0 ? size : size2;
        if (this.cwU.getOrientation() == 0) {
            size = size2;
        }
        if (this.cwU.getOrientation() != 0) {
            mode = mode2;
        }
        this.cwU.getOrientation();
        this.cwV.clear();
        int iMax = 0;
        this.cwW = 0;
        b bVar = new b(i5, this.cwU);
        this.cwV.add(bVar);
        int childCount = getChildCount();
        b bVar2 = bVar;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                childAt.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), layoutParams.width), getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), layoutParams.height));
                layoutParams.lB(this.cwU.getOrientation());
                if (this.cwU.getOrientation() == 0) {
                    layoutParams.setLength(childAt.getMeasuredWidth());
                    layoutParams.setThickness(childAt.getMeasuredHeight());
                } else {
                    layoutParams.setLength(childAt.getMeasuredHeight());
                    layoutParams.setThickness(childAt.getMeasuredWidth());
                }
                boolean z = layoutParams.cxb || !(mode == 0 || bVar2.dq(childAt));
                if (z && (aVar = this.cwY) != null) {
                    aVar.newLine();
                }
                if (z) {
                    if (this.cwV.size() >= this.cwX) {
                        a aVar2 = this.cwY;
                        if (aVar2 == null) {
                            break;
                        }
                        aVar2.a(i6, childAt, bVar2);
                        break;
                    }
                    bVar2 = new b(i5, this.cwU);
                    if (this.cwU.getOrientation() == 1 && this.cwU.getLayoutDirection() == 1) {
                        this.cwV.add(0, bVar2);
                    } else {
                        this.cwV.add(bVar2);
                    }
                }
                if (this.cwU.getOrientation() == 0 && this.cwU.getLayoutDirection() == 1) {
                    bVar2.h(0, childAt);
                } else {
                    bVar2.addView(childAt);
                }
            }
        }
        ar(this.cwV);
        Iterator<b> it = this.cwV.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().ahF());
        }
        int iAhD = bVar2.ahD() + bVar2.ahE();
        c(this.cwV, w(mode, i5, iMax), w(mode2, size, iAhD));
        for (b bVar3 : this.cwV) {
            b(bVar3);
            a(bVar3);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.cwU.getOrientation() == 0) {
            i3 = paddingLeft + iMax;
            i4 = paddingBottom + iAhD;
        } else {
            i3 = paddingLeft + iAhD;
            i4 = paddingBottom + iMax;
        }
        Iterator<b> it2 = this.cwV.iterator();
        while (it2.hasNext()) {
            this.cwW += it2.next().ahH().size();
        }
        setMeasuredDimension(resolveSize(i3, i), resolveSize(i4, i2));
    }

    private int w(int i, int i2, int i3) {
        if (i != Integer.MIN_VALUE) {
            return (i == 0 || i != 1073741824) ? i3 : i2;
        }
        return Math.min(i3, i2);
    }

    private void ar(List<b> list) {
        int iAhE = 0;
        for (b bVar : list) {
            bVar.lC(iAhE);
            iAhE += bVar.ahE();
            Iterator<View> it = bVar.ahH().iterator();
            int length = 0;
            while (it.hasNext()) {
                LayoutParams layoutParams = (LayoutParams) it.next().getLayoutParams();
                layoutParams.lz(length);
                length += layoutParams.getLength() + layoutParams.ahz();
            }
        }
    }

    private void a(b bVar) {
        for (View view : bVar.ahH()) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (this.cwU.getOrientation() == 0) {
                layoutParams.ca(getPaddingLeft() + bVar.ahG() + layoutParams.ahx(), getPaddingTop() + bVar.ahD() + layoutParams.ahy());
                view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.getLength(), 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.getThickness(), 1073741824));
            } else {
                layoutParams.ca(getPaddingLeft() + bVar.ahD() + layoutParams.ahy(), getPaddingTop() + bVar.ahG() + layoutParams.ahx());
                view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.getThickness(), 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.getLength(), 1073741824));
            }
        }
    }

    private void c(List<b> list, int i, int i2) {
        int size = list.size();
        if (size <= 0) {
            return;
        }
        b bVar = list.get(size - 1);
        int iAhE = i2 - (bVar.ahE() + bVar.ahD());
        int i3 = 0;
        for (b bVar2 : list) {
            int gravity = getGravity();
            int iRound = Math.round((iAhE * 1) / size);
            int iAhF = bVar2.ahF();
            int iAhE2 = bVar2.ahE();
            Rect rect = new Rect();
            rect.top = i3;
            rect.left = 0;
            rect.right = i;
            rect.bottom = iAhE2 + iRound + i3;
            Rect rect2 = new Rect();
            Gravity.apply(gravity, iAhF, iAhE2, rect, rect2);
            i3 += iRound;
            bVar2.lD(rect2.left);
            bVar2.lC(rect2.top);
            bVar2.setLength(rect2.width());
            bVar2.setThickness(rect2.height());
        }
    }

    private void b(b bVar) {
        int size = bVar.ahH().size();
        if (size <= 0) {
            return;
        }
        float fB = 0.0f;
        Iterator<View> it = bVar.ahH().iterator();
        while (it.hasNext()) {
            fB += b((LayoutParams) it.next().getLayoutParams());
        }
        LayoutParams layoutParams = (LayoutParams) bVar.ahH().get(size - 1).getLayoutParams();
        int iAhF = bVar.ahF() - (layoutParams.getLength() + layoutParams.ahx());
        Iterator<View> it2 = bVar.ahH().iterator();
        int i = 0;
        while (it2.hasNext()) {
            LayoutParams layoutParams2 = (LayoutParams) it2.next().getLayoutParams();
            float fB2 = b(layoutParams2);
            int iA = a(layoutParams2);
            int iRound = Math.round((iAhF * fB2) / fB);
            int length = layoutParams2.getLength() + layoutParams2.ahz();
            int thickness = layoutParams2.getThickness() + layoutParams2.ahA();
            Rect rect = new Rect();
            rect.top = 0;
            rect.left = i;
            rect.right = length + iRound + i;
            rect.bottom = bVar.ahE();
            Rect rect2 = new Rect();
            Gravity.apply(iA, length, thickness, rect, rect2);
            i += iRound;
            layoutParams2.lz(rect2.left + layoutParams2.ahx());
            layoutParams2.lA(rect2.top);
            layoutParams2.setLength(rect2.width() - layoutParams2.ahz());
            layoutParams2.setThickness(rect2.height() - layoutParams2.ahA());
        }
    }

    public List<b> getCurrentLines() {
        return this.cwV;
    }

    private int a(LayoutParams layoutParams) {
        return layoutParams.ahv() ? layoutParams.gravity : this.cwU.getGravity();
    }

    private float b(LayoutParams layoutParams) {
        return layoutParams.ahw() ? layoutParams.weight : this.cwU.getWeightDefault();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount && i5 < this.cwW; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            childAt.layout(layoutParams.x + layoutParams.leftMargin, layoutParams.y + layoutParams.topMargin, layoutParams.x + layoutParams.leftMargin + childAt.getMeasuredWidth(), layoutParams.y + layoutParams.topMargin + childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean zDrawChild = super.drawChild(canvas, view, j);
        a(canvas, view);
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: aht, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    private void a(Canvas canvas, View view) {
        if (this.cwU.ahu()) {
            Paint paintLy = ly(-256);
            Paint paintLy2 = ly(-65536);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (layoutParams.rightMargin > 0) {
                float right = view.getRight();
                float top = view.getTop() + (view.getHeight() / 2.0f);
                canvas.drawLine(right, top, right + layoutParams.rightMargin, top, paintLy);
                canvas.drawLine((layoutParams.rightMargin + right) - 4.0f, top - 4.0f, right + layoutParams.rightMargin, top, paintLy);
                canvas.drawLine((layoutParams.rightMargin + right) - 4.0f, top + 4.0f, right + layoutParams.rightMargin, top, paintLy);
            }
            if (layoutParams.leftMargin > 0) {
                float left = view.getLeft();
                float top2 = view.getTop() + (view.getHeight() / 2.0f);
                canvas.drawLine(left, top2, left - layoutParams.leftMargin, top2, paintLy);
                canvas.drawLine((left - layoutParams.leftMargin) + 4.0f, top2 - 4.0f, left - layoutParams.leftMargin, top2, paintLy);
                canvas.drawLine((left - layoutParams.leftMargin) + 4.0f, top2 + 4.0f, left - layoutParams.leftMargin, top2, paintLy);
            }
            if (layoutParams.bottomMargin > 0) {
                float left2 = view.getLeft() + (view.getWidth() / 2.0f);
                float bottom = view.getBottom();
                canvas.drawLine(left2, bottom, left2, bottom + layoutParams.bottomMargin, paintLy);
                canvas.drawLine(left2 - 4.0f, (layoutParams.bottomMargin + bottom) - 4.0f, left2, bottom + layoutParams.bottomMargin, paintLy);
                canvas.drawLine(left2 + 4.0f, (layoutParams.bottomMargin + bottom) - 4.0f, left2, bottom + layoutParams.bottomMargin, paintLy);
            }
            if (layoutParams.topMargin > 0) {
                float left3 = view.getLeft() + (view.getWidth() / 2.0f);
                float top3 = view.getTop();
                canvas.drawLine(left3, top3, left3, top3 - layoutParams.topMargin, paintLy);
                canvas.drawLine(left3 - 4.0f, (top3 - layoutParams.topMargin) + 4.0f, left3, top3 - layoutParams.topMargin, paintLy);
                canvas.drawLine(left3 + 4.0f, (top3 - layoutParams.topMargin) + 4.0f, left3, top3 - layoutParams.topMargin, paintLy);
            }
            if (layoutParams.cxb) {
                if (this.cwU.getOrientation() == 0) {
                    float left4 = view.getLeft();
                    float top4 = view.getTop() + (view.getHeight() / 2.0f);
                    canvas.drawLine(left4, top4 - 6.0f, left4, top4 + 6.0f, paintLy2);
                } else {
                    float left5 = view.getLeft() + (view.getWidth() / 2.0f);
                    float top5 = view.getTop();
                    canvas.drawLine(left5 - 6.0f, top5, left5 + 6.0f, top5, paintLy2);
                }
            }
        }
    }

    private Paint ly(int i) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(2.0f);
        return paint;
    }

    public int getOrientation() {
        return this.cwU.getOrientation();
    }

    public void setOrientation(int i) {
        this.cwU.setOrientation(i);
        requestLayout();
    }

    public void setDebugDraw(boolean z) {
        this.cwU.setDebugDraw(z);
        invalidate();
    }

    public float getWeightDefault() {
        return this.cwU.getWeightDefault();
    }

    public void setWeightDefault(float f) {
        this.cwU.setWeightDefault(f);
        requestLayout();
    }

    public int getGravity() {
        return this.cwU.getGravity();
    }

    public void setGravity(int i) {
        this.cwU.setGravity(i);
        requestLayout();
    }

    @Override // android.view.View, android.view.ViewParent
    public int getLayoutDirection() {
        LayoutConfiguration layoutConfiguration = this.cwU;
        if (layoutConfiguration == null) {
            return 0;
        }
        return layoutConfiguration.getLayoutDirection();
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        this.cwU.setLayoutDirection(i);
        requestLayout();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public boolean cxb;
        private int cxc;
        private int cxd;
        private int cxe;
        private int cxf;

        @ViewDebug.ExportedProperty(mapping = {@ViewDebug.IntToString(from = 0, to = "NONE"), @ViewDebug.IntToString(from = 48, to = "TOP"), @ViewDebug.IntToString(from = 80, to = "BOTTOM"), @ViewDebug.IntToString(from = 8388611, to = "START"), @ViewDebug.IntToString(from = 8388613, to = "END"), @ViewDebug.IntToString(from = 3, to = "LEFT"), @ViewDebug.IntToString(from = 5, to = "RIGHT"), @ViewDebug.IntToString(from = 16, to = "CENTER_VERTICAL"), @ViewDebug.IntToString(from = 112, to = "FILL_VERTICAL"), @ViewDebug.IntToString(from = 1, to = "CENTER_HORIZONTAL"), @ViewDebug.IntToString(from = 7, to = "FILL_HORIZONTAL"), @ViewDebug.IntToString(from = 17, to = "CENTER"), @ViewDebug.IntToString(from = 119, to = "FILL")})
        public int gravity;
        private int length;
        private int thickness;
        public float weight;
        private int x;
        private int y;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.cxb = false;
            this.gravity = 0;
            this.weight = -1.0f;
            u(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.cxb = false;
            this.gravity = 0;
            this.weight = -1.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.cxb = false;
            this.gravity = 0;
            this.weight = -1.0f;
        }

        public boolean ahv() {
            return this.gravity != 0;
        }

        public boolean ahw() {
            return this.weight >= 0.0f;
        }

        private void u(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.host.a.j.FlowLayout_LayoutParams);
            try {
                this.cxb = typedArrayObtainStyledAttributes.getBoolean(com.ximalaya.ting.android.host.a.j.FlowLayout_LayoutParams_layout_newLine, false);
                this.gravity = typedArrayObtainStyledAttributes.getInt(com.ximalaya.ting.android.host.a.j.FlowLayout_LayoutParams_android_layout_gravity, 0);
                this.weight = typedArrayObtainStyledAttributes.getFloat(com.ximalaya.ting.android.host.a.j.FlowLayout_LayoutParams_layout_weight, -1.0f);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        void ca(int i, int i2) {
            this.x = i;
            this.y = i2;
        }

        int ahx() {
            return this.cxe;
        }

        void lz(int i) {
            this.cxe = i;
        }

        int getLength() {
            return this.length;
        }

        void setLength(int i) {
            this.length = i;
        }

        int getThickness() {
            return this.thickness;
        }

        void setThickness(int i) {
            this.thickness = i;
        }

        int ahy() {
            return this.cxf;
        }

        void lA(int i) {
            this.cxf = i;
        }

        int ahz() {
            return this.cxc;
        }

        int ahA() {
            return this.cxd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lB(int i) {
            if (i == 0) {
                this.cxc = this.leftMargin + this.rightMargin;
                this.cxd = this.topMargin + this.bottomMargin;
            } else {
                this.cxc = this.topMargin + this.bottomMargin;
                this.cxd = this.leftMargin + this.rightMargin;
            }
        }

        public void g(int i, View view) {
            if (view != null) {
                lB(i);
                if (i == 0) {
                    setLength(view.getMeasuredWidth());
                    setThickness(view.getMeasuredHeight());
                } else {
                    setLength(view.getMeasuredHeight());
                    setThickness(view.getMeasuredWidth());
                }
            }
        }
    }

    public static class b {
        private final LayoutConfiguration cwU;
        private int cxh;
        private int cxi;
        private int cxj;
        private int cxk;
        private int cxm;
        private int cxn;
        private final int maxLength;
        private final List<View> cxg = new ArrayList();
        private int cxl = 0;
        private int cxo = 0;

        public b(int i, LayoutConfiguration layoutConfiguration) {
            this.maxLength = i;
            this.cwU = layoutConfiguration;
        }

        public void addView(View view) {
            h(this.cxg.size(), view);
        }

        public LayoutConfiguration ahB() {
            return this.cwU;
        }

        public void h(int i, View view) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            this.cxg.add(i, view);
            this.cxh = this.cxj + layoutParams.getLength();
            this.cxj = this.cxh + layoutParams.ahz();
            this.cxn = this.cxi;
            int i2 = this.cxk;
            this.cxm = i2;
            this.cxk = Math.max(i2, layoutParams.getThickness() + layoutParams.ahA());
            this.cxi = Math.max(this.cxi, layoutParams.getThickness());
        }

        public boolean dq(View view) {
            int measuredHeight;
            if (this.cwU.getOrientation() == 0) {
                measuredHeight = view.getMeasuredWidth();
            } else {
                measuredHeight = view.getMeasuredHeight();
            }
            return this.cxj + measuredHeight <= this.maxLength;
        }

        public int ahC() {
            return this.maxLength - this.cxj;
        }

        public int ahD() {
            return this.cxl;
        }

        public int ahE() {
            return this.cxk;
        }

        public int ahF() {
            return this.cxh;
        }

        public int ahG() {
            return this.cxo;
        }

        public List<View> ahH() {
            return this.cxg;
        }

        public void setThickness(int i) {
            int i2 = this.cxk - this.cxi;
            this.cxk = i;
            this.cxi = i - i2;
        }

        public void setLength(int i) {
            int i2 = this.cxj - this.cxh;
            this.cxh = i;
            this.cxj = i + i2;
        }

        public void lC(int i) {
            this.cxl += i;
        }

        public void lD(int i) {
            this.cxo += i;
        }

        public View lE(int i) {
            LayoutParams layoutParams;
            if (i < 0 || this.cxg.size() <= i) {
                return null;
            }
            View viewRemove = this.cxg.remove(i);
            if (viewRemove != null && (layoutParams = (LayoutParams) viewRemove.getLayoutParams()) != null) {
                this.cxh = this.cxj - layoutParams.getLength();
                this.cxj = this.cxh - layoutParams.ahz();
                if (layoutParams.getThickness() + layoutParams.ahA() == this.cxk) {
                    this.cxk = this.cxm;
                }
                if (this.cxi == layoutParams.getThickness()) {
                    this.cxi = this.cxn;
                }
            }
            return viewRemove;
        }
    }

    public static class LayoutConfiguration {
        private int orientation = 0;
        private boolean cwZ = false;
        private float cxa = 0.0f;
        private int gravity = 8388659;
        private int layoutDirection = 0;

        public LayoutConfiguration(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.host.a.j.FlowLayout);
            try {
                setOrientation(typedArrayObtainStyledAttributes.getInteger(com.ximalaya.ting.android.host.a.j.FlowLayout_android_orientation, 0));
                setDebugDraw(typedArrayObtainStyledAttributes.getBoolean(com.ximalaya.ting.android.host.a.j.FlowLayout_debugDraw, false));
                setWeightDefault(typedArrayObtainStyledAttributes.getFloat(com.ximalaya.ting.android.host.a.j.FlowLayout_weightDefault, 0.0f));
                setGravity(typedArrayObtainStyledAttributes.getInteger(com.ximalaya.ting.android.host.a.j.FlowLayout_android_gravity, 0));
                setLayoutDirection(typedArrayObtainStyledAttributes.getInteger(com.ximalaya.ting.android.host.a.j.FlowLayout_layoutDirection, 0));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        public int getOrientation() {
            return this.orientation;
        }

        public void setOrientation(int i) {
            if (i == 1) {
                this.orientation = i;
            } else {
                this.orientation = 0;
            }
        }

        public boolean ahu() {
            return this.cwZ;
        }

        public void setDebugDraw(boolean z) {
            this.cwZ = z;
        }

        public float getWeightDefault() {
            return this.cxa;
        }

        public void setWeightDefault(float f) {
            this.cxa = Math.max(0.0f, f);
        }

        public int getGravity() {
            return this.gravity;
        }

        public void setGravity(int i) {
            if ((i & 7) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.gravity = i;
        }

        public int getLayoutDirection() {
            return this.layoutDirection;
        }

        public void setLayoutDirection(int i) {
            if (i == 1) {
                this.layoutDirection = i;
            } else {
                this.layoutDirection = 0;
            }
        }
    }
}
