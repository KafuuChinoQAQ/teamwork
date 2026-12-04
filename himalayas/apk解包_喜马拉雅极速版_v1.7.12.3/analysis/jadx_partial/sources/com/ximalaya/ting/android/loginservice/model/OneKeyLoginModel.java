package com.ximalaya.ting.android.loginservice.model;

import com.ximalaya.ting.android.loginservice.BaseResponse;

/* JADX INFO: loaded from: classes2.dex */
public class OneKeyLoginModel extends BaseResponse {
    private String key;
    private String mobile;

    public String getMobile() {
        return this.mobile;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }
}
