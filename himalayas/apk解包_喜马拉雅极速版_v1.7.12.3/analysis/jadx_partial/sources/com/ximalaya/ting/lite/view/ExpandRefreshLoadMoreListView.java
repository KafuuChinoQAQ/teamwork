package com.ximalaya.ting.lite.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.b.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ExpandRefreshLoadMoreListView<T> extends RefreshLoadMoreListView implements View.OnClickListener, b {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private int dFA;
    private int dFB;
    private List<T> dFC;
    private LinearLayout dFD;
    private a<T> dFE;
    private boolean dFF;
    private boolean dFG;
    private TextView dFH;
    private PullToRefreshBase.Mode dFI;
    private b.a dFJ;
    private int dFz;

    public interface a<T> {
        void a(b bVar);

        void aX(List<T> list);

        List<T> getDataList();
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ExpandRefreshLoadMoreListView.java", ExpandRefreshLoadMoreListView.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.view.ExpandRefreshLoadMoreListView", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.RENAME_FAIL);
    }

    public ExpandRefreshLoadMoreListView(Context context) {
        super(context);
        this.dFz = -1;
        this.dFB = 0;
    }

    public ExpandRefreshLoadMoreListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dFz = -1;
        this.dFB = 0;
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView
    protected void init() {
        aBs();
        super.init();
    }

    public void aBr() {
        this.dFz = -1;
        this.dFA = 0;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshListView, com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void onRefreshing(boolean z) {
        super.onRefreshing(z);
        reset();
    }

    private void gy(boolean z) {
        this.dFC = null;
        this.dFB = 0;
        if (z) {
            setHasMore(this.dFG);
        }
        PullToRefreshBase.Mode mode = this.dFI;
        if (mode != null) {
            setMode(mode);
        }
        r.a(8, this.dFD);
    }

    public void reset() {
        this.dFF = false;
        gy(false);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase
    public void setAdapter(ListAdapter listAdapter) {
        if (listAdapter != null && (listAdapter instanceof a)) {
            this.dFE = (a) listAdapter;
            this.dFE.a(this);
        }
        super.setAdapter(listAdapter);
    }

    public void setExpandOffSet(int i, int i2) {
        this.dFz = i;
        this.dFA = i2;
    }

    public void awm() {
        r.g((ListView) getRefreshableView());
    }

    private void aBs() {
        if (this.dFD == null) {
            Context context = getContext();
            int iD = com.ximalaya.ting.android.framework.g.b.d(context, 0.5f);
            int iD2 = com.ximalaya.ting.android.framework.g.b.d(context, 12.0f);
            int iE = com.ximalaya.ting.android.framework.g.b.e(context, 6.0f);
            FrameLayout frameLayout = new FrameLayout(context);
            this.dFD = new LinearLayout(context);
            this.dFD.setOrientation(1);
            this.dFD.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            this.dFD.setPadding(iD2, iD2, iD2, iD2);
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, iD));
            this.dFH = new TextView(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            this.dFH.setLayoutParams(layoutParams);
            this.dFH.setTextSize(15.0f);
            this.dFH.setSingleLine();
            this.dFH.setEllipsize(TextUtils.TruncateAt.END);
            this.dFH.setGravity(17);
            this.dFH.setCompoundDrawablePadding(iE);
            r.a(this.dFH, 2, context.getResources().getDrawable(com.ximalaya.ting.android.c.a.b.search_arrow_gray_right3));
            r.e(this.dFH, com.ximalaya.ting.android.c.a.C0185a.search_color_999999);
            r.a(this, this.dFH);
            View view2 = new View(context);
            view2.setLayoutParams(new ViewGroup.LayoutParams(-1, iE));
            this.dFD.addView(view);
            this.dFD.addView(this.dFH);
            this.dFD.addView(view2);
            frameLayout.addView(this.dFD, 0, new FrameLayout.LayoutParams(-1, -2));
            r.a(8, this.dFD);
            if (getRefreshableView() != null) {
                r.eA(frameLayout);
                ((ListView) getRefreshableView()).addFooterView(frameLayout);
            }
        }
    }

    public void setOnExpandViewClickedListener(b.a aVar) {
        this.dFJ = aVar;
    }

    static final void a(ExpandRefreshLoadMoreListView expandRefreshLoadMoreListView, View view, org.a.a.a aVar) {
        if ((l.c(expandRefreshLoadMoreListView.dFC) || expandRefreshLoadMoreListView.dFE == null) ? false : true) {
            List<T> dataList = expandRefreshLoadMoreListView.dFE.getDataList();
            if (dataList == null) {
                dataList = new ArrayList<>();
            }
            dataList.addAll(expandRefreshLoadMoreListView.dFC);
            expandRefreshLoadMoreListView.dFE.aX(dataList);
        }
        expandRefreshLoadMoreListView.awm();
        expandRefreshLoadMoreListView.aBr();
        expandRefreshLoadMoreListView.gy(true);
        b.a aVar2 = expandRefreshLoadMoreListView.dFJ;
        if (aVar2 != null) {
            aVar2.n(view, expandRefreshLoadMoreListView.dFG);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new com.ximalaya.ting.lite.view.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
