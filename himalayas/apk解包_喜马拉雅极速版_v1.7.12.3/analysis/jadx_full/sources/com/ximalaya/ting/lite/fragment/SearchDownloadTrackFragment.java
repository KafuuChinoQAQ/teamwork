package com.ximalaya.ting.lite.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.c;
import com.ximalaya.ting.lite.b.b;
import com.ximalaya.ting.lite.b.f;
import com.ximalaya.ting.lite.b.q;
import com.ximalaya.ting.lite.b.r;
import com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SearchDownloadTrackFragment extends BaseVerticalSearchFragment<List<Track>, Track> implements IDownloadTaskCallback, f<Long, Void, List<Track>> {
    private List<Track> ddI;
    private boolean ddJ;
    private AbstractTrackAdapter ddK;
    private long ddL;

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onCancel(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDownloadProgress(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onError(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.lite.b.f
    public void onPreExecute() {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onStartNewTask(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onUpdateTrack(BaseDownloadTask baseDownloadTask) {
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        super.B(bundle);
        r.a(this.deW, com.ximalaya.ting.android.c.a.e.search_search_download_hint);
    }

    public static SearchDownloadTrackFragment bv(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("album_id", j);
        SearchDownloadTrackFragment searchDownloadTrackFragment = new SearchDownloadTrackFragment();
        searchDownloadTrackFragment.setArguments(bundle);
        return searchDownloadTrackFragment;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment
    protected void atR() {
        super.atR();
        this.dfa.setHasMoreOnly(false);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment
    protected void M(Bundle bundle) {
        super.M(bundle);
        this.ddL = bundle.getLong("album_id", -1L);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment
    public HolderAdapter<Track> atS() {
        if (this.ddK == null) {
            this.ddK = q.d(getContext(), null, 19);
        }
        return this.ddK;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment
    public void a(int i, View view, Track track) {
        if (track != null) {
            track.getDataId();
        }
        if (eY() != null) {
            AbstractTrackAdapter abstractTrackAdapter = this.ddK;
            int i2 = 0;
            int size = (abstractTrackAdapter == null || l.c(abstractTrackAdapter.getListData())) ? 0 : this.ddK.getListData().size();
            if (size > 200) {
                int i3 = i + 100;
                if (i3 <= size) {
                    size = i3;
                }
                int i4 = i - 100;
                if (i4 >= 0) {
                    i = 100;
                    i2 = i4;
                }
                d.b((Context) eY(), this.ddK.getListData().subList(i2, size), i, true, view);
                return;
            }
            d.b((Context) eY(), this.ddK.getListData(), i, true, view);
        }
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment
    protected String nb(String str) {
        return getString(com.ximalaya.ting.android.c.a.e.search_in_search_track_no_content_format, str);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b((c) this.ddK);
        p.getDownloadService().registerDownloadCallback(new com.ximalaya.ting.lite.b.d(this));
        AbstractTrackAdapter abstractTrackAdapter = this.ddK;
        if (abstractTrackAdapter != null) {
            abstractTrackAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    /* JADX INFO: renamed from: aG, reason: merged with bridge method [inline-methods] */
    public BaseFragment.a bA(List<Track> list) {
        if (l.c(list)) {
            if (this.dfb != 0) {
                this.dfb.clear();
            }
            fQ(false);
            return BaseFragment.a.OK;
        }
        fQ(false);
        if (this.dfb != 0) {
            this.dfb.H((List<E>) list);
            this.dfb.notifyDataSetChanged();
        }
        return BaseFragment.a.OK;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        fM(false);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment
    protected void atT() {
        super.atT();
        a(BaseFragment.a.OK);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment
    protected void nc(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            List<Track> listC = c(this.ddI, str);
            if (this.chf != 0) {
                this.chf.onSuccess((T) listC);
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (this.chf != 0) {
                this.chf.onError(0, e.toString());
            }
        }
    }

    @Override // com.ximalaya.ting.lite.b.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<Track> doInBackground(Long... lArr) {
        long jLongValue = lArr[0].longValue();
        if (jLongValue > 0) {
            return p.getDownloadService().getAllDownloadedTracksInAlbum(jLongValue);
        }
        return p.getDownloadService().getSortedDownloadedTrack();
    }

    @Override // com.ximalaya.ting.lite.b.f
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(List<Track> list) {
        if (IX()) {
            this.ddI = list;
            this.ddJ = false;
            a(BaseFragment.a.OK);
        }
    }

    private List<Track> c(List<Track> list, String str) throws Exception {
        ArrayList arrayList = new ArrayList();
        if (!l.c(list) && !TextUtils.isEmpty(str)) {
            for (int i = 0; i < list.size(); i++) {
                Track track = list.get(i);
                if (a(track, str)) {
                    arrayList.add(track);
                }
            }
        }
        return arrayList;
    }

    private boolean a(Track track, String str) {
        return (track == null || TextUtils.isEmpty(track.getTrackTitle()) || !track.getTrackTitle().contains(str)) ? false : true;
    }

    private void fM(boolean z) {
        if (z && this.ddJ) {
            return;
        }
        a(BaseFragment.a.LOADING);
        new b(new com.ximalaya.ting.lite.b.a(this)).o(Long.valueOf(this.ddL));
        this.ddJ = z;
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment, android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 3) {
            if (TextUtils.isEmpty(r.c(this.deW)) && !l.c(this.ddI)) {
                bA(this.ddI);
            } else if (this.dfb != null && this.dfb.getCount() > 0) {
                a(BaseFragment.a.OK);
            } else {
                a(BaseFragment.a.NOCONTENT);
            }
            aut();
            return true;
        }
        return super.onEditorAction(textView, i, keyEvent);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onComplete(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask != null && baseDownloadTask.getTrack() != null) {
            this.ddI.add(baseDownloadTask.getTrack());
        } else {
            fM(true);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback
    public void onDelete() {
        fM(true);
    }
}
