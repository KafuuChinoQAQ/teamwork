package com.ximalaya.ting.android.loginservice.model;

import com.ximalaya.ting.android.loginservice.BaseResponse;

/* JADX INFO: loaded from: classes2.dex */
public class BindToken extends BaseResponse {
    private String nonce;

    public String getNonce() {
        return this.nonce;
    }

    public void setNonce(String str) {
        this.nonce = str;
    }
}
