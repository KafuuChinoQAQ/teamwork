package com.ximalaya.ting.android.host.hybrid;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.internal.LoadingLayout;
import com.handmark.pulltorefresh.library.internal.XmLoadingLayout;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.hybridview.HybridView;

/* JADX INFO: loaded from: classes2.dex */
public class PullToRefreshHybridView extends PullToRefreshBase<HybridView> {
    private int bAt;

    public PullToRefreshHybridView(Context context) {
        super(context);
    }

    public PullToRefreshHybridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        try {
            super.setOverScrollMode(i);
        } catch (Throwable unused) {
        }
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public HybridView createRefreshableView(Context context, AttributeSet attributeSet) {
        HybridView hybridView = new HybridView(context, attributeSet);
        hybridView.setId(com.ximalaya.ting.android.host.a.e.web_view);
        return hybridView;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean isReadyForPullStart() {
        return ((HybridView) this.mRefreshableView).getScrollY() == 0;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean isReadyForPullEnd() {
        return ((float) ((HybridView) this.mRefreshableView).getScrollY()) >= ((float) Math.floor((double) (((float) ((HybridView) this.mRefreshableView).getWebView().getContentHeight()) * ((HybridView) this.mRefreshableView).getWebView().getScale()))) - ((float) ((HybridView) this.mRefreshableView).getHeight());
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void onPtrRestoreInstanceState(Bundle bundle) {
        super.onPtrRestoreInstanceState(bundle);
        ((HybridView) this.mRefreshableView).getWebView().restoreState(bundle);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void onPtrSaveInstanceState(Bundle bundle) {
        super.onPtrSaveInstanceState(bundle);
        ((HybridView) this.mRefreshableView).getWebView().saveState(bundle);
    }

    public void setAllHeaderViewColor(int i) {
        if (getHeaderLayout() == null || !(getHeaderLayout() instanceof XmLoadingLayout)) {
            return;
        }
        getHeaderLayout().setAllViewColor(i);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void onRefreshing(boolean z) {
        super.onRefreshing(false);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public LoadingLayout createLoadingLayout(Context context, PullToRefreshBase.Mode mode, TypedArray typedArray) {
        LoadingLayout loadingLayoutCreateLoadingLayout = super.createLoadingLayout(context, mode, typedArray);
        if (loadingLayoutCreateLoadingLayout instanceof XmLoadingLayout) {
            XmLoadingLayout xmLoadingLayout = (XmLoadingLayout) loadingLayoutCreateLoadingLayout;
            if (this.bAt == 0) {
                this.bAt = WebView.NIGHT_MODE_COLOR;
            }
            xmLoadingLayout.setAllViewColor(this.bAt);
            xmLoadingLayout.setLoadingDrawable(null);
        }
        return loadingLayoutCreateLoadingLayout;
    }
}
