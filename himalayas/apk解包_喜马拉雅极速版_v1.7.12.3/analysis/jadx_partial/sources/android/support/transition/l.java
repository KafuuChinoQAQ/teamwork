package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
class l implements n {
    l() {
    }

    @Override // android.support.transition.n
    public void f(ImageView imageView) {
        ImageView.ScaleType scaleType = imageView.getScaleType();
        imageView.setTag(y.a.save_scale_type, scaleType);
        if (scaleType == ImageView.ScaleType.MATRIX) {
            imageView.setTag(y.a.save_image_matrix, imageView.getImageMatrix());
        } else {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
        }
        imageView.setImageMatrix(o.uW);
    }

    @Override // android.support.transition.n
    public void b(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }

    @Override // android.support.transition.n
    public void a(final ImageView imageView, Animator animator) {
        animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.l.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                ImageView.ScaleType scaleType = (ImageView.ScaleType) imageView.getTag(y.a.save_scale_type);
                imageView.setScaleType(scaleType);
                imageView.setTag(y.a.save_scale_type, null);
                if (scaleType == ImageView.ScaleType.MATRIX) {
                    ImageView imageView2 = imageView;
                    imageView2.setImageMatrix((Matrix) imageView2.getTag(y.a.save_image_matrix));
                    imageView.setTag(y.a.save_image_matrix, null);
                }
                animator2.removeListener(this);
            }
        });
    }
}
