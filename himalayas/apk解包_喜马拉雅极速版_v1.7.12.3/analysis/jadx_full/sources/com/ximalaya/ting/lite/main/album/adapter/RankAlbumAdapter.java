package com.ximalaya.ting.lite.main.album.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RankAlbumAdapter extends BaseMainAlbumAdapter {
    private int mType;

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter
    public int avc() {
        return 1;
    }

    public RankAlbumAdapter(MainActivity mainActivity, List<Album> list) {
        super(mainActivity, list);
    }

    public void setType(int i) {
        this.mType = i;
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter
    protected int o(int i, Object obj) {
        if (obj instanceof Album) {
            return 1;
        }
        return super.o(i, obj);
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter
    public int nB(int i) {
        return com.ximalaya.ting.android.a.a.h.main_item_album_rank_normal;
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter
    public HolderAdapter.a Q(View view, int i) {
        return new a(view);
    }

    private void d(TextView textView, int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i + 1;
        sb.append(i2);
        sb.append("");
        textView.setText(sb.toString());
        if (i2 == 1) {
            textView.setTextColor(Color.parseColor("#ff3131"));
            return;
        }
        if (i2 == 2) {
            textView.setTextColor(Color.parseColor("#f6a623"));
        } else if (i2 == 3) {
            textView.setTextColor(Color.parseColor("#4990e2"));
        } else if (i2 > 3) {
            textView.setTextColor(Color.parseColor("#999999"));
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Album album, int i) {
        super.a(aVar, album, i);
        if (album instanceof AlbumM) {
            AlbumM albumM = (AlbumM) album;
            a aVar2 = (a) aVar;
            d(aVar2.dgZ, i);
            aVar2.dha.setText(d(albumM));
            aVar2.bGa.setText(x.aw(albumM.getPlayCount()));
            aVar2.dhb.setText(x.aw(albumM.getIncludeTrackCount()) + " 集");
            if (!TextUtils.isEmpty(albumM.getCategoryTag()) && this.mType == 2) {
                aVar2.dhc.setText(albumM.getCategoryTag());
                aVar2.dhc.setVisibility(0);
            } else {
                aVar2.dhc.setVisibility(8);
            }
        }
    }

    public static class a extends BaseMainAlbumAdapter.b {
        public TextView bGa;
        public TextView dgZ;
        public TextView dha;
        public TextView dhb;
        public TextView dhc;

        public a(View view) {
            super(view);
            this.dgZ = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_rank_num);
            this.dha = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
            this.bGa = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_play_count);
            this.dhb = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_track_count);
            this.dhc = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_category_tag);
        }
    }
}
