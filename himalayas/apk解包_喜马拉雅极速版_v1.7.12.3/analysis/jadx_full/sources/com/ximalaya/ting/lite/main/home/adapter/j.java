package com.ximalaya.ting.lite.main.home.adapter;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.CardView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTImage;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<a, Object> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private String cde;
    private com.ximalaya.ting.android.framework.a.a dqr;
    private Context mContext;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAdSelfRendLargeProvider.java", j.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 309);
    }

    public j(Context context, String str) {
        this.mContext = context;
        this.cde = str;
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(final a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<Object> cVar, View view, int i) {
        com.ximalaya.ting.android.host.model.ad.o recommendAd;
        View adView;
        if (cVar == null || cVar.object == null) {
            return;
        }
        if (cVar.object instanceof com.ximalaya.ting.lite.main.model.album.i) {
            if (!(((com.ximalaya.ting.lite.main.model.album.i) cVar.object).getItem() instanceof com.ximalaya.ting.android.host.model.ad.o)) {
                return;
            } else {
                recommendAd = (com.ximalaya.ting.android.host.model.ad.o) ((com.ximalaya.ting.lite.main.model.album.i) cVar.object).getItem();
            }
        } else if (cVar.object instanceof AlbumM) {
            recommendAd = ((AlbumM) cVar.object).getRecommendAd();
        } else {
            recommendAd = cVar.object instanceof com.ximalaya.ting.android.host.model.ad.o ? (com.ximalaya.ting.android.host.model.ad.o) cVar.object : null;
        }
        if (recommendAd == null) {
            return;
        }
        boolean zEquals = com.ximalaya.ting.android.host.util.b.a.cnr.equals(this.cde);
        if (recommendAd.getFeedAd() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVar.byW);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(aVar.byW);
            Object tag = view.getTag(com.ximalaya.ting.android.a.a.f.main_recommend_ad_bind_layout_id);
            if (!(tag instanceof String) || !TextUtils.equals((String) tag, recommendAd.getBindViewTag())) {
                recommendAd.getFeedAd().registerViewForInteraction((ViewGroup) view, arrayList, arrayList2, com.ximalaya.ting.android.host.manager.c.p.Tc().b(recommendAd.getAdvertis(), this.cde));
                String str = System.nanoTime() + "";
                view.setTag(com.ximalaya.ting.android.a.a.f.main_recommend_ad_bind_layout_id, str);
                recommendAd.setBindViewTag(str);
            }
            List<TTImage> imageList = recommendAd.getFeedAd().getImageList();
            ViewGroup.LayoutParams layoutParams = aVar.bFs.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = com.ximalaya.ting.android.framework.g.b.cm(this.mContext) - com.ximalaya.ting.android.framework.g.b.d(this.mContext, (zEquals ? 14 : 16) * 2);
                layoutParams.height = (int) (((imageList.get(0).getHeight() * 1.0f) / imageList.get(0).getWidth()) * layoutParams.width);
                aVar.bFs.setLayoutParams(layoutParams);
            }
            if (!com.ximalaya.ting.android.host.util.a.l.c(imageList)) {
                com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(aVar.bFs, imageList.get(0).getImageUrl(), -1);
            }
            aVar.bFs.setVisibility(0);
            if (recommendAd.getFeedAd().getImageMode() == 5) {
                recommendAd.getFeedAd().setVideoAdListener(new TTFeedAd.VideoAdListener() { // from class: com.ximalaya.ting.lite.main.home.adapter.j.1
                    @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
                    public void onProgressUpdate(long j, long j2) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
                    public void onVideoAdComplete(TTFeedAd tTFeedAd) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
                    public void onVideoAdContinuePlay(TTFeedAd tTFeedAd) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
                    public void onVideoAdPaused(TTFeedAd tTFeedAd) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
                    public void onVideoError(int i2, int i3) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
                    public void onVideoLoad(TTFeedAd tTFeedAd) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
                    public void onVideoAdStartPlay(TTFeedAd tTFeedAd) {
                        aVar.bFs.setVisibility(4);
                    }
                });
                if (aVar.dqw != null && (adView = recommendAd.getFeedAd().getAdView()) != null && adView.getParent() == null) {
                    aVar.dqw.removeAllViews();
                    aVar.dqw.addView(adView);
                    aVar.dqw.setVisibility(0);
                }
            } else {
                aVar.dqw.setVisibility(4);
            }
            aVar.bzv.setText(recommendAd.getFeedAd().getDescription());
            aVar.dqv.setOnClickListener(new AnonymousClass2(recommendAd, aVar));
            com.ximalaya.ting.android.host.manager.c.p.b(recommendAd.getFeedAd().getAdLogo(), aVar.dqC);
        } else if (recommendAd.getAdvertis() != null && recommendAd.getAdvertis().getAdtype() == 0) {
            ViewGroup.LayoutParams layoutParams2 = aVar.bFs.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = com.ximalaya.ting.android.framework.g.b.cm(this.mContext) - com.ximalaya.ting.android.framework.g.b.d(this.mContext, (zEquals ? 14 : 16) * 2);
                layoutParams2.height = (int) (layoutParams2.width * 0.5625f);
                aVar.bFs.setLayoutParams(layoutParams2);
            }
            com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(aVar.bFs, recommendAd.getAdvertis().getImageUrl(), -1);
            aVar.dqw.setVisibility(4);
            aVar.bzv.setText(recommendAd.getAdvertis().getName());
            aVar.dqv.setOnClickListener(new AnonymousClass3(aVar));
            aVar.byW.setOnClickListener(new AnonymousClass4(recommendAd));
        } else {
            aVar.byW.setVisibility(8);
        }
        if (recommendAd.getFeedAd() != null || (recommendAd.getAdvertis() != null && recommendAd.getAdvertis().getAdtype() == 0)) {
            aVar.dqx.setVisibility("sub_feed_skip".equals(this.cde) ? 0 : 8);
            aVar.dqv.setVisibility(ns(this.cde) ? 8 : 0);
            aVar.dqy.setVisibility(ns(this.cde) ? 0 : 8);
            if (com.ximalaya.ting.android.host.util.b.a.cnr.equals(this.cde) || "sub_personal_center_large".equals(this.cde)) {
                aVar.byW.setBackground(null);
            }
            if ("sub_personal_center_large".equals(this.cde) || zEquals) {
                aVar.dqz.setVisibility(8);
                aVar.bzv.setMaxLines(1);
                ViewGroup.LayoutParams layoutParams3 = aVar.bzv.getLayoutParams();
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    if (marginLayoutParams.rightMargin == 0) {
                        marginLayoutParams.rightMargin = com.ximalaya.ting.android.framework.g.b.d(aVar.bzv.getContext(), 16.0f);
                        aVar.bzv.setLayoutParams(layoutParams3);
                    }
                }
            } else {
                aVar.dqz.setVisibility(0);
                aVar.bzv.setMaxLines(2);
                ViewGroup.LayoutParams layoutParams4 = aVar.bzv.getLayoutParams();
                if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    if (marginLayoutParams2.rightMargin != 0) {
                        marginLayoutParams2.rightMargin = 0;
                        aVar.bzv.setLayoutParams(layoutParams4);
                    }
                }
            }
            if (zEquals) {
                int iD = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 7.0f);
                aVar.byW.setPadding(iD, 0, iD, iD);
            }
            if (!com.ximalaya.ting.android.host.manager.a.c.SO()) {
                aVar.dqB.setVisibility(0);
                aVar.dqB.setOnClickListener(new AnonymousClass5());
                if ("sub_personal_center_large".equals(this.cde)) {
                    new com.ximalaya.ting.android.xmtrace.g.j().nl(12834).mO("exposure").bj(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE, "adBlockTips").ath();
                } else if (com.ximalaya.ting.android.host.util.b.a.cnr.equals(this.cde)) {
                    new com.ximalaya.ting.android.xmtrace.g.j().nl(12833).mO("exposure").bj(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE, "adBlockTips").ath();
                }
            }
            aVar.byW.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.j$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ a dqs;
        final /* synthetic */ com.ximalaya.ting.android.host.model.ad.o dqu;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAdSelfRendLargeProvider.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAdSelfRendLargeProvider$2", "android.view.View", "view", "", "void"), 182);
        }

        AnonymousClass2(com.ximalaya.ting.android.host.model.ad.o oVar, a aVar) {
            this.dqu = oVar;
            this.dqs = aVar;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            anonymousClass2.dqu.setFeedAd(null);
            anonymousClass2.dqs.byW.setVisibility(8);
            if (j.this.dqr != null) {
                j.this.dqr.onReady();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.j$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ a dqs;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAdSelfRendLargeProvider.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAdSelfRendLargeProvider$3", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.UNZIP_OTHER_ERROR);
        }

        AnonymousClass3(a aVar) {
            this.dqs = aVar;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            anonymousClass3.dqs.byW.setVisibility(8);
            if (j.this.dqr != null) {
                j.this.dqr.onReady();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.j$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.android.host.model.ad.o dqu;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAdSelfRendLargeProvider.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAdSelfRendLargeProvider$4", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION);
        }

        AnonymousClass4(com.ximalaya.ting.android.host.model.ad.o oVar) {
            this.dqu = oVar;
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.host.manager.c.a.a(MainApplication.getMyApplicationContext(), anonymousClass4.dqu.getAdvertis(), j.this.cde);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new m(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.j$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAdSelfRendLargeProvider.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAdSelfRendLargeProvider$5", "android.view.View", "view", "", "void"), 271);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            Activity mainActivity = MainApplication.getMainActivity();
            if (com.ximalaya.ting.android.host.util.a.l.Q(mainActivity)) {
                Bundle bundle = new Bundle();
                bundle.putString("extra_url", com.ximalaya.ting.android.host.util.b.e.aad().afO());
                ((MainActivity) mainActivity).a(NativeHybridFragment.H(bundle), view, 0, 0);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new n(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private boolean ns(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return com.ximalaya.ting.android.host.util.b.a.cnr.equals(str);
    }

    static final View a(j jVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_recommend_ad_self_rend_large_item;
        return (View) com.ximalaya.a.c.Hm().a(new o(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: ea, reason: merged with bridge method [inline-methods] */
    public a buildHolder(View view) {
        return new a(view);
    }

    public void f(com.ximalaya.ting.android.framework.a.a aVar) {
        this.dqr = aVar;
    }

    public class a extends HolderAdapter.a {
        ImageView bFs;
        View byW;
        TextView bzv;
        View dqA;
        TextView dqB;
        ImageView dqC;
        ImageView dqv;
        CardView dqw;
        View dqx;
        TextView dqy;
        FrameLayout dqz;

        private a(View view) {
            this.dqA = view;
            this.byW = view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_lay);
            this.dqv = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_track_dislike);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_track_cover);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title);
            this.dqw = (CardView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_video);
            this.dqx = view.findViewById(com.ximalaya.ting.android.a.a.f.main_v_divider);
            this.dqy = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_look_info);
            this.dqz = (FrameLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_right_btn_lay);
            this.dqB = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_vip_click);
            this.dqC = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_ad_tag);
        }
    }
}
