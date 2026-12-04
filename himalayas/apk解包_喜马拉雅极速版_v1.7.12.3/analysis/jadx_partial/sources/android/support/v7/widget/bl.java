package android.support.v7.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class bl extends Resources {
    private final WeakReference<Context> arR;

    public static boolean re() {
        return android.support.v7.app.f.jo() && Build.VERSION.SDK_INT <= 20;
    }

    public bl(Context context, Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.arR = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Context context = this.arR.get();
        if (context != null) {
            return k.mP().a(context, this, i);
        }
        return super.getDrawable(i);
    }

    final Drawable eX(int i) {
        return super.getDrawable(i);
    }
}
