package com.ximalaya.ting.lite.main.history;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.album.fragment.AlbumRecListFragment;
import com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HistoryAlbumAdapter extends BaseMainAlbumAdapter {
    private String dpm;
    private String dpn;
    private String dpo;
    private Drawable dpp;
    private boolean dpq;
    public BaseFragment dpr;

    public HistoryAlbumAdapter(MainActivity mainActivity, List<Album> list, boolean z) {
        super(mainActivity, list);
        this.dpm = "训练营";
        this.dpn = " | ";
        this.dpo = "专属互动群，立即进群互动";
        this.dpq = false;
        this.dpq = z;
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter
    public int nB(int i) {
        return com.ximalaya.ting.android.a.a.h.main_item_album_history;
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter
    public HolderAdapter.a Q(View view, int i) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a */
    public void b(View view, final Album album, int i, HolderAdapter.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_iv_album_delete) {
            new com.ximalaya.ting.android.framework.view.dialog.a(this.dpr.eY()).D("确定删除该条播放记录？").a("确定", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.history.HistoryAlbumAdapter.1
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    Album album2 = album;
                    if (album2 instanceof AlbumM) {
                        HistoryModel historyModel = ((AlbumM) album2).getHistoryModel();
                        com.ximalaya.ting.android.routeservice.service.c.a aVar2 = (com.ximalaya.ting.android.routeservice.service.c.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.a.class);
                        if (aVar2 != null) {
                            aVar2.c(historyModel);
                        }
                    }
                }
            }).Ld();
        } else if (view.getId() == com.ximalaya.ting.android.a.a.f.main_iv_find_relative) {
            Bundle bundleBB = AlbumRecListFragment.bB(album.getId());
            AlbumRecListFragment albumRecListFragment = new AlbumRecListFragment();
            albumRecListFragment.setArguments(bundleBB);
            F(albumRecListFragment);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Album album, int i) {
        String trackTitle;
        super.a(aVar, album, i);
        a aVar2 = (a) aVar;
        if (album instanceof AlbumM) {
            AlbumM albumM = (AlbumM) album;
            HistoryModel historyModel = albumM.getHistoryModel();
            if (historyModel.isRadio) {
                if (TextUtils.isEmpty(historyModel.getRadio().getProgramName())) {
                    trackTitle = "暂无节目单";
                    aVar2.bFu.setText("暂无节目单");
                } else {
                    trackTitle = "上次收听的节目 : " + historyModel.getRadio().getProgramName();
                    aVar2.bFu.setText("上次收听的节目 : " + historyModel.getRadio().getProgramName());
                }
                long endedAt = historyModel.getEndedAt() != 0 ? historyModel.getEndedAt() : historyModel.getUpdateAt();
                aVar2.dpu.setText("上次收听时间: " + x.ay(endedAt));
                aVar2.dpu.setCompoundDrawables(null, null, null, null);
                aVar2.dpv.setText("");
                aVar2.dpw.setVisibility(4);
            } else {
                trackTitle = historyModel.getTrack().getTrackTitle();
                aVar2.bFu.setText(historyModel.getTrack().getTrackTitle());
                aVar2.dpu.setText(x.jw(historyModel.getTrack().getDuration()));
                if (this.dpp == null) {
                    this.dpp = com.ximalaya.ting.android.host.util.e.b.k(this.context, com.ximalaya.ting.android.a.a.e.main_ic_track_duration);
                }
                aVar2.dpu.setCompoundDrawables(this.dpp, null, null, null);
                int iAN = com.ximalaya.ting.android.opensdk.player.a.eS(this.context).aN(historyModel.getTrack().getDataId());
                if (!this.dpq) {
                    aVar2.dpv.setText(l.i(iAN, historyModel.getTrack().getDuration()));
                } else {
                    aVar2.dpv.setText("");
                }
                if (!this.dpq) {
                    aVar2.dpw.setVisibility(0);
                    a(aVar2.dpw, album, i, (HolderAdapter.a) aVar2);
                    AutoTraceHelper.d(aVar2.dpw, album);
                } else {
                    aVar2.dpw.setVisibility(4);
                }
            }
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(historyModel.getAlbumTitle())) {
                sb.append(historyModel.getAlbumTitle());
            }
            if (!TextUtils.isEmpty(trackTitle)) {
                sb.append("            ");
                sb.append(trackTitle);
            }
            aVar2.bFq.setContentDescription(sb.toString());
            if (!TextUtils.isEmpty(albumM.getTimeTag())) {
                aVar2.dpy.setVisibility(0);
                aVar2.dpy.setText(albumM.getTimeTag());
                if (i > 0) {
                    aVar2.dpz.setVisibility(0);
                }
            } else {
                aVar2.dpy.setVisibility(8);
                aVar2.dpz.setVisibility(8);
            }
            if (!this.dpq) {
                aVar2.dpx.setVisibility(0);
                a(aVar2.dpx, album, i, (HolderAdapter.a) aVar2);
                AutoTraceHelper.d(aVar2.dpx, album);
            } else {
                aVar2.dpx.setVisibility(4);
            }
            if (TextUtils.isEmpty(albumM.getActivityTag())) {
                aVar2.dkE.setVisibility(8);
            } else {
                aVar2.dkE.setImageDrawable(null);
                aVar2.dkE.setVisibility(0);
                h.bZ(this.context).a(aVar2.dkE, albumM.getActivityTag(), -1);
            }
            if (albumM.getCampGroupId() != 0) {
                long campGroupId = albumM.getCampGroupId();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.dpm);
                sb2.append(this.dpn);
                sb2.append(this.dpo);
                SpannableString spannableString = new SpannableString(sb2);
                spannableString.setSpan(new ForegroundColorSpan(-11955998), sb2.indexOf(this.dpm), sb2.indexOf(this.dpm) + this.dpm.length(), 18);
                spannableString.setSpan(new ForegroundColorSpan(-1513240), sb2.indexOf(this.dpn), sb2.indexOf(this.dpn) + this.dpn.length(), 18);
                aVar2.dpA.setText(spannableString);
                aVar2.dpA.setVisibility(0);
                aVar2.dpA.setOnClickListener(new AnonymousClass2(campGroupId));
            } else {
                aVar2.dpA.setVisibility(8);
            }
            if (com.ximalaya.ting.android.host.util.a.e(albumM) != -1) {
                aVar2.ddf.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
                aVar2.ddf.setVisibility(0);
            } else {
                aVar2.ddf.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.history.HistoryAlbumAdapter$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ long dpt;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HistoryAlbumAdapter.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.history.HistoryAlbumAdapter$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.APK_VERSION_ERROR);
        }

        AnonymousClass2(long j) {
            this.dpt = j;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            try {
                HistoryAlbumAdapter.this.F(i.UO().Ux().a(anonymousClass2.dpt, "", 0));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new com.ximalaya.ting.lite.main.history.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private class a extends BaseMainAlbumAdapter.b {
        public TextView bFu;
        ImageView ddf;
        ImageView dkE;
        TextView dpA;
        public TextView dpu;
        public TextView dpv;
        ImageView dpw;
        ImageView dpx;
        public TextView dpy;
        public View dpz;

        public a(View view) {
            super(view);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
            this.dpu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_last_play_time);
            this.dpv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_last_play_percent);
            this.dpx = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_delete);
            this.dpw = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_find_relative);
            this.dpy = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_time_title);
            this.dpz = view.findViewById(com.ximalaya.ting.android.a.a.f.main_divider);
            this.dkE = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_activity_123_2018);
            this.dpA = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tracking_camp);
            this.ddf = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_space_album_tag);
        }
    }
}
