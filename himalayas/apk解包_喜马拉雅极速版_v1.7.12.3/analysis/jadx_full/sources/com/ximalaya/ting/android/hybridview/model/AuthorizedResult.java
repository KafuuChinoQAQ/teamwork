package com.ximalaya.ting.android.hybridview.model;

/* JADX INFO: loaded from: classes2.dex */
public class AuthorizedResult {
    public String msg;
    public int ret;

    public AuthorizedResult(int i, String str) {
        this.ret = i;
        this.msg = str;
    }

    public int getCode() {
        return this.ret;
    }

    public void setCode(int i) {
        this.ret = i;
    }

    public String getMessage() {
        return this.msg;
    }

    public void setMessage(String str) {
        this.msg = str;
    }
}
