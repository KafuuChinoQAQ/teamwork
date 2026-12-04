package com.ximalaya.ting.lite.main.album.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.adapter.album.BaseAlbumAdapter;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.lite.main.base.album.AlbumAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AggregateAlbumRankAdapter extends BaseAlbumAdapter {
    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Album album, int i, HolderAdapter.a aVar) {
    }

    public AggregateAlbumRankAdapter(MainActivity mainActivity, List<Album> list) {
        super(mainActivity, list);
    }

    private void a(a aVar, int i) {
        if (aVar == null) {
            return;
        }
        int i2 = i + 1;
        String str = i2 + "";
        if (i2 < 10) {
            str = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + str;
        }
        aVar.dgu.setText(str);
        if (i2 == 1) {
            aVar.dgu.setTextColor(Color.parseColor("#ED244B"));
            aVar.dgv.setVisibility(0);
            aVar.dgv.setImageResource(com.ximalaya.ting.android.a.a.e.main_icon_rank_first);
            return;
        }
        if (i2 == 2) {
            aVar.dgv.setVisibility(0);
            aVar.dgv.setImageResource(com.ximalaya.ting.android.a.a.e.main_icon_rank_second);
            aVar.dgu.setTextColor(Color.parseColor("#F3731F"));
        } else if (i2 == 3) {
            aVar.dgv.setVisibility(0);
            aVar.dgv.setImageResource(com.ximalaya.ting.android.a.a.e.main_icon_rank_third);
            aVar.dgu.setTextColor(Color.parseColor("#C67749"));
        } else if (i2 > 3) {
            aVar.dgv.setVisibility(4);
            aVar.dgv.setImageResource(0);
            aVar.dgu.setTextColor(Color.parseColor("#AAAAAA"));
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ximalaya.ting.android.host.adapter.album.BaseAlbumAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Album album, int i) {
        super.a(aVar, album, i);
        a aVar2 = (a) aVar;
        a(aVar2);
        if (album instanceof AlbumM) {
            Album album2 = (AlbumM) album;
            AutoTraceHelper.a(aVar2.bFq, "default", album2);
            if (aVar2.bFq != null) {
                if (!TextUtils.isEmpty(album2.getAlbumTitle())) {
                    aVar2.bFq.setContentDescription(album2.getAlbumTitle());
                } else {
                    aVar2.bFq.setContentDescription("");
                }
            }
            a(aVar2, i);
            h.bZ(this.context).a(aVar2.bFs, album2.getLargeCover(), com.ximalaya.ting.android.host.a.d.host_default_album_145, com.ximalaya.ting.android.host.a.d.host_default_album_145);
            aVar2.bzv.setText(AlbumAdapter.a(album2, this.context, (int) aVar2.bzv.getTextSize()));
            aVar2.bFu.setText(d(album2));
            a(this.context, aVar2.bFv, com.ximalaya.ting.android.a.a.e.main_ic_play_count, x.aw(album2.getPlayCount()), Color.parseColor("#aaaaaa"), false, false);
            a(this.context, aVar2.bFv, com.ximalaya.ting.android.a.a.e.main_ic_track_count, x.aw(album2.getIncludeTrackCount()) + " 集", Color.parseColor("#aaaaaa"));
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_album_rank_normal_aggregate_album;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    public static class a extends BaseAlbumAdapter.a {
        private ImageView dgt;
        private TextView dgu;
        private ImageView dgv;

        public a(View view) {
            super(view);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_border);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
            this.bFv = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_album_info);
            this.dgt = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_off_sale);
            this.dgu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_rank_num);
            this.dgv = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_rank_flag);
        }
    }
}
