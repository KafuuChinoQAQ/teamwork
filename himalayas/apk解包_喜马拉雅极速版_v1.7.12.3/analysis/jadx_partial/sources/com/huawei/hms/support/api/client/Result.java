package com.huawei.hms.support.api.client;

/* JADX INFO: loaded from: classes.dex */
public abstract class Result {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Status f2852a = Status.FAILURE;

    public Status getStatus() {
        return this.f2852a;
    }

    public void setStatus(Status status) {
        if (status == null) {
            return;
        }
        this.f2852a = status;
    }
}
