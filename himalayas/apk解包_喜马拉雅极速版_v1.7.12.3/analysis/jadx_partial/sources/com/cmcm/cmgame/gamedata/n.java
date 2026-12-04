package com.cmcm.cmgame.gamedata;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n extends android.support.v7.g.c.a {
    public static final a aOs = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.cmcm.cmgame.gamedata.b.h> f2591b;
    private final List<com.cmcm.cmgame.gamedata.b.h> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(a.b.b.a aVar) {
            this();
        }
    }

    public n(List<com.cmcm.cmgame.gamedata.b.h> list, List<com.cmcm.cmgame.gamedata.b.h> list2) {
        this.f2591b = list;
        this.c = list2;
    }

    @Override // android.support.v7.g.c.a
    public int kB() {
        List<com.cmcm.cmgame.gamedata.b.h> list = this.f2591b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.support.v7.g.c.a
    public int kC() {
        List<com.cmcm.cmgame.gamedata.b.h> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.support.v7.g.c.a
    public boolean V(int i, int i2) {
        List<com.cmcm.cmgame.gamedata.b.h> list = this.f2591b;
        if (list == null) {
            a.b.b.c.aBz();
        }
        com.cmcm.cmgame.gamedata.b.h hVar = list.get(i);
        List<com.cmcm.cmgame.gamedata.b.h> list2 = this.c;
        if (list2 == null) {
            a.b.b.c.aBz();
        }
        return a.b.b.c.m(hVar.getUuid(), list2.get(i2).getUuid());
    }

    @Override // android.support.v7.g.c.a
    public boolean W(int i, int i2) {
        List<com.cmcm.cmgame.gamedata.b.h> list = this.f2591b;
        if (list == null) {
            a.b.b.c.aBz();
        }
        com.cmcm.cmgame.gamedata.b.h hVar = list.get(i);
        List<com.cmcm.cmgame.gamedata.b.h> list2 = this.c;
        if (list2 == null) {
            a.b.b.c.aBz();
        }
        return hVar.isLastPlayed() == list2.get(i2).isLastPlayed();
    }

    @Override // android.support.v7.g.c.a
    public Object X(int i, int i2) {
        List<com.cmcm.cmgame.gamedata.b.h> list = this.c;
        if (list == null) {
            a.b.b.c.aBz();
        }
        com.cmcm.cmgame.gamedata.b.h hVar = list.get(i2);
        Bundle bundle = new Bundle();
        if (hVar.isLastPlayed()) {
            bundle.putInt("key_show_last_play_game", 1);
        } else {
            bundle.putInt("key_show_last_play_game", -1);
        }
        return bundle;
    }
}
