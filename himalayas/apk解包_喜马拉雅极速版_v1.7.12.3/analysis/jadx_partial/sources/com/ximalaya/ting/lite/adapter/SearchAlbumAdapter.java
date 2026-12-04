package com.ximalaya.ting.lite.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.view.m;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class SearchAlbumAdapter extends HolderAdapter<Album> {
    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Album album, int i, HolderAdapter.a aVar) {
    }

    public SearchAlbumAdapter(Context context) {
        super(context, new ArrayList());
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.c.a.d.search_item_result_album;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00a4  */
    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Album album, int i) {
        if (aVar instanceof a) {
            a aVar2 = (a) aVar;
            h.bZ(this.context).a(aVar2.dde, album.getValidCover(), com.ximalaya.ting.android.c.a.b.host_default_album_145);
            if (album.getIsFinished() == 2) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("完结");
                Drawable drawableK = android.support.v4.content.a.k(this.context, com.ximalaya.ting.android.c.a.b.host_abc_tag_end);
                if (drawableK != null) {
                    drawableK.setBounds(0, 0, com.ximalaya.ting.android.framework.g.b.d(this.context, 28.0f), com.ximalaya.ting.android.framework.g.b.d(this.context, 16.0f));
                    spannableStringBuilder.setSpan(new com.ximalaya.ting.android.host.util.e.a(drawableK), 0, spannableStringBuilder.length(), 17);
                }
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(new m(com.ximalaya.ting.android.framework.g.b.d(this.context, 6.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
                spannableStringBuilder.append((CharSequence) album.getAlbumTitle());
                aVar2.ddg.setText(spannableStringBuilder);
            } else {
                aVar2.ddg.setText(album.getAlbumTitle());
            }
            boolean z = album instanceof AlbumM;
            if (z) {
                AlbumM albumM = (AlbumM) album;
                if (com.ximalaya.ting.android.host.util.a.e(albumM) != -1) {
                    aVar2.ddf.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
                    aVar2.ddf.setVisibility(0);
                } else {
                    aVar2.ddf.setVisibility(4);
                }
            } else {
                aVar2.ddf.setVisibility(4);
            }
            if (z && ((AlbumM) album).isSearchModuleItemClicked()) {
                aVar2.ddg.setTextColor(Color.parseColor("#999999"));
            } else {
                aVar2.ddg.setTextColor(Color.parseColor("#111111"));
            }
            String highLightTitle2 = z ? ((AlbumM) album).getHighLightTitle2() : album.getAlbumIntro();
            if (TextUtils.isEmpty(highLightTitle2)) {
                highLightTitle2 = album.getAlbumIntro();
            }
            if (TextUtils.isEmpty(highLightTitle2)) {
                highLightTitle2 = "暂无简介";
            }
            aVar2.ddh.setText(highLightTitle2);
            aVar2.ddi.setText(x.aw(album.getPlayCount()));
            aVar2.ddj.setText(album.getIncludeTrackCount() + "");
            AutoTraceHelper.a(aVar2.bFq, "default", new AutoTraceHelper.DataWrap(i, album));
        }
    }

    class a extends HolderAdapter.a {
        View bFq;
        ImageView dde;
        ImageView ddf;
        TextView ddg;
        TextView ddh;
        TextView ddi;
        TextView ddj;

        a(View view) {
            this.bFq = view;
            this.dde = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_iv_cover);
            this.ddf = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_iv_space_album_tag);
            this.ddg = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_album_name);
            this.ddh = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_album_intro);
            this.ddi = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_album_play_count);
            this.ddj = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_album_track_count);
        }
    }
}
