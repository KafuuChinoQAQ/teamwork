package com.d.a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
final class ae extends a<ad> {
    ae(u uVar, ad adVar, x xVar, int i, int i2, Drawable drawable, String str, Object obj, int i3) {
        super(uVar, adVar, xVar, i, i2, i3, drawable, str, obj, false);
    }

    @Override // com.d.a.a
    void a(Bitmap bitmap, u.d dVar) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        ad target = getTarget();
        if (target != null) {
            target.b(bitmap, dVar);
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Target callback must not recycle bitmap!");
            }
        }
    }

    @Override // com.d.a.a
    void error() {
        ad target = getTarget();
        if (target != null) {
            if (this.aZi != 0) {
                target.D(this.aZc.context.getResources().getDrawable(this.aZi));
            } else {
                target.D(this.aZj);
            }
        }
    }
}
