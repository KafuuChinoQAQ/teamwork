package com.ximalaya.ting.lite.main.download;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import com.ximalaya.ting.android.host.view.bar.RoundProgressBar;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadedTrackAdapter extends AbstractTrackAdapterInMain {
    private boolean dns;
    private boolean dnt;
    private boolean dnu;
    private boolean dnv;

    protected boolean awF() {
        return true;
    }

    public DownloadedTrackAdapter(Context context, List<Track> list) {
        this(context, list, true);
    }

    public DownloadedTrackAdapter(Context context, List<Track> list, boolean z) {
        super(context, list);
        this.dns = false;
        this.dnt = false;
        this.dnu = z;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Track track, int i, HolderAdapter.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_iv_del) {
            if (this.mType == 19 && track != null) {
                track.getDataId();
            }
            ac(track);
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_iv_cover) {
            a(track, false, false, view);
            if (com.ximalaya.ting.android.host.util.c.d.c(this.context, track) || track == null) {
                return;
            }
            new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("专辑下载页").setSrcModule("声音条").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("play").setSrcPosition(i).statIting("lite-event", "pageClick");
        }
    }

    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter
    public void a(Track track, boolean z, boolean z2, View view) {
        if (track == null) {
            return;
        }
        if (com.ximalaya.ting.android.host.util.c.d.c(this.context, track)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.context).pause();
            return;
        }
        if (com.ximalaya.ting.android.host.util.c.d.b(this.context, track)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.context).play();
            return;
        }
        if (com.ximalaya.ting.android.host.util.a.a.f(this.bFW) == 0) {
            b(track, z, false, view);
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.dd(this.context);
        } else if (com.ximalaya.ting.android.xmutil.f.fM(this.context) == com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_INVALID) {
            b(track, z, false, view);
        } else {
            b(track, z, true, view);
        }
    }

    private void b(Track track, boolean z, boolean z2, View view) {
        if (this.listData == null || this.listData.isEmpty()) {
            if (z2) {
                com.ximalaya.ting.android.host.util.c.d.a(this.context, track, z, view);
                return;
            } else {
                com.ximalaya.ting.android.host.util.c.d.b(this.context, track, false, view);
                return;
            }
        }
        int iIndexOf = this.listData.indexOf(track);
        if (iIndexOf < 0 || iIndexOf >= this.listData.size()) {
            return;
        }
        if (z2) {
            com.ximalaya.ting.android.host.util.c.d.a(this.context, (List<Track>) this.listData, iIndexOf, z, view);
        } else {
            com.ximalaya.ting.android.host.util.c.d.b(this.context, (List<Track>) this.listData, iIndexOf, false, view);
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        if (this.dnu) {
            return com.ximalaya.ting.android.a.a.h.main_item_downloaded_track;
        }
        return com.ximalaya.ting.android.a.a.h.main_item_downloaded_track_without_subtitle;
    }

    protected void a(a aVar, Track track) {
        if (com.ximalaya.ting.android.host.util.c.d.b(this.context, track)) {
            if (com.ximalaya.ting.android.opensdk.player.a.eS(this.context).alS()) {
                l(aVar.bGd);
                return;
            } else {
                m(aVar.bGd);
                aVar.bGd.setImageResource(com.ximalaya.ting.android.opensdk.player.a.eS(this.context).isPlaying() ? com.ximalaya.ting.android.host.a.d.host_pause_in_track_item : com.ximalaya.ting.android.host.a.d.host_play_in_track_item);
                return;
            }
        }
        m(aVar.bGd);
        aVar.bGd.setImageResource(com.ximalaya.ting.android.host.a.d.host_play_in_track_item);
    }

    protected void b(a aVar, Track track) {
        aVar.bzv.setText(track.getTrackTitle());
    }

    protected void c(a aVar, Track track) {
        if (track.getDownloadQualityLevel() == 1) {
            aVar.dnC.setImageResource(com.ximalaya.ting.android.a.a.e.main_ic_track_quality_high);
            aVar.dnC.setVisibility(0);
        } else {
            aVar.dnC.setVisibility(8);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Track track, int i) {
        a aVar2 = (a) aVar;
        a(aVar2, track);
        com.ximalaya.ting.android.framework.c.h.bZ(this.context).a(aVar2.dnB, TextUtils.isEmpty(track.getCoverUrlMiddle()) ? track.getCoverUrlSmall() : track.getCoverUrlMiddle(), com.ximalaya.ting.android.host.a.d.host_default_album_145);
        if (awF()) {
            aVar2.dnB.setHasPressDownShade(true);
            a((View) aVar2.dnB, track, i, (HolderAdapter.a) aVar2);
            AutoTraceHelper.d(aVar2.dnB, track);
        } else {
            aVar2.dnB.setHasPressDownShade(false);
        }
        aVar2.bGc.setText(x.jw(track.getDuration()));
        b(aVar2, track);
        if (this.dnu && track.getAlbum() != null) {
            aVar2.bFu.setText(track.getAlbum().getAlbumTitle());
        }
        aVar2.dnA.setText(x.i(ab(track)) + "M");
        c(aVar2, track);
        if (this.dns) {
            aVar2.dnx.setVisibility(8);
            aVar2.dnw.setVisibility(0);
            if (track.isChecked()) {
                aVar2.dnw.setImageResource(com.ximalaya.ting.android.a.a.e.main_check_delete);
            } else {
                aVar2.dnw.setImageResource(com.ximalaya.ting.android.a.a.e.main_uncheck_delete);
            }
        } else {
            aVar2.dnx.setVisibility(0);
            aVar2.dnw.setVisibility(8);
        }
        a((View) aVar2.dnx, track, i, (HolderAdapter.a) aVar2);
        AutoTraceHelper.d(aVar2.dnx, track);
        d(aVar2, track);
    }

    protected void d(a aVar, Track track) {
        int iAN = com.ximalaya.ting.android.opensdk.player.a.eS(this.context).aN(track.getDataId());
        String strI = com.ximalaya.ting.android.host.util.a.l.i(iAN, track.getDuration());
        double d = iAN;
        double duration = track.getDuration();
        Double.isNaN(duration);
        Double.isNaN(d);
        double d2 = (d / (duration * 1000.0d)) * 100.0d;
        if (!TextUtils.isEmpty(strI)) {
            aVar.bGe.setVisibility(0);
            aVar.bGe.setText(strI);
            aVar.bGe.setTextColor(-32000);
            if (d2 >= 97.0d || iAN == 0) {
                aVar.bzv.setTextColor(-6710887);
                if (this.dnu) {
                    aVar.bFu.setTextColor(-6710887);
                }
            } else {
                aVar.bzv.setTextColor(this.context.getResources().getInteger(com.ximalaya.ting.android.a.a.g.main_color_black));
                if (this.dnu) {
                    aVar.bFu.setTextColor(this.context.getResources().getInteger(com.ximalaya.ting.android.a.a.g.main_color_black));
                }
            }
        } else {
            aVar.bGe.setVisibility(8);
            aVar.bzv.setTextColor(this.context.getResources().getInteger(com.ximalaya.ting.android.a.a.g.main_color_black));
            if (this.dnu) {
                aVar.bFu.setTextColor(this.context.getResources().getInteger(com.ximalaya.ting.android.a.a.g.main_color_black));
            }
        }
        if (com.ximalaya.ting.android.host.util.c.d.k(this.context, track.getDataId()) && com.ximalaya.ting.android.opensdk.player.a.eS(this.context).isPlaying()) {
            aVar.bzv.setTextColor(-498622);
        }
    }

    protected long ab(Track track) {
        return track.getDownloadSize();
    }

    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    public boolean awG() {
        return this.dns;
    }

    public void fY(boolean z) {
        this.dns = z;
        notifyDataSetChanged();
    }

    public boolean awH() {
        return this.dnt;
    }

    public void fZ(boolean z) {
        this.dnt = z;
    }

    public void s(boolean z, boolean z2) {
        this.dnt = z;
        if (this.listData != null && !this.listData.isEmpty()) {
            for (T t : this.listData) {
                if (z) {
                    t.setChecked(true);
                } else {
                    t.setChecked(false);
                }
            }
        }
        if (z2) {
            notifyDataSetChanged();
        }
    }

    protected void ac(Track track) {
        bf(track);
        com.ximalaya.ting.android.host.util.p.getDownloadService().deleteDownloadedTasks(track);
    }

    public boolean awI() {
        return this.dnv;
    }

    public void ga(boolean z) {
        this.dnv = z;
    }

    public void t(boolean z, boolean z2) {
        this.dnv = z;
        if (this.listData != null && !this.listData.isEmpty()) {
            for (T t : this.listData) {
                if (ad(t)) {
                    t.setChecked(z);
                } else {
                    t.setChecked(false);
                }
            }
        }
        if (z2) {
            notifyDataSetChanged();
        }
    }

    public boolean awJ() {
        if (getListData() == null) {
            return false;
        }
        Iterator<Track> it = getListData().iterator();
        while (it.hasNext()) {
            if (ad(it.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean awK() {
        ArrayList arrayList = new ArrayList();
        if (getListData() != null) {
            for (Track track : getListData()) {
                if (track.isChecked()) {
                    arrayList.add(track);
                }
            }
        }
        if (com.ximalaya.ting.android.host.util.a.l.c(arrayList)) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!ad((Track) it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean ad(Track track) {
        if (track == null) {
            return false;
        }
        int iAN = com.ximalaya.ting.android.opensdk.player.a.eS(this.context).aN(track.getDataId());
        double d = iAN;
        double duration = track.getDuration();
        Double.isNaN(duration);
        Double.isNaN(d);
        return (d / (duration * 1000.0d)) * 100.0d >= 97.0d || iAN == 0;
    }

    protected class a extends HolderAdapter.a {
        public final View bFq;
        public final View bFr;
        public final TextView bFu;
        public final TextView bGc;
        public final ImageView bGd;
        public final TextView bGe;
        public final TextView bzv;
        public final TextView dnA;
        public final RoundImageView dnB;
        ImageView dnC;
        public final ImageView dnw;
        public final ImageView dnx;
        public final RoundProgressBar dny;
        public final TextView dnz;

        public a(View view) {
            this.bFq = view;
            this.dnw = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_batch_delete_icon);
            this.dnB = (RoundImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_cover);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_border_bottom);
            this.bGd = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_play_icon);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_download_track_title);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_subtitle);
            this.bGc = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_total_time);
            this.dnx = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_del);
            this.dny = (RoundProgressBar) view.findViewById(com.ximalaya.ting.android.a.a.f.main_pb_download_progress);
            this.dnz = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_status);
            this.dnA = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_file_size);
            this.bGe = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_play_schedule);
            this.dnC = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_track_quality);
        }
    }
}
