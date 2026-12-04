package com.cmcm.cmgame;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GameView extends View {
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private LayoutInflater aLS;
    private WeakReference<View> aLT;
    private final com.cmcm.cmgame.gamedata.b.j aLU;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2535b;
    private int c;
    private float d;
    private int e;
    private float f;
    private float g;
    private float h;
    private int i;
    private int j;

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("GameView.kt", GameView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.STARTDOWNLOAD_6);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        a.b.b.c.i(canvas, "canvas");
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        a.b.b.c.i(canvas, "canvas");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameView(Context context) {
        super(context);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        this.c = Color.parseColor("#FF222222");
        this.d = com.cmcm.cmgame.utils.o.a(getContext(), 13.0f);
        this.e = Color.parseColor("#FF009AFF");
        this.f = com.cmcm.cmgame.utils.o.a(getContext(), 3.0f);
        this.g = com.cmcm.cmgame.utils.o.a(getContext(), 1.5f);
        this.h = com.cmcm.cmgame.utils.o.a(getContext(), 14.0f);
        this.i = Color.parseColor("#009AFF");
        this.j = Color.parseColor("#999999");
        this.aLU = new com.cmcm.cmgame.gamedata.b.j();
        a(context, null, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(attributeSet, "attrs");
        this.c = Color.parseColor("#FF222222");
        this.d = com.cmcm.cmgame.utils.o.a(getContext(), 13.0f);
        this.e = Color.parseColor("#FF009AFF");
        this.f = com.cmcm.cmgame.utils.o.a(getContext(), 3.0f);
        this.g = com.cmcm.cmgame.utils.o.a(getContext(), 1.5f);
        this.h = com.cmcm.cmgame.utils.o.a(getContext(), 14.0f);
        this.i = Color.parseColor("#009AFF");
        this.j = Color.parseColor("#999999");
        this.aLU = new com.cmcm.cmgame.gamedata.b.j();
        a(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(attributeSet, "attrs");
        this.c = Color.parseColor("#FF222222");
        this.d = com.cmcm.cmgame.utils.o.a(getContext(), 13.0f);
        this.e = Color.parseColor("#FF009AFF");
        this.f = com.cmcm.cmgame.utils.o.a(getContext(), 3.0f);
        this.g = com.cmcm.cmgame.utils.o.a(getContext(), 1.5f);
        this.h = com.cmcm.cmgame.utils.o.a(getContext(), 14.0f);
        this.i = Color.parseColor("#009AFF");
        this.j = Color.parseColor("#999999");
        this.aLU = new com.cmcm.cmgame.gamedata.b.j();
        a(context, attributeSet, i);
    }

    private final void a(Context context, AttributeSet attributeSet, int i) {
        this.f2535b = context;
        Object systemService = context.getSystemService("layout_inflater");
        if (!(systemService instanceof LayoutInflater)) {
            systemService = null;
        }
        this.aLS = (LayoutInflater) systemService;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.h.GameView, i, 0);
        this.aLU.setCategoryTitleSize(Float.valueOf(typedArrayObtainStyledAttributes.getDimension(l.h.GameView_cmgame_category_title_text_size, this.d)));
        this.aLU.setCategoryTitleColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(l.h.GameView_cmgame_category_title_text_color, this.c)));
        this.aLU.setBackground(typedArrayObtainStyledAttributes.getResourceId(l.h.GameView_cmgame_view_background, -1));
        this.aLU.setTabIndicatorColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(l.h.GameView_cmgame_tab_indicator_color, this.e)));
        this.aLU.setTabIndicatorHeight(Float.valueOf(typedArrayObtainStyledAttributes.getDimension(l.h.GameView_cmgame_tab_indicator_height, this.f)));
        this.aLU.setTabIndicatorCornerRadius(Float.valueOf(typedArrayObtainStyledAttributes.getDimension(l.h.GameView_cmgame_tab_indicator_cornerRadius, this.g)));
        this.aLU.setTabTitleTextSelectColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(l.h.GameView_cmgame_tab_title_text_select_color, this.i)));
        this.aLU.setTabTitleTextNotSelectColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(l.h.GameView_cmgame_tab_title_text_not_select_color, this.j)));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    private final void a(View view, ViewGroup viewGroup) {
        GameView gameView = this;
        int iIndexOfChild = viewGroup.indexOfChild(gameView);
        viewGroup.removeViewInLayout(gameView);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference<View> weakReference = this.aLT;
        if (weakReference != null) {
            if (weakReference == null) {
                a.b.b.c.aBz();
            }
            View view = weakReference.get();
            if (view != null) {
                view.setVisibility(i);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
    }

    public final void l(Activity activity) {
        View viewA;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            List<com.cmcm.cmgame.gamedata.b.d> listXq = a.aLz.xq();
            List<com.cmcm.cmgame.gamedata.b.d> list = listXq;
            if (list == null || list.isEmpty()) {
                Log.e("gamesdk_GameData", "inflate game data is null");
                new com.cmcm.cmgame.report.m().a(5, 2, "请求到的数据为空");
                return;
            }
            Log.d("gamesdk_GameData", "#2 data size => " + listXq.size() + ", cal time " + (SystemClock.uptimeMillis() - jUptimeMillis));
            if (listXq.size() == 1) {
                viewA = a(l.e.game_classify_view, (ViewGroup) parent);
                View viewFindViewById = viewA.findViewById(l.d.gameInfoClassifyView);
                if (!(viewFindViewById instanceof GameInfoClassifyView)) {
                    viewFindViewById = null;
                }
                GameInfoClassifyView gameInfoClassifyView = (GameInfoClassifyView) viewFindViewById;
                this.aLU.setAutoHeight(true);
                if (gameInfoClassifyView != null) {
                    gameInfoClassifyView.setGameUISettingInfo(this.aLU);
                }
                if (gameInfoClassifyView != null) {
                    gameInfoClassifyView.a(listXq.get(0));
                }
            } else {
                View viewA2 = a(l.e.game_classify_tabs_view, (ViewGroup) parent);
                View viewFindViewById2 = viewA2.findViewById(l.d.gameTabsClassifyView);
                GameTabsClassifyView gameTabsClassifyView = (GameTabsClassifyView) (viewFindViewById2 instanceof GameTabsClassifyView ? viewFindViewById2 : null);
                this.aLU.setAutoHeight(false);
                if (gameTabsClassifyView != null) {
                    gameTabsClassifyView.setGameUISettingInfo(this.aLU);
                }
                if (gameTabsClassifyView != null) {
                    gameTabsClassifyView.a(activity, listXq);
                }
                viewA = viewA2;
            }
            if (this.aLU.getBackground() != -1) {
                viewA.setBackgroundResource(this.aLU.getBackground());
            }
            viewA.setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
            a(viewA, (ViewGroup) parent);
            this.aLT = new WeakReference<>(viewA);
            com.cmcm.cmgame.activity.j.xK().b();
            return;
        }
        throw new IllegalStateException("GameView must have a non-null ViewGroup viewParent");
    }

    private final View a(int i, ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = this.aLS;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(this.f2535b);
        } else if (layoutInflaterFrom == null) {
            a.b.b.c.aBz();
        }
        View view = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        a.b.b.c.h(view, "factory.inflate(layoutResource, parent, false)");
        return view;
    }
}
