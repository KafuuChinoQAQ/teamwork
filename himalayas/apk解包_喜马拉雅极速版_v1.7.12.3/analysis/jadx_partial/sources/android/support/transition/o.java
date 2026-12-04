package android.support.transition;

import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
class o {
    static final Matrix uW = new Matrix() { // from class: android.support.transition.o.1
        void ez() {
            throw new IllegalStateException("Matrix can not be modified");
        }

        @Override // android.graphics.Matrix
        public void set(Matrix matrix) {
            ez();
        }

        @Override // android.graphics.Matrix
        public void reset() {
            ez();
        }

        @Override // android.graphics.Matrix
        public void setTranslate(float f, float f2) {
            ez();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f, float f2, float f3, float f4) {
            ez();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f, float f2) {
            ez();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f, float f2, float f3) {
            ez();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f) {
            ez();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f, float f2, float f3, float f4) {
            ez();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f, float f2) {
            ez();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f, float f2, float f3, float f4) {
            ez();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f, float f2) {
            ez();
        }

        @Override // android.graphics.Matrix
        public boolean setConcat(Matrix matrix, Matrix matrix2) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preTranslate(float f, float f2) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f, float f2, float f3, float f4) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f, float f2) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f, float f2, float f3) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f, float f2, float f3, float f4) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f, float f2) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preConcat(Matrix matrix) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postTranslate(float f, float f2) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f, float f2, float f3, float f4) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f, float f2) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f, float f2, float f3) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f, float f2, float f3, float f4) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f, float f2) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postConcat(Matrix matrix) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setRectToRect(RectF rectF, RectF rectF2, Matrix.ScaleToFit scaleToFit) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setPolyToPoly(float[] fArr, int i, float[] fArr2, int i2, int i3) {
            ez();
            return false;
        }

        @Override // android.graphics.Matrix
        public void setValues(float[] fArr) {
            ez();
        }
    };
}
