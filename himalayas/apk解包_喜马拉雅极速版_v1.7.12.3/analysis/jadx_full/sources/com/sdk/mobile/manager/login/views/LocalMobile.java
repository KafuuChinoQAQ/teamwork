package com.sdk.mobile.manager.login.views;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class LocalMobile implements Serializable {
    private boolean bold;
    private int offsetY;
    private int textColor;
    private int textSize;

    public LocalMobile() {
    }

    public LocalMobile(int i, int i2) {
        this.textColor = i;
        this.offsetY = i2;
    }

    public LocalMobile(int i, int i2, int i3) {
        this.textColor = i;
        this.textSize = i2;
        this.offsetY = i3;
    }

    public LocalMobile(int i, int i2, int i3, boolean z) {
        this.textColor = i;
        this.textSize = i2;
        this.offsetY = i3;
        this.bold = z;
    }

    public int getOffsetY() {
        return this.offsetY;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public int getTextSize() {
        return this.textSize;
    }

    public boolean isBold() {
        return this.bold;
    }

    public void setBold(boolean z) {
        this.bold = z;
    }

    public void setOffsetY(int i) {
        this.offsetY = i;
    }

    public void setTextColor(int i) {
        this.textColor = i;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }
}
