package com.ximalaya.ting.android.host.model.l;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private int currentGolds;
    private List<a> gameTimes;
    private String msg;
    private int ret;
    private List<Object> titles;
    private int currentStep = -1;
    private int currentPosition = -1;

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public int getRet() {
        return this.ret;
    }

    public void setRet(int i) {
        this.ret = i;
    }

    public int getCurrentStep() {
        return this.currentStep;
    }

    public void setCurrentStep(int i) {
        this.currentStep = i;
    }

    public int getCurrentGolds() {
        return this.currentGolds;
    }

    public void setCurrentGolds(int i) {
        this.currentGolds = i;
    }

    public int getCurrentPosition() {
        return this.currentPosition;
    }

    public void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    public List<a> getGameTimes() {
        return this.gameTimes;
    }

    public void setGameTimes(List<a> list) {
        this.gameTimes = list;
    }

    public List<Object> getTitles() {
        return this.titles;
    }

    public void setTitles(List<Object> list) {
        this.titles = list;
    }

    public static class a {
        private int award;
        private boolean isUsed;
        private int position;
        private long receivedCount;
        private int remaining;
        private long showTime;
        private int step;
        private int time;
        private int viewStyle;

        public long getShowTime() {
            return this.showTime;
        }

        public void setShowTime(long j) {
            this.showTime = j;
        }

        public int getAward() {
            return this.award;
        }

        public void setAward(int i) {
            this.award = i;
        }

        public int getPosition() {
            return this.position;
        }

        public void setPosition(int i) {
            this.position = i;
        }

        public int getStep() {
            return this.step;
        }

        public void setStep(int i) {
            this.step = i;
        }

        public int getTime() {
            return this.time;
        }

        public void setTime(int i) {
            this.time = i;
        }

        public boolean isUsed() {
            return this.isUsed;
        }

        public void setUsed(boolean z) {
            this.isUsed = z;
        }

        public int getRemaining() {
            return this.remaining;
        }

        public void setRemaining(int i) {
            this.remaining = i;
        }

        public long getReceivedCount() {
            return this.receivedCount;
        }

        public void setReceivedCount(long j) {
            this.receivedCount = j;
        }

        public int getViewStyle() {
            return this.viewStyle;
        }

        public void setViewStyle(int i) {
            this.viewStyle = i;
        }
    }
}
