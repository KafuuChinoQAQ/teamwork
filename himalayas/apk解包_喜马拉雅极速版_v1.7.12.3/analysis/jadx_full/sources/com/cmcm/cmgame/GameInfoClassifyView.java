package com.cmcm.cmgame;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.ab;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GameInfoClassifyView extends RecyclerView {
    public static final a aLF = new a(null);
    private final com.cmcm.cmgame.gamedata.h aLA;
    private com.cmcm.cmgame.gamedata.b.j aLB;
    private BroadcastReceiver aLC;
    private BroadcastReceiver aLD;
    private final ViewTreeObserver.OnScrollChangedListener aLE;
    private int d;
    private BroadcastReceiver g;
    private int h;
    private int j;

    public final com.cmcm.cmgame.gamedata.b.j getGameUISettingInfo() {
        return this.aLB;
    }

    public final void setGameUISettingInfo(com.cmcm.cmgame.gamedata.b.j jVar) {
        this.aLB = jVar;
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(a.b.b.a aVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameInfoClassifyView(Context context) {
        super(context);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        this.aLA = new com.cmcm.cmgame.gamedata.h();
        this.aLE = d.aLH;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameInfoClassifyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(attributeSet, "attrs");
        this.aLA = new com.cmcm.cmgame.gamedata.h();
        this.aLE = d.aLH;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameInfoClassifyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(attributeSet, "attrs");
        this.aLA = new com.cmcm.cmgame.gamedata.h();
        this.aLE = d.aLH;
        a();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && getVisibility() == 0) {
            this.h++;
            if (this.h < 5) {
                new com.cmcm.cmgame.report.i().a("", "", 1, (short) 0, (short) 0, 0);
            }
        }
    }

    static final class d implements ViewTreeObserver.OnScrollChangedListener {
        public static final d aLH = new d();

        d() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            com.cmcm.cmgame.home.a.ym().b();
        }
    }

    private final void a() {
        b();
    }

    public static final class c extends GridLayoutManager {
        c(Context context, int i) {
            super(context, i);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.support.v7.widget.RecyclerView.i
        public void b(RecyclerView.o oVar, RecyclerView.s sVar, int i, int i2) {
            a.b.b.c.i(oVar, "recycler");
            a.b.b.c.i(sVar, XiaomiOAuthConstants.EXTRA_STATE_2);
            super.b(oVar, sVar, i, i2);
            StringBuilder sb = new StringBuilder();
            sb.append("autoHeight : ");
            com.cmcm.cmgame.gamedata.b.j gameUISettingInfo = GameInfoClassifyView.this.getGameUISettingInfo();
            sb.append(gameUISettingInfo != null ? Boolean.valueOf(gameUISettingInfo.getAutoHeight()) : null);
            Log.i("Height", sb.toString());
            com.cmcm.cmgame.gamedata.b.j gameUISettingInfo2 = GameInfoClassifyView.this.getGameUISettingInfo();
            if (gameUISettingInfo2 != null) {
                int measuredWidth = GameInfoClassifyView.this.getMeasuredWidth();
                int measuredHeight = GameInfoClassifyView.this.getMeasuredHeight();
                if (!gameUISettingInfo2.getAutoHeight() || GameInfoClassifyView.this.j >= measuredHeight) {
                    return;
                }
                GameInfoClassifyView.this.d = 0;
                GameInfoClassifyView.this.j = 0;
                int itemCount = sVar.getItemCount();
                for (int i3 = 0; i3 < itemCount; i3++) {
                    View viewEh = (View) null;
                    try {
                        viewEh = oVar.eh(i3);
                    } catch (Exception e) {
                        Log.e("onMeasure Error", "error", e);
                    }
                    if (viewEh != null) {
                        switch (GameInfoClassifyView.this.aLA.getItemViewType(i3)) {
                            case 1:
                                GameInfoClassifyView.this.d = 0;
                                ViewGroup.LayoutParams layoutParams = viewEh.getLayoutParams();
                                if (layoutParams == null) {
                                    throw new a.c("null cannot be cast to non-null type android.support.v7.widget.RecyclerView.LayoutParams");
                                }
                                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                                viewEh.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), layoutParams2.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), layoutParams2.height));
                                GameInfoClassifyView.this.j += viewEh.getMeasuredHeight() + layoutParams2.bottomMargin + layoutParams2.topMargin;
                                oVar.cz(viewEh);
                                break;
                                break;
                            case 2:
                                if (GameInfoClassifyView.this.d % 3 == 0) {
                                    GameInfoClassifyView.this.d++;
                                    ViewGroup.LayoutParams layoutParams3 = viewEh.getLayoutParams();
                                    if (layoutParams3 == null) {
                                        throw new a.c("null cannot be cast to non-null type android.support.v7.widget.RecyclerView.LayoutParams");
                                    }
                                    RecyclerView.LayoutParams layoutParams4 = (RecyclerView.LayoutParams) layoutParams3;
                                    viewEh.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), layoutParams4.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), layoutParams4.height));
                                    GameInfoClassifyView.this.j += viewEh.getMeasuredHeight() + layoutParams4.bottomMargin + layoutParams4.topMargin;
                                }
                                oVar.cz(viewEh);
                                break;
                            default:
                                oVar.cz(viewEh);
                                break;
                        }
                    } else {
                        Log.i("Height", "view of position:" + i3 + " is null");
                    }
                }
                Log.i("Height", "" + Math.max(measuredHeight, GameInfoClassifyView.this.j));
                setMeasuredDimension(measuredWidth, Math.max(measuredHeight, GameInfoClassifyView.this.j));
            }
        }
    }

    private final void b() {
        setNestedScrollingEnabled(false);
        c cVar = new c(getContext(), 3);
        setLayoutManager(cVar);
        setItemAnimator(new ab());
        cVar.a(new b());
        setAdapter(this.aLA);
    }

    public static final class b extends GridLayoutManager.b {
        b() {
        }

        @Override // android.support.v7.widget.GridLayoutManager.b
        public int dO(int i) {
            return GameInfoClassifyView.this.aLA.getItemViewType(i) != 1 ? 1 : 3;
        }
    }

    public final void a(com.cmcm.cmgame.gamedata.b.d dVar) {
        Integer categoryTitleColor;
        int iIntValue;
        Float categoryTitleSize;
        a.b.b.c.i(dVar, "tab");
        this.j = 0;
        com.cmcm.cmgame.gamedata.b.j jVar = this.aLB;
        if (jVar != null && (categoryTitleSize = jVar.getCategoryTitleSize()) != null) {
            this.aLA.a(categoryTitleSize.floatValue());
        }
        com.cmcm.cmgame.gamedata.b.j jVar2 = this.aLB;
        if (jVar2 != null && (categoryTitleColor = jVar2.getCategoryTitleColor()) != null && (iIntValue = categoryTitleColor.intValue()) != -1) {
            this.aLA.a(iIntValue);
        }
        List<com.cmcm.cmgame.gamedata.b.i> listXp = com.cmcm.cmgame.a.aLz.xp();
        if (listXp != null) {
            com.cmcm.cmgame.gamedata.p pVarA = new com.cmcm.cmgame.gamedata.p().a(listXp, dVar);
            if (pVarA != null) {
                this.aLA.a(pVarA);
                if (pVarA.a()) {
                    d();
                }
            }
            postDelayed(new e(listXp, dVar), 200L);
        }
    }

    static final class e implements Runnable {
        final /* synthetic */ com.cmcm.cmgame.gamedata.b.d aLI;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f2533b;

        e(List list, com.cmcm.cmgame.gamedata.b.d dVar) {
            this.f2533b = list;
            this.aLI = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameInfoClassifyView.this.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        int iIntValue;
        List<com.cmcm.cmgame.gamedata.b.d> listXq = com.cmcm.cmgame.a.aLz.xq();
        if (getTag() != null) {
            try {
                Object tag = getTag();
                if (tag == null) {
                    throw new a.c("null cannot be cast to non-null type kotlin.Int");
                }
                iIntValue = ((Integer) tag).intValue();
            } catch (Exception unused) {
                return;
            }
        } else {
            iIntValue = 0;
        }
        if (listXq == null || listXq.size() <= iIntValue) {
            return;
        }
        a(listXq.get(iIntValue));
    }

    public static final class h extends BroadcastReceiver {
        h() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            GameInfoClassifyView.this.aLA.a();
            GameInfoClassifyView.this.j = 0;
        }
    }

    private final void d() {
        g();
        this.aLC = new h();
        if (com.cmcm.cmgame.utils.m.a() != null) {
            android.support.v4.content.c cVarN = android.support.v4.content.c.N(com.cmcm.cmgame.utils.m.a());
            BroadcastReceiver broadcastReceiver = this.aLC;
            if (broadcastReceiver == null) {
                a.b.b.c.aBz();
            }
            cVarN.a(broadcastReceiver, new IntentFilter("cmgamesdk_notifychange"));
        }
    }

    public static final class f extends BroadcastReceiver {
        f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.cmcm.cmgame.gamedata.b.e eVarXs = com.cmcm.cmgame.a.a.aMc.xs();
            if (eVarXs == null || !eVarXs.isFromRemote()) {
                return;
            }
            GameInfoClassifyView.this.c();
        }
    }

    private final void e() {
        this.aLD = new f();
        this.g = new g();
        android.support.v4.content.c cVarN = android.support.v4.content.c.N(com.cmcm.cmgame.utils.m.a());
        BroadcastReceiver broadcastReceiver = this.aLD;
        if (broadcastReceiver == null) {
            a.b.b.c.aBz();
        }
        cVarN.a(broadcastReceiver, new IntentFilter("action_game_info_update"));
        android.support.v4.content.c cVarN2 = android.support.v4.content.c.N(com.cmcm.cmgame.utils.m.a());
        BroadcastReceiver broadcastReceiver2 = this.g;
        if (broadcastReceiver2 == null) {
            a.b.b.c.aBz();
        }
        cVarN2.a(broadcastReceiver2, new IntentFilter("action_game_classify_tabs_info_update"));
        c();
    }

    public static final class g extends BroadcastReceiver {
        g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.cmcm.cmgame.gamedata.b.f fVarXr = com.cmcm.cmgame.a.a.aMc.xr();
            if (fVarXr == null || !fVarXr.isFromRemote()) {
                return;
            }
            GameInfoClassifyView.this.c();
        }
    }

    private final void f() {
        BroadcastReceiver broadcastReceiver = this.aLD;
        if (broadcastReceiver != null) {
            android.support.v4.content.c.N(com.cmcm.cmgame.utils.m.a()).unregisterReceiver(broadcastReceiver);
        }
        BroadcastReceiver broadcastReceiver2 = this.g;
        if (broadcastReceiver2 != null) {
            android.support.v4.content.c.N(com.cmcm.cmgame.utils.m.a()).unregisterReceiver(broadcastReceiver2);
        }
    }

    private final void g() {
        if (this.aLC == null || com.cmcm.cmgame.utils.m.a() == null) {
            return;
        }
        android.support.v4.content.c cVarN = android.support.v4.content.c.N(com.cmcm.cmgame.utils.m.a());
        BroadcastReceiver broadcastReceiver = this.aLC;
        if (broadcastReceiver == null) {
            a.b.b.c.aBz();
        }
        cVarN.unregisterReceiver(broadcastReceiver);
        this.aLC = (BroadcastReceiver) null;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
        getViewTreeObserver().addOnScrollChangedListener(this.aLE);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        g();
        f();
        getViewTreeObserver().removeOnScrollChangedListener(this.aLE);
        com.cmcm.cmgame.home.a.ym().c();
        super.onDetachedFromWindow();
    }
}
