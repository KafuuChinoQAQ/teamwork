package com.ximalaya.ting.lite.main.download;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadingFragment extends BaseFragment2 implements View.OnClickListener, AdapterView.OnItemClickListener {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private ListView TK;
    private TextView bIr;
    private ProgressBar bzi;
    private boolean dhj;
    private TextView dmQ;
    private long dmT;
    private long dmU;
    private DownloadingTaskAdapter dnE;
    private View dnF;
    private TextView dnG;
    private TextView dnH;
    private View dnI;
    private ProgressDialog dnJ;
    private final IDownloadTaskCallback dnK;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DownloadingFragment.java", DownloadingFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.STARTDOWNLOAD_9);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.download.DownloadingFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 271);
        aJs = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.DownloadingFragment", "android.view.View", "v", "", "void"), 335);
    }

    public DownloadingFragment() {
        super(true, null);
        this.dnK = new IDownloadTaskCallback() { // from class: com.ximalaya.ting.lite.main.download.DownloadingFragment.1
            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
            public void onUpdateTrack(BaseDownloadTask baseDownloadTask) {
                if (DownloadingFragment.this.dnE != null) {
                    DownloadingFragment.this.dnE.notifyDataSetChanged();
                }
                DownloadingFragment.this.awL();
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
            public void onDownloadProgress(BaseDownloadTask baseDownloadTask) {
                if (!DownloadingFragment.this.IX() || baseDownloadTask == null) {
                    return;
                }
                DownloadingFragment.this.dnE.a(DownloadingFragment.this.TK, baseDownloadTask);
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
            public void onComplete(BaseDownloadTask baseDownloadTask) {
                if (baseDownloadTask == null) {
                    return;
                }
                DownloadingFragment.this.dnE.bf(baseDownloadTask);
                if (com.ximalaya.ting.android.host.util.p.getDownloadService().getUnfinishedTasks().size() != 0) {
                    DownloadingFragment.this.awL();
                } else {
                    DownloadingFragment.this.a(BaseFragment.a.NOCONTENT);
                }
                DownloadingFragment.this.dnE.notifyDataSetChanged();
                DownloadingFragment.this.awM();
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
            public void onCancel(BaseDownloadTask baseDownloadTask) {
                if (baseDownloadTask == null) {
                    return;
                }
                DownloadingFragment.this.dnE.bf(baseDownloadTask);
                if (com.ximalaya.ting.android.host.util.p.getDownloadService().getUnfinishedTasks().size() != 0) {
                    DownloadingFragment.this.awL();
                } else {
                    DownloadingFragment.this.a(BaseFragment.a.NOCONTENT);
                }
                DownloadingFragment.this.dnE.notifyDataSetChanged();
                DownloadingFragment.this.awM();
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
            public void onStartNewTask(BaseDownloadTask baseDownloadTask) {
                if (baseDownloadTask == null || DownloadingFragment.this.dnE.getListData() == null) {
                    return;
                }
                DownloadingFragment.this.dnE.getListData().add(baseDownloadTask);
                if (com.ximalaya.ting.android.host.util.p.getDownloadService().getUnfinishedTasks().size() > 0) {
                    DownloadingFragment.this.awL();
                }
                DownloadingFragment.this.dnE.notifyDataSetChanged();
                DownloadingFragment.this.awM();
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
            public void onError(BaseDownloadTask baseDownloadTask) {
                if (DownloadingFragment.this.dnE != null) {
                    DownloadingFragment.this.dnE.notifyDataSetChanged();
                }
                DownloadingFragment.this.awL();
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
            public void onDelete() {
                if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                    Log.d("DownloadingFragment", "onDelete");
                }
            }
        };
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.bIr = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_title);
        this.bIr.setText(b(com.ximalaya.ting.android.a.a.i.main_downloading, 0));
        this.bzi = (ProgressBar) findViewById(com.ximalaya.ting.android.a.a.f.main_load_progress);
        this.dmQ = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_progress_tv);
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.DownloadingFragment.2
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                DownloadingFragment.this.awi();
            }
        });
        findViewById(com.ximalaya.ting.android.a.a.f.main_back_btn).setOnClickListener(this);
        this.TK = (ListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.TK.setDividerHeight(0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(eY());
        int i = com.ximalaya.ting.android.a.a.h.main_view_downloading_head;
        this.dnI = (View) com.ximalaya.a.c.Hm().a(new p(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), null, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dnI.setLayoutParams(new AbsListView.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(eY(), 55.0f)));
        this.dnH = (TextView) this.dnI.findViewById(com.ximalaya.ting.android.a.a.f.main_batch_pause);
        this.dnG = (TextView) this.dnI.findViewById(com.ximalaya.ting.android.a.a.f.main_batch_resume);
        this.dnF = this.dnI.findViewById(com.ximalaya.ting.android.a.a.f.main_clear_all);
        this.dnH.setOnClickListener(this);
        this.dnG.setOnClickListener(this);
        this.dnF.setOnClickListener(this);
        AutoTraceHelper.d(this.dnH, "");
        AutoTraceHelper.d(this.dnG, "");
        AutoTraceHelper.d(this.dnF, "");
        this.TK.addHeaderView(this.dnI);
        this.dnE = new DownloadingTaskAdapter(this.mActivity, null);
        this.TK.setAdapter((ListAdapter) this.dnE);
        this.TK.setOnItemClickListener(this);
        this.dnJ = com.ximalaya.ting.android.host.util.a.l.aD(eY(), "正在刪除所有未完成的任务");
    }

    static final View a(DownloadingFragment downloadingFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        Jl();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38251;
        super.IJ();
        awi();
        Jl();
        com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this.dnK);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.host.util.p.getDownloadService().unRegisterDownloadCallback(this.dnK);
    }

    private static class a extends com.ximalaya.ting.android.opensdk.util.j<Void, Void, List<BaseDownloadTask>> {
        private WeakReference<DownloadingFragment> dmY;

        a(DownloadingFragment downloadingFragment) {
            this.dmY = new WeakReference<>(downloadingFragment);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<BaseDownloadTask> doInBackground(Void... voidArr) {
            return com.ximalaya.ting.android.host.util.p.getDownloadService().getUnfinishedTasks();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(final List<BaseDownloadTask> list) {
            DownloadingFragment downloadingFragment = this.dmY.get();
            if (downloadingFragment == null) {
                return;
            }
            downloadingFragment.dhj = false;
            if (downloadingFragment.IX()) {
                downloadingFragment.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.DownloadingFragment.a.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        DownloadingFragment downloadingFragment2 = (DownloadingFragment) a.this.dmY.get();
                        if (downloadingFragment2 == null) {
                            return;
                        }
                        List list2 = list;
                        if (list2 == null || list2.size() == 0) {
                            downloadingFragment2.dnE.clear();
                            downloadingFragment2.dnE.notifyDataSetChanged();
                            downloadingFragment2.a(BaseFragment.a.NOCONTENT);
                        } else {
                            downloadingFragment2.dnE.clear();
                            downloadingFragment2.dnE.J(list);
                            downloadingFragment2.dnE.notifyDataSetChanged();
                            downloadingFragment2.a(BaseFragment.a.OK);
                        }
                    }
                });
            }
        }
    }

    public void Jl() {
        if (this.dhj) {
            return;
        }
        this.dhj = true;
        a(BaseFragment.a.LOADING);
        new a(this).o(new Void[0]);
    }

    static final void a(DownloadingFragment downloadingFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int headerViewsCount = i - downloadingFragment.TK.getHeaderViewsCount();
            if (downloadingFragment.dnE.getCount() == 0 || headerViewsCount < 0 || headerViewsCount >= downloadingFragment.dnE.getCount()) {
                return;
            }
            BaseDownloadTask baseDownloadTask = (BaseDownloadTask) downloadingFragment.dnE.getItem(headerViewsCount);
            if (baseDownloadTask.getDownloadStatus() == 1) {
                com.ximalaya.ting.android.host.util.p.getDownloadService().pauseTask(baseDownloadTask);
            } else if (baseDownloadTask.getDownloadStatus() == 2) {
                com.ximalaya.ting.android.host.util.p.getDownloadService().resumeTask(baseDownloadTask);
                baseDownloadTask.setStartTime("" + System.currentTimeMillis());
            } else if (baseDownloadTask.getDownloadStatus() == 0) {
                com.ximalaya.ting.android.host.util.p.getDownloadService().priorityTask(baseDownloadTask);
            } else if (baseDownloadTask.getDownloadStatus() == 3) {
                com.ximalaya.ting.android.host.util.p.getDownloadService().resumeTask(baseDownloadTask);
            }
            downloadingFragment.dnE.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new q(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_downloading;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awL() {
        if (eY() == null) {
            return;
        }
        if (com.ximalaya.ting.android.host.util.p.getDownloadService().hasUnFinishDownload()) {
            this.dnH.setVisibility(0);
            this.dnG.setVisibility(8);
        } else {
            this.dnH.setVisibility(8);
            this.dnG.setVisibility(0);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void a(BaseFragment.a aVar) {
        if (aVar == BaseFragment.a.OK) {
            this.dnI.setVisibility(0);
            awL();
        } else {
            this.dnI.setVisibility(8);
        }
        awM();
        super.a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awM() {
        if (this.dnE == null) {
            return;
        }
        this.bIr.setText(b(com.ximalaya.ting.android.a.a.i.main_downloading, Integer.valueOf(this.dnE.getCount())));
    }

    static final void a(DownloadingFragment downloadingFragment, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_back_btn) {
            downloadingFragment.ID();
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_batch_pause) {
            com.ximalaya.ting.android.host.util.p.getDownloadService().pauseAllTask(true, false);
            downloadingFragment.dnE.notifyDataSetChanged();
            downloadingFragment.awL();
        } else if (id == com.ximalaya.ting.android.a.a.f.main_batch_resume) {
            com.ximalaya.ting.android.host.util.p.getDownloadService().resumeAllTask();
            downloadingFragment.dnE.notifyDataSetChanged();
            downloadingFragment.awL();
        } else if (id == com.ximalaya.ting.android.a.a.f.main_clear_all) {
            new com.ximalaya.ting.android.framework.view.dialog.a(downloadingFragment.eY()).D("确定清空所有正在下载的任务？").a(downloadingFragment.new AnonymousClass4()).b(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.download.DownloadingFragment.3
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                }
            }).Ld();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new r(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.download.DownloadingFragment$4, reason: invalid class name */
    class AnonymousClass4 implements com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DownloadingFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.ProgressDialog", "", "", "", "void"), 352);
        }

        AnonymousClass4() {
        }

        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
        public void Li() {
            ProgressDialog progressDialog = DownloadingFragment.this.dnJ;
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, progressDialog);
            try {
                progressDialog.show();
                PluginAgent.aspectOf().afterDialogShow(aVarA);
                com.ximalaya.ting.android.host.util.p.getDownloadService().deleteAllDownloadingTask(new com.ximalaya.ting.android.opensdk.util.g<Integer>() { // from class: com.ximalaya.ting.lite.main.download.DownloadingFragment.4.1
                    @Override // com.ximalaya.ting.android.opensdk.util.g
                    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
                    public void onResult(Integer num) {
                        if (num == null || num.intValue() <= 0) {
                            return;
                        }
                        com.ximalaya.ting.android.host.manager.p.a.Xs().post(new Runnable() { // from class: com.ximalaya.ting.lite.main.download.DownloadingFragment.4.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DownloadingFragment.this.dnJ.dismiss();
                                DownloadingFragment.this.dnE.clear();
                                DownloadingFragment.this.dnE.notifyDataSetChanged();
                                DownloadingFragment.this.a(BaseFragment.a.NOCONTENT);
                            }
                        });
                    }
                });
            } catch (Throwable th) {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
                throw th;
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        gg("下载节目到本地，随时随地离线收听");
        return false;
    }

    public void awi() {
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, Void>() { // from class: com.ximalaya.ting.lite.main.download.DownloadingFragment.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                DownloadingFragment.this.dmU = com.ximalaya.ting.android.host.util.p.getDownloadService().getDownloadedFileSize();
                String strJP = com.ximalaya.ting.android.host.util.p.ZA().JP();
                DownloadingFragment.this.dmT = com.ximalaya.ting.android.host.util.a.d.jF(strJP);
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r2) {
                DownloadingFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.DownloadingFragment.5.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        DownloadingFragment.this.awj();
                    }
                });
            }
        }.o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awj() {
        String str = "已占用" + x.j(this.dmU) + "/可用空间" + x.j(this.dmT);
        this.bzi.setProgress((int) ((this.dmU * 100.0f) / this.dmT));
        this.dmQ.setText(str);
    }
}
