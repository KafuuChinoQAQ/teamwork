package com.ximalaya.ting.android.host.model;

import com.google.gson.a.c;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    @c("access_token")
    private String accessToken = "";

    @c("cookie_value")
    private String cookieValue = "";

    @c("cookie_key")
    private String cookieKey = "";

    public String getAccessToken() {
        return this.accessToken;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public String getCookieValue() {
        return this.cookieValue;
    }

    public void setCookieValue(String str) {
        this.cookieValue = str;
    }

    public String getCookieKey() {
        return this.cookieKey;
    }

    public void setCookieKey(String str) {
        this.cookieKey = str;
    }

    public String toString() {
        return "accessToken: " + this.accessToken + ", cookieKey: " + this.cookieKey + ", cookieValue: " + this.cookieValue;
    }
}
