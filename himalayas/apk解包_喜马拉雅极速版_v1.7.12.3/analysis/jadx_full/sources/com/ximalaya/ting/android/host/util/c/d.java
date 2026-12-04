package com.ximalaya.ting.android.host.util.c;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.view.dialog.j;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.e;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.manager.t.f;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.live.program.Program;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.live.schedule.Schedule;
import com.ximalaya.ting.android.opensdk.model.statistic.RecordModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static boolean cpt = false;

    public interface a {
        void onError(int i, String str);

        void onSuccess();
    }

    public static boolean afY() {
        return true;
    }

    public static void a(final Context context, final Track track, final boolean z, final View view) {
        if (track == null) {
            return;
        }
        boolean z2 = !TextUtils.isEmpty(track.getDownloadedSaveFilePath());
        if (i(track)) {
            c.a(new c.a() { // from class: com.ximalaya.ting.android.host.util.c.d.1
                @Override // com.ximalaya.ting.android.host.util.c.c.a
                public void VE() {
                    com.ximalaya.ting.android.opensdk.player.a.eS(context.getApplicationContext()).h(Arrays.asList(track), 0);
                    Bundle bundle = new Bundle();
                    bundle.putLong("roomId", track.getLiveRoomId());
                    bundle.putLong(com.ximalaya.ting.android.host.xdcs.a.b.LIVE_ID, track.getDataId());
                    d.a(context, bundle, false, view);
                }

                @Override // com.ximalaya.ting.android.host.util.c.c.a
                public void VF() {
                    com.ximalaya.ting.android.opensdk.player.a.eS(context.getApplicationContext()).i(Arrays.asList(track), 0);
                }
            }, z2);
        } else {
            c.a(new c.a() { // from class: com.ximalaya.ting.android.host.util.c.d.10
                @Override // com.ximalaya.ting.android.host.util.c.c.a
                public void VE() {
                    e.Sj().Sk();
                    com.ximalaya.ting.android.opensdk.player.a.eS(context.getApplicationContext()).h(Arrays.asList(track), 0);
                    if (track.getPlaySource() == 31) {
                        d.b(context, z, view);
                        return;
                    }
                    if (track.isWeikeTrack) {
                        if (!track.isWeikeSimplePlay) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("key_live_roomid", track.getWeikeRoomId());
                            bundle.putLong("key_live_lessonid", track.getWeikeLessonId());
                            d.b(context, bundle, z, view);
                            return;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("key_live_roomid", track.getWeikeRoomId());
                        bundle2.putLong("key_live_lessonid", track.getWeikeLessonId());
                        bundle2.putBoolean("key_is_weike_simpleplay", true);
                        d.c(context, bundle2, z, view);
                        return;
                    }
                    if (track.getType() != 4) {
                        d.a(context, z, view);
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("track_id", track.getDataId());
                    d.d(context, bundle3, z, view);
                }

                @Override // com.ximalaya.ting.android.host.util.c.c.a
                public void VF() {
                    com.ximalaya.ting.android.opensdk.player.a.eS(context.getApplicationContext()).i(Arrays.asList(track), 0);
                }
            }, z2, c.g(track));
        }
    }

    public static void b(Context context, Track track, boolean z, View view) {
        if (track == null) {
            return;
        }
        e.Sj().Sk();
        com.ximalaya.ting.android.opensdk.player.a.eS(context.getApplicationContext()).h(Arrays.asList(track), 0);
        if (track.getPlaySource() == 31) {
            b(context, z, view);
        } else {
            a(context, z, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context, boolean z, View view) {
        a(context, z, view, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, boolean z, View view) {
        a(context, z, view, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context, Bundle bundle, boolean z, View view) {
        if (z) {
            if (context instanceof MainActivity) {
                ((MainActivity) context).a(view, bundle);
                return;
            }
            Activity topActivity = MainApplication.getTopActivity();
            if (topActivity instanceof MainActivity) {
                ((MainActivity) topActivity).a(view, bundle);
                return;
            }
            return;
        }
        f.XM().kA(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context, boolean z, View view, int i) {
        if (z) {
            if (context instanceof MainActivity) {
                ((MainActivity) context).K(view, i);
                return;
            }
            Activity topActivity = MainApplication.getTopActivity();
            if (topActivity instanceof MainActivity) {
                ((MainActivity) topActivity).K(view, i);
                return;
            }
            return;
        }
        f.XM().kA(i);
    }

    public static void a(Context context, List<Track> list, int i, View view) {
        a(context, list, i, true, view);
    }

    public static void a(final Context context, final List<Track> list, final int i, final boolean z, final View view) {
        if (list == null || list.isEmpty() || i < 0 || i >= list.size()) {
            return;
        }
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResource();
        Track track = list.get(i);
        if (track == null) {
            return;
        }
        c.a(new c.a() { // from class: com.ximalaya.ting.android.host.util.c.d.11
            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VE() {
                e.Sj().Sk();
                com.ximalaya.ting.android.opensdk.player.a.eS(context).h(list, i);
                if (((Track) list.get(0)).getPlaySource() == 31) {
                    d.b(context, z, view);
                    return;
                }
                if (!((Track) list.get(0)).isWeikeTrack) {
                    d.a(context, z, view);
                    return;
                }
                if (!((Track) list.get(0)).isWeikeSimplePlay) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("key_live_roomid", ((Track) list.get(0)).getWeikeRoomId());
                    bundle.putLong("key_live_lessonid", ((Track) list.get(0)).getWeikeLessonId());
                    d.b(context, bundle, z, view);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("key_live_roomid", ((Track) list.get(0)).getWeikeRoomId());
                bundle2.putLong("key_live_lessonid", ((Track) list.get(0)).getWeikeLessonId());
                bundle2.putBoolean("key_is_weike_simpleplay", true);
                d.c(context, bundle2, z, view);
            }

            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VF() {
                com.ximalaya.ting.android.opensdk.player.a.eS(context).i(list, i);
            }
        }, !TextUtils.isEmpty(track.getDownloadedSaveFilePath()), c.g(track));
    }

    public static void b(Context context, List<Track> list, int i, boolean z, View view) {
        if (context == null || list == null || list.isEmpty()) {
            return;
        }
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResource();
        e.Sj().Sk();
        com.ximalaya.ting.android.opensdk.player.a.eS(context.getApplicationContext()).h(list, i);
        if (list.get(0).getPlaySource() == 31) {
            b(context, z, view);
        } else {
            a(context, z, view);
        }
    }

    public static void a(Context context, com.ximalaya.ting.android.opensdk.model.track.a<Track> aVar, int i, boolean z, View view) {
        if (context == null || aVar == null || l.c(aVar.getTracks())) {
            return;
        }
        List<T> tracks = aVar.getTracks();
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResource();
        e.Sj().Sk();
        com.ximalaya.ting.android.opensdk.player.a.eS(context.getApplicationContext()).a(aVar, i);
        if (((Track) tracks.get(0)).getPlaySource() == 31) {
            b(context, z, view);
        } else {
            a(context, z, view);
        }
    }

    public static boolean j(Context context, long j) {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(context).alh();
        if (playableModelAlh == null || !(playableModelAlh instanceof Track)) {
            return false;
        }
        Track track = (Track) playableModelAlh;
        return com.ximalaya.ting.android.opensdk.player.a.eS(context).isPlaying() && track.getAlbum() != null && track.getAlbum().getAlbumId() == j;
    }

    public static Track eI(Context context) {
        return com.ximalaya.ting.android.opensdk.player.a.eS(context).eT(true);
    }

    public static long eJ(Context context) {
        Track trackEI = eI(context);
        if (trackEI != null) {
            return trackEI.getDataId();
        }
        return -1L;
    }

    public static boolean b(Context context, Track track) {
        return track.equals(com.ximalaya.ting.android.opensdk.player.a.eS(context).alh());
    }

    public static boolean c(Context context, Track track) {
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(context);
        PlayableModel playableModelAlh = aVarES.alh();
        return playableModelAlh != null && playableModelAlh.equals(track) && aVarES.isPlaying();
    }

    public static void a(final Context context, long j, final View view, final int i, final boolean z, boolean z2) {
        int iIndexOf;
        Track track = new Track();
        track.setDataId(j);
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(context);
        List<Track> listAlo = aVarES.alo();
        if (z2 && listAlo != null && listAlo.size() != 0 && listAlo.contains(track) && (iIndexOf = listAlo.indexOf(track)) >= 0) {
            aVarES.play(iIndexOf);
            if (context instanceof MainActivity) {
                ((MainActivity) context).K(view, 2);
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j + "");
        CommonRequestM.getTrackInfoDetail(map, new com.ximalaya.ting.android.opensdk.b.c<TrackM>() { // from class: com.ximalaya.ting.android.host.util.c.d.12
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(TrackM trackM) {
                if (trackM != null) {
                    trackM.setPlaySource(i);
                    trackM.setUpdateStatus(true);
                    e.Sj().Sk();
                    d.a(context, trackM, z, view);
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                g.fz(str);
            }
        });
    }

    public static void b(final Context context, final com.ximalaya.ting.android.opensdk.model.track.a aVar, final int i, final boolean z, final View view) {
        boolean zIsDownloadedAndFileExist;
        if (aVar == null || aVar.getTracks() == null || aVar.getTracks().size() == 0 || i >= aVar.getTracks().size() || i < 0) {
            return;
        }
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResource();
        Object obj = aVar.getTracks().get(i);
        int iG = 0;
        if (obj instanceof Track) {
            Track track = (Track) obj;
            iG = c.g(track);
            zIsDownloadedAndFileExist = p.getDownloadService().isDownloadedAndFileExist(track);
        } else {
            zIsDownloadedAndFileExist = false;
        }
        c.a(new c.a() { // from class: com.ximalaya.ting.android.host.util.c.d.13
            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VE() {
                if (z) {
                    com.ximalaya.ting.android.opensdk.player.a.eS(context).eY(true);
                }
                e.Sj().Sk();
                com.ximalaya.ting.android.opensdk.player.a.eS(context).a(aVar, i);
                if (!(aVar.getTracks().get(0) instanceof Track) || ((Track) aVar.getTracks().get(0)).getPlaySource() != 31) {
                    d.a(context, z, view);
                } else {
                    d.b(context, z, view);
                }
            }

            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VF() {
                com.ximalaya.ting.android.opensdk.player.a.eS(context).b(aVar, i);
            }
        }, zIsDownloadedAndFileExist, iG);
    }

    public static void dD(final Context context) {
        c.a(new c.a() { // from class: com.ximalaya.ting.android.host.util.c.d.14
            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VF() {
            }

            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VE() {
                com.ximalaya.ting.android.opensdk.player.a.eS(context).play();
            }
        }, !com.ximalaya.ting.android.opensdk.player.a.eS(context).alq(), c.g(com.ximalaya.ting.android.opensdk.player.a.eS(context).alh()));
    }

    public static void f(final Context context, final int i, boolean z) {
        if (z) {
            com.ximalaya.ting.android.opensdk.player.a.eS(context).play(i);
        } else {
            c.a(new c.a() { // from class: com.ximalaya.ting.android.host.util.c.d.15
                @Override // com.ximalaya.ting.android.host.util.c.c.a
                public void VF() {
                }

                @Override // com.ximalaya.ting.android.host.util.c.c.a
                public void VE() {
                    com.ximalaya.ting.android.opensdk.player.a.eS(context).play(i);
                }
            }, z, c.g(com.ximalaya.ting.android.opensdk.player.a.eS(context).me(i)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context, com.ximalaya.ting.android.opensdk.model.track.a<TrackM> aVar, int i, View view, boolean z) {
        Iterator it = aVar.getTracks().iterator();
        while (it.hasNext()) {
            ((Track) it.next()).setPlaySource(18);
        }
        b(context, aVar, i, z, view);
    }

    private static com.ximalaya.ting.android.opensdk.model.track.a<Track> a(Context context, long j, List<Track> list) {
        boolean zH;
        com.ximalaya.ting.android.opensdk.model.track.a<Track> aVar = new com.ximalaya.ting.android.opensdk.model.track.a<>();
        aVar.setTracks(list);
        HashMap map = new HashMap();
        try {
            zH = i.UU().UF().h(context, j);
        } catch (Exception e) {
            e.printStackTrace();
            zH = true;
        }
        map.put("local_is_asc", String.valueOf(zH ? false : true));
        aVar.setParams(map);
        return aVar;
    }

    public static void a(Context context, boolean z, Track track, a aVar) {
        a(context, z, track, aVar, true);
    }

    public static void a(final Context context, final boolean z, final Track track, final a aVar, final boolean z2) {
        String str;
        int iAu;
        SubordinatedAlbum album;
        boolean zH;
        if (p.getDownloadService().isDownloadedAndFileExist(track) && (album = track.getAlbum()) != null) {
            List<Track> downloadedTrackListInAlbumSorted = p.getDownloadService().getDownloadedTrackListInAlbumSorted(album.getAlbumId());
            try {
                zH = i.UU().UF().h(context, album.getAlbumId());
            } catch (Exception e) {
                e.printStackTrace();
                zH = true;
            }
            if (!zH) {
                Collections.reverse(downloadedTrackListInAlbumSorted);
            }
            if (downloadedTrackListInAlbumSorted != null && downloadedTrackListInAlbumSorted.size() > 0) {
                Iterator<Track> it = downloadedTrackListInAlbumSorted.iterator();
                while (it.hasNext()) {
                    it.next().setPlaySource(18);
                }
                int iIndexOf = downloadedTrackListInAlbumSorted.indexOf(track);
                if (iIndexOf >= 0) {
                    if (z) {
                        b(context, a(context, album.getAlbumId(), downloadedTrackListInAlbumSorted), iIndexOf, z2, (View) null);
                    } else {
                        com.ximalaya.ting.android.opensdk.player.a.eS(context).b(a(context, album.getAlbumId(), downloadedTrackListInAlbumSorted), iIndexOf);
                    }
                }
                if (aVar != null) {
                    aVar.onSuccess();
                    return;
                }
                return;
            }
        }
        final HashMap map = new HashMap();
        if (track.getAlbum() != null) {
            str = track.getAlbum().getAlbumId() + "";
        } else {
            str = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, str);
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
        com.ximalaya.ting.android.routeservice.service.c.b bVar = (com.ximalaya.ting.android.routeservice.service.c.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.b.class);
        if (bVar != null) {
            iAu = bVar.au(track.getAlbum() != null ? track.getAlbum().getAlbumId() : 0L);
        } else {
            iAu = 0;
        }
        map.put("asc", String.valueOf(iAu == 0));
        CommonRequestM.getPlayHistory(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.util.c.d.16
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar2) {
                if (bVar2 != null && bVar2.getList() != null) {
                    if (bVar2.getList().indexOf(track) == -1) {
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.onError(-1, context.getResources().getString(com.ximalaya.ting.android.host.a.h.host_track_deleted));
                            return;
                        }
                        return;
                    }
                    int pageId = bVar2.getPageId();
                    int maxPageId = bVar2.getMaxPageId();
                    bVar2.getTotalCount();
                    map.put("page", pageId + "");
                    map.put("total_page", maxPageId + "");
                    map.put("pre_page", (pageId + (-1)) + "");
                    if (bVar2.getList() != null) {
                        a aVar3 = aVar;
                        if (aVar3 != null) {
                            aVar3.onSuccess();
                        }
                        if (z) {
                            d.a(context, (com.ximalaya.ting.android.opensdk.model.track.a<TrackM>) com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar2), bVar2.getList().indexOf(track), (View) null, z2);
                            return;
                        } else {
                            com.ximalaya.ting.android.opensdk.player.a.eS(context).b(com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar2), bVar2.getList().indexOf(track));
                            return;
                        }
                    }
                    a aVar4 = aVar;
                    if (aVar4 != null) {
                        aVar4.onError(-1, bVar2.getMsg());
                        return;
                    }
                    return;
                }
                a aVar5 = aVar;
                if (aVar5 != null) {
                    aVar5.onError(-1, context.getResources().getString(com.ximalaya.ting.android.host.a.h.host_network_error));
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                SubordinatedAlbum album2 = track.getAlbum();
                if (album2 != null) {
                    List<Track> downloadedTrackListInAlbum = p.getDownloadService().getDownloadedTrackListInAlbum(album2.getAlbumId());
                    com.ximalaya.ting.android.host.util.c.a.ah(downloadedTrackListInAlbum);
                    if (downloadedTrackListInAlbum != null && downloadedTrackListInAlbum.size() > 0) {
                        Iterator<Track> it2 = downloadedTrackListInAlbum.iterator();
                        while (it2.hasNext()) {
                            it2.next().setPlaySource(18);
                        }
                        int iIndexOf2 = downloadedTrackListInAlbum.indexOf(track);
                        if (iIndexOf2 >= 0) {
                            d.a(context, downloadedTrackListInAlbum, iIndexOf2, (View) null);
                            a aVar2 = aVar;
                            if (aVar2 != null) {
                                aVar2.onError(-1, str2 + "");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.onError(i, str2 + "");
                }
            }
        });
    }

    public static void eK(Context context) {
        com.ximalaya.ting.android.opensdk.player.a.eS(context).alk();
    }

    public static void eL(Context context) {
        com.ximalaya.ting.android.opensdk.player.a.eS(context).all();
    }

    public static void eM(Context context) {
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(context);
        if (aVarES.isPlaying()) {
            aVarES.pause();
        } else {
            dD(context);
        }
    }

    public static void dC(Context context) {
        com.ximalaya.ting.android.opensdk.player.a.eS(context).pause();
    }

    public static void p(Context context, boolean z) {
        com.ximalaya.ting.android.opensdk.player.a.eS(context).eW(z);
    }

    public static void a(Context context, RecordModel recordModel) {
        com.ximalaya.ting.android.opensdk.player.a.eS(context).a(recordModel);
    }

    public static boolean k(Context context, long j) {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(context).alh();
        return playableModelAlh != null && playableModelAlh.getDataId() == j;
    }

    public static boolean l(Context context, long j) {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(context).alh();
        if (playableModelAlh == null) {
            return false;
        }
        if (PlayableModel.KIND_SCHEDULE.equals(playableModelAlh.getKind()) && ((Schedule) playableModelAlh).getRadioId() == j) {
            return true;
        }
        if (PlayableModel.KIND_RADIO.equals(playableModelAlh.getKind()) && ((Radio) playableModelAlh).getDataId() == j) {
            return true;
        }
        return playableModelAlh != null && playableModelAlh.getDataId() == j;
    }

    public static void a(FragmentActivity fragmentActivity, long j, String str, View view) {
        try {
            e.Sj().Sk();
            i.UQ().UC().a(fragmentActivity, j, "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(final FragmentActivity fragmentActivity, final long j) {
        i.d(new i.a() { // from class: com.ximalaya.ting.android.host.util.c.d.2
            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
            public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar) {
                if (aVar == null || aVar != com.ximalaya.ting.android.host.manager.bundleframework.a.bZq) {
                    return;
                }
                i.a(this);
                try {
                    e.Sj().Sk();
                    i.UQ().UC().a(fragmentActivity, 0L, j);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static void a(final FragmentActivity fragmentActivity, final Radio radio, final boolean z, final View view) {
        if (radio == null) {
            return;
        }
        c.a(new c.a() { // from class: com.ximalaya.ting.android.host.util.c.d.3
            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VF() {
            }

            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VE() {
                if (z) {
                    com.ximalaya.ting.android.opensdk.player.a.eS(fragmentActivity).eY(true);
                }
                e.Sj().Sk();
                com.ximalaya.ting.android.opensdk.player.a.eS(fragmentActivity).d(radio);
                d.a(fragmentActivity, z, view, 0);
            }
        }, false, 0);
    }

    public static void a(Context context, Radio radio, boolean z, View view) {
        a(context, radio, z, view, false);
    }

    public static void b(Context context, Radio radio, boolean z, View view) {
        a(context, radio, z, view, true);
    }

    public static void a(final Context context, final Radio radio, final boolean z, final View view, final boolean z2) {
        if (radio == null || context == null || radio.getDataId() == 0) {
            return;
        }
        e.Sj().Sk();
        c.a(new c.a() { // from class: com.ximalaya.ting.android.host.util.c.d.4
            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VF() {
            }

            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VE() {
                d.cpt = true;
                if (!TextUtils.isEmpty(radio.getRate24AacUrl()) && !TextUtils.isEmpty(radio.getRate24TsUrl()) && !TextUtils.isEmpty(radio.getRate64AacUrl()) && !TextUtils.isEmpty(radio.getRate64TsUrl())) {
                    d.b(context, radio, z, view, z2);
                    return;
                }
                HashMap map = new HashMap();
                map.put("radioId", String.valueOf(radio.getDataId()));
                CommonRequestM.getCurrentRadioProgram(map, new com.ximalaya.ting.android.opensdk.b.c<Program>() { // from class: com.ximalaya.ting.android.host.util.c.d.4.1
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Program program) {
                        d.b(context, radio, z, view, z2);
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str) {
                        d.b(context, radio, z, view, z2);
                    }
                }, radio);
            }
        }, false, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final Context context, final Radio radio, boolean z, View view, boolean z2) {
        try {
            m.fr(context).av("play_last_radio", new Gson().toJson(radio));
        } catch (Exception e) {
            e.printStackTrace();
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw new RuntimeException(e.toString());
            }
        }
        if (z) {
            com.ximalaya.ting.android.opensdk.player.a.eS(context).eY(true);
        }
        if (!z2 && l(context, radio.getDataId())) {
            if (!com.ximalaya.ting.android.opensdk.player.a.eS(context).isPlaying()) {
                dD(context);
            }
            a(context, z, view, 1);
            return;
        }
        a(context, z, view, 1);
        HashMap map = new HashMap();
        map.put("radioId", radio.getDataId() + "");
        map.put("device", "android");
        map.put("statpage", "tab@发现_广播");
        String str = view + "";
        if (str.contains("recommend_radio1")) {
            map.put("statEvent", "pageview/radio@" + radio.getDataId());
            map.put("statmodule", "推荐电台");
            map.put("statposition", "1");
        }
        if (str.contains("recommend_radio2")) {
            map.put("statEvent", "pageview/radio@" + radio.getDataId());
            map.put("statmodule", "推荐电台");
            map.put("statposition", "2");
        }
        if (str.contains("recommend_radio3")) {
            map.put("statEvent", "pageview/radio@" + radio.getDataId());
            map.put("statmodule", "推荐电台");
            map.put("statposition", Event.VALUE_TYPE_SOURCE_MODULE);
        }
        if (str.contains("top_radio1_holder")) {
            map.put("statEvent", "pageview/radio@" + radio.getDataId());
            map.put("statmodule", "排行榜");
            map.put("statposition", "1");
        }
        if (str.contains("top_radio2_holder")) {
            map.put("statEvent", "pageview/radio@" + radio.getDataId());
            map.put("statmodule", "排行榜");
            map.put("statposition", "2");
        }
        if (str.contains("top_radio3_holder")) {
            map.put("statEvent", "pageview/radio@" + radio.getDataId());
            map.put("statmodule", "排行榜");
            map.put("statposition", Event.VALUE_TYPE_SOURCE_MODULE);
        }
        CommonRequestM.getProgressSchedules(map, new com.ximalaya.ting.android.opensdk.b.c<Map<String, List<Schedule>>>() { // from class: com.ximalaya.ting.android.host.util.c.d.5
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Map<String, List<Schedule>> map2) {
                Context context2;
                if (map2.containsKey("ret") || map2.isEmpty() || !map2.containsKey("todaySchedules")) {
                    Schedule scheduleH = com.ximalaya.ting.android.opensdk.util.i.h(radio);
                    if (scheduleH == null && (context2 = context) != null) {
                        com.ximalaya.ting.android.framework.g.a.c.makeText(context2, com.ximalaya.ting.android.host.a.h.host_net_error, 0).show();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(scheduleH);
                    d.e(context, arrayList, -1);
                    d.cpt = false;
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < com.ximalaya.ting.android.host.util.b.c.cnw.length; i++) {
                    if (map2.containsKey(com.ximalaya.ting.android.host.util.b.c.cnw[i])) {
                        arrayList2.addAll(map2.get(com.ximalaya.ting.android.host.util.b.c.cnw[i]));
                    }
                }
                d.e(context, arrayList2, -1);
                d.cpt = false;
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                if (context instanceof MainActivity) {
                    g.fz(str2);
                }
            }
        }, radio);
    }

    private static void a(final Context context, final List<Schedule> list, final int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        e.Sj().Sk();
        if (z) {
            c.a(new c.a() { // from class: com.ximalaya.ting.android.host.util.c.d.6
                @Override // com.ximalaya.ting.android.host.util.c.c.a
                public void VF() {
                }

                @Override // com.ximalaya.ting.android.host.util.c.c.a
                public void VE() {
                    com.ximalaya.ting.android.opensdk.player.a.eS(context).g(list, i);
                }
            }, false, 0);
        } else {
            com.ximalaya.ting.android.opensdk.player.a.eS(context).g(list, i);
        }
    }

    public static void e(Context context, List<Schedule> list, int i) {
        a(context, list, i, false);
    }

    public static void a(final Track track, final Context context, final boolean z, final View view) {
        if (track == null) {
            return;
        }
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResource();
        final j jVar = new j(context);
        jVar.setIndeterminate(true);
        jVar.setCancelable(true);
        jVar.setMessage("加载声音详情中...");
        jVar.Lk();
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
        CommonRequestM.getTrackInfoDetail(map, new com.ximalaya.ting.android.opensdk.b.c<TrackM>() { // from class: com.ximalaya.ting.android.host.util.c.d.7
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(TrackM trackM) {
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.dismiss();
                }
                trackM.setPlaySource(track.getPlaySource());
                e.Sj().Sk();
                d.a(context, trackM, z, view);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.dismiss();
                }
            }
        });
    }

    public static void a(FragmentActivity fragmentActivity, Radio radio, View view) {
        if (fragmentActivity == null || radio == null) {
            return;
        }
        e.Sj().Sk();
        boolean zIsPlaying = com.ximalaya.ting.android.opensdk.player.a.eS(fragmentActivity).isPlaying();
        if (l(fragmentActivity, radio.getDataId())) {
            if (zIsPlaying) {
                com.ximalaya.ting.android.opensdk.player.a.eS(fragmentActivity).pause();
                return;
            } else {
                dD(fragmentActivity);
                return;
            }
        }
        if (PlayableModel.KIND_SCHEDULE.equals(radio.getKind())) {
            a((Context) fragmentActivity, radio, false, view);
        } else if (PlayableModel.KIND_RADIO.equals(radio.getKind())) {
            if (radio.isActivityLive()) {
                a(fragmentActivity, radio.getDataId(), radio.getShareUrl(), view);
            } else {
                a((Context) fragmentActivity, radio, false, view);
            }
        }
    }

    public static void a(Context context, long j, int i, View view) {
        a(context, j, i, view, true);
    }

    public static void a(Context context, long j, int i, View view, boolean z) {
        a(context, j, i, view, z, (com.ximalaya.ting.android.opensdk.b.c) null);
    }

    public static void a(final Context context, long j, final int i, final View view, final boolean z, final com.ximalaya.ting.android.opensdk.b.c cVar) {
        if (j <= 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j + "");
        CommonRequestM.getTrackInfoDetail(map, new com.ximalaya.ting.android.opensdk.b.c<TrackM>() { // from class: com.ximalaya.ting.android.host.util.c.d.8
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(TrackM trackM) {
                com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onSuccess(trackM);
                }
                e.Sj().Sk();
                if (trackM != null && trackM.getType() == 4) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("track_id", trackM.getDataId());
                    d.d(context, bundle, z, view);
                    return;
                }
                d.a(context, trackM, view, i, z);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onError(i2, str);
                }
                if (TextUtils.isEmpty(str)) {
                    str = "声音不存在";
                }
                g.fz(str);
            }
        });
    }

    public static void a(Context context, long j, long j2, View view, int i, boolean z) {
        if (j <= 0 || j2 <= 0) {
            return;
        }
        e.Sj().Sk();
        Track track = new Track();
        track.setDataId(j);
        SubordinatedAlbum subordinatedAlbum = new SubordinatedAlbum();
        subordinatedAlbum.setAlbumId(j2);
        track.setAlbum(subordinatedAlbum);
        a(context, track, view, i, z);
    }

    public static void a(Context context, Track track, View view, int i, boolean z) {
        a(context, track, view, i, z, (com.ximalaya.ting.android.opensdk.b.c) null);
    }

    public static void a(final Context context, final Track track, final View view, final int i, final boolean z, final com.ximalaya.ting.android.opensdk.b.c cVar) {
        String str;
        HashMap map = new HashMap();
        if (track.getAlbum() != null) {
            str = track.getAlbum().getAlbumId() + "";
        } else {
            str = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, str);
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
        map.put("asc", "true");
        CommonRequestM.getPlayHistory(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.util.c.d.9
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar) {
                if (bVar != null) {
                    if (bVar.getList() != null) {
                        d.a(context, (com.ximalaya.ting.android.opensdk.model.track.a<TrackM>) com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar), bVar.getList().indexOf(track), view, i, z);
                        com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                        if (cVar2 != null) {
                            cVar2.onSuccess(bVar);
                            return;
                        }
                        return;
                    }
                    com.ximalaya.ting.android.opensdk.b.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.onError(bVar.getRet(), bVar.getMsg());
                    }
                    g.fz(bVar.getMsg());
                    return;
                }
                com.ximalaya.ting.android.opensdk.b.c cVar4 = cVar;
                if (cVar4 != null) {
                    cVar4.onError(604, "服务端异常");
                }
                g.jt(com.ximalaya.ting.android.host.a.h.host_network_error);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str2) {
                com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onError(i2, str2);
                }
                if (TextUtils.isEmpty(str2)) {
                    g.jt(com.ximalaya.ting.android.host.a.h.host_network_error);
                } else {
                    g.fz(str2);
                }
            }
        });
    }

    public static boolean h(PlayableModel playableModel) {
        return playableModel != null && PlayableModel.KIND_KSONG_FLV.equals(playableModel.getKind());
    }

    public static boolean i(PlayableModel playableModel) {
        return j(playableModel) > 0;
    }

    public static long j(PlayableModel playableModel) {
        if (playableModel == null || !PlayableModel.KIND_LIVE_FLV.equals(playableModel.getKind())) {
            return -1L;
        }
        return playableModel.getDataId();
    }

    public static boolean k(PlayableModel playableModel) {
        if (playableModel == null) {
            return false;
        }
        return PlayableModel.KIND_RADIO.equals(playableModel.getKind()) || PlayableModel.KIND_SCHEDULE.equals(playableModel.getKind());
    }

    public static long l(PlayableModel playableModel) {
        if (playableModel == null || !(playableModel instanceof Radio)) {
            return -1L;
        }
        Radio radio = (Radio) playableModel;
        if (radio.isActivityLive()) {
            return radio.getActivityId();
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context, com.ximalaya.ting.android.opensdk.model.track.a<TrackM> aVar, int i, View view, int i2, boolean z) {
        Iterator it = aVar.getTracks().iterator();
        while (it.hasNext()) {
            ((Track) it.next()).setPlaySource(i2);
        }
        b(context, aVar, i, z, view);
    }

    public static boolean eN(Context context) {
        return com.ximalaya.ting.android.opensdk.player.a.eS(context).getCurrentIndex() == com.ximalaya.ting.android.opensdk.player.a.eS(context).alp() - 1 && com.ximalaya.ting.android.opensdk.player.a.eS(context).alm() == com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, Bundle bundle, boolean z, View view) {
        e.Sj().Sk();
        if (z) {
            if (context instanceof MainActivity) {
                ((MainActivity) context).b(view, bundle);
                return;
            }
            Activity topActivity = MainApplication.getTopActivity();
            if (topActivity instanceof MainActivity) {
                ((MainActivity) topActivity).b(view, bundle);
                return;
            }
            return;
        }
        f.XM().kA(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, Bundle bundle, boolean z, View view) {
        e.Sj().Sk();
        if (z) {
            if (context instanceof MainActivity) {
                ((MainActivity) context).c(view, bundle);
                return;
            }
            Activity topActivity = MainApplication.getTopActivity();
            if (topActivity instanceof MainActivity) {
                ((MainActivity) topActivity).c(view, bundle);
                return;
            }
            return;
        }
        f.XM().kA(10);
    }

    public static void d(Context context, Bundle bundle, boolean z, View view) {
        e.Sj().Sk();
        if (z) {
            if (context instanceof MainActivity) {
                ((MainActivity) context).d(view, bundle);
                return;
            }
            Activity topActivity = MainApplication.getTopActivity();
            if (topActivity instanceof MainActivity) {
                ((MainActivity) topActivity).d(view, bundle);
            }
        }
    }

    public static boolean y(Track track) {
        if (track == null) {
            return false;
        }
        if ((track.getAuthorizedType() == 1 && com.ximalaya.ting.android.host.manager.a.c.SO()) || track.isFree() || track.getSampleDuration() > 0) {
            return true;
        }
        return (track.isVipFirstListenTrack() || track.isVipTrack()) && com.ximalaya.ting.android.host.manager.a.c.SO();
    }
}
