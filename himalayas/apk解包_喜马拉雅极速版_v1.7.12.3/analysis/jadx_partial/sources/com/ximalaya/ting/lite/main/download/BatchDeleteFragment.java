package com.ximalaya.ting.lite.main.download;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BatchDeleteFragment extends BaseFragment2 implements View.OnClickListener, AdapterView.OnItemClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private RefreshLoadMoreListView bGW;
    private DownloadedTrackAdapter dlF;
    private View dlG;
    private ProgressBar dlH;
    private TextView dlI;
    private TextView dlJ;
    private TextView dlK;
    private View dlL;
    private TextView dlM;
    private LinearLayout dlN;
    private TextView dlO;
    private TextView dlP;
    private List<Track> dlQ;
    private long dlR;
    private long dlS;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BatchDeleteFragment.java", BatchDeleteFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.download.BatchDeleteFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.APK_VERSION_ERROR);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.BatchDeleteFragment", "android.view.View", "v", "", "void"), 256);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    public BatchDeleteFragment() {
        super(true, 1, null);
    }

    public static BatchDeleteFragment k(ArrayList<Track> arrayList) {
        BatchDeleteFragment batchDeleteFragment = new BatchDeleteFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_LIST, arrayList);
        batchDeleteFragment.setArguments(bundle);
        return batchDeleteFragment;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_top_layout;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("批量删除");
        Om();
        atZ();
    }

    private void avj() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dlQ = arguments.getParcelableArrayList(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_LIST);
        }
    }

    private void Om() {
        this.dlG = findViewById(com.ximalaya.ting.android.a.a.f.main_rl_select_control_layout);
        this.dlH = (ProgressBar) findViewById(com.ximalaya.ting.android.a.a.f.main_load_progress);
        this.dlI = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_top_size_tip);
        this.dlJ = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_select_all);
        this.dlK = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_select_listened);
        this.dlM = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_cancel_select);
        this.dlL = findViewById(com.ximalaya.ting.android.a.a.f.main_rl_bottom_control_layout);
        this.dlN = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_batch_delate);
        this.dlO = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_batch_delete_track);
        this.dlP = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_bottom_size_tip);
        this.dlJ.setOnClickListener(this);
        this.dlK.setOnClickListener(this);
        this.dlM.setOnClickListener(this);
        this.dlN.setOnClickListener(this);
        AutoTraceHelper.d(this.dlJ, "");
        AutoTraceHelper.d(this.dlK, "");
        AutoTraceHelper.d(this.dlM, "");
        AutoTraceHelper.d(this.dlN, "");
    }

    private void atZ() {
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.bGW.setMode(PullToRefreshBase.Mode.DISABLED);
        this.bGW.setOnItemClickListener(this);
        this.dlF = new DownloadedTrackAdapter(this.mActivity, this.dlQ, false);
        this.dlF.setTrackType(6);
        this.bGW.setAdapter(this.dlF);
        this.dlF.fY(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        DownloadedTrackAdapter downloadedTrackAdapter;
        if (IX() && (downloadedTrackAdapter = this.dlF) != null && downloadedTrackAdapter.getCount() == 0) {
            a(BaseFragment.a.LOADING);
        }
        awh();
    }

    private void awh() {
        avj();
        setDataForView(this.dlQ);
    }

    private void setDataForView(final List<Track> list) {
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.BatchDeleteFragment.1
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                if (com.ximalaya.ting.android.host.util.a.l.c(list)) {
                    BatchDeleteFragment.this.a(BaseFragment.a.NOCONTENT);
                } else {
                    BatchDeleteFragment.this.a(BaseFragment.a.OK);
                    if (BatchDeleteFragment.this.dlF != null) {
                        BatchDeleteFragment.this.dlF.clear();
                        BatchDeleteFragment.this.dlF.J(list);
                    }
                }
                BatchDeleteFragment.this.awi();
                BatchDeleteFragment.this.awk();
                BatchDeleteFragment.this.awn();
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_batch_delete;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        awi();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(BatchDeleteFragment batchDeleteFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        Track track;
        int headerViewsCount = i - ((ListView) batchDeleteFragment.bGW.getRefreshableView()).getHeaderViewsCount();
        DownloadedTrackAdapter downloadedTrackAdapter = batchDeleteFragment.dlF;
        if (downloadedTrackAdapter == null || headerViewsCount < 0 || downloadedTrackAdapter.getCount() <= headerViewsCount || (track = (Track) batchDeleteFragment.dlF.getItem(headerViewsCount)) == null || !batchDeleteFragment.dlF.awG()) {
            return;
        }
        if (track.isChecked()) {
            track.setChecked(false);
            if (batchDeleteFragment.dlF.awH()) {
                batchDeleteFragment.dlF.fZ(false);
                batchDeleteFragment.dlJ.setCompoundDrawablesWithIntrinsicBounds(android.support.v4.content.a.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
            } else if (batchDeleteFragment.dlF.awI()) {
                if (batchDeleteFragment.dlF.ad(track)) {
                    batchDeleteFragment.dlF.ga(false);
                    batchDeleteFragment.dlK.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
                }
            } else if (batchDeleteFragment.dlF.awK()) {
                batchDeleteFragment.dlF.ga(true);
                batchDeleteFragment.dlK.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_check_delete), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        } else {
            track.setChecked(true);
            if (batchDeleteFragment.a(batchDeleteFragment.dlF)) {
                batchDeleteFragment.dlF.ga(false);
                batchDeleteFragment.dlK.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
                batchDeleteFragment.dlF.fZ(true);
                batchDeleteFragment.dlJ.setCompoundDrawablesWithIntrinsicBounds(android.support.v4.content.a.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_check_delete), (Drawable) null, (Drawable) null, (Drawable) null);
            } else if (batchDeleteFragment.dlF.awK()) {
                batchDeleteFragment.dlF.ga(true);
                batchDeleteFragment.dlK.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_check_delete), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                batchDeleteFragment.dlF.ga(false);
                batchDeleteFragment.dlK.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
        batchDeleteFragment.awm();
        batchDeleteFragment.awn();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new a(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    static final void a(BatchDeleteFragment batchDeleteFragment, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_tv_select_all) {
            new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("下载批量删除页").setSrcModule("topTool").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("全选").statIting("lite-event", "pageClick");
            if (batchDeleteFragment.dlF.awH()) {
                batchDeleteFragment.dlF.s(false, true);
                batchDeleteFragment.dlJ.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                batchDeleteFragment.dlF.t(false, false);
                batchDeleteFragment.dlK.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
                batchDeleteFragment.dlF.s(true, true);
                batchDeleteFragment.dlJ.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_check_delete), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            batchDeleteFragment.awn();
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_tv_select_listened) {
            new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("下载批量删除页").setSrcModule("topTool").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("选择已听").statIting("lite-event", "pageClick");
            if (batchDeleteFragment.dlF.awJ()) {
                if (batchDeleteFragment.dlF.awI()) {
                    batchDeleteFragment.dlF.t(false, true);
                    batchDeleteFragment.dlK.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
                } else {
                    batchDeleteFragment.dlF.s(false, false);
                    batchDeleteFragment.dlJ.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
                    batchDeleteFragment.dlF.t(true, true);
                    batchDeleteFragment.dlK.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(batchDeleteFragment.mContext, com.ximalaya.ting.android.a.a.e.main_check_delete), (Drawable) null, (Drawable) null, (Drawable) null);
                }
                batchDeleteFragment.awn();
                return;
            }
            com.ximalaya.ting.android.framework.g.g.eQ("暂无已听完的声音，赶紧去收听吧。");
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_tv_cancel_select) {
            batchDeleteFragment.awl();
        } else if (id == com.ximalaya.ting.android.a.a.f.main_ll_batch_delate) {
            new com.ximalaya.ting.android.framework.view.dialog.a(batchDeleteFragment.eY()).D("确定删除已选声音？").a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.download.BatchDeleteFragment.3
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    if (BatchDeleteFragment.this.dlF.getListData() != null) {
                        Iterator<Track> it = BatchDeleteFragment.this.dlF.getListData().iterator();
                        ArrayList arrayList = new ArrayList();
                        while (it.hasNext()) {
                            Track next = it.next();
                            if (next.isChecked()) {
                                arrayList.add(next);
                                it.remove();
                            }
                        }
                        if (arrayList.size() > 0) {
                            com.ximalaya.ting.android.host.util.p.getDownloadService().deleteDownloadedTasks(arrayList);
                        }
                        BatchDeleteFragment.this.awm();
                        BatchDeleteFragment.this.awl();
                        BatchDeleteFragment.this.awi();
                    }
                }
            }).b(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.download.BatchDeleteFragment.2
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                }
            }).Ld();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @SuppressLint({"StaticFieldLeak"})
    public void awi() {
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, Void>() { // from class: com.ximalaya.ting.lite.main.download.BatchDeleteFragment.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                BatchDeleteFragment.this.dlS = com.ximalaya.ting.android.host.util.p.getDownloadService().getDownloadedFileSize();
                BatchDeleteFragment.this.dlR = com.ximalaya.ting.android.host.util.a.d.jF(com.ximalaya.ting.android.host.util.p.ZA().JP());
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r2) {
                BatchDeleteFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.BatchDeleteFragment.4.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        BatchDeleteFragment.this.awj();
                    }
                });
            }
        }.o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awj() {
        String str = "已占用" + x.j(this.dlS) + "/可用空间" + x.j(this.dlR);
        this.dlH.setProgress((int) ((this.dlS * 100.0f) / this.dlR));
        this.dlI.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awk() {
        if (this.dlG == null || this.dlL == null) {
            return;
        }
        DownloadedTrackAdapter downloadedTrackAdapter = this.dlF;
        if (downloadedTrackAdapter != null && downloadedTrackAdapter.getCount() > 0) {
            this.dlG.setVisibility(0);
            this.dlL.setVisibility(0);
        } else {
            this.dlG.setVisibility(8);
            this.dlL.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awl() {
        if (this.dlF.awH()) {
            this.dlJ.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
            this.dlF.s(false, true);
        } else if (this.dlF.awI()) {
            this.dlK.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_uncheck_delete), (Drawable) null, (Drawable) null, (Drawable) null);
            this.dlF.t(false, true);
        } else {
            this.dlF.s(false, true);
        }
        awn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awm() {
        DownloadedTrackAdapter downloadedTrackAdapter = this.dlF;
        if (downloadedTrackAdapter != null) {
            downloadedTrackAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awn() {
        int i;
        int downloadSize;
        int duration;
        if (this.dlP != null) {
            List<Track> listData = this.dlF.getListData();
            if (com.ximalaya.ting.android.host.util.a.l.c(listData)) {
                i = 0;
                downloadSize = 0;
                duration = 0;
            } else {
                i = 0;
                downloadSize = 0;
                duration = 0;
                for (Track track : listData) {
                    if (track.isChecked()) {
                        i++;
                        downloadSize = (int) (((long) downloadSize) + track.getDownloadSize());
                        duration += track.getDuration();
                    }
                }
            }
            this.dlP.setText("已选" + i + "首声音  " + x.j(downloadSize) + " 共" + bE(duration));
            if (this.dlO != null) {
                if (i > 0) {
                    this.dlN.setEnabled(true);
                    this.dlO.setEnabled(true);
                } else {
                    this.dlN.setEnabled(false);
                    this.dlO.setEnabled(false);
                }
            }
        }
    }

    private boolean a(DownloadedTrackAdapter downloadedTrackAdapter) {
        Iterator<Track> it = downloadedTrackAdapter.getListData().iterator();
        while (it.hasNext()) {
            if (!it.next().isChecked()) {
                return false;
            }
        }
        return true;
    }

    private String bE(long j) {
        int i = (int) (j / 60);
        if (i > 999) {
            return (i / 60) + "小时" + (i % 60) + "分钟";
        }
        return i + "分钟";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        DownloadedTrackAdapter downloadedTrackAdapter = this.dlF;
        if (downloadedTrackAdapter != null) {
            downloadedTrackAdapter.s(false, false);
        }
        super.onDestroyView();
    }
}
