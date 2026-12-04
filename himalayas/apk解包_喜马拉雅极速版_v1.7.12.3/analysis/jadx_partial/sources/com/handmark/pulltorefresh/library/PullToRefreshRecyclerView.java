package com.handmark.pulltorefresh.library;

import android.content.Context;
import android.support.v4.f.n;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import org.a.a.a;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes.dex */
public class PullToRefreshRecyclerView extends PullToRefreshBase<RecyclerView> implements PullToRefreshBase.OnRefreshListener {
    private ProgressBar footerLoadingBar;
    private TextView footerLoadingTV;
    private View footerView;
    private boolean isInsideAppBarLayout;
    private boolean isLoadingMore;
    private boolean mHasMore;
    private AdapterView.OnItemClickListener mOnItemClickListener;
    private IRefreshLoadMoreListener mRefreshLoadMoreListener;

    public interface IRefreshLoadMoreListener {
        void onMore();

        void onRefresh();
    }

    public PullToRefreshRecyclerView(Context context) {
        super(context);
        this.mHasMore = false;
        this.isLoadingMore = false;
        this.isInsideAppBarLayout = false;
        init();
    }

    public PullToRefreshRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mHasMore = false;
        this.isLoadingMore = false;
        this.isInsideAppBarLayout = false;
        init();
    }

    public PullToRefreshRecyclerView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
        this.mHasMore = false;
        this.isLoadingMore = false;
        this.isInsideAppBarLayout = false;
        init();
    }

    public PullToRefreshRecyclerView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle animationStyle) {
        super(context, mode, animationStyle);
        this.mHasMore = false;
        this.isLoadingMore = false;
        this.isInsideAppBarLayout = false;
        init();
    }

    private void init() {
        this.footerView = View.inflate(getContext(), R.layout.ptr_view_footer_refresh, null);
        this.footerLoadingBar = (ProgressBar) this.footerView.findViewById(R.id.ptr_ui_footer_loading_bar);
        this.footerLoadingTV = (TextView) this.footerView.findViewById(R.id.ptr_ui_footer_loading_tv);
        this.footerView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        setOnRefreshListener(this);
        setPullToRefreshOverScrollEnabled(false);
        resetState();
    }

    public void setHasMore(boolean z) {
        this.mHasMore = z;
        finishLoadingMore();
        if (z) {
            this.footerLoadingBar.setVisibility(8);
            this.footerLoadingTV.setVisibility(0);
            this.footerLoadingTV.setText(R.string.ptr_ui_load_more);
        }
    }

    public void startLoadingMore() {
        this.isLoadingMore = true;
        this.footerLoadingBar.setVisibility(0);
        this.footerLoadingTV.setVisibility(0);
        this.footerLoadingTV.setText(R.string.ptr_ui_loading_more);
    }

    public void finishLoadingMore() {
        this.isLoadingMore = false;
        if (!this.mHasMore) {
            this.footerLoadingBar.setVisibility(8);
            this.footerLoadingTV.setVisibility(0);
            this.footerLoadingTV.setText("");
        }
        if (isEmpty()) {
            this.footerLoadingBar.setVisibility(8);
            this.footerLoadingTV.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isEmpty() {
        RecyclerView.a adapter = ((RecyclerView) this.mRefreshableView).getAdapter();
        if (adapter == null) {
            return true;
        }
        if (adapter instanceof HeaderViewAdapterWrapper) {
            return ((HeaderViewAdapterWrapper) adapter).getRealItemCount() == 0;
        }
        return adapter.getItemCount() == 0;
    }

    public void resetState() {
        setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        this.footerLoadingBar.setVisibility(8);
        this.footerLoadingTV.setVisibility(8);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public RecyclerView createRefreshableView(Context context, AttributeSet attributeSet) {
        RecyclerView recyclerView = new RecyclerView(context, attributeSet);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.a(new RecyclerView.m() { // from class: com.handmark.pulltorefresh.library.PullToRefreshRecyclerView.1
            @Override // android.support.v7.widget.RecyclerView.m
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                super.onScrollStateChanged(recyclerView2, i);
                if (recyclerView2.canScrollVertically(1) || PullToRefreshRecyclerView.this.isEmpty() || !PullToRefreshRecyclerView.this.mHasMore || PullToRefreshRecyclerView.this.isLoadingMore || PullToRefreshRecyclerView.this.mRefreshLoadMoreListener == null) {
                    return;
                }
                PullToRefreshRecyclerView.this.startLoadingMore();
                PullToRefreshRecyclerView.this.mRefreshLoadMoreListener.onMore();
            }

            @Override // android.support.v7.widget.RecyclerView.m
            public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                super.onScrolled(recyclerView2, i, i2);
            }
        });
        recyclerView.setId(android.R.id.list);
        return recyclerView;
    }

    public void setOnRefreshLoadMoreListener(IRefreshLoadMoreListener iRefreshLoadMoreListener) {
        this.mRefreshLoadMoreListener = iRefreshLoadMoreListener;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    public void setAdapter(RecyclerView.a aVar) {
        ((RecyclerView) this.mRefreshableView).setAdapter(new HeaderViewAdapterWrapper(aVar));
        addFooterView(this.footerView);
    }

    public void onRefreshComplete(boolean z) {
        super.onRefreshComplete();
        setHasMore(z);
    }

    public int getHeaderViewsCount() {
        RecyclerView.a adapter = ((RecyclerView) this.mRefreshableView).getAdapter();
        if (adapter instanceof HeaderViewAdapterWrapper) {
            return ((HeaderViewAdapterWrapper) adapter).getHeaderCount();
        }
        return 0;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean isReadyForPullEnd() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((RecyclerView) this.mRefreshableView).getLayoutManager();
        if (linearLayoutManager == null) {
            return false;
        }
        int iNX = linearLayoutManager.nX();
        int iNY = linearLayoutManager.nY();
        if (iNY >= (((RecyclerView) this.mRefreshableView).getAdapter().getItemCount() - 1) - 1) {
            View childAt = ((RecyclerView) this.mRefreshableView).getChildAt(iNY - iNX);
            return childAt != null && childAt.getBottom() <= ((RecyclerView) this.mRefreshableView).getBottom();
        }
        return false;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean isReadyForPullStart() {
        LinearLayoutManager linearLayoutManager;
        View childAt;
        return (this.isInsideAppBarLayout || (linearLayoutManager = (LinearLayoutManager) ((RecyclerView) this.mRefreshableView).getLayoutManager()) == null || linearLayoutManager.nX() > 1 || (childAt = ((RecyclerView) this.mRefreshableView).getChildAt(0)) == null || childAt.getTop() < ((RecyclerView) this.mRefreshableView).getTop()) ? false : true;
    }

    public void addHeaderView(View view) {
        RecyclerView.a adapter = ((RecyclerView) this.mRefreshableView).getAdapter();
        if (adapter instanceof HeaderViewAdapterWrapper) {
            HeaderViewAdapterWrapper headerViewAdapterWrapper = (HeaderViewAdapterWrapper) adapter;
            headerViewAdapterWrapper.addHeaderView(view);
            headerViewAdapterWrapper.notifyDataSetChanged();
        }
    }

    public void addFooterView(View view) {
        RecyclerView.a adapter = ((RecyclerView) this.mRefreshableView).getAdapter();
        if (adapter instanceof HeaderViewAdapterWrapper) {
            HeaderViewAdapterWrapper headerViewAdapterWrapper = (HeaderViewAdapterWrapper) adapter;
            headerViewAdapterWrapper.addFooterView(view);
            headerViewAdapterWrapper.notifyDataSetChanged();
        }
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.OnRefreshListener
    public void onRefresh(PullToRefreshBase pullToRefreshBase) {
        IRefreshLoadMoreListener iRefreshLoadMoreListener = this.mRefreshLoadMoreListener;
        if (iRefreshLoadMoreListener != null) {
            iRefreshLoadMoreListener.onRefresh();
        }
    }

    class HeaderViewAdapterWrapper extends RecyclerView.a<RecyclerView.v> {
        private static final int BASE_ITEM_TYPE_FOOTER = 20000;
        private static final int BASE_ITEM_TYPE_HEADER = 10000;
        private static final int TAG_CLICK_ITEM_POSITION = -1;
        private RecyclerView.a mInnerAdapter;
        private n<View> mHeaderViews = new n<>();
        private n<View> mFooterViews = new n<>();
        private RecyclerView.c mDataObserver = new RecyclerView.c() { // from class: com.handmark.pulltorefresh.library.PullToRefreshRecyclerView.HeaderViewAdapterWrapper.1
            @Override // android.support.v7.widget.RecyclerView.c
            public void onChanged() {
                super.onChanged();
                HeaderViewAdapterWrapper.this.notifyDataSetChanged();
            }

            @Override // android.support.v7.widget.RecyclerView.c
            public void onItemRangeChanged(int i, int i2) {
                super.onItemRangeChanged(i, i2);
                HeaderViewAdapterWrapper headerViewAdapterWrapper = HeaderViewAdapterWrapper.this;
                headerViewAdapterWrapper.notifyItemRangeChanged(i + headerViewAdapterWrapper.getHeaderCount(), i2);
            }

            @Override // android.support.v7.widget.RecyclerView.c
            public void onItemRangeInserted(int i, int i2) {
                super.onItemRangeInserted(i, i2);
                HeaderViewAdapterWrapper headerViewAdapterWrapper = HeaderViewAdapterWrapper.this;
                headerViewAdapterWrapper.notifyItemRangeInserted(i + headerViewAdapterWrapper.getHeaderCount(), i2);
            }

            @Override // android.support.v7.widget.RecyclerView.c
            public void onItemRangeRemoved(int i, int i2) {
                super.onItemRangeRemoved(i, i2);
                HeaderViewAdapterWrapper headerViewAdapterWrapper = HeaderViewAdapterWrapper.this;
                headerViewAdapterWrapper.notifyItemRangeRemoved(i + headerViewAdapterWrapper.getHeaderCount(), i2);
            }

            @Override // android.support.v7.widget.RecyclerView.c
            public void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i, i2, i3);
                int headerCount = HeaderViewAdapterWrapper.this.getHeaderCount();
                HeaderViewAdapterWrapper.this.notifyItemRangeChanged(i + headerCount, i2 + headerCount + i3);
            }
        };

        public HeaderViewAdapterWrapper(RecyclerView.a aVar) {
            aVar.registerAdapterDataObserver(this.mDataObserver);
            this.mInnerAdapter = aVar;
        }

        private boolean isHeaderViewPos(int i) {
            return i < this.mHeaderViews.size();
        }

        public int getHeaderCount() {
            return this.mHeaderViews.size();
        }

        public void addHeaderView(View view) {
            n<View> nVar = this.mHeaderViews;
            nVar.put(nVar.size() + 10000, view);
        }

        private boolean isFooterViewPos(int i) {
            return i >= this.mHeaderViews.size() + this.mInnerAdapter.getItemCount();
        }

        public int getFooterCount() {
            return this.mFooterViews.size();
        }

        public void addFooterView(View view) {
            n<View> nVar = this.mFooterViews;
            nVar.put(nVar.size() + 20000, view);
        }

        @Override // android.support.v7.widget.RecyclerView.a
        public RecyclerView.v onCreateViewHolder(ViewGroup viewGroup, int i) {
            RecyclerView.v vVarOnCreateViewHolder;
            if (this.mHeaderViews.get(i) != null) {
                vVarOnCreateViewHolder = new HeaderViewHolder(this.mHeaderViews.get(i));
            } else if (this.mFooterViews.get(i) != null) {
                vVarOnCreateViewHolder = new FooterViewHolder(this.mFooterViews.get(i));
            } else {
                vVarOnCreateViewHolder = this.mInnerAdapter.onCreateViewHolder(viewGroup, i);
            }
            vVarOnCreateViewHolder.itemView.setOnClickListener(new AnonymousClass2());
            return vVarOnCreateViewHolder;
        }

        /* JADX INFO: renamed from: com.handmark.pulltorefresh.library.PullToRefreshRecyclerView$HeaderViewAdapterWrapper$2, reason: invalid class name */
        class AnonymousClass2 implements View.OnClickListener {
            private static final a.InterfaceC0333a ajc$tjp_0 = null;

            /* JADX INFO: renamed from: com.handmark.pulltorefresh.library.PullToRefreshRecyclerView$HeaderViewAdapterWrapper$2$AjcClosure1 */
            public class AjcClosure1 extends org.a.b.a.a {
                public AjcClosure1(Object[] objArr) {
                    super(objArr);
                }

                @Override // org.a.b.a.a
                public Object run(Object[] objArr) {
                    Object[] objArr2 = this.state;
                    AnonymousClass2.onClick_aroundBody0((AnonymousClass2) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
                    return null;
                }
            }

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                b bVar = new b("PullToRefreshRecyclerView.java", AnonymousClass2.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.handmark.pulltorefresh.library.PullToRefreshRecyclerView$HeaderViewAdapterWrapper$2", "android.view.View", "v", "", "void"), 420);
            }

            AnonymousClass2() {
            }

            static final void onClick_aroundBody0(AnonymousClass2 anonymousClass2, View view, a aVar) {
                if (PullToRefreshRecyclerView.this.mOnItemClickListener != null) {
                    int iIntValue = view.getTag(-1) == null ? -1 : ((Integer) view.getTag(-1)).intValue();
                    if (iIntValue < 0) {
                        return;
                    }
                    PullToRefreshRecyclerView.this.mOnItemClickListener.onItemClick(null, view, iIntValue, iIntValue);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                a aVarA = b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        @Override // android.support.v7.widget.RecyclerView.a
        public int getItemViewType(int i) {
            if (isHeaderViewPos(i)) {
                return this.mHeaderViews.keyAt(i);
            }
            if (isFooterViewPos(i)) {
                return this.mFooterViews.keyAt((i - getHeaderCount()) - getRealItemCount());
            }
            return this.mInnerAdapter.getItemViewType(i - getHeaderCount());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getRealItemCount() {
            return this.mInnerAdapter.getItemCount();
        }

        @Override // android.support.v7.widget.RecyclerView.a
        public void onBindViewHolder(RecyclerView.v vVar, int i) {
            vVar.itemView.setTag(-1, Integer.valueOf(i));
            if (isHeaderViewPos(i) || isFooterViewPos(i)) {
                return;
            }
            this.mInnerAdapter.onBindViewHolder(vVar, i - getHeaderCount());
        }

        @Override // android.support.v7.widget.RecyclerView.a
        public int getItemCount() {
            return getHeaderCount() + getRealItemCount() + getFooterCount();
        }

        class HeaderViewHolder extends RecyclerView.v {
            public HeaderViewHolder(View view) {
                super(view);
            }
        }

        class FooterViewHolder extends RecyclerView.v {
            public FooterViewHolder(View view) {
                super(view);
            }
        }
    }
}
