package com.cmcm.cmgame.gamedata.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private boolean mIsFromRemote = false;
    private List<a> mQuitGameList;

    public boolean isFromRemote() {
        return this.mIsFromRemote;
    }

    public List<a> getQuitGameList() {
        return this.mQuitGameList;
    }

    public void setFromRemote(boolean z) {
        this.mIsFromRemote = z;
    }

    public void setQuitGameList(List<a> list) {
        this.mQuitGameList = list;
    }

    public static class a {

        @com.google.gson.a.c("gameId")
        private String mGameId;

        @com.google.gson.a.c("gamelist")
        private List<String> mGameRecommendList;

        public String getGameId() {
            return this.mGameId;
        }

        public List<String> getGameRecommendList() {
            return this.mGameRecommendList;
        }
    }
}
