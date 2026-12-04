package com.ximalaya.ting.android.host.model.earn;

/* JADX INFO: loaded from: classes2.dex */
public class j {

    @com.google.gson.a.c("timeGoldRate")
    public int timeGoldRate;

    @com.google.gson.a.c("status")
    public boolean status = true;

    @com.google.gson.a.c("listenSendInterval")
    public int ballChangeInterval = 0;

    public boolean isCanOpenSync() {
        return this.status;
    }
}
