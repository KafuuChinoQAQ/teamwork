package com.cmcm.cmgame.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @com.google.gson.a.c("expire_time")
    private long expire_time;

    @com.google.gson.a.c("game_token")
    private String game_token;

    public a() {
        this(null, 0L, 3, null);
    }

    public static /* synthetic */ a copy$default(a aVar, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aVar.game_token;
        }
        if ((i & 2) != 0) {
            j = aVar.expire_time;
        }
        return aVar.copy(str, j);
    }

    public final String component1() {
        return this.game_token;
    }

    public final long component2() {
        return this.expire_time;
    }

    public final a copy(String str, long j) {
        return new a(str, j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (a.b.b.c.m(this.game_token, aVar.game_token)) {
                    if (this.expire_time == aVar.expire_time) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.game_token;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.expire_time;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "GameTokenBean(game_token=" + this.game_token + ", expire_time=" + this.expire_time + ")";
    }

    public a(String str, long j) {
        this.game_token = str;
        this.expire_time = j;
    }

    public /* synthetic */ a(String str, long j, int i, a.b.b.a aVar) {
        this((i & 1) != 0 ? (String) null : str, (i & 2) != 0 ? 0L : j);
    }

    public final String getGame_token() {
        return this.game_token;
    }

    public final void setGame_token(String str) {
        this.game_token = str;
    }

    public final long getExpire_time() {
        return this.expire_time;
    }

    public final void setExpire_time(long j) {
        this.expire_time = j;
    }
}
