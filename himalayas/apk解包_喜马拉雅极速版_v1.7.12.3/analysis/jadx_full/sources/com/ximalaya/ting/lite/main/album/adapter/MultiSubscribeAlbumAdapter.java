package com.ximalaya.ting.lite.main.album.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.adapter.album.BaseAlbumAdapter;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MultiSubscribeAlbumAdapter extends BaseAlbumAdapter {
    private int dgD;
    private boolean dgE;

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Album album, int i, HolderAdapter.a aVar) {
    }

    public MultiSubscribeAlbumAdapter(Context context, List<Album> list) {
        super(context, list);
        this.dgE = true;
        this.dgD = Color.parseColor("#999999");
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_album_woting;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.host.adapter.album.BaseAlbumAdapter
    protected void a(BaseAlbumAdapter.a aVar) {
        super.a(aVar);
        ((a) aVar).dgt.setVisibility(4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ximalaya.ting.android.host.adapter.album.BaseAlbumAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Album album, int i) {
        a aVar2 = (a) aVar;
        a(aVar2);
        if (album instanceof AlbumM) {
            AlbumM albumM = (AlbumM) album;
            h.bZ(this.context).a(aVar2.bFs, album.getValidCover(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
            CharSequence charSequenceG = g(album);
            TextView textView = aVar2.bzv;
            if (TextUtils.isEmpty(charSequenceG)) {
                charSequenceG = album.getAlbumTitle();
            }
            textView.setText(charSequenceG);
            aVar2.dgt.setVisibility(albumM.getStatus() == 2 ? 0 : 8);
            aVar2.bFu.setText(a(album, this.bFn));
            a(this.context, aVar2.bFv, com.ximalaya.ting.android.a.a.e.main_ic_play_count, x.aw(albumM.getPlayCount()), this.dgD, false, false);
            a(this.context, aVar2.bFv, com.ximalaya.ting.android.a.a.e.main_ic_track_count, x.aw(albumM.getIncludeTrackCount()) + " 集", this.dgD);
            aVar2.bFr.setVisibility((this.dgE && ((getCount() == 0 || i == getCount() - 1) ? false : true)) ? 0 : 4);
            if (com.ximalaya.ting.android.host.util.a.e(albumM) != -1) {
                aVar2.ddf.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
                aVar2.ddf.setVisibility(0);
            } else {
                aVar2.ddf.setVisibility(4);
            }
        }
    }

    private Spanned g(Album album) {
        if (!(album instanceof AlbumM)) {
            return null;
        }
        AlbumM albumM = (AlbumM) album;
        StringBuffer stringBuffer = new StringBuffer();
        if (albumM.getSerialState() == 2 || albumM.isCompleted() || (albumM.getAttentionModel() != null && albumM.getAttentionModel().getSerialState() == 2)) {
            stringBuffer.append("<img src=\"" + com.ximalaya.ting.android.a.a.e.main_tag_complete_top_new_xiangsi + "\">  ");
        }
        if (TextUtils.isEmpty(stringBuffer)) {
            return null;
        }
        stringBuffer.append(albumM.getAlbumTitle());
        return Html.fromHtml(stringBuffer.toString(), l.et(this.context), null);
    }

    private String a(Album album, int i) {
        if (album instanceof AlbumM) {
            return TextUtils.isEmpty("") ? ((AlbumM) album).getSubTitle() : "";
        }
        return "";
    }

    public static class a extends BaseAlbumAdapter.a {
        private ImageView ddf;
        private ImageView dgt;

        public a(View view) {
            super(view);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_border);
            this.ddf = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_space_album_tag);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
            this.bFv = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_album_info);
            this.dgt = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_off_sale);
        }
    }
}
