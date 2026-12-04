package com.d.a;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
class l extends a<ImageView> {
    e aZM;

    l(u uVar, ImageView imageView, x xVar, int i, int i2, int i3, Drawable drawable, String str, Object obj, e eVar, boolean z) {
        super(uVar, imageView, xVar, i, i2, i3, drawable, str, obj, z);
        this.aZM = eVar;
    }

    @Override // com.d.a.a
    public void a(Bitmap bitmap, u.d dVar) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        ImageView imageView = (ImageView) this.aZe.get();
        if (imageView == null) {
            return;
        }
        v.a(imageView, this.aZc.context, bitmap, dVar, this.aZf, this.aZc.baN);
        e eVar = this.aZM;
        if (eVar != null) {
            eVar.onSuccess();
        }
    }

    @Override // com.d.a.a
    public void error() {
        ImageView imageView = (ImageView) this.aZe.get();
        if (imageView == null) {
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
        if (this.aZi != 0) {
            imageView.setImageResource(this.aZi);
        } else if (this.aZj != null) {
            imageView.setImageDrawable(this.aZj);
        }
        e eVar = this.aZM;
        if (eVar != null) {
            eVar.onError();
        }
    }

    @Override // com.d.a.a
    void cancel() {
        super.cancel();
        if (this.aZM != null) {
            this.aZM = null;
        }
    }
}
