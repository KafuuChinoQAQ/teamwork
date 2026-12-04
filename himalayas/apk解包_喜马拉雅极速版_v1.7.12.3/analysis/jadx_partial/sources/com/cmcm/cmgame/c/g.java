package com.cmcm.cmgame.c;

import com.sina.weibo.sdk.auth.Oauth2AccessToken;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    @com.google.gson.a.c("restore_payload")
    private String restorePayLoad;

    @com.google.gson.a.c("token")
    private String token;

    @com.google.gson.a.c(Oauth2AccessToken.KEY_UID)
    private final long uid;

    public static /* synthetic */ g copy$default(g gVar, long j, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = gVar.uid;
        }
        if ((i & 2) != 0) {
            str = gVar.token;
        }
        if ((i & 4) != 0) {
            str2 = gVar.restorePayLoad;
        }
        return gVar.copy(j, str, str2);
    }

    public final long component1() {
        return this.uid;
    }

    public final String component2() {
        return this.token;
    }

    public final String component3() {
        return this.restorePayLoad;
    }

    public final g copy(long j, String str, String str2) {
        a.b.b.c.i(str, "token");
        a.b.b.c.i(str2, "restorePayLoad");
        return new g(j, str, str2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g) {
                g gVar = (g) obj;
                if (!(this.uid == gVar.uid) || !a.b.b.c.m(this.token, gVar.token) || !a.b.b.c.m(this.restorePayLoad, gVar.restorePayLoad)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.uid;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.token;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.restorePayLoad;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "UserInfoBean(uid=" + this.uid + ", token=" + this.token + ", restorePayLoad=" + this.restorePayLoad + ")";
    }

    public g(long j, String str, String str2) {
        a.b.b.c.i(str, "token");
        a.b.b.c.i(str2, "restorePayLoad");
        this.uid = j;
        this.token = str;
        this.restorePayLoad = str2;
    }

    public final long getUid() {
        return this.uid;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setToken(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.token = str;
    }

    public final String getRestorePayLoad() {
        return this.restorePayLoad;
    }

    public final void setRestorePayLoad(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.restorePayLoad = str;
    }
}
