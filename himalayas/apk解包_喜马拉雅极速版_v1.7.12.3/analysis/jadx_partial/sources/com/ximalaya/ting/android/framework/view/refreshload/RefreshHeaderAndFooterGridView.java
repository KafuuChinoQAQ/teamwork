package com.ximalaya.ting.android.framework.view.refreshload;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.WrapperListAdapter;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class RefreshHeaderAndFooterGridView extends RefreshLoadMoreGridView {
    public static boolean DEBUG = false;
    private c bAl;
    private AdapterView.OnItemLongClickListener bxJ;
    private View bxK;
    private int bxL;
    private ArrayList<a> bxM;
    private ArrayList<a> bxN;
    private ListAdapter bxO;
    private int fo;
    private AdapterView.OnItemClickListener mOnItemClickListener;

    private void KQ() {
    }

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean z) {
    }

    private static class a {
        public ViewGroup bxQ;
        public Object data;
        public boolean isSelectable;

        private a() {
        }
    }

    public RefreshHeaderAndFooterGridView(Context context) {
        super(context);
        this.fo = -1;
        this.bxK = null;
        this.bxL = -1;
        this.bxM = new ArrayList<>();
        this.bxN = new ArrayList<>();
        KQ();
    }

    public RefreshHeaderAndFooterGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.fo = -1;
        this.bxK = null;
        this.bxL = -1;
        this.bxM = new ArrayList<>();
        this.bxN = new ArrayList<>();
        KQ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ListAdapter adapter = ((GridView) getRefreshableView()).getAdapter();
        if (adapter == null || !(adapter instanceof b)) {
            return;
        }
        ((b) adapter).setNumColumns(getNumColumnsCompatible());
    }

    public int getHeaderViewCount() {
        return this.bxM.size();
    }

    public int getFooterViewCount() {
        return this.bxN.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(11)
    public int getNumColumnsCompatible() {
        if (Build.VERSION.SDK_INT >= 11) {
            return ((GridView) getRefreshableView()).getNumColumns();
        }
        try {
            Field declaredField = GridView.class.getDeclaredField("mNumColumns");
            declaredField.setAccessible(true);
            return declaredField.getInt(this);
        } catch (Exception unused) {
            int i = this.fo;
            if (i != -1) {
                return i;
            }
            throw new RuntimeException("Can not determine the mNumColumns for this API platform, please call setNumColumns to set it.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(16)
    private int getColumnWidthCompatible() {
        if (Build.VERSION.SDK_INT >= 16) {
            return ((GridView) getRefreshableView()).getColumnWidth();
        }
        try {
            Field declaredField = GridView.class.getDeclaredField("mColumnWidth");
            declaredField.setAccessible(true);
            return declaredField.getInt(this);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.bxK = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(16)
    public int getVerticalSpacing() {
        int verticalSpacing;
        try {
            if (Build.VERSION.SDK_INT < 16) {
                Field declaredField = GridView.class.getDeclaredField("mVerticalSpacing");
                declaredField.setAccessible(true);
                verticalSpacing = declaredField.getInt(this);
            } else {
                verticalSpacing = ((GridView) getRefreshableView()).getVerticalSpacing();
            }
            return verticalSpacing;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(16)
    public int getHorizontalSpacing() {
        int horizontalSpacing;
        try {
            if (Build.VERSION.SDK_INT < 16) {
                Field declaredField = GridView.class.getDeclaredField("mHorizontalSpacing");
                declaredField.setAccessible(true);
                horizontalSpacing = declaredField.getInt(this);
            } else {
                horizontalSpacing = ((GridView) getRefreshableView()).getHorizontalSpacing();
            }
            return horizontalSpacing;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getRowHeight() {
        int i = this.bxL;
        if (i > 0) {
            return i;
        }
        ListAdapter adapter = ((GridView) getRefreshableView()).getAdapter();
        int numColumnsCompatible = getNumColumnsCompatible();
        if (adapter == null || adapter.getCount() <= (this.bxM.size() + this.bxN.size()) * numColumnsCompatible) {
            return -1;
        }
        int columnWidthCompatible = getColumnWidthCompatible();
        View view = ((GridView) getRefreshableView()).getAdapter().getView(numColumnsCompatible * this.bxM.size(), this.bxK, this);
        AbsListView.LayoutParams layoutParams = (AbsListView.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new AbsListView.LayoutParams(-1, -2, 0);
            view.setLayoutParams(layoutParams);
        }
        view.measure(getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(columnWidthCompatible, 1073741824), 0, layoutParams.width), getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, layoutParams.height));
        this.bxK = view;
        this.bxL = view.getMeasuredHeight();
        return this.bxL;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase
    public void setAdapter(ListAdapter listAdapter) {
        this.bxO = listAdapter;
        if (this.bxM.size() > 0 || this.bxN.size() > 0) {
            b bVar = new b(this.bxM, this.bxN, listAdapter);
            int numColumnsCompatible = getNumColumnsCompatible();
            if (numColumnsCompatible > 1) {
                bVar.setNumColumns(numColumnsCompatible);
            }
            super.setAdapter(bVar);
            return;
        }
        super.setAdapter(listAdapter);
    }

    public ListAdapter getOriginalAdapter() {
        return this.bxO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setNumColumns(int i) {
        ((GridView) getRefreshableView()).setNumColumns(i);
        this.fo = i;
        ListAdapter adapter = ((GridView) getRefreshableView()).getAdapter();
        if (adapter == null || !(adapter instanceof b)) {
            return;
        }
        ((b) adapter).setNumColumns(i);
    }

    private static class b implements Filterable, WrapperListAdapter {
        static final ArrayList<a> bxS = new ArrayList<>();
        private final ListAdapter EZ;
        ArrayList<a> bxM;
        ArrayList<a> bxN;
        boolean bxT;
        private final boolean bxU;
        private final DataSetObservable bxR = new DataSetObservable();
        private int fo = 1;
        private int bxL = -1;
        private boolean bxV = true;
        private boolean bxW = false;

        public b(ArrayList<a> arrayList, ArrayList<a> arrayList2, ListAdapter listAdapter) {
            this.EZ = listAdapter;
            this.bxU = listAdapter instanceof Filterable;
            if (arrayList == null) {
                this.bxM = bxS;
            } else {
                this.bxM = arrayList;
            }
            if (arrayList2 == null) {
                this.bxN = bxS;
            } else {
                this.bxN = arrayList2;
            }
            this.bxT = j(this.bxM) && j(this.bxN);
        }

        public void setNumColumns(int i) {
            if (i >= 1 && this.fo != i) {
                this.fo = i;
                notifyDataSetChanged();
            }
        }

        public int getHeadersCount() {
            return this.bxM.size();
        }

        public int getFootersCount() {
            return this.bxN.size();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            ListAdapter listAdapter = this.EZ;
            return listAdapter == null || listAdapter.isEmpty();
        }

        private boolean j(ArrayList<a> arrayList) {
            if (arrayList == null) {
                return true;
            }
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                if (!it.next().isSelectable) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (this.EZ != null) {
                return ((getFootersCount() + getHeadersCount()) * this.fo) + KR();
            }
            return (getFootersCount() + getHeadersCount()) * this.fo;
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.EZ;
            return listAdapter == null || (this.bxT && listAdapter.areAllItemsEnabled());
        }

        private int KR() {
            double dCeil = Math.ceil((this.EZ.getCount() * 1.0f) / this.fo);
            double d = this.fo;
            Double.isNaN(d);
            return (int) (dCeil * d);
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            int iKR;
            int headersCount = getHeadersCount();
            int i2 = this.fo;
            int i3 = headersCount * i2;
            if (i < i3) {
                return i % i2 == 0 && this.bxM.get(i / i2).isSelectable;
            }
            int i4 = i - i3;
            if (this.EZ != null) {
                iKR = KR();
                if (i4 < iKR) {
                    return i4 < this.EZ.getCount() && this.EZ.isEnabled(i4);
                }
            } else {
                iKR = 0;
            }
            int i5 = i4 - iKR;
            int i6 = this.fo;
            return i5 % i6 == 0 && this.bxN.get(i5 / i6).isSelectable;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int headersCount = getHeadersCount();
            int i2 = this.fo;
            int i3 = headersCount * i2;
            if (i < i3) {
                if (i % i2 == 0) {
                    return this.bxM.get(i / i2).data;
                }
                return null;
            }
            int i4 = i - i3;
            int iKR = 0;
            if (this.EZ != null && i4 < (iKR = KR())) {
                if (i4 < this.EZ.getCount()) {
                    return this.EZ.getItem(i4);
                }
                return null;
            }
            int i5 = i4 - iKR;
            if (i5 % this.fo == 0) {
                return this.bxN.get(i5).data;
            }
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            int i2;
            int headersCount = getHeadersCount() * this.fo;
            ListAdapter listAdapter = this.EZ;
            if (listAdapter == null || i < headersCount || (i2 = i - headersCount) >= listAdapter.getCount()) {
                return -1L;
            }
            return this.EZ.getItemId(i2);
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            ListAdapter listAdapter = this.EZ;
            return listAdapter != null && listAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int iKR = 0;
            if (RefreshHeaderAndFooterGridView.DEBUG) {
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(i);
                objArr[1] = Boolean.valueOf(view == null);
                Log.d("GridViewHeaderAndFooter", String.format("getView: %s, reused: %s", objArr));
            }
            int headersCount = getHeadersCount();
            int i2 = this.fo;
            int i3 = headersCount * i2;
            if (i < i3) {
                ViewGroup viewGroup2 = this.bxM.get(i / i2).bxQ;
                if (i % this.fo == 0) {
                    return viewGroup2;
                }
                if (view == null) {
                    view = new View(viewGroup.getContext());
                }
                view.setVisibility(4);
                view.setMinimumHeight(viewGroup2.getHeight());
                return view;
            }
            int i4 = i - i3;
            if (this.EZ != null && i4 < (iKR = KR())) {
                if (i4 < this.EZ.getCount()) {
                    return this.EZ.getView(i4, view, viewGroup);
                }
                if (view == null) {
                    view = new View(viewGroup.getContext());
                }
                view.setVisibility(4);
                view.setMinimumHeight(this.bxL);
                return view;
            }
            int i5 = i4 - iKR;
            if (i5 < getCount()) {
                ViewGroup viewGroup3 = this.bxN.get(i5 / this.fo).bxQ;
                if (i % this.fo == 0) {
                    return viewGroup3;
                }
                if (view == null) {
                    view = new View(viewGroup.getContext());
                }
                view.setVisibility(4);
                view.setMinimumHeight(viewGroup3.getHeight());
                return view;
            }
            throw new ArrayIndexOutOfBoundsException(i);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            int iKR;
            int i2;
            int headersCount = getHeadersCount() * this.fo;
            ListAdapter listAdapter = this.EZ;
            int viewTypeCount = listAdapter == null ? 0 : listAdapter.getViewTypeCount() - 1;
            int size = -2;
            if (this.bxV && i < headersCount) {
                if (i == 0 && this.bxW) {
                    size = this.bxM.size() + viewTypeCount + this.bxN.size() + 1 + 1;
                }
                int i3 = this.fo;
                if (i % i3 != 0) {
                    size = (i / i3) + 1 + viewTypeCount;
                }
            }
            int i4 = i - headersCount;
            if (this.EZ != null) {
                iKR = KR();
                if (i4 >= 0 && i4 < iKR) {
                    if (i4 < this.EZ.getCount()) {
                        size = this.EZ.getItemViewType(i4);
                    } else if (this.bxV) {
                        size = this.bxM.size() + viewTypeCount + 1;
                    }
                }
            } else {
                iKR = 0;
            }
            if (this.bxV && (i2 = i4 - iKR) >= 0 && i2 < getCount() && i2 % this.fo != 0) {
                size = viewTypeCount + this.bxM.size() + 1 + (i2 / this.fo) + 1;
            }
            if (RefreshHeaderAndFooterGridView.DEBUG) {
                Log.d("GridViewHeaderAndFooter", String.format("getItemViewType: pos: %s, result: %s", Integer.valueOf(i), Integer.valueOf(size), Boolean.valueOf(this.bxV), Boolean.valueOf(this.bxW)));
            }
            return size;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            ListAdapter listAdapter = this.EZ;
            int viewTypeCount = listAdapter == null ? 1 : listAdapter.getViewTypeCount();
            if (this.bxV) {
                int size = this.bxM.size() + 1 + this.bxN.size();
                if (this.bxW) {
                    size++;
                }
                viewTypeCount += size;
            }
            if (RefreshHeaderAndFooterGridView.DEBUG) {
                Log.d("GridViewHeaderAndFooter", String.format("getViewTypeCount: %s", Integer.valueOf(viewTypeCount)));
            }
            return viewTypeCount;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.bxR.registerObserver(dataSetObserver);
            ListAdapter listAdapter = this.EZ;
            if (listAdapter != null) {
                listAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.bxR.unregisterObserver(dataSetObserver);
            ListAdapter listAdapter = this.EZ;
            if (listAdapter != null) {
                listAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Filterable
        public Filter getFilter() {
            if (this.bxU) {
                return ((Filterable) this.EZ).getFilter();
            }
            return null;
        }

        @Override // android.widget.WrapperListAdapter
        public ListAdapter getWrappedAdapter() {
            return this.EZ;
        }

        public void notifyDataSetChanged() {
            this.bxR.notifyChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
        ((GridView) getRefreshableView()).setOnItemClickListener(getItemClickHandler());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.bxJ = onItemLongClickListener;
        ((GridView) getRefreshableView()).setOnItemLongClickListener(getItemClickHandler());
    }

    private c getItemClickHandler() {
        if (this.bAl == null) {
            this.bAl = new c();
        }
        return this.bAl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    class c implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RefreshHeaderAndFooterGridView.java", c.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.android.framework.view.refreshload.RefreshHeaderAndFooterGridView$ItemClickHandler", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 841);
        }

        private c() {
        }

        static final void a(c cVar, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            int headerViewCount;
            if (RefreshHeaderAndFooterGridView.this.mOnItemClickListener == null || (headerViewCount = i - (RefreshHeaderAndFooterGridView.this.getHeaderViewCount() * RefreshHeaderAndFooterGridView.this.getNumColumnsCompatible())) < 0) {
                return;
            }
            RefreshHeaderAndFooterGridView.this.mOnItemClickListener.onItemClick(adapterView, view, headerViewCount, j);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            f.Hn().c(new com.ximalaya.ting.android.framework.view.refreshload.c(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            int headerViewCount;
            if (RefreshHeaderAndFooterGridView.this.bxJ == null || (headerViewCount = i - (RefreshHeaderAndFooterGridView.this.getHeaderViewCount() * RefreshHeaderAndFooterGridView.this.getNumColumnsCompatible())) < 0) {
                return true;
            }
            RefreshHeaderAndFooterGridView.this.bxJ.onItemLongClick(adapterView, view, headerViewCount, j);
            return true;
        }
    }
}
