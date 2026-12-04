package com.ximalaya.ting.lite.main.home.adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.model.album.RecommendTrackItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class aj implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private BaseFragment2 bLs;
    private com.ximalaya.ting.lite.main.album.a.b dqZ;
    private f drw;
    private Activity mActivity;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFeedTrackAdapterProvider.java", aj.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 332);
    }

    private boolean o(Track track) {
        return false;
    }

    public aj(BaseFragment2 baseFragment2, f fVar, com.ximalaya.ting.lite.main.album.a.b bVar) {
        this.bLs = baseFragment2;
        this.drw = fVar;
        this.mActivity = baseFragment2.eY();
        this.dqZ = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public void bindViewDatas(HolderAdapter.a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar, View view, int i) {
        if (aVar == null || cVar == null || !(cVar.object instanceof com.ximalaya.ting.lite.main.model.album.i)) {
            return;
        }
        com.ximalaya.ting.lite.main.model.album.i iVar = (com.ximalaya.ting.lite.main.model.album.i) cVar.object;
        if (iVar.getItem() instanceof RecommendTrackItem) {
            RecommendTrackItem recommendTrackItem = (RecommendTrackItem) iVar.getItem();
            a aVar2 = (a) aVar;
            com.ximalaya.ting.android.framework.c.h.bZ(this.mActivity).a(this.bLs, aVar2.drQ, recommendTrackItem.getValidCover(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
            com.ximalaya.ting.android.host.util.d.a.dl(aVar2.drj);
            aVar2.drj.setImageResource(com.ximalaya.ting.android.a.a.e.main_btn_feed_stream_track_play);
            if (bF(recommendTrackItem.getDataId())) {
                aVar2.cvy.setTextColor(Color.parseColor("#f86442"));
                if (com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).isPlaying()) {
                    aVar2.drj.setImageResource(com.ximalaya.ting.android.a.a.e.main_btn_feed_stream_track_pause);
                } else if (com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).alS()) {
                    aVar2.drj.setImageResource(com.ximalaya.ting.android.a.a.e.main_img_feed_stream_track_loading);
                    com.ximalaya.ting.android.host.util.d.a.f(this.mActivity, aVar2.drj);
                }
                aVar2.drM.setVisibility(8);
                aVar2.drN.setVisibility(0);
            } else {
                if (recommendTrackItem.isClicked()) {
                    aVar2.cvy.setTextColor(Color.parseColor("#999999"));
                } else {
                    aVar2.cvy.setTextColor(android.support.v4.content.a.m(this.mActivity, com.ximalaya.ting.android.a.a.c.main_color_black));
                }
                aVar2.drM.setVisibility(0);
                aVar2.drN.setVisibility(8);
            }
            if (bG(recommendTrackItem.getDataId())) {
                aVar2.drR.setVisibility(0);
                ((AnimationDrawable) aVar2.drR.getDrawable()).start();
                SpannableString spannableString = new SpannableString(recommendTrackItem.getTrackTitle());
                spannableString.setSpan(new LeadingMarginSpan.Standard(com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 16.0f), 0), 0, spannableString.length(), 18);
                aVar2.cvy.setText(spannableString);
            } else {
                com.ximalaya.ting.android.host.util.d.a.dl(aVar2.drR);
                aVar2.drR.setVisibility(4);
                aVar2.cvy.setText(recommendTrackItem.getTrackTitle());
            }
            if (!TextUtils.isEmpty(recommendTrackItem.getTrackIntro())) {
                aVar2.drL.setText(recommendTrackItem.getTrackIntro());
                aVar2.drL.setVisibility(0);
            } else {
                aVar2.drL.setVisibility(8);
            }
            aVar2.ddg.setMaxWidth((com.ximalaya.ting.android.framework.g.b.cm(this.mActivity) - com.ximalaya.ting.android.framework.g.b.d(this.mActivity, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL)) - (this.mActivity.getResources().getDimensionPixelSize(com.ximalaya.ting.android.a.a.d.main_find_recommend_stream_item_margin) * 2));
            if (recommendTrackItem.getAlbum() != null && !TextUtils.isEmpty(recommendTrackItem.getAlbum().getAlbumTitle())) {
                aVar2.ddg.setText(recommendTrackItem.getAlbum().getAlbumTitle());
                aVar2.ddg.setVisibility(0);
            } else {
                aVar2.ddg.setVisibility(8);
            }
            if (recommendTrackItem.getPlayCount() > 0) {
                aVar2.ddi.setText(com.ximalaya.ting.android.framework.g.x.jv(recommendTrackItem.getPlayCount()) + "播放");
                aVar2.ddi.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(this.mActivity, com.ximalaya.ting.android.a.a.e.main_ic_recommend_stream_listen), null, null, null);
                aVar2.ddi.setVisibility(0);
            } else {
                aVar2.ddi.setVisibility(8);
            }
            aVar2.drQ.setOnClickListener(new AnonymousClass1(recommendTrackItem, i, iVar, cVar));
            AutoTraceHelper.a((View) aVar2.drQ, "default", new AutoTraceHelper.DataWrap(i, iVar));
            view.setOnClickListener(new AnonymousClass2(recommendTrackItem, i, iVar, cVar));
            aVar2.drK.setOnClickListener(new AnonymousClass3(recommendTrackItem, i, iVar, cVar));
            AutoTraceHelper.a(view, "default", new AutoTraceHelper.DataWrap(i, iVar));
            AutoTraceHelper.a((View) aVar2.drK, "default", new AutoTraceHelper.DataWrap(i, iVar));
            aVar2.drO.setOnClickListener(new AnonymousClass4(recommendTrackItem));
            AutoTraceHelper.a((View) aVar2.drO, "default", new AutoTraceHelper.DataWrap(i, iVar));
            aVar2.drP.setOnClickListener(new AnonymousClass5(recommendTrackItem));
            AutoTraceHelper.a((View) aVar2.drP, "default", new AutoTraceHelper.DataWrap(i, iVar));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.aj$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ RecommendTrackItem drG;
        final /* synthetic */ com.ximalaya.ting.lite.main.model.album.i dry;
        final /* synthetic */ com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c drz;
        final /* synthetic */ int sp;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFeedTrackAdapterProvider.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendFeedTrackAdapterProvider$1", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.STARTDOWNLOAD_8);
        }

        AnonymousClass1(RecommendTrackItem recommendTrackItem, int i, com.ximalaya.ting.lite.main.model.album.i iVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
            this.drG = recommendTrackItem;
            this.sp = i;
            this.dry = iVar;
            this.drz = cVar;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            boolean zBG = aj.this.bG(anonymousClass1.drG.getDataId());
            if (zBG) {
                com.ximalaya.ting.android.opensdk.player.a.eS(aj.this.mActivity).pause();
                aj.this.drw.notifyDataSetChanged();
            } else {
                aj.this.a(anonymousClass1.drG, view, anonymousClass1.sp);
                aj.this.drw.notifyDataSetChanged();
                aj.this.a(anonymousClass1.drG, com.ximalaya.ting.lite.main.album.a.b.a.CLICK, anonymousClass1.dry, anonymousClass1.drz);
            }
            aj.this.a(zBG, anonymousClass1.drG, anonymousClass1.drz, anonymousClass1.dry, anonymousClass1.sp);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ak(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.aj$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ RecommendTrackItem drG;
        final /* synthetic */ com.ximalaya.ting.lite.main.model.album.i dry;
        final /* synthetic */ com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c drz;
        final /* synthetic */ int sp;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFeedTrackAdapterProvider.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendFeedTrackAdapterProvider$2", "android.view.View", "v", "", "void"), 183);
        }

        AnonymousClass2(RecommendTrackItem recommendTrackItem, int i, com.ximalaya.ting.lite.main.model.album.i iVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
            this.drG = recommendTrackItem;
            this.sp = i;
            this.dry = iVar;
            this.drz = cVar;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            anonymousClass2.drG.setClicked(true);
            if (!com.ximalaya.ting.android.configurecenter.d.Hu().getBool("toc", "soundbarclick", true)) {
                if (aj.this.bG(anonymousClass2.drG.getDataId())) {
                    com.ximalaya.ting.android.opensdk.player.a.eS(aj.this.mActivity).pause();
                    aj.this.drw.notifyDataSetChanged();
                } else {
                    aj.this.a(anonymousClass2.drG, view, anonymousClass2.sp);
                    aj.this.drw.notifyDataSetChanged();
                    aj.this.a(anonymousClass2.drG, com.ximalaya.ting.lite.main.album.a.b.a.CLICK, anonymousClass2.dry, anonymousClass2.drz);
                }
            } else {
                aj.this.a(anonymousClass2.drG, view, anonymousClass2.sp);
                aj.this.bLs.K(view, 2);
                aj.this.drw.notifyDataSetChanged();
                aj.this.a(anonymousClass2.drG, com.ximalaya.ting.lite.main.album.a.b.a.CLICK, anonymousClass2.dry, anonymousClass2.drz);
            }
            aj.this.a(anonymousClass2.drG, anonymousClass2.sp, anonymousClass2.drz, anonymousClass2.dry);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new al(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.aj$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ RecommendTrackItem drG;
        final /* synthetic */ com.ximalaya.ting.lite.main.model.album.i dry;
        final /* synthetic */ com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c drz;
        final /* synthetic */ int sp;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFeedTrackAdapterProvider.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendFeedTrackAdapterProvider$3", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.UNZIP_IO_ERROR);
        }

        AnonymousClass3(RecommendTrackItem recommendTrackItem, int i, com.ximalaya.ting.lite.main.model.album.i iVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
            this.drG = recommendTrackItem;
            this.sp = i;
            this.dry = iVar;
            this.drz = cVar;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            aj.this.a(anonymousClass3.drG, view, anonymousClass3.sp, anonymousClass3.dry, anonymousClass3.drz);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new am(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.aj$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ RecommendTrackItem drG;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFeedTrackAdapterProvider.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendFeedTrackAdapterProvider$4", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.COPY_TMPDIR_ERROR);
        }

        AnonymousClass4(RecommendTrackItem recommendTrackItem) {
            this.drG = recommendTrackItem;
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            aj.this.af(anonymousClass4.drG);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new an(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.aj$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ RecommendTrackItem drG;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFeedTrackAdapterProvider.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendFeedTrackAdapterProvider$5", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS);
        }

        AnonymousClass5(RecommendTrackItem recommendTrackItem) {
            this.drG = recommendTrackItem;
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            aj.this.ae(anonymousClass5.drG);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ao(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final RecommendTrackItem recommendTrackItem, View view, final int i, final com.ximalaya.ting.lite.main.model.album.i iVar, final com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
        if (recommendTrackItem == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.util.a.l.c(recommendTrackItem.getDislikeReasons())) {
            a(recommendTrackItem, view, new com.ximalaya.ting.android.opensdk.b.c<JSONObject>() { // from class: com.ximalaya.ting.lite.main.home.adapter.aj.6
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public void onSuccess(JSONObject jSONObject) {
                    if (aj.this.bLs != null && aj.this.bLs.IX()) {
                        com.ximalaya.ting.android.framework.g.g.fA("将减少类似推荐");
                        if (aj.this.drw != null) {
                            aj.this.drw.removeItem(i);
                        }
                        aj.this.a(recommendTrackItem, com.ximalaya.ting.lite.main.album.a.b.a.UNINTERESTED, iVar, cVar);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i2, String str) {
                    if (aj.this.bLs != null && aj.this.bLs.IX()) {
                        com.ximalaya.ting.android.framework.g.g.fz("操作失败");
                    }
                }
            });
            return;
        }
        f fVar = this.drw;
        if (fVar != null) {
            fVar.removeItem(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(RecommendTrackItem recommendTrackItem, com.ximalaya.ting.lite.main.album.a.b.a aVar, com.ximalaya.ting.lite.main.model.album.i iVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
        com.ximalaya.ting.lite.main.album.a.b bVar = this.dqZ;
        if (bVar == null || recommendTrackItem == null) {
            return;
        }
        bVar.a(com.ximalaya.ting.lite.main.album.a.b.EnumC0301b.TRACK, recommendTrackItem.getDataId(), aVar, recommendTrackItem.getCategoryId(), iVar, cVar);
    }

    private void a(final RecommendTrackItem recommendTrackItem, View view, final com.ximalaya.ting.android.opensdk.b.c<JSONObject> cVar) {
        Activity topActivity;
        if (recommendTrackItem == null || recommendTrackItem.getDislikeReasons() == null || (topActivity = BaseApplication.getTopActivity()) == null) {
            return;
        }
        final com.ximalaya.ting.lite.main.home.view.d dVar = new com.ximalaya.ting.lite.main.home.view.d(topActivity, recommendTrackItem.getDislikeReasons());
        BaseFragment2 baseFragment2 = this.bLs;
        if (baseFragment2 != null) {
            dVar.f(baseFragment2);
        }
        dVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.ximalaya.ting.lite.main.home.adapter.aj.7
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                com.ximalaya.ting.lite.main.model.album.e eVarAxH = dVar.axH();
                if (eVarAxH == null) {
                    return;
                }
                HashMap map = new HashMap();
                map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, String.valueOf(recommendTrackItem.getDataId()));
                map.put("level", "track");
                if (recommendTrackItem.getAlbum() != null) {
                    map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(recommendTrackItem.getAlbum().getAlbumId()));
                }
                map.put("source", "discoveryFeed");
                map.put("name", eVarAxH.name);
                map.put("value", eVarAxH.value);
                com.ximalaya.ting.lite.main.d.a.B(map, cVar);
            }
        });
        dVar.a(topActivity, view);
    }

    protected void a(RecommendTrackItem recommendTrackItem, int i, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar, com.ximalaya.ting.lite.main.model.album.i iVar) {
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("flow", "homepage", "track", "");
        if (recommendTrackItem.getRecInfo() != null) {
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmRecContent(recommendTrackItem.getRecInfo().getRecTrack(), recommendTrackItem.getRecInfo().getRecSrc());
        }
    }

    protected void a(boolean z, RecommendTrackItem recommendTrackItem, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar, com.ximalaya.ting.lite.main.model.album.i iVar, int i) {
        com.ximalaya.ting.android.host.xdcs.a.b bVar = new com.ximalaya.ting.android.host.xdcs.a.b();
        if (z) {
            bVar.setItemId("pause");
            return;
        }
        bVar.setItemId("play");
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("flow", "homepage", "track", "");
        if (recommendTrackItem.getRecInfo() != null) {
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmRecContent(recommendTrackItem.getRecInfo().getRecTrack(), recommendTrackItem.getRecInfo().getRecSrc());
        }
    }

    static final View a(aj ajVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_item_recommend_track;
        return (View) com.ximalaya.a.c.Hm().a(new ap(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae(Track track) {
        com.ximalaya.ting.lite.main.e.b.a(this.mActivity, track, IShareDstType.SHARE_TYPE_WX_FRIEND, 11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void af(Track track) {
        com.ximalaya.ting.lite.main.e.b.a(this.mActivity, track, IShareDstType.SHARE_TYPE_WX_CIRCLE, 11);
    }

    public void a(Track track, View view, int i) {
        if (track == null || bG(track.getDataId())) {
            return;
        }
        if (bF(track.getDataId())) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).play();
            return;
        }
        if (o(track)) {
            com.ximalaya.ting.android.host.manager.a.c.dd(this.mActivity);
            return;
        }
        f fVar = this.drw;
        if (fVar != null) {
            List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> listData = fVar.getListData();
            List arrayList = new ArrayList();
            for (com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar : listData) {
                if (cVar != null && (cVar.getObject() instanceof com.ximalaya.ting.lite.main.model.album.i) && (((com.ximalaya.ting.lite.main.model.album.i) cVar.getObject()).getItem() instanceof RecommendTrackItem)) {
                    arrayList.add((Track) ((com.ximalaya.ting.lite.main.model.album.i) cVar.getObject()).getItem());
                }
            }
            if (arrayList.size() >= 200) {
                int iIndexOf = arrayList.indexOf(track);
                int i2 = iIndexOf - 99;
                if (i2 < 0) {
                    arrayList = arrayList.subList(0, 198);
                } else {
                    int i3 = iIndexOf + 99;
                    if (i3 >= arrayList.size()) {
                        arrayList = arrayList.subList(arrayList.size() - 199, arrayList.size() - 1);
                    } else {
                        arrayList = arrayList.subList(i2, i3);
                    }
                }
            }
            com.ximalaya.ting.android.host.util.c.d.a((Context) this.mActivity, (List<Track>) arrayList, arrayList.indexOf(track), false, view);
        }
    }

    private boolean bF(long j) {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).alh();
        return playableModelAlh != null && playableModelAlh.getDataId() > 0 && playableModelAlh.getDataId() == j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bG(long j) {
        return bF(j) && com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).isPlaying();
    }

    private static class a extends HolderAdapter.a {
        View cBN;
        TextView cvy;
        TextView ddg;
        TextView ddi;
        ImageView drK;
        TextView drL;
        LinearLayout drM;
        LinearLayout drN;
        ImageView drO;
        ImageView drP;
        ImageView drQ;
        ImageView drR;
        ImageView drj;

        a(View view) {
            this.cBN = view;
            this.drK = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_track_dislike);
            this.cvy = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title);
            this.ddg = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
            this.ddi = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_play_count);
            this.drL = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_track_intro);
            this.drM = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ll_track_info);
            this.drN = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ll_share);
            this.drO = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_share_to_moments);
            this.drP = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_share_to_wechat);
            this.drQ = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_track_cover);
            this.drj = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_play_btn);
            this.drR = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_playing_icon_before_title);
        }
    }
}
