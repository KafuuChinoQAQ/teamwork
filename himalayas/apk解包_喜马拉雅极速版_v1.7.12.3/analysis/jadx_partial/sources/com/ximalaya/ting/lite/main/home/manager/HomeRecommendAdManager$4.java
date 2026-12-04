package com.ximalaya.ting.lite.main.home.manager;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.framework.adapter.AbstractAdapter;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.home.adapter.j;
import com.ximalaya.ting.lite.main.home.adapter.p;
import java.util.List;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes2.dex */
class HomeRecommendAdManager$4<T> extends AbstractAdapter<T> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    p dup;
    j duq;
    final /* synthetic */ HolderAdapter dur;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAdManager.java", HomeRecommendAdManager$4.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 440);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeRecommendAdManager$4(Context context, List list, HolderAdapter holderAdapter) {
        super(context, list);
        this.dur = holderAdapter;
        this.dup = new p(this.context, "sub_feed_skip");
        this.duq = new j(this.context, "sub_feed_skip");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        Object item = getItem(i);
        if (!(item instanceof AlbumM)) {
            return 0;
        }
        AlbumM albumM = (AlbumM) item;
        if (albumM.getRecommendAd() == null) {
            return 0;
        }
        if (TextUtils.equals(albumM.getRecommendAd().getItemType(), d.axz())) {
            return 1;
        }
        return TextUtils.equals(albumM.getRecommendAd().getItemType(), d.axA()) ? 2 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        HolderAdapter.a aVarBuildHolder;
        if (getItemViewType(i) == 1) {
            return b(i, view, viewGroup);
        }
        if (getItemViewType(i) == 2) {
            return a(this.context, i, view, viewGroup);
        }
        if (view == null) {
            LayoutInflater layoutInflater = this.layoutInflater;
            int iIC = this.dur.IC();
            view = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflater, org.a.b.a.b.pc(iIC), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(iIC), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            aVarBuildHolder = this.dur.buildHolder(view);
            view.setTag(aVarBuildHolder);
        } else {
            aVarBuildHolder = (HolderAdapter.a) view.getTag();
        }
        if (i < getCount()) {
            this.dur.a(aVarBuildHolder, getItem(i), i);
        } else if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            throw new RuntimeException(getClass().getName() + " error:getView listData:" + this.listData + "position:" + i);
        }
        return view;
    }

    static final View a(HomeRecommendAdManager$4 homeRecommendAdManager$4, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private View a(Context context, int i, View view, ViewGroup viewGroup) {
        j.a aVarBuildHolder;
        if (view == null) {
            view = this.duq.getView(this.layoutInflater, i, viewGroup);
            aVarBuildHolder = this.duq.buildHolder(view);
            view.setTag(aVarBuildHolder);
        } else {
            aVarBuildHolder = (j.a) view.getTag();
        }
        Object item = getItem(i);
        if (item instanceof AlbumM) {
            this.duq.bindViewDatas(aVarBuildHolder, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<>(item, 0), view, i);
        }
        return view;
    }

    private View b(int i, View view, ViewGroup viewGroup) {
        p.a aVarBuildHolder;
        if (view == null) {
            view = this.dup.getView(this.layoutInflater, i, viewGroup);
            aVarBuildHolder = this.dup.buildHolder(view);
            view.setTag(aVarBuildHolder);
        } else {
            aVarBuildHolder = (p.a) view.getTag();
        }
        Object item = getItem(i);
        if (item instanceof AlbumM) {
            this.dup.bindViewDatas(aVarBuildHolder, new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<>(((AlbumM) item).getRecommendAd(), 0), view, i);
        }
        return view;
    }
}
