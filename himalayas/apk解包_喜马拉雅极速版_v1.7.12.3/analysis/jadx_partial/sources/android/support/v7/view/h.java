package android.support.v7.view;

import android.support.v4.view.x;
import android.support.v4.view.y;
import android.support.v4.view.z;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private boolean Vs;
    y aae;
    private Interpolator mInterpolator;
    private long mDuration = -1;
    private final z aaf = new z() { // from class: android.support.v7.view.h.1
        private boolean aag = false;
        private int aah = 0;

        @Override // android.support.v4.view.z, android.support.v4.view.y
        public void aO(View view) {
            if (this.aag) {
                return;
            }
            this.aag = true;
            if (h.this.aae != null) {
                h.this.aae.aO(null);
            }
        }

        void kV() {
            this.aah = 0;
            this.aag = false;
            h.this.kU();
        }

        @Override // android.support.v4.view.z, android.support.v4.view.y
        public void aP(View view) {
            int i = this.aah + 1;
            this.aah = i;
            if (i == h.this.uc.size()) {
                if (h.this.aae != null) {
                    h.this.aae.aP(null);
                }
                kV();
            }
        }
    };
    final ArrayList<x> uc = new ArrayList<>();

    public h a(x xVar) {
        if (!this.Vs) {
            this.uc.add(xVar);
        }
        return this;
    }

    public h a(x xVar, x xVar2) {
        this.uc.add(xVar);
        xVar2.m(xVar.getDuration());
        this.uc.add(xVar2);
        return this;
    }

    public void start() {
        if (this.Vs) {
            return;
        }
        for (x xVar : this.uc) {
            long j = this.mDuration;
            if (j >= 0) {
                xVar.l(j);
            }
            Interpolator interpolator = this.mInterpolator;
            if (interpolator != null) {
                xVar.c(interpolator);
            }
            if (this.aae != null) {
                xVar.a(this.aaf);
            }
            xVar.start();
        }
        this.Vs = true;
    }

    void kU() {
        this.Vs = false;
    }

    public void cancel() {
        if (this.Vs) {
            Iterator<x> it = this.uc.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.Vs = false;
        }
    }

    public h o(long j) {
        if (!this.Vs) {
            this.mDuration = j;
        }
        return this;
    }

    public h d(Interpolator interpolator) {
        if (!this.Vs) {
            this.mInterpolator = interpolator;
        }
        return this;
    }

    public h b(y yVar) {
        if (!this.Vs) {
            this.aae = yVar;
        }
        return this;
    }
}
