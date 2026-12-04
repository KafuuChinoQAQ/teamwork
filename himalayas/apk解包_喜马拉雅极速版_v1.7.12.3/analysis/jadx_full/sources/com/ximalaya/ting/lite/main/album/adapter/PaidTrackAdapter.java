package com.ximalaya.ting.lite.main.album.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.e;
import com.airbnb.lottie.n;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.a.j;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.lite.main.download.AbstractTrackAdapterInMain;
import com.ximalaya.ting.lite.main.view.LabelTextView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PaidTrackAdapter extends AbstractTrackAdapterInMain {
    private int dgF;
    private com.ximalaya.ting.lite.main.album.c.a dgG;
    private int dgH;
    private int dgI;
    private int dgJ;

    public PaidTrackAdapter(Context context, List<Track> list) {
        super(context, list);
        this.dgF = Integer.MIN_VALUE;
        this.dgH = com.ximalaya.ting.android.framework.g.b.d(this.context, 5.0f);
        this.dgI = com.ximalaya.ting.android.framework.g.b.d(this.context, 8.0f);
        this.dgJ = com.ximalaya.ting.android.framework.g.b.d(this.context, 10.0f);
    }

    public void a(com.ximalaya.ting.lite.main.album.c.a aVar) {
        this.dgG = aVar;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Track track, int i, HolderAdapter.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_iv_cover) {
            a(track, false, true, view);
            return;
        }
        if (id != com.ximalaya.ting.android.a.a.f.main_btn_download || U(track)) {
            return;
        }
        if (track.isHasCopyRight()) {
            a(track, view);
        } else {
            g.fz("版权方要求，该资源在该地区无法下载");
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_track;
    }

    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Track track, int i) {
        int i2;
        if (this.bFU && (track instanceof TrackM) && ((TrackM) track).getOrderNo() == 0) {
            this.bFU = false;
        }
        super.a(aVar, track, i);
        a aVar2 = (a) aVar;
        aVar2.bGf.setVisibility(0);
        aVar2.bGf.setEnabled(true);
        if (this.bFD && !this.bFV && (track instanceof TrackM)) {
            aVar2.dgO.setVisibility(((TrackM) track).isNewTrack() ? 0 : 8);
        } else {
            aVar2.dgO.setVisibility(8);
        }
        if (this.mType == 10 || this.mType == 16) {
            if (track.getAlbum() != null) {
                aVar2.bFu.setText(track.getAlbum().getAlbumTitle());
            }
            aVar2.bFu.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(this.context, com.ximalaya.ting.android.a.a.e.main_ic_daily_listening_album), null, null, null);
        }
        boolean z = track instanceof TrackM;
        if (z) {
            aVar2.bzv.setText(l.a(aVar2.bzv.getContext(), track.getTrackTitle(), new ArrayList(), 2));
        }
        if (aVar2.dgW.getChildCount() != 0) {
            aVar2.dgW.removeAllViews();
        }
        if (this.bFV) {
            a(aVar2, track);
        }
        if (this.bFx) {
            aVar2.dgP.setVisibility(0);
            TextView textView = aVar2.dgP;
            StringBuilder sb = new StringBuilder();
            int i3 = i + 1;
            sb.append(i3);
            sb.append("");
            textView.setText(sb.toString());
            if (i3 == 1) {
                aVar2.dgP.setTextColor(Color.parseColor("#F86442"));
            } else if (i3 == 2) {
                aVar2.dgP.setTextColor(Color.parseColor("#f79100"));
            } else if (i3 == 3) {
                aVar2.dgP.setTextColor(Color.parseColor("#9ebc0c"));
            } else if (i3 > 3) {
                aVar2.dgP.setTextColor(Color.parseColor("#999999"));
            }
            i2 = i3;
        } else {
            i2 = i;
        }
        if (this.bFC) {
            String strI = l.i(com.ximalaya.ting.android.opensdk.player.a.eS(this.context).aN(track.getDataId()), track.getDuration());
            if (!TextUtils.isEmpty(strI)) {
                aVar2.bGe.setVisibility(0);
                aVar2.bGe.setText(strI);
                aVar2.bGe.setTextColor(-32000);
                aVar2.bzv.setTextColor(-6710887);
                if (z && ((TrackM) track).isSearchModuleItemClicked()) {
                    aVar2.bzv.setTextColor(Color.parseColor("#999999"));
                }
                aVar2.bFu.setTextColor(-6710887);
            } else {
                if (z && ((TrackM) track).isSearchModuleItemClicked()) {
                    aVar2.bzv.setTextColor(Color.parseColor("#999999"));
                } else {
                    aVar2.bzv.setTextColor(this.context.getResources().getInteger(com.ximalaya.ting.android.a.a.g.main_color_111111));
                }
                aVar2.bFu.setTextColor(this.context.getResources().getInteger(com.ximalaya.ting.android.a.a.g.main_color_111111));
                aVar2.bGe.setVisibility(8);
            }
        } else {
            if (z && ((TrackM) track).isSearchModuleItemClicked()) {
                aVar2.bzv.setTextColor(Color.parseColor("#999999"));
            } else {
                aVar2.bzv.setTextColor(this.context.getResources().getInteger(com.ximalaya.ting.android.a.a.g.main_color_111111));
            }
            aVar2.bFu.setTextColor(this.context.getResources().getInteger(com.ximalaya.ting.android.a.a.g.main_color_111111));
            aVar2.bGe.setVisibility(8);
        }
        if ((d.k(this.context, track.getDataId()) && !this.bFU && this.dgF < 0) || (!this.bFU && this.dgF == i2)) {
            aVar2.dgN.setVisibility(0);
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.context);
            if (this.dgF >= 0) {
                aVar2.bzv.setTextColor(-1556666);
                aVar2.dgN.setImageResource(com.ximalaya.ting.android.a.a.e.host_play_flag_wave_01);
            } else if (!aVarES.isPlaying()) {
                aVar2.dgN.setImageResource(com.ximalaya.ting.android.a.a.e.host_play_flag_wave_01);
            } else {
                aVar2.bzv.setTextColor(-1556666);
                aVar2.dgN.setImageResource(com.ximalaya.ting.android.a.a.e.host_anim_play_flag);
                if (aVar2.dgN.getDrawable() instanceof AnimationDrawable) {
                    final AnimationDrawable animationDrawable = (AnimationDrawable) aVar2.dgN.getDrawable();
                    aVar2.dgN.post(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.adapter.PaidTrackAdapter.1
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
            aVar2.dgN.setVisibility(8);
        }
        if (this.bFG) {
            aVar2.dgQ.setVisibility(0);
            aVar2.dgQ.setText(j.az(track.getCreatedAt()));
            aVar2.bGf.setVisibility(8);
        } else {
            aVar2.dgQ.setVisibility(8);
        }
        if (this.bFU && z) {
            a(aVar2, track.getDataId(), ((TrackM) track).getOrderNo(), i2);
        }
        if (this.bFW != null && !this.bFW.isVip() && track.isFree()) {
            aVar2.dgX.setVisibility(0);
        } else {
            aVar2.dgX.setVisibility(8);
        }
        if (this.bFW != null && !this.bFW.isVipFree() && this.bFW.getVipFreeType() != 1 && !this.bFW.isPaid() && track.vipPriorListenStatus == 1) {
            aVar2.dgY.setVisibility(0);
        } else {
            aVar2.dgY.setVisibility(8);
        }
        if (U(track)) {
            aVar2.bGf.setImageResource(com.ximalaya.ting.android.a.a.e.main_ic_album_detail_lock);
            ImageView imageView = aVar2.bGf;
            int i4 = this.dgH;
            imageView.setPadding(i4, i4, this.dgJ, this.dgI);
            return;
        }
        aVar2.bGf.setImageResource(com.ximalaya.ting.android.a.a.e.host_album_download);
        ImageView imageView2 = aVar2.bGf;
        int i5 = this.dgH;
        imageView2.setPadding(i5, i5, i5, i5);
        com.ximalaya.ting.android.host.manager.z.a.a(this.context, aVar2.bGf, p.getDownloadService().getDownloadStatus(track), false);
    }

    private boolean U(Track track) {
        if (this.bFW == null || track == null) {
            return false;
        }
        if (this.bFW.isVipFree() || this.bFW.getVipFreeType() == 1) {
            return (track.isFree() || track.isAuthorized()) ? false : true;
        }
        if (this.bFW.isPaid()) {
            return (track.isAuthorized() || track.isFree()) ? false : true;
        }
        return !com.ximalaya.ting.android.host.manager.a.c.SO() && track.vipPriorListenStatus == 1;
    }

    private void a(a aVar, long j, int i, int i2) {
        String strValueOf = String.valueOf(i);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aVar.bFs.getLayoutParams();
        layoutParams.width = com.ximalaya.ting.android.framework.g.b.d(aVar.bFs.getContext(), 25.0f);
        aVar.bFs.setLayoutParams(layoutParams);
        ((RelativeLayout.LayoutParams) aVar.bGd.getLayoutParams()).width = com.ximalaya.ting.android.framework.g.b.d(aVar.bFs.getContext(), 25.0f);
        aVar.bGd.setLayoutParams(layoutParams);
        aVar.bFs.setVisibility(4);
        aVar.bGd.setVisibility(4);
        aVar.dgR.setVisibility(0);
        a(aVar.dgS, com.ximalaya.ting.android.framework.g.b.d(aVar.bFs.getContext(), 25.0f), strValueOf);
        aVar.dgS.setText(strValueOf);
        if ((d.k(this.context, j) && this.dgF < 0) || this.dgF == i2) {
            aVar.dgT.setVisibility(0);
            aVar.dgS.setVisibility(8);
            final com.airbnb.lottie.g gVar = new com.airbnb.lottie.g();
            e.a.a(this.context, "lottie" + File.separator + "album_ic_playing.json", new n() { // from class: com.ximalaya.ting.lite.main.album.adapter.PaidTrackAdapter.2
                @Override // com.airbnb.lottie.n
                public void onCompositionLoaded(e eVar) {
                    gVar.b(eVar);
                    gVar.setScale(0.45f);
                    gVar.aQ(true);
                }
            });
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.context);
            aVar.bzv.setTextColor(-239566);
            if (this.dgF >= 0) {
                s(aVar.dgT);
                aVar.dgT.setImageDrawable(gVar);
                gVar.rn();
                return;
            } else {
                if (!aVarES.isPlaying()) {
                    if (aVarES.alS()) {
                        r(aVar.dgT);
                        return;
                    }
                    s(aVar.dgT);
                    aVar.dgT.setImageDrawable(gVar);
                    gVar.rn();
                    return;
                }
                s(aVar.dgT);
                aVar.dgT.setImageDrawable(gVar);
                gVar.rl();
                return;
            }
        }
        s(aVar.dgT);
        aVar.dgT.setVisibility(8);
        aVar.dgS.setVisibility(0);
    }

    protected void r(ImageView imageView) {
        imageView.setImageResource(com.ximalaya.ting.android.a.a.e.main_album_ic_list_loading);
        com.ximalaya.ting.android.host.util.d.a.f(this.context, imageView);
    }

    protected void s(ImageView imageView) {
        com.ximalaya.ting.android.host.util.d.a.dl(imageView);
    }

    public void a(TextView textView, int i, String str) {
        int paddingLeft = (i - textView.getPaddingLeft()) - textView.getPaddingRight();
        if (paddingLeft <= 0) {
            return;
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        float fApplyDimension = TypedValue.applyDimension(2, 16.0f, textView.getContext().getResources().getDisplayMetrics());
        textPaint.setTextSize(fApplyDimension);
        while (textPaint.measureText(str) > paddingLeft) {
            fApplyDimension -= 1.0f;
            textPaint.setTextSize(fApplyDimension);
        }
        textView.setTextSize(0, fApplyDimension);
    }

    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter
    public boolean o(Track track) {
        return (!track.isPaid() || track.isAudition() || track.isFree() || com.ximalaya.ting.android.host.manager.a.c.SI()) ? false : true;
    }

    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter
    public boolean n(Track track) {
        return !track.isPayTrack() || track.isAuthorized();
    }

    private void a(a aVar, Track track) {
        if (aVar == null || aVar.dgW == null || track == null || !(track instanceof TrackM) || !((TrackM) track).isNewTrack()) {
            return;
        }
        LabelTextView labelTextView = new LabelTextView(this.context);
        labelTextView.setText("NEW");
        labelTextView.setTextSize(10.0f);
        labelTextView.setTextColor(-55230);
        labelTextView.setPadding(com.ximalaya.ting.android.framework.g.b.d(this.context, 5.0f), com.ximalaya.ting.android.framework.g.b.d(this.context, 1.0f), com.ximalaya.ting.android.framework.g.b.d(this.context, 5.0f), com.ximalaya.ting.android.framework.g.b.d(this.context, 1.0f));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.rightMargin = com.ximalaya.ting.android.framework.g.b.d(this.context, 5.0f);
        aVar.dgW.addView(labelTextView, marginLayoutParams);
    }

    public void nA(int i) {
        this.dgF = i;
    }

    public static class a extends AbstractTrackAdapter.a {
        ImageView dgN;
        View dgO;
        TextView dgP;
        TextView dgQ;
        RelativeLayout dgR;
        TextView dgS;
        ImageView dgT;
        LinearLayout dgU;
        TextView dgV;
        LinearLayout dgW;
        ImageView dgX;
        ImageView dgY;

        public a(View view) {
            super(view);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_cover);
            this.bGd = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_play_icon);
            this.bFZ = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_update_at);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_sound_name);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_username);
            this.dgN = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_playing_flag);
            this.dgP = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_rank_num);
            this.bGf = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_btn_download);
            this.bGa = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_playtimes_num);
            this.bGc = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_total_time);
            this.bGe = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_play_schedule);
            this.dgO = view.findViewById(com.ximalaya.ting.android.a.a.f.main_new_flag);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_track_divider);
            this.dgQ = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_update_at_1);
            this.bGg = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_play_progress_ratio);
            this.dgR = (RelativeLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_rl_order_no_container);
            this.dgS = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_order_no);
            this.dgT = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_playing_flag);
            this.dgU = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_listener_dinner_lay);
            this.dgV = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_listener_dinner_brands);
            this.dgW = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_tags_group);
            this.dgX = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ic_free_listen_tag);
            this.dgY = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ic_vip_first_listen_tag);
        }
    }

    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter, com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        this.dgF = Integer.MIN_VALUE;
        super.a(playableModel, playableModel2);
    }
}
