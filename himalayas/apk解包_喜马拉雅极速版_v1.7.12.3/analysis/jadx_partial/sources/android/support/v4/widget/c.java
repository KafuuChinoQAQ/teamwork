package android.support.v4.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.support.v4.view.t;
import android.view.animation.Animation;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
class c extends ImageView {
    private Animation.AnimationListener Px;
    int Py;

    c(Context context, int i) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f = getContext().getResources().getDisplayMetrics().density;
        int i2 = (int) (1.75f * f);
        int i3 = (int) (0.0f * f);
        this.Py = (int) (3.5f * f);
        if (m1if()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            t.f(this, f * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new a(this.Py));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.Py, i3, i2, 503316480);
            int i4 = this.Py;
            setPadding(i4, i4, i4, i4);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(i);
        t.setBackground(this, shapeDrawable);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private boolean m1if() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (m1if()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.Py * 2), getMeasuredHeight() + (this.Py * 2));
    }

    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.Px = animationListener;
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.Px;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.Px;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i);
        }
    }

    private class a extends OvalShape {
        private Paint PA = new Paint();
        private RadialGradient Pz;

        a(int i) {
            c.this.Py = i;
            cm((int) rect().width());
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f, float f2) {
            super.onResize(f, f2);
            cm((int) f);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width = c.this.getWidth() / 2;
            float f = width;
            float height = c.this.getHeight() / 2;
            canvas.drawCircle(f, height, f, this.PA);
            canvas.drawCircle(f, height, width - c.this.Py, paint);
        }

        private void cm(int i) {
            float f = i / 2;
            this.Pz = new RadialGradient(f, f, c.this.Py, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.PA.setShader(this.Pz);
        }
    }
}
