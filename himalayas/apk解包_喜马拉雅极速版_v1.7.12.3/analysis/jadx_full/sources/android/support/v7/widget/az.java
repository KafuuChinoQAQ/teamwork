package android.support.v7.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
class az {
    private static final ThreadLocal<TypedValue> XM = new ThreadLocal<>();
    static final int[] mq = {-16842910};
    static final int[] FOCUSED_STATE_SET = {R.attr.state_focused};
    static final int[] arJ = {R.attr.state_activated};
    static final int[] PRESSED_STATE_SET = {R.attr.state_pressed};
    static final int[] ka = {R.attr.state_checked};
    static final int[] SELECTED_STATE_SET = {R.attr.state_selected};
    static final int[] arK = {-16842919, -16842908};
    static final int[] EMPTY_STATE_SET = new int[0];
    private static final int[] arL = new int[1];

    public static int y(Context context, int i) {
        int[] iArr = arL;
        iArr[0] = i;
        be beVarA = be.a(context, (AttributeSet) null, iArr);
        try {
            return beVarA.getColor(0, 0);
        } finally {
            beVarA.recycle();
        }
    }

    public static ColorStateList z(Context context, int i) {
        int[] iArr = arL;
        iArr[0] = i;
        be beVarA = be.a(context, (AttributeSet) null, iArr);
        try {
            return beVarA.getColorStateList(0);
        } finally {
            beVarA.recycle();
        }
    }

    public static int A(Context context, int i) {
        ColorStateList colorStateListZ = z(context, i);
        if (colorStateListZ != null && colorStateListZ.isStateful()) {
            return colorStateListZ.getColorForState(mq, colorStateListZ.getDefaultColor());
        }
        TypedValue typedValueJW = jW();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueJW, true);
        return a(context, i, typedValueJW.getFloat());
    }

    private static TypedValue jW() {
        TypedValue typedValue = XM.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        XM.set(typedValue2);
        return typedValue2;
    }

    static int a(Context context, int i, float f) {
        int iY = y(context, i);
        return android.support.v4.a.a.C(iY, Math.round(Color.alpha(iY) * f));
    }
}
