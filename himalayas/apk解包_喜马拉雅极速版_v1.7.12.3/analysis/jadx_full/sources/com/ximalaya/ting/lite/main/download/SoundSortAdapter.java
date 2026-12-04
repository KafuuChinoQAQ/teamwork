package com.ximalaya.ting.lite.main.download;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SoundSortAdapter extends HolderAdapter<Track> {
    private boolean dnU;

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Track track, int i, HolderAdapter.a aVar) {
    }

    public SoundSortAdapter(Context context, List<Track> list, boolean z) {
        super(context, list);
        this.dnU = z;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        if (this.dnU) {
            return com.ximalaya.ting.android.a.a.h.main_item_sort_sounds;
        }
        return com.ximalaya.ting.android.a.a.h.main_item_sort_sounds_without_subtitle;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Track track, int i) {
        a aVar2 = (a) aVar;
        com.ximalaya.ting.android.framework.c.h.bZ(this.context).a(aVar2.dde, TextUtils.isEmpty(track.getCoverUrlMiddle()) ? track.getCoverUrlSmall() : track.getCoverUrlMiddle(), com.ximalaya.ting.android.host.a.d.host_default_album_145);
        aVar2.cvy.setText(track.getTrackTitle());
        aVar2.dnV.setText(x.jw(track.getDuration()));
        aVar2.dnW.setText(x.i(track.getDownloadSize()) + "M");
        if (!this.dnU || track.getAlbum() == null) {
            return;
        }
        aVar2.ddh.setText(track.getAlbum().getAlbumTitle());
    }

    private class a extends HolderAdapter.a {
        TextView cvy;
        ImageView dde;
        TextView ddh;
        TextView dnV;
        TextView dnW;

        a(View view) {
            this.cvy = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_sort_sound_title);
            this.ddh = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_subtitle);
            this.dnV = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_total_time);
            this.dnW = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_file_size);
            this.dde = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_cover);
        }
    }
}
