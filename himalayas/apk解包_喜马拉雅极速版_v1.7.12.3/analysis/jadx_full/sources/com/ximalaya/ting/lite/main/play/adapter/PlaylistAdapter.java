package com.ximalaya.ting.lite.main.play.adapter;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.model.ad.c;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.List;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes2.dex */
public class PlaylistAdapter extends HolderAdapter<Track> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private BaseDialogFragment dwT;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("PlaylistAdapter.java", PlaylistAdapter.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.fragment.ChooseTrackQualityDialog", "", "", "", "void"), 118);
    }

    public PlaylistAdapter(Context context, List<Track> list) {
        super(context, list);
    }

    public PlaylistAdapter(Context context, List<Track> list, BaseDialogFragment baseDialogFragment) {
        super(context, list);
        this.dwT = baseDialogFragment;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(final View view, final Track track, int i, HolderAdapter.a aVar) {
        if (view.getId() != com.ximalaya.ting.android.a.a.f.main_download || track == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            if (track.isVipFirstListenTrack()) {
                com.ximalaya.ting.android.host.manager.a.c.dd(this.context);
                return;
            }
            if (track.isVipTrack() && !track.isFree()) {
                com.ximalaya.ting.android.host.manager.a.c.dd(this.context);
                return;
            } else if (track.isPaid() && !track.isFree()) {
                com.ximalaya.ting.android.host.manager.a.c.dd(this.context);
                return;
            }
        }
        if (!track.isHasCopyRight()) {
            g.fz("版权方要求，该资源在该地区无法下载");
            return;
        }
        if (p.getDownloadService().isDownloaded(track)) {
            g.fz("该声音已下载");
            return;
        }
        if (p.getDownloadService().isTrackQualitySettingActive()) {
            com.ximalaya.ting.android.host.manager.z.a.a(this.context, view, track, new com.ximalaya.ting.android.host.manager.z.a.h() { // from class: com.ximalaya.ting.lite.main.play.adapter.PlaylistAdapter.1
                @Override // com.ximalaya.ting.android.host.manager.z.a.h
                public void p(Track track2) {
                    PlaylistAdapter playlistAdapter = PlaylistAdapter.this;
                    playlistAdapter.d(playlistAdapter.context, com.ximalaya.ting.android.a.a.i.main_add_download_success, 0);
                }

                @Override // com.ximalaya.ting.android.host.manager.z.a.h
                public void onError() {
                    PlaylistAdapter playlistAdapter = PlaylistAdapter.this;
                    playlistAdapter.d(playlistAdapter.context, com.ximalaya.ting.android.a.a.i.main_add_download_fail, 0);
                }
            });
            return;
        }
        BaseDialogFragment baseDialogFragment = this.dwT;
        if (baseDialogFragment != null) {
            baseDialogFragment.dismiss();
        }
        com.ximalaya.ting.lite.main.play.fragment.a aVarA = com.ximalaya.ting.lite.main.play.fragment.a.a(this.context, new com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a() { // from class: com.ximalaya.ting.lite.main.play.adapter.PlaylistAdapter.2
            @Override // com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a
            public void avR() {
                com.ximalaya.ting.android.host.manager.z.a.a(PlaylistAdapter.this.context, view, track, new com.ximalaya.ting.android.host.manager.z.a.h() { // from class: com.ximalaya.ting.lite.main.play.adapter.PlaylistAdapter.2.1
                    @Override // com.ximalaya.ting.android.host.manager.z.a.h
                    public void p(Track track2) {
                        PlaylistAdapter.this.d(PlaylistAdapter.this.context, com.ximalaya.ting.android.a.a.i.main_add_download_success, 0);
                    }

                    @Override // com.ximalaya.ting.android.host.manager.z.a.h
                    public void onError() {
                        PlaylistAdapter.this.d(PlaylistAdapter.this.context, com.ximalaya.ting.android.a.a.i.main_add_download_fail, 0);
                    }
                });
            }
        });
        org.a.a.a aVarA2 = b.a(ajc$tjp_0, this, aVarA);
        try {
            aVarA.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA2);
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_play_list;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        view.setLayoutParams(new AbsListView.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(this.context, 48.0f)));
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Track track, int i) {
        a aVar2 = (a) aVar;
        if (d.k(this.context, track.getDataId())) {
            aVar2.bzv.setTextColor(android.support.v4.content.a.m(this.context, com.ximalaya.ting.android.a.a.c.main_play_list_playing));
            aVar2.dgT.setVisibility(0);
            if (!com.ximalaya.ting.android.opensdk.player.a.eS(this.context).isPlaying()) {
                aVar2.dgT.setImageResource(com.ximalaya.ting.android.a.a.e.host_play_flag_wave_01);
            } else {
                aVar2.dgT.setImageResource(com.ximalaya.ting.android.a.a.e.host_anim_play_flag);
                if (aVar2.dgT.getDrawable() instanceof AnimationDrawable) {
                    final AnimationDrawable animationDrawable = (AnimationDrawable) aVar2.dgT.getDrawable();
                    aVar2.dgT.post(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.adapter.PlaylistAdapter.3
                        @Override // java.lang.Runnable
                        public void run() {
                            AnimationDrawable animationDrawable2 = animationDrawable;
                            if (animationDrawable2 == null || animationDrawable2.isRunning()) {
                                return;
                            }
                            animationDrawable.start();
                        }
                    });
                }
            }
        } else {
            aVar2.bzv.setTextColor(android.support.v4.content.a.m(this.context, com.ximalaya.ting.android.a.a.c.main_play_list_mormal));
            aVar2.dgT.setVisibility(8);
        }
        aVar2.dwY.setVisibility(track.vipPriorListenStatus == 1 ? 0 : 8);
        aVar2.bzv.setText(l.a(aVar2.bzv.getContext(), track.getTrackTitle(), new ArrayList(), 2));
        aVar2.dwW.setClickable(true);
        a(aVar2.dwW, track, i, (HolderAdapter.a) aVar2);
        AutoTraceHelper.d(aVar2.dwW, track);
        aVar2.dwW.setVisibility(0);
        aVar2.dwW.clearAnimation();
        aVar2.dwX.setVisibility(8);
        com.ximalaya.ting.android.host.manager.z.a.a(this.context, aVar2.dwW, p.getDownloadService().getDownloadStatus(track));
        if (!track.isPaid() || track.isFree() || track.isAuthorized()) {
            return;
        }
        aVar2.dwW.setVisibility(0);
        aVar2.dwW.setImageResource(com.ximalaya.ting.android.a.a.e.main_btn_download_lock);
        aVar2.dwW.setClickable(false);
        aVar2.dwX.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Context context, int i, int i2) {
        BaseDialogFragment baseDialogFragment = this.dwT;
        if (baseDialogFragment == null) {
            return;
        }
        g.g(baseDialogFragment.jm(i), i2);
    }

    class a extends HolderAdapter.a {
        final TextView bzv;
        final ImageView dgT;
        final View dqA;
        final ImageButton dwW;
        final TextView dwX;
        final View dwY;

        public a(View view) {
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_sound_title);
            this.dwW = (ImageButton) view.findViewById(com.ximalaya.ting.android.a.a.f.main_download);
            this.dgT = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_playing_flag);
            this.dwX = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_play_list_info);
            this.dwY = view.findViewById(com.ximalaya.ting.android.a.a.f.main_playlist_vip_label);
            this.dqA = view;
        }
    }
}
