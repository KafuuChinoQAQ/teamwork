package com.cmcm.cmgame.gamedata;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final c aOg = new c();

    private c() {
    }

    private final com.cmcm.cmgame.gamedata.b.a ye() {
        com.cmcm.cmgame.gamedata.b.a adInfo;
        com.cmcm.cmgame.gamedata.b.a adInfo2;
        com.cmcm.cmgame.gamedata.b.f fVarXr = com.cmcm.cmgame.a.a.aMc.xr();
        if (fVarXr != null && (adInfo2 = fVarXr.getAdInfo()) != null) {
            return adInfo2;
        }
        com.cmcm.cmgame.gamedata.b.f fVarYd = m.aOr.yd();
        if (fVarYd == null || (adInfo = fVarYd.getAdInfo()) == null) {
            return null;
        }
        return adInfo;
    }

    public static final String a() {
        String fullVideoId;
        com.cmcm.cmgame.gamedata.b.a aVarYe = aOg.ye();
        return (aVarYe == null || (fullVideoId = aVarYe.getFullVideoId()) == null) ? com.cmcm.cmgame.a.aLz.xi().xS().getFullVideoId() : fullVideoId;
    }

    public static final String b() {
        String rewardVideoId;
        com.cmcm.cmgame.gamedata.b.a aVarYe = aOg.ye();
        return (aVarYe == null || (rewardVideoId = aVarYe.getRewardVideoId()) == null) ? com.cmcm.cmgame.a.aLz.xi().xS().getRewardVideoId() : rewardVideoId;
    }

    public static final String c() {
        String bannerId;
        com.cmcm.cmgame.gamedata.b.a aVarYe = aOg.ye();
        return (aVarYe == null || (bannerId = aVarYe.getBannerId()) == null) ? com.cmcm.cmgame.a.aLz.xi().xS().getBannerId() : bannerId;
    }

    public static final String d() {
        String native_banner_id;
        com.cmcm.cmgame.gamedata.b.a aVarYe = aOg.ye();
        return (aVarYe == null || (native_banner_id = aVarYe.getNative_banner_id()) == null) ? com.cmcm.cmgame.a.aLz.xi().xS().getNative_banner_id() : native_banner_id;
    }

    public static final String e() {
        String loading_native_id;
        com.cmcm.cmgame.gamedata.b.a aVarYe = aOg.ye();
        return (aVarYe == null || (loading_native_id = aVarYe.getLoading_native_id()) == null) ? com.cmcm.cmgame.a.aLz.xi().xS().xW() : loading_native_id;
    }

    public static final String f() {
        String interId;
        com.cmcm.cmgame.gamedata.b.a aVarYe = aOg.ye();
        return (aVarYe == null || (interId = aVarYe.getInterId()) == null) ? com.cmcm.cmgame.a.aLz.xi().xS().getInterId() : interId;
    }

    public static final String g() {
        String expressBannerId;
        com.cmcm.cmgame.gamedata.b.a aVarYe = aOg.ye();
        return (aVarYe == null || (expressBannerId = aVarYe.getExpressBannerId()) == null) ? com.cmcm.cmgame.a.aLz.xi().xS().getExpressBannerId() : expressBannerId;
    }

    public static final String h() {
        String expressInteractionId;
        com.cmcm.cmgame.gamedata.b.a aVarYe = aOg.ye();
        return (aVarYe == null || (expressInteractionId = aVarYe.getExpressInteractionId()) == null) ? com.cmcm.cmgame.a.aLz.xi().xS().getExpressInteractionId() : expressInteractionId;
    }

    public static final a.b yf() {
        return com.cmcm.cmgame.a.aLz.xi().xS().xY();
    }

    public static final a.b yg() {
        return com.cmcm.cmgame.a.aLz.xi().xS().xX();
    }
}
