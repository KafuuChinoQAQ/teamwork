package com.cmcm.cmgame.c;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @com.google.gson.a.c("id")
    private String gameId = "";

    @com.google.gson.a.c("lastTime")
    private long lastPlayTime;

    public final String getGameId() {
        return this.gameId;
    }

    public final void setGameId(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.gameId = str;
    }

    public final long getLastPlayTime() {
        return this.lastPlayTime;
    }

    public final void setLastPlayTime(long j) {
        this.lastPlayTime = j;
    }
}
