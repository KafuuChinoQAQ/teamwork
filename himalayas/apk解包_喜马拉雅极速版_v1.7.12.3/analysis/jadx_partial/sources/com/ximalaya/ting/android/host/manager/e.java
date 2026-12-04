package com.ximalaya.ting.android.host.manager;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private int bVT;
    private String bVV;
    private boolean bVS = false;
    private boolean bVU = false;

    private static class a {
        static e bVZ = new e();
    }

    public static e Sj() {
        return a.bVZ;
    }

    public void Sk() {
        if (this.bVS) {
            if (!g.St().getBoolean("play_recommend_start")) {
                com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "退出推荐模式");
                this.bVS = false;
                android.support.v4.content.c.N(BaseApplication.getMyApplicationContext()).f(new Intent("action_quit_recommend"));
            }
            g.St().j("play_recommend_start", false);
            this.bVV = null;
        }
    }

    public void bO(int i, int i2) {
        if (this.bVS) {
            double d = i2;
            Double.isNaN(d);
            int i3 = (int) (0.3d * d);
            Double.isNaN(d);
            int i4 = (int) (d * 0.8d);
            if (i2 <= 90) {
                if (this.bVT < 30 && i >= 30) {
                    Sl();
                }
            } else if (this.bVT < i3 && i > i3) {
                Sl();
            }
            if (this.bVT < i4 && i > i4) {
                Sm();
            }
            this.bVT = i;
        }
    }

    public void Sl() {
        bo("REALPLAY");
    }

    public void Sm() {
        bo("FULLPLAY");
    }

    public void a(long j, long j2, int i) {
        if (this.bVS) {
            a("SWITCH", j, j2, i);
        }
    }

    public void Sn() {
        if (this.bVS) {
            bo("LOGIN");
        }
    }

    public void So() {
        if (this.bVS) {
            bo("LOGOUT");
        }
    }

    private void bo(String str) {
        a(str, 0L, 0L, 0);
    }

    private void a(final String str, long j, long j2, int i) {
        long j3;
        long albumId;
        long j4;
        PlayableModel playableModelAlh;
        if (j == 0 && (playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).alh()) != null && (playableModelAlh instanceof Track)) {
            long dataId = playableModelAlh.getDataId();
            SubordinatedAlbum album = ((Track) playableModelAlh).getAlbum();
            if (album != null) {
                albumId = album.getAlbumId();
                j3 = dataId;
            } else {
                albumId = j2;
                j3 = dataId;
            }
        } else {
            j3 = j;
            albumId = j2;
        }
        int iAlp = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).alp();
        List<Track> listAlo = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).alo();
        int i2 = 0;
        if (listAlo == null || listAlo.isEmpty()) {
            j4 = 0;
        } else {
            Track track = listAlo.get(listAlo.size() - 1);
            long dataId2 = track != null ? track.getDataId() : 0L;
            for (int i3 = 0; i3 < listAlo.size(); i3++) {
                if (listAlo.get(i3).getDataId() == j3) {
                    j4 = dataId2;
                    i2 = i3;
                }
            }
            j4 = dataId2;
        }
        com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "trackId: " + j3);
        com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "albumId: " + albumId);
        com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "playListSize: " + iAlp);
        com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "index: " + i2);
        com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "lastTrackId: " + j4);
        com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "type: TRACK");
        com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "action: " + str);
        com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "percent: " + i);
        CommonRequestM.getRecommendTrackList(albumId, j3, iAlp, i2, j4, i, "TRACK", str, this.bVV, new com.ximalaya.ting.android.opensdk.b.c<List<Track>>() { // from class: com.ximalaya.ting.android.host.manager.e.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i4, String str2) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<Track> list) {
                if (list == null || list.isEmpty()) {
                    return;
                }
                e.this.a(list, str, true, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final List<Track> list, String str, boolean z, final boolean z2) {
        if ("PLAY".equals(str)) {
            com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "开始智能推荐，初始声音:");
            Iterator<Track> it = list.iterator();
            while (it.hasNext()) {
                com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", it.next().getTrackTitle());
            }
            if (this.bVU) {
                return;
            }
            this.bVU = true;
            final Runnable runnable = new Runnable() { // from class: com.ximalaya.ting.android.host.manager.e.2
                @Override // java.lang.Runnable
                public void run() {
                    e.this.bVU = false;
                    List<Track> listAlo = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).alo();
                    if (listAlo == null || listAlo.isEmpty()) {
                        e.this.bVS = true;
                        g.St().j("play_recommend_start", true);
                        com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).h(list, 0);
                        Activity mainActivity = BaseApplication.getMainActivity();
                        if (z2 && (mainActivity instanceof MainActivity)) {
                            ((MainActivity) mainActivity).K(null, 2);
                        }
                        List list2 = list;
                        e.this.r(list2 != null ? (Track) list2.get(0) : null);
                        return;
                    }
                    android.support.v4.content.c.N(BaseApplication.getMyApplicationContext()).f(new Intent("action_quit_recommend"));
                }
            };
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).alO();
            if (z) {
                try {
                    if (!i.UU().UF().a(BaseApplication.getMyApplicationContext(), new com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a.InterfaceC0227a<Void>() { // from class: com.ximalaya.ting.android.host.manager.e.3
                    })) {
                        com.ximalaya.ting.android.host.manager.p.a.Xs().post(runnable);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                runnable.run();
            }
            Intent intent = new Intent("action_enter_recommend");
            intent.putExtra("show_hint_dialog", TextUtils.isEmpty(this.bVV));
            android.support.v4.content.c.N(BaseApplication.getMyApplicationContext()).f(intent);
            return;
        }
        com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", "完整播放或切歌，追加声音:");
        Iterator<Track> it2 = list.iterator();
        while (it2.hasNext()) {
            com.ximalaya.ting.android.xmutil.d.i("PlayCompleteRecommendManager", it2.next().getTrackTitle());
        }
        Y(list);
    }

    private void Y(List<Track> list) {
        List<Track> listAlo;
        if (list == null || list.isEmpty() || (listAlo = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).alo()) == null || listAlo.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Track track : list) {
            if (!listAlo.contains(track)) {
                arrayList.add(track);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).az(arrayList);
        int currentIndex = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).getCurrentIndex();
        if (listAlo.size() + arrayList.size() > 50) {
            int size = (listAlo.size() + arrayList.size()) - 50;
            if (size <= currentIndex) {
                currentIndex = size;
            }
            for (int i = 0; i < currentIndex; i++) {
                com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).mg(0);
            }
        }
    }

    public boolean Sp() {
        return this.bVS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(Track track) {
        new com.ximalaya.ting.android.host.xdcs.a.b().setItem("recommendTrack").setTrackId(track != null ? track.getDataId() : 0L).setRecTrack(track != null ? track.getRecTrack() : "").setRecSrc(track != null ? track.getRecSrc() : "").statIting("lite-event", "enterRecommend");
    }
}
