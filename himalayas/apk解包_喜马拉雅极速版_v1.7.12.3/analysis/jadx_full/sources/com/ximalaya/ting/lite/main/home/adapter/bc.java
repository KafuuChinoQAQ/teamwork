package com.ximalaya.ting.lite.main.home.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class bc implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<b, com.ximalaya.ting.lite.main.model.album.c> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private BaseFragment2 bLs;
    private a dsf;

    public interface a {
        void a(List<AlbumM> list, com.ximalaya.ting.lite.main.model.album.c cVar, int i);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendRefreshProvider.java", bc.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 85);
    }

    public bc(BaseFragment2 baseFragment2, a aVar) {
        this.bLs = baseFragment2;
        this.dsf = aVar;
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(b bVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<com.ximalaya.ting.lite.main.model.album.c> cVar, View view, int i) {
        if (view == null || cVar == null || cVar.getObject() == null || !(cVar.getObject() instanceof com.ximalaya.ting.lite.main.model.album.c)) {
            return;
        }
        com.ximalaya.ting.lite.main.model.album.c object = cVar.getObject();
        if (!object.isRefreshing) {
            com.ximalaya.ting.android.host.util.d.a.dl(bVar.dsl);
        } else {
            com.ximalaya.ting.android.host.util.d.a.f(this.bLs.eY(), bVar.dsl);
        }
        bVar.dsk.setOnClickListener(new AnonymousClass1(cVar, bVar, object, i));
        if (object.albumMList != null) {
            AutoTraceHelper.a(bVar.dsk, object.albumMList.getModuleType() + "", object.albumMList);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.bc$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c drz;
        final /* synthetic */ b dsg;
        final /* synthetic */ com.ximalaya.ting.lite.main.model.album.c dsh;
        final /* synthetic */ int sp;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendRefreshProvider.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendRefreshProvider$1", "android.view.View", "v", "", "void"), 57);
        }

        AnonymousClass1(com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar, b bVar, com.ximalaya.ting.lite.main.model.album.c cVar2, int i) {
            this.drz = cVar;
            this.dsg = bVar;
            this.dsh = cVar2;
            this.sp = i;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (anonymousClass1.drz.getObject() == null || ((com.ximalaya.ting.lite.main.model.album.c) anonymousClass1.drz.getObject()).dataPool == null) {
                return;
            }
            com.ximalaya.ting.android.host.util.d.a.f(bc.this.bLs.eY(), anonymousClass1.dsg.dsl);
            anonymousClass1.dsh.isRefreshing = true;
            ((com.ximalaya.ting.lite.main.model.album.c) anonymousClass1.drz.getObject()).dataPool.g(new com.ximalaya.ting.android.opensdk.b.c<List<AlbumM>>() { // from class: com.ximalaya.ting.lite.main.home.adapter.bc.1.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public void onSuccess(List<AlbumM> list) {
                    com.ximalaya.ting.android.host.util.d.a.dl(AnonymousClass1.this.dsg.dsl);
                    AnonymousClass1.this.dsh.isRefreshing = false;
                    bc.this.dsf.a(list, (com.ximalaya.ting.lite.main.model.album.c) AnonymousClass1.this.drz.getObject(), AnonymousClass1.this.sp);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    com.ximalaya.ting.android.host.util.d.a.dl(AnonymousClass1.this.dsg.dsl);
                    AnonymousClass1.this.dsh.isRefreshing = false;
                }
            });
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new bd(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    static final View a(bc bcVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_item_refresh_guessyoulike;
        return (View) com.ximalaya.a.c.Hm().a(new be(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: ek, reason: merged with bridge method [inline-methods] */
    public b buildHolder(View view) {
        return new b(view);
    }

    public static class b extends HolderAdapter.a {
        View cBN;
        final View dsk;
        final ImageView dsl;

        b(View view) {
            this.cBN = view.findViewById(com.ximalaya.ting.android.a.a.f.main_rl_root_container);
            this.dsk = view.findViewById(com.ximalaya.ting.android.a.a.f.main_refresh_lay);
            this.dsl = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv);
        }
    }
}
