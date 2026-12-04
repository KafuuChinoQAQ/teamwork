package com.cmcm.cmgame.f.b;

import com.google.gson.a.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @c("echo_token")
    private String echoToken;

    @c("msg")
    private String msg;

    @c("request_id")
    private String requestId;

    @c("ret")
    private int ret;

    @c("retry_ms")
    private String retryMs;

    public a() {
        this(0, null, null, null, null, 31, null);
    }

    public static /* synthetic */ a copy$default(a aVar, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aVar.ret;
        }
        if ((i2 & 2) != 0) {
            str = aVar.msg;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = aVar.requestId;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = aVar.retryMs;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = aVar.echoToken;
        }
        return aVar.copy(i, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.ret;
    }

    public final String component2() {
        return this.msg;
    }

    public final String component3() {
        return this.requestId;
    }

    public final String component4() {
        return this.retryMs;
    }

    public final String component5() {
        return this.echoToken;
    }

    public final a copy(int i, String str, String str2, String str3, String str4) {
        a.b.b.c.i(str, "msg");
        a.b.b.c.i(str2, "requestId");
        a.b.b.c.i(str3, "retryMs");
        a.b.b.c.i(str4, "echoToken");
        return new a(i, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (!(this.ret == aVar.ret) || !a.b.b.c.m(this.msg, aVar.msg) || !a.b.b.c.m(this.requestId, aVar.requestId) || !a.b.b.c.m(this.retryMs, aVar.retryMs) || !a.b.b.c.m(this.echoToken, aVar.echoToken)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.ret * 31;
        String str = this.msg;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.requestId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.retryMs;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.echoToken;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "CommonRes(ret=" + this.ret + ", msg=" + this.msg + ", requestId=" + this.requestId + ", retryMs=" + this.retryMs + ", echoToken=" + this.echoToken + ")";
    }

    public a(int i, String str, String str2, String str3, String str4) {
        a.b.b.c.i(str, "msg");
        a.b.b.c.i(str2, "requestId");
        a.b.b.c.i(str3, "retryMs");
        a.b.b.c.i(str4, "echoToken");
        this.ret = i;
        this.msg = str;
        this.requestId = str2;
        this.retryMs = str3;
        this.echoToken = str4;
    }

    public final int getRet() {
        return this.ret;
    }

    public final void setRet(int i) {
        this.ret = i;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setMsg(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.msg = str;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final void setRequestId(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.requestId = str;
    }

    public final String getRetryMs() {
        return this.retryMs;
    }

    public final void setRetryMs(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.retryMs = str;
    }

    public /* synthetic */ a(int i, String str, String str2, String str3, String str4, int i2, a.b.b.a aVar) {
        this((i2 & 1) != 0 ? -100 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4);
    }

    public final String getEchoToken() {
        return this.echoToken;
    }

    public final void setEchoToken(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.echoToken = str;
    }
}
