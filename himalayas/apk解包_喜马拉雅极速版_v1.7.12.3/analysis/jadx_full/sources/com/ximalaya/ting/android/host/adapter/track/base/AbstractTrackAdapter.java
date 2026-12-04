package com.ximalaya.ting.android.host.adapter.track.base;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.downloadservice.base.IDownloadCallback;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.host.util.v;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.advertis.AdvertisList;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.player.service.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractTrackAdapter extends HolderAdapter<Track> implements IDownloadCallback, com.ximalaya.ting.android.host.adapter.track.base.a {
    protected boolean bFA;
    protected boolean bFB;
    protected boolean bFC;
    protected boolean bFD;
    protected boolean bFE;
    protected boolean bFF;
    protected boolean bFG;
    protected boolean bFH;
    private boolean bFI;
    private boolean bFJ;
    private boolean bFK;
    private boolean bFL;
    private boolean bFM;
    private boolean bFN;
    protected boolean bFO;
    protected boolean bFP;
    private String bFQ;
    private long bFR;
    private c bFS;
    private IDownloadCallback bFT;
    protected boolean bFU;
    protected boolean bFV;
    protected AlbumM bFW;
    protected int bFw;
    protected boolean bFx;
    protected boolean bFy;
    protected boolean bFz;
    protected int mType;
    private String srcModule;

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void Nf() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void Ng() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void Nh() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void a(AdvertisList advertisList) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void bM(int i, int i2) {
    }

    public boolean n(Track track) {
        return true;
    }

    public boolean o(Track track) {
        return false;
    }

    public AbstractTrackAdapter(Context context, List<Track> list) {
        super(context, list);
        this.bFw = 0;
        this.bFF = true;
        this.bFM = true;
        this.bFN = true;
        this.bFO = true;
        this.bFP = true;
    }

    public void a(String str, long j, String str2) {
        this.bFQ = str;
        this.bFR = j;
        this.srcModule = str2;
    }

    public void a(c cVar) {
        this.bFS = cVar;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.AbstractAdapter, android.widget.Adapter
    public Object getItem(int i) {
        int i2;
        Object item = super.getItem(i);
        if (item != null && (item instanceof Track) && (i2 = this.bFw) > 0) {
            ((Track) item).setPlaySource(i2);
        }
        return item;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Track track, int i) {
        a aVar2 = (a) aVar;
        if (track == null) {
            return;
        }
        if (aVar2.bGd != null && !this.bFU) {
            if (this.bFM) {
                aVar2.bGd.setVisibility(0);
                if (d.b(this.context, track)) {
                    if (com.ximalaya.ting.android.opensdk.player.a.eS(this.context).alS()) {
                        l(aVar2.bGd);
                    } else {
                        m(aVar2.bGd);
                        aVar2.bGd.setImageResource(com.ximalaya.ting.android.opensdk.player.a.eS(this.context).isPlaying() ? com.ximalaya.ting.android.host.a.d.host_pause_in_track_item : com.ximalaya.ting.android.host.a.d.host_play_in_track_item);
                    }
                } else {
                    m(aVar2.bGd);
                    aVar2.bGd.setImageResource(com.ximalaya.ting.android.host.a.d.host_play_in_track_item);
                }
            } else {
                m(aVar2.bGd);
                aVar2.bGd.setVisibility(8);
            }
        }
        if (aVar2.bFr != null) {
            if (this.bFF) {
                aVar2.bFr.setVisibility(i + 1 == getCount() ? 8 : 0);
            } else {
                aVar2.bFr.setVisibility(8);
            }
        }
        if (aVar2.bGf != null) {
            if (this.bFN) {
                aVar2.bGf.setVisibility(0);
                a(aVar2.bGf, track, i, aVar2);
            } else {
                aVar2.bGf.setVisibility(8);
            }
        }
        if (aVar2.bFs != null && !this.bFU) {
            h.bZ(this.context).a(aVar2.bFs, TextUtils.isEmpty(track.getCoverUrlMiddle()) ? track.getCoverUrlSmall() : track.getCoverUrlMiddle(), com.ximalaya.ting.android.host.a.d.host_default_album_145);
            aVar2.bFs.setClickable(this.bFM);
            a(aVar2.bFs, track, i, aVar2);
        }
        if (aVar2.bFu != null) {
            if (this.bFy) {
                aVar2.bFu.setVisibility(0);
                if (track.getAnnouncer() != null) {
                    aVar2.bFu.setText(track.getAnnouncer().getNickname());
                }
            } else {
                aVar2.bFu.setVisibility(8);
            }
        }
        if (aVar2.bzv != null) {
            aVar2.bzv.setText(l.a(aVar2.bzv.getContext(), track.getTrackTitle(), new ArrayList(), 2));
        }
        if (aVar2.bFZ != null) {
            if (this.bFI) {
                aVar2.bFZ.setText(x.az(track.getCreatedAt()));
                aVar2.bFZ.setVisibility(0);
            } else {
                aVar2.bFZ.setVisibility(8);
            }
        }
        if (aVar2.bGc != null) {
            if (this.bFB) {
                aVar2.bGc.setVisibility(0);
                aVar2.bGc.setText(x.jw(track.getDuration()));
            } else {
                aVar2.bGc.setVisibility(8);
            }
        }
        if (aVar2.bGa != null) {
            if (this.bFJ && track.getPlayCount() > 0) {
                aVar2.bGa.setVisibility(0);
                aVar2.bGa.setText(x.jv(track.getPlayCount()));
            } else {
                aVar2.bGa.setVisibility(8);
            }
        }
        if (aVar2.bGb != null) {
            if (this.bFL && track.getFavoriteCount() > 0) {
                aVar2.bGb.setVisibility(0);
                aVar2.bGb.setText(x.jv(track.getFavoriteCount()));
            } else {
                aVar2.bGb.setVisibility(8);
            }
        }
        if (aVar2.bGg != null) {
            if (this.bFA) {
                aVar2.bGg.setVisibility(0);
                aVar2.bGg.setText(l.i(com.ximalaya.ting.android.opensdk.player.a.eS(this.context).aN(track.getDataId()), track.getDuration()));
            } else {
                aVar2.bGg.setVisibility(8);
            }
        }
    }

    public void setPlaySource(int i) {
        this.bFw = i;
    }

    public void setTrackType(int i) {
        this.mType = i;
        switch (i) {
            case 0:
                this.bFx = true;
                this.bFy = true;
                return;
            case 1:
            case 13:
                break;
            case 2:
                this.bFK = true;
                return;
            case 3:
            case 12:
                this.bFC = true;
                this.bFD = true;
                this.bFB = true;
                this.bFJ = true;
                this.bFy = false;
                this.bFI = true;
                return;
            case 4:
                this.bFz = true;
                this.bFL = true;
                return;
            case 5:
                this.bFJ = true;
                this.bFB = true;
                this.bFz = true;
                this.bFI = true;
                return;
            case 6:
            case 19:
                this.bFJ = true;
                this.bFB = true;
                this.bFL = true;
                this.bFz = true;
                this.bFy = true;
                this.bFI = true;
                return;
            case 7:
                this.bFJ = true;
                this.bFB = true;
                this.bFI = true;
                this.bFF = false;
                this.bFy = true;
                return;
            case 8:
                this.bFH = true;
                this.bFM = false;
                this.bFN = false;
                this.bFB = true;
                this.bFz = true;
                this.bFy = true;
                this.bFJ = true;
                this.bFI = true;
                return;
            case 9:
                this.bFy = true;
                this.bFz = true;
                return;
            case 10:
            case 16:
                this.bFA = true;
                break;
            case 11:
            case 17:
                this.bFJ = true;
                this.bFB = true;
                this.bFz = true;
                this.bFG = true;
                this.bFV = true;
                this.bFO = false;
                this.bFP = false;
                return;
            case 14:
                this.bFC = true;
                this.bFD = true;
                this.bFB = true;
                this.bFJ = true;
                this.bFy = false;
                this.bFI = true;
                this.bFO = false;
                this.bFP = false;
                this.bFE = true;
                this.bFz = true;
                return;
            case 15:
                this.bFJ = true;
                this.bFz = true;
                this.bFI = true;
                return;
            case 18:
            default:
                return;
        }
        this.bFy = true;
        this.bFI = true;
        this.bFJ = true;
        this.bFB = true;
        this.bFz = true;
    }

    public void a(Track track, boolean z, boolean z2, View view) {
        if (track == null) {
            return;
        }
        if (d.c(this.context, track)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.context).pause();
            return;
        }
        if (d.b(this.context, track)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.context).play();
            return;
        }
        if (o(track)) {
            com.ximalaya.ting.android.host.manager.a.c.dd(this.context);
            return;
        }
        if (this.listData == null || this.listData.isEmpty()) {
            if (z2) {
                d.a(this.context, track, z, view);
                return;
            } else {
                d.b(this.context, track, false, view);
                return;
            }
        }
        int iIndexOf = this.listData.indexOf(track);
        if (iIndexOf < 0 || iIndexOf >= this.listData.size()) {
            return;
        }
        if (z2) {
            d.a(this.context, (List<Track>) this.listData, iIndexOf, z, view);
        } else {
            d.b(this.context, (List<Track>) this.listData, iIndexOf, false, view);
        }
    }

    public void a(final Track track, View view) {
        if (!com.ximalaya.ting.android.host.manager.a.c.SI() && track.isPaid() && !track.isFree()) {
            com.ximalaya.ting.android.host.manager.a.c.dd(this.context);
            return;
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(track.getAnnouncer() != null ? track.getAnnouncer().getAnnouncerId() : 0L);
        sb.append("");
        map.put(Oauth2AccessToken.KEY_UID, sb.toString());
        map.put("device", "android");
        map.put(b.TRACK_ID, track.getDataId() + "");
        map.put("traceId", v.getTraceId());
        map.put(b.START_TIME, "" + System.currentTimeMillis());
        v.ZF().ZG();
        map.put("sequenceId", track.getSequenceId());
        map.put("sendDataTime ", "" + System.currentTimeMillis());
        map.put("clientTraffic ", "" + track.getDownloadedSize());
        long downloadedSize = track.getDownloadedSize();
        long downloadSize = track.getDownloadSize();
        map.put("downloadPercent", (downloadSize != 0 ? (downloadedSize * 100) / downloadSize : 0L) + "");
        com.ximalaya.ting.android.host.manager.z.a.a(map, new com.ximalaya.ting.android.opensdk.b.c<Track>() { // from class: com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter.1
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
                    track2.setPlayUrl24M4a(track.getPlayUrl24M4a());
                    track2.setPlayUrl64M4a(track.getPlayUrl64M4a());
                    track2.setPlayUrl64(track.getPlayUrl64());
                    track2.setPlayUrl32(track.getPlayUrl32());
                    track2.setPlayPathHq(track.getPlayPathHq());
                    track2.setChannelId(track.getChannelId());
                    track2.setChannelName(track.getChannelName());
                    if (track2.getType() == 0) {
                        track2.setType(track.getType());
                    }
                    if (!track2.isPaid() && TextUtils.isEmpty(track2.getDownloadUrl())) {
                        o.O("download", "resource=" + AbstractTrackAdapter.this.bFw + ";track={" + track2.toString() + "}");
                    }
                    if (AbstractTrackAdapter.this.n(track) && p.getDownloadService().addTask(track2)) {
                        g.js(com.ximalaya.ting.android.host.a.h.host_add_download_success);
                        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                com.ximalaya.ting.android.host.manager.ac.a.YD().kJ(1);
                            }
                        }, 1000L);
                        HashMap<String, String> map2 = new HashMap<>();
                        map2.put("device", "android");
                        map2.put(b.TRACK_ID, track.getDataId() + "");
                        try {
                            i.UU().UF().a(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.play.c>() { // from class: com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter.1.2
                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onError(int i, String str) {
                                }

                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void onSuccess(com.ximalaya.ting.android.host.model.play.c cVar) {
                                    if (cVar != null) {
                                        com.ximalaya.ting.android.host.util.c.a.a(AbstractTrackAdapter.this.context, cVar);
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
            public void onError(int i, String str) {
                if (!TextUtils.isEmpty(str)) {
                    g.fz(str);
                } else {
                    g.jt(com.ximalaya.ting.android.host.a.h.host_add_download_fail);
                }
            }
        }, view, new View[]{view});
        new b().setType("单曲下载").setItem("track").setItemId(track.getDataId()).statIting("lite-event", "download");
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        notifyDataSetChanged();
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.Kh();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        notifyDataSetChanged();
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.Ki();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.Kj();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        if (!com.ximalaya.ting.android.opensdk.player.a.eS(this.context).als()) {
            notifyDataSetChanged();
        }
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.Kk();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.Kl();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.a(playableModel, playableModel2);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
        notifyDataSetChanged();
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.Km();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
        notifyDataSetChanged();
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.Kn();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.jp(i);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
        c cVar = this.bFS;
        if (cVar != null) {
            cVar.bK(i, i2);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        c cVar = this.bFS;
        if (cVar == null) {
            return false;
        }
        cVar.a(xmPlayerException);
        return false;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onUpdateTrack(Track track) {
        IDownloadCallback iDownloadCallback = this.bFT;
        if (iDownloadCallback != null) {
            iDownloadCallback.onUpdateTrack(track);
        }
        if (this.listData == null || this.listData.isEmpty()) {
            return;
        }
        int iIndexOf = this.listData.indexOf(track);
        if (track != null && iIndexOf >= 0) {
            ((Track) this.listData.get(iIndexOf)).setDownloadStatus(track.getDownloadStatus());
        }
        notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onStartNewTask(Track track) {
        IDownloadCallback iDownloadCallback = this.bFT;
        if (iDownloadCallback != null) {
            iDownloadCallback.onStartNewTask(track);
        }
        notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onError(Track track) {
        IDownloadCallback iDownloadCallback = this.bFT;
        if (iDownloadCallback != null) {
            iDownloadCallback.onError(track);
        }
        eQ("下载出现异常");
        notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onDownloadProgress(Track track) {
        IDownloadCallback iDownloadCallback = this.bFT;
        if (iDownloadCallback != null) {
            iDownloadCallback.onDownloadProgress(track);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onDelete() {
        IDownloadCallback iDownloadCallback = this.bFT;
        if (iDownloadCallback != null) {
            iDownloadCallback.onDelete();
        }
        notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onComplete(Track track) {
        IDownloadCallback iDownloadCallback = this.bFT;
        if (iDownloadCallback != null) {
            iDownloadCallback.onComplete(track);
        }
        if (this.listData == null || this.listData.isEmpty()) {
            return;
        }
        int iIndexOf = this.listData.indexOf(track);
        if (track == null || iIndexOf < 0) {
            return;
        }
        Track track2 = (Track) this.listData.get(iIndexOf);
        track2.setDownloadStatus(track.getDownloadStatus());
        track2.setAuthorized(track.isAuthorized());
        track2.setDownloadedSaveFilePath(track.getDownloadedSaveFilePath());
        com.ximalaya.ting.android.opensdk.player.a.eS(this.context).C(track);
        notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onCancel(Track track) {
        IDownloadCallback iDownloadCallback = this.bFT;
        if (iDownloadCallback != null) {
            iDownloadCallback.onCancel(track);
        }
        if (this.listData == null || this.listData.isEmpty()) {
            return;
        }
        int iIndexOf = this.listData.indexOf(track);
        if (track != null && iIndexOf >= 0) {
            ((Track) this.listData.get(iIndexOf)).setDownloadStatus(track.getDownloadStatus());
        }
        notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void Ne() {
        notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void a(Advertis advertis, int i) {
        notifyDataSetChanged();
    }

    protected void l(ImageView imageView) {
        imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_loading_in_track_item);
        com.ximalaya.ting.android.host.util.d.a.f(this.context, imageView);
    }

    protected void m(ImageView imageView) {
        com.ximalaya.ting.android.host.util.d.a.dl(imageView);
        imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_pause_in_track_item);
    }

    public void e(Boolean bool) {
        this.bFU = bool.booleanValue();
    }

    public void a(AlbumM albumM) {
        this.bFW = albumM;
    }

    public static class a extends HolderAdapter.a {
        public TextView bFZ;
        public final View bFq;
        public View bFr;
        public ImageView bFs;
        public TextView bFu;
        public TextView bGa;
        public TextView bGb;
        public TextView bGc;
        public ImageView bGd;
        public TextView bGe;
        public ImageView bGf;
        public TextView bGg;
        public TextView bzv;

        public a(View view) {
            this.bFq = view;
        }
    }
}
