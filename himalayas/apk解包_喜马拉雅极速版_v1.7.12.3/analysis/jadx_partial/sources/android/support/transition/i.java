package android.support.transition;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
interface i {

    public interface a {
        void L(View view);

        i a(View view, ViewGroup viewGroup, Matrix matrix);
    }

    void a(ViewGroup viewGroup, View view);

    void setVisibility(int i);
}
