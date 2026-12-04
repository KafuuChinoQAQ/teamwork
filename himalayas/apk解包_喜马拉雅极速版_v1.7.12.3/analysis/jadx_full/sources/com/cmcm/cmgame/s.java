package com.cmcm.cmgame;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.cmcm.cmgame.utils.ai;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static final s aNW = new s();

    private s() {
    }

    public final List<com.cmcm.cmgame.c.c> b() {
        try {
            String strA = ai.a("LASTPLAY_GAMELIST", "");
            a.b.b.c.h(strA, "jsonStr");
            if (strA.length() > 0) {
                Object objFromJson = new Gson().fromJson(strA, new a().getType());
                a.b.b.c.h(objFromJson, "Gson().fromJson(jsonStr,…PlayGameBean>>() {}.type)");
                return (List) objFromJson;
            }
        } catch (Exception e) {
            Log.e("gamesdk_GameData", "fetch last play games error", e);
        }
        return new ArrayList();
    }

    public static final class a extends com.google.gson.c.a<List<? extends com.cmcm.cmgame.c.c>> {
        a() {
        }
    }

    public final void a(String str, int i) {
        if (str == null || i < 5) {
            return;
        }
        List<com.cmcm.cmgame.c.c> listB = b();
        if (listB.isEmpty()) {
            com.cmcm.cmgame.c.c cVar = new com.cmcm.cmgame.c.c();
            cVar.setGameId(str);
            cVar.setLastPlayTime(System.currentTimeMillis());
            listB.add(cVar);
        } else {
            Iterator<T> it = listB.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (TextUtils.equals(((com.cmcm.cmgame.c.c) it.next()).getGameId(), str)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 != -1) {
                listB.remove(i2);
            }
            com.cmcm.cmgame.c.c cVar2 = new com.cmcm.cmgame.c.c();
            cVar2.setGameId(str);
            cVar2.setLastPlayTime(System.currentTimeMillis());
            listB.add(cVar2);
        }
        if (listB.size() > 3) {
            listB.remove(0);
        }
        if (!listB.isEmpty()) {
            ai.b("LASTPLAY_GAMELIST", new Gson().toJson(listB));
            if (com.cmcm.cmgame.utils.m.a() != null) {
                android.support.v4.content.c.N(com.cmcm.cmgame.utils.m.a()).f(new Intent("cmgamesdk_notifychange"));
            }
            Iterator<T> it2 = listB.iterator();
            while (it2.hasNext()) {
                Log.d("gamesdk_GameData", "gameId: " + ((com.cmcm.cmgame.c.c) it2.next()).getGameId());
            }
        }
    }
}
