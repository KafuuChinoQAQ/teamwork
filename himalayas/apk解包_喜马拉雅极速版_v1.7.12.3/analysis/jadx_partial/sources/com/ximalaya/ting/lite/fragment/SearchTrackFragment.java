package com.ximalaya.ting.lite.fragment;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.c;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.lite.a.b;
import com.ximalaya.ting.lite.adapter.SearchTrackAdapter;
import com.ximalaya.ting.lite.b.r;
import com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment;

/* JADX INFO: loaded from: classes2.dex */
public class SearchTrackFragment extends BaseFilterDataSubTabFragment {
    private SearchTrackAdapter ddT;

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected String atF() {
        return "track";
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected boolean atJ() {
        return true;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected boolean atN() {
        return true;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment, com.ximalaya.ting.lite.fragment.base.h
    public boolean atO() {
        return true;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected void g(ViewGroup viewGroup, boolean z) {
        if (viewGroup == null || this.ddX == null || !atP() || this.ddX.getParent() == viewGroup) {
            return;
        }
        r.eA(this.ddX);
        if (this.ddX != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r.cast(this.ddX.getLayoutParams(), ViewGroup.MarginLayoutParams.class);
            if (marginLayoutParams == null) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            }
            marginLayoutParams.topMargin = 0;
            viewGroup.addView(this.ddX);
        }
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected String aaQ() {
        return b.aBh();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment, com.ximalaya.ting.lite.fragment.base.BaseSearchFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return SearchTrackFragment.class.getSimpleName();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected Class<?> atG() {
        return TrackM.class;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected HolderAdapter<?> atH() {
        if (this.ddT == null) {
            this.ddT = new SearchTrackAdapter(this.mContext);
        }
        return this.ddT;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected String nv(int i) {
        if (this.den != 0) {
            return "uid:" + this.den;
        }
        if (i == -1) {
            return null;
        }
        return "categoryId:" + i;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).b((c) this.ddT);
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).a(this.ddT);
            p.getDownloadService().registerDownloadCallback(this.ddT);
            auo();
            return;
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).c(this.ddT);
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).b((com.ximalaya.ting.android.opensdk.player.a.b) this.ddT);
        p.getDownloadService().unRegisterDownloadCallback(this.ddT);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment, com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    protected BaseFragment.a atL() {
        new g.j().nl(12903).mO("searchNoResult").bj("searchWord", this.keyword).bj("currModule", "searchTrack").ath();
        return super.atL();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).b((c) this.ddT);
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).a(this.ddT);
        p.getDownloadService().registerDownloadCallback(this.ddT);
        super.IJ();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).c(this.ddT);
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).b((com.ximalaya.ting.android.opensdk.player.a.b) this.ddT);
        p.getDownloadService().unRegisterDownloadCallback(this.ddT);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    public boolean atP() {
        return !aul() && this.den == 0 && super.atP();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseFilterDataSubTabFragment
    protected void a(AdapterView<?> adapterView, View view, int i, Object obj) {
        super.a(adapterView, view, i, obj);
        TrackM trackM = (TrackM) obj;
        trackM.setSearchModuleItemClicked(true);
        if (aul()) {
            h(trackM);
            ID();
        } else if (trackM.getAlbum() != null && trackM.getAlbum().getAlbumId() > 0) {
            d.a(this.mContext, (Track) trackM, view, 99, true);
        } else {
            d.a(this.mContext, trackM.getDataId(), 99, view);
        }
    }
}
