package com.ximalaya.ting.lite.main.home.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class aq implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<a, com.ximalaya.ting.lite.main.model.album.n> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendNormalTitleProvider.java", aq.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 42);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<com.ximalaya.ting.lite.main.model.album.n> cVar, View view, int i) {
        com.ximalaya.ting.lite.main.model.album.n object = cVar.getObject();
        if (object == null || object.getTitleBean() == null) {
            return;
        }
        com.ximalaya.ting.lite.main.model.album.g titleBean = object.getTitleBean();
        aVar.drU.setOnClickListener(object.getMoreClickListener());
        AutoTraceHelper.a(aVar.drU, titleBean.getModuleType() + "", titleBean);
        aVar.drT.setText(titleBean.getTitle());
        aVar.drU.setVisibility(titleBean.isHasMore() ? 0 : 8);
    }

    static final View a(aq aqVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_view_list_header;
        return (View) com.ximalaya.a.c.Hm().a(new ar(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: eh, reason: merged with bridge method [inline-methods] */
    public a buildHolder(View view) {
        return new a(view);
    }

    public static class a extends HolderAdapter.a {
        View drS;
        TextView drT;
        View drU;

        public a(View view) {
            this.drS = view.findViewById(com.ximalaya.ting.android.a.a.f.main_list_header);
            this.drT = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_title_tv);
            this.drU = view.findViewById(com.ximalaya.ting.android.a.a.f.main_btn_more);
        }
    }
}
