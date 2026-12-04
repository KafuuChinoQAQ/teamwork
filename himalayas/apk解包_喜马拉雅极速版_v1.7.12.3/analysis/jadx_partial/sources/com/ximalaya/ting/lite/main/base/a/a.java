package com.ximalaya.ting.lite.main.base.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> extends com.ximalaya.ting.android.xmtrace.widget.a<c> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private Context cpO;
    private List<T> dkG;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SuperRecyclerAdapter.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 37);
    }

    public abstract void a(c cVar, T t, int i, int i2);

    public abstract int e(T t, int i);

    public a(Context context, List<T> list) {
        this.cpO = context;
        this.dkG = list;
    }

    static final View a(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar2) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.cpO);
        return c.g(this.cpO, (View) com.ximalaya.a.c.Hm().a(new b(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
    }

    @Override // android.support.v7.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i) {
        a(cVar, nD(i), getItemViewType(i), i);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public int getItemCount() {
        return this.dkG.size();
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public int getItemViewType(int i) {
        return e(nD(i), i);
    }

    public List<T> avX() {
        return this.dkG;
    }

    public T nD(int i) {
        return avX().get(i);
    }

    @Override // com.ximalaya.ting.android.xmtrace.widget.b
    public Object getItem(int i) {
        List<T> list = this.dkG;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.dkG.get(i);
    }
}
