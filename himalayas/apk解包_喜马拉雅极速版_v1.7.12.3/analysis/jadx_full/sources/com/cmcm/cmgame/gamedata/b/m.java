package com.cmcm.cmgame.gamedata.b;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    @com.google.gson.a.c("dailydelay")
    private int dailydelay;

    @com.google.gson.a.c("firstinteractiondelay")
    private int firstinteractiondelay;

    @com.google.gson.a.c("loading_ad_countdown_time")
    private int loadingAdCountDownTime;

    @com.google.gson.a.c("interaction_ad_probability")
    private int probability;

    public m() {
        this(0, 0, 0, 0, 15, null);
    }

    public static /* synthetic */ m copy$default(m mVar, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = mVar.probability;
        }
        if ((i5 & 2) != 0) {
            i2 = mVar.firstinteractiondelay;
        }
        if ((i5 & 4) != 0) {
            i3 = mVar.dailydelay;
        }
        if ((i5 & 8) != 0) {
            i4 = mVar.loadingAdCountDownTime;
        }
        return mVar.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.probability;
    }

    public final int component2() {
        return this.firstinteractiondelay;
    }

    public final int component3() {
        return this.dailydelay;
    }

    public final int component4() {
        return this.loadingAdCountDownTime;
    }

    public final m copy(int i, int i2, int i3, int i4) {
        return new m(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof m) {
                m mVar = (m) obj;
                if (this.probability == mVar.probability) {
                    if (this.firstinteractiondelay == mVar.firstinteractiondelay) {
                        if (this.dailydelay == mVar.dailydelay) {
                            if (this.loadingAdCountDownTime == mVar.loadingAdCountDownTime) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.probability * 31) + this.firstinteractiondelay) * 31) + this.dailydelay) * 31) + this.loadingAdCountDownTime;
    }

    public String toString() {
        return "InteractionAd(probability=" + this.probability + ", firstinteractiondelay=" + this.firstinteractiondelay + ", dailydelay=" + this.dailydelay + ", loadingAdCountDownTime=" + this.loadingAdCountDownTime + ")";
    }

    public m(int i, int i2, int i3, int i4) {
        this.probability = i;
        this.firstinteractiondelay = i2;
        this.dailydelay = i3;
        this.loadingAdCountDownTime = i4;
    }

    public final int getProbability() {
        return this.probability;
    }

    public final void setProbability(int i) {
        this.probability = i;
    }

    public final int getFirstinteractiondelay() {
        return this.firstinteractiondelay;
    }

    public final void setFirstinteractiondelay(int i) {
        this.firstinteractiondelay = i;
    }

    public final int getDailydelay() {
        return this.dailydelay;
    }

    public final void setDailydelay(int i) {
        this.dailydelay = i;
    }

    public /* synthetic */ m(int i, int i2, int i3, int i4, int i5, a.b.b.a aVar) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 2 : i2, (i5 & 4) != 0 ? 1 : i3, (i5 & 8) != 0 ? 5 : i4);
    }

    public final int getLoadingAdCountDownTime() {
        return this.loadingAdCountDownTime;
    }

    public final void setLoadingAdCountDownTime(int i) {
        this.loadingAdCountDownTime = i;
    }
}
