package android.support.v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button implements android.support.v4.view.s, android.support.v4.widget.b {
    private final i afE;
    private final q afF;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.a.a.C0028a.buttonStyle);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(bb.aa(context), attributeSet, i);
        this.afE = new i(this);
        this.afE.a(attributeSet, i);
        this.afF = q.d(this);
        this.afF.a(attributeSet, i);
        this.afF.mV();
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i iVar = this.afE;
        if (iVar != null) {
            iVar.dA(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i iVar = this.afE;
        if (iVar != null) {
            iVar.r(drawable);
        }
    }

    @Override // android.support.v4.view.s
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i iVar = this.afE;
        if (iVar != null) {
            iVar.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // android.support.v4.view.s
    public ColorStateList getSupportBackgroundTintList() {
        i iVar = this.afE;
        if (iVar != null) {
            return iVar.getSupportBackgroundTintList();
        }
        return null;
    }

    @Override // android.support.v4.view.s
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i iVar = this.afE;
        if (iVar != null) {
            iVar.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.support.v4.view.s
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i iVar = this.afE;
        if (iVar != null) {
            return iVar.getSupportBackgroundTintMode();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        i iVar = this.afE;
        if (iVar != null) {
            iVar.mL();
        }
        q qVar = this.afF;
        if (qVar != null) {
            qVar.mV();
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        q qVar = this.afF;
        if (qVar != null) {
            qVar.x(context, i);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        q qVar = this.afF;
        if (qVar != null) {
            qVar.onLayout(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (Pw) {
            super.setTextSize(i, f);
            return;
        }
        q qVar = this.afF;
        if (qVar != null) {
            qVar.setTextSize(i, f);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.afF == null || Pw || !this.afF.mX()) {
            return;
        }
        this.afF.mW();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (Pw) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        q qVar = this.afF;
        if (qVar != null) {
            qVar.setAutoSizeTextTypeWithDefaults(i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (Pw) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        q qVar = this.afF;
        if (qVar != null) {
            qVar.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) throws IllegalArgumentException {
        if (Pw) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        q qVar = this.afF;
        if (qVar != null) {
            qVar.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (Pw) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        q qVar = this.afF;
        if (qVar != null) {
            return qVar.getAutoSizeTextType();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (Pw) {
            return super.getAutoSizeStepGranularity();
        }
        q qVar = this.afF;
        if (qVar != null) {
            return qVar.getAutoSizeStepGranularity();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (Pw) {
            return super.getAutoSizeMinTextSize();
        }
        q qVar = this.afF;
        if (qVar != null) {
            return qVar.getAutoSizeMinTextSize();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (Pw) {
            return super.getAutoSizeMaxTextSize();
        }
        q qVar = this.afF;
        if (qVar != null) {
            return qVar.getAutoSizeMaxTextSize();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (Pw) {
            return super.getAutoSizeTextAvailableSizes();
        }
        q qVar = this.afF;
        if (qVar != null) {
            return qVar.getAutoSizeTextAvailableSizes();
        }
        return new int[0];
    }

    public void setSupportAllCaps(boolean z) {
        q qVar = this.afF;
        if (qVar != null) {
            qVar.setAllCaps(z);
        }
    }
}
