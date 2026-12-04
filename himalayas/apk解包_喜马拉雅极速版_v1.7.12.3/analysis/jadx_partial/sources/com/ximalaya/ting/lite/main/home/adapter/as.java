package com.ximalaya.ting.lite.main.home.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.tab.ListenRadioFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class as implements com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a<a, String> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private Context context;
    private BaseFragment2 drb;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendOnkeyListenProvider.java", as.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 186);
    }

    public as(BaseFragment2 baseFragment2) {
        this.drb = baseFragment2;
        this.context = baseFragment2.eY();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void bindViewDatas(a aVar, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c<String> cVar, View view, int i) {
        int i2;
        int i3;
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.context);
        PlayableModel playableModelAlh = aVarES.alh();
        String trackTitle = "";
        com.ximalaya.ting.android.host.manager.q.c cVarXx = com.ximalaya.ting.android.host.manager.q.c.Xx();
        long jXy = cVarXx.Xy();
        int i4 = -1;
        if (!(playableModelAlh instanceof Track) || jXy <= 0) {
            i2 = -1;
        } else {
            Track track = (Track) playableModelAlh;
            if (track.getPlaySource() == 31) {
                if (aVarES.isPlaying()) {
                    int i5 = com.ximalaya.ting.android.a.a.e.main_home_one_keylistene_floor_playing;
                    i3 = com.ximalaya.ting.android.a.a.e.main_icon_home_listen_btn_stop;
                    i4 = i5;
                } else {
                    int i6 = com.ximalaya.ting.android.a.a.e.main_home_one_keylistene_floor_pause;
                    i3 = com.ximalaya.ting.android.a.a.e.main_icon_home_listen_btn_play;
                    i4 = i6;
                }
                int i7 = i3;
                trackTitle = track.getTrackTitle();
                i2 = i7;
            } else {
                Track trackAO = cVarXx.aO(jXy);
                if (trackAO != null) {
                    int i8 = com.ximalaya.ting.android.a.a.e.main_home_one_keylistene_floor_pause;
                    trackTitle = trackAO.getTrackTitle();
                    i4 = i8;
                    i2 = -1;
                } else {
                    i2 = -1;
                }
            }
        }
        if (i4 <= 0) {
            i4 = com.ximalaya.ting.android.a.a.e.main_home_one_key_listene_floor_empty;
        }
        if (TextUtils.isEmpty(trackTitle)) {
            trackTitle = "智能推荐好声音";
        }
        if (i2 <= 0) {
            i2 = com.ximalaya.ting.android.a.a.e.main_icon_home_listen_btn_play;
        }
        aVar.drW.setImageResource(i4);
        aVar.bzv.setText(trackTitle);
        aVar.drY.setImageResource(i2);
        aVar.drX.setOnClickListener(new AnonymousClass1());
        view.setOnClickListener(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.as$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendOnkeyListenProvider.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendOnkeyListenProvider$1", "android.view.View", "v", "", "void"), 101);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                as.this.ei(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new at(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.adapter.as$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendOnkeyListenProvider.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendOnkeyListenProvider$2", "android.view.View", "v", "", "void"), 112);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                as.this.drb.F(new ListenRadioFragment());
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new au(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ei(View view) {
        com.ximalaya.ting.android.host.manager.q.c cVarXx = com.ximalaya.ting.android.host.manager.q.c.Xx();
        long jXy = cVarXx.Xy();
        if (jXy <= 0) {
            this.drb.F(new ListenRadioFragment());
            return;
        }
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.context);
        PlayableModel playableModelAlh = aVarES.alh();
        if ((playableModelAlh instanceof Track) && ((Track) playableModelAlh).getPlaySource() == 31) {
            if (aVarES.isPlaying()) {
                aVarES.pause();
                return;
            } else {
                aVarES.play();
                return;
            }
        }
        Track trackAO = cVarXx.aO(jXy);
        if (trackAO == null) {
            this.drb.F(new ListenRadioFragment());
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(trackAO);
        com.ximalaya.ting.android.host.util.c.d.a(this.context, (com.ximalaya.ting.android.opensdk.model.track.a<Track>) d(arrayList, jXy), 0, false, (View) null);
    }

    private com.ximalaya.ting.android.opensdk.model.track.a d(List<Track> list, long j) {
        com.ximalaya.ting.android.opensdk.model.track.c cVar = new com.ximalaya.ting.android.opensdk.model.track.c();
        cVar.setTotalPage(100);
        cVar.setTotalCount(0);
        cVar.setTracks(list);
        HashMap map = new HashMap();
        cVar.setRepeatless(true);
        map.put("page", String.valueOf(0));
        map.put("total_page", "100");
        map.put("channel_id", j + "");
        long j2 = com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).getLong("xiqu_category_has_choose_id", -1L);
        if (j == com.ximalaya.ting.lite.main.b.a.ayd()) {
            map.put("sub_channel_id", j2 + "");
        } else {
            map.put("sub_channel_id", "-1");
        }
        map.put("track_base_url", com.ximalaya.ting.android.host.util.b.e.aad().afq());
        cVar.setParams(map);
        return cVar;
    }

    static final View a(as asVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    public View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup) {
        int i2 = com.ximalaya.ting.android.a.a.h.main_home_item_onekeylistene_item;
        return (View) com.ximalaya.a.c.Hm().a(new av(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    @Override // com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a
    /* JADX INFO: renamed from: ej, reason: merged with bridge method [inline-methods] */
    public a buildHolder(View view) {
        return new a(view, null);
    }

    public static class a extends HolderAdapter.a {
        private TextView bzv;
        private ImageView drW;
        private RelativeLayout drX;
        private ImageView drY;

        /* synthetic */ a(View view, AnonymousClass1 anonymousClass1) {
            this(view);
        }

        private a(View view) {
            this.drW = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_hint_info);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_title);
            this.drX = (RelativeLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_home_rl_play_status);
            this.drY = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_home_iv_play_status);
        }
    }
}
