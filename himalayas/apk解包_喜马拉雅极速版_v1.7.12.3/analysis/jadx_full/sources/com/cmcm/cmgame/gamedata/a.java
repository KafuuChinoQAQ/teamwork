package com.cmcm.cmgame.gamedata;

import com.sina.weibo.sdk.auth.Oauth2AccessToken;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @com.google.gson.a.c("quitGameConfirmFlag")
    private boolean d;

    @com.google.gson.a.c("mute")
    private boolean g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.gson.a.c("appid")
    private String f2576a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.gson.a.c("apphost")
    private String f2577b = "";

    @com.google.gson.a.c("defaultGameList")
    private boolean c = true;

    @com.google.gson.a.c("account_info")
    private C0093a aNX = new C0093a();

    @com.google.gson.a.c("tt_info")
    private c aNY = new c();

    /* JADX INFO: renamed from: com.cmcm.cmgame.gamedata.a$a, reason: collision with other inner class name */
    public static final class C0093a {

        @com.google.gson.a.c(Oauth2AccessToken.KEY_UID)
        private Long aNZ = 0L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @com.google.gson.a.c("token")
        private String f2578b = "";

        @com.google.gson.a.c("gameToken")
        private String c = "";
    }

    public final String getAppId() {
        return this.f2576a;
    }

    public final void setAppId(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.f2576a = str;
    }

    public final void bl(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.f2577b = str;
    }

    public final String xP() {
        return this.f2577b;
    }

    public final boolean xQ() {
        return this.c;
    }

    public final void bb(boolean z) {
        this.d = z;
    }

    public final boolean xR() {
        return this.d;
    }

    public final void a(C0093a c0093a) {
        a.b.b.c.i(c0093a, "<set-?>");
        this.aNX = c0093a;
    }

    public final void a(c cVar) {
        a.b.b.c.i(cVar, "<set-?>");
        this.aNY = cVar;
    }

    public final c xS() {
        return this.aNY;
    }

    public final void bc(boolean z) {
        this.g = z;
    }

    public final boolean xT() {
        return this.g;
    }

    public static final class c {

        @com.google.gson.a.c("express_banner_config")
        private b aOa;

        @com.google.gson.a.c("express_interaction_config")
        private b aOb;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @com.google.gson.a.c("reward_video_id")
        private String f2581a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @com.google.gson.a.c("banner_id")
        private String f2582b = "";

        @com.google.gson.a.c("inter_id")
        private String c = "";

        @com.google.gson.a.c("inter_end_id")
        private String d = "";

        @com.google.gson.a.c("full_video_id")
        private String e = "";

        @com.google.gson.a.c("native_banner_id")
        private String f = "";

        @com.google.gson.a.c("loading_native_id")
        private String g = "";

        @com.google.gson.a.c("express_banner_id")
        private String h = "";

        @com.google.gson.a.c("express_interaction_id")
        private String i = "";

        public final String getRewardVideoId() {
            return this.f2581a;
        }

        public final void setRewardVideoId(String str) {
            this.f2581a = str;
        }

        public final String getBannerId() {
            return this.f2582b;
        }

        public final String getInterId() {
            return this.c;
        }

        public final String getFullVideoId() {
            return this.e;
        }

        public final void setFullVideoId(String str) {
            this.e = str;
        }

        public final String getNative_banner_id() {
            return this.f;
        }

        public final String xW() {
            return this.g;
        }

        public final String getExpressBannerId() {
            return this.h;
        }

        public final String getExpressInteractionId() {
            return this.i;
        }

        public final void setExpressInteractionId(String str) {
            this.i = str;
        }

        public final b xX() {
            return this.aOa;
        }

        public final b xY() {
            return this.aOb;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @com.google.gson.a.c("express_width")
        private int f2579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @com.google.gson.a.c("express_height")
        private int f2580b;

        public final int xU() {
            return this.f2579a;
        }

        public final int xV() {
            return this.f2580b;
        }
    }
}
