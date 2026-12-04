package android.support.v7.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class m {
    private bc afK;
    private final ImageView agi;
    private bc agj;
    private bc agk;

    public m(ImageView imageView) {
        this.agi = imageView;
    }

    public void a(AttributeSet attributeSet, int i) {
        int resourceId;
        be beVarA = be.a(this.agi.getContext(), attributeSet, android.support.v7.a.a.j.AppCompatImageView, i, 0);
        try {
            Drawable drawable = this.agi.getDrawable();
            if (drawable == null && (resourceId = beVarA.getResourceId(android.support.v7.a.a.j.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = android.support.v7.c.a.b.k(this.agi.getContext(), resourceId)) != null) {
                this.agi.setImageDrawable(drawable);
            }
            if (drawable != null) {
                ad.x(drawable);
            }
            if (beVarA.hasValue(android.support.v7.a.a.j.AppCompatImageView_tint)) {
                android.support.v4.widget.i.a(this.agi, beVarA.getColorStateList(android.support.v7.a.a.j.AppCompatImageView_tint));
            }
            if (beVarA.hasValue(android.support.v7.a.a.j.AppCompatImageView_tintMode)) {
                android.support.v4.widget.i.a(this.agi, ad.a(beVarA.getInt(android.support.v7.a.a.j.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            beVarA.recycle();
        }
    }

    public void setImageResource(int i) {
        if (i != 0) {
            Drawable drawableK = android.support.v7.c.a.b.k(this.agi.getContext(), i);
            if (drawableK != null) {
                ad.x(drawableK);
            }
            this.agi.setImageDrawable(drawableK);
        } else {
            this.agi.setImageDrawable(null);
        }
        mQ();
    }

    boolean hasOverlappingRendering() {
        return Build.VERSION.SDK_INT < 21 || !(this.agi.getBackground() instanceof RippleDrawable);
    }

    void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.agk == null) {
            this.agk = new bc();
        }
        bc bcVar = this.agk;
        bcVar.arO = colorStateList;
        bcVar.arQ = true;
        mQ();
    }

    ColorStateList getSupportImageTintList() {
        bc bcVar = this.agk;
        if (bcVar != null) {
            return bcVar.arO;
        }
        return null;
    }

    void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.agk == null) {
            this.agk = new bc();
        }
        bc bcVar = this.agk;
        bcVar.vl = mode;
        bcVar.arP = true;
        mQ();
    }

    PorterDuff.Mode getSupportImageTintMode() {
        bc bcVar = this.agk;
        if (bcVar != null) {
            return bcVar.vl;
        }
        return null;
    }

    void mQ() {
        Drawable drawable = this.agi.getDrawable();
        if (drawable != null) {
            ad.x(drawable);
        }
        if (drawable != null) {
            if (mM() && s(drawable)) {
                return;
            }
            bc bcVar = this.agk;
            if (bcVar != null) {
                k.a(drawable, bcVar, this.agi.getDrawableState());
                return;
            }
            bc bcVar2 = this.agj;
            if (bcVar2 != null) {
                k.a(drawable, bcVar2, this.agi.getDrawableState());
            }
        }
    }

    private boolean mM() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.agj != null;
        }
        return i == 21;
    }

    private boolean s(Drawable drawable) {
        if (this.afK == null) {
            this.afK = new bc();
        }
        bc bcVar = this.afK;
        bcVar.clear();
        ColorStateList colorStateListG = android.support.v4.widget.i.g(this.agi);
        if (colorStateListG != null) {
            bcVar.arQ = true;
            bcVar.arO = colorStateListG;
        }
        PorterDuff.Mode modeH = android.support.v4.widget.i.h(this.agi);
        if (modeH != null) {
            bcVar.arP = true;
            bcVar.vl = modeH;
        }
        if (!bcVar.arQ && !bcVar.arP) {
            return false;
        }
        k.a(drawable, bcVar, this.agi.getDrawableState());
        return true;
    }
}
