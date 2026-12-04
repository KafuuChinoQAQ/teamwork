package com.ximalaya.ting.android.opensdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static com.ximalaya.ting.android.opensdk.player.service.c cOB = new com.ximalaya.ting.android.opensdk.player.service.c() { // from class: com.ximalaya.ting.android.opensdk.util.f.3
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kl() {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Km() {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kn() {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void bK(int i, int i2) {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void jp(int i) {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kh() {
            f.cSh = true;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Ki() {
            f.cSh = false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kj() {
            f.cSh = false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kk() {
            f.cSh = false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public boolean a(XmPlayerException xmPlayerException) {
            f.cSh = false;
            return false;
        }
    };
    public static boolean cSh = false;
    public static long cSi;
    public static long cSj;
    public static int cSk;

    public static void apC() {
        cSi = System.currentTimeMillis();
    }

    public static void fo(final Context context) {
        if (System.currentTimeMillis() - cSi > 5000 || !cSh) {
            return;
        }
        if (System.currentTimeMillis() - cSj <= 5000) {
            cSk++;
        } else {
            cSk = 0;
        }
        cSj = System.currentTimeMillis();
        cSh = false;
        if (cSk <= 3) {
            b(context, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.opensdk.model.track.a<Track>>() { // from class: com.ximalaya.ting.android.opensdk.util.f.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.opensdk.model.track.a<Track> aVar) {
                    if (aVar != null) {
                        com.ximalaya.ting.android.opensdk.player.a.eS(context).a(aVar, aVar.getPlayIndex());
                    }
                }
            });
        }
    }

    public static void b(final Context context, final com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.opensdk.model.track.a<Track>> cVar) {
        j.execute(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.util.f.2
            @Override // java.lang.Runnable
            public void run() {
                m mVar = new m(context, "ting_play_private_data", 0);
                String string = mVar.getString("history_play_list");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        com.ximalaya.ting.android.opensdk.model.track.a aVar = (com.ximalaya.ting.android.opensdk.model.track.a) new Gson().fromJson(string, new com.google.gson.c.a<com.ximalaya.ting.android.opensdk.model.track.a<Track>>() { // from class: com.ximalaya.ting.android.opensdk.util.f.2.1
                        }.getType());
                        aVar.setPlayIndex(mVar.getInt("history_play_index", 0));
                        cVar.onSuccess(aVar);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                        if (bVar != null) {
                            bVar.O("HistoryManager", "setHistoryPlayListToPlayer" + e);
                        }
                    }
                }
                com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onSuccess(null);
                }
            }
        });
    }
}
