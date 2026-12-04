package com.ximalaya.ting.lite.main.download;

import android.annotation.SuppressLint;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadedAlbumListFragment extends BaseFragment2 implements IDownloadTaskCallback {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ListView TK;
    private boolean deF;
    private View dmN;
    private LottieAnimationView dmO;
    private TextView dmP;
    private TextView dmQ;
    private DownloadAlbumAdapter dmR;
    private DataSetObserver dmS;
    private long dmT;
    private long dmU;
    private boolean dmw;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DownloadedAlbumListFragment.java", DownloadedAlbumListFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_5);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDownloadProgress(BaseDownloadTask baseDownloadTask) {
    }

    public DownloadedAlbumListFragment() {
        super(true, null);
        this.dmS = new DataSetObserver() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                DownloadedAlbumListFragment.this.awi();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                DownloadedAlbumListFragment.this.awi();
            }
        };
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("我的下载");
        this.TK = (ListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        avC();
        this.dmR = new DownloadAlbumAdapter((MainActivity) this.mActivity, new ArrayList());
        this.dmR.registerDataSetObserver(this.dmS);
        this.TK.setAdapter((ListAdapter) this.dmR);
        this.TK.setDividerHeight(0);
        this.TK.setOnItemClickListener(new AnonymousClass2());
        awC();
        if (getArguments() != null) {
            this.dmw = getArguments().getBoolean("play_first", false);
        }
        avN();
        awi();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment$2, reason: invalid class name */
    class AnonymousClass2 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DownloadedAlbumListFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment$2", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 111);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            int headerViewsCount;
            com.ximalaya.ting.android.downloadservice.a downLoadedAlbum;
            if (!com.ximalaya.ting.android.framework.g.q.KC().cV(view) || (headerViewsCount = i - DownloadedAlbumListFragment.this.TK.getHeaderViewsCount()) < 0) {
                return;
            }
            Object item = DownloadedAlbumListFragment.this.dmR.getItem(headerViewsCount);
            if (!(item instanceof AlbumM) || (downLoadedAlbum = ((AlbumM) item).getDownLoadedAlbum()) == null) {
                return;
            }
            DownloadedAlbumListFragment.this.F(DownloadedAlbumDetailFragment.a(downLoadedAlbum.getAlbum(), downLoadedAlbum.isPaid(), downLoadedAlbum.HM()));
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new k(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void avC() {
        if (this.TK == null) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        int i = com.ximalaya.ting.android.a.a.h.main_layout_downloading;
        ListView listView = this.TK;
        this.dmN = (View) com.ximalaya.a.c.Hm().a(new m(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), listView, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), listView, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dmO = (LottieAnimationView) this.dmN.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_downloading);
        this.dmO.setAnimation("lottie/download/downloading.json");
        this.dmO.aQ(true);
        this.dmP = (TextView) this.dmN.findViewById(com.ximalaya.ting.android.a.a.f.main_downloading_count);
        this.dmN.setVisibility(8);
        this.dmN.setOnClickListener(new AnonymousClass3());
        this.dmQ = new TextView(this.mContext);
        int iD = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 5.0f);
        this.dmQ.setGravity(8388611);
        this.dmQ.setTextColor(android.support.v4.content.a.m(this.mContext, com.ximalaya.ting.android.a.a.c.main_color_999999));
        this.dmQ.setTextSize(2, 12.0f);
        this.dmQ.setPadding(iD * 3, iD, 0, iD);
        View view = new View(this.mContext);
        view.setBackgroundColor(android.support.v4.content.a.m(this.mContext, com.ximalaya.ting.android.a.a.c.main_color_eaeaea));
        LinearLayout linearLayout = new LinearLayout(this.mContext);
        linearLayout.setOrientation(1);
        linearLayout.addView(this.dmN, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(this.dmQ, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 0.5f)));
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        this.TK.addHeaderView(linearLayout, null, false);
    }

    static final View a(DownloadedAlbumListFragment downloadedAlbumListFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DownloadedAlbumListFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment$3", "android.view.View", "v", "", "void"), 158);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            DownloadedAlbumListFragment.this.F(new DownloadingFragment());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void avN() {
        if (this.dmN == null || this.dmP == null) {
            return;
        }
        int size = com.ximalaya.ting.android.host.util.p.getDownloadService().getUnfinishedTasks().size();
        if (size > 0) {
            this.dmN.setVisibility(0);
            this.dmP.setText(size + "");
            if (com.ximalaya.ting.android.host.util.p.getDownloadService().getAllDownloadingTask().size() > 0) {
                if (this.dmO.isAnimating()) {
                    return;
                }
                this.dmO.rl();
                return;
            }
            awB();
            return;
        }
        awB();
        this.dmN.setVisibility(8);
    }

    private void awB() {
        LottieAnimationView lottieAnimationView = this.dmO;
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.rn();
        this.dmO.setFrame(35);
    }

    private void awC() {
        if (IS() != null) {
            ImageView imageView = (ImageView) IS().findViewById(com.ximalaya.ting.android.a.a.f.image_no_content);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.width = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 250.0f);
            layoutParams.height = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 250.0f);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setLayoutParams(layoutParams);
        }
    }

    @SuppressLint({"StaticFieldLeak"})
    public void awi() {
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, Void>() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                DownloadedAlbumListFragment.this.dmU = com.ximalaya.ting.android.host.util.p.getDownloadService().getDownloadedFileSize();
                String strJP = com.ximalaya.ting.android.host.util.p.ZA().JP();
                DownloadedAlbumListFragment.this.dmT = com.ximalaya.ting.android.host.util.a.d.jF(strJP);
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r2) {
                DownloadedAlbumListFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment.4.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        DownloadedAlbumListFragment.this.awj();
                    }
                });
            }
        }.o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awj() {
        if (this.dmQ == null) {
            return;
        }
        this.dmQ.setText("已占用" + x.j(this.dmU) + "/可用空间" + x.j(this.dmT));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aL(final List<com.ximalaya.ting.android.downloadservice.a> list) {
        this.deF = false;
        if (IX()) {
            a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumListFragment.5
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    if (!com.ximalaya.ting.android.host.util.p.getDownloadService().isFetchDataBase()) {
                        DownloadedAlbumListFragment.this.a(BaseFragment.a.OK);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (com.ximalaya.ting.android.downloadservice.a aVar : list) {
                        if (aVar.getAlbum() != null) {
                            AlbumM albumM = new AlbumM();
                            albumM.setIncludeTrackCount(aVar.HL());
                            albumM.setAlbumTitle(aVar.getAlbum().getAlbumTitle());
                            albumM.setCoverUrlMiddle(aVar.getAlbum().getValidCover());
                            albumM.setDownLoadedAlbum(aVar);
                            arrayList.add(albumM);
                        }
                    }
                    if (DownloadedAlbumListFragment.this.dmR != null) {
                        if (arrayList.size() > 0) {
                            DownloadedAlbumListFragment.this.dmR.clear();
                            DownloadedAlbumListFragment.this.dmR.J(arrayList);
                            DownloadedAlbumListFragment.this.dmR.notifyDataSetChanged();
                        } else {
                            if (!com.ximalaya.ting.android.host.util.p.getDownloadService().isFetchDataBase()) {
                                DownloadedAlbumListFragment.this.a(BaseFragment.a.NOCONTENT);
                            }
                            DownloadedAlbumListFragment.this.dmR.clear();
                        }
                    }
                }
            });
        }
    }

    private static class a extends com.ximalaya.ting.android.opensdk.util.j<Void, Void, List<com.ximalaya.ting.android.downloadservice.a>> {
        private WeakReference<DownloadedAlbumListFragment> dmY;

        a(DownloadedAlbumListFragment downloadedAlbumListFragment) {
            this.dmY = new WeakReference<>(downloadedAlbumListFragment);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<com.ximalaya.ting.android.downloadservice.a> doInBackground(Void... voidArr) {
            if (this.dmY.get() == null) {
                return null;
            }
            return com.ximalaya.ting.android.host.util.p.getDownloadService().getDownLoadedAlbumList();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(List<com.ximalaya.ting.android.downloadservice.a> list) {
            DownloadedAlbumListFragment downloadedAlbumListFragment = this.dmY.get();
            if (downloadedAlbumListFragment == null) {
                return;
            }
            downloadedAlbumListFragment.aL(list);
            if (!downloadedAlbumListFragment.dmw || com.ximalaya.ting.android.host.util.a.l.c(list)) {
                return;
            }
            downloadedAlbumListFragment.dmw = false;
            com.ximalaya.ting.android.downloadservice.a aVar = list.get(0);
            if (aVar == null) {
                return;
            }
            DownloadedAlbumDetailFragment downloadedAlbumDetailFragmentA = DownloadedAlbumDetailFragment.a(aVar.getAlbum(), aVar.isPaid(), aVar.HM());
            Bundle arguments = downloadedAlbumDetailFragmentA.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putBoolean("play_first", true);
            downloadedAlbumDetailFragmentA.setArguments(arguments);
            downloadedAlbumListFragment.F(downloadedAlbumDetailFragmentA);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        DownloadAlbumAdapter downloadAlbumAdapter;
        avN();
        awi();
        if (this.deF) {
            return;
        }
        if (IX() && (downloadAlbumAdapter = this.dmR) != null && downloadAlbumAdapter.getCount() == 0) {
            a(BaseFragment.a.LOADING);
        }
        this.deF = true;
        new a(this).o(new Void[0]);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_list_no_title_no_refresh;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this);
        loadData();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this);
            loadData();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.host.util.p.getDownloadService().unRegisterDownloadCallback(this);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        DataSetObserver dataSetObserver;
        com.ximalaya.ting.android.host.util.p.getDownloadService().unRegisterDownloadCallback(this);
        DownloadAlbumAdapter downloadAlbumAdapter = this.dmR;
        if (downloadAlbumAdapter != null && (dataSetObserver = this.dmS) != null) {
            downloadAlbumAdapter.unregisterDataSetObserver(dataSetObserver);
        }
        super.onDestroyView();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onCancel(BaseDownloadTask baseDownloadTask) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onComplete(BaseDownloadTask baseDownloadTask) {
        loadData();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onUpdateTrack(BaseDownloadTask baseDownloadTask) {
        loadData();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onStartNewTask(BaseDownloadTask baseDownloadTask) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onError(BaseDownloadTask baseDownloadTask) {
        avN();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDelete() {
        loadData();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        gf("没有下载的专辑");
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }
}
