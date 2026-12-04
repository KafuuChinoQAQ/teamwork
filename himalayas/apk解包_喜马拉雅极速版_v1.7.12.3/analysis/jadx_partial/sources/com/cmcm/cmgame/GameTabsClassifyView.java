package com.cmcm.cmgame;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.cmcm.cmgame.view.CmAutofitViewPager;
import com.cmcm.cmgame.view.tablayout.CmSlidingTabLayout;
import com.google.gson.Gson;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GameTabsClassifyView extends LinearLayout {
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private com.cmcm.cmgame.gamedata.o aLN;
    private CmAutofitViewPager aLO;
    private CmSlidingTabLayout aLP;
    private com.cmcm.cmgame.gamedata.b.j aLQ;
    private List<com.cmcm.cmgame.gamedata.b.d> e;
    private int f;

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("GameTabsClassifyView.kt", GameTabsClassifyView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 64);
    }

    public final com.cmcm.cmgame.gamedata.b.j getGameUISettingInfo() {
        return this.aLQ;
    }

    public final void setGameUISettingInfo(com.cmcm.cmgame.gamedata.b.j jVar) {
        this.aLQ = jVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameTabsClassifyView(Context context) {
        super(context);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameTabsClassifyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(attributeSet, "attrs");
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameTabsClassifyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(attributeSet, "attrs");
        a(context);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && getVisibility() == 0) {
            this.f++;
            if (this.f < 5) {
                new com.cmcm.cmgame.report.i().a("", "", 1, (short) 0, (short) 0, 0);
            }
        }
    }

    private final void a(Context context) {
        b(context);
    }

    private final void b(Context context) {
        c(context);
    }

    private final void c(Context context) {
        setVerticalGravity(1);
        Object systemService = context.getSystemService("layout_inflater");
        if (systemService == null) {
            throw new a.c("null cannot be cast to non-null type android.view.LayoutInflater");
        }
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        int i = l.e.cmgame_sdk_classify_tabs_layout;
        GameTabsClassifyView gameTabsClassifyView = this;
        View view = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), gameTabsClassifyView, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i), gameTabsClassifyView)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        View viewFindViewById = view.findViewById(l.d.gameClassifyTabLayoutTitle);
        if (!(viewFindViewById instanceof CmSlidingTabLayout)) {
            viewFindViewById = null;
        }
        this.aLP = (CmSlidingTabLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(l.d.gameClassifyViewPager);
        if (!(viewFindViewById2 instanceof CmAutofitViewPager)) {
            viewFindViewById2 = null;
        }
        this.aLO = (CmAutofitViewPager) viewFindViewById2;
    }

    private final void a() {
        com.cmcm.cmgame.gamedata.b.j jVar = this.aLQ;
        if (jVar != null) {
            Integer tabIndicatorColor = jVar.getTabIndicatorColor();
            if (tabIndicatorColor != null) {
                int iIntValue = tabIndicatorColor.intValue();
                CmSlidingTabLayout cmSlidingTabLayout = this.aLP;
                if (cmSlidingTabLayout != null) {
                    cmSlidingTabLayout.setIndicatorColor(iIntValue);
                }
            }
            Float tabIndicatorHeight = jVar.getTabIndicatorHeight();
            if (tabIndicatorHeight != null) {
                float fFloatValue = tabIndicatorHeight.floatValue();
                CmSlidingTabLayout cmSlidingTabLayout2 = this.aLP;
                if (cmSlidingTabLayout2 != null) {
                    cmSlidingTabLayout2.setIndicatorHeight(fFloatValue);
                }
            }
            Float tabIndicatorCornerRadius = jVar.getTabIndicatorCornerRadius();
            if (tabIndicatorCornerRadius != null) {
                float fFloatValue2 = tabIndicatorCornerRadius.floatValue();
                CmSlidingTabLayout cmSlidingTabLayout3 = this.aLP;
                if (cmSlidingTabLayout3 != null) {
                    cmSlidingTabLayout3.setIndicatorCornerRadius(fFloatValue2);
                }
            }
            Integer tabTitleTextSelectColor = jVar.getTabTitleTextSelectColor();
            if (tabTitleTextSelectColor != null) {
                int iIntValue2 = tabTitleTextSelectColor.intValue();
                CmSlidingTabLayout cmSlidingTabLayout4 = this.aLP;
                if (cmSlidingTabLayout4 != null) {
                    cmSlidingTabLayout4.setTextSelectColor(iIntValue2);
                }
            }
            Integer tabTitleTextNotSelectColor = jVar.getTabTitleTextNotSelectColor();
            if (tabTitleTextNotSelectColor != null) {
                int iIntValue3 = tabTitleTextNotSelectColor.intValue();
                CmSlidingTabLayout cmSlidingTabLayout5 = this.aLP;
                if (cmSlidingTabLayout5 != null) {
                    cmSlidingTabLayout5.setTextUnselectColor(iIntValue3);
                }
            }
        }
    }

    public final void a(Activity activity, List<com.cmcm.cmgame.gamedata.b.d> list) {
        a.b.b.c.i(list, "tabs");
        a();
        if (activity != null) {
            if (activity instanceof FragmentActivity) {
                a((FragmentActivity) activity);
                a(list);
                return;
            }
            throw new RuntimeException("The parameters type of the init method must is FragmentActivity");
        }
    }

    private final void a(FragmentActivity fragmentActivity) {
        this.aLN = new com.cmcm.cmgame.gamedata.o(fragmentActivity.getSupportFragmentManager());
        CmAutofitViewPager cmAutofitViewPager = this.aLO;
        if (cmAutofitViewPager != null) {
            cmAutofitViewPager.setAdapter(this.aLN);
        }
        CmSlidingTabLayout cmSlidingTabLayout = this.aLP;
        if (cmSlidingTabLayout != null) {
            cmSlidingTabLayout.setViewPager(this.aLO);
        }
        CmAutofitViewPager cmAutofitViewPager2 = this.aLO;
        if (cmAutofitViewPager2 != null) {
            cmAutofitViewPager2.a(new a());
        }
    }

    public static final class a implements ViewPager.e {
        @Override // android.support.v4.view.ViewPager.e
        public void onPageScrollStateChanged(int i) {
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageScrolled(int i, float f, int i2) {
        }

        a() {
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageSelected(int i) {
            List list = GameTabsClassifyView.this.e;
            if (list != null) {
                new com.cmcm.cmgame.report.i().a(((com.cmcm.cmgame.gamedata.b.d) list.get(i)).getId(), 1);
            }
        }
    }

    private final void a(List<com.cmcm.cmgame.gamedata.b.d> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.e = list;
        Gson gson = new Gson();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                a.a.f.aBy();
            }
            com.cmcm.cmgame.gamedata.e.a aVar = com.cmcm.cmgame.gamedata.e.aOq;
            String json = gson.toJson(this.aLQ);
            a.b.b.c.h(json, "gson.toJson(gameUISettingInfo)");
            com.cmcm.cmgame.gamedata.e eVarK = aVar.k(i, json);
            arrayList2.add(((com.cmcm.cmgame.gamedata.b.d) obj).getName());
            arrayList.add(eVarK);
            i = i2;
        }
        com.cmcm.cmgame.gamedata.o oVar = this.aLN;
        if (oVar != null) {
            oVar.d(arrayList, arrayList2);
        }
        CmAutofitViewPager cmAutofitViewPager = this.aLO;
        if (cmAutofitViewPager != null) {
            cmAutofitViewPager.setOffscreenPageLimit(arrayList.size());
        }
        com.cmcm.cmgame.gamedata.o oVar2 = this.aLN;
        if (oVar2 != null) {
            oVar2.notifyDataSetChanged();
        }
        CmSlidingTabLayout cmSlidingTabLayout = this.aLP;
        if (cmSlidingTabLayout != null) {
            cmSlidingTabLayout.a();
        }
    }
}
