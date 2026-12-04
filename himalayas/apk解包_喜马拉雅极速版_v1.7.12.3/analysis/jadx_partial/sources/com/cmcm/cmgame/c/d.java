package com.cmcm.cmgame.c;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @com.google.gson.a.c("refresh_token")
    private String refreshToken;

    @com.google.gson.a.c("restore_payload")
    private String restorePayload;

    public static /* synthetic */ d copy$default(d dVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dVar.refreshToken;
        }
        if ((i & 2) != 0) {
            str2 = dVar.restorePayload;
        }
        return dVar.copy(str, str2);
    }

    public final String component1() {
        return this.refreshToken;
    }

    public final String component2() {
        return this.restorePayload;
    }

    public final d copy(String str, String str2) {
        return new d(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return a.b.b.c.m(this.refreshToken, dVar.refreshToken) && a.b.b.c.m(this.restorePayload, dVar.restorePayload);
    }

    public int hashCode() {
        String str = this.refreshToken;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.restorePayload;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "RefreshTokenBean(refreshToken=" + this.refreshToken + ", restorePayload=" + this.restorePayload + ")";
    }

    public d(String str, String str2) {
        this.refreshToken = str;
        this.restorePayload = str2;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public final String getRestorePayload() {
        return this.restorePayload;
    }

    public final void setRestorePayload(String str) {
        this.restorePayload = str;
    }
}
