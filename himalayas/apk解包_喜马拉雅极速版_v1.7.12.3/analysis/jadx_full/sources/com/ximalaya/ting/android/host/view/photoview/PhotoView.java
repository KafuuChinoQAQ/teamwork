package com.ximalaya.ting.android.host.view.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoView extends AppCompatImageView {
    private i cCb;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        this.cCb = new i(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public i getAttacher() {
        return this.cCb;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.cCb.getScaleType();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.cCb.getImageMatrix();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.cCb.setOnLongClickListener(onLongClickListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.cCb.setOnClickListener(onClickListener);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        this.cCb.setScaleType(scaleType);
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.cCb.update();
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        this.cCb.update();
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        this.cCb.update();
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.cCb.update();
        }
        return frame;
    }

    public void setRotationTo(float f) {
        this.cCb.setRotationTo(f);
    }

    public void setRotationBy(float f) {
        this.cCb.setRotationBy(f);
    }

    public void setZoomable(boolean z) {
        this.cCb.setZoomable(z);
    }

    public RectF getDisplayRect() {
        return this.cCb.getDisplayRect();
    }

    public float getMinimumScale() {
        return this.cCb.getMinimumScale();
    }

    public float getMediumScale() {
        return this.cCb.getMediumScale();
    }

    public float getMaximumScale() {
        return this.cCb.getMaximumScale();
    }

    public float getScale() {
        return this.cCb.getScale();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.cCb.setAllowParentInterceptOnEdge(z);
    }

    public void setMinimumScale(float f) {
        this.cCb.setMinimumScale(f);
    }

    public void setMediumScale(float f) {
        this.cCb.setMediumScale(f);
    }

    public void setMaximumScale(float f) {
        this.cCb.setMaximumScale(f);
    }

    public void setScaleLevels(float f, float f2, float f3) {
        this.cCb.setScaleLevels(f, f2, f3);
    }

    public void setOnMatrixChangeListener(d dVar) {
        this.cCb.setOnMatrixChangeListener(dVar);
    }

    public void setOnPhotoTapListener(f fVar) {
        this.cCb.setOnPhotoTapListener(fVar);
    }

    public void setOnOutsidePhotoTapListener(e eVar) {
        this.cCb.setOnOutsidePhotoTapListener(eVar);
    }

    public void setScale(float f) {
        this.cCb.setScale(f);
    }

    public void setScale(float f, boolean z) {
        this.cCb.setScale(f, z);
    }

    public void setScale(float f, float f2, float f3, boolean z) {
        this.cCb.setScale(f, f2, f3, z);
    }

    public void setZoomTransitionDuration(int i) {
        this.cCb.setZoomTransitionDuration(i);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.cCb.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(g gVar) {
        this.cCb.setOnScaleChangeListener(gVar);
    }

    public void setOnSingleFlingListener(h hVar) {
        this.cCb.setOnSingleFlingListener(hVar);
    }

    public void setNeedToFitScreen(boolean z) {
        this.cCb.setNeedToFitScreen(z);
    }
}
