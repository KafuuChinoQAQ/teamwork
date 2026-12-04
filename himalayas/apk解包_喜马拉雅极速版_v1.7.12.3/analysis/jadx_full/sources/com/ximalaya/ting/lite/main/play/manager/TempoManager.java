package com.ximalaya.ting.lite.main.play.manager;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.adapter.BaseBottonDialogAdapter;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TempoManager {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private final float[] dzH;
    private final String[] dzI;
    private int dzJ;
    private List<c> lH;

    private static class a {
        static TempoManager dzN = new TempoManager(null);
    }

    public interface c {
        void b(float f, String str);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("TempoManager.java", TempoManager.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.view.BaseBottomDialog", "", "", "", "void"), TbsListener.ErrorCode.PV_UPLOAD_ERROR);
    }

    /* synthetic */ TempoManager(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static TempoManager azx() {
        return a.dzN;
    }

    private TempoManager() {
        this.dzH = new float[]{0.6f, 0.8f, 1.0f, 1.2f, 1.4f, 1.6f, 2.0f, 2.3f, 3.0f};
        this.dzI = new String[]{"X 0.5", "X 0.75", "X 1", "X 1.25", "X 1.5", "X 1.75", "X 2", "X 2.5", "X 3"};
        this.dzJ = 2;
        this.lH = new ArrayList();
        this.dzJ = m.fr(BaseApplication.getMyApplicationContext()).getInt("key_play_tempo", 2);
    }

    public void a(c cVar) {
        if (this.lH.contains(cVar)) {
            return;
        }
        this.lH.add(cVar);
    }

    public void b(c cVar) {
        if (this.lH.contains(cVar)) {
            this.lH.remove(cVar);
        }
    }

    public void nZ(int i) {
        this.dzJ = i;
        m.fr(BaseApplication.getMyApplicationContext()).m("key_play_tempo", this.dzJ);
    }

    public float azy() {
        return this.dzH[this.dzJ];
    }

    public String azz() {
        return this.dzI[this.dzJ];
    }

    public void fU(Context context) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String[] strArr = this.dzI;
            if (i >= strArr.length) {
                break;
            }
            arrayList.add(new b(-1, strArr[i], i, null, i == this.dzJ));
            i++;
        }
        Activity topActivity = MainApplication.getTopActivity();
        if (topActivity == null || topActivity.isFinishing()) {
            return;
        }
        TempoBottomDialogAdapter tempoBottomDialogAdapter = new TempoBottomDialogAdapter(context, arrayList);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(topActivity, tempoBottomDialogAdapter, arrayList, tempoBottomDialogAdapter);
        anonymousClass1.ka("倍速播放");
        anonymousClass1.ld(16);
        anonymousClass1.s(0, 0, 0, com.ximalaya.ting.android.framework.g.b.d(context, 8.0f));
        anonymousClass1.lc(Color.parseColor("#111111"));
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, anonymousClass1);
        try {
            anonymousClass1.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.manager.TempoManager$1, reason: invalid class name */
    class AnonymousClass1 extends com.ximalaya.ting.android.host.view.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ List dzK;
        final /* synthetic */ TempoBottomDialogAdapter dzL;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("TempoManager.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.play.manager.TempoManager$1", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 107);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, BaseAdapter baseAdapter, List list, TempoBottomDialogAdapter tempoBottomDialogAdapter) {
            super(context, baseAdapter);
            this.dzK = list;
            this.dzL = tempoBottomDialogAdapter;
        }

        static final void a(AnonymousClass1 anonymousClass1, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            Iterator it = anonymousClass1.dzK.iterator();
            while (it.hasNext()) {
                ((b) ((com.ximalaya.ting.android.host.model.j.a) it.next())).isChecked = false;
            }
            b bVar = (b) anonymousClass1.dzK.get(i);
            bVar.isChecked = true;
            TempoManager.this.nZ(i);
            anonymousClass1.dzL.notifyDataSetChanged();
            Iterator it2 = TempoManager.this.lH.iterator();
            while (it2.hasNext()) {
                ((c) it2.next()).b(TempoManager.this.dzH[TempoManager.this.dzJ], TempoManager.this.dzI[TempoManager.this.dzJ]);
            }
            TempoManager.this.nz(bVar.title);
            anonymousClass1.dismiss();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            f.Hn().c(new com.ximalaya.ting.lite.main.play.manager.c(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    static class TempoBottomDialogAdapter extends BaseBottonDialogAdapter {
        TempoBottomDialogAdapter(Context context, List<com.ximalaya.ting.android.host.model.j.a> list) {
            super(context, list);
        }

        @Override // com.ximalaya.ting.android.host.adapter.BaseBottonDialogAdapter
        public void b(HolderAdapter.a aVar, com.ximalaya.ting.android.host.model.j.a aVar2, int i) {
            ((a) aVar).dzO.setImageResource(((b) aVar2).isChecked ? com.ximalaya.ting.android.a.a.e.host_radio_check : com.ximalaya.ting.android.a.a.e.host_radio_uncheck);
        }

        @Override // com.ximalaya.ting.android.host.adapter.BaseBottonDialogAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public int IC() {
            return com.ximalaya.ting.android.a.a.h.main_item_tempo_bottom_dialog;
        }

        @Override // com.ximalaya.ting.android.host.adapter.BaseBottonDialogAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public HolderAdapter.a buildHolder(View view) {
            return new a(view);
        }

        static class a extends BaseBottonDialogAdapter.a {
            private ImageView dzO;

            public a(View view) {
                super(view);
                this.bEZ = view;
                this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title);
                this.bFb = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title_extra);
                this.bzu = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_icon);
                this.bFa = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_red_dot);
                this.dzO = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_checked);
            }
        }
    }

    class b extends com.ximalaya.ting.android.host.model.j.a {
        public boolean isChecked;

        public b(int i, String str, int i2, Object obj, boolean z) {
            super(i, str, i2, obj);
            this.isChecked = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nz(String str) {
        com.ximalaya.ting.android.host.xdcs.a.b bVar = new com.ximalaya.ting.android.host.xdcs.a.b();
        bVar.setSrcPage("track");
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).alh();
        if (playableModelAlh != null && (playableModelAlh instanceof Track)) {
            bVar.setSrcPageId(playableModelAlh.getDataId());
        } else {
            bVar.setSrcPageId(0L);
        }
        bVar.setSrcModule("播放模式");
        bVar.setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON);
        if (!TextUtils.isEmpty(str) && str.split(" ").length == 2) {
            bVar.setItemId(str.split(" ")[1]);
        }
        bVar.statIting("lite-event", com.ximalaya.ting.android.host.xdcs.a.b.SERVICE_ID_TRACK_PAGE);
    }
}
