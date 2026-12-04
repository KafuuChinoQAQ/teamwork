package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3284a;
    private ExecutorService aJz;
    private k bfD;
    private l bfE;
    private i bgs;
    private com.ss.android.socialbase.downloader.h.f bgt;
    private com.ss.android.socialbase.downloader.h.d bgu;
    private m bgv;
    private ExecutorService bgw;
    private ExecutorService bgx;
    private h bgy;
    private q bgz;
    private int d;
    private int l;
    private boolean n;

    public g(Context context) {
        this.f3284a = context;
    }

    public g b(com.ss.android.socialbase.downloader.h.f fVar) {
        this.bgt = fVar;
        return this;
    }

    public Context a() {
        return this.f3284a;
    }

    public k DS() {
        return this.bfD;
    }

    public l DT() {
        return this.bfE;
    }

    public com.ss.android.socialbase.downloader.h.f DU() {
        return this.bgt;
    }

    public com.ss.android.socialbase.downloader.h.d Dy() {
        return this.bgu;
    }

    public m DV() {
        return this.bgv;
    }

    public ExecutorService DW() {
        return this.bgw;
    }

    public ExecutorService DX() {
        return this.bgx;
    }

    public ExecutorService DY() {
        return this.aJz;
    }

    public int j() {
        return this.d;
    }

    public i DZ() {
        return this.bgs;
    }

    public h Ea() {
        return this.bgy;
    }

    public int m() {
        return this.l;
    }

    public boolean n() {
        return this.n;
    }

    public q Eb() {
        return this.bgz;
    }

    public f Ec() {
        return new f(this);
    }
}
