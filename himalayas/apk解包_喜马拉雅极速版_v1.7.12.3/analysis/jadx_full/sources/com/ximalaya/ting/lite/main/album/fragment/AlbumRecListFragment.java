package com.ximalaya.ting.lite.main.album.fragment;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.album.adapter.MultiSubscribeAlbumAdapter;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumRecListFragment extends BaseFragment2 implements AdapterView.OnItemClickListener, com.ximalaya.ting.android.framework.view.refreshload.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private RefreshLoadMoreListView bGW;
    private RelativeLayout djT;
    private MultiSubscribeAlbumAdapter djU;
    private long albumId = -1;
    private long trackId = -1;
    private boolean djV = false;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AlbumRecListFragment.java", AlbumRecListFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumRecListFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 247);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "albumRecList";
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
    }

    public static Bundle bA(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("key_album_id", j);
        bundle.putBoolean("key_need_title_bar", false);
        return bundle;
    }

    public static Bundle bB(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("key_album_id", j);
        bundle.putBoolean("key_need_title_bar", true);
        return bundle;
    }

    public static Bundle bC(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("key_track_id", j);
        bundle.putBoolean("key_need_title_bar", true);
        return bundle;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.albumId = arguments.getLong("key_album_id", -1L);
            this.trackId = arguments.getLong("key_track_id", -1L);
            this.djV = arguments.getBoolean("key_need_title_bar", true);
        }
        cM(this.djV);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.djT = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_title_bar);
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_innerscrollview);
        this.djU = new MultiSubscribeAlbumAdapter(this.mActivity, null);
        this.djU.jP(26);
        this.bGW.setAdapter(this.djU);
        this.bGW.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        this.bGW.setOnRefreshLoadMoreListener(this);
        this.bGW.setPaddingForStatusBar(false);
        this.bGW.setOnItemClickListener(this);
        if (this.djV) {
            this.djT.setVisibility(0);
            setTitle("相似推荐");
        } else {
            this.djT.setVisibility(8);
        }
        gf("未找到相似节目");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        a(this);
    }

    private static void a(AlbumRecListFragment albumRecListFragment) {
        if (albumRecListFragment == null) {
            return;
        }
        WeakReference weakReference = new WeakReference(albumRecListFragment);
        HashMap map = new HashMap();
        map.put("device", "android");
        RefreshLoadMoreListView refreshLoadMoreListView = albumRecListFragment.bGW;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setHasMoreNoFooterView(false);
        }
        albumRecListFragment.a(BaseFragment.a.LOADING);
        map.put("scale", "1");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(albumRecListFragment.mContext));
        map.put("device", "android");
        map.put("network", CommonRequestM.getInstanse().getNetWorkType());
        map.put("operator", com.ximalaya.ting.android.xmutil.f.eF(albumRecListFragment.mContext) + "");
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(albumRecListFragment.mContext));
        map.put("appid", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        Map<String, String> mapH = com.ximalaya.ting.android.host.util.n.H(map);
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            mapH.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(weakReference);
        if (albumRecListFragment.trackId >= 0) {
            mapH.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, albumRecListFragment.trackId + "");
            com.ximalaya.ting.lite.main.d.a.n(mapH, anonymousClass1);
            return;
        }
        mapH.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, albumRecListFragment.albumId + "");
        com.ximalaya.ting.lite.main.d.a.m(mapH, anonymousClass1);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.AlbumRecListFragment$1, reason: invalid class name */
    class AnonymousClass1 implements com.ximalaya.ting.android.opensdk.b.c<List<AlbumM>> {
        final /* synthetic */ WeakReference bOI;

        AnonymousClass1(WeakReference weakReference) {
            this.bOI = weakReference;
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final List<AlbumM> list) {
            AlbumRecListFragment albumRecListFragment;
            WeakReference weakReference = this.bOI;
            if (weakReference == null || (albumRecListFragment = (AlbumRecListFragment) weakReference.get()) == null) {
                return;
            }
            albumRecListFragment.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumRecListFragment.1.1
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    AlbumRecListFragment albumRecListFragment2;
                    if (AnonymousClass1.this.bOI == null || (albumRecListFragment2 = (AlbumRecListFragment) AnonymousClass1.this.bOI.get()) == null) {
                        return;
                    }
                    com.ximalaya.ting.android.host.manager.z.a.a(albumRecListFragment2, (List<AlbumM>) list, new com.ximalaya.ting.android.host.manager.z.a.e() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumRecListFragment.1.1.1
                        @Override // com.ximalaya.ting.android.host.manager.z.a.e
                        public void ag(List<AlbumM> list2) {
                            AlbumRecListFragment albumRecListFragment3;
                            if (AnonymousClass1.this.bOI == null || (albumRecListFragment3 = (AlbumRecListFragment) AnonymousClass1.this.bOI.get()) == null || !albumRecListFragment3.IX()) {
                                return;
                            }
                            albumRecListFragment3.djU.clear();
                            if (list2 != null && !list2.isEmpty()) {
                                if (albumRecListFragment3.djU.getListData() == null) {
                                    albumRecListFragment3.a(BaseFragment.a.NOCONTENT);
                                    albumRecListFragment3.bGW.onRefreshComplete();
                                    return;
                                } else {
                                    albumRecListFragment3.a(BaseFragment.a.OK);
                                    albumRecListFragment3.djU.getListData().addAll(list2);
                                    albumRecListFragment3.djU.notifyDataSetChanged();
                                    albumRecListFragment3.bGW.dg(false);
                                    return;
                                }
                            }
                            albumRecListFragment3.a(BaseFragment.a.NOCONTENT);
                            albumRecListFragment3.bGW.onRefreshComplete();
                        }
                    });
                }
            });
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        public void onError(int i, String str) {
            AlbumRecListFragment albumRecListFragment;
            WeakReference weakReference = this.bOI;
            if (weakReference == null || (albumRecListFragment = (AlbumRecListFragment) weakReference.get()) == null || !albumRecListFragment.IX()) {
                return;
            }
            com.ximalaya.ting.android.framework.g.g.fz(str);
            albumRecListFragment.a(BaseFragment.a.NETWOEKERROR);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_album_new_reclist;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(AlbumRecListFragment albumRecListFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        int headerViewsCount = i - ((ListView) albumRecListFragment.bGW.getRefreshableView()).getHeaderViewsCount();
        if (headerViewsCount < 0 || headerViewsCount >= albumRecListFragment.djU.getCount()) {
            return;
        }
        Object item = albumRecListFragment.djU.getItem(headerViewsCount);
        if (item instanceof AlbumM) {
            AlbumM albumM = (AlbumM) item;
            com.ximalaya.ting.android.host.manager.z.a.b(new com.ximalaya.ting.android.host.b.f() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumRecListFragment.2
                @Override // com.ximalaya.ting.android.host.b.f
                public void a(Class<?> cls, int i2, Object... objArr) {
                    if (objArr == null || objArr[0] == null || objArr[1] == null || ((Integer) objArr[0]).intValue() != 4097) {
                        return;
                    }
                    AlbumM albumM2 = (AlbumM) objArr[1];
                    List<Album> listData = AlbumRecListFragment.this.djU.getListData();
                    if (com.ximalaya.ting.android.host.util.a.l.c(listData)) {
                        return;
                    }
                    for (Album album : listData) {
                        if (album.getId() == albumM2.getId() && (album instanceof AlbumM)) {
                            ((AlbumM) album).setFavorite(albumM2.isFavorite());
                            AlbumRecListFragment.this.djU.notifyDataSetChanged();
                            return;
                        }
                    }
                }
            });
            com.ximalaya.ting.android.host.manager.z.a.a(albumM, 99, 99, albumM.getRecommentSrc(), albumM.getRecTrack(), -1, albumRecListFragment.eY());
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new r(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void a(BaseFragment.a aVar) {
        super.a(aVar);
        if (this.djV) {
            return;
        }
        View view = null;
        switch (aVar) {
            case NETWOEKERROR:
                view = this.brY;
                break;
            case NOCONTENT:
                view = this.brZ;
                break;
            case LOADING:
                view = this.brX;
                break;
        }
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 17;
            layoutParams2.bottomMargin = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 100.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void onRefresh() {
        this.bGW.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumRecListFragment.3
            @Override // java.lang.Runnable
            public void run() {
                if (AlbumRecListFragment.this.IX()) {
                    AlbumRecListFragment.this.bGW.dg(true);
                    AlbumRecListFragment.this.bGW.setHasMoreNoFooterView(false);
                }
            }
        }, 500L);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }
}
