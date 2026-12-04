package com.ximalaya.ting.lite.main.download;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.astuetz.PagerSlidingTabStrip;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadedAlbumDetailFragment extends BaseFragment2 implements ViewPager.e, View.OnClickListener, IDownloadTaskCallback {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private TextView bIr;
    private long ddL;
    private boolean dhj;
    private AlbumM djO;
    private TextView dkW;
    private TextView dmA;
    private TextView dmB;
    private TextView dmC;
    private View dmD;
    private View dmE;
    private TextView dmF;
    private SubordinatedAlbum dmG;
    private PagerSlidingTabStrip dmH;
    private ViewPager dmI;
    private h dmJ;
    private boolean dmw;
    private boolean dmx;
    private boolean dmy;
    private ImageView dmz;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DownloadedAlbumDetailFragment.java", DownloadedAlbumDetailFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.DownloadedAlbumDetailFragment", "android.view.View", "v", "", "void"), 340);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onCancel(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDownloadProgress(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onError(BaseDownloadTask baseDownloadTask) {
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onStartNewTask(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onUpdateTrack(BaseDownloadTask baseDownloadTask) {
    }

    public DownloadedAlbumDetailFragment() {
        super(true, null);
        this.dhj = false;
        this.dmy = true;
    }

    public static DownloadedAlbumDetailFragment a(SubordinatedAlbum subordinatedAlbum, boolean z, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("album", subordinatedAlbum);
        bundle.putLong("album_id", subordinatedAlbum.getAlbumId());
        bundle.putBoolean("paid", z);
        bundle.putString("anchor_nick_name", str);
        DownloadedAlbumDetailFragment downloadedAlbumDetailFragment = new DownloadedAlbumDetailFragment();
        downloadedAlbumDetailFragment.setArguments(bundle);
        return downloadedAlbumDetailFragment;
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
    protected void B(Bundle bundle) throws Exception {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dmG = (SubordinatedAlbum) arguments.getParcelable("album");
            this.ddL = getArguments().getLong("album_id");
            this.dmx = getArguments().getBoolean("paid");
            this.dmw = getArguments().getBoolean("play_first");
        }
        this.bGx.a(new com.ximalaya.ting.android.host.util.e.f.a("tagShare", 1, 0, com.ximalaya.ting.android.a.a.e.host_titlebar_share_selector, 0, ImageView.class), new AnonymousClass1());
        this.bGx.update();
        this.dmH = (PagerSlidingTabStrip) findViewById(com.ximalaya.ting.android.a.a.f.main_psts_tabs);
        this.dmI = (ViewPager) findViewById(com.ximalaya.ting.android.a.a.f.main_vp_content);
        this.dmJ = new h(fa(), this.ddL, -1L, this.dmw);
        this.dmI.setAdapter(this.dmJ);
        this.dmH.setViewPager(this.dmI);
        this.dmE = findViewById(com.ximalaya.ting.android.a.a.f.main_divider1);
        this.dmF = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_download_track_count);
        this.dmD = findViewById(com.ximalaya.ting.android.a.a.f.main_divider2);
        this.dmI.a(this);
        awz();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.download.DownloadedAlbumDetailFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DownloadedAlbumDetailFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.DownloadedAlbumDetailFragment$1", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_2);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (DownloadedAlbumDetailFragment.this.mActivity == null || DownloadedAlbumDetailFragment.this.djO == null) {
                if (DownloadedAlbumDetailFragment.this.mActivity == null || com.ximalaya.ting.android.host.util.c.c.eB(DownloadedAlbumDetailFragment.this.mActivity)) {
                    return;
                }
                com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_no_net);
                return;
            }
            com.ximalaya.ting.lite.main.e.b.a(DownloadedAlbumDetailFragment.this.mActivity, DownloadedAlbumDetailFragment.this.djO, 12);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new i(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void awz() {
        View viewFindViewById = findViewById(com.ximalaya.ting.android.a.a.f.main_item_album);
        viewFindViewById.setOnClickListener(this);
        this.dmz = (ImageView) viewFindViewById.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover);
        this.bIr = (TextView) viewFindViewById.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
        this.dkW = (TextView) viewFindViewById.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
        this.dmA = (TextView) viewFindViewById.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_track_count);
        this.dmB = (TextView) viewFindViewById.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_update_time);
        this.dmC = (TextView) viewFindViewById.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_manage);
        this.dmC.setOnClickListener(this);
        AutoTraceHelper.d(this.dmC, "");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (this.dhj) {
            return;
        }
        this.dhj = true;
        a(this.dmG);
        awA();
        if (com.ximalaya.ting.android.host.util.c.c.eB(eY())) {
            HashMap map = new HashMap();
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, this.ddL + "");
            CommonRequestM.getAlbumSimpleInfo(map, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumDetailFragment.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void onSuccess(AlbumM albumM) {
                    if (DownloadedAlbumDetailFragment.this.IX()) {
                        DownloadedAlbumDetailFragment.this.djO = albumM;
                        DownloadedAlbumDetailFragment.this.r(albumM);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                        com.ximalaya.ting.android.framework.g.g.fz(str);
                    }
                }
            }, true);
        }
        this.dhj = false;
    }

    private void awA() {
        new a(this).o(new Object[0]);
    }

    private static class a extends com.ximalaya.ting.android.opensdk.util.j<Object, Object, Object> {
        private int bpB;
        private WeakReference<DownloadedAlbumDetailFragment> crP;
        private int dmM;

        a(DownloadedAlbumDetailFragment downloadedAlbumDetailFragment) {
            this.crP = new WeakReference<>(downloadedAlbumDetailFragment);
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            DownloadedAlbumDetailFragment downloadedAlbumDetailFragment = this.crP.get();
            if (downloadedAlbumDetailFragment == null) {
                return null;
            }
            for (BaseDownloadTask baseDownloadTask : com.ximalaya.ting.android.host.util.p.getDownloadService().getFinishedTasks()) {
                if (baseDownloadTask.getTrack() != null && baseDownloadTask.getTrack().getAlbum() != null && baseDownloadTask.getTrack().getAlbum().getAlbumId() == downloadedAlbumDetailFragment.ddL) {
                    if (baseDownloadTask.getDownloadFileType() == 2) {
                        this.dmM++;
                    } else if (baseDownloadTask.getDownloadFileType() == 1) {
                        this.bpB++;
                    }
                }
            }
            return null;
        }

        @Override // android.os.AsyncTask
        protected void onPostExecute(Object obj) {
            DownloadedAlbumDetailFragment downloadedAlbumDetailFragment = this.crP.get();
            if (downloadedAlbumDetailFragment == null) {
                return;
            }
            downloadedAlbumDetailFragment.cF(this.bpB, this.dmM);
        }
    }

    private void a(final SubordinatedAlbum subordinatedAlbum) {
        if (subordinatedAlbum == null) {
            return;
        }
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumDetailFragment.3
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                com.ximalaya.ting.android.framework.c.h.bZ(DownloadedAlbumDetailFragment.this.eY()).a(DownloadedAlbumDetailFragment.this.dmz, subordinatedAlbum.getValidCover(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
                DownloadedAlbumDetailFragment.this.bIr.setText(subordinatedAlbum.getAlbumTitle());
                DownloadedAlbumDetailFragment.this.dmB.setVisibility(4);
                DownloadedAlbumDetailFragment.this.dmA.setVisibility(4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(final AlbumM albumM) {
        if (albumM == null) {
            return;
        }
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumDetailFragment.4
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                com.ximalaya.ting.android.framework.c.h.bZ(DownloadedAlbumDetailFragment.this.eY()).a(DownloadedAlbumDetailFragment.this.dmz, albumM.getCoverUrlSmall(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
                DownloadedAlbumDetailFragment.this.bIr.setText(com.ximalaya.ting.android.host.util.a.l.d(DownloadedAlbumDetailFragment.this.mContext, albumM.getAlbumTitle(), albumM.getSerialState() == 2 ? com.ximalaya.ting.android.a.a.e.main_tag_complete_top_new : -1));
                DownloadedAlbumDetailFragment.this.dkW.setText("最新：" + albumM.getLastUptrackTitle());
                String str = x.az(albumM.getUpdatedAt()) + "更新";
                DownloadedAlbumDetailFragment.this.dmB.setVisibility(0);
                DownloadedAlbumDetailFragment.this.dmB.setText(str);
                if (albumM.getIncludeTrackCount() <= 0) {
                    DownloadedAlbumDetailFragment.this.dmA.setVisibility(4);
                } else {
                    DownloadedAlbumDetailFragment.this.dmA.setText(x.aw(albumM.getIncludeTrackCount()) + "集");
                    DownloadedAlbumDetailFragment.this.dmA.setVisibility(0);
                }
                DownloadedAlbumDetailFragment.this.dmC.setVisibility(albumM.isNoCopyright() ? 8 : 0);
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_downloaded_album_detail;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this);
        if (this.dmy) {
            this.dmy = false;
        } else {
            awA();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        com.ximalaya.ting.android.host.util.p.getDownloadService().unRegisterDownloadCallback(this);
        super.onPause();
    }

    static final void a(DownloadedAlbumDetailFragment downloadedAlbumDetailFragment, View view, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_tv_album_manage) {
                if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    downloadedAlbumDetailFragment.a(BatchDownloadFragment.p(downloadedAlbumDetailFragment.dmx ? 3 : 1, downloadedAlbumDetailFragment.ddL), view);
                    return;
                } else {
                    new com.ximalaya.ting.android.framework.view.dialog.a(downloadedAlbumDetailFragment.eY()).D("批量下载功能仅登录用户才能使用哦！").fO("稍后再说").a("去登录", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumDetailFragment.5
                        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                        public void Li() {
                            com.ximalaya.ting.android.host.manager.a.c.dd(DownloadedAlbumDetailFragment.this.mContext);
                        }
                    }).Ld();
                    return;
                }
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_item_album) {
                com.ximalaya.ting.android.host.manager.z.a.a(downloadedAlbumDetailFragment.ddL, 16, 16, (String) null, (String) null, -1, downloadedAlbumDetailFragment.eY());
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new j(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public static boolean h(Context context, long j) {
        com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(context);
        StringBuilder sb = new StringBuilder();
        sb.append("download_album_soundlist_order");
        sb.append(j);
        return mVarFr.getInt(sb.toString(), 1) == 1;
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageSelected(int i) {
        if (i == 0) {
            cO(true);
        } else {
            cO(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cF(int i, int i2) {
        this.dmJ.cF(i, i2);
        if (i2 == 0) {
            this.dmI.setAdapter(this.dmJ);
        } else {
            this.dmJ.notifyDataSetChanged();
        }
        this.dmH.notifyDataSetChanged();
        if (i2 == 0) {
            this.dmH.setVisibility(8);
            this.dmD.setVisibility(8);
            this.dmE.setVisibility(8);
            this.dmF.setText(String.format(Locale.US, "已下载 %d集", Integer.valueOf(i)));
            this.dmF.setVisibility(0);
            return;
        }
        this.dmH.setVisibility(0);
        this.dmD.setVisibility(0);
        this.dmE.setVisibility(0);
        this.dmF.setVisibility(8);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onComplete(BaseDownloadTask baseDownloadTask) {
        awA();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDelete() {
        awA();
    }
}
