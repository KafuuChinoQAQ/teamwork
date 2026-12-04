package com.umeng.commonsdk.statistics.internal;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    void onRequestEnd();

    void onRequestFailed();

    void onRequestStart();

    void onRequestSucceed(boolean z);
}
