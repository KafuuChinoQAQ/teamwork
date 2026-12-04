package com.ximalaya.ting.android.host.view.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class AdaptiveTextView extends TextView {
    private Paint cDO;
    private float cDP;
    protected int maxLines;

    public AdaptiveTextView(Context context) {
        super(context);
        this.maxLines = 1;
    }

    public AdaptiveTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.maxLines = 1;
    }

    private void t(String str, int i) {
        if (i > 0) {
            this.cDO = new Paint();
            this.cDO.set(getPaint());
            int paddingLeft = ((i - getPaddingLeft()) - getPaddingRight()) - getCompoundDrawablePadding();
            Rect rect = new Rect();
            this.cDO.getTextBounds(str, 0, str.length(), rect);
            this.cDP = getTextSize();
            for (int iWidth = rect.width(); iWidth > paddingLeft; iWidth = rect.width()) {
                this.cDP -= 1.0f;
                this.cDO.setTextSize(this.cDP);
                this.cDO.getTextBounds(str, 0, str.length(), rect);
            }
        }
        setTextSize(0, this.cDP);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        t(getText().toString(), getWidth());
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        this.maxLines = i;
    }
}
