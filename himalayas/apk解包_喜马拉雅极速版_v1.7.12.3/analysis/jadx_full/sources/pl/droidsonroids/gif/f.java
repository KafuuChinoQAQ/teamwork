package pl.droidsonroids.gif;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class f {
    static final List<String> dUC = Arrays.asList("raw", "drawable", "mipmap");

    static a a(ImageView imageView, AttributeSet attributeSet, int i, int i2) {
        if (attributeSet != null && !imageView.isInEditMode()) {
            return new a(a(imageView, attributeSet, true), a(imageView, attributeSet, false), b(imageView, attributeSet, i, i2));
        }
        return new a(0, 0, false);
    }

    private static int a(ImageView imageView, AttributeSet attributeSet, boolean z) {
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", z ? "src" : "background", 0);
        if (attributeResourceValue > 0) {
            if (dUC.contains(imageView.getResources().getResourceTypeName(attributeResourceValue)) && !a(imageView, z, attributeResourceValue)) {
                return attributeResourceValue;
            }
        }
        return 0;
    }

    static boolean a(ImageView imageView, boolean z, int i) {
        Resources resources = imageView.getResources();
        if (resources == null) {
            return false;
        }
        try {
            c cVar = new c(resources, i);
            if (z) {
                imageView.setImageDrawable(cVar);
                return true;
            }
            if (Build.VERSION.SDK_INT >= 16) {
                imageView.setBackground(cVar);
                return true;
            }
            imageView.setBackgroundDrawable(cVar);
            return true;
        } catch (Resources.NotFoundException | IOException unused) {
            return false;
        }
    }

    static boolean b(View view, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, k.a.GifView, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(k.a.GifView_freezesAnimation, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    static boolean a(ImageView imageView, Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            imageView.setImageDrawable(new c(imageView.getContext().getContentResolver(), uri));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    static float b(Resources resources, int i) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.density;
        if (i2 == 0) {
            i2 = TbsListener.ErrorCode.STARTDOWNLOAD_1;
        } else if (i2 == 65535) {
            i2 = 0;
        }
        int i3 = resources.getDisplayMetrics().densityDpi;
        if (i2 <= 0 || i3 <= 0) {
            return 1.0f;
        }
        return i3 / i2;
    }

    static class a {
        final int afH;
        final int dUD;
        final boolean dUn;

        a(int i, int i2, boolean z) {
            this.dUD = i;
            this.afH = i2;
            this.dUn = z;
        }
    }
}
