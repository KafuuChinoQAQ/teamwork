package android.support.v7.view.menu;

import android.R;
import android.content.Context;
import android.support.v7.widget.be;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements j.b, s, AdapterView.OnItemClickListener {
    private static final int[] abs;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private int abt;
    private j kB;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ExpandedMenuView.java", ExpandedMenuView.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "android.support.v7.view.menu.ExpandedMenuView", "android.widget.AdapterView:android.view.View:int:long", "parent:v:position:id", "", "void"), 91);
    }

    static {
        ajc$preClinit();
        abs = new int[]{R.attr.background, R.attr.divider};
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        be beVarA = be.a(context, attributeSet, abs, i, 0);
        if (beVarA.hasValue(0)) {
            setBackgroundDrawable(beVarA.getDrawable(0));
        }
        if (beVarA.hasValue(1)) {
            setDivider(beVarA.getDrawable(1));
        }
        beVarA.recycle();
    }

    @Override // android.support.v7.view.menu.s
    public void a(j jVar) {
        this.kB = jVar;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.support.v7.view.menu.j.b
    public boolean b(l lVar) {
        return this.kB.a(lVar, 0);
    }

    static final void a(ExpandedMenuView expandedMenuView, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        expandedMenuView.b((l) expandedMenuView.getAdapter().getItem(i));
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new g(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    public int getWindowAnimations() {
        return this.abt;
    }
}
