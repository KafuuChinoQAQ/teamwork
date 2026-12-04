package com.ximalaya.ting.lite.main.home.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class ab implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<a, com.ximalaya.ting.android.host.model.l.b.a> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private f drs;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendExcitationAdapterProvider.java", ab.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 82);
    }

    public ab(BaseFragment2 baseFragment2, f fVar) {
        this.drs = fVar;
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<com.ximalaya.ting.android.host.model.l.b.a> cVar, View view, int i) {
        Map<Integer, com.ximalaya.ting.lite.main.home.manager.b.C0313b> map;
        if (aVar == null || cVar == null || cVar.getObject() == null) {
            return;
        }
        com.ximalaya.ting.android.host.model.l.b.a object = cVar.getObject();
        if (object.isUsed() || object.getShowTime() > System.currentTimeMillis()) {
            aVar.bFq.setVisibility(8);
            return;
        }
        aVar.bFs.setImageResource(com.ximalaya.ting.android.a.a.e.main_red_packet);
        if (object.getRemaining() == 0 || !com.ximalaya.ting.android.host.manager.a.c.SI()) {
            map = com.ximalaya.ting.lite.main.home.manager.b.axv().dtM;
        } else {
            map = com.ximalaya.ting.lite.main.home.manager.b.axv().dtL;
        }
        com.ximalaya.ting.lite.main.home.manager.b.C0313b c0313b = map.get(Integer.valueOf(com.ximalaya.ting.lite.main.home.manager.b.axv().axw()));
        if (c0313b == null) {
            return;
        }
        aVar.bzv.setText(bn(c0313b.getTitle(), object.getAward() + ""));
        aVar.bFu.setText(bn(c0313b.getSubTitle(), object.getRemaining() + ""));
        aVar.drt.setText(bn(c0313b.axy(), object.getReceivedCount() + ""));
        aVar.bFq.setVisibility(0);
        aVar.bFq.setOnClickListener(com.ximalaya.ting.lite.main.home.manager.b.axv().a(object, this.drs));
        AutoTraceHelper.a(aVar.bFq, "default", new AutoTraceHelper.DataWrap(i, object));
    }

    private String bn(String str, String str2) {
        return (str == null || str2 == null) ? str : str.replaceAll("%s", str2);
    }

    static final View a(ab abVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_recommend_excitation_layout;
        return (View) com.ximalaya.a.c.Hm().a(new ac(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: ee, reason: merged with bridge method [inline-methods] */
    public a buildHolder(View view) {
        return new a(view);
    }

    public class a extends HolderAdapter.a {
        public View bFq;
        public View bFr;
        public ImageView bFs;
        public TextView bFu;
        public TextView bzv;
        public TextView drt;

        public a(View view) {
            this.bFq = view.findViewById(com.ximalaya.ting.android.a.a.f.main_rl_item_view);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_border);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
            this.drt = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_count);
        }
    }
}
