package android.support.v7.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class h implements r, AdapterView.OnItemClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    LayoutInflater RR;
    int aaK;
    ExpandedMenuView abD;
    int abE;
    int abF;
    a abG;
    j kB;
    private int kF;
    private r.a kZ;
    Context mContext;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ListMenuPresenter.java", h.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "android.support.v7.view.menu.ListMenuPresenter", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2);
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(j jVar, l lVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean b(j jVar, l lVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean bY() {
        return false;
    }

    public h(Context context, int i) {
        this(i, 0);
        this.mContext = context;
        this.RR = LayoutInflater.from(this.mContext);
    }

    public h(int i, int i2) {
        this.aaK = i;
        this.abF = i2;
    }

    @Override // android.support.v7.view.menu.r
    public void a(Context context, j jVar) {
        int i = this.abF;
        if (i != 0) {
            this.mContext = new ContextThemeWrapper(context, i);
            this.RR = LayoutInflater.from(this.mContext);
        } else if (this.mContext != null) {
            this.mContext = context;
            if (this.RR == null) {
                this.RR = LayoutInflater.from(this.mContext);
            }
        }
        this.kB = jVar;
        a aVar = this.abG;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public s d(ViewGroup viewGroup) {
        if (this.abD == null) {
            this.abD = (ExpandedMenuView) this.RR.inflate(android.support.v7.a.a.g.abc_expanded_menu_layout, viewGroup, false);
            if (this.abG == null) {
                this.abG = new a();
            }
            this.abD.setAdapter((ListAdapter) this.abG);
            this.abD.setOnItemClickListener(this);
        }
        return this.abD;
    }

    public ListAdapter getAdapter() {
        if (this.abG == null) {
            this.abG = new a();
        }
        return this.abG;
    }

    @Override // android.support.v7.view.menu.r
    public void o(boolean z) {
        a aVar = this.abG;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.view.menu.r
    public void a(r.a aVar) {
        this.kZ = aVar;
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(x xVar) {
        if (!xVar.hasVisibleItems()) {
            return false;
        }
        new k(xVar).e(null);
        r.a aVar = this.kZ;
        if (aVar == null) {
            return true;
        }
        aVar.d(xVar);
        return true;
    }

    @Override // android.support.v7.view.menu.r
    public void a(j jVar, boolean z) {
        r.a aVar = this.kZ;
        if (aVar != null) {
            aVar.a(jVar, z);
        }
    }

    static final void a(h hVar, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        hVar.kB.a(hVar.abG.getItem(i), hVar, 0);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new i(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void saveHierarchyState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.abD;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    public void restoreHierarchyState(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.abD.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // android.support.v7.view.menu.r
    public int getId() {
        return this.kF;
    }

    @Override // android.support.v7.view.menu.r
    public Parcelable onSaveInstanceState() {
        if (this.abD == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        saveHierarchyState(bundle);
        return bundle;
    }

    @Override // android.support.v7.view.menu.r
    public void onRestoreInstanceState(Parcelable parcelable) {
        restoreHierarchyState((Bundle) parcelable);
    }

    private class a extends BaseAdapter {
        private int abH = -1;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public a() {
            ll();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = h.this.kB.lw().size() - h.this.abE;
            return this.abH < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: dg, reason: merged with bridge method [inline-methods] */
        public l getItem(int i) {
            ArrayList<l> arrayListLw = h.this.kB.lw();
            int i2 = i + h.this.abE;
            int i3 = this.abH;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return arrayListLw.get(i2);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = h.this.RR.inflate(h.this.aaK, viewGroup, false);
            }
            ((s.a) view).a(getItem(i), 0);
            return view;
        }

        void ll() {
            l lVarLC = h.this.kB.lC();
            if (lVarLC != null) {
                ArrayList<l> arrayListLw = h.this.kB.lw();
                int size = arrayListLw.size();
                for (int i = 0; i < size; i++) {
                    if (arrayListLw.get(i) == lVarLC) {
                        this.abH = i;
                        return;
                    }
                }
            }
            this.abH = -1;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            ll();
            super.notifyDataSetChanged();
        }
    }
}
