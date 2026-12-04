package com.ximalaya.ting.lite.main.album.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.coloros.mcssdk.mode.Message;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tencent.smtt.utils.TbsLog;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.album.adapter.AlbumPagerAdapter;
import com.ximalaya.ting.lite.main.album.adapter.PaidTrackAdapter;
import com.ximalaya.ting.lite.main.album.dialog.VipFirstListenDialogFragment;
import com.ximalaya.ting.lite.main.view.StickyNavLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumFragmentNewList extends BaseFragment2 implements View.OnClickListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener, com.ximalaya.ting.android.framework.view.refreshload.a, com.ximalaya.ting.android.host.b.i, com.ximalaya.ting.android.host.b.m {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    private static final org.a.a.a.InterfaceC0333a bsr = null;
    private static final org.a.a.a.InterfaceC0333a bss = null;
    private int SM;
    private RefreshLoadMoreListView bGW;
    private boolean bHZ;
    private int cNO;
    private boolean cNW;
    private long ddL;
    private int dgw;
    private int dhV;
    private AlbumM dhX;
    private Track dhY;
    private com.ximalaya.ting.android.host.b.g.a dhn;
    private boolean diK;
    private View diR;
    protected boolean diW;
    private boolean diX;
    private TextView diY;
    private TextView diZ;
    private int dia;
    private com.ximalaya.ting.android.host.manager.z.a.C0249a dif;
    private TextView dja;
    private TextView djb;
    private TextView djc;
    private PopupWindow djd;
    private View dje;
    private GridView djf;
    private int djg;
    private AlbumPagerAdapter djh;
    private AbstractTrackAdapter dji;
    private Long djj;
    private boolean djk;
    private boolean djl;
    private boolean djm;
    private com.ximalaya.ting.android.host.manager.bundleframework.route.action.i.b.a djn;
    private boolean djo;
    private boolean djp;
    private boolean djq;
    private int djr;
    private int djs;
    private boolean djt;
    private boolean dju;
    private com.ximalaya.ting.android.opensdk.player.service.c djv;
    private boolean isNoCopyright;
    private int mPlaySource;
    private String mRecSrc;
    private String mRecTrack;
    private int maxPageId;
    private String title;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AlbumFragmentNewList.java", AlbumFragmentNewList.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 457);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList", "android.view.View", "v", "", "void"), 813);
        aJs = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.album.dialog.VipFirstListenDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 1051);
        bsq = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsLog.TBSLOG_CODE_SDK_INVOKE_ERROR);
        bsr = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 1097);
        bss = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.ProgressDialog", "", "", "", "void"), 1131);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "albumNewList";
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew) {
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    public AlbumFragmentNewList() {
        super(false, 1, null);
        this.diW = false;
        this.diX = false;
        this.dhV = 0;
        this.cNW = true;
        this.diK = true;
        this.dgw = 1;
        this.cNO = 0;
        this.dia = 1;
        this.dhX = new AlbumM();
        this.bHZ = true;
        this.djm = false;
        this.djo = false;
        this.djp = false;
        this.djq = true;
        this.djr = 1;
        this.djs = 1;
        this.djv = new com.ximalaya.ting.android.opensdk.player.service.c() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.1
            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void Kj() {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void Kk() {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void Kl() {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void Km() {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void Kn() {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public boolean a(XmPlayerException xmPlayerException) {
                return false;
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void bK(int i, int i2) {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void jp(int i) {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void a(PlayableModel playableModel, PlayableModel playableModel2) throws Exception {
                SubordinatedAlbum album;
                com.ximalaya.ting.android.xmutil.d.log("albumFragmentNew   onSoundSwitch   ");
                if (AlbumFragmentNewList.this.IX() && AlbumFragmentNewList.this.dhX != null && (playableModel2 instanceof Track)) {
                    Track track = (Track) playableModel2;
                    if ("track".equals(track.getKind()) && (album = track.getAlbum()) != null && album.getAlbumId() == AlbumFragmentNewList.this.dhX.getId()) {
                        AlbumFragmentNewList.this.dhY = track;
                        AlbumFragmentNewList albumFragmentNewList = AlbumFragmentNewList.this;
                        albumFragmentNewList.W(albumFragmentNewList.dhY);
                    }
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void Kh() throws Exception {
                if (AlbumFragmentNewList.this.dhY == null) {
                    return;
                }
                AlbumFragmentNewList albumFragmentNewList = AlbumFragmentNewList.this;
                albumFragmentNewList.W(albumFragmentNewList.dhY);
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.c
            public void Ki() throws Exception {
                if (AlbumFragmentNewList.this.dhY == null) {
                    return;
                }
                AlbumFragmentNewList albumFragmentNewList = AlbumFragmentNewList.this;
                albumFragmentNewList.W(albumFragmentNewList.dhY);
            }
        };
        this.dhn = new AnonymousClass4();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) throws Exception {
        avj();
        this.bGW = (RefreshLoadMoreListView) this.brW.findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_innerscrollview);
        avC();
        atZ();
        this.djo = true;
        initListener();
        avF();
        a(BaseFragment.a.LOADING);
    }

    private void avj() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.ddL = arguments.getLong("album_id", -1L);
            this.SM = arguments.getInt("from", -1);
            this.mPlaySource = arguments.getInt("play_source", -1);
            this.dhV = arguments.getInt("newTrackCount");
            this.title = arguments.getString(Message.TITLE);
            this.dhY = (Track) arguments.getParcelable("track");
            this.mRecSrc = arguments.getString("rec_src");
            this.mRecTrack = arguments.getString("rec_track");
            Album album = (Album) arguments.getParcelable("album");
            if (album instanceof AlbumM) {
                this.dhX = (AlbumM) album;
                this.djl = this.dhX.isRecordDesc();
                this.djk = this.dhX.isAutoStart();
                this.djj = Long.valueOf(this.dhX.getPlayTrackId());
                this.diK = !"tracks".equals(this.dhX.getViewTab());
            }
            this.isNoCopyright = arguments.getBoolean("isNoCopyright");
            this.dif = (com.ximalaya.ting.android.host.manager.z.a.C0249a) arguments.getSerializable("option");
        }
    }

    private void initListener() {
        this.diY.setOnClickListener(this);
        this.diZ.setOnClickListener(this);
        this.dja.setOnClickListener(this);
        AutoTraceHelper.d(this.diY, this.dhY);
        AutoTraceHelper.d(this.diZ, this.dhX);
        AutoTraceHelper.d(this.dja, this.dhX);
        this.bGW.a(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.6
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (AlbumFragmentNewList.this.Nz() != null) {
                    AlbumFragmentNewList.this.Nz().dr(i >= 40);
                }
                int headerViewsCount = ((i + i2) - 1) - ((ListView) AlbumFragmentNewList.this.bGW.getRefreshableView()).getHeaderViewsCount();
                int i4 = headerViewsCount / 20;
                if (headerViewsCount % 20 > 0) {
                    int i5 = AlbumFragmentNewList.this.djr + i4;
                    if (i5 > AlbumFragmentNewList.this.maxPageId) {
                        i5 = AlbumFragmentNewList.this.maxPageId;
                    }
                    if (AlbumFragmentNewList.this.dia == i5 || i5 > AlbumFragmentNewList.this.djs) {
                        return;
                    }
                    AlbumFragmentNewList.this.dia = i5;
                    if (AlbumFragmentNewList.this.diX) {
                        AlbumFragmentNewList.this.avF();
                    }
                }
            }
        });
        com.ximalaya.ting.android.host.manager.a.c.SH().a(this);
    }

    private void atZ() {
        avB();
        AbstractTrackAdapter abstractTrackAdapter = this.dji;
        if (abstractTrackAdapter != null) {
            abstractTrackAdapter.setPlaySource(this.mPlaySource);
            this.dji.a("album", this.ddL, "");
            this.bGW.setAdapter(this.dji);
        }
        this.bGW.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        this.bGW.setOnItemClickListener(this);
        this.bGW.setOnRefreshLoadMoreListener(this);
        this.bGW.setPaddingForStatusBar(false);
    }

    private void avB() {
        PaidTrackAdapter paidTrackAdapter = (PaidTrackAdapter) com.ximalaya.ting.android.host.adapter.track.a.a(this.mActivity, PaidTrackAdapter.class, null);
        if (paidTrackAdapter == null) {
            return;
        }
        paidTrackAdapter.setTrackType(14);
        if (fc() != null && (fc() instanceof com.ximalaya.ting.lite.main.album.c.a)) {
            paidTrackAdapter.a((com.ximalaya.ting.lite.main.album.c.a) fc());
        }
        paidTrackAdapter.e(true);
        paidTrackAdapter.a(this.dhX);
        this.dji = paidTrackAdapter;
    }

    private void avC() throws Exception {
        this.diY = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_play_control);
        this.diZ = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_page_selected_value);
        this.dja = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_sort);
        this.cNW = com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("key_is_asc" + this.ddL, this.cNW);
        avG();
        this.djb = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_update_tip);
        AlbumM albumM = this.dhX;
        if (albumM == null || albumM.isOfflineHidden()) {
            return;
        }
        this.djt = this.dhY != null;
        W(this.dhY);
    }

    private static void a(AlbumFragmentNewList albumFragmentNewList) throws Exception {
        int i;
        AlbumM albumM;
        if (albumFragmentNewList == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(albumFragmentNewList);
        if (!albumFragmentNewList.diK && albumFragmentNewList.bHZ && (albumM = albumFragmentNewList.dhX) != null) {
            albumFragmentNewList.m(albumM);
            albumFragmentNewList.avH();
            return;
        }
        HashMap map = new HashMap();
        map.put("page", albumFragmentNewList.dgw + "");
        map.put("pre_page", albumFragmentNewList.cNO + "");
        map.put("url_from", "tracklist");
        map.put("pageSize", "20");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, albumFragmentNewList.ddL + "");
        map.put("isAsc", String.valueOf(albumFragmentNewList.cNW));
        map.put("device", "android");
        if (com.ximalaya.ting.android.host.manager.z.a.kI(albumFragmentNewList.SM) == 2 && (i = albumFragmentNewList.dhV) > 0) {
            map.put("newTrackCount", String.valueOf(i));
        }
        if (albumFragmentNewList.dju) {
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, String.valueOf(albumFragmentNewList.dhY.getDataId()));
            map.put("queryPrepageWhenPageSizeLessOrEqual", String.valueOf(3));
        }
        map.put("isQueryInvitationBrand", "true");
        CommonRequestM.getAlbumInfo(map, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.7
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(AlbumM albumM2) throws Exception {
                AlbumFragmentNewList albumFragmentNewList2;
                WeakReference weakReference2 = weakReference;
                if (weakReference2 == null || (albumFragmentNewList2 = (AlbumFragmentNewList) weakReference2.get()) == null || !albumFragmentNewList2.IX() || albumM2 == null) {
                    return;
                }
                albumFragmentNewList2.m(albumM2);
                albumFragmentNewList2.avH();
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                AlbumFragmentNewList albumFragmentNewList2;
                WeakReference weakReference2 = weakReference;
                if (weakReference2 == null || (albumFragmentNewList2 = (AlbumFragmentNewList) weakReference2.get()) == null || !albumFragmentNewList2.IX()) {
                    return;
                }
                if (albumFragmentNewList2.bHZ) {
                    albumFragmentNewList2.a(BaseFragment.a.NETWOEKERROR);
                } else {
                    com.ximalaya.ting.android.framework.g.g.fz(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() throws Exception {
        a(this);
    }

    private void dU(View view) throws Exception {
        if (this.djd == null && this.dhX != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
            int i = com.ximalaya.ting.android.a.a.h.main_layout_album_pager_selector;
            RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
            this.dje = (View) com.ximalaya.a.c.Hm().a(new m(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), refreshLoadMoreListView, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), refreshLoadMoreListView, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            this.djf = (GridView) this.dje.findViewById(com.ximalaya.ting.android.a.a.f.main_album_pager);
            this.djf.setSelector(new ColorDrawable(0));
            this.djh = new AlbumPagerAdapter(this.mContext, AlbumPagerAdapter.h(20, this.djg, this.dhX.isRecordDesc() ^ this.cNW));
            this.djf.setAdapter((ListAdapter) this.djh);
            this.dje.findViewById(com.ximalaya.ting.android.a.a.f.main_space).setOnClickListener(this);
            AutoTraceHelper.d(this.dje.findViewById(com.ximalaya.ting.android.a.a.f.main_space), "");
            int i2 = this.dia;
            if (i2 > 0) {
                this.djh.setPageId(i2);
            } else {
                this.djh.setPageId(0);
            }
            this.djf.setOnItemClickListener(new AnonymousClass8());
            this.djd = new PopupWindow(this.mContext);
            this.djd.setContentView(this.dje);
            this.djd.setAnimationStyle(com.ximalaya.ting.android.a.a.j.host_popup_window_animation);
            this.djd.setWidth(-1);
            this.djd.setHeight(-1);
            this.djd.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#b0000000")));
            this.djd.setOutsideTouchable(true);
            this.djd.setOnDismissListener(this);
            this.djd.setFocusable(true);
            this.djd.update();
        }
        if (this.djd != null) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            this.djd.setHeight((com.ximalaya.ting.android.framework.g.b.cn(this.mContext) - iArr[1]) - view.getMeasuredHeight());
            AlbumPagerAdapter albumPagerAdapter = this.djh;
            if (albumPagerAdapter != null) {
                int i3 = this.dia;
                if (i3 > 0) {
                    albumPagerAdapter.setPageId(i3);
                } else {
                    albumPagerAdapter.setPageId(0);
                }
            }
            if (this.djd.isShowing()) {
                this.djd.dismiss();
            } else {
                com.ximalaya.ting.android.host.util.a.l.b(this.djd, getWindow().getDecorView(), 0, 0, iArr[1] + view.getMeasuredHeight());
                this.dja.setTextColor(Color.parseColor("#666666"));
                avG();
            }
            avD();
        }
    }

    static final View a(AlbumFragmentNewList albumFragmentNewList, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList$8, reason: invalid class name */
    class AnonymousClass8 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AlbumFragmentNewList.java", AnonymousClass8.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList$4", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 473);
        }

        AnonymousClass8() {
        }

        static final void a(AnonymousClass8 anonymousClass8, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) throws Exception {
            AlbumFragmentNewList albumFragmentNewList = AlbumFragmentNewList.this;
            albumFragmentNewList.diW = true;
            albumFragmentNewList.diX = true;
            AlbumPagerAdapter.a aVar2 = (AlbumPagerAdapter.a) AlbumFragmentNewList.this.djh.getItem(i);
            AlbumFragmentNewList.this.dgw = aVar2.auX();
            AlbumFragmentNewList albumFragmentNewList2 = AlbumFragmentNewList.this;
            albumFragmentNewList2.dia = albumFragmentNewList2.dgw;
            AlbumFragmentNewList albumFragmentNewList3 = AlbumFragmentNewList.this;
            albumFragmentNewList3.cNO = albumFragmentNewList3.dgw - 1;
            AlbumFragmentNewList.this.djh.setPageId(AlbumFragmentNewList.this.dgw);
            if (AlbumFragmentNewList.this.dji != null) {
                AlbumFragmentNewList.this.dji.clear();
            }
            if (AlbumFragmentNewList.this.bGW != null) {
                AlbumFragmentNewList.this.bGW.onRefreshComplete();
            }
            AlbumFragmentNewList.this.loadData();
            AlbumFragmentNewList.this.djd.dismiss();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new l(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void avD() throws Exception {
        PopupWindow popupWindow = this.djd;
        if (popupWindow != null) {
            if (popupWindow.isShowing()) {
                this.diY.setAlpha(0.5f);
                this.diY.setEnabled(false);
                this.dja.setAlpha(0.5f);
                this.dja.setEnabled(false);
                this.diZ.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_album_arrow_up), (Drawable) null);
                return;
            }
            this.diY.setAlpha(1.0f);
            this.diY.setEnabled(true);
            this.dja.setAlpha(1.0f);
            this.dja.setEnabled(true);
            this.diZ.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_album_arrow_down), (Drawable) null);
        }
    }

    private void avE() {
        Track track;
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext);
        PlayableModel playableModelAlh = aVarES.alh();
        long albumId = -1;
        if (playableModelAlh instanceof Track) {
            track = (Track) playableModelAlh;
            SubordinatedAlbum album = track.getAlbum();
            if (album != null) {
                albumId = album.getAlbumId();
            }
        } else {
            track = null;
        }
        if (albumId == this.ddL && aVarES.isPlaying()) {
            d(track, aVarES.isPlaying());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avF() {
        AlbumM albumM = this.dhX;
        if (albumM == null || this.diZ == null) {
            return;
        }
        this.diZ.setText(String.format("共%s集", String.valueOf(albumM.getIncludeTrackCount())));
        this.diZ.setVisibility(0);
    }

    private void avG() {
        if (IX()) {
            if (this.dhX.isRecordDesc() == this.cNW) {
                this.dja.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.a.a.e.main_album_sort_asc, 0, 0, 0);
            } else {
                this.dja.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.a.a.e.main_album_sort_desc, 0, 0, 0);
            }
        }
    }

    private void V(Track track) {
        SubordinatedAlbum album = track.getAlbum();
        if (album == null) {
            album = new SubordinatedAlbum();
        }
        if (!TextUtils.isEmpty(this.dhX.getAlbumTitle())) {
            album.setAlbumTitle(this.dhX.getAlbumTitle());
        }
        if (!TextUtils.isEmpty(this.mRecSrc)) {
            album.setRecSrc(this.mRecSrc);
        }
        if (!TextUtils.isEmpty(this.mRecTrack)) {
            album.setRecTrack(this.mRecTrack);
        }
        track.setAlbum(album);
        track.setPlaySource(this.mPlaySource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avH() throws Exception {
        com.ximalaya.ting.android.host.manager.z.a.C0249a c0249a = this.dif;
        if (c0249a == null || !c0249a.isAutoPlay || this.dju || com.ximalaya.ting.android.host.util.c.d.j(this.mContext, this.ddL)) {
            return;
        }
        dV(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void m(AlbumM albumM) throws Exception {
        int i;
        AbstractTrackAdapter abstractTrackAdapter;
        com.ximalaya.ting.android.xmutil.d.logFuncRunTimeReset("setlistData begin" + System.currentTimeMillis());
        if (this.djo) {
            if (albumM == null && this.bHZ) {
                a(BaseFragment.a.NOCONTENT);
                return;
            }
            if (albumM == null) {
                return;
            }
            if (this.ddL <= 0) {
                this.ddL = albumM.getId();
            }
            a(BaseFragment.a.OK);
            if (albumM.getCommonTrackList() == null) {
                a(BaseFragment.a.NOCONTENT);
                return;
            }
            Iterator it = albumM.getCommonTrackList().getTracks().iterator();
            while (it.hasNext()) {
                ((Track) it.next()).setHasCopyRight(true ^ this.isNoCopyright);
            }
            if (albumM.getCommonTrackList().getTotalCount() == 0 && this.dia == 1) {
                this.bGW.setFootViewText("该专辑声音数为0");
                return;
            }
            if (albumM.getCommonTrackList() == null || albumM.getCommonTrackList().getTracks() == null || albumM.getCommonTrackList().getTracks().isEmpty()) {
                this.bGW.dg(false);
                return;
            }
            this.maxPageId = albumM.getCommonTrackList().getTotalPage();
            this.dia = albumM.getPageId();
            this.dgw = albumM.getPageId();
            this.djg = (int) albumM.getIncludeTrackCount();
            Iterator it2 = albumM.getCommonTrackList().getTracks().iterator();
            while (it2.hasNext()) {
                V((Track) it2.next());
            }
            if (this.bHZ || this.diW || (this.dia == 1 && !this.djp) || this.dju) {
                this.diW = false;
                AlbumM albumM2 = this.dhX;
                if (albumM2 != null) {
                    albumM2.setCommonTrackList(albumM.getCommonTrackList());
                }
                AbstractTrackAdapter abstractTrackAdapter2 = this.dji;
                if (abstractTrackAdapter2 != null) {
                    abstractTrackAdapter2.clear();
                    this.dji.J(TrackM.convertTrackMList(albumM.getCommonTrackList().getTracks()));
                }
                if (com.ximalaya.ting.android.host.manager.z.a.kI(this.SM) == 2) {
                    com.ximalaya.ting.android.host.util.a.l.a(this.dhV, this.dia, this.djg, this.djl == this.cNW, this.maxPageId, albumM.getCommonTrackList().getTracks());
                }
                int i2 = this.dgw;
                this.djs = i2;
                this.djr = i2;
            } else {
                if (this.djp) {
                    this.djp = false;
                    if (!this.djq) {
                        if (this.dhX.getCommonTrackList() != null) {
                            this.dhX.getCommonTrackList().updateCommonTrackList(0, albumM.getCommonTrackList());
                        } else {
                            this.dhX.setCommonTrackList(albumM.getCommonTrackList());
                        }
                        AbstractTrackAdapter abstractTrackAdapter3 = this.dji;
                        if (abstractTrackAdapter3 != null) {
                            abstractTrackAdapter3.c(0, TrackM.convertTrackMList(albumM.getCommonTrackList().getTracks()));
                        }
                        this.djb.setVisibility(0);
                        this.djb.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.9
                            @Override // java.lang.Runnable
                            public void run() {
                                AlbumFragmentNewList.this.djb.setVisibility(8);
                            }
                        }, 3000L);
                    }
                    this.djr = this.dgw;
                } else {
                    if (this.dhX.getCommonTrackList() != null) {
                        this.dhX.getCommonTrackList().updateCommonTrackList(albumM.getCommonTrackList());
                    } else {
                        this.dhX.setCommonTrackList(albumM.getCommonTrackList());
                    }
                    AbstractTrackAdapter abstractTrackAdapter4 = this.dji;
                    if (abstractTrackAdapter4 != null) {
                        abstractTrackAdapter4.J(TrackM.convertTrackMList(albumM.getCommonTrackList().getTracks()));
                    }
                    this.djs = this.dgw;
                }
                if (com.ximalaya.ting.android.host.manager.z.a.kI(this.SM) == 2 && (i = this.dhV) > 0) {
                    com.ximalaya.ting.android.host.util.a.l.a(i, this.dia, this.djg, this.djl == this.cNW, this.maxPageId, albumM.getCommonTrackList().getTracks());
                }
            }
            com.ximalaya.ting.android.host.manager.z.a.C0249a c0249a = this.dif;
            if (c0249a != null && c0249a.cjY && this.dif.trackId > 0) {
                AbstractTrackAdapter abstractTrackAdapter5 = this.dji;
                if (abstractTrackAdapter5 != null) {
                    int headerViewsCount = -1;
                    List<Track> listData = abstractTrackAdapter5.getListData();
                    if (!com.ximalaya.ting.android.host.util.a.l.c(listData)) {
                        for (int i3 = 0; i3 < listData.size(); i3++) {
                            if (listData.get(i3).getDataId() == this.dif.trackId) {
                                headerViewsCount = i3;
                                break;
                            }
                        }
                    }
                    if (headerViewsCount >= 0) {
                        AbstractTrackAdapter abstractTrackAdapter6 = this.dji;
                        if (abstractTrackAdapter6 instanceof PaidTrackAdapter) {
                            ((PaidTrackAdapter) abstractTrackAdapter6).nA(headerViewsCount);
                            this.dji.notifyDataSetChanged();
                        }
                        RefreshLoadMoreListView refreshLoadMoreListView = this.bGW;
                        if (refreshLoadMoreListView != null && refreshLoadMoreListView.getRefreshableView() != 0) {
                            headerViewsCount += ((ListView) this.bGW.getRefreshableView()).getHeaderViewsCount();
                        }
                        A(headerViewsCount, false);
                    } else {
                        avE();
                    }
                }
            } else if (this.bHZ) {
                avE();
                android.support.v4.content.c.N(this.mContext).f(new Intent("action_on_first_load"));
                avJ();
            }
            if (this.diX && !this.bHZ) {
                avF();
            }
            if (this.djk && !this.djm && this.bHZ && (abstractTrackAdapter = this.dji) != null && abstractTrackAdapter.getCount() > 0 && !com.ximalaya.ting.android.opensdk.player.a.eS(eY()).isPlaying() && this.djj.longValue() > 0) {
                Iterator<Track> it3 = this.dji.getListData().iterator();
                int i4 = 0;
                while (it3.hasNext() && it3.next().getDataId() != this.djj.longValue()) {
                    i4++;
                }
                com.ximalaya.ting.android.host.util.c.d.b((Context) eY(), (com.ximalaya.ting.android.opensdk.model.track.a) this.dhX.getCommonTrackList(), i4, false, IU());
            }
            this.bHZ = false;
            if (this.dju) {
                d(this.dhY, false);
                this.dju = false;
            }
            int totalPage = albumM.getCommonTrackList().getTotalPage();
            int i5 = this.dgw;
            if (totalPage > i5) {
                this.bGW.dg(true);
                this.dgw++;
            } else {
                if (i5 == 1) {
                    this.bGW.dg(true);
                }
                this.bGW.setHasMoreNoFooterView(false);
                this.bGW.setFootViewText("已经到底了～");
            }
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_album_track_list;
    }

    private void avI() {
        AlbumM albumM;
        if (this.djh == null || (albumM = this.dhX) == null) {
            return;
        }
        this.djh.H(AlbumPagerAdapter.h(20, this.djg, albumM.isRecordDesc() ^ this.cNW));
        this.djh.notifyDataSetChanged();
    }

    static final void a(AlbumFragmentNewList albumFragmentNewList, View view, org.a.a.a aVar) throws Exception {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_tv_play_control) {
                albumFragmentNewList.dV(view);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_tv_page_selected_value) {
                albumFragmentNewList.dU(view);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_sort) {
                albumFragmentNewList.cNW = !albumFragmentNewList.cNW;
                com.ximalaya.ting.android.opensdk.util.m.fr(albumFragmentNewList.mContext).j("key_is_asc" + albumFragmentNewList.ddL, albumFragmentNewList.cNW);
                albumFragmentNewList.dgw = 1;
                albumFragmentNewList.dia = albumFragmentNewList.dgw;
                albumFragmentNewList.djm = true;
                albumFragmentNewList.avI();
                albumFragmentNewList.loadData();
                albumFragmentNewList.avG();
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_space) {
                PopupWindow popupWindow = albumFragmentNewList.djd;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                    return;
                }
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_tv_last_played_view) {
                albumFragmentNewList.a(view, albumFragmentNewList.dhY, true);
                albumFragmentNewList.fV(false);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new n(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void a(View view, Track track, boolean z) {
        if (eY() != null) {
            if (track != null) {
                this.dhY = track;
                if (com.ximalaya.ting.android.host.util.c.d.c(eY(), this.dhY)) {
                    if (z) {
                        ((MainActivity) eY()).K(view, 2);
                        return;
                    } else {
                        com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).pause();
                        return;
                    }
                }
                a(this.dhY, view, z);
                AbstractTrackAdapter abstractTrackAdapter = this.dji;
                if (abstractTrackAdapter != null && !abstractTrackAdapter.be(this.dhY)) {
                    this.dju = true;
                    loadData();
                    return;
                } else {
                    d(track, false);
                    return;
                }
            }
            a(this.dhX.getCommonTrackList(), 0, z, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d(Track track, boolean z) {
        AbstractTrackAdapter abstractTrackAdapter;
        if (track == null || this.bGW == null || (abstractTrackAdapter = this.dji) == null || !abstractTrackAdapter.be(track)) {
            return;
        }
        A(this.dji.indexOf(track) + ((ListView) this.bGW.getRefreshableView()).getHeaderViewsCount(), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A(final int i, final boolean z) {
        final AlbumFragmentNew albumFragmentNew;
        final StickyNavLayout stickyNavLayoutAvx;
        if (i > 3 && (fc() instanceof AlbumFragmentNew) && (stickyNavLayoutAvx = (albumFragmentNew = (AlbumFragmentNew) fc()).avx()) != null) {
            stickyNavLayoutAvx.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.10
                @Override // java.lang.Runnable
                public void run() {
                    View viewAvy = albumFragmentNew.avy();
                    if (viewAvy != null) {
                        stickyNavLayoutAvx.C(0, viewAvy.getMeasuredHeight() - stickyNavLayoutAvx.getTopOffset(), 3000);
                    }
                }
            }, 500L);
        }
        final ListView listView = (ListView) this.bGW.getRefreshableView();
        listView.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.11
            @Override // java.lang.Runnable
            public void run() {
                listView.setSelection(i - 1);
                listView.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AlbumFragmentNewList.this.bGW == null || listView == null) {
                            return;
                        }
                        AlbumFragmentNewList.this.bGW.onScrollStateChanged(listView, 0);
                    }
                }, 100L);
                if (!z || com.ximalaya.ting.android.opensdk.util.m.fr(AlbumFragmentNewList.this.mContext).getBoolean("key_has_show_location_toast", false)) {
                    return;
                }
                com.ximalaya.ting.android.framework.g.g.eQ("已定位至当前播放的节目");
                com.ximalaya.ting.android.opensdk.util.m.fr(AlbumFragmentNewList.this.mContext).j("key_has_show_location_toast", true);
            }
        }, 500L);
    }

    private void avJ() throws Exception {
        if (this.diY == null) {
            return;
        }
        boolean zC = com.ximalaya.ting.android.host.util.c.d.c(this.mContext, this.dhY);
        Drawable drawableK = com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_ic_lastplay_play);
        if (zC) {
            drawableK = com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_ic_lastplay_pause);
        }
        this.diY.setCompoundDrawablesWithIntrinsicBounds(drawableK, (Drawable) null, (Drawable) null, (Drawable) null);
        if (this.dhY != null) {
            this.diY.setText(zC ? "暂停播放" : "继续播放");
        } else {
            this.diY.setText(getString(com.ximalaya.ting.android.a.a.i.main_play_all));
        }
    }

    private void dV(View view) throws Exception {
        Track track = this.dhY;
        boolean z = (track == null || !track.isPaid() || this.dhY.isAuthorized() || this.dhY.isFree()) ? false : true;
        a(view, this.dhY, z);
        fV(false);
        avJ();
    }

    private void fV(final boolean z) {
        b(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.12
            @Override // java.lang.Runnable
            public void run() {
                if (AlbumFragmentNewList.this.djc != null) {
                    AlbumFragmentNewList.this.djc.setVisibility(z ? 0 : 8);
                }
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(Track track) throws Exception {
        AlbumM albumM = this.dhX;
        if (albumM == null || !albumM.isOfflineHidden()) {
            if (track != null) {
                if (this.djc == null) {
                    this.djc = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_last_played_view);
                    if (!com.ximalaya.ting.android.host.util.c.d.j(this.mContext, this.ddL) && this.djt) {
                        this.djc.setVisibility(0);
                    }
                    this.djc.setOnClickListener(this);
                    AutoTraceHelper.d(this.djc, this.dhY);
                }
                this.djc.setText(track.getTrackTitle());
                avJ();
                return;
            }
            TextView textView = this.djc;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(AlbumFragmentNewList albumFragmentNewList, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        RefreshLoadMoreListView refreshLoadMoreListView;
        TrackM trackM;
        if (!com.ximalaya.ting.android.framework.g.q.KC().cV(view) || (refreshLoadMoreListView = albumFragmentNewList.bGW) == null || refreshLoadMoreListView.getRefreshableView() == 0 || albumFragmentNewList.dhX == null) {
            return;
        }
        int headerViewsCount = i - ((ListView) albumFragmentNewList.bGW.getRefreshableView()).getHeaderViewsCount();
        com.ximalaya.ting.android.opensdk.model.track.a<TrackM> commonTrackList = albumFragmentNewList.dhX.getCommonTrackList();
        if (commonTrackList == null) {
            return;
        }
        List<T> tracks = commonTrackList.getTracks();
        if (headerViewsCount < 0 || tracks == 0 || headerViewsCount >= tracks.size() || (trackM = (TrackM) tracks.get(headerViewsCount)) == null || albumFragmentNewList.dji == null) {
            return;
        }
        int iF = com.ximalaya.ting.android.host.util.a.a.f(albumFragmentNewList.dhX);
        if (iF == 1) {
            com.ximalaya.ting.android.host.util.c.d.b(albumFragmentNewList.eY(), commonTrackList, headerViewsCount, !trackM.isRichAudio(), view);
            return;
        }
        if (iF == 2) {
            if (albumFragmentNewList.dhX.isAuthorized() || trackM.isAuthorized() || trackM.isFree()) {
                com.ximalaya.ting.android.host.util.c.d.b(albumFragmentNewList.eY(), commonTrackList, headerViewsCount, !trackM.isRichAudio(), view);
                return;
            } else {
                com.ximalaya.ting.lite.main.b.c.a(albumFragmentNewList.fa(), 1, trackM, albumFragmentNewList.ddL);
                return;
            }
        }
        if (!albumFragmentNewList.dhX.isVip() && trackM.vipPriorListenStatus == 1) {
            VipFirstListenDialogFragment vipFirstListenDialogFragment = new VipFirstListenDialogFragment();
            AlbumM albumM = albumFragmentNewList.dhX;
            if (albumM != null) {
                vipFirstListenDialogFragment.a(albumM.getVipResourceInfo());
                vipFirstListenDialogFragment.setAlbumId(albumFragmentNewList.dhX.getId());
            }
            vipFirstListenDialogFragment.a(new VipFirstListenDialogFragment.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.13
                @Override // com.ximalaya.ting.lite.main.album.dialog.VipFirstListenDialogFragment.a
                public void no(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("extra_url", str);
                    AlbumFragmentNewList.this.a(NativeHybridFragment.H(bundle), (View) null, 0, 0);
                }
            });
            android.support.v4.app.j jVarEZ = albumFragmentNewList.eZ();
            org.a.a.a aVarA = org.a.b.b.b.a(aJs, albumFragmentNewList, vipFirstListenDialogFragment, jVarEZ, "VipFirstListenDialogFragment");
            try {
                vipFirstListenDialogFragment.a(jVarEZ, "VipFirstListenDialogFragment");
                return;
            } finally {
                PluginAgent.aspectOf().afterDFShow(aVarA);
            }
        }
        com.ximalaya.ting.android.host.util.c.d.b(albumFragmentNewList.eY(), commonTrackList, headerViewsCount, !trackM.isRichAudio(), view);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(bsq, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new o(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        return super.jE();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() throws Exception {
        this.djp = true;
        this.djq = this.djr <= 1;
        int i = this.djr;
        if (i > 1) {
            i--;
        }
        this.dgw = i;
        loadData();
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() throws Exception {
        this.dgw = this.djs + 1;
        loadData();
    }

    public void reload() {
        this.dgw = this.dia;
        this.diW = true;
        loadData();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() throws Exception {
        if (IX()) {
            this.dja.setTextColor(Color.parseColor("#666666"));
            avG();
            avD();
        }
    }

    static final View a(AlbumFragmentNewList albumFragmentNewList, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View IR() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(eY());
        int i = com.ximalaya.ting.android.a.a.h.main_view_network_error;
        View view = (View) com.ximalaya.a.c.Hm().a(new p(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(bsr, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        View viewFindViewById = view.findViewById(com.ximalaya.ting.android.a.a.f.main_imageView1);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(4);
        }
        View viewFindViewById2 = view.findViewById(com.ximalaya.ting.android.a.a.f.main_textView1);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        View viewFindViewById3 = view.findViewById(com.ximalaya.ting.android.a.a.f.main_textView2);
        if (viewFindViewById3 instanceof TextView) {
            ((TextView) viewFindViewById3).setText("网络异常，请点击屏幕重试");
        }
        return view;
    }

    private void a(final Track track, final View view, final boolean z) {
        int iAu;
        if (track == null) {
            com.ximalaya.ting.android.framework.g.g.fz("获取声音信息异常，请重试");
            return;
        }
        final com.ximalaya.ting.android.framework.view.dialog.j jVarAD = com.ximalaya.ting.android.host.util.a.l.aD(eY(), "正在获取声音列表");
        final HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, track.getAlbum().getAlbumId() + "");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
        com.ximalaya.ting.android.routeservice.service.c.b bVar = (com.ximalaya.ting.android.routeservice.service.c.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.b.class);
        if (bVar != null) {
            iAu = bVar.au(track.getAlbum() != null ? track.getAlbum().getAlbumId() : 0L);
        } else {
            iAu = 0;
        }
        map.put("asc", String.valueOf(iAu == 0));
        org.a.a.a aVarA = org.a.b.b.b.a(bss, this, jVarAD);
        try {
            jVarAD.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            CommonRequestM.getPlayHistory(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar2) {
                    jVarAD.dismiss();
                    if (bVar2 == null) {
                        com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_error);
                        return;
                    }
                    int pageId = bVar2.getPageId();
                    int maxPageId = bVar2.getMaxPageId();
                    bVar2.getTotalCount();
                    map.put("page", pageId + "");
                    map.put("total_page", maxPageId + "");
                    map.put("pre_page", (pageId + (-1)) + "");
                    if (bVar2.getList() != null) {
                        AlbumFragmentNewList.this.a((com.ximalaya.ting.android.opensdk.model.track.a<TrackM>) com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar2), bVar2.getList().indexOf(track), z, view);
                    } else {
                        com.ximalaya.ting.android.framework.g.g.fz(bVar2.getMsg());
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    jVarAD.dismiss();
                    com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_error);
                }
            });
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.android.opensdk.model.track.a<TrackM> aVar, int i, boolean z, View view) {
        if (aVar == null || aVar.getTracks() == null) {
            return;
        }
        Iterator it = aVar.getTracks().iterator();
        while (it.hasNext()) {
            V((Track) it.next());
        }
        com.ximalaya.ting.android.host.util.c.d.b(this.mActivity, aVar, i, z, view);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        if (!this.bHZ) {
            final Track trackBc = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).bc(this.ddL);
            if (getView() != null) {
                getView().postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.3
                    @Override // java.lang.Runnable
                    public void run() throws Exception {
                        AlbumFragmentNewList.this.dhY = trackBc;
                        AlbumFragmentNewList albumFragmentNewList = AlbumFragmentNewList.this;
                        albumFragmentNewList.W(albumFragmentNewList.dhY);
                    }
                }, 500L);
            }
        }
        if (Nz() != null) {
            Nz().a(this.dhn);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        this.bGy = 38304;
        super.onResume();
        AbstractTrackAdapter abstractTrackAdapter = this.dji;
        if (abstractTrackAdapter != null) {
            abstractTrackAdapter.a(this.djv);
            this.dji.notifyDataSetChanged();
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b((com.ximalaya.ting.android.opensdk.player.service.c) this.dji);
            com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this.dji);
            com.ximalaya.ting.android.opensdk.player.a.eS(eY()).a(this.dji);
        }
        com.ximalaya.ting.android.host.manager.bundleframework.route.action.i.b.a aVar = this.djn;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.host.manager.bundleframework.route.action.i.b.a aVar = this.djn;
        if (aVar != null) {
            aVar.a((com.ximalaya.ting.android.host.b.m) null);
            this.djn.a((com.ximalaya.ting.android.host.b.b) null);
        }
        if (this.dji != null && eY() != null) {
            com.ximalaya.ting.android.host.util.p.getDownloadService().unRegisterDownloadCallback(this.dji);
            com.ximalaya.ting.android.opensdk.player.a.eS(eY()).b((com.ximalaya.ting.android.opensdk.player.a.b) this.dji);
            com.ximalaya.ting.android.opensdk.player.a.eS(eY()).c(this.dji);
        }
        if (Nz() != null) {
            Nz().b(this.dhn);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
        com.ximalaya.ting.android.host.manager.bundleframework.route.action.i.b.a aVar = this.djn;
        if (aVar != null) {
            aVar.a((com.ximalaya.ting.android.host.b.b) null);
            this.djn.a((com.ximalaya.ting.android.host.b.m) null);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void a(BaseFragment.a aVar) {
        super.a(aVar);
        if (aVar == BaseFragment.a.LOADING) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14, -1);
            layoutParams.addRule(10, -1);
            layoutParams.setMargins(0, 150, 0, 0);
            wI().setLayoutParams(layoutParams);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View wI() {
        if (this.diR == null) {
            this.diR = super.wI();
        }
        return this.diR;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList$4, reason: invalid class name */
    class AnonymousClass4 implements com.ximalaya.ting.android.host.b.g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AlbumFragmentNewList.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList$12", "android.view.View", "v", "", "void"), 1323);
        }

        AnonymousClass4() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if (AlbumFragmentNewList.this.bGW == null || AlbumFragmentNewList.this.bGW.getRefreshableView() == 0) {
                return;
            }
            ((ListView) AlbumFragmentNewList.this.bGW.getRefreshableView()).setSelection(0);
        }

        @Override // com.ximalaya.ting.android.host.b.g.a
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void b(LoginInfoModelNew loginInfoModelNew) {
        if (getView() != null) {
            getView().post(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewList.5
                @Override // java.lang.Runnable
                public void run() throws Exception {
                    AlbumFragmentNewList.this.loadData();
                }
            });
        }
    }
}
