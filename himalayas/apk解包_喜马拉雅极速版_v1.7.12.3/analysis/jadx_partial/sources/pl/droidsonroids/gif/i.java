package pl.droidsonroids.gif;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    @SuppressLint({"StaticFieldLeak"})
    private static Context dUH;

    private static Context getContext() {
        if (dUH == null) {
            try {
                dUH = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e);
            }
        }
        return dUH;
    }

    static void ga(Context context) {
        try {
            System.loadLibrary("pl_droidsonroids_gif");
        } catch (UnsatisfiedLinkError unused) {
            if (context == null) {
                context = getContext();
            }
            l.ga(context);
        }
    }
}
