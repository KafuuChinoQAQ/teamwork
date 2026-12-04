package com.ximalaya.ting.lite.main.album.fragment;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.downloadservice.base.IDownloadCallback;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.BaseListFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.view.BadgeView;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.album.adapter.AlbumPagerAdapter;
import com.ximalaya.ting.lite.main.album.adapter.BatchActionAdapter;
import com.ximalaya.ting.lite.main.download.DownloadingFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BatchActionFragment extends BaseListFragment2 implements IDownloadCallback {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    private static final org.a.a.a.InterfaceC0333a bsr = null;
    private static int pageSize;
    private boolean bAn;
    private RefreshLoadMoreListView bGW;
    private List<Track> cqG;
    private long ddL;
    private int dgw;
    private PopupWindow djd;
    private View dje;
    private GridView djf;
    private AlbumPagerAdapter djh;
    private AlbumM dka;
    private BatchActionAdapter dkb;
    private TextView dkc;
    private TextView dkd;
    private TextView dke;
    private BadgeView dkf;
    private CheckBox dkg;
    private Button dkh;
    private TextView dki;
    private View dkj;
    private int type;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BatchActionFragment.java", BatchActionFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.fragment.ChooseTrackQualityDialog", "", "", "", "void"), 188);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INCR_UPDATE_FAIL);
        aJs = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL);
        bsq = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 466);
        bsr = bVar.a("method-call", bVar.b("1", "showAsDropDown", "android.widget.PopupWindow", "android.view.View:int:int", "anchor:xoff:yoff", "", "void"), 546);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onDownloadProgress(Track track) {
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onUpdateTrack(Track track) {
    }

    static {
        ajc$preClinit();
        pageSize = 50;
    }

    public BatchActionFragment() {
        super(false, null);
        this.cqG = new ArrayList();
        this.dgw = 1;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38328;
        super.IJ();
        if (this.type == 1) {
            avN();
            com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.type == 1) {
            com.ximalaya.ting.android.host.util.p.getDownloadService().unRegisterDownloadCallback(this);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    private void avK() {
        if (com.ximalaya.ting.android.host.util.p.getDownloadService().isTrackQualitySettingActive()) {
            avL();
            return;
        }
        com.ximalaya.ting.lite.main.play.fragment.a aVarA = com.ximalaya.ting.lite.main.play.fragment.a.a(eY(), new com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a() { // from class: com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment.1
            @Override // com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a
            public void avR() {
                BatchActionFragment.this.avL();
            }
        });
        org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_0, this, aVarA);
        try {
            aVarA.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avL() {
        if (this.dkb != null) {
            com.ximalaya.ting.android.host.util.p.getDownloadService().addTasksByTrackList(this.dkb.avb(), new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void onSuccess(AlbumM albumM) {
                    if (BatchActionFragment.this.IX()) {
                        BatchActionFragment.this.dkb.notifyDataSetChanged();
                    }
                }
            });
            this.dkb.auY();
            avM();
        }
    }

    static final void a(BatchActionFragment batchActionFragment, View view, org.a.a.a aVar) throws Exception {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_download) {
                batchActionFragment.avK();
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_page_selector) {
                batchActionFragment.dU(view);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_space) {
                PopupWindow popupWindow = batchActionFragment.djd;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                    return;
                }
                return;
            }
            com.ximalaya.ting.android.framework.g.g.fz("请先勾选声音");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new u(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(BatchActionFragment batchActionFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            Track track = (Track) batchActionFragment.dkb.getItem(i - ((ListView) batchActionFragment.bGW.getRefreshableView()).getHeaderViewsCount());
            if (track == null || batchActionFragment.type != 1 || com.ximalaya.ting.android.host.util.p.getDownloadService().isAddToDownload(track)) {
                return;
            }
            if (!track.getExtra()) {
                track.setExtra(true);
            } else {
                track.setExtra(!track.getExtra());
            }
            batchActionFragment.dkg.setChecked(batchActionFragment.dkb.ava());
            batchActionFragment.avM();
            batchActionFragment.dkb.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(aJs, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new v(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avM() {
        if (this.dki == null) {
            return;
        }
        BatchActionAdapter batchActionAdapter = this.dkb;
        if (batchActionAdapter != null) {
            Button button = this.dkh;
            if (button != null) {
                button.setEnabled(batchActionAdapter.auZ());
            }
            if (this.dkb.getCount() > 0) {
                long downloadSize = 0;
                int i = 0;
                for (Track track : this.dkb.getListData()) {
                    if (track.getExtra()) {
                        i++;
                        downloadSize += track.getDownloadSize();
                    }
                }
                if (i > 0) {
                    this.dki.setVisibility(0);
                    long jJF = com.ximalaya.ting.android.host.util.a.d.jF(com.ximalaya.ting.android.host.util.p.ZA().JP());
                    if (downloadSize > jJF) {
                        this.dki.setText(com.ximalaya.ting.android.a.a.i.main_no_enough_storage);
                        return;
                    } else {
                        this.dki.setText(b(com.ximalaya.ting.android.a.a.i.main_select_counts_occupy_size, Integer.valueOf(i), com.ximalaya.ting.android.framework.g.x.j(downloadSize), com.ximalaya.ting.android.framework.g.x.j(jJF)));
                        return;
                    }
                }
                this.dkg.setChecked(i > 0);
            }
        }
        this.dki.setVisibility(8);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) throws Exception {
        super.a(fVar);
        com.ximalaya.ting.android.host.util.e.f.a aVar = new com.ximalaya.ting.android.host.util.e.f.a("tagTitleRight", 1, com.ximalaya.ting.android.a.a.i.main_downloading_current, 0, com.ximalaya.ting.android.a.a.c.main_tab_text_color, TextView.class);
        aVar.lb(14);
        fVar.a(aVar, new a());
        fVar.update();
        this.dke = (TextView) fVar.jX("tagTitleRight");
        this.dke.setPadding(0, 0, com.ximalaya.ting.android.framework.g.b.d(eY(), 6.0f), 0);
        this.dkf = new BadgeView(eY());
        this.dkf.setTargetView(this.dke);
        this.dkf.setBadgeMargin(0, 6, 0, 0);
        this.dkf.setTextSize(2, 10.0f);
        this.dkf.setBackground(9, Color.parseColor("#F55233"));
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        avj();
        super.onActivityCreated(bundle);
    }

    private void avj() {
        if (getArguments() != null) {
            this.ddL = getArguments().getLong("album_id");
            this.type = getArguments().getInt("flag");
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("批量下载");
        this.dkj = findViewById(com.ximalaya.ting.android.a.a.f.main_bottom_bar);
        this.dkj.setVisibility(this.type == 1 ? 0 : 8);
        findViewById(com.ximalaya.ting.android.a.a.f.main_buy_bar).setVisibility(8);
        findViewById(com.ximalaya.ting.android.a.a.f.main_sort).setVisibility(8);
        this.dkc = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_sound_count);
        this.dkd = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_page_selector);
        this.dkd.setVisibility(0);
        this.dkd.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_pager_selector), null, com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_arrow_gray_down), null);
        int i = this.type;
        if (i == 1 || i == 3) {
            avO();
        }
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.bGW.setMode(PullToRefreshBase.Mode.DISABLED);
        this.dkb = new BatchActionAdapter(this.mContext, this.cqG, this.type);
        this.bGW.setAdapter(this.dkb);
        this.bGW.setOnItemClickListener(this);
        this.dkd.setOnClickListener(this);
        AutoTraceHelper.d(this.dkd, "");
    }

    private void avN() {
        int size = com.ximalaya.ting.android.host.util.p.getDownloadService().getUnfinishedTasks().size();
        if (size > 0) {
            this.dkf.setVisibility(0);
            this.dkf.setText("" + size);
            return;
        }
        this.dkf.setVisibility(8);
    }

    private void avO() {
        this.dkg = (CheckBox) findViewById(com.ximalaya.ting.android.a.a.f.main_checkall);
        this.dkh = (Button) findViewById(com.ximalaya.ting.android.a.a.f.main_download);
        this.dki = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_bottom_info_bar);
        avN();
        this.dkg.setOnClickListener(new AnonymousClass3());
        AutoTraceHelper.d(this.dkg, "");
        this.dkh.setOnClickListener(this);
        AutoTraceHelper.d(this.dkh, "");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BatchActionFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment$3", "android.view.View", "v", "", "void"), 401);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (BatchActionFragment.this.dkb != null) {
                if (BatchActionFragment.this.dkg.isChecked()) {
                    BatchActionFragment.this.dkb.checkAll();
                } else {
                    BatchActionFragment.this.dkb.auY();
                }
                BatchActionFragment.this.avM();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new s(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (this.bAn) {
            return;
        }
        this.bAn = true;
        a(BaseFragment.a.LOADING);
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment.4
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                if (BatchActionFragment.this.IX()) {
                    if (BatchActionFragment.this.type == 1) {
                        BatchActionFragment.this.avQ();
                    } else {
                        BatchActionFragment.this.a(BaseFragment.a.NOCONTENT);
                    }
                }
            }
        });
    }

    protected void avP() {
        AlbumM albumM = this.dka;
        if (albumM == null) {
            return;
        }
        int i = pageSize;
        int i2 = this.dgw;
        int i3 = i * i2;
        int i4 = (i2 * i) - (i - 1);
        long includeTrackCount = i3;
        if (includeTrackCount >= albumM.getIncludeTrackCount()) {
            includeTrackCount = this.dka.getIncludeTrackCount();
        }
        this.dkd.setText("选集（" + i4 + Constants.WAVE_SEPARATOR + includeTrackCount + "）");
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_batch_action;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    private void dU(View view) throws Exception {
        if (this.djd == null && this.dka != null && this.cqG != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(eY());
            int i = com.ximalaya.ting.android.a.a.h.main_layout_album_pager_selector;
            RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
            this.dje = (View) com.ximalaya.a.c.Hm().a(new w(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), refreshLoadMoreListView, org.a.b.a.b.gJ(false), org.a.b.b.b.a(bsq, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), refreshLoadMoreListView, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            this.djf = (GridView) this.dje.findViewById(com.ximalaya.ting.android.a.a.f.main_album_pager);
            this.djh = new AlbumPagerAdapter(this.mContext, AlbumPagerAdapter.cy(pageSize, (int) this.dka.getIncludeTrackCount()));
            this.djf.setAdapter((ListAdapter) this.djh);
            this.dje.findViewById(com.ximalaya.ting.android.a.a.f.main_space).setOnClickListener(this);
            AutoTraceHelper.d(this.dje.findViewById(com.ximalaya.ting.android.a.a.f.main_space), "");
            this.djf.setOnItemClickListener(new AnonymousClass5());
            this.djd = new PopupWindow(this.mContext);
            this.djd.setContentView(this.dje);
            this.djd.setAnimationStyle(com.ximalaya.ting.android.a.a.j.host_popup_window_animation);
            this.djd.setWidth(-1);
            this.djd.setHeight(-1);
            this.djd.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#b0000000")));
            this.djd.setOutsideTouchable(true);
            this.djd.setFocusable(true);
            this.djd.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment.6
                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    BatchActionFragment.this.dkd.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(BatchActionFragment.this.mContext, com.ximalaya.ting.android.a.a.e.main_pager_selector), null, com.ximalaya.ting.android.host.util.e.b.k(BatchActionFragment.this.mContext, com.ximalaya.ting.android.a.a.e.main_arrow_gray_down), null);
                }
            });
            this.djd.update();
        }
        PopupWindow popupWindow = this.djd;
        if (popupWindow == null) {
            return;
        }
        if (popupWindow.isShowing()) {
            this.dkd.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_pager_selector), null, com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_arrow_gray_down), null);
            this.djd.dismiss();
            return;
        }
        this.dkd.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_pager_selector), null, com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_ic_gray_triangle), null);
        PopupWindow popupWindow2 = this.djd;
        org.a.a.a aVarA = org.a.b.b.b.a(bsr, (Object) this, (Object) popupWindow2, new Object[]{view, org.a.b.a.b.pc(0), org.a.b.a.b.pc(0)});
        try {
            popupWindow2.showAsDropDown(view, 0, 0);
        } finally {
            PluginAgent.aspectOf().popShowAsDrop(aVarA);
        }
    }

    static final View a(BatchActionFragment batchActionFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment$5, reason: invalid class name */
    class AnonymousClass5 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BatchActionFragment.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment$5", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 484);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            AlbumPagerAdapter.a aVar2 = (AlbumPagerAdapter.a) BatchActionFragment.this.djh.getItem(i);
            if (BatchActionFragment.this.dgw == aVar2.auX()) {
                BatchActionFragment.this.djd.dismiss();
                return;
            }
            BatchActionFragment.this.dgw = aVar2.auX();
            BatchActionFragment.this.djh.setPageId(BatchActionFragment.this.dgw);
            BatchActionFragment.this.dkb.clear();
            BatchActionFragment.this.loadData();
            BatchActionFragment.this.djd.dismiss();
            BatchActionFragment.this.avP();
            if (BatchActionFragment.this.dkg != null && BatchActionFragment.this.dkg.isChecked()) {
                BatchActionFragment.this.dkb.auY();
                BatchActionFragment.this.dkg.setChecked(false);
            }
            BatchActionFragment.this.avM();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new t(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onCancel(Track track) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onComplete(Track track) {
        if (this.dkf == null) {
            return;
        }
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onStartNewTask(Track track) {
        this.dkb.notifyDataSetChanged();
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onError(Track track) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onDelete() {
        avN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avQ() {
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, this.ddL + "");
        map.put("pageId", this.dgw + "");
        map.put("device", "android");
        map.put("trackQualityLevel", String.valueOf(com.ximalaya.ting.android.host.util.p.getDownloadService().getTrackQualityLevel()));
        com.ximalaya.ting.lite.main.d.a.q(map, new com.ximalaya.ting.android.opensdk.b.c<JSONObject>() { // from class: com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment.7
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public void onSuccess(JSONObject jSONObject) {
                BatchActionFragment.this.bAn = false;
                AlbumM albumM = null;
                if (jSONObject.optInt("ret") == 0) {
                    try {
                        AlbumM albumM2 = new AlbumM(jSONObject.getJSONObject("album").toString());
                        try {
                            albumM2.parseTracks(jSONObject.getJSONObject("tracks"), false);
                            int unused = BatchActionFragment.pageSize = albumM2.getPageSize();
                            albumM = albumM2;
                        } catch (JSONException e) {
                            e = e;
                            albumM = albumM2;
                            e.printStackTrace();
                        }
                    } catch (JSONException e2) {
                        e = e2;
                    }
                } else if (jSONObject.optInt("ret") == 50) {
                    new com.ximalaya.ting.android.framework.view.dialog.a(BatchActionFragment.this.eY()).D("批量下载功能仅登录用户才能使用哦！").fO("稍后再说").a("去登录", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment.7.1
                        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                        public void Li() {
                            com.ximalaya.ting.android.host.manager.a.c.dd(BatchActionFragment.this.eY());
                        }
                    }).Ld();
                    BatchActionFragment.this.finish();
                    return;
                }
                if (albumM == null || albumM.getCommonTrackList() == null || albumM.getCommonTrackList().getTracks() == null || albumM.getCommonTrackList().getTracks().size() < 1) {
                    BatchActionFragment.this.a(BaseFragment.a.NOCONTENT);
                    BatchActionFragment.this.dkd.setVisibility(8);
                    return;
                }
                BatchActionFragment.this.a(BaseFragment.a.OK);
                BatchActionFragment.this.dka = albumM;
                BatchActionFragment.this.cqG.clear();
                BatchActionFragment.this.cqG.addAll(albumM.getCommonTrackList().getTracks());
                BatchActionFragment.this.dkc.setText("共" + BatchActionFragment.this.dka.getIncludeTrackCount() + "集");
                BatchActionFragment.this.avP();
                BatchActionFragment.this.dkb.notifyDataSetChanged();
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                BatchActionFragment.this.a(BaseFragment.a.NETWOEKERROR);
                BatchActionFragment.this.bAn = false;
            }
        });
    }

    class a implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BatchActionFragment.java", a.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.BatchActionFragment$TitleRightClickListener", "android.view.View", "v", "", "void"), 680);
        }

        a() {
        }

        static final void a(a aVar, View view, org.a.a.a aVar2) {
            if (BatchActionFragment.this.type == 1) {
                Bundle bundle = new Bundle();
                bundle.putInt("position", 2);
                BatchActionFragment.this.a(DownloadingFragment.class, bundle);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new x(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void a(BaseFragment.a aVar) {
        View view;
        View view2;
        super.a(aVar);
        if (aVar == BaseFragment.a.OK) {
            if (this.type != 1 || (view2 = this.dkj) == null) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        if (this.type != 1 || (view = this.dkj) == null) {
            return;
        }
        view.setVisibility(8);
    }
}
