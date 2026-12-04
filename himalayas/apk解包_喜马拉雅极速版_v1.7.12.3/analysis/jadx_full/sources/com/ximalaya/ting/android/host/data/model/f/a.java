package com.ximalaya.ting.android.host.data.model.f;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public int indexSelected;
    public boolean isSelected;
    private boolean isSwitchOn;
    public String name;
    public long timeLeft;

    public a() {
        this.name = null;
        this.indexSelected = -1;
        this.isSelected = false;
        this.isSwitchOn = false;
        this.timeLeft = 0L;
    }

    public a(String str, int i, boolean z, boolean z2) {
        this.name = str;
        this.indexSelected = i;
        this.isSelected = z;
        this.isSwitchOn = z2;
    }

    public a(String str, int i, boolean z, boolean z2, int i2) {
        this.name = str;
        this.indexSelected = i;
        this.isSelected = z;
        this.isSwitchOn = z2;
        this.timeLeft = i2;
    }

    public final boolean isSwitchOn() {
        return this.isSwitchOn;
    }

    public final void setSwitchOn(boolean z) {
        this.isSwitchOn = z;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final int getIndexSelected() {
        return this.indexSelected;
    }

    public final void setIndexSelected(int i) {
        this.indexSelected = i;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final long getTimeLeft() {
        return this.timeLeft;
    }

    public final void setTimeLeft(long j) {
        this.timeLeft = j;
    }
}
