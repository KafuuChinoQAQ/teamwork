package com.ximalaya.ting.httpclient;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c<T1, T2> {
    protected Exception aZB;
    protected boolean bae;
    protected f dbW;
    protected String dbX;
    protected T1 dbY;
    protected T2 dbZ;
    protected Map<String, String> headers;
    protected int responseCode = Integer.MIN_VALUE;

    protected void att() {
    }

    protected abstract void d(int i, T1 t1);

    protected abstract void e(int i, T2 t2);

    protected abstract void i(Exception exc);

    protected void l(int i, T1 t1) {
    }

    protected void onCreate() {
    }

    protected void onStart() {
    }

    protected void a(f fVar) {
        this.dbW = fVar;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    protected void setResponseCode(int i) {
        this.responseCode = i;
    }

    void mT(String str) {
        this.dbX = str;
    }

    void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    void bx(T1 t1) {
        this.dbY = t1;
    }

    void by(T2 t2) {
        this.dbZ = t2;
    }

    void m(Exception exc) {
        this.aZB = exc;
    }

    protected void atq() {
        onCreate();
    }

    protected void atr() {
        onStart();
    }

    protected void k(int i, T1 t1) {
        l(i, t1);
    }

    protected void m(int i, T1 t1) {
        d(i, t1);
    }

    protected void n(int i, T2 t2) {
        e(i, t2);
    }

    protected void n(Exception exc) {
        i(exc);
    }

    protected void ats() {
        att();
    }

    public boolean isSuccessful() {
        int i = this.responseCode;
        return i >= 200 && i < 300;
    }
}
