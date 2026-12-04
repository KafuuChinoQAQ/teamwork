package android.support.v7.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatMultiAutoCompleteTextView extends MultiAutoCompleteTextView implements android.support.v4.view.s {
    private static final int[] abs = {R.attr.popupBackground};
    private final i afE;
    private final q afF;

    public AppCompatMultiAutoCompleteTextView(Context context) {
        this(context, null);
    }

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.a.a.C0028a.autoCompleteTextViewStyle);
    }

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(bb.aa(context), attributeSet, i);
        be beVarA = be.a(getContext(), attributeSet, abs, i, 0);
        if (beVarA.hasValue(0)) {
            setDropDownBackgroundDrawable(beVarA.getDrawable(0));
        }
        beVarA.recycle();
        this.afE = new i(this);
        this.afE.a(attributeSet, i);
        this.afF = q.d(this);
        this.afF.a(attributeSet, i);
        this.afF.mV();
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(android.support.v7.c.a.b.k(getContext(), i));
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return l.a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }
}
