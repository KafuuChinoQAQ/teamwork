package com.cmcm.cmgame.gamedata.b;

import com.coloros.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final String CATEGORY_NORMAL = "normal";
    public static final a Companion = new a(null);
    public static final int TYPE_GAME = 2;
    public static final int TYPE_TITLE = 1;

    @com.google.gson.a.c("gameInfo")
    private i gameInfo;

    @com.google.gson.a.c("isLastPlayed")
    private boolean isLastPlayed;

    @com.google.gson.a.c("type")
    private int type;

    @com.google.gson.a.c("uuid")
    private String uuid = "";

    @com.google.gson.a.c(Message.TITLE)
    private String title = "";

    @com.google.gson.a.c("goTo")
    private String goTo = "";

    @com.google.gson.a.c("backTo")
    private String backTo = "";

    @com.google.gson.a.c("categoryId")
    private String categoryId = "";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(a.b.b.a aVar) {
            this();
        }
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final void setUuid(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.uuid = str;
    }

    public final boolean isLastPlayed() {
        return this.isLastPlayed;
    }

    public final void setLastPlayed(boolean z) {
        this.isLastPlayed = z;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final i getGameInfo() {
        return this.gameInfo;
    }

    public final void setGameInfo(i iVar) {
        this.gameInfo = iVar;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.title = str;
    }

    public final String getGoTo() {
        return this.goTo;
    }

    public final void setGoTo(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.goTo = str;
    }

    public final String getBackTo() {
        return this.backTo;
    }

    public final void setBackTo(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.backTo = str;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final void setCategoryId(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.categoryId = str;
    }
}
