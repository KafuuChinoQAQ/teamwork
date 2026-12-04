package com.xiaomi.channel.commonutils.logger;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class a implements LoggerInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4394a = "xiaomi";

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void log(String str) {
        Log.v(this.f4394a, str);
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void log(String str, Throwable th) {
        Log.v(this.f4394a, str, th);
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void setTag(String str) {
        this.f4394a = str;
    }
}
