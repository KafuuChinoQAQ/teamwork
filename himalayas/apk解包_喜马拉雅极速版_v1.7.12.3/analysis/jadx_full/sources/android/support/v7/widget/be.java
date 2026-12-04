package android.support.v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class be {
    private TypedValue agg;
    private final TypedArray arS;
    private final Context mContext;

    public static be a(Context context, AttributeSet attributeSet, int[] iArr) {
        return new be(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static be a(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new be(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static be a(Context context, int i, int[] iArr) {
        return new be(context, context.obtainStyledAttributes(i, iArr));
    }

    private be(Context context, TypedArray typedArray) {
        this.mContext = context;
        this.arS = typedArray;
    }

    public Drawable getDrawable(int i) {
        int resourceId;
        if (this.arS.hasValue(i) && (resourceId = this.arS.getResourceId(i, 0)) != 0) {
            return android.support.v7.c.a.b.k(this.mContext, resourceId);
        }
        return this.arS.getDrawable(i);
    }

    public Drawable eS(int i) {
        int resourceId;
        if (!this.arS.hasValue(i) || (resourceId = this.arS.getResourceId(i, 0)) == 0) {
            return null;
        }
        return k.mP().b(this.mContext, resourceId, true);
    }

    public Typeface a(int i, int i2, android.support.v4.content.a.b.a aVar) {
        int resourceId = this.arS.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.agg == null) {
            this.agg = new TypedValue();
        }
        return android.support.v4.content.a.b.a(this.mContext, resourceId, this.agg, i2, aVar);
    }

    public CharSequence getText(int i) {
        return this.arS.getText(i);
    }

    public String getString(int i) {
        return this.arS.getString(i);
    }

    public boolean getBoolean(int i, boolean z) {
        return this.arS.getBoolean(i, z);
    }

    public int getInt(int i, int i2) {
        return this.arS.getInt(i, i2);
    }

    public float getFloat(int i, float f) {
        return this.arS.getFloat(i, f);
    }

    public int getColor(int i, int i2) {
        return this.arS.getColor(i, i2);
    }

    public ColorStateList getColorStateList(int i) {
        int resourceId;
        ColorStateList colorStateListL;
        return (!this.arS.hasValue(i) || (resourceId = this.arS.getResourceId(i, 0)) == 0 || (colorStateListL = android.support.v7.c.a.b.l(this.mContext, resourceId)) == null) ? this.arS.getColorStateList(i) : colorStateListL;
    }

    public int getInteger(int i, int i2) {
        return this.arS.getInteger(i, i2);
    }

    public int getDimensionPixelOffset(int i, int i2) {
        return this.arS.getDimensionPixelOffset(i, i2);
    }

    public int getDimensionPixelSize(int i, int i2) {
        return this.arS.getDimensionPixelSize(i, i2);
    }

    public int getLayoutDimension(int i, int i2) {
        return this.arS.getLayoutDimension(i, i2);
    }

    public int getResourceId(int i, int i2) {
        return this.arS.getResourceId(i, i2);
    }

    public CharSequence[] getTextArray(int i) {
        return this.arS.getTextArray(i);
    }

    public boolean hasValue(int i) {
        return this.arS.hasValue(i);
    }

    public void recycle() {
        this.arS.recycle();
    }
}
