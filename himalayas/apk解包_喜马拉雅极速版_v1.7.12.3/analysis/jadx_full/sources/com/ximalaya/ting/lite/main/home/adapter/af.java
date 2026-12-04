package com.ximalaya.ting.lite.main.home.adapter;

import android.app.Activity;
import android.graphics.Color;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.adapter.album.BaseAlbumAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.base.album.AlbumAdapter;
import com.ximalaya.ting.lite.main.model.album.RecommendAlbumItem;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class af implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<a, com.ximalaya.ting.lite.main.model.album.i> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    protected BaseFragment2 bLs;
    private com.ximalaya.ting.lite.main.album.a.b dqZ;
    private f drw;
    private Activity mActivity;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFeedAlbumAdapterProvider.java", af.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), TbsListener.ErrorCode.INCR_UPDATE_ERROR);
    }

    public af(BaseFragment2 baseFragment2, f fVar, com.ximalaya.ting.lite.main.album.a.b bVar) {
        this.bLs = baseFragment2;
        this.mActivity = baseFragment2.eY();
        this.drw = fVar;
        this.dqZ = bVar;
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<com.ximalaya.ting.lite.main.model.album.i> cVar, View view, int i) {
        if (cVar == null || cVar.object == null) {
            return;
        }
        com.ximalaya.ting.lite.main.model.album.i object = cVar.getObject();
        Object item = cVar.object.getItem();
        if (item instanceof RecommendAlbumItem) {
            RecommendAlbumItem recommendAlbumItem = (RecommendAlbumItem) item;
            AutoTraceHelper.a(aVar.bFq, "default", recommendAlbumItem);
            if (aVar.bFq != null) {
                if (!TextUtils.isEmpty(recommendAlbumItem.getAlbumTitle())) {
                    aVar.bFq.setContentDescription(recommendAlbumItem.getAlbumTitle());
                } else {
                    aVar.bFq.setContentDescription("");
                }
            }
            com.ximalaya.ting.android.framework.c.h.bZ(this.mActivity).a(aVar.bFs, recommendAlbumItem.getLargeCover(), com.ximalaya.ting.android.host.a.d.host_default_album_145, com.ximalaya.ting.android.host.a.d.host_default_album_145);
            if (com.ximalaya.ting.android.host.util.a.e(recommendAlbumItem) != -1) {
                aVar.ddf.setImageResource(com.ximalaya.ting.android.host.util.a.e(recommendAlbumItem));
                aVar.ddf.setVisibility(0);
            } else {
                aVar.ddf.setVisibility(4);
            }
            aVar.bzv.setText(AlbumAdapter.a(recommendAlbumItem, this.mActivity, (int) aVar.bzv.getTextSize()));
            String intro = recommendAlbumItem.getIntro();
            if (!TextUtils.isEmpty(intro)) {
                aVar.bFu.setText(Html.fromHtml(intro));
            } else {
                aVar.bFu.setText("");
            }
            if (!TextUtils.isEmpty(recommendAlbumItem.getCategoryTag())) {
                AlbumAdapter.a(recommendAlbumItem.getCategoryTag(), aVar.bFv, this.mActivity);
            }
            BaseAlbumAdapter.a(this.mActivity, aVar.bFv, com.ximalaya.ting.android.a.a.e.main_ic_play_count, com.ximalaya.ting.android.framework.g.x.aw(recommendAlbumItem.getPlayCount()) + "播放", Color.parseColor("#999999"), false, false);
            BaseAlbumAdapter.a(this.mActivity, aVar.bFv, com.ximalaya.ting.android.a.a.e.main_ic_track_count, com.ximalaya.ting.android.framework.g.x.aw(recommendAlbumItem.getIncludeTrackCount()) + " 集", Color.parseColor("#999999"));
            view.setOnClickListener(new AnonymousClass1(recommendAlbumItem, object, cVar));
            aVar.drF.setOnClickListener(new AnonymousClass2(recommendAlbumItem, i, object, cVar));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.af$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ RecommendAlbumItem drx;
        final /* synthetic */ com.ximalaya.ting.lite.main.model.album.i dry;
        final /* synthetic */ com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c drz;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFeedAlbumAdapterProvider.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendFeedAlbumAdapterProvider$1", "android.view.View", "v", "", "void"), 118);
        }

        AnonymousClass1(RecommendAlbumItem recommendAlbumItem, com.ximalaya.ting.lite.main.model.album.i iVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
            this.drx = recommendAlbumItem;
            this.dry = iVar;
            this.drz = cVar;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            RecommendAlbumItem recommendAlbumItem = anonymousClass1.drx;
            com.ximalaya.ting.android.host.manager.z.a.a(recommendAlbumItem, 2, 0, recommendAlbumItem.getRecommentSrc(), anonymousClass1.drx.getRecTrack(), -1, af.this.mActivity);
            af.this.a(anonymousClass1.drx, com.ximalaya.ting.lite.main.album.a.b.a.CLICK, anonymousClass1.dry, anonymousClass1.drz);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ag(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.af$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ RecommendAlbumItem drx;
        final /* synthetic */ com.ximalaya.ting.lite.main.model.album.i dry;
        final /* synthetic */ com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c drz;
        final /* synthetic */ int sp;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendFeedAlbumAdapterProvider.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendFeedAlbumAdapterProvider$2", "android.view.View", "v", "", "void"), 127);
        }

        AnonymousClass2(RecommendAlbumItem recommendAlbumItem, int i, com.ximalaya.ting.lite.main.model.album.i iVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
            this.drx = recommendAlbumItem;
            this.sp = i;
            this.dry = iVar;
            this.drz = cVar;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            af.this.a(anonymousClass2.drx, view, anonymousClass2.sp, anonymousClass2.dry, anonymousClass2.drz);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ah(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final RecommendAlbumItem recommendAlbumItem, View view, final int i, final com.ximalaya.ting.lite.main.model.album.i iVar, final com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
        if (recommendAlbumItem == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.util.a.l.c(recommendAlbumItem.dislikeReasons)) {
            a(recommendAlbumItem, view, new com.ximalaya.ting.android.opensdk.b.c<JSONObject>() { // from class: com.ximalaya.ting.lite.main.home.adapter.af.3
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public void onSuccess(JSONObject jSONObject) {
                    if (af.this.bLs != null && af.this.bLs.IX()) {
                        com.ximalaya.ting.android.framework.g.g.fA("将减少类似推荐");
                        if (af.this.drw != null) {
                            af.this.drw.removeItem(i);
                        }
                        af.this.a(recommendAlbumItem, com.ximalaya.ting.lite.main.album.a.b.a.UNINTERESTED, iVar, cVar);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i2, String str) {
                    if (af.this.bLs != null && af.this.bLs.IX()) {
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
    public void a(RecommendAlbumItem recommendAlbumItem, com.ximalaya.ting.lite.main.album.a.b.a aVar, com.ximalaya.ting.lite.main.model.album.i iVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
        com.ximalaya.ting.lite.main.album.a.b bVar = this.dqZ;
        if (bVar == null || recommendAlbumItem == null) {
            return;
        }
        bVar.a(com.ximalaya.ting.lite.main.album.a.b.EnumC0301b.ALBUM, recommendAlbumItem.getId(), aVar, recommendAlbumItem.getCategoryId(), iVar, cVar);
    }

    private void a(final RecommendAlbumItem recommendAlbumItem, View view, final com.ximalaya.ting.android.opensdk.b.c<JSONObject> cVar) {
        Activity topActivity;
        if (recommendAlbumItem == null || recommendAlbumItem.dislikeReasons == null || (topActivity = BaseApplication.getTopActivity()) == null) {
            return;
        }
        final com.ximalaya.ting.lite.main.home.view.d dVar = new com.ximalaya.ting.lite.main.home.view.d(topActivity, recommendAlbumItem.dislikeReasons);
        BaseFragment2 baseFragment2 = this.bLs;
        if (baseFragment2 != null) {
            dVar.f(baseFragment2);
        }
        dVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.ximalaya.ting.lite.main.home.adapter.af.4
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                com.ximalaya.ting.lite.main.model.album.e eVarAxH = dVar.axH();
                if (eVarAxH == null) {
                    return;
                }
                HashMap map = new HashMap();
                map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, recommendAlbumItem.getId() + "");
                map.put("level", "album");
                map.put("source", "discoveryFeed");
                map.put("name", eVarAxH.name);
                map.put("value", eVarAxH.value);
                com.ximalaya.ting.lite.main.d.a.B(map, cVar);
            }
        });
        dVar.a(topActivity, view);
    }

    static final View a(af afVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_item_album_home_feed_album;
        return (View) com.ximalaya.a.c.Hm().a(new ai(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: eg, reason: merged with bridge method [inline-methods] */
    public a buildHolder(View view) {
        return new a(view);
    }

    public class a extends BaseAlbumAdapter.a {
        private ImageView ddf;
        private ImageView dgt;
        private ImageView drF;

        public a(View view) {
            super(view);
            this.drF = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_track_dislike);
            this.ddf = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_space_album_tag);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_border);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
            this.bFv = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_album_info);
            this.dgt = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_off_sale);
        }
    }
}
