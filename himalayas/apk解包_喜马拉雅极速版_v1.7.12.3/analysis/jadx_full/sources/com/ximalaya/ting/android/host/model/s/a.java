package com.ximalaya.ting.android.host.model.s;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private List<b> events;
    private String nonce;
    private String sendTime;
    private String signature;

    public List<b> getEvents() {
        return this.events;
    }

    public void setEvents(List<b> list) {
        this.events = list;
    }

    public String getSendTime() {
        return this.sendTime;
    }

    public void setSendTime(String str) {
        this.sendTime = str;
    }

    public String getNonce() {
        return this.nonce;
    }

    public void setNonce(String str) {
        this.nonce = str;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String str) {
        this.signature = str;
    }
}
