package com.ximalaya.ting.lite.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.GridView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.internal.LoadingLayout;
import com.handmark.pulltorefresh.library.internal.XmLoadingLayout;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreGridView;

/* JADX INFO: loaded from: classes2.dex */
public class SearchPullToRefreshGridView extends RefreshLoadMoreGridView {
    private int bAt;
    private boolean bAx;
    private long bAy;
    private long bAz;

    public SearchPullToRefreshGridView(Context context) {
        super(context);
        this.bAz = 400L;
        setShowIndicator(false);
    }

    public SearchPullToRefreshGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bAz = 400L;
        setShowIndicator(false);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public LoadingLayout getLoadingLayout(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.Orientation orientation, TypedArray typedArray) {
        XmLoadingLayout xmLoadingLayout = new XmLoadingLayout(context, mode, orientation, typedArray);
        if (this.bAt == 0) {
            this.bAt = WebView.NIGHT_MODE_COLOR;
        }
        xmLoadingLayout.setAllViewColor(this.bAt);
        xmLoadingLayout.setLoadingDrawable(null);
        return xmLoadingLayout;
    }

    public void setRefreshMinIntervalState(boolean z) {
        this.bAx = z;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void onReleaseToRefresh() {
        super.onReleaseToRefresh();
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreGridView, com.handmark.pulltorefresh.library.PullToRefreshBase.OnRefreshListener2
    public void onPullDownToRefresh(PullToRefreshBase<GridView> pullToRefreshBase) {
        super.onPullDownToRefresh(pullToRefreshBase);
        if (this.bAx) {
            this.bAy = System.currentTimeMillis();
        }
    }
}
