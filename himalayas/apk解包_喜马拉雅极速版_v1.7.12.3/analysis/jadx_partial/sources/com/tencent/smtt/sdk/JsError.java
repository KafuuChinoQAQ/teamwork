package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;

/* JADX INFO: loaded from: classes.dex */
public class JsError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IX5JsError f3591a;

    protected JsError(IX5JsError iX5JsError) {
        this.f3591a = iX5JsError;
    }

    public String getMessage() {
        return this.f3591a.getMessage();
    }

    public String getStack() {
        return this.f3591a.getStack();
    }
}
