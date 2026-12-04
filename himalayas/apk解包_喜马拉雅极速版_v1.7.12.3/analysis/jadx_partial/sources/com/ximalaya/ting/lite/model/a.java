package com.ximalaya.ting.lite.model;

/* JADX INFO: loaded from: classes2.dex */
public class a<T> {
    String itemName;
    T param;

    public a(T t, String str) {
        this.param = t;
        this.itemName = str;
    }

    public a() {
    }

    public T getParam() {
        return this.param;
    }

    public void setParam(T t) {
        this.param = t;
    }

    public String getItemName() {
        return this.itemName;
    }

    public void setItemName(String str) {
        this.itemName = str;
    }
}
