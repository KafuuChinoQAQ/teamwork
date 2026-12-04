package android.support.v7.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class bd extends ao {
    private final WeakReference<Context> arR;

    public bd(Context context, Resources resources) {
        super(resources);
        this.arR = new WeakReference<>(context);
    }

    @Override // android.support.v7.widget.ao, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.arR.get();
        if (drawable != null && context != null) {
            k.mP();
            k.a(context, i, drawable);
        }
        return drawable;
    }
}
