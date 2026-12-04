package com.cmcm.cmgame.utils;

import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static final t aPy = new t();

    private t() {
    }

    public static final boolean d(String str, int i, int i2) {
        a.b.b.c.i(str, "gameId");
        int iA = aPy.a(str);
        if (iA < i) {
            ai.j("key_first_play_num_" + str, iA + 1);
            return false;
        }
        if (!ai.a("key_first_play_first_" + str, false)) {
            ai.c("key_first_play_first_" + str, true);
            return true;
        }
        if (aPy.c()) {
            int iB = aPy.b();
            if (iB < i2) {
                ai.j("key_today_play_game_num_", iB + 1);
                return false;
            }
            ai.j("key_today_play_game_num_", 0);
            return true;
        }
        ai.j("key_today_play_game_num_", 0);
        return false;
    }

    private final int b() {
        return ai.a("key_today_play_game_num_", 0);
    }

    private final boolean c() {
        long jB = ai.b("key_last_play_game_", 0L);
        ai.a("key_last_play_game_", System.currentTimeMillis());
        if (jB == 0) {
            return false;
        }
        return a(jB);
    }

    public final boolean a(long j) {
        Date date = new Date(j);
        Calendar calendar = Calendar.getInstance();
        a.b.b.c.h(calendar, "nowCalendar");
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance();
        a.b.b.c.h(calendar2, "dateCalendar");
        calendar2.setTime(date);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    private final int a(String str) {
        return ai.a("key_first_play_num_" + str, 0);
    }

    public static final void e(String str, int i, int i2) {
        if (str == null) {
            com.cmcm.cmgame.h hVarYJ = m.yJ();
            if (hVarYJ != null) {
                hVarYJ.c("", i, i2);
                return;
            }
            return;
        }
        com.cmcm.cmgame.h hVarYJ2 = m.yJ();
        if (hVarYJ2 != null) {
            hVarYJ2.c(str, i, i2);
        }
    }

    public static final com.cmcm.cmgame.gamedata.b.b xZ() {
        com.cmcm.cmgame.gamedata.b.b bVarXt = com.cmcm.cmgame.a.a.aMc.xt();
        if (bVarXt != null) {
            return bVarXt;
        }
        com.cmcm.cmgame.a.a.aMc.a(com.cmcm.cmgame.gamedata.b.xZ());
        return com.cmcm.cmgame.a.a.aMc.xt();
    }

    public static final int a(String str, String str2, int i) {
        Map<String, com.cmcm.cmgame.gamedata.b.m> map;
        Map<String, com.cmcm.cmgame.gamedata.b.m> map2;
        a.b.b.c.i(str2, com.ximalaya.ting.android.hybridview.e.a.KEY);
        com.cmcm.cmgame.gamedata.b.b bVarXZ = xZ();
        if ((bVarXZ != null ? bVarXZ.getAdConfig() : null) != null) {
            String strF = m.f();
            Map<String, Map<String, Map<String, com.cmcm.cmgame.gamedata.b.m>>> adConfig = bVarXZ.getAdConfig();
            if (adConfig == null) {
                a.b.b.c.aBz();
            }
            Map<String, Map<String, com.cmcm.cmgame.gamedata.b.m>> map3 = adConfig.get(strF);
            if (map3 != null && (map2 = map3.get("interactionADConfig")) != null) {
                com.cmcm.cmgame.gamedata.b.m mVar = map2.get(str);
                if (mVar != null) {
                    if (a.b.b.c.m("interaction_ad_probability", str2)) {
                        return mVar.getProbability();
                    }
                    if (a.b.b.c.m("firstinteractiondelay", str2)) {
                        return mVar.getFirstinteractiondelay();
                    }
                    if (a.b.b.c.m("dailydelay", str2)) {
                        return mVar.getDailydelay();
                    }
                    if (a.b.b.c.m("loading_ad_countdown_time", str2)) {
                        return mVar.getLoadingAdCountDownTime();
                    }
                }
                com.cmcm.cmgame.gamedata.b.m mVar2 = map2.get("default");
                if (mVar2 != null) {
                    if (a.b.b.c.m("interaction_ad_probability", str2)) {
                        return mVar2.getProbability();
                    }
                    if (a.b.b.c.m("firstinteractiondelay", str2)) {
                        return mVar2.getFirstinteractiondelay();
                    }
                    if (a.b.b.c.m("dailydelay", str2)) {
                        return mVar2.getDailydelay();
                    }
                    if (a.b.b.c.m("loading_ad_countdown_time", str2)) {
                        return mVar2.getLoadingAdCountDownTime();
                    }
                }
            }
            Map<String, Map<String, Map<String, com.cmcm.cmgame.gamedata.b.m>>> adConfig2 = bVarXZ.getAdConfig();
            if (adConfig2 == null) {
                a.b.b.c.aBz();
            }
            Map<String, Map<String, com.cmcm.cmgame.gamedata.b.m>> map4 = adConfig2.get("common");
            if (map4 != null && (map = map4.get("interactionADConfig")) != null) {
                com.cmcm.cmgame.gamedata.b.m mVar3 = map.get(str);
                if (mVar3 != null) {
                    if (a.b.b.c.m("interaction_ad_probability", str2)) {
                        return mVar3.getProbability();
                    }
                    if (a.b.b.c.m("firstinteractiondelay", str2)) {
                        return mVar3.getFirstinteractiondelay();
                    }
                    if (a.b.b.c.m("dailydelay", str2)) {
                        return mVar3.getDailydelay();
                    }
                    if (a.b.b.c.m("loading_ad_countdown_time", str2)) {
                        return mVar3.getLoadingAdCountDownTime();
                    }
                }
                com.cmcm.cmgame.gamedata.b.m mVar4 = map.get("default");
                if (mVar4 != null) {
                    if (a.b.b.c.m("interaction_ad_probability", str2)) {
                        return mVar4.getProbability();
                    }
                    if (a.b.b.c.m("firstinteractiondelay", str2)) {
                        return mVar4.getFirstinteractiondelay();
                    }
                    if (a.b.b.c.m("dailydelay", str2)) {
                        return mVar4.getDailydelay();
                    }
                    if (a.b.b.c.m("loading_ad_countdown_time", str2)) {
                        return mVar4.getLoadingAdCountDownTime();
                    }
                }
            }
        }
        return i;
    }
}
