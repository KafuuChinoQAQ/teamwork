package com.ximalaya.ting.lite.main.subscribe.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.adapter.album.BaseAlbumAdapter;
import com.ximalaya.ting.android.host.data.model.d.b;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.a.k;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.base.album.AlbumAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MySubscribeListAdapter extends BaseAlbumAdapter {
    private BaseFragment2 bLs;
    private Context mContext;

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Album album, int i, HolderAdapter.a aVar) {
    }

    public MySubscribeListAdapter(BaseFragment2 baseFragment2, List<Album> list) {
        super(baseFragment2.getContext(), list);
        this.mContext = this.context;
        this.bLs = baseFragment2;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_woting_subscribe_list;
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
    @SuppressLint({"SetTextI18n"})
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
            h.bZ(this.context).a(aVar2.bFs, album.getLargeCover(), com.ximalaya.ting.android.host.a.d.host_default_album_145, com.ximalaya.ting.android.host.a.d.host_default_album_145);
            aVar2.bzv.setText(AlbumAdapter.a(album, this.context, (int) aVar2.bzv.getTextSize()));
            aVar2.bFu.setText(j(albumM));
            aVar2.dgt.setVisibility(albumM.getStatus() == 2 ? 0 : 4);
            long jF = k.f(albumM);
            aVar2.dDu.setText(jF > 0 ? k.aS(jF) : "");
            b attentionModel = albumM.getAttentionModel();
            if (attentionModel == null || attentionModel.getUnreadNum() <= 0) {
                aVar2.dDv.setVisibility(4);
            } else {
                aVar2.dDv.setVisibility(0);
                aVar2.dDv.setText(x.jv(attentionModel.getUnreadNum()) + "更新");
            }
            aVar2.bFq.setOnClickListener(new AnonymousClass1(albumM));
            if (com.ximalaya.ting.android.host.util.a.e(albumM) != -1) {
                aVar2.ddf.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
                aVar2.ddf.setVisibility(0);
            } else {
                aVar2.ddf.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.subscribe.adapter.MySubscribeListAdapter$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ AlbumM drc;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("MySubscribeListAdapter.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.subscribe.adapter.MySubscribeListAdapter$1", "android.view.View", "v", "", "void"), 114);
        }

        AnonymousClass1(AlbumM albumM) {
            this.drc = albumM;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            AlbumM albumM = anonymousClass1.drc;
            com.ximalaya.ting.android.host.manager.z.a.a(albumM, 1, 0, albumM.getRecommentSrc(), anonymousClass1.drc.getRecTrack(), -1, MySubscribeListAdapter.this.bLs.eY());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new com.ximalaya.ting.lite.main.subscribe.adapter.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private String j(Album album) {
        String trackTitle = "";
        if (album instanceof AlbumM) {
            AlbumM albumM = (AlbumM) album;
            b attentionModel = albumM.getAttentionModel();
            trackTitle = attentionModel != null ? attentionModel.getTrackTitle() : "";
            if (TextUtils.isEmpty(trackTitle)) {
                trackTitle = albumM.getSubTitle();
            }
            if (TextUtils.isEmpty(trackTitle)) {
                trackTitle = (albumM.getTracks() == null || albumM.getTracks().get(0) == null) ? "" : albumM.getTracks().get(0).getTrackTitle();
            }
            if (TextUtils.isEmpty(trackTitle) && albumM.getStatus() == 2) {
                trackTitle = "该专辑已下架";
            }
        }
        return TextUtils.isEmpty(trackTitle) ? album.getAlbumIntro() : trackTitle;
    }

    public static class a extends BaseAlbumAdapter.a {
        private TextView dDu;
        private TextView dDv;
        private ImageView ddf;
        private ImageView dgt;

        public a(View view) {
            super(view);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_border);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
            this.dgt = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_off_sale);
            this.dDu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_update_time_text);
            this.dDv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_ask_update);
            this.ddf = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_space_album_tag);
        }
    }
}
