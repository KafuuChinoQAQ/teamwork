package com.ximalaya.ting.lite.main.tab;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment;
import com.ximalaya.ting.lite.main.history.HistoryFragment;
import com.ximalaya.ting.lite.main.subscribe.MySubscribeListFragment;
import com.ximalaya.ting.lite.main.view.StickyNavLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CollectedAndDownloadTabFragment extends BaseFragment2 implements View.OnClickListener, IDownloadTaskCallback {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ViewPager Mk;
    private ViewGroup dDA;
    private TextView dDB;
    private ViewGroup dDC;
    private ViewGroup dDD;
    private ImageView dDE;
    private ImageView dDw;
    private StickyNavLayout dDx;
    private ViewGroup dDy;
    private ImageView dDz;
    private com.ximalaya.ting.android.framework.adapter.c dhW;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CollectedAndDownloadTabFragment.java", CollectedAndDownloadTabFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.tab.CollectedAndDownloadTabFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.UNLZMA_FAIURE);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "CollectedAndDownloadTab";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDownloadProgress(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onError(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onUpdateTrack(BaseDownloadTask baseDownloadTask) {
    }

    public CollectedAndDownloadTabFragment() {
        super(false, null);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dDx = (StickyNavLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_stickynav);
        this.dDw = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_btn_search);
        this.dDy = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_woting_history);
        this.dDz = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_btn_history);
        this.dDA = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_woting_download);
        this.dDB = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_woting_download_red_num);
        this.dDC = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_switch_show);
        this.dDD = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_add_subscribe);
        this.dDE = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_switch_show);
        this.Mk = (ViewPager) findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_content);
        aAO();
        avN();
        this.dDw.setOnClickListener(this);
        this.dDy.setOnClickListener(this);
        this.dDA.setOnClickListener(this);
        this.dDC.setOnClickListener(this);
        this.dDD.setOnClickListener(this);
        this.dDz.setOnClickListener(this);
        AutoTraceHelper.a(this.dDw, "default", "");
        AutoTraceHelper.a(this.dDy, "default", "");
        AutoTraceHelper.a(this.dDA, "default", "");
        AutoTraceHelper.a(this.dDC, "default", "");
        AutoTraceHelper.a(this.dDD, "default", "");
        AutoTraceHelper.a(this.dDz, "default", "");
        this.dDx.setOnNavScrollListener(new StickyNavLayout.a() { // from class: com.ximalaya.ting.lite.main.tab.CollectedAndDownloadTabFragment.1
            @Override // com.ximalaya.ting.lite.main.view.StickyNavLayout.a
            public void om(int i) {
            }
        });
        this.dDx.setScrollListener(new StickyNavLayout.b() { // from class: com.ximalaya.ting.lite.main.tab.CollectedAndDownloadTabFragment.2
            @Override // com.ximalaya.ting.lite.main.view.StickyNavLayout.b
            public void cA(int i, int i2) {
            }

            @Override // com.ximalaya.ting.lite.main.view.StickyNavLayout.b
            public void fU(boolean z) {
            }

            @Override // com.ximalaya.ting.lite.main.view.StickyNavLayout.b
            public void cz(int i, int i2) {
                CollectedAndDownloadTabFragment.this.gv(false);
                CollectedAndDownloadTabFragment.this.gw(i == i2);
            }

            @Override // com.ximalaya.ting.lite.main.view.StickyNavLayout.b
            public void z(int i, int i2, int i3) {
                CollectedAndDownloadTabFragment.this.gv(true);
            }
        });
    }

    private void aAO() {
        com.ximalaya.ting.android.framework.adapter.c.a aVar = new com.ximalaya.ting.android.framework.adapter.c.a(MySubscribeListFragment.class, "订阅", new Bundle());
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        this.dhW = new com.ximalaya.ting.android.framework.adapter.c(fa(), arrayList);
        this.Mk.setAdapter(this.dhW);
    }

    private void avN() {
        String str;
        if (this.dDB == null) {
            return;
        }
        int size = p.getDownloadService().getUnfinishedTasks().size();
        if (size > 0) {
            this.dDB.setVisibility(0);
            TextView textView = this.dDB;
            if (size > 99) {
                str = "99+";
            } else {
                str = size + "";
            }
            textView.setText(str);
            return;
        }
        this.dDB.setVisibility(8);
        this.dDB.setText("");
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        avN();
        p.getDownloadService().registerDownloadCallback(this);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        p.getDownloadService().unRegisterDownloadCallback(this);
        super.onPause();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_tab_collected_and_download;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onCancel(BaseDownloadTask baseDownloadTask) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onComplete(BaseDownloadTask baseDownloadTask) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onStartNewTask(BaseDownloadTask baseDownloadTask) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDelete() {
        avN();
    }

    static final void a(CollectedAndDownloadTabFragment collectedAndDownloadTabFragment, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_btn_search) {
            collectedAndDownloadTabFragment.ex(view);
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_layout_woting_history || id == com.ximalaya.ting.android.a.a.f.main_btn_history) {
            collectedAndDownloadTabFragment.ey(view);
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_layout_woting_download) {
            collectedAndDownloadTabFragment.ez(view);
        } else if (id == com.ximalaya.ting.android.a.a.f.main_layout_switch_show) {
            collectedAndDownloadTabFragment.aAP();
        } else if (id == com.ximalaya.ting.android.a.a.f.main_layout_add_subscribe) {
            collectedAndDownloadTabFragment.aAL();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void ex(View view) {
        try {
            BaseFragment baseFragmentUo = i.UN().UY().Uo();
            if (baseFragmentUo != null) {
                F(baseFragmentUo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void ey(View view) {
        F(HistoryFragment.d(true, false, true));
    }

    private void ez(View view) {
        F(new DownloadedAlbumListFragment());
    }

    private void aAP() {
        com.ximalaya.ting.android.framework.adapter.c cVar = this.dhW;
        if (cVar == null) {
            return;
        }
        Fragment fragmentV = cVar.v(MySubscribeListFragment.class);
        if (fragmentV instanceof MySubscribeListFragment) {
            ((MySubscribeListFragment) fragmentV).aAJ();
        }
    }

    public void aAL() {
        if (this.mActivity instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) this.mActivity;
            try {
                i.UU().UF().b(mainActivity, Uri.parse(com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "emptyPlayerV2", "uting://open?msg_type=38&type=cluster&clusterId=278")));
            } catch (Exception e) {
                mainActivity.c(com.ximalaya.ting.android.host.manager.x.a.cjj, (Bundle) null);
                e.printStackTrace();
            }
        }
    }

    public void ol(int i) {
        this.dDE.setImageResource(i);
    }

    public void gu(boolean z) {
        this.dDC.setVisibility(z ? 0 : 4);
    }

    public void gv(boolean z) {
        int visibility = this.dDD.getVisibility();
        if (!z) {
            if (visibility != 4) {
                this.dDD.setVisibility(4);
            }
        } else if (visibility != 0) {
            Fragment fragmentV = this.dhW.v(MySubscribeListFragment.class);
            if ((fragmentV instanceof MySubscribeListFragment) && !((MySubscribeListFragment) fragmentV).aAI()) {
                this.dDD.setVisibility(0);
            }
        }
    }

    public void gw(boolean z) {
        int visibility = this.dDz.getVisibility();
        if (!z) {
            if (visibility != 4) {
                this.dDz.setVisibility(4);
            }
        } else if (visibility != 0) {
            Fragment fragmentV = this.dhW.v(MySubscribeListFragment.class);
            if ((fragmentV instanceof MySubscribeListFragment) && !((MySubscribeListFragment) fragmentV).aAI()) {
                this.dDz.setVisibility(0);
            }
        }
    }

    public void aAQ() {
        StickyNavLayout stickyNavLayout = this.dDx;
        if (stickyNavLayout == null) {
            return;
        }
        stickyNavLayout.scrollTo(0, 0);
        this.dDx.resetState();
    }
}
