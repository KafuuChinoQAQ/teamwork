package android.support.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
class t<T> extends Property<T, Float> {
    private final PathMeasure va;
    private final Property<T, PointF> yk;
    private final float yl;
    private final float[] ym;
    private final PointF yn;
    private float yo;

    t(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.ym = new float[2];
        this.yn = new PointF();
        this.yk = property;
        this.va = new PathMeasure(path, false);
        this.yl = this.va.getLength();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Float get(T t) {
        return Float.valueOf(this.yo);
    }

    @Override // android.util.Property
    public void set(T t, Float f) {
        this.yo = f.floatValue();
        this.va.getPosTan(this.yl * f.floatValue(), this.ym, null);
        PointF pointF = this.yn;
        float[] fArr = this.ym;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.yk.set(t, pointF);
    }
}
