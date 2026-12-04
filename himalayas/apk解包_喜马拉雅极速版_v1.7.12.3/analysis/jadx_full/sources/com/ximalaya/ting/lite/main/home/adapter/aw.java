package com.ximalaya.ting.lite.main.home.adapter;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class aw extends com.ximalaya.ting.android.xmtrace.widget.a<a> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private BaseFragment2 bLs;
    private List<com.ximalaya.ting.lite.main.model.album.i> cqG;
    private Activity mActivity;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendRealTimeRecommendModuleItemAdapter.java", aw.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 62);
    }

    public aw(BaseFragment2 baseFragment2) {
        this.bLs = baseFragment2;
        BaseFragment2 baseFragment3 = this.bLs;
        if (baseFragment3 != null) {
            this.mActivity = baseFragment3.eY();
        }
        if (this.mActivity == null) {
            this.mActivity = BaseApplication.getOptActivity();
        }
    }

    @Override // com.ximalaya.ting.android.xmtrace.widget.b
    public Object getItem(int i) {
        List<com.ximalaya.ting.lite.main.model.album.i> list = this.cqG;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.cqG.get(i);
    }

    static final View a(aw awVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i2 = com.ximalaya.ting.android.a.a.h.main_item_real_time_recommend;
        return new a((View) com.ximalaya.a.c.Hm().a(new az(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
    }

    @Override // android.support.v7.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        List<com.ximalaya.ting.lite.main.model.album.i> list = this.cqG;
        if (list == null || i < 0 || i >= list.size()) {
            return;
        }
        com.ximalaya.ting.lite.main.model.album.i iVar = this.cqG.get(i);
        if (iVar.getItemType() != null) {
            switch (iVar.getItemType()) {
                case "ALBUM":
                    if (iVar.getItem() instanceof AlbumM) {
                        a((AlbumM) iVar.getItem(), aVar);
                        break;
                    }
                    break;
                case "TRACK":
                    if (iVar.getItem() instanceof TrackM) {
                        a((TrackM) iVar.getItem(), aVar);
                        break;
                    }
                    break;
            }
        }
    }

    private void a(AlbumM albumM, a aVar) {
        aVar.cvy.setText(albumM.getAlbumTitle());
        com.ximalaya.ting.android.framework.c.h.bZ(this.mActivity).a(aVar.dde, albumM.getValidCover(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
        aVar.ddi.setText(com.ximalaya.ting.android.framework.g.x.aw(albumM.getPlayCount()));
        aVar.ddi.setVisibility(0);
        if (com.ximalaya.ting.android.host.util.a.e(albumM) != -1) {
            aVar.dsc.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
            aVar.dsc.setVisibility(0);
        } else {
            aVar.dsc.setVisibility(4);
        }
        aVar.drj.setVisibility(4);
        aVar.itemView.setOnClickListener(new AnonymousClass1(albumM));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.aw$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ AlbumM drc;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendRealTimeRecommendModuleItemAdapter.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendRealTimeRecommendModuleItemAdapter$1", "android.view.View", "v", "", "void"), 105);
        }

        AnonymousClass1(AlbumM albumM) {
            this.drc = albumM;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            aw.this.s(anonymousClass1.drc);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ax(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(AlbumM albumM) {
        com.ximalaya.ting.android.host.manager.z.a.a(albumM, 99, 99, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, BaseApplication.getOptActivity());
    }

    private void a(TrackM trackM, a aVar) {
        aVar.cvy.setText(trackM.getTrackTitle());
        com.ximalaya.ting.android.framework.c.h.bZ(this.mActivity).a(aVar.dde, trackM.getValidCover(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
        aVar.ddi.setVisibility(4);
        aVar.drj.setVisibility(0);
        aVar.itemView.setOnClickListener(new AnonymousClass2(trackM, aVar));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.aw$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ TrackM dsa;
        final /* synthetic */ a dsb;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendRealTimeRecommendModuleItemAdapter.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendRealTimeRecommendModuleItemAdapter$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.DOWNLOAD_THROWABLE);
        }

        AnonymousClass2(TrackM trackM, a aVar) {
            this.dsa = trackM;
            this.dsb = aVar;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.host.util.c.d.a((Context) aw.this.mActivity, (Track) anonymousClass2.dsa, true, anonymousClass2.dsb.itemView);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ay(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public int getItemCount() {
        List<com.ximalaya.ting.lite.main.model.album.i> list = this.cqG;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void setData(List<com.ximalaya.ting.lite.main.model.album.i> list) {
        this.cqG = list;
    }

    public static final class a extends RecyclerView.v {
        private TextView cvy;
        private ImageView dde;
        private TextView ddi;
        private ImageView drj;
        private ImageView dsc;

        a(View view) {
            super(view);
            this.dde = (ImageView) this.itemView.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_cover);
            this.cvy = (TextView) this.itemView.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title);
            this.ddi = (TextView) this.itemView.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_play_count);
            this.dsc = (ImageView) this.itemView.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover_tag);
            this.drj = (ImageView) this.itemView.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_play_btn);
        }
    }
}
