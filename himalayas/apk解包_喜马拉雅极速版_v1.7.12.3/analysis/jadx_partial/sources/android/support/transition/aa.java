package android.support.transition;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class aa {
    private ViewGroup ys;
    private Runnable yt;

    public void exit() {
        Runnable runnable;
        if (M(this.ys) != this || (runnable = this.yt) == null) {
            return;
        }
        runnable.run();
    }

    static void a(View view, aa aaVar) {
        view.setTag(y.a.transition_current_scene, aaVar);
    }

    static aa M(View view) {
        return (aa) view.getTag(y.a.transition_current_scene);
    }
}
