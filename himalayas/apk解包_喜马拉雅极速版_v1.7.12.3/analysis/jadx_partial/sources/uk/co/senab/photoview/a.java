package uk.co.senab.photoview;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void postOnAnimation(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            c.postOnAnimation(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }
}
