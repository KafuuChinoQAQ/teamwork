package com.ximalaya.ting.lite.main.home.adapter;

import android.app.Activity;
import android.support.v7.widget.LinearLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.view.RecyclerViewCanDisallowIntercept;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ba implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    BaseFragment2 bLs;
    Activity mActivity;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendRealTimeRecommendStrongModuleAdapterProvider.java", ba.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 65);
    }

    public ba(BaseFragment2 baseFragment2) {
        this.bLs = baseFragment2;
        BaseFragment2 baseFragment3 = this.bLs;
        if (baseFragment3 != null) {
            this.mActivity = baseFragment3.eY();
        }
        if (this.mActivity == null) {
            this.mActivity = BaseApplication.getOptActivity();
        }
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public void bindViewDatas(HolderAdapter.a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar, View view, int i) {
        if (!(aVar instanceof a) || cVar == null || cVar.getObject() == null) {
            return;
        }
        a aVar2 = (a) aVar;
        if (cVar.getObject() instanceof com.ximalaya.ting.lite.main.model.album.i) {
            com.ximalaya.ting.lite.main.model.album.i iVar = (com.ximalaya.ting.lite.main.model.album.i) cVar.getObject();
            List<com.ximalaya.ting.lite.main.model.album.i> list = (List) iVar.getItem();
            if (list == null || !com.ximalaya.ting.lite.main.model.album.i.RECOMMEND_TYPE_LOCAL_REAL_TIME_RECOMMEND.equals(iVar.getItemType())) {
                return;
            }
            aVar2.dse.setData(list);
            aVar2.dse.notifyDataSetChanged();
        }
    }

    static final View a(ba baVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_item_recommend_real_time_recommend_strong_module;
        return (View) com.ximalaya.a.c.Hm().a(new bb(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public HolderAdapter.a buildHolder(View view) {
        a aVar = new a(view);
        a(aVar);
        return aVar;
    }

    private void a(a aVar) {
        aVar.dsd.setLayoutManager(new LinearLayoutManager(this.mActivity, 0, false));
        aVar.dse = new aw(this.bLs);
        aVar.dsd.setAdapter(aVar.dse);
        aVar.dsd.a(new com.ximalaya.ting.lite.main.view.b(com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 10.0f), com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 14.0f)));
        if (this.bLs != null) {
            aVar.dsd.setDisallowInterceptTouchEventView((ViewGroup) this.bLs.getView());
        }
    }

    private static class a extends HolderAdapter.a {
        private RecyclerViewCanDisallowIntercept dsd;
        private aw dse;

        a(View view) {
            this.dsd = (RecyclerViewCanDisallowIntercept) view.findViewById(com.ximalaya.ting.android.a.a.f.main_rv_items);
        }
    }
}
