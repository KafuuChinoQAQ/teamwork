package com.ximalaya.ting.lite.main.download;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.v;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.base.BaseFragmentInMain;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadedAlbumTrackListFragment extends BaseFragmentInMain implements View.OnClickListener, AdapterView.OnItemClickListener, IDownloadTaskCallback {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private RefreshLoadMoreListView bGW;
    private long ddL;
    private TextView djc;
    private DownloadedTrackAdapter dlF;
    private TextView dmZ;
    private boolean dmw;
    private ImageButton dna;
    private TextView dnb;
    private TextView dnc;
    private RelativeLayout dnd;
    private long dne;
    private boolean dnf;
    private boolean dng;
    private TextView dnj;
    private View dnk;
    private boolean ddJ = false;
    private boolean dnh = false;
    private boolean dni = false;
    private com.ximalaya.ting.android.opensdk.player.service.c djv = new com.ximalaya.ting.android.opensdk.player.service.c() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.1
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Ki() {
        }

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
        public void a(PlayableModel playableModel, PlayableModel playableModel2) {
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
        public void Kh() {
            DownloadedAlbumTrackListFragment.this.fV(false);
        }
    };

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DownloadedAlbumTrackListFragment.java", DownloadedAlbumTrackListFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment", "android.view.View", "v", "", "void"), 557);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 763);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDownloadProgress(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onUpdateTrack(BaseDownloadTask baseDownloadTask) {
    }

    public static DownloadedAlbumTrackListFragment o(long j, long j2) {
        DownloadedAlbumTrackListFragment downloadedAlbumTrackListFragment = new DownloadedAlbumTrackListFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("album_id", j);
        bundle.putLong("albumUid", j2);
        downloadedAlbumTrackListFragment.setArguments(bundle);
        return downloadedAlbumTrackListFragment;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            com.ximalaya.ting.android.framework.g.g.fy("DownloadedAlbumTrackListFragment args is null");
        } else {
            this.ddL = arguments.getLong("album_id");
            this.dne = arguments.getLong("albumUid");
            this.dmw = arguments.getBoolean("play_first");
        }
        this.dna = (ImageButton) findViewById(com.ximalaya.ting.android.a.a.f.main_image_jump_top);
        this.dna.setOnClickListener(this);
        this.dlF = new DownloadedTrackAdapter(this.mActivity, null, false);
        this.dlF.setTrackType(6);
        this.bGW = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
        this.bGW.setMode(PullToRefreshBase.Mode.DISABLED);
        this.bGW.setOnItemClickListener(this);
        this.bGW.setAdapter(this.dlF);
        this.bGW.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.2
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (i > 2) {
                    DownloadedAlbumTrackListFragment.this.dna.setVisibility(0);
                } else {
                    DownloadedAlbumTrackListFragment.this.dna.setVisibility(4);
                }
            }
        });
        this.dnd = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_rl_manage_container);
        this.dmZ = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_sort);
        this.dmZ.setOnClickListener(this);
        this.dnj = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_batch_search);
        this.dnj.setOnClickListener(this);
        this.dnk = findViewById(com.ximalaya.ting.android.a.a.f.main_search_divider_line);
        this.dnb = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_batch_delete);
        this.dnb.setOnClickListener(this);
        this.dnc = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_drag_sort);
        this.dnc.setOnClickListener(this);
        this.djc = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_last_played_view);
        this.djc.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fX(boolean z) {
        com.ximalaya.ting.android.host.util.e.i.a(z ? 0 : 4, this.dnj, this.dnk);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (this.ddJ) {
            return;
        }
        this.ddJ = true;
        awh();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_downloaded_album_track_list;
    }

    private void awh() {
        new a(this).o(new Void[0]);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onCancel(BaseDownloadTask baseDownloadTask) {
        loadData();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onComplete(BaseDownloadTask baseDownloadTask) {
        loadData();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onStartNewTask(BaseDownloadTask baseDownloadTask) {
        loadData();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onError(BaseDownloadTask baseDownloadTask) {
        loadData();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDelete() {
        loadData();
    }

    private static class a extends com.ximalaya.ting.android.opensdk.util.j<Void, Void, List<Track>> {
        private WeakReference<DownloadedAlbumTrackListFragment> dmY;
        private boolean dnn;
        private boolean dno = false;

        a(DownloadedAlbumTrackListFragment downloadedAlbumTrackListFragment) {
            this.dmY = new WeakReference<>(downloadedAlbumTrackListFragment);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<Track> doInBackground(Void... voidArr) {
            try {
                DownloadedAlbumTrackListFragment downloadedAlbumTrackListFragment = this.dmY.get();
                List<Track> downloadedTrackListInAlbum = downloadedAlbumTrackListFragment != null ? com.ximalaya.ting.android.host.util.p.getDownloadService().getDownloadedTrackListInAlbum(downloadedAlbumTrackListFragment.ddL) : null;
                if (downloadedTrackListInAlbum == null) {
                    return null;
                }
                Iterator<Track> it = downloadedTrackListInAlbum.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next().getOrderPositionInAlbum() > 0) {
                        this.dno = true;
                        break;
                    }
                }
                try {
                    if (this.dno) {
                        Collections.sort(downloadedTrackListInAlbum, new Comparator<Track>() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.a.1
                            @Override // java.util.Comparator
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public int compare(Track track, Track track2) {
                                if (track.getOrderPositionInAlbum() <= 0 && track2.getOrderPositionInAlbum() <= 0) {
                                    return track.getDownloadCreated() > track2.getDownloadCreated() ? 1 : -1;
                                }
                                if (track.getOrderPositionInAlbum() > 0 && track2.getOrderPositionInAlbum() > 0) {
                                    return track.getOrderPositionInAlbum() - track2.getOrderPositionInAlbum();
                                }
                                return track2.getOrderPositionInAlbum() - track.getOrderPositionInAlbum();
                            }
                        });
                    } else {
                        Collections.sort(downloadedTrackListInAlbum, new Comparator<Track>() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.a.2
                            @Override // java.util.Comparator
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public int compare(Track track, Track track2) {
                                return track.getOrderNum() - track2.getOrderNum();
                            }
                        });
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.dnn = !this.dno && com.ximalaya.ting.android.host.util.c.a.ai(downloadedTrackListInAlbum);
                return downloadedTrackListInAlbum;
            } catch (NullPointerException unused) {
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(List<Track> list) {
            DownloadedAlbumTrackListFragment downloadedAlbumTrackListFragment = this.dmY.get();
            if (downloadedAlbumTrackListFragment == null) {
                return;
            }
            downloadedAlbumTrackListFragment.ddJ = false;
            if (!downloadedAlbumTrackListFragment.IX() || downloadedAlbumTrackListFragment.dlF == null) {
                return;
            }
            downloadedAlbumTrackListFragment.aM(list);
            if (this.dnn) {
                downloadedAlbumTrackListFragment.aN(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aM(final List<Track> list) {
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.3
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                if (!com.ximalaya.ting.android.host.util.p.getDownloadService().isFetchDataBase()) {
                    DownloadedAlbumTrackListFragment.this.a(BaseFragment.a.OK);
                }
                List list2 = list;
                if (list2 != null) {
                    DownloadedAlbumTrackListFragment.this.fX(list2.size() > 20);
                    if (list.size() == 0) {
                        if (DownloadedAlbumTrackListFragment.this.dlF != null) {
                            DownloadedAlbumTrackListFragment.this.dlF.clear();
                        }
                        if (com.ximalaya.ting.android.host.util.p.getDownloadService().isFetchDataBase()) {
                            return;
                        }
                        DownloadedAlbumTrackListFragment.this.a(BaseFragment.a.NOCONTENT);
                        return;
                    }
                    int i = com.ximalaya.ting.android.opensdk.util.m.fr(DownloadedAlbumTrackListFragment.this.eY()).getInt("download_album_soundlist_order" + DownloadedAlbumTrackListFragment.this.ddL, 1);
                    DownloadedAlbumTrackListFragment.this.nI(i);
                    if (DownloadedAlbumTrackListFragment.this.dlF != null) {
                        DownloadedAlbumTrackListFragment.this.dlF.clear();
                        DownloadedAlbumTrackListFragment.this.dlF.J(DownloadedAlbumTrackListFragment.this.f(i, list));
                    }
                    DownloadedAlbumTrackListFragment.this.setTitle("详情");
                    DownloadedAlbumTrackListFragment.this.awE();
                    DownloadedAlbumTrackListFragment.this.awD();
                    return;
                }
                DownloadedAlbumTrackListFragment.this.a(BaseFragment.a.NOCONTENT);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awD() {
        if (this.dmw) {
            this.dmw = false;
            DownloadedTrackAdapter downloadedTrackAdapter = this.dlF;
            if (downloadedTrackAdapter != null) {
                List<Track> listData = downloadedTrackAdapter.getListData();
                if (com.ximalaya.ting.android.host.util.a.l.c(listData)) {
                    return;
                }
                int iIndexOf = listData.indexOf(com.ximalaya.ting.android.opensdk.player.a.eS(eY()).bc(this.ddL));
                if (iIndexOf >= 0) {
                    com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).h(listData, iIndexOf);
                } else {
                    com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).h(listData, 0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Track> f(int i, List<Track> list) {
        ArrayList arrayList = new ArrayList();
        if (i == 1) {
            return list;
        }
        arrayList.addAll(list);
        Collections.reverse(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aN(final List<Track> list) {
        if (list == null || !com.ximalaya.ting.android.host.util.c.c.eB(eY())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            Track track = list.get(i);
            if (i != 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(track.getDataId());
        }
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(this.ddL));
        map.put(Oauth2AccessToken.KEY_UID, String.valueOf(this.dne));
        map.put("trackIds", sb.toString());
        com.ximalaya.ting.lite.main.d.a.v(map, new com.ximalaya.ting.android.opensdk.b.c<Map<String, Integer>>() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Map<String, Integer> map2) {
                if (!DownloadedAlbumTrackListFragment.this.IX() || map2 == null || map2.isEmpty()) {
                    return;
                }
                DownloadedAlbumTrackListFragment.this.a((List<Track>) list, map2);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                com.ximalaya.ting.android.framework.g.g.fy(str);
            }
        });
    }

    private static class b extends com.ximalaya.ting.android.opensdk.util.j<Void, Void, List<Track>> {
        private WeakReference<DownloadedAlbumTrackListFragment> dmY;
        private List<Track> dnq;
        private Map<String, Integer> dnr;

        b(DownloadedAlbumTrackListFragment downloadedAlbumTrackListFragment, List<Track> list, Map<String, Integer> map) {
            this.dmY = new WeakReference<>(downloadedAlbumTrackListFragment);
            this.dnq = list;
            this.dnr = map;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<Track> doInBackground(Void... voidArr) {
            for (Track track : this.dnq) {
                Integer num = this.dnr.get(track.getDataId() + "");
                if (num != null) {
                    track.setOrderNum(num.intValue());
                    com.ximalaya.ting.android.downloadservice.d.d(track);
                }
            }
            com.ximalaya.ting.android.host.util.c.a.ah(this.dnq);
            return this.dnq;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(List<Track> list) {
            DownloadedAlbumTrackListFragment downloadedAlbumTrackListFragment = this.dmY.get();
            if (downloadedAlbumTrackListFragment == null || !downloadedAlbumTrackListFragment.IX() || downloadedAlbumTrackListFragment.dlF == null) {
                return;
            }
            downloadedAlbumTrackListFragment.aM(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Track> list, Map<String, Integer> map) {
        new b(this, list, map).o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nI(int i) {
        if (i == 1) {
            this.dmZ.setCompoundDrawablesWithIntrinsicBounds(0, 0, com.ximalaya.ting.android.a.a.e.main_ic_download_sort_desc_selector, 0);
            this.dmZ.setText(getString(com.ximalaya.ting.android.a.a.i.main_sort_asc));
            this.dnf = true;
        } else if (i == -1) {
            this.dmZ.setCompoundDrawablesWithIntrinsicBounds(0, 0, com.ximalaya.ting.android.a.a.e.main_ic_download_sort_asc_selector, 0);
            this.dmZ.setText(getString(com.ximalaya.ting.android.a.a.i.main_sort_desc));
            this.dnf = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(DownloadedAlbumTrackListFragment downloadedAlbumTrackListFragment, View view, org.a.a.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_drag_sort) {
            DownloadedTrackAdapter downloadedTrackAdapter = downloadedAlbumTrackListFragment.dlF;
            if (downloadedTrackAdapter != null) {
                SoundSortFragment soundSortFragmentA = SoundSortFragment.a((ArrayList<Track>) downloadedTrackAdapter.getListData(), true);
                soundSortFragmentA.a(new com.ximalaya.ting.android.host.b.f() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.5
                    @Override // com.ximalaya.ting.android.host.b.f
                    public void a(Class<?> cls, int i, Object... objArr) {
                        if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean) && ((Boolean) objArr[0]).booleanValue()) {
                            com.ximalaya.ting.android.opensdk.util.m.fr(DownloadedAlbumTrackListFragment.this.eY()).m("download_album_soundlist_order" + DownloadedAlbumTrackListFragment.this.ddL, 1);
                        }
                        DownloadedAlbumTrackListFragment.this.loadData();
                    }
                });
                downloadedAlbumTrackListFragment.a(soundSortFragmentA, view);
                new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("专辑下载页").setSrcModule("topTool").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("手动排序").statIting("lite-event", "pageClick");
                return;
            }
            return;
        }
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_batch_delete) {
            DownloadedTrackAdapter downloadedTrackAdapter2 = downloadedAlbumTrackListFragment.dlF;
            if (downloadedTrackAdapter2 != null) {
                downloadedAlbumTrackListFragment.a(BatchDeleteFragment.k((ArrayList<Track>) downloadedTrackAdapter2.getListData()), view);
                new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("专辑下载页").setSrcModule("topTool").setItem("page").setItemId("下载批量删除页").statIting("lite-event", "pageClick");
                return;
            }
            return;
        }
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_last_played_view) {
            downloadedAlbumTrackListFragment.dV(view);
            downloadedAlbumTrackListFragment.dng = true;
            return;
        }
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_sort) {
            DownloadedTrackAdapter downloadedTrackAdapter3 = downloadedAlbumTrackListFragment.dlF;
            if (downloadedTrackAdapter3 == null || downloadedTrackAdapter3.getListData() == null || downloadedAlbumTrackListFragment.dlF.getListData().size() <= 1) {
                return;
            }
            com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(downloadedAlbumTrackListFragment.eY());
            int i = mVarFr.getInt("download_album_soundlist_order" + downloadedAlbumTrackListFragment.ddL, 1);
            if (i == -1) {
                mVarFr.m("download_album_soundlist_order" + downloadedAlbumTrackListFragment.ddL, 1);
                i = 1;
            } else if (i == 1) {
                mVarFr.m("download_album_soundlist_order" + downloadedAlbumTrackListFragment.ddL, -1);
                i = -1;
            }
            downloadedAlbumTrackListFragment.nI(i);
            Collections.reverse(downloadedAlbumTrackListFragment.dlF.getListData());
            downloadedAlbumTrackListFragment.dlF.notifyDataSetChanged();
            new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("专辑下载页").setSrcModule("topTool").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("排序").statIting("lite-event", "pageClick");
            return;
        }
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_last_played_view) {
            downloadedAlbumTrackListFragment.dV(view);
            downloadedAlbumTrackListFragment.dng = true;
            return;
        }
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_image_jump_top) {
            RefreshLoadMoreListView refreshLoadMoreListView = downloadedAlbumTrackListFragment.bGW;
            if (refreshLoadMoreListView == null || refreshLoadMoreListView.getRefreshableView() == 0) {
                return;
            }
            ((ListView) downloadedAlbumTrackListFragment.bGW.getRefreshableView()).smoothScrollToPosition(0);
            return;
        }
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_batch_search) {
            Fragment fragmentAH = com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UY() != null ? com.ximalaya.ting.android.host.manager.bundleframework.route.a.j.UX().UY().aH(downloadedAlbumTrackListFragment.ddL) : null;
            if (fragmentAH != null) {
                downloadedAlbumTrackListFragment.F(fragmentAH);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new n(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void aa(final Track track) {
        if (track == null) {
            return;
        }
        new com.ximalaya.ting.android.framework.view.dialog.a(this.mActivity).D("声音已被其它清理软件误删，要避免该问题，请勿清除喜马拉雅应用数据").fN("重新下载").a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.7
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                if (com.ximalaya.ting.android.xmutil.f.fM(DownloadedAlbumTrackListFragment.this.mActivity) != com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_INVALID) {
                    if (DownloadedAlbumTrackListFragment.this.dlF != null) {
                        if (TextUtils.isEmpty(track.getDownloadUrl())) {
                            HashMap map = new HashMap();
                            StringBuilder sb = new StringBuilder();
                            sb.append(track.getAnnouncer() != null ? track.getAnnouncer().getAnnouncerId() : 0L);
                            sb.append("");
                            map.put(Oauth2AccessToken.KEY_UID, sb.toString());
                            map.put("device", "android");
                            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
                            map.put("traceId", v.getTraceId());
                            map.put(com.ximalaya.ting.android.host.xdcs.a.b.START_TIME, "" + System.currentTimeMillis());
                            map.put("sequenceId", track.getSequenceId());
                            map.put("sendDataTime ", "" + System.currentTimeMillis());
                            map.put("clientTraffic ", "" + track.getDownloadedSize());
                            long downloadedSize = track.getDownloadedSize();
                            long downloadSize = track.getDownloadSize();
                            map.put("downloadPercent", (downloadSize != 0 ? (downloadedSize * 100) / downloadSize : 0L) + "");
                            CommonRequestM.getInstanse().getDownloadTrackInfo(map, new com.ximalaya.ting.android.opensdk.b.c<Track>() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.7.1
                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                                public void onSuccess(Track track2) {
                                    if (track2 != null) {
                                        track2.setPlayCount(track.getPlayCount());
                                        track2.setFavoriteCount(track.getFavoriteCount());
                                        track2.setCommentCount(track.getCommentCount());
                                        track2.setCoverUrlLarge(track.getCoverUrlLarge());
                                        track2.setCoverUrlMiddle(track.getCoverUrlMiddle());
                                        track2.setCoverUrlSmall(track.getCoverUrlSmall());
                                        if (!track2.isPaid() && TextUtils.isEmpty(track2.getDownloadUrl())) {
                                            com.ximalaya.ting.android.framework.c.o.O("download", "resource=DownloadedTrackListFragment1;track={" + track2.toString() + "}");
                                        }
                                        if ((!track2.isPayTrack() || track2.isAuthorized()) && com.ximalaya.ting.android.host.util.p.getDownloadService().addTask(track2) && DownloadedAlbumTrackListFragment.this.dlF != null) {
                                            DownloadedAlbumTrackListFragment.this.dlF.getListData().remove(track);
                                            DownloadedAlbumTrackListFragment.this.dlF.notifyDataSetChanged();
                                            com.ximalaya.ting.android.framework.g.g.fA("重新加入下载列表");
                                            return;
                                        }
                                        com.ximalaya.ting.android.framework.g.g.fz("重新下载失败");
                                    }
                                }

                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onError(int i, String str) {
                                    com.ximalaya.ting.android.framework.g.g.fz("重新下载失败");
                                }
                            });
                            return;
                        }
                        if (!track.isPaid() && TextUtils.isEmpty(track.getDownloadUrl())) {
                            com.ximalaya.ting.android.framework.c.o.O("download", "resource=DownloadedTrackListFragment2;track={" + track.toString() + "}");
                        }
                        if (com.ximalaya.ting.android.host.util.p.getDownloadService().addTask(track)) {
                            DownloadedAlbumTrackListFragment.this.dlF.getListData().remove(track);
                            DownloadedAlbumTrackListFragment.this.dlF.notifyDataSetChanged();
                            return;
                        } else {
                            com.ximalaya.ting.android.framework.g.g.fz("重新下载失败");
                            return;
                        }
                    }
                    return;
                }
                com.ximalaya.ting.android.framework.g.g.fz("没有网络");
            }
        }).fO("删除").b(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.6
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                if (DownloadedAlbumTrackListFragment.this.dlF != null) {
                    DownloadedAlbumTrackListFragment.this.dlF.getListData().remove(track);
                    DownloadedAlbumTrackListFragment.this.dlF.notifyDataSetChanged();
                    com.ximalaya.ting.android.host.util.p.getDownloadService().deleteDownloadedTasks(track);
                }
            }
        }).cY(false).Lb().Ld();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(DownloadedAlbumTrackListFragment downloadedAlbumTrackListFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        RefreshLoadMoreListView refreshLoadMoreListView = downloadedAlbumTrackListFragment.bGW;
        if (refreshLoadMoreListView == null) {
            return;
        }
        int headerViewsCount = i - ((ListView) refreshLoadMoreListView.getRefreshableView()).getHeaderViewsCount();
        DownloadedTrackAdapter downloadedTrackAdapter = downloadedAlbumTrackListFragment.dlF;
        if (downloadedTrackAdapter == null || headerViewsCount < 0 || downloadedTrackAdapter.getCount() <= headerViewsCount) {
            return;
        }
        Track track = (Track) downloadedAlbumTrackListFragment.dlF.getItem(headerViewsCount);
        if (track != null && TextUtils.isEmpty(track.getDownloadedSaveFilePath())) {
            downloadedAlbumTrackListFragment.aa(track);
        } else if (track != null && !new File(track.getDownloadedSaveFilePath()).exists()) {
            downloadedAlbumTrackListFragment.aa(track);
        } else {
            downloadedAlbumTrackListFragment.S(view, headerViewsCount);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new o(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void dV(View view) {
        DownloadedTrackAdapter downloadedTrackAdapter = this.dlF;
        if (downloadedTrackAdapter != null) {
            List<Track> listData = downloadedTrackAdapter.getListData();
            if (com.ximalaya.ting.android.host.util.a.l.c(listData)) {
                return;
            }
            Track trackBc = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).bc(this.ddL);
            if (listData.contains(trackBc)) {
                S(view, listData.indexOf(trackBc));
                fV(false);
            }
        }
    }

    private void S(View view, int i) {
        DownloadedTrackAdapter downloadedTrackAdapter = this.dlF;
        int i2 = 0;
        if (downloadedTrackAdapter == null || i < 0 || downloadedTrackAdapter.getCount() <= i) {
            return;
        }
        Iterator<Track> it = this.dlF.getListData().iterator();
        while (it.hasNext()) {
            it.next().setPlaySource(16);
        }
        if (eY() != null) {
            int size = this.dlF.getListData().size();
            if (size > 200) {
                int i3 = i + 100;
                if (i3 <= size) {
                    size = i3;
                }
                int i4 = i - 100;
                if (i4 >= 0) {
                    i = 100;
                    i2 = i4;
                }
                com.ximalaya.ting.android.host.util.c.d.a((Context) eY(), aO(this.dlF.getListData().subList(i2, size)), i, true, view);
                return;
            }
            com.ximalaya.ting.android.host.util.c.d.a((Context) eY(), aO(this.dlF.getListData()), i, true, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fV(boolean z) {
        if (z) {
            TextView textView = this.djc;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.djc;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    private com.ximalaya.ting.android.opensdk.model.track.a<Track> aO(List<Track> list) {
        com.ximalaya.ting.android.opensdk.model.track.a<Track> aVar = new com.ximalaya.ting.android.opensdk.model.track.a<>();
        aVar.setTracks(list);
        HashMap map = new HashMap();
        map.put("local_is_asc", String.valueOf(!this.dnf));
        aVar.setParams(map);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awE() {
        DownloadedTrackAdapter downloadedTrackAdapter = this.dlF;
        if (downloadedTrackAdapter != null) {
            List<Track> listData = downloadedTrackAdapter.getListData();
            if (!com.ximalaya.ting.android.host.util.a.l.c(listData)) {
                final Track trackBc = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).bc(this.ddL);
                if (listData.contains(trackBc) && !com.ximalaya.ting.android.host.util.c.d.c(this.mContext, trackBc)) {
                    TextView textView = this.djc;
                    if (textView == null || this.dng) {
                        return;
                    }
                    textView.setVisibility(0);
                    this.djc.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.download.DownloadedAlbumTrackListFragment.8
                        @Override // java.lang.Runnable
                        public void run() {
                            if (DownloadedAlbumTrackListFragment.this.djc != null) {
                                DownloadedAlbumTrackListFragment.this.djc.setText("继续播放：" + trackBc.getTrackTitle());
                            }
                        }
                    }, 350L);
                    return;
                }
                TextView textView2 = this.djc;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    return;
                }
                return;
            }
            TextView textView3 = this.djc;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        if (!this.dnh) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b((com.ximalaya.ting.android.opensdk.player.service.c) this.dlF);
            com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this);
            DownloadedTrackAdapter downloadedTrackAdapter = this.dlF;
            if (downloadedTrackAdapter != null) {
                downloadedTrackAdapter.a(this.djv);
            }
            if (this.dni) {
                this.dni = false;
            } else {
                loadData();
            }
            this.dnh = true;
        }
        DownloadedTrackAdapter downloadedTrackAdapter2 = this.dlF;
        if (downloadedTrackAdapter2 != null) {
            downloadedTrackAdapter2.notifyDataSetChanged();
            if (this.dlF.awG()) {
                Mr();
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.dnh) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).c(this.dlF);
            com.ximalaya.ting.android.host.util.p.getDownloadService().unRegisterDownloadCallback(this);
            DownloadedTrackAdapter downloadedTrackAdapter = this.dlF;
            if (downloadedTrackAdapter != null) {
                downloadedTrackAdapter.a((com.ximalaya.ting.android.opensdk.player.service.c) null);
            }
            this.dnh = false;
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z || this.dlF == null || this.dnh) {
            return;
        }
        loadData();
        com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this);
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b((com.ximalaya.ting.android.opensdk.player.service.c) this.dlF);
        this.dnh = true;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void a(BaseFragment.a aVar) {
        super.a(aVar);
        if (aVar == BaseFragment.a.NOCONTENT) {
            this.dnd.setVisibility(4);
        } else if (aVar == BaseFragment.a.OK) {
            this.dnd.setVisibility(0);
        }
    }
}
