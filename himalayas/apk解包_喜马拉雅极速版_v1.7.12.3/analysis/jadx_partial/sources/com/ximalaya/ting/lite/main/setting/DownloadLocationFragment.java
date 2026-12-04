package com.ximalaya.ting.lite.main.setting;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadLocationFragment extends BaseFragment2 {
    private RefreshLoadMoreListView bGW;
    private LocationAdapter dBz;
    private final List<com.ximalaya.ting.lite.main.model.a> dpZ;

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "下载位置";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    public DownloadLocationFragment() {
        super(true, null);
        this.dpZ = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle(com.ximalaya.ting.android.a.a.i.main_down_path);
        this.dBz = new LocationAdapter(this.mContext, this.dpZ);
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        ((ListView) this.bGW.getRefreshableView()).setDividerHeight(com.ximalaya.ting.android.framework.g.b.d(this.mContext, 5.0f));
        this.bGW.setMode(PullToRefreshBase.Mode.DISABLED);
        this.bGW.setAdapter(this.dBz);
        this.bGW.setOnItemClickListener(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.DownloadLocationFragment$1, reason: invalid class name */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DownloadLocationFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.setting.DownloadLocationFragment$1", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 65);
        }

        AnonymousClass1() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(AnonymousClass1 anonymousClass1, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            int headerViewsCount = i - ((ListView) DownloadLocationFragment.this.bGW.getRefreshableView()).getHeaderViewsCount();
            if (headerViewsCount < DownloadLocationFragment.this.dpZ.size()) {
                DownloadLocationFragment.this.dBz.og(headerViewsCount);
                p.ZA().fk(((com.ximalaya.ting.lite.main.model.a) DownloadLocationFragment.this.dpZ.get(headerViewsCount)).getText());
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new f(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    @SuppressLint({"NewApi"})
    public void loadData() {
        this.dpZ.clear();
        ArrayList<String> arrayListJK = p.ZA().JK();
        for (int i = 0; i < arrayListJK.size(); i++) {
            if (!TextUtils.isEmpty(arrayListJK.get(i))) {
                com.ximalaya.ting.lite.main.model.a aVar = new com.ximalaya.ting.lite.main.model.a();
                aVar.setName("存储位置" + (i + 1));
                aVar.setText(arrayListJK.get(i));
                aVar.setBoolValue(aVar.getName().equals(l.ZZ()));
                File file = new File(arrayListJK.get(i));
                aVar.setSpaceOccupySize(file.exists() ? com.ximalaya.ting.android.host.util.a.d.jF(arrayListJK.get(i)) : 0.0f);
                aVar.setSpaceTotalSize(file.exists() ? com.ximalaya.ting.android.host.util.a.d.jG(arrayListJK.get(i)) : 0.0f);
                this.dpZ.add(aVar);
            }
        }
        this.dBz.notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_download_location;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        if (this.bGu != null) {
            h(new Object[0]);
        }
        return super.jE();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38358;
        super.IJ();
    }

    private class LocationAdapter extends HolderAdapter<com.ximalaya.ting.lite.main.model.a> {
        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(View view, com.ximalaya.ting.lite.main.model.a aVar, int i, HolderAdapter.a aVar2) {
        }

        public LocationAdapter(Context context, List<com.ximalaya.ting.lite.main.model.a> list) {
            super(context, list);
        }

        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public int IC() {
            return com.ximalaya.ting.android.a.a.h.main_item_location_select;
        }

        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public HolderAdapter.a buildHolder(View view) {
            a aVar = new a(this, null);
            aVar.dBC = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_selected_flag);
            aVar.dvf = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_location_name);
            aVar.dBB = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_location_path);
            aVar.dgA = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_location_size);
            return aVar;
        }

        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public void a(HolderAdapter.a aVar, com.ximalaya.ting.lite.main.model.a aVar2, int i) {
            a aVar3 = (a) aVar;
            aVar3.dvf.setText(aVar2.getName());
            aVar3.dBB.setText(aVar2.getText());
            aVar3.dgA.setText("可用" + x.j(aVar2.getSpaceOccupySize()) + ", 共" + x.j(aVar2.getSpaceTotalSize()));
            aVar3.dBC.setVisibility(aVar2.isBoolValue() ? 0 : 8);
        }

        public void og(int i) {
            if (i >= this.listData.size()) {
                return;
            }
            Iterator it = this.listData.iterator();
            while (it.hasNext()) {
                ((com.ximalaya.ting.lite.main.model.a) it.next()).setBoolValue(false);
            }
            ((com.ximalaya.ting.lite.main.model.a) this.listData.get(i)).setBoolValue(true);
            notifyDataSetChanged();
        }

        private class a extends HolderAdapter.a {
            TextView dBB;
            ImageView dBC;
            TextView dgA;
            TextView dvf;

            private a() {
            }

            /* synthetic */ a(LocationAdapter locationAdapter, AnonymousClass1 anonymousClass1) {
                this();
            }
        }
    }
}
