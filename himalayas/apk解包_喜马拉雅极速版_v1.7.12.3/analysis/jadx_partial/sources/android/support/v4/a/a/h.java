package android.support.v4.a.a;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class h extends g {
    h(Drawable drawable) {
        super(drawable);
    }

    h(g.a aVar, Resources resources) {
        super(aVar, resources);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        this.mDrawable.setAutoMirrored(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.mDrawable.isAutoMirrored();
    }

    @Override // android.support.v4.a.a.g
    g.a gF() {
        return new a(this.HP, null);
    }

    private static class a extends g.a {
        a(g.a aVar, Resources resources) {
            super(aVar, resources);
        }

        @Override // android.support.v4.a.a.g.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new h(this, resources);
        }
    }
}
