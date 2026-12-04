package android.support.v7.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class s {
    private static final RectF agX = new RectF();
    private static ConcurrentHashMap<String, Method> agY = new ConcurrentHashMap<>();
    private int agZ = 0;
    private boolean aha = false;
    private float ahb = -1.0f;
    private float ahc = -1.0f;
    private float ahd = -1.0f;
    private int[] ahe = new int[0];
    private boolean ahf = false;
    private TextPaint ahg;
    private final Context mContext;
    private final TextView sA;

    s(TextView textView) {
        this.sA = textView;
        this.mContext = this.sA.getContext();
    }

    void a(AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.AppCompatTextView, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTextView_autoSizeTextType)) {
            this.agZ = typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTextView_autoSizeStepGranularity) ? typedArrayObtainStyledAttributes.getDimension(android.support.v7.a.a.j.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTextView_autoSizeMinTextSize) ? typedArrayObtainStyledAttributes.getDimension(android.support.v7.a.a.j.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTextView_autoSizeMaxTextSize) ? typedArrayObtainStyledAttributes.getDimension(android.support.v7.a.a.j.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTextView_autoSizePresetSizes) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            b(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (nb()) {
            if (this.agZ == 1) {
                if (!this.ahf) {
                    DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
                    if (dimension2 == -1.0f) {
                        dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                    }
                    if (dimension3 == -1.0f) {
                        dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                    }
                    if (dimension == -1.0f) {
                        dimension = 1.0f;
                    }
                    f(dimension2, dimension3, dimension);
                }
                mZ();
                return;
            }
            return;
        }
        this.agZ = 0;
    }

    void setAutoSizeTextTypeWithDefaults(int i) {
        if (nb()) {
            switch (i) {
                case 0:
                    na();
                    return;
                case 1:
                    DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
                    f(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                    if (mZ()) {
                        mW();
                        return;
                    }
                    return;
                default:
                    throw new IllegalArgumentException("Unknown auto-size text type: " + i);
            }
        }
    }

    void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (nb()) {
            DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
            f(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (mZ()) {
                mW();
            }
        }
    }

    void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) throws IllegalArgumentException {
        if (nb()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.ahe = j(iArrCopyOf);
                if (!mY()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.ahf = false;
            }
            if (mZ()) {
                mW();
            }
        }
    }

    int getAutoSizeTextType() {
        return this.agZ;
    }

    int getAutoSizeStepGranularity() {
        return Math.round(this.ahb);
    }

    int getAutoSizeMinTextSize() {
        return Math.round(this.ahc);
    }

    int getAutoSizeMaxTextSize() {
        return Math.round(this.ahd);
    }

    int[] getAutoSizeTextAvailableSizes() {
        return this.ahe;
    }

    private void b(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.ahe = j(iArr);
            mY();
        }
    }

    private boolean mY() {
        int length = this.ahe.length;
        this.ahf = length > 0;
        if (this.ahf) {
            this.agZ = 1;
            int[] iArr = this.ahe;
            this.ahc = iArr[0];
            this.ahd = iArr[length - 1];
            this.ahb = -1.0f;
        }
        return this.ahf;
    }

    private int[] j(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        return iArr2;
    }

    private void f(float f, float f2, float f3) throws IllegalArgumentException {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        }
        if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        }
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
        this.agZ = 1;
        this.ahc = f;
        this.ahd = f2;
        this.ahb = f3;
        this.ahf = false;
    }

    private boolean mZ() {
        if (nb() && this.agZ == 1) {
            if (!this.ahf || this.ahe.length == 0) {
                float fRound = Math.round(this.ahc);
                int i = 1;
                while (Math.round(this.ahb + fRound) <= Math.round(this.ahd)) {
                    i++;
                    fRound += this.ahb;
                }
                int[] iArr = new int[i];
                float f = this.ahc;
                for (int i2 = 0; i2 < i; i2++) {
                    iArr[i2] = Math.round(f);
                    f += this.ahb;
                }
                this.ahe = j(iArr);
            }
            this.aha = true;
        } else {
            this.aha = false;
        }
        return this.aha;
    }

    void mW() {
        if (mX()) {
            if (this.aha) {
                if (this.sA.getMeasuredHeight() <= 0 || this.sA.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = ((Boolean) a(this.sA, "getHorizontallyScrolling", false)).booleanValue() ? 1048576 : (this.sA.getMeasuredWidth() - this.sA.getTotalPaddingLeft()) - this.sA.getTotalPaddingRight();
                int height = (this.sA.getHeight() - this.sA.getCompoundPaddingBottom()) - this.sA.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                synchronized (agX) {
                    agX.setEmpty();
                    agX.right = measuredWidth;
                    agX.bottom = height;
                    float fA = a(agX);
                    if (fA != this.sA.getTextSize()) {
                        e(0, fA);
                    }
                }
            }
            this.aha = true;
        }
    }

    private void na() {
        this.agZ = 0;
        this.ahc = -1.0f;
        this.ahd = -1.0f;
        this.ahb = -1.0f;
        this.ahe = new int[0];
        this.aha = false;
    }

    void e(int i, float f) {
        Resources resources;
        Context context = this.mContext;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        R(TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    private void R(float f) {
        if (f != this.sA.getPaint().getTextSize()) {
            this.sA.getPaint().setTextSize(f);
            boolean zIsInLayout = Build.VERSION.SDK_INT >= 18 ? this.sA.isInLayout() : false;
            if (this.sA.getLayout() != null) {
                this.aha = false;
                try {
                    Method methodAk = ak("nullLayouts");
                    if (methodAk != null) {
                        methodAk.invoke(this.sA, new Object[0]);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (!zIsInLayout) {
                    this.sA.requestLayout();
                } else {
                    this.sA.forceLayout();
                }
                this.sA.invalidate();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private int a(RectF rectF) {
        int length = this.ahe.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i = length - 1;
        int i2 = 1;
        int i3 = 0;
        while (i2 <= i) {
            int i4 = (i2 + i) / 2;
            if (a(this.ahe[i4], rectF)) {
                int i5 = i4 + 1;
                i3 = i2;
                i2 = i5;
            } else {
                i3 = i4 - 1;
                i = i3;
            }
        }
        return this.ahe[i3];
    }

    private boolean a(int i, RectF rectF) {
        StaticLayout staticLayoutA;
        CharSequence transformation;
        CharSequence text = this.sA.getText();
        TransformationMethod transformationMethod = this.sA.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.sA)) != null) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.sA.getMaxLines() : -1;
        TextPaint textPaint = this.ahg;
        if (textPaint == null) {
            this.ahg = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.ahg.set(this.sA.getPaint());
        this.ahg.setTextSize(i);
        Layout.Alignment alignment = (Layout.Alignment) a(this.sA, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
        if (Build.VERSION.SDK_INT >= 23) {
            staticLayoutA = a(text, alignment, Math.round(rectF.right), maxLines);
        } else {
            staticLayoutA = a(text, alignment, Math.round(rectF.right));
        }
        return (maxLines == -1 || (staticLayoutA.getLineCount() <= maxLines && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == text.length())) && ((float) staticLayoutA.getHeight()) <= rectF.bottom;
    }

    private StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        TextDirectionHeuristic textDirectionHeuristic = (TextDirectionHeuristic) a(this.sA, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR);
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.ahg, i).setAlignment(alignment).setLineSpacing(this.sA.getLineSpacingExtra(), this.sA.getLineSpacingMultiplier()).setIncludePad(this.sA.getIncludeFontPadding()).setBreakStrategy(this.sA.getBreakStrategy()).setHyphenationFrequency(this.sA.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        return hyphenationFrequency.setMaxLines(i2).setTextDirection(textDirectionHeuristic).build();
    }

    private StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i) {
        float f;
        float fFloatValue;
        boolean zBooleanValue;
        if (Build.VERSION.SDK_INT >= 16) {
            float lineSpacingMultiplier = this.sA.getLineSpacingMultiplier();
            f = lineSpacingMultiplier;
            fFloatValue = this.sA.getLineSpacingExtra();
            zBooleanValue = this.sA.getIncludeFontPadding();
        } else {
            float fFloatValue2 = ((Float) a(this.sA, "getLineSpacingMultiplier", Float.valueOf(1.0f))).floatValue();
            f = fFloatValue2;
            fFloatValue = ((Float) a(this.sA, "getLineSpacingExtra", Float.valueOf(0.0f))).floatValue();
            zBooleanValue = ((Boolean) a(this.sA, "getIncludeFontPadding", true)).booleanValue();
        }
        return new StaticLayout(charSequence, this.ahg, i, alignment, f, fFloatValue, zBooleanValue);
    }

    private <T> T a(Object obj, String str, T t) {
        try {
            return (T) ak(str).invoke(obj, new Object[0]);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return t;
        }
    }

    private Method ak(String str) {
        try {
            Method declaredMethod = agY.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                agY.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    boolean mX() {
        return nb() && this.agZ != 0;
    }

    private boolean nb() {
        return !(this.sA instanceof AppCompatEditText);
    }
}
