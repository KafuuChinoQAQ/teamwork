package com.ximalaya.ting.lite.main.history;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.b.g;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.a.k;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.e.f;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.routeservice.base.IXmDataChangedCallback;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.play.dialog.PlayNoCopyRightDialog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class HistoryFragment extends BaseFragment2 implements AdapterView.OnItemClickListener, IXmDataChangedCallback {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private RefreshLoadMoreListView bGW;
    private boolean bHZ;
    private final List<Album> cqG;
    private boolean dfI;
    private g.a dhn;
    private boolean dpB;
    private boolean dpC;
    private TextView dpD;
    private HistoryAlbumAdapter dpE;
    private ProgressDialog dpF;
    private boolean dpG;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HistoryFragment.java", HistoryFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.ProgressDialog", "", "", "", "void"), 529);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.history.HistoryFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 463);
    }

    public HistoryFragment() {
        super(false, null);
        this.cqG = new ArrayList();
        this.bHZ = false;
        this.dfI = false;
        this.dpG = false;
        this.dhn = new AnonymousClass4();
    }

    public HistoryFragment(boolean z) {
        super(z, null);
        this.cqG = new ArrayList();
        this.bHZ = false;
        this.dfI = false;
        this.dpG = false;
        this.dhn = new AnonymousClass4();
    }

    public static HistoryFragment d(boolean z, boolean z2, boolean z3) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("show_headers", z);
        bundle.putBoolean("show_playfragment", z2);
        HistoryFragment historyFragment = new HistoryFragment(z3);
        historyFragment.setArguments(bundle);
        return historyFragment;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.bHZ = true;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dpB = arguments.getBoolean("show_headers", false);
            this.dpC = arguments.getBoolean("show_playfragment", false);
            this.dfI = arguments.getBoolean("is_choose_type", false);
            this.dpG = arguments.getBoolean("play_first", false);
        }
        findViewById(com.ximalaya.ting.android.a.a.f.main_top_layout).setVisibility(this.dpB ? 0 : 8);
        setTitle(jm(com.ximalaya.ting.android.a.a.i.main_play_history));
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.bGW.setMode(PullToRefreshBase.Mode.DISABLED);
        this.bGW.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.history.HistoryFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (HistoryFragment.this.Nz() != null) {
                    HistoryFragment.this.Nz().dr(i > 12);
                }
            }
        });
        if (this.dpB && eY() != null && !eY().isFinishing()) {
            ((ListView) this.bGW.getRefreshableView()).setPadding(0, 0, 0, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 70.0f));
            ((ListView) this.bGW.getRefreshableView()).setClipToPadding(false);
        }
        this.dpE = new HistoryAlbumAdapter((MainActivity) this.mActivity, this.cqG, this.dfI);
        HistoryAlbumAdapter historyAlbumAdapter = this.dpE;
        historyAlbumAdapter.dpr = this;
        this.bGW.setAdapter(historyAlbumAdapter);
        this.bGW.setOnItemClickListener(this);
        this.dpF = l.aD(eY(), "正在获取声音列表");
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38324;
        super.IJ();
        com.ximalaya.ting.android.routeservice.service.c.b bVar = (com.ximalaya.ting.android.routeservice.service.c.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.b.class);
        if (bVar != null) {
            bVar.a(this);
        }
        if (this.bHZ) {
            return;
        }
        loadData();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.routeservice.service.c.b bVar = (com.ximalaya.ting.android.routeservice.service.c.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.b.class);
        if (bVar != null) {
            bVar.b(this);
        }
        if (Nz() != null) {
            Nz().b(this.dhn);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (IX() && this.bHZ) {
            a(BaseFragment.a.LOADING);
        }
        new a(this).o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awX() {
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            CommonRequestM.getInstanse().getCloudHistory(new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.h.a>() { // from class: com.ximalaya.ting.lite.main.history.HistoryFragment.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.h.a aVar) {
                    if (!HistoryFragment.this.IX() || aVar == null || l.c(aVar.getListenModels()) || HistoryFragment.this.dpE == null || l.c(HistoryFragment.this.dpE.getListData())) {
                        return;
                    }
                    List<Album> listData = HistoryFragment.this.dpE.getListData();
                    List<com.ximalaya.ting.android.host.model.h.b> listenModels = aVar.getListenModels();
                    Iterator<Album> it = listData.iterator();
                    while (it.hasNext()) {
                        AlbumM albumM = (AlbumM) it.next();
                        for (com.ximalaya.ting.android.host.model.h.b bVar : listenModels) {
                            if (albumM.getId() == bVar.getItemId()) {
                                albumM.setIsPaid(bVar.isPaid());
                                albumM.setActivityTag(bVar.getActivityTag());
                                albumM.setCampGroupId(bVar.getCampGroupId());
                                albumM.setVipFree(bVar.isVipFree());
                                albumM.setVipFreeType(bVar.getVipFreeType());
                                break;
                            }
                        }
                    }
                    HistoryFragment.this.dpE.notifyDataSetChanged();
                }
            });
        }
    }

    private static class a extends j<Void, Void, List<HistoryModel>> {
        private WeakReference<HistoryFragment> dpJ;

        a(HistoryFragment historyFragment) {
            this.dpJ = new WeakReference<>(historyFragment);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<HistoryModel> doInBackground(Void... voidArr) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            HistoryFragment historyFragment = this.dpJ.get();
            if (historyFragment == null) {
                return null;
            }
            List<HistoryModel> arrayList = new ArrayList<>();
            com.ximalaya.ting.android.routeservice.service.c.b bVar = (com.ximalaya.ting.android.routeservice.service.c.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.b.class);
            if (bVar != null) {
                arrayList = bVar.getTrackList();
            }
            if (arrayList == null) {
                return null;
            }
            if (historyFragment.dfI) {
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                for (HistoryModel historyModel : arrayList) {
                    if (historyModel.getTrack() != null) {
                        copyOnWriteArrayList.add(historyModel);
                    }
                }
            } else {
                copyOnWriteArrayList = new CopyOnWriteArrayList(arrayList);
            }
            for (int size = copyOnWriteArrayList.size() - 1; size >= 0; size--) {
                HistoryModel historyModel2 = (HistoryModel) copyOnWriteArrayList.get(size);
                if (historyModel2 != null && historyModel2.getTrack() != null && historyModel2.getTrack().getPlaySource() == 31) {
                    copyOnWriteArrayList.remove(size);
                }
            }
            return copyOnWriteArrayList;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(final List<HistoryModel> list) {
            super.onPostExecute(list);
            final HistoryFragment historyFragment = this.dpJ.get();
            if (historyFragment == null) {
                return;
            }
            historyFragment.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.history.HistoryFragment.a.1
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    com.ximalaya.ting.android.routeservice.service.c.a aVar;
                    if (historyFragment.IX()) {
                        if (historyFragment.dpE != null) {
                            historyFragment.dpE.clear();
                        }
                        List list2 = list;
                        if (list2 != null && !list2.isEmpty()) {
                            HistoryModel historyModel = (HistoryModel) list.get(0);
                            if (historyFragment.dpG && historyModel != null) {
                                historyFragment.dpG = false;
                                HistoryFragment.a(historyFragment, historyModel);
                            }
                            boolean z = false;
                            boolean z2 = false;
                            boolean z3 = false;
                            for (HistoryModel historyModel2 : list) {
                                if (historyModel2 != null && !historyModel2.isDeleted()) {
                                    AlbumM albumM = new AlbumM();
                                    long endedAt = historyModel2.getEndedAt() != 0 ? historyModel2.getEndedAt() : historyModel2.getUpdateAt();
                                    if (!z && (k.isToday(endedAt) || endedAt >= System.currentTimeMillis())) {
                                        albumM.setTimeTag("今天");
                                        z = true;
                                    } else if (!z2 && k.aT(endedAt)) {
                                        albumM.setTimeTag("昨天");
                                        z2 = true;
                                    } else if (!z3 && !k.isToday(endedAt) && !k.aT(endedAt) && endedAt < System.currentTimeMillis()) {
                                        albumM.setTimeTag("更早");
                                        z3 = true;
                                    }
                                    albumM.setHistoryModel(historyModel2);
                                    if (historyModel2.isRadio) {
                                        albumM.setAlbumTitle(historyModel2.getAlbumTitle());
                                        albumM.setCoverUrlMiddle(historyModel2.getRadio().getValidCover());
                                    } else {
                                        albumM.setId(historyModel2.getAlbumId());
                                        albumM.setAlbumTitle(historyModel2.getAlbumTitle());
                                        albumM.setCoverUrlMiddle(historyModel2.getTrack().getValidCover());
                                        albumM.setIsPaid(historyModel2.getTrack().isPayTrack() || historyModel2.getTrack().vipPriorListenStatus == 1);
                                    }
                                    if (historyFragment.dpE != null && historyFragment.dpE.getListData() != null) {
                                        historyFragment.dpE.getListData().add(albumM);
                                    }
                                }
                            }
                            if (historyFragment.dpE != null) {
                                historyFragment.dpE.notifyDataSetChanged();
                            }
                            if (historyFragment.cqG.isEmpty()) {
                                historyFragment.a(BaseFragment.a.NOCONTENT);
                                if (historyFragment.dpD != null) {
                                    historyFragment.dpD.setVisibility(8);
                                }
                            } else {
                                historyFragment.a(BaseFragment.a.OK);
                                if (historyFragment.dpD != null) {
                                    historyFragment.dpD.setVisibility(0);
                                }
                            }
                        } else {
                            historyFragment.a(BaseFragment.a.NOCONTENT);
                            if (historyFragment.dpD != null) {
                                historyFragment.dpD.setVisibility(8);
                            }
                        }
                        historyFragment.awX();
                        if (historyFragment.bHZ && (aVar = (com.ximalaya.ting.android.routeservice.service.c.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.a.class)) != null) {
                            aVar.el(true);
                        }
                        historyFragment.bHZ = false;
                    }
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(f fVar) throws Exception {
        super.a(fVar);
        fVar.jY("back");
        fVar.a(new f.a("tagBack", -1, 0, com.ximalaya.ting.android.a.a.e.host_btn_orange_back_selector, 0, ImageView.class), new b());
        AutoTraceHelper.d(fVar.jX("tagBack"), "");
        f.a aVar = new f.a("tagClear", 1, 0, 0, 0, TextView.class);
        aVar.lb(14);
        aVar.jZ("清空");
        fVar.a(aVar, new c());
        AutoTraceHelper.d(fVar.jX("tagClear"), "");
        fVar.update();
        this.dpD = (TextView) fVar.jX("tagClear");
        this.dpD.setVisibility(this.dfI ? 4 : 0);
        if (eY() != null) {
            this.dpD.setTextColor(eY().getResources().getColorStateList(com.ximalaya.ting.android.a.a.c.host_theme_text_clickable_title));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_top_layout;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_history;
    }

    @Override // com.ximalaya.ting.android.routeservice.base.IXmDataChangedCallback
    public void onDataChanged() {
        loadData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(HistoryFragment historyFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        RefreshLoadMoreListView refreshLoadMoreListView;
        int headerViewsCount;
        AlbumM albumM;
        final HistoryModel historyModel;
        Track track;
        if (!q.KC().cV(view) || historyFragment.dpE == null || (refreshLoadMoreListView = historyFragment.bGW) == null || refreshLoadMoreListView.getRefreshableView() == 0 || (headerViewsCount = i - ((ListView) historyFragment.bGW.getRefreshableView()).getHeaderViewsCount()) < 0 || headerViewsCount >= historyFragment.dpE.getCount() || (albumM = (AlbumM) historyFragment.dpE.getItem(headerViewsCount)) == null || (historyModel = albumM.getHistoryModel()) == null || com.ximalaya.ting.lite.main.b.c.a(historyFragment.fa(), historyModel) || (track = historyModel.getTrack()) == null || track.getDataId() <= 0) {
            return;
        }
        if (track.isPayTrack() && !com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.dd(historyFragment.eY());
            return;
        }
        if (track.getDataId() > 0 && track.getLastPlayedMills() > 0) {
            com.ximalaya.ting.android.opensdk.player.a.eS(historyFragment.mContext).h(track.getDataId(), track.getLastPlayedMills());
        }
        ProgressDialog progressDialog = historyFragment.dpF;
        if (progressDialog != null) {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, historyFragment, progressDialog);
            try {
                progressDialog.show();
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            } catch (Throwable th) {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
                throw th;
            }
        }
        com.ximalaya.ting.android.host.util.c.d.a((Context) historyFragment.mActivity, true, track, new com.ximalaya.ting.android.host.util.c.d.a() { // from class: com.ximalaya.ting.lite.main.history.HistoryFragment.3
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("HistoryFragment.java", AnonymousClass3.class);
                ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.dialog.PlayNoCopyRightDialog", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 555);
            }

            @Override // com.ximalaya.ting.android.host.util.c.d.a
            public void onSuccess() {
                if (HistoryFragment.this.IX() && HistoryFragment.this.dpF != null) {
                    HistoryFragment.this.dpF.dismiss();
                }
            }

            @Override // com.ximalaya.ting.android.host.util.c.d.a
            public void onError(int i2, String str) {
                PlayNoCopyRightDialog playNoCopyRightDialog;
                if (HistoryFragment.this.IX()) {
                    if (i2 == 702 || i2 == 924) {
                        HistoryModel historyModel2 = historyModel;
                        if (historyModel2 != null && historyModel2.getTrack() != null) {
                            playNoCopyRightDialog = PlayNoCopyRightDialog.c(historyModel.getTrack().getDataId(), historyModel.getTrack().getRecSrc(), historyModel.getTrack().getRecTrack());
                        } else {
                            playNoCopyRightDialog = new PlayNoCopyRightDialog();
                        }
                        android.support.v4.app.j jVarFa = HistoryFragment.this.fa();
                        String str2 = PlayNoCopyRightDialog.TAG;
                        org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_0, this, playNoCopyRightDialog, jVarFa, str2);
                        try {
                            playNoCopyRightDialog.a(jVarFa, str2);
                            PluginAgent.aspectOf().afterDFShow(aVarA2);
                        } catch (Throwable th2) {
                            PluginAgent.aspectOf().afterDFShow(aVarA2);
                            throw th2;
                        }
                    } else {
                        com.ximalaya.ting.android.framework.g.g.fz(str);
                    }
                    if (HistoryFragment.this.dpF != null) {
                        HistoryFragment.this.dpF.dismiss();
                    }
                }
            }
        });
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new com.ximalaya.ting.lite.main.history.c(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        jQ(com.ximalaya.ting.android.a.a.e.host_no_content);
        gf("没有收听过节目");
        return false;
    }

    class b implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HistoryFragment.java", b.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.history.HistoryFragment$TitleBackClickListener", "android.view.View", "v", "", "void"), 586);
        }

        b() {
        }

        static final void a(b bVar, View view, org.a.a.a aVar) {
            HistoryFragment.this.ID();
            if (HistoryFragment.this.dpC) {
                HistoryFragment historyFragment = HistoryFragment.this;
                historyFragment.K(historyFragment.IU(), 2);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    class c implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HistoryFragment.java", c.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.history.HistoryFragment$TitleClearClickListener", "android.view.View", "v", "", "void"), 598);
        }

        c() {
        }

        static final void a(c cVar, View view, org.a.a.a aVar) {
            if (HistoryFragment.this.dpE == null || HistoryFragment.this.dpE.getCount() != 0) {
                new com.ximalaya.ting.android.framework.view.dialog.a(HistoryFragment.this.eY()).jz(com.ximalaya.ting.android.a.a.i.main_confirm_clean_history).a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.history.HistoryFragment.c.1
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        if (HistoryFragment.this.dpE != null) {
                            HistoryFragment.this.dpE.clear();
                        }
                        com.ximalaya.ting.android.routeservice.service.c.a aVar2 = (com.ximalaya.ting.android.routeservice.service.c.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.a.class);
                        if (aVar2 != null) {
                            aVar2.ek(true);
                        }
                    }
                }).Ld();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.history.HistoryFragment$4, reason: invalid class name */
    class AnonymousClass4 implements g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HistoryFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.history.HistoryFragment$4", "android.view.View", "v", "", "void"), 624);
        }

        AnonymousClass4() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if (HistoryFragment.this.bGW == null || HistoryFragment.this.bGW.getRefreshableView() == 0) {
                return;
            }
            ((ListView) HistoryFragment.this.bGW.getRefreshableView()).setSelection(0);
        }

        @Override // com.ximalaya.ting.android.host.b.g.a
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.lite.main.history.b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (Nz() != null) {
            Nz().a(this.dhn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(HistoryFragment historyFragment, HistoryModel historyModel) {
        if (historyModel == null || historyFragment == null) {
            return;
        }
        if (historyModel.isRadio) {
            Radio radio = historyModel.getRadio();
            if (radio == null) {
                return;
            }
            if (radio.isActivityLive()) {
                com.ximalaya.ting.android.host.util.c.d.a(historyFragment.eY(), radio, false, (View) null);
                return;
            } else {
                com.ximalaya.ting.android.host.util.c.d.b((Context) historyFragment.eY(), radio, false, (View) null);
                return;
            }
        }
        Track track = historyModel.getTrack();
        if (track == null || track.getDataId() <= 0) {
            return;
        }
        if (!TextUtils.isEmpty(track.getKind()) && PlayableModel.KIND_LIVE_FLV.equalsIgnoreCase(track.getKind())) {
            com.ximalaya.ting.android.host.util.c.d.a(historyFragment.eY(), track.getLiveRoomId());
            return;
        }
        if (!track.isPayTrack() || com.ximalaya.ting.android.host.manager.a.c.SI()) {
            if (track.getDataId() > 0 && track.getLastPlayedMills() > 0) {
                com.ximalaya.ting.android.opensdk.player.a.eS(historyFragment.mContext).h(track.getDataId(), track.getLastPlayedMills());
            }
            com.ximalaya.ting.android.host.util.c.d.a(historyFragment.mContext, true, track, (com.ximalaya.ting.android.host.util.c.d.a) null, false);
        }
    }
}
