package com.ximalaya.ting.lite.main.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.model.album.RecommendDiscoveryM;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HomeCalabashtemGridAdapter extends BaseAdapter {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private List<com.ximalaya.ting.lite.main.home.viewmodel.a> dpZ;
    private b dqa;
    private Context mContext;

    public interface b {
        void a(View view, com.ximalaya.ting.lite.main.home.viewmodel.a aVar, int i);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeCalabashtemGridAdapter.java", HomeCalabashtemGridAdapter.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 68);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public HomeCalabashtemGridAdapter(Context context, List<com.ximalaya.ting.lite.main.home.viewmodel.a> list) {
        this.mContext = context;
        this.dpZ = list;
        if (this.dpZ == null) {
            this.dpZ = new ArrayList();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<com.ximalaya.ting.lite.main.home.viewmodel.a> list = this.dpZ;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (this.dpZ == null || getCount() <= 0 || i >= this.dpZ.size()) {
            return null;
        }
        return this.dpZ.get(i);
    }

    public void H(List<com.ximalaya.ting.lite.main.home.viewmodel.a> list) {
        this.dpZ = list;
    }

    static final View a(HomeCalabashtemGridAdapter homeCalabashtemGridAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        com.ximalaya.ting.lite.main.home.viewmodel.a aVar2;
        RecommendDiscoveryM recommendDiscoveryM;
        if (view == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
            int i2 = com.ximalaya.ting.android.a.a.h.main_item_home_calabash_line_grid_item;
            view = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            aVar = new a(view);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        Object item = getItem(i);
        if (!(item instanceof com.ximalaya.ting.lite.main.home.viewmodel.a) || (recommendDiscoveryM = (aVar2 = (com.ximalaya.ting.lite.main.home.viewmodel.a) item).recommendDiscoveryM) == null) {
            return view;
        }
        aVar.cvy.setText(recommendDiscoveryM.getTitle());
        view.setOnClickListener(new AnonymousClass1(aVar2, i));
        if (aVar2.viewType == com.ximalaya.ting.lite.main.home.viewmodel.a.ITEM_ALL) {
            aVar.dqd.setImageResource(com.ximalaya.ting.android.a.a.e.main_icon_home_tanghulu_typeall);
        } else {
            com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(aVar.dqd, recommendDiscoveryM.getCoverPath(), -1, com.ximalaya.ting.android.a.a.e.main_icon_home_tanghulu_error_def);
        }
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.HomeCalabashtemGridAdapter$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.lite.main.home.viewmodel.a dqb;
        final /* synthetic */ int sp;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeCalabashtemGridAdapter.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeCalabashtemGridAdapter$1", "android.view.View", "v", "", "void"), 89);
        }

        AnonymousClass1(com.ximalaya.ting.lite.main.home.viewmodel.a aVar, int i) {
            this.dqb = aVar;
            this.sp = i;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (HomeCalabashtemGridAdapter.this.dqa != null) {
                HomeCalabashtemGridAdapter.this.dqa.a(view, anonymousClass1.dqb, anonymousClass1.sp);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public class a {
        private TextView cvy;
        private ImageView dqd;

        public a(View view) {
            this.cvy = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title);
            this.dqd = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_icon);
        }
    }

    public void a(b bVar) {
        this.dqa = bVar;
    }
}
