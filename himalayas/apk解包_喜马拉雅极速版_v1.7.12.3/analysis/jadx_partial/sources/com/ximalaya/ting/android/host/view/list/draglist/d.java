package com.ximalaya.ting.android.host.view.list.draglist;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class d implements DragSortListView.i {
    private ListView TK;
    private Bitmap cAE;
    private ImageView cAF;
    private int cAG = WebView.NIGHT_MODE_COLOR;

    @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.i
    public void a(View view, Point point, Point point2) {
    }

    public d(ListView listView) {
        this.TK = listView;
    }

    public void setBackgroundColor(int i) {
        this.cAG = i;
    }

    @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.i
    public View lM(int i) {
        ListView listView = this.TK;
        View childAt = listView.getChildAt((i + listView.getHeaderViewsCount()) - this.TK.getFirstVisiblePosition());
        if (childAt == null) {
            return null;
        }
        childAt.setPressed(false);
        childAt.setDrawingCacheEnabled(true);
        this.cAE = Bitmap.createBitmap(childAt.getDrawingCache());
        childAt.setDrawingCacheEnabled(false);
        if (this.cAF == null) {
            this.cAF = new ImageView(this.TK.getContext());
        }
        this.cAF.setBackgroundColor(this.cAG);
        this.cAF.setPadding(0, 0, 0, 0);
        this.cAF.setImageBitmap(this.cAE);
        this.cAF.setLayoutParams(new ViewGroup.LayoutParams(childAt.getWidth(), childAt.getHeight()));
        return this.cAF;
    }

    @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.i
    public void ds(View view) {
        ((ImageView) view).setImageDrawable(null);
        this.cAE.recycle();
        this.cAE = null;
    }
}
