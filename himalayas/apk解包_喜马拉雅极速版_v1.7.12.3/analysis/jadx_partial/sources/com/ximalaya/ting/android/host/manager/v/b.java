package com.ximalaya.ting.android.host.manager.v;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements Runnable {
    protected int mE = 0;
    protected int FL = 0;
    protected boolean cfG = false;

    public abstract String XH();

    public abstract boolean XI();

    public abstract void XJ();

    public abstract void XK();

    public abstract void XL();

    public boolean XS() {
        return true;
    }

    public abstract void a(Exception exc, int i, int i2);

    public abstract String getDownloadUrl();

    public abstract String getLocalName();

    public abstract void h(long j, long j2);

    public void stop() {
        this.cfG = true;
    }
}
