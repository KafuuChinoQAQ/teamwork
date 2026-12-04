package android.support.v4.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class i {
    static final b Rp;

    interface b {
        void a(ImageView imageView, ColorStateList colorStateList);

        void a(ImageView imageView, PorterDuff.Mode mode);

        ColorStateList g(ImageView imageView);

        PorterDuff.Mode h(ImageView imageView);
    }

    static class a implements b {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.v4.widget.i.b
        public ColorStateList g(ImageView imageView) {
            if (imageView instanceof o) {
                return ((o) imageView).getSupportImageTintList();
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.v4.widget.i.b
        public void a(ImageView imageView, ColorStateList colorStateList) {
            if (imageView instanceof o) {
                ((o) imageView).setSupportImageTintList(colorStateList);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.v4.widget.i.b
        public void a(ImageView imageView, PorterDuff.Mode mode) {
            if (imageView instanceof o) {
                ((o) imageView).setSupportImageTintMode(mode);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.v4.widget.i.b
        public PorterDuff.Mode h(ImageView imageView) {
            if (imageView instanceof o) {
                return ((o) imageView).getSupportImageTintMode();
            }
            return null;
        }
    }

    static class c extends a {
        c() {
        }

        @Override // android.support.v4.widget.i.a, android.support.v4.widget.i.b
        public ColorStateList g(ImageView imageView) {
            return imageView.getImageTintList();
        }

        @Override // android.support.v4.widget.i.a, android.support.v4.widget.i.b
        public void a(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
            if (Build.VERSION.SDK_INT == 21) {
                Drawable drawable = imageView.getDrawable();
                boolean z = (imageView.getImageTintList() == null || imageView.getImageTintMode() == null) ? false : true;
                if (drawable == null || !z) {
                    return;
                }
                if (drawable.isStateful()) {
                    drawable.setState(imageView.getDrawableState());
                }
                imageView.setImageDrawable(drawable);
            }
        }

        @Override // android.support.v4.widget.i.a, android.support.v4.widget.i.b
        public void a(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
            if (Build.VERSION.SDK_INT == 21) {
                Drawable drawable = imageView.getDrawable();
                boolean z = (imageView.getImageTintList() == null || imageView.getImageTintMode() == null) ? false : true;
                if (drawable == null || !z) {
                    return;
                }
                if (drawable.isStateful()) {
                    drawable.setState(imageView.getDrawableState());
                }
                imageView.setImageDrawable(drawable);
            }
        }

        @Override // android.support.v4.widget.i.a, android.support.v4.widget.i.b
        public PorterDuff.Mode h(ImageView imageView) {
            return imageView.getImageTintMode();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            Rp = new c();
        } else {
            Rp = new a();
        }
    }

    public static ColorStateList g(ImageView imageView) {
        return Rp.g(imageView);
    }

    public static void a(ImageView imageView, ColorStateList colorStateList) {
        Rp.a(imageView, colorStateList);
    }

    public static PorterDuff.Mode h(ImageView imageView) {
        return Rp.h(imageView);
    }

    public static void a(ImageView imageView, PorterDuff.Mode mode) {
        Rp.a(imageView, mode);
    }
}
