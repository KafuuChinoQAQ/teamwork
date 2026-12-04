package com.ximalaya.ting.lite.main.play.b;

import android.support.v4.app.j;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.host.c.e;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.ad.c;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmutil.f;
import com.ximalaya.ting.lite.main.play.dialog.PlayNoCopyRightDialog;
import com.ximalaya.ting.lite.main.play.fragment.PlayFragment;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private final PlayFragment dwR;
    private Track dzP;
    private final Runnable dzQ = new Runnable() { // from class: com.ximalaya.ting.lite.main.play.b.a.1
        @Override // java.lang.Runnable
        public void run() {
            a.this.azB();
        }
    };

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("MainPlayerPresenter.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.fragment.ChooseTrackQualityDialog", "", "", "", "void"), 399);
    }

    public a(PlayFragment playFragment) {
        this.dwR = playFragment;
    }

    public Track azA() {
        return this.dzP;
    }

    public void ai(Track track) {
        this.dzP = track;
    }

    public void loadData() {
        this.dwR.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.b.a.2
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                a.this.dwR.nY(1);
            }
        });
        if (this.dwR.getView() != null) {
            this.dwR.getView().removeCallbacks(this.dzQ);
            this.dwR.getView().postDelayed(this.dzQ, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void azB() {
        final Track trackAza = this.dwR.aza();
        if (trackAza == null || trackAza.getDataId() <= 0) {
            g.fz(this.dwR.jm(com.ximalaya.ting.android.a.a.i.main_play_source_err));
            this.dwR.finish();
            return;
        }
        if (d.h(trackAza)) {
            return;
        }
        if (!com.ximalaya.ting.android.host.util.c.c.eB(this.dwR.eY())) {
            if (p.getDownloadService().isDownloaded(trackAza)) {
                this.dwR.nY(0);
                this.dwR.ny(TextUtils.isEmpty(trackAza.getCoverUrlLarge()) ? trackAza.getValidCover() : trackAza.getCoverUrlLarge());
                this.dwR.setTrackTitle(trackAza.getTrackTitle());
                bR(trackAza.getDataId());
                return;
            }
            this.dwR.nY(2);
            return;
        }
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, trackAza.getDataId() + "");
        if (trackAza.getAnnouncer() != null) {
            map.put("trackUid", trackAza.getAnnouncer().getAnnouncerId() + "");
        }
        map.put("ac", com.ximalaya.ting.android.host.util.c.c.eE(this.dwR.eY()).toUpperCase());
        map.put("supportWebp", String.valueOf(com.ximalaya.ting.android.host.util.a.c.ZI()));
        com.ximalaya.ting.android.xmutil.d.log("PlayFragment调用接口getTrackInfoDetail");
        CommonRequestM.getTrackInfoDetail(map, new com.ximalaya.ting.android.opensdk.b.c<TrackM>() { // from class: com.ximalaya.ting.lite.main.play.b.a.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final TrackM trackM) {
                if (trackM == null || a.this.dwR.azu() != trackM.getDataId()) {
                    return;
                }
                trackM.setPlaySource(trackAza.getPlaySource());
                trackM.setType(trackAza.getType());
                trackM.setChannelId(trackAza.getChannelId());
                a.this.ai(trackM);
                if (a.this.dwR.IX()) {
                    a.this.dwR.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.b.a.3.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            a.this.dwR.azh();
                            PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(a.this.dwR.getContext()).alh();
                            if ((playableModelAlh instanceof Track) && playableModelAlh.getDataId() == trackM.getDataId()) {
                                Track track = (Track) playableModelAlh;
                                track.updateBaseInfoByTrack(trackM);
                                com.ximalaya.ting.android.opensdk.player.a.eS(a.this.dwR.getContext()).C(track);
                            }
                            a.this.dwR.ny(trackM.getValidCover());
                            a.this.dwR.setTrackTitle(trackM.getTrackTitle());
                            a.this.a(trackM.getDataId(), trackM.isPaid(), trackM.getPriceTypeEnum(), trackM.isAuthorized());
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(final int i, final String str) {
                a.this.dwR.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.b.a.3.2
                    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                    static {
                        ajc$preClinit();
                    }

                    private static void ajc$preClinit() {
                        org.a.b.b.b bVar = new org.a.b.b.b("MainPlayerPresenter.java", AnonymousClass2.class);
                        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.dialog.PlayNoCopyRightDialog", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE);
                    }

                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        if (i == 927) {
                            d.dC(a.this.dwR.getContext());
                        }
                        if (a.this.dwR.IX()) {
                            int i2 = i;
                            if (i2 == 927) {
                                trackAza.setHasCopyRight(false);
                                a.this.dwR.dyZ = str;
                                a.this.dwR.azg();
                                a.this.a(trackAza.getDataId(), trackAza.isPaid(), trackAza.getPriceTypeEnum(), trackAza.isAuthorized());
                                return;
                            }
                            if (i2 == 76 || i2 == 924) {
                                PlayNoCopyRightDialog playNoCopyRightDialogC = PlayNoCopyRightDialog.c(trackAza.getDataId(), trackAza.getRecSrc(), trackAza.getRecTrack());
                                j jVarFa = a.this.dwR.fa();
                                String str2 = PlayNoCopyRightDialog.TAG;
                                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, playNoCopyRightDialogC, jVarFa, str2);
                                try {
                                    playNoCopyRightDialogC.a(jVarFa, str2);
                                    return;
                                } finally {
                                    PluginAgent.aspectOf().afterDFShow(aVarA);
                                }
                            }
                            trackAza.setHasCopyRight(true);
                            a.this.dwR.azh();
                            g.fz(str);
                            a.this.dwR.nY(2);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, boolean z, int i, boolean z2) {
        bQ(j);
    }

    public void bQ(final long j) {
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j + "");
        String str = "/" + j;
        if (this.dwR != null) {
            map.put("scale", "1");
            map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(this.dwR.getContext()));
            map.put("device", "android");
            map.put("network", CommonRequestM.getInstanse().getNetWorkType());
            map.put("operator", f.eF(this.dwR.getContext()) + "");
            map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(this.dwR.getContext()));
            map.put("appid", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
            }
        }
        e.log("播放页=请求==getPlayPageInfo");
        com.ximalaya.ting.lite.main.d.a.b(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.play.c>() { // from class: com.ximalaya.ting.lite.main.play.b.a.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.play.c cVar) {
                e.log("播放页=请求==getPlayPageInfo===onSuccess");
                if (a.this.dwR != null && a.this.dwR.IX()) {
                    if (cVar == null) {
                        a.this.dwR.nY(2);
                        e.log("播放页=保存PlayingSoundInfo==null=1");
                        a.this.dwR.e((com.ximalaya.ting.android.host.model.play.c) null);
                    } else {
                        e.log("播放页=保存PlayingSoundInfo===getPlayPageInfo");
                        a.this.dwR.e(cVar);
                        a.this.dwR.nY(0);
                        a.this.f(cVar);
                    }
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                e.log("播放页=请求==getPlayPageInfo===onError");
                if (a.this.dwR != null && a.this.dwR.IX()) {
                    a.this.bR(j);
                }
            }
        }, str);
    }

    public void bR(final long j) {
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, com.ximalaya.ting.android.host.model.play.c>() { // from class: com.ximalaya.ting.lite.main.play.b.a.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.play.c doInBackground(Void... voidArr) {
                String strFE = k.fE(new File(k.e(a.this.dwR.getContext(), j)).getAbsolutePath());
                if (TextUtils.isEmpty(strFE)) {
                    return null;
                }
                try {
                    return (com.ximalaya.ting.android.host.model.play.c) new Gson().fromJson(strFE, com.ximalaya.ting.android.host.model.play.c.class);
                } catch (Exception e) {
                    CrashReport.postCatchedException(e);
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(com.ximalaya.ting.android.host.model.play.c cVar) {
                if (cVar != null) {
                    if (a.this.dwR.IX()) {
                        e.log("播放页=保存PlayingSoundInfo===onPostExecute");
                        a.this.f(cVar);
                        a.this.dwR.azh();
                        return;
                    }
                    return;
                }
                e.log("播放页=保存PlayingSoundInfo==null=2");
                a.this.dwR.e((com.ximalaya.ting.android.host.model.play.c) null);
                a.this.dwR.nY(2);
            }
        }.o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(com.ximalaya.ting.android.host.model.play.c cVar) {
        e.log("播放页=保存PlayingSoundInfo===updateSoundInfo");
        this.dwR.e(cVar);
        this.dwR.b(cVar);
        this.dwR.aze();
        Track track = this.dzP;
        if (track != null) {
            this.dwR.go(5 == track.getType());
        }
    }

    public void azC() {
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            CommonRequestM.getInstanse().getCloudHistory(new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.h.a>() { // from class: com.ximalaya.ting.lite.main.play.b.a.6
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.h.a aVar) {
                    List<com.ximalaya.ting.android.host.model.h.b> listenModels;
                    PlayableModel playableModelAlh;
                    SubordinatedAlbum album;
                    if (aVar == null || (listenModels = aVar.getListenModels()) == null || listenModels.isEmpty() || (playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).alh()) == null || !(playableModelAlh instanceof Track)) {
                        return;
                    }
                    com.ximalaya.ting.android.host.model.h.b bVar = null;
                    for (com.ximalaya.ting.android.host.model.h.b bVar2 : listenModels) {
                        if (bVar2.getDeviceType() == 6 && (album = ((Track) playableModelAlh).getAlbum()) != null && album.getAlbumId() == bVar2.getItemId()) {
                            bVar = bVar2;
                            break;
                        }
                    }
                    if (bVar == null) {
                        return;
                    }
                    com.ximalaya.ting.android.xmutil.d.i("CloudHistory", "云端匹配: " + bVar.getItemTitle() + ", " + bVar.getBreakSecond());
                    a.this.dwR.a(bVar);
                }
            });
        }
    }

    public void aj(final Track track) {
        if (track == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            if (track.isVipFirstListenTrack()) {
                com.ximalaya.ting.android.host.manager.a.c.dd(this.dwR.getContext());
                return;
            }
            if (track.isVipTrack() && !track.isFree()) {
                com.ximalaya.ting.android.host.manager.a.c.dd(this.dwR.getContext());
                return;
            } else if (track.isPaid() && !track.isFree()) {
                com.ximalaya.ting.android.host.manager.a.c.dd(this.dwR.getContext());
                return;
            }
        }
        if (!track.isHasCopyRight()) {
            g.fz("版权方要求，该资源在该地区无法下载");
            return;
        }
        if (!track.isFree() && ((track.isVipFirstListenTrack() || track.isVipTrack()) && !com.ximalaya.ting.android.host.manager.a.c.SO())) {
            g.fz("本条声音需开通会员才可下载哦");
            return;
        }
        if (track.isPaid() && !track.isVipTrack() && !track.isFree() && !track.isAuthorized()) {
            g.fz("该声音喜马拉雅极速版不支持下载");
            return;
        }
        if (p.getDownloadService().isDownloaded(track)) {
            g.fz("该声音已下载");
            return;
        }
        if (p.getDownloadService().isTrackQualitySettingActive()) {
            com.ximalaya.ting.android.host.util.c.a.a(this.dwR, track, 0);
            return;
        }
        com.ximalaya.ting.lite.main.play.fragment.a aVarA = com.ximalaya.ting.lite.main.play.fragment.a.a(this.dwR.eY(), new com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a() { // from class: com.ximalaya.ting.lite.main.play.b.a.7
            @Override // com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a
            public void avR() {
                com.ximalaya.ting.android.host.util.c.a.a(a.this.dwR, track, 0);
            }
        });
        org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_0, this, aVarA);
        try {
            aVarA.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA2);
        }
    }
}
