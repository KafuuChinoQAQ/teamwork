package com.ximalaya.ting.lite.main.radio;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.support.v4.a.a.d;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.e;
import com.airbnb.lottie.g;
import com.airbnb.lottie.n;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a extends RecyclerView.a<RecyclerView.v> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private List<com.ximalaya.ting.android.host.model.g.b> dAO = new ArrayList();
    private b dAP;
    private e dAQ;
    private Context mContext;

    public interface b {
        void a(com.ximalaya.ting.android.host.model.g.b bVar, int i);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("RadioChannelAdapter.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 95);
    }

    public a(Context context) {
        this.mContext = context;
    }

    public void aV(List<com.ximalaya.ting.android.host.model.g.b> list) {
        this.dAO = list;
    }

    public List<com.ximalaya.ting.android.host.model.g.b> bS(long j) {
        com.ximalaya.ting.android.host.model.g.b next;
        List<com.ximalaya.ting.android.host.model.g.b> list = this.dAO;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Iterator<com.ximalaya.ting.android.host.model.g.b> it = this.dAO.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.channelId != j);
        if (next == null) {
            return null;
        }
        if (this.dAO.remove(next)) {
            this.dAO.add(0, next);
        }
        return this.dAO;
    }

    static final View a(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar2) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public RecyclerView.v onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        int i2 = com.ximalaya.ting.android.a.a.h.main_item_radio_channel;
        return new C0324a((View) com.ximalaya.a.c.Hm().a(new c(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public void onBindViewHolder(RecyclerView.v vVar, int i) {
        com.ximalaya.ting.android.host.model.g.b bVar;
        g gVar;
        if ((vVar instanceof C0324a) && i >= 0 && i < getItemCount() && (bVar = this.dAO.get(i)) != null) {
            final C0324a c0324a = (C0324a) vVar;
            h.bZ(this.mContext).a(bVar.picUrl, new h.a() { // from class: com.ximalaya.ting.lite.main.radio.a.1
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str, Bitmap bitmap) {
                    Bitmap bitmapCreateScaledBitmap;
                    if (bitmap != null) {
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, com.ximalaya.ting.android.framework.g.b.cm(a.this.mContext) - (com.ximalaya.ting.android.framework.g.b.d(a.this.mContext, 16.0f) * 2), com.ximalaya.ting.android.framework.g.b.d(a.this.mContext, 84.0f), false);
                    } else {
                        bitmapCreateScaledBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                        bitmapCreateScaledBitmap.eraseColor(Color.parseColor("#AAAAAA"));
                    }
                    android.support.v4.a.a.b bVarA = d.a(a.this.mContext.getResources(), bitmapCreateScaledBitmap);
                    bVarA.setCornerRadius(com.ximalaya.ting.android.framework.g.b.d(a.this.mContext, 8.0f));
                    c0324a.dAU.setBackground(bVarA);
                }
            });
            c0324a.dAV.setText(bVar.channelName);
            if (bT(bVar.channelId) && com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).isPlaying()) {
                if (this.dAQ == null) {
                    e.a.a(this.mContext, "lottie/radio_channel/channel_playing.json", new n() { // from class: com.ximalaya.ting.lite.main.radio.a.2
                        @Override // com.airbnb.lottie.n
                        public void onCompositionLoaded(e eVar) {
                            a.this.dAQ = eVar;
                            g gVar2 = new g();
                            gVar2.b(a.this.dAQ);
                            gVar2.aQ(true);
                            c0324a.drj.setImageDrawable(gVar2);
                            gVar2.rl();
                        }
                    });
                } else {
                    if (c0324a.drj.getDrawable() instanceof g) {
                        gVar = (g) c0324a.drj.getDrawable();
                    } else {
                        gVar = new g();
                    }
                    if (gVar == null) {
                        gVar = new g();
                    }
                    gVar.b(this.dAQ);
                    gVar.aQ(true);
                    c0324a.drj.setImageDrawable(gVar);
                    gVar.rl();
                }
                Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(this.mContext);
                if (trackEI != null) {
                    c0324a.dAW.setText("正在播放：" + trackEI.getTrackTitle());
                } else {
                    c0324a.dAW.setText(bVar.subTitle);
                }
            } else {
                c0324a.drj.setImageResource(com.ximalaya.ting.android.a.a.e.main_radio_btn_play);
                Track trackAO = com.ximalaya.ting.android.host.manager.q.c.Xx().aO(bVar.channelId);
                if (trackAO == null) {
                    c0324a.dAW.setText(bVar.subTitle);
                } else {
                    String trackTitle = trackAO.getTrackTitle();
                    if (!TextUtils.isEmpty(trackTitle)) {
                        c0324a.dAW.setText("上次播放：" + trackTitle);
                    } else {
                        c0324a.dAW.setText(bVar.subTitle);
                    }
                }
            }
            c0324a.itemView.setOnClickListener(new AnonymousClass3(bVar, i));
            AutoTraceHelper.a(c0324a.itemView, "default", new AutoTraceHelper.DataWrap(i, bVar));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.radio.a$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.android.host.model.g.b dAT;
        final /* synthetic */ int sp;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RadioChannelAdapter.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.radio.RadioChannelAdapter$3", "android.view.View", "v", "", "void"), 251);
        }

        AnonymousClass3(com.ximalaya.ting.android.host.model.g.b bVar, int i) {
            this.dAT = bVar;
            this.sp = i;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (a.this.dAP != null) {
                a.this.dAP.a(anonymousClass3.dAT, anonymousClass3.sp);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new com.ximalaya.ting.lite.main.radio.b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void a(b bVar) {
        this.dAP = bVar;
    }

    private boolean bT(long j) {
        Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(this.mContext);
        return trackEI != null && trackEI.getChannelId() == j;
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public int getItemCount() {
        List<com.ximalaya.ting.android.host.model.g.b> list = this.dAO;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.radio.a$a, reason: collision with other inner class name */
    class C0324a extends RecyclerView.v {
        View dAU;
        TextView dAV;
        TextView dAW;
        ImageView drj;

        public C0324a(View view) {
            super(view);
            this.dAU = view.findViewById(com.ximalaya.ting.android.a.a.f.main_rl_radio_channel);
            this.drj = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_btn_play_radio);
            this.dAV = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_channel_name);
            this.dAW = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_channel_subtitle);
        }
    }
}
