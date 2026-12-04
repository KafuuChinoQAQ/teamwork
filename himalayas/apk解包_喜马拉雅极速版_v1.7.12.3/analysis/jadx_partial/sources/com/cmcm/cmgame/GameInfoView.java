package com.cmcm.cmgame;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewTreeObserver;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GameInfoView extends RecyclerView {
    public static final a aLL = new a(null);
    private final com.cmcm.cmgame.gamedata.d aLJ;
    private final ViewTreeObserver.OnScrollChangedListener aLK;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2534b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(a.b.b.a aVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameInfoView(Context context) {
        super(context);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        this.aLJ = new com.cmcm.cmgame.gamedata.d();
        this.aLK = b.aLM;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(attributeSet, "attrs");
        this.aLJ = new com.cmcm.cmgame.gamedata.d();
        this.aLK = b.aLM;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(attributeSet, "attrs");
        this.aLJ = new com.cmcm.cmgame.gamedata.d();
        this.aLK = b.aLM;
        a();
    }

    static final class b implements ViewTreeObserver.OnScrollChangedListener {
        public static final b aLM = new b();

        b() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            com.cmcm.cmgame.home.a.ym().b();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && getVisibility() == 0) {
            this.f2534b++;
            if (this.f2534b < 5) {
                new com.cmcm.cmgame.report.i().a("", "", 1, (short) 0, (short) 0, 2);
            }
        }
    }

    private final void a() {
        b();
        c();
        com.cmcm.cmgame.activity.j.xK().b();
    }

    private final void b() {
        d();
    }

    private final void c() {
        List<com.cmcm.cmgame.gamedata.b.i> listXp = com.cmcm.cmgame.a.aLz.xp();
        List<com.cmcm.cmgame.gamedata.b.i> list = listXp;
        if (list == null || list.isEmpty()) {
            Log.d("gamesdk_GameData", "#1 data invalid");
            return;
        }
        Log.d("gamesdk_GameData", "#1 data size => " + listXp.size());
        this.aLJ.a(listXp);
    }

    private final void d() {
        setLayoutManager(new GridLayoutManager(com.cmcm.cmgame.utils.m.a(), 3));
        setNestedScrollingEnabled(false);
        a(new com.cmcm.cmgame.utils.f(getResources().getDimensionPixelSize(l.b.cmgame_sdk_gamelist_line_spacing), getResources().getDimensionPixelSize(l.b.cmgame_sdk_gamelist_item_width), 3));
        setAdapter(this.aLJ);
        getViewTreeObserver().addOnScrollChangedListener(this.aLK);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.aLK);
        com.cmcm.cmgame.home.a.ym().c();
        super.onDetachedFromWindow();
    }
}
