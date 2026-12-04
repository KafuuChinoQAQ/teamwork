package com.ximalaya.ting.lite.main.download;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BatchDownloadAdapter extends HolderAdapter<Track> {
    private AlbumM bFW;

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Track track, int i, HolderAdapter.a aVar) {
    }

    public BatchDownloadAdapter(Context context, List<Track> list) {
        super(context, list);
    }

    public void a(AlbumM albumM) {
        this.bFW = albumM;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_album_download_batch1;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Track track, int i) {
        if (track == null) {
            return;
        }
        a aVar2 = (a) aVar;
        boolean extra = track.getExtra();
        aVar2.cvy.setText(track.getTrackTitle());
        aVar2.dlX.setSelected(extra);
        if (track instanceof TrackM) {
            aVar2.dlW.setText(String.valueOf(((TrackM) track).getOrderNo()));
        }
        aVar2.dgA.setText(x.j(track.getDownloadSize()));
        if (com.ximalaya.ting.android.host.util.p.getDownloadService().isAddToDownload(track) || U(track)) {
            aVar2.cvy.setTextColor(Color.parseColor("#b2bac8"));
            aVar2.dlX.setBackgroundResource(com.ximalaya.ting.android.a.a.e.host_checkbox_disable);
        } else {
            aVar2.cvy.setTextColor(Color.parseColor("#394257"));
            aVar2.dlX.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_batch_down_selector);
        }
    }

    public boolean U(Track track) {
        AlbumM albumM = this.bFW;
        if (albumM == null || track == null) {
            return false;
        }
        if (albumM.isVipFree() || this.bFW.getVipFreeType() == 1) {
            return (track.isFree() || track.isAuthorized()) ? false : true;
        }
        if (this.bFW.isPaid()) {
            return (track.isAuthorized() || track.isFree()) ? false : true;
        }
        return !com.ximalaya.ting.android.host.manager.a.c.SO() && track.vipPriorListenStatus == 1;
    }

    public int awo() {
        if (com.ximalaya.ting.android.host.util.a.l.c(this.listData)) {
            return 33;
        }
        int i = 0;
        int i2 = 0;
        for (T t : this.listData) {
            if (t.getExtra()) {
                i++;
            }
            if (com.ximalaya.ting.android.host.util.p.getDownloadService().isAddToDownload(t)) {
                i2++;
            }
        }
        if (i == this.listData.size() && i == i2) {
            return 11;
        }
        return (i != this.listData.size() || i == i2) ? 33 : 22;
    }

    public void checkAll() {
        if (getCount() > 0) {
            for (T t : this.listData) {
                if (!com.ximalaya.ting.android.host.util.p.getDownloadService().isAddToDownload(t) && !U(t)) {
                    t.setExtra(true);
                }
            }
            notifyDataSetChanged();
        }
    }

    public void awp() {
        if (getCount() > 0) {
            for (T t : this.listData) {
                if (!com.ximalaya.ting.android.host.util.p.getDownloadService().isAddToDownload(t) && !U(t)) {
                    t.setExtra(false);
                }
            }
            notifyDataSetChanged();
        }
    }

    class a extends HolderAdapter.a {
        TextView cvy;
        TextView dgA;
        TextView dlW;
        View dlX;

        public a(View view) {
            this.dlW = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_number);
            this.dgA = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_size);
            this.cvy = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_item_album_down_title);
            this.dlX = view.findViewById(com.ximalaya.ting.android.a.a.f.main_checkbox);
        }
    }
}
