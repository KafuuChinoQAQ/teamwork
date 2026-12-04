package com.cmcm.cmgame.gamedata.b;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    @com.google.gson.a.c("dailydelay")
    private int dailydelay;

    @com.google.gson.a.c("firstinteractiondelay")
    private int firstinteractiondelay;

    /* JADX WARN: Illegal instructions before constructor call */
    public l() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ l copy$default(l lVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = lVar.firstinteractiondelay;
        }
        if ((i3 & 2) != 0) {
            i2 = lVar.dailydelay;
        }
        return lVar.copy(i, i2);
    }

    public final int component1() {
        return this.firstinteractiondelay;
    }

    public final int component2() {
        return this.dailydelay;
    }

    public final l copy(int i, int i2) {
        return new l(i, i2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l) {
                l lVar = (l) obj;
                if (this.firstinteractiondelay == lVar.firstinteractiondelay) {
                    if (this.dailydelay == lVar.dailydelay) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.firstinteractiondelay * 31) + this.dailydelay;
    }

    public String toString() {
        return "H5GameADConfig(firstinteractiondelay=" + this.firstinteractiondelay + ", dailydelay=" + this.dailydelay + ")";
    }

    public l(int i, int i2) {
        this.firstinteractiondelay = i;
        this.dailydelay = i2;
    }

    public final int getFirstinteractiondelay() {
        return this.firstinteractiondelay;
    }

    public final void setFirstinteractiondelay(int i) {
        this.firstinteractiondelay = i;
    }

    public /* synthetic */ l(int i, int i2, int i3, a.b.b.a aVar) {
        this((i3 & 1) != 0 ? 2 : i, (i3 & 2) != 0 ? 1 : i2);
    }

    public final int getDailydelay() {
        return this.dailydelay;
    }

    public final void setDailydelay(int i) {
        this.dailydelay = i;
    }
}
