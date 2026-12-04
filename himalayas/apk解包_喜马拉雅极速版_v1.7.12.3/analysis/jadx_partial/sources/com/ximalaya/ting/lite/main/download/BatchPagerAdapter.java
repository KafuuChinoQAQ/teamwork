package com.ximalaya.ting.lite.main.download;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.view.text.AdaptiveTextView;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class BatchPagerAdapter extends HolderAdapter<a> {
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

    public BatchPagerAdapter(Context context, List<a> list) {
        super(context, list);
        this.dgw = 1;
    }

    public static List<a> h(int i, int i2, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            i = 20;
        }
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
        int i2;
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
        if (aVar.pageIndex == this.dgw) {
            i2 = com.ximalaya.ting.android.a.a.e.main_album_pager_item_bg_rect_orange;
        } else if (aVar.awv()) {
            i2 = com.ximalaya.ting.android.a.a.e.main_batch_down_pager_has_child_selected_bg;
        } else {
            i2 = com.ximalaya.ting.android.a.a.e.main_album_pager_item_bg_rect_gray;
        }
        adaptiveTextView2.setBackgroundResource(i2);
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
        private AlbumM dmo;
        private Set<Track> dmp = new android.support.v4.f.b(0);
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

        public void Z(Track track) {
            if (track.getExtra()) {
                this.dmp.add(track);
            } else {
                this.dmp.remove(track);
            }
        }

        public void awu() {
            if (com.ximalaya.ting.android.host.util.a.l.c(this.dmp)) {
                return;
            }
            Iterator<Track> it = this.dmp.iterator();
            while (it.hasNext()) {
                it.next().setExtra(false);
            }
            this.dmp.clear();
        }

        public boolean awv() {
            return !com.ximalaya.ting.android.host.util.a.l.c(this.dmp);
        }

        public Collection<Track> aww() {
            return this.dmp;
        }

        public AlbumM awx() {
            return this.dmo;
        }

        public void q(AlbumM albumM) {
            this.dmo = albumM;
        }

        public void awy() {
            com.ximalaya.ting.android.opensdk.model.track.a<TrackM> commonTrackList;
            AlbumM albumM = this.dmo;
            if (albumM == null || (commonTrackList = albumM.getCommonTrackList()) == null) {
                return;
            }
            List<T> tracks = commonTrackList.getTracks();
            if (com.ximalaya.ting.android.host.util.a.l.c(tracks)) {
                return;
            }
            Iterator it = tracks.iterator();
            while (it.hasNext()) {
                Z((TrackM) it.next());
            }
        }
    }
}
