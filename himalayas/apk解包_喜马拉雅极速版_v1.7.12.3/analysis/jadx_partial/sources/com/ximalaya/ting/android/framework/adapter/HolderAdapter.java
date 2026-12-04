package com.ximalaya.ting.android.framework.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HolderAdapter<T> extends AbstractAdapter<T> implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

    public static class a {
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HolderAdapter.java", HolderAdapter.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 35);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.framework.adapter.HolderAdapter", "android.view.View", "view", "", "void"), 97);
    }

    public abstract int IC();

    public abstract void a(a aVar, T t, int i);

    public abstract void b(View view, T t, int i, a aVar);

    public abstract a buildHolder(View view);

    public HolderAdapter(Context context, List<T> list) {
        super(context, list);
    }

    static final View a(HolderAdapter holderAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVarBuildHolder;
        if (view == null) {
            LayoutInflater layoutInflater = this.layoutInflater;
            int iIC = IC();
            view = (View) com.ximalaya.a.c.Hm().a(new com.ximalaya.ting.android.framework.adapter.a(new Object[]{this, layoutInflater, org.a.b.a.b.pc(iIC), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(iIC), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            aVarBuildHolder = buildHolder(view);
            view.setTag(aVarBuildHolder);
        } else {
            aVarBuildHolder = (a) view.getTag();
        }
        if (i < getCount()) {
            a(aVarBuildHolder, getItem(i), i);
        } else if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            throw new RuntimeException(getClass().getName() + " error:getView listData:" + this.listData + "position:" + i);
        }
        return view;
    }

    public void updateViewItem(View view, int i) {
        if (this.listData == null) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw new NullPointerException("your listData is Null");
            }
            return;
        }
        if (view == null || i < 0 || i > this.listData.size() - 1) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw new NullPointerException("itemView == null Or position error; position = " + i + " listData size = " + this.listData.size());
            }
            return;
        }
        a((a) view.getTag(), this.listData.get(i), i);
    }

    public void a(View view, T t, int i, a aVar) {
        if (view == null) {
            return;
        }
        view.setOnClickListener(this);
        view.setTag(com.ximalaya.ting.android.framework.c.g.framework_view_holder_position, new Integer(i));
        view.setTag(com.ximalaya.ting.android.framework.c.g.framework_view_holder_data, t);
        view.setTag(com.ximalaya.ting.android.framework.c.g.framework_view_holder, aVar);
        AutoTraceHelper.d(view, t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(HolderAdapter holderAdapter, View view, org.a.a.a aVar) {
        holderAdapter.b(view, view.getTag(com.ximalaya.ting.android.framework.c.g.framework_view_holder_data), ((Integer) view.getTag(com.ximalaya.ting.android.framework.c.g.framework_view_holder_position)).intValue(), (a) view.getTag(com.ximalaya.ting.android.framework.c.g.framework_view_holder));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    protected void eQ(String str) {
        if (this.context != null) {
            com.ximalaya.ting.android.framework.g.a.c.a(this.context, str, 0).show();
        }
    }
}
