package com.ximalaya.ting.lite.main.home.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class u implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<b, List<AlbumM>> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private Context context;
    private com.ximalaya.ting.lite.main.album.a.b dqZ;
    private BaseFragment2 drb;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAlbumHorizontalProvider.java", u.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 111);
    }

    public u(BaseFragment2 baseFragment2, com.ximalaya.ting.lite.main.album.a.b bVar) {
        this.drb = baseFragment2;
        this.context = baseFragment2.eY();
        this.dqZ = bVar;
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(b bVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<List<AlbumM>> cVar, View view, int i) {
        if (bVar == null || cVar == null || com.ximalaya.ting.android.host.util.a.l.c(cVar.getObject()) || !(cVar.getTag() instanceof com.ximalaya.ting.lite.main.model.album.g)) {
            return;
        }
        com.ximalaya.ting.lite.main.model.album.g gVar = (com.ximalaya.ting.lite.main.model.album.g) cVar.getTag();
        List<AlbumM> object = cVar.getObject();
        for (int i2 = 0; i2 < object.size(); i2++) {
            AlbumM albumM = object.get(i2);
            c cVar2 = bVar.drf.get(i2);
            cVar2.dri.setText(Html.fromHtml(albumM.getAlbumTitle(), et(this.context), null));
            com.ximalaya.ting.android.framework.c.h.bZ(this.context).a(cVar2.drg, albumM.getLargeCover(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
            cVar2.drg.setTag(com.ximalaya.ting.android.a.a.f.main_cate_recommend_row_album_item, albumM);
            cVar2.drg.setOnClickListener(new a(gVar.getTitle(), i2));
            AutoTraceHelper.a(cVar2.drg, gVar.getModuleType() + "", gVar, albumM);
            cVar2.ddi.setVisibility(0);
            cVar2.ddi.setText(com.ximalaya.ting.android.framework.g.x.aw(albumM.getPlayCount()));
            cVar2.drj.setVisibility(gVar.isMusicSongList() ? 0 : 4);
            cVar2.drj.setOnClickListener(new AnonymousClass1(albumM, gVar));
            if (com.ximalaya.ting.android.host.util.a.e(albumM) != -1) {
                cVar2.drh.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
                cVar2.drh.setVisibility(0);
            } else {
                cVar2.drh.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.u$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ AlbumM drc;
        final /* synthetic */ com.ximalaya.ting.lite.main.model.album.g drd;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAlbumHorizontalProvider.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAlbumHorizontalProvider$1", "android.view.View", "v", "", "void"), 96);
        }

        AnonymousClass1(AlbumM albumM, com.ximalaya.ting.lite.main.model.album.g gVar) {
            this.drc = albumM;
            this.drd = gVar;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            u.this.a(anonymousClass1.drc, view, anonymousClass1.drd);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new v(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    static final View a(u uVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_home_item_cate_recommend_row_item;
        return (View) com.ximalaya.a.c.Hm().a(new w(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: ec, reason: merged with bridge method [inline-methods] */
    public b buildHolder(View view) {
        int iD = com.ximalaya.ting.android.framework.g.b.d(view.getContext(), 16.0f);
        view.setPadding(iD, com.ximalaya.ting.android.framework.g.b.d(view.getContext(), 12.0f), iD, 0);
        return new b(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AlbumM albumM, final View view, com.ximalaya.ting.lite.main.model.album.g gVar) {
        if (albumM != null) {
            HashMap map = new HashMap();
            map.put("page", "1");
            map.put("pre_page", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            map.put("url_from", "tracklist");
            map.put("pageSize", "20");
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, albumM.getId() + "");
            map.put("isAsc", String.valueOf(true));
            map.put("device", "android");
            CommonRequestM.getAlbumInfo(map, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.lite.main.home.adapter.u.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void onSuccess(AlbumM albumM2) {
                    if (albumM2 == null || albumM2.getCommonTrackList() == null) {
                        return;
                    }
                    com.ximalaya.ting.android.host.util.c.d.b((Context) u.this.drb.eY(), (com.ximalaya.ting.android.opensdk.model.track.a) albumM2.getCommonTrackList(), 0, true, view);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    if (u.this.drb.IX()) {
                        com.ximalaya.ting.android.framework.g.g.fz(str);
                    }
                }
            });
        }
    }

    public static Html.ImageGetter et(final Context context) {
        return new Html.ImageGetter() { // from class: com.ximalaya.ting.lite.main.home.adapter.u.3
            @Override // android.text.Html.ImageGetter
            public Drawable getDrawable(String str) {
                Drawable drawableK = android.support.v4.content.a.k(context, Integer.parseInt(str));
                drawableK.setBounds(0, 0, drawableK.getIntrinsicWidth(), drawableK.getIntrinsicHeight());
                return drawableK;
            }
        };
    }

    class a implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private String mModuleTitle;
        private int mPosition;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAlbumHorizontalProvider.java", a.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAlbumHorizontalProvider$AlbumItemClickListener", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4);
        }

        a(String str, int i) {
            this.mModuleTitle = str;
            this.mPosition = i;
        }

        static final void a(a aVar, View view, org.a.a.a aVar2) {
            AlbumM albumM = (AlbumM) view.getTag(com.ximalaya.ting.android.a.a.f.main_cate_recommend_row_album_item);
            if (!TextUtils.isEmpty(albumM.getContentType())) {
                u.this.drb.a(NativeHybridFragment.f(com.ximalaya.ting.android.host.util.b.e.aad().jT(albumM.getSpecialId() + ""), true), u.this.drb.IU());
                return;
            }
            com.ximalaya.ting.android.host.manager.z.a.a(albumM, 2, 0, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, u.this.drb.eY());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new x(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public static class b extends HolderAdapter.a {
        List<c> drf = new ArrayList(3);

        public b(View view) {
            this.drf.add(new c(view.findViewById(com.ximalaya.ting.android.a.a.f.main_sect_1)));
            this.drf.add(new c(view.findViewById(com.ximalaya.ting.android.a.a.f.main_sect_2)));
            this.drf.add(new c(view.findViewById(com.ximalaya.ting.android.a.a.f.main_sect_3)));
        }
    }

    public static class c {
        TextView ddi;
        ImageView drg;
        ImageView drh;
        TextView dri;
        ImageView drj;

        public c(View view) {
            this.drg = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tiv_cover);
            this.drh = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_complete);
            this.dri = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_name);
            this.drj = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_play_btn);
            this.ddi = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_play_count);
        }
    }
}
