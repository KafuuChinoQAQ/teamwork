package com.ximalaya.ting.lite.main.play.dialog;

import android.R;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.ximalaya.ting.android.downloadservice.base.IDownloadCallback;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.IXmDataCallback;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.play.adapter.PlaylistAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class PlaylistFragment extends BaseDialogFragment implements View.OnClickListener, com.ximalaya.ting.android.framework.view.refreshload.a, IXmDataCallback, com.ximalaya.ting.android.opensdk.player.service.c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private TextView bEO;
    private SlideView.a brT;
    private TextView dmZ;
    private ImageView dow;
    private View dxA;
    private RefreshLoadMoreListView dxs;
    private PlaylistAdapter dxt;
    private boolean dxu;
    private TextView dxv;
    private a dxw;
    private ImageView dxx;
    private Track dxy;
    private final IDownloadCallback clC = new IDownloadCallback() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.1
        @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
        public void onDownloadProgress(Track track) {
        }

        @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
        public void onUpdateTrack(Track track) {
            PlaylistFragment.this.ayu();
        }

        @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
        public void onStartNewTask(Track track) {
            PlaylistFragment.this.ayu();
        }

        @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
        public void onError(Track track) {
            PlaylistFragment.this.ayu();
        }

        @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
        public void onComplete(Track track) {
            PlaylistFragment.this.ayu();
        }

        @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
        public void onCancel(Track track) {
            PlaylistFragment.this.ayu();
        }

        @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
        public void onDelete() {
            PlaylistFragment.this.ayu();
        }
    };
    private BroadcastReceiver dxz = new BroadcastReceiver() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.6
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                if (intent.getAction().equals("action_enter_recommend")) {
                    if (PlaylistFragment.this.IX()) {
                        PlaylistFragment.this.ayy();
                        PlaylistFragment.this.ays();
                        return;
                    }
                    return;
                }
                if (intent.getAction().equals("action_quit_recommend") && PlaylistFragment.this.IX()) {
                    PlaylistFragment.this.ayz();
                    PlaylistFragment.this.ays();
                }
            }
        }
    };

    public interface a {
        void nS(int i);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PlaylistFragment.java", PlaylistFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 181);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment", "android.view.View", "v", "", "void"), 433);
    }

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
    public boolean a(XmPlayerException xmPlayerException) {
        return false;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ays() {
        com.ximalaya.ting.android.host.manager.p.a.Xs().postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.7
            @Override // java.lang.Runnable
            public void run() {
                if (PlaylistFragment.this.IX()) {
                    PlaylistFragment.this.onRefresh();
                }
            }
        }, 2000L);
    }

    public static PlaylistFragment ayt() {
        Bundle bundle = new Bundle();
        PlaylistFragment playlistFragment = new PlaylistFragment();
        playlistFragment.setArguments(bundle);
        return playlistFragment;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        getDialog().setCanceledOnTouchOutside(true);
        Window window = getDialog().getWindow();
        if (window == null) {
            return null;
        }
        int i = com.ximalaya.ting.android.a.a.h.main_fra_playlist;
        ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R.id.content);
        View view = (View) com.ximalaya.a.c.Hm().a(new q(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        window.setLayout(-1, com.ximalaya.ting.android.framework.g.b.cn(eY()) - com.ximalaya.ting.android.framework.g.b.d(eY(), 160.0f));
        window.setGravity(80);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(com.ximalaya.ting.android.a.a.j.host_dialog_push_in_out);
        if (view == null) {
            return null;
        }
        this.dxA = view.findViewById(com.ximalaya.ting.android.a.a.f.main_root_view);
        return view;
    }

    static final View a(PlaylistFragment playlistFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        LH();
    }

    private int fS(Context context) {
        com.ximalaya.ting.android.opensdk.player.service.f.a aVarAlm = com.ximalaya.ting.android.opensdk.player.a.eS(context).alm();
        int iOrdinal = com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("play_mode", com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST.ordinal());
        if (iOrdinal != aVarAlm.ordinal()) {
            com.ximalaya.ting.android.opensdk.util.m.fr(context).m("play_mode", aVarAlm.ordinal());
            iOrdinal = aVarAlm.ordinal();
        }
        switch (com.ximalaya.ting.android.opensdk.player.service.f.a.mz(iOrdinal)) {
            case PLAY_MODEL_LIST:
                return com.ximalaya.ting.android.a.a.i.main_play_model_list;
            case PLAY_MODEL_SINGLE_LOOP:
                return com.ximalaya.ting.android.a.a.i.main_play_model_single_loop;
            case PLAY_MODEL_RANDOM:
                return com.ximalaya.ting.android.a.a.i.main_play_model_random;
            case PLAY_MODEL_LIST_LOOP:
                return com.ximalaya.ting.android.a.a.i.main_play_model_list_loop;
            default:
                return com.ximalaya.ting.android.a.a.i.main_play_model_list_loop;
        }
    }

    private int nR(int i) {
        switch (com.ximalaya.ting.android.opensdk.player.service.f.a.mz(i)) {
            case PLAY_MODEL_LIST:
                return com.ximalaya.ting.android.a.a.e.host_playmode_loop;
            case PLAY_MODEL_SINGLE_LOOP:
                return com.ximalaya.ting.android.a.a.e.host_playmode_single;
            case PLAY_MODEL_RANDOM:
                return com.ximalaya.ting.android.a.a.e.host_playmode_random;
            case PLAY_MODEL_LIST_LOOP:
                return com.ximalaya.ting.android.a.a.e.host_playmode_order;
            default:
                return com.ximalaya.ting.android.a.a.e.host_playmode_loop;
        }
    }

    public void fT(Context context) {
        com.ximalaya.ting.android.opensdk.player.service.f.a aVar;
        int i;
        switch (com.ximalaya.ting.android.opensdk.player.service.f.a.mz(com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("play_mode", com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST.ordinal()))) {
            case PLAY_MODEL_LIST:
                aVar = com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_SINGLE_LOOP;
                i = com.ximalaya.ting.android.a.a.i.main_play_model_single_loop;
                break;
            case PLAY_MODEL_SINGLE_LOOP:
                aVar = com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_RANDOM;
                i = com.ximalaya.ting.android.a.a.i.main_play_model_random;
                break;
            case PLAY_MODEL_RANDOM:
                aVar = com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST_LOOP;
                i = com.ximalaya.ting.android.a.a.i.main_play_model_list_loop;
                break;
            case PLAY_MODEL_LIST_LOOP:
                aVar = com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST;
                i = com.ximalaya.ting.android.a.a.i.main_play_model_list;
                break;
            default:
                aVar = com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST;
                i = com.ximalaya.ting.android.a.a.i.main_play_model_list;
                break;
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).a(aVar);
        int iOrdinal = aVar.ordinal();
        com.ximalaya.ting.android.opensdk.util.m.fr(context).m("play_mode", iOrdinal);
        a aVar2 = this.dxw;
        if (aVar2 != null) {
            aVar2.nS(iOrdinal);
        }
        if (IX()) {
            new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("track").setSrcModule("播放模式").setPlayMode(Ja().getString(i)).statIting("lite-event", "switchPlayMode");
            this.dxv.setText(i);
            this.dxv.setCompoundDrawablesWithIntrinsicBounds(nR(iOrdinal), 0, 0, 0);
            com.ximalaya.ting.android.framework.g.g.eQ(getString(com.ximalaya.ting.android.a.a.i.main_str_play_mode_toast, jm(i)));
        }
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onRefresh() {
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alf();
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).ald();
    }

    @Override // android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (z) {
            return;
        }
        List<Track> listAlo = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alo();
        if (listAlo != null && listAlo.size() > 0) {
            this.dxt.H(listAlo);
        }
        ayv();
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        this.bGy = 38540;
        super.onResume();
        com.ximalaya.ting.android.host.util.p.getDownloadService().registerDownloadCallback(this.clC);
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(eY());
        aVarES.b(this);
        aVarES.a(this);
        PlayableModel playableModelAlh = aVarES.alh();
        if (playableModelAlh != null && (playableModelAlh instanceof Track) && !playableModelAlh.equals(this.dxy)) {
            this.dxy = (Track) playableModelAlh;
            this.dxt.clear();
            gi(true);
            return;
        }
        ayu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ayu() {
        PlaylistAdapter playlistAdapter = this.dxt;
        if (playlistAdapter != null) {
            playlistAdapter.notifyDataSetChanged();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.host.util.p.getDownloadService().unRegisterDownloadCallback(this.clC);
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).c(this);
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_enter_recommend");
        intentFilter.addAction("action_quit_recommend");
        android.support.v4.content.c.N(eY()).a(this.dxz, intentFilter);
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        android.support.v4.content.c.N(eY()).unregisterReceiver(this.dxz);
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).a((IXmDataCallback) null);
        if (this.bIg != null) {
            this.bIg.onReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void ayv() {
        z.c((ListView) this.dxs.getRefreshableView(), ayw());
    }

    private int ayw() {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alh();
        if (playableModelAlh == null) {
            return 0;
        }
        for (int i = 0; i < this.dxt.getListData().size(); i++) {
            if (playableModelAlh.getDataId() == this.dxt.getListData().get(i).getDataId()) {
                return i;
            }
        }
        return 0;
    }

    private void ayx() {
        if (!this.dxu) {
            this.dmZ.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.a.a.e.main_album_sort_desc, 0, 0, 0);
            this.dmZ.setText(getString(com.ximalaya.ting.android.a.a.i.main_sort_asc));
            this.dxs.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        } else {
            this.dmZ.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.a.a.e.main_album_sort_asc, 0, 0, 0);
            this.dxs.setMode(PullToRefreshBase.Mode.DISABLED);
            this.dmZ.setText(getString(com.ximalaya.ting.android.a.a.i.main_sort_desc));
        }
    }

    public void a(a aVar) {
        this.dxw = aVar;
    }

    public void setOnFinishListener(SlideView.a aVar) {
        this.brT = aVar;
    }

    static final void a(PlaylistFragment playlistFragment, View view, org.a.a.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_sort) {
            com.ximalaya.ting.android.opensdk.player.a.eS(playlistFragment.eY()).alb();
            playlistFragment.gi(true);
            playlistFragment.dxu = !playlistFragment.dxu;
            playlistFragment.ayx();
            com.ximalaya.ting.android.routeservice.service.c.b bVar = (com.ximalaya.ting.android.routeservice.service.c.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.b.class);
            if (bVar != null) {
                Track track = playlistFragment.dxy;
                bVar.e((track == null || track.getAlbum() == null) ? 0L : playlistFragment.dxy.getAlbum().getAlbumId(), !playlistFragment.dxu ? 1 : 0);
            }
            PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(playlistFragment.eY()).alh();
            if (playableModelAlh instanceof Track) {
                Track track2 = (Track) playableModelAlh;
                if (!com.ximalaya.ting.android.host.util.p.getDownloadService().isDownloaded(track2) || track2.getAlbum() == null) {
                    return;
                }
                long albumId = track2.getAlbum().getAlbumId();
                if (albumId == 0) {
                    return;
                }
                com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(playlistFragment.eY());
                int i = mVarFr.getInt("download_album_soundlist_order" + albumId, 1);
                if (i == 1) {
                    mVarFr.m("download_album_soundlist_order" + albumId, -1);
                    return;
                }
                if (i == -1) {
                    mVarFr.m("download_album_soundlist_order" + albumId, 1);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new r(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        if (LQ()) {
            gi(true);
            return;
        }
        PlaylistAdapter playlistAdapter = this.dxt;
        if (playlistAdapter != null) {
            playlistAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        if (IX() && playableModel2 != null && (playableModel2 instanceof Track)) {
            if (this.dxt.be((Track) playableModel2)) {
                ayu();
            } else {
                gi(true);
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.IXmDataCallback
    public void a(final List<Track> list, final boolean z, final boolean z2) throws RemoteException {
        if (eY() == null || eY().isFinishing()) {
            return;
        }
        eY().runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.8
            @Override // java.lang.Runnable
            public void run() {
                if (PlaylistFragment.this.dxs == null) {
                    return;
                }
                PlaylistFragment.this.dxs.post(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.8.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    @SuppressLint({"NewApi"})
                    public void run() {
                        if (PlaylistFragment.this.IX()) {
                            if (list == null || list.isEmpty()) {
                                PlaylistFragment.this.dxs.onRefreshComplete();
                            }
                            int size = 0;
                            if (z2) {
                                if (list != null) {
                                    PlaylistFragment.this.dxt.J(list);
                                }
                                PlaylistFragment.this.dxs.dg(z);
                            } else {
                                if (list != null && !list.isEmpty()) {
                                    if (PlaylistFragment.this.dxt.getCount() > 0) {
                                        PlaylistFragment.this.dxt.getListData().addAll(0, list);
                                        size = list.size();
                                    } else {
                                        PlaylistFragment.this.dxt.I(list);
                                    }
                                    PlaylistFragment.this.dxt.notifyDataSetChanged();
                                }
                                PlaylistFragment.this.dxs.onRefreshComplete();
                                if (list != null && list.size() > 0) {
                                    ((ListView) PlaylistFragment.this.dxs.getRefreshableView()).setSelection(((ListView) PlaylistFragment.this.dxs.getRefreshableView()).getHeaderViewsCount() + list.size());
                                }
                                PlaylistFragment.this.dxs.setMode(z ? PullToRefreshBase.Mode.PULL_FROM_START : PullToRefreshBase.Mode.DISABLED);
                            }
                            if (z2) {
                                return;
                            }
                            ((ListView) PlaylistFragment.this.dxs.getRefreshableView()).smoothScrollToPosition((size - (((ListView) PlaylistFragment.this.dxs.getRefreshableView()).getLastVisiblePosition() - ((ListView) PlaylistFragment.this.dxs.getRefreshableView()).getFirstVisiblePosition())) + 2);
                        }
                    }
                });
            }
        });
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.IXmDataCallback
    public void c(int i, String str, boolean z) throws RemoteException {
        if (eY() == null || eY().isFinishing()) {
            return;
        }
        eY().runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.9
            @Override // java.lang.Runnable
            public void run() {
                if (PlaylistFragment.this.IX()) {
                    PlaylistFragment.this.dxs.dg(true);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void LH() {
        this.dxs = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_list_view);
        this.dxs.setOnRefreshLoadMoreListener(this);
        ((ListView) this.dxs.getRefreshableView()).setSelector(com.ximalaya.ting.android.a.a.e.host_item_selector_2);
        this.dmZ = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_sort);
        View viewFindViewById = findViewById(com.ximalaya.ting.android.a.a.f.main_playlist_topbar);
        TextView textView = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_dismiss);
        this.dxv = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_play_mode);
        this.dxx = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_rl_top_ad);
        this.dow = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_ad_tag);
        findViewById(com.ximalaya.ting.android.a.a.f.main_sort).setOnClickListener(this);
        AutoTraceHelper.d(findViewById(com.ximalaya.ting.android.a.a.f.main_sort), "");
        this.bEO = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title);
        com.ximalaya.ting.android.opensdk.model.track.a commonTrackList = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).getCommonTrackList();
        List arrayList = new ArrayList();
        if (commonTrackList != null) {
            arrayList = commonTrackList.getTracks();
        }
        if (getArguments() != null) {
            this.dxt = new PlaylistAdapter(eY(), arrayList, this);
        }
        this.dxs.setAdapter(this.dxt);
        this.dxs.post(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.10
            @Override // java.lang.Runnable
            public void run() {
                PlaylistFragment.this.ayv();
            }
        });
        this.dxu = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alc();
        ayx();
        if (com.ximalaya.ting.android.host.manager.e.Sj().Sp()) {
            ayy();
        } else {
            ayz();
        }
        this.dxs.setOnItemClickListener(new AnonymousClass11());
        textView.setOnClickListener(new AnonymousClass12());
        AutoTraceHelper.d(textView, "");
        viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.13
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        Pg();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment$11, reason: invalid class name */
    class AnonymousClass11 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlaylistFragment.java", AnonymousClass11.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment$7", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 671);
        }

        AnonymousClass11() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void a(AnonymousClass11 anonymousClass11, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            Track track;
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                int headerViewsCount = i - ((ListView) PlaylistFragment.this.dxs.getRefreshableView()).getHeaderViewsCount();
                com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(PlaylistFragment.this.eY());
                if (headerViewsCount < 0 || headerViewsCount + 1 > aVarES.alp() || (track = (Track) PlaylistFragment.this.dxt.getItem(headerViewsCount)) == null) {
                    return;
                }
                com.ximalaya.ting.android.host.util.c.d.f(PlaylistFragment.this.eY(), headerViewsCount, com.ximalaya.ting.android.host.util.p.getDownloadService().isDownloadedAndFileExist(track));
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new o(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment$12, reason: invalid class name */
    class AnonymousClass12 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlaylistFragment.java", AnonymousClass12.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment$8", "android.view.View", "v", "", "void"), 690);
        }

        AnonymousClass12() {
        }

        static final void a(AnonymousClass12 anonymousClass12, View view, org.a.a.a aVar) {
            PlaylistFragment.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new p(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ayy() {
        this.dxv.setText("智能推荐");
        this.dxv.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.a.a.e.host_playmode_recommend, 0, 0, 0);
        this.dmZ.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ayz() {
        this.dxv.setText(fS(eY()));
        this.dxv.setCompoundDrawablesWithIntrinsicBounds(nR(com.ximalaya.ting.android.opensdk.util.m.fr(eY()).getInt("play_mode", com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST.ordinal())), 0, 0, 0);
        this.dxv.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.d(this.dxv, "");
        this.dmZ.setVisibility(0);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlaylistFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment$10", "android.view.View", "v", "", "void"), 722);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            PlaylistFragment playlistFragment = PlaylistFragment.this;
            playlistFragment.fT(playlistFragment.eY());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new n(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void gi(boolean z) {
        List<Track> listAlo = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alo();
        if (listAlo != null && !listAlo.isEmpty()) {
            this.dxt.clear();
            this.dxt.J(listAlo);
            this.dxs.dg(true);
            this.dxs.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
            if (this.dxy != null) {
                z.c((ListView) this.dxs.getRefreshableView(), this.dxt.indexOf(this.dxy));
            }
        }
        if (z) {
            ayA();
        }
    }

    private void ayA() {
        Map<String, String> mapAlU;
        if (com.ximalaya.ting.android.xmutil.f.fN(getContext()) && (mapAlU = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alU()) != null && com.ximalaya.ting.android.host.util.b.e.aad().aaM().equals(mapAlU.get("track_base_url"))) {
            final boolean zE = e(mapAlU, true);
            PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).alh();
            if (playableModelAlh instanceof Track) {
                Track track = (Track) playableModelAlh;
                if (track.isAddToNextTrack() || com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).alR() || com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).alQ()) {
                    return;
                }
                if (track.getAlbum() == null || track.getAlbum().getAlbumId() <= 0) {
                    HashMap map = new HashMap();
                    map.put("device", "android");
                    map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
                    if (track.getAnnouncer() != null) {
                        map.put("trackUid", track.getAnnouncer().getAnnouncerId() + "");
                    }
                    CommonRequestM.getTrackInfoDetail(map, new com.ximalaya.ting.android.opensdk.b.c<TrackM>() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.3
                        @Override // com.ximalaya.ting.android.opensdk.b.c
                        public void onError(int i, String str) {
                        }

                        @Override // com.ximalaya.ting.android.opensdk.b.c
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void onSuccess(TrackM trackM) {
                            PlaylistFragment.this.b(trackM.getAlbum() != null ? trackM.getAlbum().getAlbumId() : 0L, trackM.getDataId(), zE);
                        }
                    });
                    return;
                }
                b(track.getAlbum().getAlbumId(), track.getDataId(), zE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(Map<String, String> map, boolean z) {
        try {
            if (com.ximalaya.ting.android.host.util.a.l.J(map)) {
                return z;
            }
            if (map.containsKey("local_is_asc")) {
                return Boolean.parseBoolean(map.get("local_is_asc"));
            }
            if (map.containsKey("asc")) {
                z = Boolean.parseBoolean(map.get("asc"));
            }
            return map.containsKey("isAsc") ? Boolean.parseBoolean(map.get("isAsc")) : z;
        } catch (Exception e) {
            e.printStackTrace();
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j, long j2, final boolean z) {
        final HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, j + "");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j2 + "");
        map.put("asc", String.valueOf(z));
        CommonRequestM.getPlayHistory(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar) {
                int iIndexOf;
                if (!PlaylistFragment.this.IX() || bVar == null || com.ximalaya.ting.android.host.util.a.l.c(bVar.getList())) {
                    return;
                }
                Map<String, String> mapAlU = com.ximalaya.ting.android.opensdk.player.a.eS(PlaylistFragment.this.getContext()).alU();
                boolean z2 = z;
                if (z2 != PlaylistFragment.this.e(mapAlU, z2)) {
                    return;
                }
                map.put("page", bVar.getPageId() + "");
                map.put("total_page", bVar.getMaxPageId() + "");
                map.put("pre_page", (bVar.getPageId() + (-1)) + "");
                List<Track> listAlo = com.ximalaya.ting.android.opensdk.player.a.eS(PlaylistFragment.this.getContext()).alo();
                ArrayList arrayList = new ArrayList();
                if (listAlo != null) {
                    for (int i = 0; i < listAlo.size(); i++) {
                        arrayList.add(Long.valueOf(listAlo.get(i).getDataId()));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < bVar.getList().size(); i2++) {
                    arrayList2.add(Long.valueOf(bVar.getList().get(i2).getDataId()));
                }
                if (arrayList.containsAll(arrayList2)) {
                    return;
                }
                try {
                    iIndexOf = bVar.getList().indexOf(com.ximalaya.ting.android.opensdk.player.a.eS(PlaylistFragment.this.getContext()).alh());
                } catch (Exception e) {
                    e.printStackTrace();
                    iIndexOf = 0;
                }
                com.ximalaya.ting.android.opensdk.player.a.eS(PlaylistFragment.this.getContext()).b(com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar), iIndexOf);
                PlaylistFragment.this.gi(false);
            }
        });
    }

    private void Pg() {
        if (LQ()) {
            this.dmZ.setVisibility(4);
            this.dxv.setVisibility(4);
            this.bEO.setVisibility(0);
            PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alh();
            if (playableModelAlh == null || !"track".equals(playableModelAlh.getKind())) {
                return;
            }
            Track track = (Track) playableModelAlh;
            if (track.getPlaySource() == 31) {
                this.bEO.setText(track.getChannelName());
                return;
            }
            return;
        }
        this.dmZ.setVisibility(com.ximalaya.ting.android.host.manager.e.Sj().Sp() ? 4 : 0);
        this.dxv.setVisibility(0);
        this.bEO.setVisibility(4);
    }

    private boolean LQ() {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).alh();
        return playableModelAlh != null && "track".equals(playableModelAlh.getKind()) && ((Track) playableModelAlh).getPlaySource() == 31;
    }
}
