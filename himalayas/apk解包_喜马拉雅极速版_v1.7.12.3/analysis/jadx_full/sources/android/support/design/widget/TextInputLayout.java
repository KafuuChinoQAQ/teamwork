package android.support.design.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.AbsSavedState;
import android.support.v4.view.t;
import android.support.v4.widget.Space;
import android.support.v7.widget.AppCompatTextView;
import android.support.v7.widget.ad;
import android.support.v7.widget.be;
import android.support.v7.widget.bp;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AccelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements bp {
    private final Rect ou;
    final g ov;
    private ValueAnimator rg;
    private final FrameLayout sF;
    EditText sG;
    private CharSequence sH;
    private boolean sI;
    private CharSequence sJ;
    private Paint sK;
    private LinearLayout sL;
    private int sM;
    private Typeface sN;
    private boolean sO;
    TextView sP;
    private int sQ;
    private boolean sR;
    private CharSequence sS;
    boolean sT;
    private TextView sU;
    private int sV;
    private int sW;
    private int sX;
    private boolean sY;
    private boolean sZ;
    private Drawable ta;
    private CharSequence tb;
    private CheckableImageButton tc;
    private boolean td;
    private Drawable te;
    private Drawable tf;
    private ColorStateList tg;
    private boolean th;
    private PorterDuff.Mode ti;
    private boolean tj;
    private ColorStateList tk;
    private ColorStateList tl;
    private boolean tm;
    private boolean tn;
    private boolean tp;
    private boolean tq;
    private boolean tr;

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.ou = new Rect();
        this.ov = new g(this);
        p.E(context);
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        this.sF = new FrameLayout(context);
        this.sF.setAddStatesFromChildren(true);
        addView(this.sF);
        this.ov.a(android.support.design.widget.a.lx);
        this.ov.b(new AccelerateInterpolator());
        this.ov.ao(8388659);
        be beVarA = be.a(context, attributeSet, android.support.design.a.k.TextInputLayout, i, android.support.design.a.j.Widget_Design_TextInputLayout);
        this.sI = beVarA.getBoolean(android.support.design.a.k.TextInputLayout_hintEnabled, true);
        setHint(beVarA.getText(android.support.design.a.k.TextInputLayout_android_hint));
        this.tn = beVarA.getBoolean(android.support.design.a.k.TextInputLayout_hintAnimationEnabled, true);
        if (beVarA.hasValue(android.support.design.a.k.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateList = beVarA.getColorStateList(android.support.design.a.k.TextInputLayout_android_textColorHint);
            this.tl = colorStateList;
            this.tk = colorStateList;
        }
        if (beVarA.getResourceId(android.support.design.a.k.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(beVarA.getResourceId(android.support.design.a.k.TextInputLayout_hintTextAppearance, 0));
        }
        this.sQ = beVarA.getResourceId(android.support.design.a.k.TextInputLayout_errorTextAppearance, 0);
        boolean z = beVarA.getBoolean(android.support.design.a.k.TextInputLayout_errorEnabled, false);
        boolean z2 = beVarA.getBoolean(android.support.design.a.k.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(beVarA.getInt(android.support.design.a.k.TextInputLayout_counterMaxLength, -1));
        this.sW = beVarA.getResourceId(android.support.design.a.k.TextInputLayout_counterTextAppearance, 0);
        this.sX = beVarA.getResourceId(android.support.design.a.k.TextInputLayout_counterOverflowTextAppearance, 0);
        this.sZ = beVarA.getBoolean(android.support.design.a.k.TextInputLayout_passwordToggleEnabled, false);
        this.ta = beVarA.getDrawable(android.support.design.a.k.TextInputLayout_passwordToggleDrawable);
        this.tb = beVarA.getText(android.support.design.a.k.TextInputLayout_passwordToggleContentDescription);
        if (beVarA.hasValue(android.support.design.a.k.TextInputLayout_passwordToggleTint)) {
            this.th = true;
            this.tg = beVarA.getColorStateList(android.support.design.a.k.TextInputLayout_passwordToggleTint);
        }
        if (beVarA.hasValue(android.support.design.a.k.TextInputLayout_passwordToggleTintMode)) {
            this.tj = true;
            this.ti = r.a(beVarA.getInt(android.support.design.a.k.TextInputLayout_passwordToggleTintMode, -1), null);
        }
        beVarA.recycle();
        setErrorEnabled(z);
        setCounterEnabled(z2);
        dW();
        if (t.ak(this) == 0) {
            t.r(this, 1);
        }
        t.a(this, new a());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.sF.addView(view, layoutParams2);
            this.sF.setLayoutParams(layoutParams);
            dP();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    public void setTypeface(Typeface typeface) {
        Typeface typeface2 = this.sN;
        if ((typeface2 == null || typeface2.equals(typeface)) && (this.sN != null || typeface == null)) {
            return;
        }
        this.sN = typeface;
        this.ov.c(typeface);
        TextView textView = this.sU;
        if (textView != null) {
            textView.setTypeface(typeface);
        }
        TextView textView2 = this.sP;
        if (textView2 != null) {
            textView2.setTypeface(typeface);
        }
    }

    public Typeface getTypeface() {
        return this.sN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText;
        if (this.sH == null || (editText = this.sG) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        CharSequence hint = editText.getHint();
        this.sG.setHint(this.sH);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.sG.setHint(hint);
        }
    }

    private void setEditText(EditText editText) {
        if (this.sG != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (!(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.sG = editText;
        if (!dU()) {
            this.ov.c(this.sG.getTypeface());
        }
        this.ov.j(this.sG.getTextSize());
        int gravity = this.sG.getGravity();
        this.ov.ao((gravity & (-113)) | 48);
        this.ov.an(gravity);
        this.sG.addTextChangedListener(new TextWatcher() { // from class: android.support.design.widget.TextInputLayout.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                TextInputLayout textInputLayout = TextInputLayout.this;
                textInputLayout.A(!textInputLayout.tr);
                if (TextInputLayout.this.sT) {
                    TextInputLayout.this.aO(editable.length());
                }
            }
        });
        if (this.tk == null) {
            this.tk = this.sG.getHintTextColors();
        }
        if (this.sI && TextUtils.isEmpty(this.sJ)) {
            this.sH = this.sG.getHint();
            setHint(this.sH);
            this.sG.setHint((CharSequence) null);
        }
        if (this.sU != null) {
            aO(this.sG.getText().length());
        }
        if (this.sL != null) {
            dQ();
        }
        dT();
        d(false, true);
    }

    private void dP() {
        int i;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.sF.getLayoutParams();
        if (this.sI) {
            if (this.sK == null) {
                this.sK = new Paint();
            }
            this.sK.setTypeface(this.ov.cB());
            this.sK.setTextSize(this.ov.cE());
            i = (int) (-this.sK.ascent());
        } else {
            i = 0;
        }
        if (i != layoutParams.topMargin) {
            layoutParams.topMargin = i;
            this.sF.requestLayout();
        }
    }

    void A(boolean z) {
        d(z, false);
    }

    void d(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.sG;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        boolean zB = b(getDrawableState(), R.attr.state_focused);
        boolean zIsEmpty = true ^ TextUtils.isEmpty(getError());
        ColorStateList colorStateList2 = this.tk;
        if (colorStateList2 != null) {
            this.ov.c(colorStateList2);
        }
        if (zIsEnabled && this.sY && (textView = this.sU) != null) {
            this.ov.b(textView.getTextColors());
        } else if (zIsEnabled && zB && (colorStateList = this.tl) != null) {
            this.ov.b(colorStateList);
        } else {
            ColorStateList colorStateList3 = this.tk;
            if (colorStateList3 != null) {
                this.ov.b(colorStateList3);
            }
        }
        if (z3 || (isEnabled() && (zB || zIsEmpty))) {
            if (z2 || this.tm) {
                C(z);
                return;
            }
            return;
        }
        if (z2 || !this.tm) {
            D(z);
        }
    }

    public EditText getEditText() {
        return this.sG;
    }

    public void setHint(CharSequence charSequence) {
        if (this.sI) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        this.sJ = charSequence;
        this.ov.setText(charSequence);
    }

    @Override // android.support.v7.widget.bp
    public CharSequence getHint() {
        if (this.sI) {
            return this.sJ;
        }
        return null;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.sI) {
            this.sI = z;
            CharSequence hint = this.sG.getHint();
            if (!this.sI) {
                if (!TextUtils.isEmpty(this.sJ) && TextUtils.isEmpty(hint)) {
                    this.sG.setHint(this.sJ);
                }
                setHintInternal(null);
            } else if (!TextUtils.isEmpty(hint)) {
                if (TextUtils.isEmpty(this.sJ)) {
                    setHint(hint);
                }
                this.sG.setHint((CharSequence) null);
            }
            if (this.sG != null) {
                dP();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        this.ov.ap(i);
        this.tl = this.ov.cM();
        if (this.sG != null) {
            A(false);
            dP();
        }
    }

    private void a(TextView textView, int i) {
        if (this.sL == null) {
            this.sL = new LinearLayout(getContext());
            this.sL.setOrientation(0);
            addView(this.sL, -1, -2);
            this.sL.addView(new Space(getContext()), new LinearLayout.LayoutParams(0, 0, 1.0f));
            if (this.sG != null) {
                dQ();
            }
        }
        this.sL.setVisibility(0);
        this.sL.addView(textView, i);
        this.sM++;
    }

    private void dQ() {
        t.h(this.sL, t.an(this.sG), 0, t.ao(this.sG), this.sG.getPaddingBottom());
    }

    private void a(TextView textView) {
        LinearLayout linearLayout = this.sL;
        if (linearLayout != null) {
            linearLayout.removeView(textView);
            int i = this.sM - 1;
            this.sM = i;
            if (i == 0) {
                this.sL.setVisibility(8);
            }
        }
    }

    public void setErrorEnabled(boolean z) {
        boolean z2;
        if (this.sO != z) {
            TextView textView = this.sP;
            if (textView != null) {
                textView.animate().cancel();
            }
            if (z) {
                this.sP = new AppCompatTextView(getContext());
                this.sP.setId(android.support.design.a.f.textinput_error);
                Typeface typeface = this.sN;
                if (typeface != null) {
                    this.sP.setTypeface(typeface);
                }
                try {
                    android.support.v4.widget.m.b(this.sP, this.sQ);
                    z2 = Build.VERSION.SDK_INT >= 23 && this.sP.getTextColors().getDefaultColor() == -65281;
                } catch (Exception unused) {
                    z2 = true;
                }
                if (z2) {
                    android.support.v4.widget.m.b(this.sP, android.support.v7.a.a.i.TextAppearance_AppCompat_Caption);
                    this.sP.setTextColor(android.support.v4.content.a.m(getContext(), android.support.v7.a.a.c.error_color_material));
                }
                this.sP.setVisibility(4);
                t.s(this.sP, 1);
                a(this.sP, 0);
            } else {
                this.sR = false;
                dR();
                a(this.sP);
                this.sP = null;
            }
            this.sO = z;
        }
    }

    public void setErrorTextAppearance(int i) {
        this.sQ = i;
        TextView textView = this.sP;
        if (textView != null) {
            android.support.v4.widget.m.b(textView, i);
        }
    }

    public void setError(CharSequence charSequence) {
        TextView textView;
        a(charSequence, t.aE(this) && isEnabled() && ((textView = this.sP) == null || !TextUtils.equals(textView.getText(), charSequence)));
    }

    private void a(final CharSequence charSequence, boolean z) {
        this.sS = charSequence;
        if (!this.sO) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        this.sR = !TextUtils.isEmpty(charSequence);
        this.sP.animate().cancel();
        if (this.sR) {
            this.sP.setText(charSequence);
            this.sP.setVisibility(0);
            if (z) {
                if (this.sP.getAlpha() == 1.0f) {
                    this.sP.setAlpha(0.0f);
                }
                this.sP.animate().alpha(1.0f).setDuration(200L).setInterpolator(android.support.design.widget.a.lz).setListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.TextInputLayout.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        TextInputLayout.this.sP.setVisibility(0);
                    }
                }).start();
            } else {
                this.sP.setAlpha(1.0f);
            }
        } else if (this.sP.getVisibility() == 0) {
            if (z) {
                this.sP.animate().alpha(0.0f).setDuration(200L).setInterpolator(android.support.design.widget.a.ly).setListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.TextInputLayout.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        TextInputLayout.this.sP.setText(charSequence);
                        TextInputLayout.this.sP.setVisibility(4);
                    }
                }).start();
            } else {
                this.sP.setText(charSequence);
                this.sP.setVisibility(4);
            }
        }
        dR();
        A(z);
    }

    public void setCounterEnabled(boolean z) {
        if (this.sT != z) {
            if (z) {
                this.sU = new AppCompatTextView(getContext());
                this.sU.setId(android.support.design.a.f.textinput_counter);
                Typeface typeface = this.sN;
                if (typeface != null) {
                    this.sU.setTypeface(typeface);
                }
                this.sU.setMaxLines(1);
                try {
                    android.support.v4.widget.m.b(this.sU, this.sW);
                } catch (Exception unused) {
                    android.support.v4.widget.m.b(this.sU, android.support.v7.a.a.i.TextAppearance_AppCompat_Caption);
                    this.sU.setTextColor(android.support.v4.content.a.m(getContext(), android.support.v7.a.a.c.error_color_material));
                }
                a(this.sU, -1);
                EditText editText = this.sG;
                if (editText == null) {
                    aO(0);
                } else {
                    aO(editText.getText().length());
                }
            } else {
                a(this.sU);
                this.sU = null;
            }
            this.sT = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.sV != i) {
            if (i > 0) {
                this.sV = i;
            } else {
                this.sV = -1;
            }
            if (this.sT) {
                EditText editText = this.sG;
                aO(editText == null ? 0 : editText.getText().length());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        a((ViewGroup) this, z);
        super.setEnabled(z);
    }

    private static void a(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt, z);
            }
        }
    }

    public int getCounterMaxLength() {
        return this.sV;
    }

    void aO(int i) {
        boolean z = this.sY;
        int i2 = this.sV;
        if (i2 == -1) {
            this.sU.setText(String.valueOf(i));
            this.sY = false;
        } else {
            this.sY = i > i2;
            boolean z2 = this.sY;
            if (z != z2) {
                android.support.v4.widget.m.b(this.sU, z2 ? this.sX : this.sW);
            }
            this.sU.setText(getContext().getString(android.support.design.a.i.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.sV)));
        }
        if (this.sG == null || z == this.sY) {
            return;
        }
        A(false);
        dR();
    }

    private void dR() {
        Drawable background;
        TextView textView;
        TextView textView2;
        EditText editText = this.sG;
        if (editText == null || (background = editText.getBackground()) == null) {
            return;
        }
        dS();
        if (ad.y(background)) {
            background = background.mutate();
        }
        if (this.sR && (textView2 = this.sP) != null) {
            background.setColorFilter(android.support.v7.widget.k.c(textView2.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else if (this.sY && (textView = this.sU) != null) {
            background.setColorFilter(android.support.v7.widget.k.c(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            android.support.v4.a.a.a.j(background);
            this.sG.refreshDrawableState();
        }
    }

    private void dS() {
        Drawable background;
        int i = Build.VERSION.SDK_INT;
        if ((i != 21 && i != 22) || (background = this.sG.getBackground()) == null || this.tp) {
            return;
        }
        Drawable drawableNewDrawable = background.getConstantState().newDrawable();
        if (background instanceof DrawableContainer) {
            this.tp = h.a((DrawableContainer) background, drawableNewDrawable.getConstantState());
        }
        if (this.tp) {
            return;
        }
        t.setBackground(this.sG, drawableNewDrawable);
        this.tp = true;
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.TextInputLayout.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aP, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        CharSequence tv;
        boolean tw;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.tv = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.tw = parcel.readInt() == 1;
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.tv, parcel, i);
            parcel.writeInt(this.tw ? 1 : 0);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.tv) + "}";
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.sR) {
            savedState.tv = getError();
        }
        savedState.tw = this.td;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.tv);
        if (savedState.tw) {
            B(true);
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.tr = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.tr = false;
    }

    public CharSequence getError() {
        if (this.sO) {
            return this.sS;
        }
        return null;
    }

    public void setHintAnimationEnabled(boolean z) {
        this.tn = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.sI) {
            this.ov.draw(canvas);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        dT();
        super.onMeasure(i, i2);
    }

    private void dT() {
        if (this.sG == null) {
            return;
        }
        if (dV()) {
            if (this.tc == null) {
                this.tc = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(android.support.design.a.h.design_text_input_password_icon, (ViewGroup) this.sF, false);
                this.tc.setImageDrawable(this.ta);
                this.tc.setContentDescription(this.tb);
                this.sF.addView(this.tc);
                this.tc.setOnClickListener(new AnonymousClass4());
            }
            EditText editText = this.sG;
            if (editText != null && t.aq(editText) <= 0) {
                this.sG.setMinimumHeight(t.aq(this.tc));
            }
            this.tc.setVisibility(0);
            this.tc.setChecked(this.td);
            if (this.te == null) {
                this.te = new ColorDrawable();
            }
            this.te.setBounds(0, 0, this.tc.getMeasuredWidth(), 1);
            Drawable[] drawableArrC = android.support.v4.widget.m.c(this.sG);
            if (drawableArrC[2] != this.te) {
                this.tf = drawableArrC[2];
            }
            android.support.v4.widget.m.a(this.sG, drawableArrC[0], drawableArrC[1], this.te, drawableArrC[3]);
            this.tc.setPadding(this.sG.getPaddingLeft(), this.sG.getPaddingTop(), this.sG.getPaddingRight(), this.sG.getPaddingBottom());
            return;
        }
        CheckableImageButton checkableImageButton = this.tc;
        if (checkableImageButton != null && checkableImageButton.getVisibility() == 0) {
            this.tc.setVisibility(8);
        }
        if (this.te != null) {
            Drawable[] drawableArrC2 = android.support.v4.widget.m.c(this.sG);
            if (drawableArrC2[2] == this.te) {
                android.support.v4.widget.m.a(this.sG, drawableArrC2[0], drawableArrC2[1], this.tf, drawableArrC2[3]);
                this.te = null;
            }
        }
    }

    /* JADX INFO: renamed from: android.support.design.widget.TextInputLayout$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("TextInputLayout.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.design.widget.TextInputLayout$4", "android.view.View", "view", "", "void"), 1113);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            TextInputLayout.this.B(false);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new o(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? android.support.v7.c.a.b.k(getContext(), i) : null);
    }

    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.ta = drawable;
        CheckableImageButton checkableImageButton = this.tc;
        if (checkableImageButton != null) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.tb = charSequence;
        CheckableImageButton checkableImageButton = this.tc;
        if (checkableImageButton != null) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.ta;
    }

    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.tb;
    }

    public void setPasswordVisibilityToggleEnabled(boolean z) {
        EditText editText;
        if (this.sZ != z) {
            this.sZ = z;
            if (!z && this.td && (editText = this.sG) != null) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.td = false;
            dT();
        }
    }

    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.tg = colorStateList;
        this.th = true;
        dW();
    }

    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.ti = mode;
        this.tj = true;
        dW();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(boolean z) {
        if (this.sZ) {
            int selectionEnd = this.sG.getSelectionEnd();
            if (dU()) {
                this.sG.setTransformationMethod(null);
                this.td = true;
            } else {
                this.sG.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.td = false;
            }
            this.tc.setChecked(this.td);
            if (z) {
                this.tc.jumpDrawablesToCurrentState();
            }
            this.sG.setSelection(selectionEnd);
        }
    }

    private boolean dU() {
        EditText editText = this.sG;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private boolean dV() {
        return this.sZ && (dU() || this.td);
    }

    private void dW() {
        if (this.ta != null) {
            if (this.th || this.tj) {
                this.ta = android.support.v4.a.a.a.k(this.ta).mutate();
                if (this.th) {
                    android.support.v4.a.a.a.a(this.ta, this.tg);
                }
                if (this.tj) {
                    android.support.v4.a.a.a.a(this.ta, this.ti);
                }
                CheckableImageButton checkableImageButton = this.tc;
                if (checkableImageButton != null) {
                    Drawable drawable = checkableImageButton.getDrawable();
                    Drawable drawable2 = this.ta;
                    if (drawable != drawable2) {
                        this.tc.setImageDrawable(drawable2);
                    }
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EditText editText;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.sI || (editText = this.sG) == null) {
            return;
        }
        Rect rect = this.ou;
        android.support.v4.widget.q.b(this, editText, rect);
        int compoundPaddingLeft = rect.left + this.sG.getCompoundPaddingLeft();
        int compoundPaddingRight = rect.right - this.sG.getCompoundPaddingRight();
        this.ov.d(compoundPaddingLeft, rect.top + this.sG.getCompoundPaddingTop(), compoundPaddingRight, rect.bottom - this.sG.getCompoundPaddingBottom());
        this.ov.e(compoundPaddingLeft, getPaddingTop(), compoundPaddingRight, (i4 - i2) - getPaddingBottom());
        this.ov.cK();
    }

    private void C(boolean z) {
        ValueAnimator valueAnimator = this.rg;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.rg.cancel();
        }
        if (z && this.tn) {
            v(1.0f);
        } else {
            this.ov.k(1.0f);
        }
        this.tm = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.tq) {
            return;
        }
        this.tq = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        A(t.aE(this) && isEnabled());
        dR();
        g gVar = this.ov;
        if (gVar != null ? gVar.setState(drawableState) | false : false) {
            invalidate();
        }
        this.tq = false;
    }

    private void D(boolean z) {
        ValueAnimator valueAnimator = this.rg;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.rg.cancel();
        }
        if (z && this.tn) {
            v(0.0f);
        } else {
            this.ov.k(0.0f);
        }
        this.tm = true;
    }

    void v(float f) {
        if (this.ov.cD() == f) {
            return;
        }
        if (this.rg == null) {
            this.rg = new ValueAnimator();
            this.rg.setInterpolator(android.support.design.widget.a.lw);
            this.rg.setDuration(200L);
            this.rg.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.TextInputLayout.5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    TextInputLayout.this.ov.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
        }
        this.rg.setFloatValues(this.ov.cD(), f);
        this.rg.start();
    }

    private class a extends android.support.v4.view.a {
        a() {
        }

        @Override // android.support.v4.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(TextInputLayout.class.getSimpleName());
        }

        @Override // android.support.v4.view.a
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            CharSequence text = TextInputLayout.this.ov.getText();
            if (TextUtils.isEmpty(text)) {
                return;
            }
            accessibilityEvent.getText().add(text);
        }

        @Override // android.support.v4.view.a
        public void a(View view, android.support.v4.view.a.b bVar) {
            super.a(view, bVar);
            bVar.setClassName(TextInputLayout.class.getSimpleName());
            CharSequence text = TextInputLayout.this.ov.getText();
            if (!TextUtils.isEmpty(text)) {
                bVar.setText(text);
            }
            if (TextInputLayout.this.sG != null) {
                bVar.setLabelFor(TextInputLayout.this.sG);
            }
            CharSequence text2 = TextInputLayout.this.sP != null ? TextInputLayout.this.sP.getText() : null;
            if (TextUtils.isEmpty(text2)) {
                return;
            }
            bVar.setContentInvalid(true);
            bVar.setError(text2);
        }
    }

    private static boolean b(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
