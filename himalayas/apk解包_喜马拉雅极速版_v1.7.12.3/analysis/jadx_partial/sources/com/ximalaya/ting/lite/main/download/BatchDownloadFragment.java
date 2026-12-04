package com.ximalaya.ting.lite.main.download;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.downloadservice.base.IDownloadCallback;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.view.BadgeView;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BatchDownloadFragment extends BaseFragment2 implements View.OnClickListener, IDownloadCallback {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    private static int pageSize;
    private boolean bAn;
    private RefreshLoadMoreListView bGW;
    private boolean bHZ;
    private boolean cNW;
    private List<Track> cqG;
    private long ddL;
    private boolean deF;
    private boolean deG;
    private AlbumM dka;
    private BadgeView dkf;
    private TextView dki;
    private int dlZ;
    private int dma;
    private boolean dmb;
    private List<BatchPagerAdapter.a> dmc;
    private BatchPagerAdapter.a dmd;
    private BatchDownloadAdapter dme;
    private TextView dmf;
    private TextView dmg;
    private TextView dmh;
    private Button dmi;
    private PopupWindow dmj;
    private BatchPagerAdapter dmk;
    private int mType;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BatchDownloadFragment.java", BatchDownloadFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 442);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "showAsDropDown", "android.widget.PopupWindow", "android.view.View:int:int", "anchor:xoff:yoff", "", "void"), 479);
        aJs = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.BatchDownloadFragment", "android.view.View", "v", "", "void"), 536);
        bsq = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.fragment.ChooseTrackQualityDialog", "", "", "", "void"), 749);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onDownloadProgress(Track track) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onUpdateTrack(Track track) {
    }

    static /* synthetic */ int g(BatchDownloadFragment batchDownloadFragment) {
        int i = batchDownloadFragment.dlZ;
        batchDownloadFragment.dlZ = i - 1;
        return i;
    }

    static /* synthetic */ int i(BatchDownloadFragment batchDownloadFragment) {
        int i = batchDownloadFragment.dma;
        batchDownloadFragment.dma = i + 1;
        return i;
    }

    static {
        ajc$preClinit();
        pageSize = 50;
    }

    public static BatchDownloadFragment p(int i, long j) {
        BatchDownloadFragment batchDownloadFragment = new BatchDownloadFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("flag", i);
        bundle.putLong("album_id", j);
        batchDownloadFragment.setArguments(bundle);
        return batchDownloadFragment;
    }

    public BatchDownloadFragment() {
        super(true, null);
        this.cNW = true;
        this.bAn = false;
        this.dlZ = 1;
        this.dma = 1;
        this.bHZ = true;
        this.dmb = false;
        this.deF = false;
        this.deG = false;
        this.cqG = new ArrayList(0);
        this.dmc = new ArrayList(0);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mType = arguments.getInt("flag");
            this.ddL = arguments.getLong("album_id");
        }
        this.cNW = com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("key_is_asc" + this.ddL, true);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) throws Exception {
        super.a(fVar);
        setTitle("批量下载");
        com.ximalaya.ting.android.host.util.e.f.a aVar = new com.ximalaya.ting.android.host.util.e.f.a("tagTitleRight", 1, com.ximalaya.ting.android.a.a.i.main_downloading_current, 0, com.ximalaya.ting.android.a.a.c.main_tab_text_color, TextView.class);
        aVar.lb(14);
        fVar.a(aVar, new AnonymousClass1());
        AutoTraceHelper.d(fVar.jX("tagTitleRight"), "");
        fVar.update();
        TextView textView = (TextView) fVar.jX("tagTitleRight");
        textView.setPadding(0, com.ximalaya.ting.android.framework.g.b.d(eY(), 12.0f), com.ximalaya.ting.android.framework.g.b.d(eY(), 10.0f), com.ximalaya.ting.android.framework.g.b.d(eY(), 12.0f));
        this.dkf = new BadgeView(eY());
        this.dkf.setVisibility(8);
        this.dkf.setTargetView(textView);
        this.dkf.setTextSize(2, 10.0f);
        this.dkf.setBackground(9, Color.parseColor("#F55233"));
        if (com.ximalaya.ting.android.host.util.p.getDownloadService().getAllDownloadingTask().size() == 0) {
            textView.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.download.BatchDownloadFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BatchDownloadFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.BatchDownloadFragment$1", "android.view.View", "v", "", "void"), 151);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            BatchDownloadFragment.this.F(new DownloadingFragment());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.lite.main.download.c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dmf = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_sound_count);
        this.dmg = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_page_selector);
        this.dmh = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_choose_all);
        this.dmi = (Button) findViewById(com.ximalaya.ting.android.a.a.f.main_download);
        this.dki = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_bottom_info_bar);
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.bGW.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        this.bGW.setOnRefreshLoadMoreListener(new b());
        this.bGW.setOnItemClickListener(new a());
        this.bGW.setOnScrollListener(new c());
        this.dme = new BatchDownloadAdapter(eY(), this.cqG);
        this.bGW.setAdapter(this.dme);
        this.dmg.setOnClickListener(this);
        this.dmh.setOnClickListener(this);
        this.dmi.setOnClickListener(this);
        AutoTraceHelper.d(this.dmg, "");
        AutoTraceHelper.d(this.dmh, "");
        AutoTraceHelper.d(this.dmi, "");
    }

    private void avN() {
        int size = com.ximalaya.ting.android.host.util.p.getDownloadService().getUnfinishedTasks().size();
        if (size > 0) {
            this.bGx.jX("tagTitleRight").setVisibility(0);
            this.dkf.setVisibility(0);
            this.dkf.setText("" + size);
            return;
        }
        this.dkf.setVisibility(8);
        this.bGx.jX("tagTitleRight").setVisibility(4);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this);
        this.dme.notifyDataSetChanged();
        awr();
        avM();
        avN();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.host.util.p.getDownloadService().unRegisterDownloadCallback(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        nF(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nF(int i) {
        if (this.bAn) {
            return;
        }
        int i2 = i - 1;
        if (!com.ximalaya.ting.android.host.util.a.l.c(this.dmc) && i2 >= 0 && i2 < this.dmc.size() && this.dmc.get(i2).awx() != null) {
            this.dka = this.dmc.get(i2).awx();
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.download.BatchDownloadFragment.2
                @Override // java.lang.Runnable
                public void run() {
                    if (BatchDownloadFragment.this.IX()) {
                        BatchDownloadFragment.this.avm();
                    }
                }
            }, 100L);
            return;
        }
        int i3 = this.mType;
        if (i3 == 1) {
            nH(i);
        } else if (i3 == 3) {
            nG(i);
        }
    }

    private void nG(int i) {
        this.bAn = true;
        a(BaseFragment.a.LOADING);
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(this.ddL));
        map.put("pageId", String.valueOf(i));
        map.put("isAsc", String.valueOf(this.cNW));
        map.put("trackQualityLevel", String.valueOf(CommonRequestM.getRealTrackQuality(com.ximalaya.ting.android.host.util.p.getDownloadService().getTrackQualityLevel())));
        com.ximalaya.ting.lite.main.d.a.r(map, new com.ximalaya.ting.android.opensdk.b.c<JSONObject>() { // from class: com.ximalaya.ting.lite.main.download.BatchDownloadFragment.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public void onSuccess(JSONObject jSONObject) {
                AlbumM albumM;
                BatchDownloadFragment.this.bAn = false;
                try {
                    albumM = new AlbumM(jSONObject.getJSONObject("album").toString());
                    try {
                        albumM.parseTracks(jSONObject.getJSONObject("tracks"), true);
                        int unused = BatchDownloadFragment.pageSize = albumM.getPageSize();
                    } catch (JSONException e) {
                        e = e;
                        e.printStackTrace();
                    }
                } catch (JSONException e2) {
                    e = e2;
                    albumM = null;
                }
                BatchDownloadFragment.this.dka = albumM;
                if (BatchDownloadFragment.this.dka == null) {
                    BatchDownloadFragment.this.bGW.dg(false);
                    BatchDownloadFragment.this.a(BaseFragment.a.NOCONTENT);
                }
                BatchDownloadFragment.this.avm();
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                BatchDownloadFragment.this.bAn = false;
                BatchDownloadFragment.this.a(BaseFragment.a.NETWOEKERROR);
            }
        });
    }

    private void nH(int i) {
        this.bAn = true;
        a(BaseFragment.a.LOADING);
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(this.ddL));
        map.put("pageId", String.valueOf(i));
        map.put("device", "android");
        map.put("isAsc", String.valueOf(this.cNW));
        map.put("trackQualityLevel", String.valueOf(CommonRequestM.getRealTrackQuality(com.ximalaya.ting.android.host.util.p.getDownloadService().getTrackQualityLevel())));
        com.ximalaya.ting.lite.main.d.a.q(map, new com.ximalaya.ting.android.opensdk.b.c<JSONObject>() { // from class: com.ximalaya.ting.lite.main.download.BatchDownloadFragment.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final JSONObject jSONObject) {
                BatchDownloadFragment.this.bAn = false;
                BatchDownloadFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.BatchDownloadFragment.4.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        AlbumM albumM;
                        JSONException e;
                        if (BatchDownloadFragment.this.IX()) {
                            try {
                                albumM = new AlbumM(jSONObject.getJSONObject("album").toString());
                                try {
                                    albumM.parseTracks(jSONObject.getJSONObject("tracks"), false);
                                    albumM.vipPriorListenDownloadPopupRes = jSONObject.optString("batchTracksDownloadPopupVipResourceInfo");
                                    int unused = BatchDownloadFragment.pageSize = albumM.getPageSize();
                                } catch (JSONException e2) {
                                    e = e2;
                                    e.printStackTrace();
                                }
                            } catch (JSONException e3) {
                                albumM = null;
                                e = e3;
                            }
                            BatchDownloadFragment.this.dka = albumM;
                            BatchDownloadFragment.this.avm();
                        }
                    }
                });
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                BatchDownloadFragment.this.bAn = false;
                BatchDownloadFragment.this.a(BaseFragment.a.NETWOEKERROR);
            }
        });
    }

    private void awq() {
        if (this.dka == null || !com.ximalaya.ting.android.host.util.a.l.c(this.dmc)) {
            return;
        }
        this.dmc = BatchPagerAdapter.h(this.dka.getPageSize(), (int) this.dka.getIncludeTrackCount(), this.cNW ^ this.dka.isRecordDesc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void avm() {
        if (IX()) {
            AlbumM albumM = this.dka;
            if (albumM == null) {
                a(BaseFragment.a.NOCONTENT);
                return;
            }
            this.dme.a(albumM);
            List tracks = null;
            if (this.dka.getCommonTrackList() != null && !com.ximalaya.ting.android.host.util.a.l.c(this.dka.getCommonTrackList().getTracks())) {
                tracks = this.dka.getCommonTrackList().getTracks();
            }
            if (com.ximalaya.ting.android.host.util.a.l.c(tracks) && this.bHZ) {
                a(BaseFragment.a.NOCONTENT);
                this.dmg.setVisibility(8);
                return;
            }
            awq();
            if (this.bHZ) {
                int pageId = this.dka.getPageId();
                this.dma = pageId;
                this.dlZ = pageId;
            } else if (this.deF) {
                this.dlZ = this.dka.getPageId();
            } else if (this.deG) {
                this.dma = this.dka.getPageId();
            } else if (this.dmb) {
                int pageId2 = this.dka.getPageId();
                this.dma = pageId2;
                this.dlZ = pageId2;
            }
            boolean z = this.dma < this.dka.getCommonTrackList().getTotalPage();
            if (this.dka.getPageId() > 0 && this.dka.getPageId() <= this.dmc.size()) {
                this.dmc.get(this.dka.getPageId() - 1).q(this.dka);
            }
            if (this.bHZ) {
                this.cqG.addAll(tracks);
                this.dme.notifyDataSetChanged();
            } else if (this.deF && tracks != null && !this.cqG.containsAll(tracks)) {
                this.cqG.addAll(0, tracks);
                this.dme.notifyDataSetChanged();
                ((ListView) this.bGW.getRefreshableView()).setSelection(0);
            } else if (this.deG && tracks != null && !this.cqG.containsAll(tracks)) {
                this.cqG.addAll(tracks);
                this.dme.notifyDataSetChanged();
            } else if (this.dmb) {
                this.cqG.clear();
                if (tracks != null) {
                    this.cqG.addAll(tracks);
                }
                this.dme.notifyDataSetChanged();
                ((ListView) this.bGW.getRefreshableView()).setSelection(0);
            }
            this.dmf.setText("共" + this.dka.getIncludeTrackCount() + "集");
            awr();
            if (z) {
                this.bGW.dg(true);
            } else {
                this.bGW.dg(false);
                this.bGW.setHasMoreNoFooterView(false);
                this.bGW.setFootViewText("已经到底了～");
            }
            a(BaseFragment.a.OK);
            this.bHZ = false;
            this.dmb = false;
            this.deG = false;
            this.deF = false;
        }
    }

    private void dU(View view) {
        if (this.dmj == null && !com.ximalaya.ting.android.host.util.a.l.c(this.dmc)) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int iCn = (com.ximalaya.ting.android.framework.g.b.cn(getContext()) - iArr[1]) - view.getHeight();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(eY());
            int i = com.ximalaya.ting.android.a.a.h.main_layout_album_pager_selector;
            RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
            View view2 = (View) com.ximalaya.a.c.Hm().a(new com.ximalaya.ting.lite.main.download.d(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), refreshLoadMoreListView, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), refreshLoadMoreListView, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            view2.findViewById(com.ximalaya.ting.android.a.a.f.main_space).setOnClickListener(this);
            view2.findViewById(com.ximalaya.ting.android.a.a.f.main_space1).setOnClickListener(this);
            AutoTraceHelper.d(view2.findViewById(com.ximalaya.ting.android.a.a.f.main_space), "");
            AutoTraceHelper.d(view2.findViewById(com.ximalaya.ting.android.a.a.f.main_space1), "");
            GridView gridView = (GridView) view2.findViewById(com.ximalaya.ting.android.a.a.f.main_album_pager);
            this.dmk = new BatchPagerAdapter(eY(), this.dmc);
            gridView.setAdapter((ListAdapter) this.dmk);
            gridView.setOnItemClickListener(new d());
            this.dmj = new PopupWindow(view2, -1, iCn, true);
            this.dmj.setAnimationStyle(com.ximalaya.ting.android.a.a.j.host_popup_window_animation);
            this.dmj.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#b0000000")));
            this.dmj.setOutsideTouchable(true);
            this.dmj.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.ximalaya.ting.lite.main.download.BatchDownloadFragment.5
                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    BatchDownloadFragment.this.dmg.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.a.a.e.main_divider_vertical_gray, 0, com.ximalaya.ting.android.a.a.e.main_arrow_down_gray, 0);
                }
            });
        }
        PopupWindow popupWindow = this.dmj;
        if (popupWindow == null) {
            return;
        }
        if (popupWindow.isShowing()) {
            this.dmg.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.a.a.e.main_divider_vertical_gray, 0, com.ximalaya.ting.android.a.a.e.main_arrow_down_gray, 0);
            this.dmj.dismiss();
            return;
        }
        BatchPagerAdapter batchPagerAdapter = this.dmk;
        BatchPagerAdapter.a aVar = this.dmd;
        batchPagerAdapter.setPageId(aVar == null ? 0 : aVar.auX());
        this.dmk.notifyDataSetChanged();
        this.dmg.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.a.a.e.main_divider_vertical_gray, 0, com.ximalaya.ting.android.a.a.e.main_arrow_up_gray, 0);
        PopupWindow popupWindow2 = this.dmj;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) popupWindow2, new Object[]{view, org.a.b.a.b.pc(0), org.a.b.a.b.pc(3)});
        try {
            popupWindow2.showAsDropDown(view, 0, 3);
        } finally {
            PluginAgent.aspectOf().popShowAsDrop(aVarA);
        }
    }

    static final View a(BatchDownloadFragment batchDownloadFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onCancel(Track track) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onComplete(Track track) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
    public void onStartNewTask(Track track) {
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

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_batch_download;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    static final void a(BatchDownloadFragment batchDownloadFragment, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_space || id == com.ximalaya.ting.android.a.a.f.main_space1) {
            batchDownloadFragment.dmj.dismiss();
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_page_selector) {
            batchDownloadFragment.dU(view);
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_choose_all) {
            boolean z = !view.isSelected();
            if (z) {
                batchDownloadFragment.dme.checkAll();
            } else {
                batchDownloadFragment.dme.awp();
            }
            view.setSelected(z);
            batchDownloadFragment.aws();
            batchDownloadFragment.avM();
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_download) {
            batchDownloadFragment.avK();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BatchPagerAdapter.a X(Track track) {
        int orderNo;
        if (track == null || !(track instanceof TrackM)) {
            return null;
        }
        TrackM trackM = (TrackM) track;
        if (this.cNW ^ this.dka.isRecordDesc()) {
            orderNo = (trackM.getOrderNo() / pageSize) - 1;
            if (trackM.getOrderNo() % pageSize != 0) {
                orderNo++;
            }
        } else {
            int includeTrackCount = (int) (this.dka.getIncludeTrackCount() % ((long) pageSize));
            if (includeTrackCount == 0) {
                orderNo = (this.dmc.size() - (trackM.getOrderNo() / pageSize)) - (trackM.getOrderNo() % pageSize == 0 ? 0 : 1);
            } else {
                int size = this.dmc.size() - 1;
                if (trackM.getOrderNo() > includeTrackCount) {
                    orderNo = (size - ((trackM.getOrderNo() - includeTrackCount) / pageSize)) - ((trackM.getOrderNo() - includeTrackCount) % pageSize == 0 ? 0 : 1);
                } else {
                    orderNo = size;
                }
            }
        }
        if (orderNo < 0 || com.ximalaya.ting.android.host.util.a.l.c(this.dmc) || orderNo >= this.dmc.size()) {
            return null;
        }
        return this.dmc.get(orderNo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awr() {
        int iAwo = this.dme.awo();
        if (iAwo == 11) {
            this.dmh.setEnabled(false);
            return;
        }
        if (iAwo == 22) {
            this.dmh.setEnabled(true);
            this.dmh.setSelected(true);
        } else if (iAwo == 33) {
            this.dmh.setEnabled(true);
            this.dmh.setSelected(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avM() {
        if (!com.ximalaya.ting.android.host.util.a.l.c(this.dmc)) {
            Iterator<BatchPagerAdapter.a> it = this.dmc.iterator();
            long downloadSize = 0;
            int i = 0;
            while (it.hasNext()) {
                Collection<Track> collectionAww = it.next().aww();
                if (!com.ximalaya.ting.android.host.util.a.l.c(collectionAww)) {
                    Iterator<Track> it2 = collectionAww.iterator();
                    while (it2.hasNext()) {
                        i++;
                        downloadSize += it2.next().getDownloadSize();
                    }
                }
            }
            if (i > 0) {
                this.dmi.setEnabled(true);
                this.dki.setVisibility(0);
                long jJF = com.ximalaya.ting.android.host.util.a.d.jF(com.ximalaya.ting.android.host.util.p.ZA().JP());
                if (downloadSize > jJF) {
                    this.dki.setText(com.ximalaya.ting.android.a.a.i.main_no_enough_storage);
                    return;
                } else {
                    this.dki.setText(b(com.ximalaya.ting.android.a.a.i.main_select_counts_occupy_size, Integer.valueOf(i), x.j(downloadSize), x.j(jJF)));
                    return;
                }
            }
        }
        this.dmi.setEnabled(false);
        this.dki.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(Track track) {
        BatchPagerAdapter.a aVarX = X(track);
        if (aVarX == null || aVarX == this.dmd) {
            return;
        }
        this.dmd = aVarX;
        this.dmg.setText("选集（" + this.dmd.getStartIndex() + Constants.WAVE_SEPARATOR + this.dmd.getEndIndex() + "）");
    }

    private void aws() {
        if (com.ximalaya.ting.android.host.util.a.l.c(this.dmc)) {
            return;
        }
        Iterator<BatchPagerAdapter.a> it = this.dmc.iterator();
        while (it.hasNext()) {
            it.next().awy();
        }
    }

    private void avK() {
        if (com.ximalaya.ting.android.host.util.p.getDownloadService().isTrackQualitySettingActive()) {
            avL();
            return;
        }
        com.ximalaya.ting.lite.main.play.fragment.a aVarA = com.ximalaya.ting.lite.main.play.fragment.a.a(eY(), new com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a() { // from class: com.ximalaya.ting.lite.main.download.BatchDownloadFragment.6
            @Override // com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a
            public void avR() {
                BatchDownloadFragment.this.avL();
            }
        });
        org.a.a.a aVarA2 = org.a.b.b.b.a(bsq, this, aVarA);
        try {
            aVarA.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avL() {
        ArrayList<Track> arrayList;
        if (com.ximalaya.ting.android.host.util.a.l.c(this.dmc)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (BatchPagerAdapter.a aVar : this.dmc) {
                if (!com.ximalaya.ting.android.host.util.a.l.c(aVar.aww())) {
                    arrayList.addAll(aVar.aww());
                }
            }
        }
        if (com.ximalaya.ting.android.host.util.a.l.c(arrayList)) {
            return;
        }
        for (Track track : arrayList) {
            boolean z = true;
            if (track.vipPriorListenStatus != 1) {
                z = false;
            }
            track.setAntiLeech(z);
        }
        com.ximalaya.ting.android.host.util.p.getDownloadService().addTasksByTrackList(arrayList, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.lite.main.download.BatchDownloadFragment.7
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(AlbumM albumM) {
                if (BatchDownloadFragment.this.IX()) {
                    BatchDownloadFragment.this.dme.notifyDataSetChanged();
                }
            }
        });
        com.ximalaya.ting.android.framework.g.g.fA("已加入下载队列");
        this.dme.notifyDataSetChanged();
        awr();
        avM();
        awt();
    }

    private void awt() {
        if (com.ximalaya.ting.android.host.util.a.l.c(this.dmc)) {
            return;
        }
        Iterator<BatchPagerAdapter.a> it = this.dmc.iterator();
        while (it.hasNext()) {
            it.next().awu();
        }
    }

    class b implements com.ximalaya.ting.android.framework.view.refreshload.a {
        b() {
        }

        @Override // com.ximalaya.ting.android.framework.view.refreshload.a
        public void onRefresh() {
            BatchDownloadFragment.g(BatchDownloadFragment.this);
            if (BatchDownloadFragment.this.dlZ < 1) {
                BatchDownloadFragment.this.dlZ = 1;
            }
            BatchDownloadFragment.this.deF = true;
            BatchDownloadFragment batchDownloadFragment = BatchDownloadFragment.this;
            batchDownloadFragment.nF(batchDownloadFragment.dlZ);
        }

        @Override // com.ximalaya.ting.android.framework.view.refreshload.a
        public void onMore() {
            BatchDownloadFragment.i(BatchDownloadFragment.this);
            BatchDownloadFragment.this.deG = true;
            BatchDownloadFragment batchDownloadFragment = BatchDownloadFragment.this;
            batchDownloadFragment.nF(batchDownloadFragment.dma);
        }
    }

    class a implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BatchDownloadFragment.java", a.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.download.BatchDownloadFragment$ListItemClickListener", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 822);
        }

        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(a aVar, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar2) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                Track track = (Track) BatchDownloadFragment.this.dme.getItem(i - ((ListView) BatchDownloadFragment.this.bGW.getRefreshableView()).getHeaderViewsCount());
                if (track == null || com.ximalaya.ting.android.host.util.p.getDownloadService().isAddToDownload(track) || BatchDownloadFragment.this.dme.U(track)) {
                    return;
                }
                track.setExtra(!track.getExtra());
                BatchPagerAdapter.a aVarX = BatchDownloadFragment.this.X(track);
                if (aVarX != null) {
                    aVarX.Z(track);
                }
                BatchDownloadFragment.this.awr();
                BatchDownloadFragment.this.avM();
                BatchDownloadFragment.this.dme.notifyDataSetChanged();
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new f(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    class c implements AbsListView.OnScrollListener {
        int dmn;

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        c() {
            this.dmn = 0;
            this.dmn = ((ListView) BatchDownloadFragment.this.bGW.getRefreshableView()).getHeaderViewsCount();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            if (BatchDownloadFragment.this.deF || BatchDownloadFragment.this.deG) {
                return;
            }
            Object item = BatchDownloadFragment.this.dme.getItem(((i + i2) - this.dmn) - ((ListView) BatchDownloadFragment.this.bGW.getRefreshableView()).getHeaderViewsCount());
            if (item == null || !(item instanceof TrackM)) {
                return;
            }
            BatchDownloadFragment.this.Y((TrackM) item);
        }
    }

    class d implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BatchDownloadFragment.java", d.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.download.BatchDownloadFragment$PagerItemClickListener", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 868);
        }

        d() {
        }

        static final void a(d dVar, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            BatchDownloadFragment.this.dmj.dismiss();
            BatchPagerAdapter.a aVar2 = (BatchPagerAdapter.a) BatchDownloadFragment.this.dmk.getItem(i);
            if (BatchDownloadFragment.this.dmd == null || BatchDownloadFragment.this.dmd.auX() != aVar2.auX()) {
                BatchDownloadFragment.this.dmb = true;
                if (aVar2.awx() == null) {
                    BatchDownloadFragment.this.nF(aVar2.auX());
                    BatchDownloadFragment.this.dmk.setPageId(aVar2.auX());
                    BatchDownloadFragment.this.awr();
                    BatchDownloadFragment.this.avM();
                    return;
                }
                BatchDownloadFragment.this.nF(aVar2.auX());
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new g(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }
}
