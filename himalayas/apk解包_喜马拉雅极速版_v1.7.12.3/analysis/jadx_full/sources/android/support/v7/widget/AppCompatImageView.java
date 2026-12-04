package android.support.v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView implements android.support.v4.view.s, android.support.v4.widget.o {
    private final i afE;
    private final m pN;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(bb.aa(context), attributeSet, i);
        this.afE = new i(this);
        this.afE.a(attributeSet, i);
        this.pN = new m(this);
        this.pN.a(attributeSet, i);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        m mVar = this.pN;
        if (mVar != null) {
            mVar.setImageResource(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m mVar = this.pN;
        if (mVar != null) {
            mVar.mQ();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m mVar = this.pN;
        if (mVar != null) {
            mVar.mQ();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m mVar = this.pN;
        if (mVar != null) {
            mVar.mQ();
        }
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

    @Override // android.support.v4.widget.o
    public void setSupportImageTintList(ColorStateList colorStateList) {
        m mVar = this.pN;
        if (mVar != null) {
            mVar.setSupportImageTintList(colorStateList);
        }
    }

    @Override // android.support.v4.widget.o
    public ColorStateList getSupportImageTintList() {
        m mVar = this.pN;
        if (mVar != null) {
            return mVar.getSupportImageTintList();
        }
        return null;
    }

    @Override // android.support.v4.widget.o
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        m mVar = this.pN;
        if (mVar != null) {
            mVar.setSupportImageTintMode(mode);
        }
    }

    @Override // android.support.v4.widget.o
    public PorterDuff.Mode getSupportImageTintMode() {
        m mVar = this.pN;
        if (mVar != null) {
            return mVar.getSupportImageTintMode();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        i iVar = this.afE;
        if (iVar != null) {
            iVar.mL();
        }
        m mVar = this.pN;
        if (mVar != null) {
            mVar.mQ();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.pN.hasOverlappingRendering() && super.hasOverlappingRendering();
    }
}
