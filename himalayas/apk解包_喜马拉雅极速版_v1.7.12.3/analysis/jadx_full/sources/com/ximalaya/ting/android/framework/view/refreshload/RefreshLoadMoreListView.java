package com.ximalaya.ting.android.framework.view.refreshload;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.handmark.pulltorefresh.library.internal.IRefreshPullProportion;
import com.handmark.pulltorefresh.library.internal.LoadingLayout;
import com.handmark.pulltorefresh.library.internal.XmLoadingLayout;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RefreshLoadMoreListView extends PullToRefreshListView implements PullToRefreshBase.OnLastItemVisibleListener, PullToRefreshBase.OnRefreshListener<ListView>, IRefreshPullProportion {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    public static int bAs;
    int amq;
    int amr;
    private Runnable bAA;
    private IRefreshPullProportion bAB;
    private View bAC;
    private c bAD;
    private e bAE;
    private List<AbsListView.OnScrollListener> bAF;
    private List<d> bAG;
    private boolean bAH;
    private com.ximalaya.ting.android.framework.view.refreshload.a bAo;
    private boolean bAp;
    private boolean bAq;
    private boolean bAr;
    private int bAt;
    private int bAu;
    private a bAv;
    private com.ximalaya.ting.android.framework.view.refreshload.b bAw;
    private boolean bAx;
    private long bAy;
    private long bAz;
    private Context context;
    private ProgressBar footerLoadingBar;
    private TextView footerLoadingTV;
    private View footerView;
    private boolean hasMore;
    public boolean isLoadingMore;
    private boolean isShow;

    public interface a {
        void jF(int i);
    }

    public interface c {
    }

    public interface d {
        void o(View view, int i, int i2);
    }

    public interface e {
        void jG(int i);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("RefreshLoadMoreListView.java", RefreshLoadMoreListView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 461);
    }

    public RefreshLoadMoreListView(Context context) {
        super(context);
        this.isLoadingMore = false;
        this.hasMore = true;
        this.bAq = false;
        this.bAr = false;
        this.bAt = WebView.NIGHT_MODE_COLOR;
        this.bAu = this.bAt;
        this.bAz = 800L;
        this.bAH = false;
        this.context = context;
        init();
    }

    public RefreshLoadMoreListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isLoadingMore = false;
        this.hasMore = true;
        this.bAq = false;
        this.bAr = false;
        this.bAt = WebView.NIGHT_MODE_COLOR;
        this.bAu = this.bAt;
        this.bAz = 800L;
        this.bAH = false;
        this.context = context;
        init();
    }

    public void setScrollHeightListener(a aVar) {
        this.bAv = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void init() {
        this.footerView = View.inflate(getContext(), com.ximalaya.ting.android.framework.c.i.framework_view_footer_refresh, null);
        this.footerLoadingBar = (ProgressBar) this.footerView.findViewById(com.ximalaya.ting.android.framework.c.g.ui_footer_loading_bar);
        this.footerLoadingTV = (TextView) this.footerView.findViewById(com.ximalaya.ting.android.framework.c.g.ui_footer_loading_tv);
        ((ListView) getRefreshableView()).addFooterView(this.footerView);
        setOnLastItemVisibleListener(this);
        setOnRefreshListener(this);
        setPullToRefreshOverScrollEnabled(false);
        this.footerView.setOnClickListener(new AnonymousClass1());
        resetState();
        bAs = com.ximalaya.ting.android.framework.g.b.d(getContext(), 40.0f);
        super.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView.2
            private boolean bAL;
            private SparseArray bAJ = new SparseArray(0);
            private int bAK = 0;
            private int bAM = 0;

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
                if (RefreshLoadMoreListView.this.bAF != null) {
                    Iterator it = RefreshLoadMoreListView.this.bAF.iterator();
                    while (it.hasNext()) {
                        ((AbsListView.OnScrollListener) it.next()).onScrollStateChanged(absListView, i);
                    }
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (RefreshLoadMoreListView.this.bAF != null) {
                    Iterator it = RefreshLoadMoreListView.this.bAF.iterator();
                    while (it.hasNext()) {
                        ((AbsListView.OnScrollListener) it.next()).onScroll(absListView, i, i2, i3);
                    }
                }
                this.bAK = i;
                View childAt = absListView.getChildAt(0);
                if (childAt != null) {
                    b bVar = (b) this.bAJ.get(i);
                    if (bVar == null) {
                        bVar = RefreshLoadMoreListView.this.new b();
                    }
                    bVar.height = childAt.getHeight();
                    bVar.top = childAt.getTop();
                    this.bAJ.append(i, bVar);
                    int scrollY = getScrollY();
                    if (RefreshLoadMoreListView.this.bAv != null) {
                        RefreshLoadMoreListView.this.bAv.jF(scrollY);
                    }
                    if (!RefreshLoadMoreListView.this.bAq || RefreshLoadMoreListView.this.bAr || this.bAM == scrollY) {
                        return;
                    }
                    this.bAM = scrollY;
                    if (scrollY <= RefreshLoadMoreListView.bAs) {
                        RefreshLoadMoreListView.this.jE(scrollY);
                        this.bAL = false;
                    } else {
                        if (this.bAL) {
                            return;
                        }
                        RefreshLoadMoreListView.this.jE(scrollY);
                        if (RefreshLoadMoreListView.this.getState() == PullToRefreshBase.State.RESET) {
                            this.bAL = true;
                        }
                    }
                }
            }

            private int getScrollY() {
                int i;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i = this.bAK;
                    if (i2 >= i) {
                        break;
                    }
                    b bVar = (b) this.bAJ.get(i2);
                    if (bVar != null) {
                        i3 += bVar.height;
                    }
                    i2++;
                }
                b bVar2 = (b) this.bAJ.get(i);
                if (bVar2 == null) {
                    bVar2 = RefreshLoadMoreListView.this.new b();
                }
                return i3 - bVar2.top;
            }
        });
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RefreshLoadMoreListView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView$1", "android.view.View", "v", "", "void"), 127);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            RefreshLoadMoreListView.this.onLastItemVisible();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new com.ximalaya.ting.android.framework.view.refreshload.d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jE(int i) {
        Intent intent = new Intent("scroll_change_listener_action");
        intent.putExtra("scroll_change_data", i);
        android.support.v4.content.c.N(getContext()).f(intent);
    }

    public void setInScrollViewInside(boolean z) {
        this.bAr = z;
    }

    @Deprecated
    public void setOnScrollChangeListener(d dVar) {
        a(dVar);
    }

    public void a(d dVar) {
        if (this.bAG == null) {
            this.bAG = new ArrayList();
        }
        this.bAG.add(dVar);
    }

    class b {
        int height = 0;
        int top = 0;

        b() {
        }
    }

    public View getFooterView() {
        return this.footerView;
    }

    public void resetState() {
        setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        this.footerLoadingBar.setVisibility(8);
        this.footerLoadingTV.setVisibility(8);
    }

    public void setFooterViewColor(int i) {
        View view = this.footerView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setFooterTextViewColor(int i) {
        TextView textView = this.footerLoadingTV;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFooterViewVisible(int i) {
        if (this.footerView != null) {
            ((ListView) getRefreshableView()).setFooterDividersEnabled(false);
            this.footerView.setVisibility(i);
        }
    }

    public void setOnRefreshLoadMoreListener(com.ximalaya.ting.android.framework.view.refreshload.a aVar) {
        this.bAo = aVar;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.OnLastItemVisibleListener
    public void onLastItemVisible() {
        if (isEmpty() || !this.hasMore || this.isLoadingMore || this.bAo == null) {
            return;
        }
        startLoadingMore();
        this.bAo.onMore();
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
        finishLoadingMore();
        if (z) {
            this.footerLoadingBar.setVisibility(8);
            this.footerLoadingTV.setVisibility(0);
            this.footerLoadingTV.setText(com.ximalaya.ting.android.framework.c.j.framework_ui_load_more);
        }
    }

    public void setHasMoreOnly(boolean z) {
        this.hasMore = z;
    }

    /* JADX INFO: renamed from: onRefreshComplete, reason: merged with bridge method [inline-methods] */
    public void dg(final boolean z) {
        if (this.bAx && Lq() && isRefreshing()) {
            Lp();
            this.bAA = new Runnable() { // from class: com.ximalaya.ting.android.framework.view.refreshload.-$$Lambda$RefreshLoadMoreListView$AY3W2RIW6pVBEILTAWIaEv6iHZU
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.dg(z);
                }
            };
            postDelayed(this.bAA, this.bAz / 2);
        } else {
            if (this.bAx) {
                Lp();
            }
            super.onRefreshComplete();
            setHasMore(z);
        }
    }

    public void setRefreshMinIntervalState(boolean z) {
        this.bAx = z;
    }

    private void Lp() {
        removeCallbacks(this.bAA);
        this.bAA = null;
    }

    private boolean Lq() {
        return System.currentTimeMillis() - this.bAy < this.bAz;
    }

    public void setHasMoreNoFooterView(boolean z) {
        this.hasMore = z;
        finishLoadingMore();
        if (z) {
            this.footerLoadingBar.setVisibility(8);
            this.footerLoadingTV.setVisibility(0);
            this.footerLoadingTV.setText(com.ximalaya.ting.android.framework.c.j.framework_ui_load_more);
        } else {
            this.footerLoadingBar.setVisibility(8);
            this.footerLoadingTV.setVisibility(8);
        }
    }

    public void setFootViewText(String str) {
        this.footerLoadingBar.setVisibility(8);
        this.footerLoadingTV.setVisibility(0);
        this.footerLoadingTV.setText(str);
    }

    public void setFootViewText(int i) {
        this.isLoadingMore = false;
        this.footerLoadingBar.setVisibility(8);
        this.footerLoadingTV.setVisibility(0);
        this.footerLoadingTV.setText(i);
    }

    public void setFooterViewClickListener(View.OnClickListener onClickListener) {
        this.footerView.setOnClickListener(onClickListener);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.OnRefreshListener
    public void onRefresh(PullToRefreshBase<ListView> pullToRefreshBase) {
        if (this.bAx) {
            this.bAy = System.currentTimeMillis();
        }
        this.hasMore = true;
        this.isLoadingMore = false;
        com.ximalaya.ting.android.framework.view.refreshload.a aVar = this.bAo;
        if (aVar != null) {
            aVar.onRefresh();
        }
    }

    public void startLoadingMore() {
        this.isLoadingMore = true;
        this.footerLoadingBar.setVisibility(0);
        this.footerLoadingTV.setVisibility(0);
        this.footerLoadingTV.setText(com.ximalaya.ting.android.framework.c.j.framework_ui_loading_more);
    }

    public void finishLoadingMore() {
        this.isLoadingMore = false;
        if (!this.hasMore) {
            this.footerLoadingBar.setVisibility(8);
            this.footerLoadingTV.setVisibility(0);
            this.footerLoadingTV.setText("");
        }
        if (isEmpty()) {
            this.footerLoadingBar.setVisibility(8);
            this.footerLoadingTV.setVisibility(0);
            this.footerLoadingTV.setText(com.ximalaya.ting.android.framework.c.j.framework_ui_loading_none);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean isEmpty() {
        return ((ListView) getRefreshableView()).getAdapter() == null || ((ListView) getRefreshableView()).getAdapter().getCount() == 0;
    }

    public void setCloneFloatViewBackground(Drawable drawable) {
        View view = this.bAC;
        if (view != null) {
            view.setBackgroundDrawable(drawable);
        }
    }

    public void setCloneFloatViewBackgroundDefualt() {
        View view = this.bAC;
        if (view != null) {
            view.setBackgroundResource(com.ximalaya.ting.android.framework.c.d.framework_transparent_gray);
        }
    }

    public void setPaddingForStatusBar(boolean z) {
        this.bAp = z;
    }

    public void setOnCloneFloatViewVisibilityChangedCallback(c cVar) {
        this.bAD = cVar;
    }

    public void setSendScrollListener(boolean z) {
        this.bAq = z;
    }

    public void setIsShowLastSoundInfo(boolean z) {
        this.isShow = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        int x = (int) motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.amr = y;
            this.amq = x;
        } else if (action == 2) {
            int i = this.amr - y;
            int i2 = this.amq - x;
            if (this.bAE != null && Math.abs(i) > 8 && Math.abs(i) > Math.abs(i2)) {
                if (i >= 0) {
                    this.bAE.jG(0);
                } else {
                    this.bAE.jG(1);
                }
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    public void setOnScrollDirectionListener(e eVar) {
        this.bAE = eVar;
    }

    public void setIsShowLoadingLabel(boolean z) {
        getHeaderLayout().setIsShowRefreshText(z);
        getListViewLoadingView().setIsShowRefreshText(z);
    }

    public void setIsRandomLabel(boolean z) {
        getHeaderLayout().setIsRandomRefresh(z);
        getListViewLoadingView().setIsRandomRefresh(z);
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase
    @Deprecated
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        a(onScrollListener);
    }

    public void a(AbsListView.OnScrollListener onScrollListener) {
        if (this.bAF == null) {
            this.bAF = new ArrayList();
        }
        this.bAF.add(onScrollListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View rootView = getRootView();
        if (rootView != null) {
            KeyEvent.Callback callbackFindViewById = rootView.findViewById(com.ximalaya.ting.android.framework.c.g.framework_tab_top_bg);
            if (callbackFindViewById instanceof com.ximalaya.ting.android.framework.view.refreshload.b) {
                this.bAw = (com.ximalaya.ting.android.framework.view.refreshload.b) callbackFindViewById;
            }
        }
        Lr();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Lr() {
        View view = this;
        while (true) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            View view2 = (View) parent;
            if (parent instanceof ViewPager) {
                ViewPager viewPager = (ViewPager) parent;
                Object tag = viewPager.getTag(com.ximalaya.ting.android.framework.c.g.framework_home_page_view_pager);
                if ((tag instanceof Boolean) && ((Boolean) tag).booleanValue()) {
                    this.bAq = true;
                    return;
                }
                Object tag2 = viewPager.getTag(com.ximalaya.ting.android.framework.c.g.host_vip_tab_viewage);
                if ((tag2 instanceof Boolean) && ((Boolean) tag2).booleanValue()) {
                    if (parent.getParent() instanceof View) {
                        KeyEvent.Callback callbackFindViewById = ((View) parent.getParent()).findViewById(com.ximalaya.ting.android.framework.c.g.host_vip_tab_top_bg);
                        if (callbackFindViewById instanceof com.ximalaya.ting.android.framework.view.refreshload.b) {
                            this.bAw = (com.ximalaya.ting.android.framework.view.refreshload.b) callbackFindViewById;
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            view = view2;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        com.ximalaya.ting.android.framework.view.refreshload.b bVar;
        super.scrollTo(i, i2);
        List<d> list = this.bAG;
        if (list != null) {
            Iterator<d> it = list.iterator();
            while (it.hasNext()) {
                it.next().o(this, i, i2);
            }
        }
        if (!this.bAq || (bVar = this.bAw) == null) {
            return;
        }
        int iLo = bVar.Lo();
        int i3 = WebView.NIGHT_MODE_COLOR;
        if (iLo == 0) {
            if (this.bAw.Ln() != 0 && this.bAw.Ln() != -1) {
                i3 = -1;
            }
            setAllHeaderViewColor(i3);
            return;
        }
        setAllHeaderViewColor(WebView.NIGHT_MODE_COLOR);
    }

    public int getMyHeaderSize() {
        return getHeaderSize();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected LoadingLayout createLoadingLayout(Context context, PullToRefreshBase.Mode mode, TypedArray typedArray) {
        LoadingLayout loadingLayoutCreateLoadingLayout = super.createLoadingLayout(context, mode, typedArray);
        if (loadingLayoutCreateLoadingLayout instanceof XmLoadingLayout) {
            XmLoadingLayout xmLoadingLayout = (XmLoadingLayout) loadingLayoutCreateLoadingLayout;
            if (this.bAt == 0) {
                this.bAt = WebView.NIGHT_MODE_COLOR;
            }
            xmLoadingLayout.setAllViewColor(this.bAt);
            xmLoadingLayout.setIRefreshPullProportion(this);
            xmLoadingLayout.setLoadingDrawable(null);
        }
        return loadingLayoutCreateLoadingLayout;
    }

    public void setAllHeaderViewColor(int i) {
        if (this.bAu == i) {
            return;
        }
        this.bAu = i;
        this.bAt = i;
        getLoadingLayoutProxy().setAllViewColor(i);
    }

    public int getHeaderViewColor() {
        return this.bAt;
    }

    public void setRefreshPullProportion(IRefreshPullProportion iRefreshPullProportion) {
        this.bAB = iRefreshPullProportion;
    }

    @Override // com.handmark.pulltorefresh.library.internal.IRefreshPullProportion
    public void onPullProportionChange(float f) {
        IRefreshPullProportion iRefreshPullProportion = this.bAB;
        if (iRefreshPullProportion != null) {
            iRefreshPullProportion.onPullProportionChange(f);
        }
    }

    public void setIntercept(boolean z) {
        this.bAH = z;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.bAH) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.bAH) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
