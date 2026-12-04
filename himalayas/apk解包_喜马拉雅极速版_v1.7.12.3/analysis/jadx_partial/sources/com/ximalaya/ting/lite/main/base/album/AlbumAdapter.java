package com.ximalaya.ting.lite.main.base.album;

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
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.lite.main.e.f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumAdapter extends BaseAlbumAdapter {
    private Context mContext;

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Album album, int i, HolderAdapter.a aVar) {
    }

    public AlbumAdapter(Context context, List<Album> list) {
        super(context, list);
        this.mContext = context;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_album_home_lite;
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
            AutoTraceHelper.a(aVar2.bFq, "default", albumM);
            if (aVar2.bFq != null) {
                if (!TextUtils.isEmpty(albumM.getAlbumTitle())) {
                    aVar2.bFq.setContentDescription(albumM.getAlbumTitle());
                } else {
                    aVar2.bFq.setContentDescription("");
                }
            }
            if (com.ximalaya.ting.android.host.util.a.e(albumM) != -1) {
                aVar2.ddf.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
                aVar2.ddf.setVisibility(0);
            } else {
                aVar2.ddf.setVisibility(4);
            }
            h.bZ(this.context).a(aVar2.bFs, album.getLargeCover(), com.ximalaya.ting.android.host.a.d.host_default_album_145, com.ximalaya.ting.android.host.a.d.host_default_album_145);
            aVar2.bzv.setText(a(album, this.context, (int) aVar2.bzv.getTextSize()));
            String strA = a(album, this.bFn);
            if (!TextUtils.isEmpty(strA)) {
                aVar2.bFu.setText(Html.fromHtml(strA));
            } else {
                aVar2.bFu.setText("");
            }
            if (!TextUtils.isEmpty(albumM.getCategoryTag())) {
                a(albumM.getCategoryTag(), aVar2.bFv, this.context);
            }
            a(this.context, aVar2.bFv, com.ximalaya.ting.android.a.a.e.main_ic_play_count, x.aw(albumM.getPlayCount()), Color.parseColor("#999999"), false, false);
            a(this.context, aVar2.bFv, com.ximalaya.ting.android.a.a.e.main_ic_track_count, x.aw(albumM.getIncludeTrackCount()) + " 集", Color.parseColor("#999999"));
        }
    }

    public static void a(String str, LinearLayout linearLayout, Context context) {
        if (TextUtils.isEmpty(str) || context == null || linearLayout == null) {
            return;
        }
        linearLayout.addView(f.aN(context, str));
    }

    public static String a(Album album, int i) {
        return album instanceof AlbumM ? ((AlbumM) album).getSubTitle() : "";
    }

    public static Spanned a(Album album, Context context, int i) {
        String albumTitle;
        if (!(album instanceof AlbumM) || context == null) {
            return null;
        }
        AlbumM albumM = (AlbumM) album;
        boolean z = albumM.getSerialState() == 2 || albumM.isCompleted() || (albumM.getAttentionModel() != null && albumM.getAttentionModel().getSerialState() == 2);
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(Integer.valueOf(com.ximalaya.ting.android.a.a.e.main_tag_complete_top_new));
        }
        if (arrayList.size() > 0) {
            albumTitle = " " + album.getAlbumTitle();
        } else {
            albumTitle = album.getAlbumTitle();
        }
        return l.a(context, albumTitle, arrayList, arrayList.size(), i);
    }

    public static class a extends BaseAlbumAdapter.a {
        private ImageView ddf;
        private ImageView dgt;

        public a(View view) {
            super(view);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover);
            this.ddf = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_space_album_tag);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_border);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
            this.bFv = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_album_info);
            this.dgt = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_off_sale);
        }
    }
}
