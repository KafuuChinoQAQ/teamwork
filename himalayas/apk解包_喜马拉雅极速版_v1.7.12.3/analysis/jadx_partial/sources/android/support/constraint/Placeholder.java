package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public class Placeholder extends View {
    private int eJ;
    private View eK;
    private int eL;

    public Placeholder(Context context) {
        super(context);
        this.eJ = -1;
        this.eK = null;
        this.eL = 4;
        b(null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.eJ = -1;
        this.eK = null;
        this.eL = 4;
        b(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.eJ = -1;
        this.eK = null;
        this.eL = 4;
        b(attributeSet);
    }

    private void b(AttributeSet attributeSet) {
        super.setVisibility(this.eL);
        this.eJ = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.C0005b.ConstraintLayout_placeholder);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == b.C0005b.ConstraintLayout_placeholder_content) {
                    this.eJ = typedArrayObtainStyledAttributes.getResourceId(index, this.eJ);
                } else if (index == b.C0005b.ConstraintLayout_placeholder_emptyVisibility) {
                    this.eL = typedArrayObtainStyledAttributes.getInt(index, this.eL);
                }
            }
        }
    }

    public void setEmptyVisibility(int i) {
        this.eL = i;
    }

    public int getEmptyVisibility() {
        return this.eL;
    }

    public View getContent() {
        return this.eK;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM);
            Paint paint = new Paint();
            paint.setARGB(255, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.ROM_NOT_ENOUGH);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void a(ConstraintLayout constraintLayout) {
        if (this.eJ == -1 && !isInEditMode()) {
            setVisibility(this.eL);
        }
        this.eK = constraintLayout.findViewById(this.eJ);
        View view = this.eK;
        if (view != null) {
            ((ConstraintLayout.LayoutParams) view.getLayoutParams()).dO = true;
            this.eK.setVisibility(0);
            setVisibility(0);
        }
    }

    public void setContentId(int i) {
        View viewFindViewById;
        if (this.eJ == i) {
            return;
        }
        View view = this.eK;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.eK.getLayoutParams()).dO = false;
            this.eK = null;
        }
        this.eJ = i;
        if (i == -1 || (viewFindViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void c(ConstraintLayout constraintLayout) {
        if (this.eK == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.eK.getLayoutParams();
        layoutParams2.dZ.setVisibility(0);
        layoutParams.dZ.setWidth(layoutParams2.dZ.getWidth());
        layoutParams.dZ.setHeight(layoutParams2.dZ.getHeight());
        layoutParams2.dZ.setVisibility(8);
    }
}
