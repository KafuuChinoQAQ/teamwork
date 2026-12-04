package android.support.v7.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.vivo.push.util.VivoPushException;

/* JADX INFO: loaded from: classes.dex */
class n {
    private static final int[] abs = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    private final ProgressBar agn;
    private Bitmap ago;

    n(ProgressBar progressBar) {
        this.agn = progressBar;
    }

    void a(AttributeSet attributeSet, int i) {
        be beVarA = be.a(this.agn.getContext(), attributeSet, abs, i, 0);
        Drawable drawableES = beVarA.eS(0);
        if (drawableES != null) {
            this.agn.setIndeterminateDrawable(u(drawableES));
        }
        Drawable drawableES2 = beVarA.eS(1);
        if (drawableES2 != null) {
            this.agn.setProgressDrawable(b(drawableES2, false));
        }
        beVarA.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable b(Drawable drawable, boolean z) {
        if (drawable instanceof android.support.v4.a.a.f) {
            android.support.v4.a.a.f fVar = (android.support.v4.a.a.f) drawable;
            Drawable drawableGE = fVar.gE();
            if (drawableGE != null) {
                fVar.n(b(drawableGE, z));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = b(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.ago == null) {
                    this.ago = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(mR());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    private Drawable u(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i = 0; i < numberOfFrames; i++) {
            Drawable drawableB = b(animationDrawable.getFrame(i), true);
            drawableB.setLevel(VivoPushException.REASON_CODE_ACCESS);
            animationDrawable2.addFrame(drawableB, animationDrawable.getDuration(i));
        }
        animationDrawable2.setLevel(VivoPushException.REASON_CODE_ACCESS);
        return animationDrawable2;
    }

    private Shape mR() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    Bitmap mS() {
        return this.ago;
    }
}
