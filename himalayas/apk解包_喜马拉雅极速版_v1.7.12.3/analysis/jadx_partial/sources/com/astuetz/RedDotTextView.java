package com.astuetz;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class RedDotTextView extends TextView {
    private String defaultRedDotHint;
    private GradientDrawable drawable;
    private int lastMarginLeft;
    private int lastMarginRight;
    private int lastPaddingLeft;
    private int lastPaddingRight;
    private int leftMargin;
    private String numPoint;
    private Rect rect;
    public boolean redDotForceUpdateRect;
    private int redDotHintPadding;
    private Paint redDotHintPaint;
    private int redDotSize;
    private int retDotHintNum;
    private boolean showRedDot;
    private int solidSize;
    private int strokeSize;
    private int topMargin;

    public RedDotTextView(Context context) {
        super(context);
        this.drawable = new GradientDrawable();
        this.rect = new Rect();
        this.lastPaddingLeft = -1;
        this.lastPaddingRight = -1;
        this.lastMarginLeft = -1;
        this.lastMarginRight = -1;
        this.retDotHintNum = -1;
        this.numPoint = "...";
        this.defaultRedDotHint = this.numPoint;
    }

    public RedDotTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.drawable = new GradientDrawable();
        this.rect = new Rect();
        this.lastPaddingLeft = -1;
        this.lastPaddingRight = -1;
        this.lastMarginLeft = -1;
        this.lastMarginRight = -1;
        this.retDotHintNum = -1;
        this.numPoint = "...";
        this.defaultRedDotHint = this.numPoint;
    }

    public RedDotTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.drawable = new GradientDrawable();
        this.rect = new Rect();
        this.lastPaddingLeft = -1;
        this.lastPaddingRight = -1;
        this.lastMarginLeft = -1;
        this.lastMarginRight = -1;
        this.retDotHintNum = -1;
        this.numPoint = "...";
        this.defaultRedDotHint = this.numPoint;
    }

    public void showRedDot() {
        this.showRedDot = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cast(getLayoutParams(), ViewGroup.MarginLayoutParams.class);
        if (marginLayoutParams != null) {
            this.lastMarginLeft = marginLayoutParams.leftMargin;
            this.lastMarginRight = marginLayoutParams.rightMargin;
        }
        this.lastPaddingLeft = getPaddingLeft();
        this.lastPaddingRight = getPaddingRight();
        postInvalidate();
    }

    public void showRedDot(int i) {
        this.retDotHintNum = i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cast(getLayoutParams(), ViewGroup.MarginLayoutParams.class);
        if (marginLayoutParams != null) {
            this.lastMarginLeft = marginLayoutParams.leftMargin;
            this.lastMarginRight = marginLayoutParams.rightMargin;
        }
        this.lastPaddingLeft = getPaddingLeft();
        this.lastPaddingRight = getPaddingRight();
        postInvalidate();
    }

    public void hideRedDot() {
        int i;
        int i2;
        this.showRedDot = false;
        this.retDotHintNum = -1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cast(getLayoutParams(), ViewGroup.MarginLayoutParams.class);
        int i3 = this.lastMarginLeft;
        if (i3 >= 0 && (i2 = this.lastMarginRight) >= 0 && marginLayoutParams != null) {
            marginLayoutParams.leftMargin = i3;
            marginLayoutParams.rightMargin = i2;
            this.lastMarginRight = -1;
            this.lastMarginLeft = -1;
        }
        if (this.lastPaddingRight >= 0 && (i = this.lastPaddingLeft) >= 0) {
            setPadding(i, getPaddingTop(), this.lastPaddingRight, getPaddingBottom());
            this.lastPaddingRight = -1;
            this.lastPaddingLeft = -1;
        }
        Rect rect = this.rect;
        rect.bottom = 0;
        rect.top = 0;
        rect.right = 0;
        rect.left = 0;
        postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T cast(Object obj, Class<?> cls) {
        if (obj == 0 || !cls.isInstance(obj)) {
            return null;
        }
        return obj;
    }

    public void setRedDot(int i, int i2, int i3, int i4) {
        this.solidSize = i;
        this.strokeSize = i3;
        this.redDotSize = i + i3;
        this.drawable = new GradientDrawable();
        this.drawable.setSize(i, i);
        this.drawable.setColor(i2);
        this.drawable.setStroke(i3, i4);
    }

    public void setRedDotHintPaint(int i, int i2) {
        this.redDotHintPaint = new Paint();
        this.redDotHintPaint.setTextSize(i);
        this.redDotHintPaint.setColor(i2);
        this.redDotHintPaint.setAntiAlias(true);
    }

    public int getRedDotHintPadding() {
        return this.redDotHintPadding;
    }

    public void setRedDotHintPadding(int i) {
        this.redDotHintPadding = i;
    }

    public int getLeftMargin() {
        return this.leftMargin;
    }

    public void setLeftMargin(int i) {
        this.leftMargin = i;
    }

    public int getTopMargin() {
        return this.topMargin;
    }

    public void setTopMargin(int i) {
        this.topMargin = i;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.showRedDot) {
            drawRedDot(canvas);
        } else {
            int i = this.retDotHintNum;
            if (i > 0) {
                drawRedDotNumText(canvas, i <= 99 ? String.valueOf(i) : this.defaultRedDotHint);
            }
        }
        super.onDraw(canvas);
    }

    private void drawRedDotNumText(Canvas canvas, String str) {
        int iWidth;
        int iHeight;
        int i;
        int i2;
        int i3;
        int i4;
        if (TextUtils.isEmpty(str) || this.redDotHintPaint == null) {
            return;
        }
        if (this.redDotForceUpdateRect || this.rect.isEmpty()) {
            Drawable background = getBackground();
            if (background != null && !(background instanceof BitmapDrawable)) {
                background = null;
            }
            int intrinsicWidth = background != null ? background.getIntrinsicWidth() : 0;
            int intrinsicHeight = background != null ? background.getIntrinsicHeight() : 0;
            CharSequence text = getText();
            if (getLayout() != null) {
                iWidth = (int) getLayout().getLineWidth(0);
                iHeight = getLayout().getHeight();
            } else if (TextUtils.isEmpty(text)) {
                iWidth = 0;
                iHeight = 0;
            } else {
                getPaint().getTextBounds((String) getText(), 0, getText().length(), this.rect);
                iWidth = this.rect.width();
                iHeight = this.rect.height();
            }
            int iMax = Math.max(intrinsicWidth, iWidth);
            int iMax2 = Math.max(intrinsicHeight, iHeight);
            measureRedDotTextRect(str, this.rect);
            int i5 = this.rect.right - this.rect.left;
            int i6 = this.rect.bottom - this.rect.top;
            if (str.length() == 1) {
                i2 = i6 + (this.redDotHintPadding * 2);
                this.drawable.setShape(1);
                i = i2;
            } else {
                int i7 = this.redDotHintPadding;
                i = i5 + (i7 * 2);
                i2 = i6 + (i7 * 2);
                this.drawable.setShape(0);
                this.drawable.setCornerRadius(i2 / 2.0f);
            }
            int iFloor = (int) Math.floor((getWidth() / 2.0f) + (iMax / 2.0f) + this.leftMargin);
            int iFloor2 = (int) Math.floor((((getHeight() / 2.0f) - (iMax2 / 2.0f)) - i2) + this.topMargin);
            if (iFloor2 < 0) {
                double height = getHeight();
                Double.isNaN(height);
                double d = i2;
                Double.isNaN(d);
                iFloor2 = (int) Math.floor((height / 2.0d) - d);
                if (iFloor2 <= 0) {
                    iFloor2 = 0;
                }
            }
            int i8 = iFloor + i;
            int i9 = i2 + iFloor2;
            this.rect.set(iFloor, iFloor2, i8, i9);
            if (i8 > getWidth()) {
                int width = i8 - getWidth();
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams != null && layoutParams.width == -2) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cast(layoutParams, ViewGroup.MarginLayoutParams.class);
                    if (marginLayoutParams != null && (i3 = this.lastMarginLeft) > width && (i4 = this.lastMarginRight) > width) {
                        marginLayoutParams.leftMargin = i3 - width;
                        marginLayoutParams.rightMargin = i4 - width;
                    }
                    setPadding(this.lastPaddingLeft + width, getPaddingTop(), this.lastPaddingRight + width, getPaddingBottom());
                } else {
                    this.rect.set(getRight() - i, iFloor2, getRight(), i9);
                }
            }
            this.rect.left += getScrollX();
            this.rect.right += getScrollX();
            this.rect.top += getScrollY();
            this.rect.bottom += getScrollY();
        }
        this.drawable.setBounds(this.rect);
        this.drawable.draw(canvas);
        if (str.equals(this.numPoint)) {
            this.redDotHintPaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(str, this.rect.left + ((this.rect.right - this.rect.left) / 2.0f), this.rect.bottom - ((this.rect.bottom - this.rect.top) / 2.0f), this.redDotHintPaint);
        } else {
            this.redDotHintPaint.setTextAlign(Paint.Align.CENTER);
            Paint.FontMetricsInt fontMetricsInt = this.redDotHintPaint.getFontMetricsInt();
            canvas.drawText(str, this.rect.centerX(), (((this.rect.bottom + this.rect.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / 2, this.redDotHintPaint);
        }
    }

    private void measureRedDotTextRect(String str, Rect rect) {
        if (this.redDotHintPaint == null) {
            return;
        }
        if (str.equals(this.numPoint)) {
            str = String.valueOf((this.numPoint.length() - 1) * 10);
        }
        this.redDotHintPaint.getTextBounds(str, 0, str.length(), rect);
    }

    private void drawRedDot(Canvas canvas) {
        int iWidth;
        int iHeight;
        int i;
        int i2;
        Drawable background = getBackground();
        if (this.redDotForceUpdateRect || this.rect.isEmpty()) {
            if (background != null && !(background instanceof BitmapDrawable)) {
                background = null;
            }
            int intrinsicWidth = background != null ? background.getIntrinsicWidth() : 0;
            int intrinsicHeight = background != null ? background.getIntrinsicHeight() : 0;
            CharSequence text = getText();
            if (getLayout() != null) {
                iWidth = (int) getLayout().getLineWidth(0);
                iHeight = getLayout().getHeight();
            } else if (TextUtils.isEmpty(text)) {
                iWidth = 0;
                iHeight = 0;
            } else {
                getPaint().getTextBounds((String) getText(), 0, getText().length(), this.rect);
                iWidth = this.rect.width();
                iHeight = this.rect.height();
            }
            int iMax = Math.max(intrinsicWidth, iWidth);
            int iMax2 = Math.max(intrinsicHeight, iHeight);
            int iFloor = (int) Math.floor((getWidth() / 2.0f) + (iMax / 2.0f) + this.leftMargin);
            int iFloor2 = (int) Math.floor((((getHeight() / 2.0f) - (iMax2 / 2.0f)) - this.redDotSize) + this.topMargin);
            if (iFloor2 < 0) {
                double height = getHeight();
                Double.isNaN(height);
                double d = this.redDotSize;
                Double.isNaN(d);
                iFloor2 = (int) Math.floor((height / 2.0d) - d);
                if (iFloor2 <= 0) {
                    iFloor2 = 0;
                }
            }
            Rect rect = this.rect;
            int i3 = this.redDotSize;
            rect.set(iFloor, iFloor2, iFloor + i3, i3 + iFloor2);
            if (this.redDotSize + iFloor > getWidth()) {
                int width = (iFloor + this.redDotSize) - getWidth();
                if (getLayoutParams() != null && getLayoutParams().width == -2) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cast(getLayoutParams(), ViewGroup.MarginLayoutParams.class);
                    if (marginLayoutParams != null && (i = this.lastMarginLeft) > width && (i2 = this.lastMarginRight) > width) {
                        marginLayoutParams.leftMargin = i - width;
                        marginLayoutParams.rightMargin = i2 - width;
                    }
                    setPadding(this.lastPaddingLeft + width, getPaddingTop(), this.lastPaddingRight + width, getPaddingBottom());
                } else {
                    this.rect.set(getRight() - this.redDotSize, iFloor2, getRight(), this.redDotSize + iFloor2);
                }
            }
            this.rect.left += getScrollX();
            this.rect.right += getScrollX();
            this.rect.top += getScrollY();
            this.rect.bottom += getScrollY();
        }
        this.drawable.setBounds(this.rect);
        this.drawable.setShape(1);
        this.drawable.draw(canvas);
    }
}
