package android.support.transition;

import android.animation.Animator;
import android.graphics.Matrix;
import android.util.Log;
import android.widget.ImageView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class m implements n {
    private static Method yh;
    private static boolean yi;

    @Override // android.support.transition.n
    public void a(ImageView imageView, Animator animator) {
    }

    @Override // android.support.transition.n
    public void f(ImageView imageView) {
    }

    m() {
    }

    @Override // android.support.transition.n
    public void b(ImageView imageView, Matrix matrix) {
        ey();
        Method method = yh;
        if (method != null) {
            try {
                method.invoke(imageView, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    private void ey() {
        if (yi) {
            return;
        }
        try {
            yh = ImageView.class.getDeclaredMethod("animateTransform", Matrix.class);
            yh.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("ImageViewUtilsApi21", "Failed to retrieve animateTransform method", e);
        }
        yi = true;
    }
}
