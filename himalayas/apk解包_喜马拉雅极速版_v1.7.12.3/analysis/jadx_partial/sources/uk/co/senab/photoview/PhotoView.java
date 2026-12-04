package uk.co.senab.photoview;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoView extends ImageView {
    private final b dVf;
    private ImageView.ScaleType dVg;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.dVf = new b(this);
        ImageView.ScaleType scaleType = this.dVg;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.dVg = null;
        }
    }

    public RectF getDisplayRect() {
        return this.dVf.getDisplayRect();
    }

    public float getMinScale() {
        return this.dVf.getMinScale();
    }

    public float getMidScale() {
        return this.dVf.getMidScale();
    }

    public float getMaxScale() {
        return this.dVf.getMaxScale();
    }

    public float getScale() {
        return this.dVf.getScale();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.dVf.getScaleType();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.dVf.setAllowParentInterceptOnEdge(z);
    }

    public void setMinScale(float f) {
        this.dVf.setMinScale(f);
    }

    public void setMidScale(float f) {
        this.dVf.setMidScale(f);
    }

    public void setMaxScale(float f) {
        this.dVf.setMaxScale(f);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        b bVar = this.dVf;
        if (bVar != null) {
            bVar.update();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        b bVar = this.dVf;
        if (bVar != null) {
            bVar.update();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        b bVar = this.dVf;
        if (bVar != null) {
            bVar.update();
        }
    }

    public void setOnMatrixChangeListener(b.c cVar) {
        this.dVf.setOnMatrixChangeListener(cVar);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.dVf.setOnLongClickListener(onLongClickListener);
    }

    public void setOnPhotoTapListener(b.d dVar) {
        this.dVf.setOnPhotoTapListener(dVar);
    }

    public void setOnViewTapListener(b.e eVar) {
        this.dVf.setOnViewTapListener(eVar);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        b bVar = this.dVf;
        if (bVar != null) {
            bVar.setScaleType(scaleType);
        } else {
            this.dVg = scaleType;
        }
    }

    public void setZoomable(boolean z) {
        this.dVf.setZoomable(z);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.dVf.jy();
        super.onDetachedFromWindow();
    }
}
