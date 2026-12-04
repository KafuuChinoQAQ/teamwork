package com.ximalaya.ting.lite.main.home.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTImage;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class p implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<a, Object> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private String cde;
    private int dqD;
    private Context mContext;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAdSelfRendSmallProvider.java", p.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY);
    }

    public p(Context context, String str) {
        this.mContext = context;
        this.dqD = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 16.0f);
        this.cde = str;
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<Object> cVar, View view, int i) {
        if (cVar == null || cVar.object == null) {
            return;
        }
        com.ximalaya.ting.android.host.model.ad.o recommendAd = null;
        if (cVar.object instanceof com.ximalaya.ting.lite.main.model.album.i) {
            if (!(((com.ximalaya.ting.lite.main.model.album.i) cVar.object).getItem() instanceof com.ximalaya.ting.android.host.model.ad.o)) {
                return;
            } else {
                recommendAd = (com.ximalaya.ting.android.host.model.ad.o) ((com.ximalaya.ting.lite.main.model.album.i) cVar.object).getItem();
            }
        } else if (cVar.object instanceof AlbumM) {
            recommendAd = ((AlbumM) cVar.object).getRecommendAd();
        } else if (cVar.object instanceof com.ximalaya.ting.android.host.model.ad.o) {
            recommendAd = (com.ximalaya.ting.android.host.model.ad.o) cVar.object;
        }
        if (recommendAd == null) {
            return;
        }
        if (recommendAd.getFeedAd() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(view);
            Object tag = view.getTag(com.ximalaya.ting.android.a.a.f.main_recommend_ad_bind_layout_id);
            if (!(tag instanceof String) || !TextUtils.equals((String) tag, recommendAd.getBindViewTag())) {
                recommendAd.getFeedAd().registerViewForInteraction((ViewGroup) view, arrayList, arrayList2, com.ximalaya.ting.android.host.manager.c.p.Tc().b(recommendAd.getAdvertis(), this.cde));
                String str = System.nanoTime() + "";
                view.setTag(com.ximalaya.ting.android.a.a.f.main_recommend_ad_bind_layout_id, str);
                recommendAd.setBindViewTag(str);
            }
            List<TTImage> imageList = recommendAd.getFeedAd().getImageList();
            if (!com.ximalaya.ting.android.host.util.a.l.c(imageList)) {
                com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(aVar.bFs, imageList.get(0).getImageUrl(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
            }
            aVar.bzv.setText(recommendAd.getFeedAd().getDescription());
            aVar.dha.setText(recommendAd.getFeedAd().getTitle());
            aVar.byW.setVisibility(0);
            aVar.dqv.setOnClickListener(new AnonymousClass1(recommendAd, aVar));
            aVar.dqx.setVisibility("sub_feed_skip".equals(this.cde) ? 0 : 8);
            aVar.dqv.setVisibility(0);
            if (aVar.byW.getPaddingLeft() != this.dqD) {
                View view2 = aVar.byW;
                int i2 = this.dqD;
                view2.setPadding(i2, i2, i2, 0);
                return;
            }
            return;
        }
        aVar.byW.setVisibility(8);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.p$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ a dqE;
        final /* synthetic */ com.ximalaya.ting.android.host.model.ad.o dqu;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAdSelfRendSmallProvider.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAdSelfRendSmallProvider$1", "android.view.View", "view", "", "void"), 103);
        }

        AnonymousClass1(com.ximalaya.ting.android.host.model.ad.o oVar, a aVar) {
            this.dqu = oVar;
            this.dqE = aVar;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            anonymousClass1.dqu.setFeedAd(null);
            anonymousClass1.dqE.byW.setVisibility(8);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new q(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    static final View a(p pVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_recommend_ad_self_rend_small_item;
        return (View) com.ximalaya.a.c.Hm().a(new r(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: eb, reason: merged with bridge method [inline-methods] */
    public a buildHolder(View view) {
        return new a(this, view, null);
    }

    public class a extends HolderAdapter.a {
        ImageView bFs;
        View byW;
        TextView bzv;
        TextView dha;
        ImageView dqv;
        View dqx;

        /* synthetic */ a(p pVar, View view, AnonymousClass1 anonymousClass1) {
            this(view);
        }

        private a(View view) {
            this.byW = view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_lay);
            this.dqv = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_track_dislike);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_track_cover);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title);
            this.dha = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_subtitle);
            this.dqx = view.findViewById(com.ximalaya.ting.android.a.a.f.main_v_divider);
        }
    }
}
