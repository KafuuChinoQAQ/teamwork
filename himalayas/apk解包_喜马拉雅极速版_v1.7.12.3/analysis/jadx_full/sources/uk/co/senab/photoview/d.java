package uk.co.senab.photoview;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.widget.OverScroller;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public abstract boolean computeScrollOffset();

    public abstract void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    public abstract void forceFinished(boolean z);

    public abstract int getCurrX();

    public abstract int getCurrY();

    public static d gd(Context context) {
        if (Build.VERSION.SDK_INT < 9) {
            return new b(context);
        }
        return new a(context);
    }

    @TargetApi(9)
    private static class a extends d {
        private OverScroller qq;

        public a(Context context) {
            this.qq = new OverScroller(context);
        }

        @Override // uk.co.senab.photoview.d
        public boolean computeScrollOffset() {
            return this.qq.computeScrollOffset();
        }

        @Override // uk.co.senab.photoview.d
        public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.qq.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
        }

        @Override // uk.co.senab.photoview.d
        public void forceFinished(boolean z) {
            this.qq.forceFinished(z);
        }

        @Override // uk.co.senab.photoview.d
        public int getCurrX() {
            return this.qq.getCurrX();
        }

        @Override // uk.co.senab.photoview.d
        public int getCurrY() {
            return this.qq.getCurrY();
        }
    }

    private static class b extends d {
        private Scroller Na;

        public b(Context context) {
            this.Na = new Scroller(context);
        }

        @Override // uk.co.senab.photoview.d
        public boolean computeScrollOffset() {
            return this.Na.computeScrollOffset();
        }

        @Override // uk.co.senab.photoview.d
        public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.Na.fling(i, i2, i3, i4, i5, i6, i7, i8);
        }

        @Override // uk.co.senab.photoview.d
        public void forceFinished(boolean z) {
            this.Na.forceFinished(z);
        }

        @Override // uk.co.senab.photoview.d
        public int getCurrX() {
            return this.Na.getCurrX();
        }

        @Override // uk.co.senab.photoview.d
        public int getCurrY() {
            return this.Na.getCurrY();
        }
    }
}
