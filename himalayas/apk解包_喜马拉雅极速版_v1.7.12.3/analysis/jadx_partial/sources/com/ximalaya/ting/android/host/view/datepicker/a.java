package com.ximalaya.ting.android.host.view.datepicker;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private int count;
    private int cuh;

    public a() {
        this(0, 0);
    }

    public a(int i, int i2) {
        this.cuh = i;
        this.count = i2;
    }

    public int agN() {
        return this.cuh;
    }

    public int agO() {
        return (agN() + getCount()) - 1;
    }

    public int getCount() {
        return this.count;
    }

    public boolean contains(int i) {
        return i >= agN() && i <= agO();
    }
}
