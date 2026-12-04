package com.ximalaya.ting.lite.main.album.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.view.text.AdaptiveTextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumPagerAdapter extends HolderAdapter<a> {
    private int dgw;

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return 0;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, a aVar, int i, HolderAdapter.a aVar2) {
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, a aVar2, int i) {
    }

    public AlbumPagerAdapter(Context context, List<a> list) {
        super(context, list);
        this.dgw = 1;
    }

    public static List<a> cy(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(i2 / i);
        int i3 = 0;
        while (i3 < iCeil) {
            a aVar = new a();
            int i4 = i3 + 1;
            aVar.ny(i4);
            aVar.nz((i3 * i) + 1);
            aVar.setEndIndex(Math.min(i * i4, i2));
            aVar.nn(aVar.getStartIndex() + Constants.WAVE_SEPARATOR + aVar.getEndIndex());
            arrayList.add(aVar);
            i3 = i4;
        }
        return arrayList;
    }

    public static List<a> h(int i, int i2, boolean z) {
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(i2 / i);
        int i3 = 0;
        while (i3 < iCeil) {
            a aVar = new a();
            int i4 = i3 + 1;
            aVar.ny(i4);
            if (z) {
                aVar.nz((i3 * i) + 1);
                aVar.setEndIndex(Math.min(i * i4, i2));
                aVar.nn(aVar.getStartIndex() + Constants.WAVE_SEPARATOR + aVar.getEndIndex());
            } else {
                aVar.nz(i2 - (i3 * i));
                aVar.setEndIndex(Math.max((i2 - (i * i4)) + 1, 1));
                aVar.nn(aVar.getStartIndex() + Constants.WAVE_SEPARATOR + aVar.getEndIndex());
            }
            arrayList.add(aVar);
            i3 = i4;
        }
        return arrayList;
    }

    public void setPageId(int i) {
        this.dgw = i;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = view;
        if (view == null) {
            AdaptiveTextView adaptiveTextView = new AdaptiveTextView(this.context);
            adaptiveTextView.setWidth(-1);
            adaptiveTextView.setHeight(com.ximalaya.ting.android.framework.g.b.d(this.context, 30.0f));
            adaptiveTextView.setTextSize(15.0f);
            adaptiveTextView.setTextColor(Color.parseColor("#f5f8fa"));
            adaptiveTextView.setGravity(17);
            adaptiveTextView.setSingleLine();
            adaptiveTextView.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_album_pager_item_bg_rect_gray);
            view2 = adaptiveTextView;
        }
        AdaptiveTextView adaptiveTextView2 = (AdaptiveTextView) view2;
        a aVar = (a) this.listData.get(i);
        adaptiveTextView2.setText(aVar.dgx);
        adaptiveTextView2.setBackgroundResource(aVar.pageIndex == this.dgw ? com.ximalaya.ting.android.a.a.e.main_album_pager_item_bg_rect_orange : com.ximalaya.ting.android.a.a.e.main_album_pager_item_bg_rect_gray);
        adaptiveTextView2.setTextColor(Color.parseColor(aVar.pageIndex == this.dgw ? "#ffffff" : this.context.getString(com.ximalaya.ting.android.a.a.i.main_color_black)));
        return view2;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new HolderAdapter.a();
    }

    public static class a {
        public String dgx;
        private int dgy;
        private int dgz;
        private int pageIndex;

        public int auX() {
            return this.pageIndex;
        }

        public void ny(int i) {
            this.pageIndex = i;
        }

        public int getStartIndex() {
            return this.dgy;
        }

        public void nz(int i) {
            this.dgy = i;
        }

        public int getEndIndex() {
            return this.dgz;
        }

        public void setEndIndex(int i) {
            this.dgz = i;
        }

        public void nn(String str) {
            this.dgx = str;
        }
    }
}
