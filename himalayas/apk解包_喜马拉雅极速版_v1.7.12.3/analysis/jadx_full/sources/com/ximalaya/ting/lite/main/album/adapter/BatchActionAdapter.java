package com.ximalaya.ting.lite.main.album.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BatchActionAdapter extends HolderAdapter<Track> {
    private final int type;

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Track track, int i, HolderAdapter.a aVar) {
    }

    public BatchActionAdapter(Context context, List<Track> list, int i) {
        super(context, list);
        this.type = i;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_album_download_batch;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        a aVar = new a();
        aVar.dgA = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_size);
        aVar.cvy = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_item_album_down_title);
        aVar.dgB = (CheckBox) view.findViewById(com.ximalaya.ting.android.a.a.f.main_checkbox);
        return aVar;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Track track, int i) {
        a aVar2 = (a) aVar;
        boolean extra = track.getExtra();
        aVar2.cvy.setText(track.getTrackTitle());
        aVar2.dgB.setChecked(extra);
        if (this.type == 1) {
            a(aVar2, track);
        }
    }

    private void a(a aVar, Track track) {
        aVar.dgA.setText(x.j(track.getDownloadSize()));
        if (p.getDownloadService().isAddToDownload(track)) {
            aVar.cvy.setTextColor(Color.parseColor("#b2bac8"));
            aVar.dgB.setButtonDrawable(com.ximalaya.ting.android.a.a.e.host_checkbox_disable);
        } else {
            aVar.cvy.setTextColor(Color.parseColor("#394257"));
            aVar.dgB.setButtonDrawable(com.ximalaya.ting.android.a.a.e.host_checkbox_bg);
        }
    }

    public void checkAll() {
        if (getCount() <= 0) {
            return;
        }
        for (T t : this.listData) {
            if (this.type == 1 && !p.getDownloadService().isAddToDownload(t)) {
                t.setExtra(true);
            }
        }
        notifyDataSetChanged();
    }

    public void auY() {
        if (getCount() <= 0) {
            return;
        }
        for (T t : this.listData) {
            if (this.type == 1 && !p.getDownloadService().isAddToDownload(t)) {
                t.setExtra(false);
            }
        }
        notifyDataSetChanged();
    }

    public boolean auZ() {
        if (getCount() <= 0) {
            return false;
        }
        for (T t : this.listData) {
            if (!p.getDownloadService().isAddToDownload(t) && t.getExtra()) {
                return true;
            }
        }
        return false;
    }

    public boolean ava() {
        for (T t : this.listData) {
            if (this.type == 1 && !p.getDownloadService().isAddToDownload(t) && !t.getExtra()) {
                return false;
            }
        }
        return true;
    }

    public List<Track> avb() {
        if (getCount() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (T tConvertToDownloadTrack : this.listData) {
            if (tConvertToDownloadTrack.getExtra()) {
                if (tConvertToDownloadTrack instanceof TrackM) {
                    tConvertToDownloadTrack = TrackM.convertToDownloadTrack(tConvertToDownloadTrack);
                }
                arrayList.add(tConvertToDownloadTrack);
            }
        }
        return arrayList;
    }

    private class a extends HolderAdapter.a {
        TextView cvy;
        TextView dgA;
        CheckBox dgB;

        private a() {
        }
    }
}
