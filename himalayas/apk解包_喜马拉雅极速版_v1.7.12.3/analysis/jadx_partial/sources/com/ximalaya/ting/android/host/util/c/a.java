package com.ximalaya.ting.android.host.util.c;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.host.util.v;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.util.c.a$a, reason: collision with other inner class name */
    public static class C0258a {
        public boolean coZ;
        public boolean cpa;
        public boolean cpb;
        public boolean isPlaying;
        public int playType = 0;
    }

    public static void a(final com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a, final com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a2) {
        Activity topActivity = MainApplication.getTopActivity();
        if (topActivity == null || topActivity.isFinishing()) {
            return;
        }
        new com.ximalaya.ting.android.host.view.other.a(topActivity).e((com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a) null).eJ(false).J("未连WIFI，是否允许流量下载？").d(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.util.c.a.3
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a3 = interfaceC0193a2;
                if (interfaceC0193a3 != null) {
                    interfaceC0193a3.Li();
                }
            }
        }).d("允许", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.util.c.a.2
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a3 = interfaceC0193a;
                if (interfaceC0193a3 != null) {
                    interfaceC0193a3.Li();
                }
            }
        }).e("取消", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.util.c.a.1
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a3 = interfaceC0193a2;
                if (interfaceC0193a3 != null) {
                    interfaceC0193a3.Li();
                }
            }
        }).show();
    }

    public static com.ximalaya.ting.android.host.view.other.a a(boolean z, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a2, boolean z2, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a3, boolean z3, boolean z4, boolean z5) {
        return a(z, interfaceC0193a, interfaceC0193a2, z2, interfaceC0193a3, z3, z4, z5, 0);
    }

    public static com.ximalaya.ting.android.host.view.other.a a(boolean z, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a2, boolean z2, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a3, boolean z3, boolean z4, boolean z5, int i) {
        Activity topActivity = MainApplication.getTopActivity();
        if (topActivity != null && !topActivity.isFinishing() && interfaceC0193a != null) {
            interfaceC0193a.Li();
        }
        return null;
    }

    public static com.ximalaya.ting.android.host.view.other.a a(com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a2, boolean z, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a3, boolean z2) {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        return a((aVarAkW == null || !aVarAkW.Xk() || aVarAkW.Xd()) ? false : true, interfaceC0193a, interfaceC0193a2, z, interfaceC0193a3, z2, false, false);
    }

    public static com.ximalaya.ting.android.host.view.other.a a(com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a2, boolean z, boolean z2) {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        return a((aVarAkW == null || !aVarAkW.Xk() || aVarAkW.Xd()) ? false : true, interfaceC0193a, interfaceC0193a2, z, null, z2, false, false);
    }

    public static com.ximalaya.ting.android.host.view.other.a a(com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a2, C0258a c0258a) {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        return a((aVarAkW == null || !aVarAkW.Xk() || aVarAkW.Xd()) ? false : true, interfaceC0193a, interfaceC0193a2, c0258a != null && c0258a.isPlaying, null, c0258a != null && c0258a.coZ, c0258a != null && c0258a.cpa, c0258a != null && c0258a.cpb, c0258a != null ? c0258a.playType : 0);
    }

    public static com.ximalaya.ting.android.host.view.other.a a(com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a2, boolean z, boolean z2, boolean z3) {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        return a((aVarAkW == null || !aVarAkW.Xk() || aVarAkW.Xd()) ? false : true, interfaceC0193a, interfaceC0193a2, z, null, z2, false, z3);
    }

    public static void ah(List<Track> list) {
        try {
            Collections.sort(list, new Comparator<Track>() { // from class: com.ximalaya.ting.android.host.util.c.a.4
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(Track track, Track track2) {
                    if (track.getAlbum() != null && track2.getAlbum() != null && track.getAlbum().getAlbumId() == track2.getAlbum().getAlbumId() && track.getOrderNum() != track2.getOrderNum()) {
                        return track.getOrderNum() - track2.getOrderNum();
                    }
                    if (track.getCreatedAt() == track2.getCreatedAt()) {
                        return 0;
                    }
                    return track.getCreatedAt() > track2.getCreatedAt() ? -1 : 1;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean ai(List<Track> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        HashSet hashSet = new HashSet();
        boolean z = false;
        boolean z2 = false;
        for (Track track : list) {
            if (track != null) {
                if (track.getOrderNum() <= 0) {
                    if (!z2) {
                        z2 = true;
                    }
                } else if (!z) {
                    z = true;
                }
                if ((z2 && z) || (track.getOrderNum() != Integer.MAX_VALUE && !hashSet.add(Integer.valueOf(track.getOrderNum())))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void a(final BaseFragment baseFragment, final Track track, final int i) {
        if (baseFragment == null || track == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI() && track.isPaid() && !track.isFree()) {
            com.ximalaya.ting.android.host.manager.a.c.dd(baseFragment.getContext());
            return;
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(track.getAnnouncer() != null ? track.getAnnouncer().getAnnouncerId() : 0L);
        sb.append("");
        map.put(Oauth2AccessToken.KEY_UID, sb.toString());
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
        map.put("traceId", v.getTraceId());
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.START_TIME, "" + System.currentTimeMillis());
        map.put("sequenceId", track.getSequenceId());
        map.put("sendDataTime ", "" + System.currentTimeMillis());
        map.put("clientTraffic ", "" + track.getDownloadedSize());
        long downloadedSize = track.getDownloadedSize();
        long downloadSize = track.getDownloadSize();
        map.put("downloadPercent", (downloadSize != 0 ? (downloadedSize * 100) / downloadSize : 0L) + "");
        com.ximalaya.ting.android.host.manager.z.a.a(map, new com.ximalaya.ting.android.opensdk.b.c<Track>() { // from class: com.ximalaya.ting.android.host.util.c.a.5
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Track track2) {
                if (track2 != null) {
                    track2.setPlayCount(track.getPlayCount());
                    track2.setFavoriteCount(track.getFavoriteCount());
                    track2.setCommentCount(track.getCommentCount());
                    track2.setCoverUrlLarge(track.getCoverUrlLarge());
                    track2.setCoverUrlMiddle(track.getCoverUrlMiddle());
                    track2.setCoverUrlSmall(track.getCoverUrlSmall());
                    if (track2.getType() == 0) {
                        track2.setType(track.getType());
                    }
                    if (!track2.isPaid() && TextUtils.isEmpty(track2.getDownloadUrl())) {
                        o.O("download", "resource=" + i + ";track={" + track2.toString() + "}");
                    }
                    if ((!track2.isPayTrack() || track2.isAuthorized()) && p.getDownloadService().addTask(track2)) {
                        g.js(com.ximalaya.ting.android.host.a.h.host_add_download_success);
                        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.util.c.a.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                com.ximalaya.ting.android.host.manager.ac.a.YD().kJ(1);
                            }
                        }, 1000L);
                        HashMap<String, String> map2 = new HashMap<>();
                        map2.put("device", "android");
                        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
                        try {
                            i.UU().UF().a(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.play.c>() { // from class: com.ximalaya.ting.android.host.util.c.a.5.2
                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onError(int i2, String str) {
                                }

                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void onSuccess(com.ximalaya.ting.android.host.model.play.c cVar) {
                                    if (cVar != null) {
                                        a.a(baseFragment.getContext(), cVar);
                                    }
                                }
                            }, "/" + track.getDataId());
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    g.jt(com.ximalaya.ting.android.host.a.h.host_add_download_fail);
                    return;
                }
                g.jt(com.ximalaya.ting.android.host.a.h.host_add_download_fail);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                if (TextUtils.isEmpty(str)) {
                    g.jt(com.ximalaya.ting.android.host.a.h.host_add_download_fail);
                } else {
                    g.fz(str);
                }
            }
        }, (View) null, new View[0]);
    }

    public static void a(final Context context, final com.ximalaya.ting.android.host.model.play.c cVar) {
        if (cVar == null) {
            return;
        }
        com.ximalaya.ting.android.host.util.a.g.a(cVar, new com.ximalaya.ting.android.host.util.a.g.a() { // from class: com.ximalaya.ting.android.host.util.c.a.6
            @Override // com.ximalaya.ting.android.host.util.a.g.a
            public void hs(String str) throws Throwable {
                if (TextUtils.isEmpty(str) || cVar.trackInfo == null) {
                    return;
                }
                k.T(str, k.e(context, cVar.trackInfo.trackId));
            }
        });
    }
}
