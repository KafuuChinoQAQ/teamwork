package com.ximalaya.ting.lite.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class SearchTrackAdapter extends AbstractTrackAdapter {
    public SearchTrackAdapter(Context context) {
        super(context, new ArrayList());
        setTrackType(10);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Track track, int i, HolderAdapter.a aVar) {
        int id = view.getId();
        if (com.ximalaya.ting.android.c.a.c.search_btn_track_play == id) {
            a(track, false, true, view);
        } else if (com.ximalaya.ting.android.c.a.c.search_btn_list_download == id) {
            a(track, view);
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.c.a.d.search_item_result_track;
    }

    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Track track, int i) {
        if (aVar instanceof a) {
            super.a(aVar, track, i);
            a aVar2 = (a) aVar;
            Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(this.context);
            if (trackEI != null && trackEI.getDataId() == track.getDataId()) {
                aVar2.bzv.setTextColor(Color.parseColor("#E83F46"));
            } else if ((track instanceof TrackM) && ((TrackM) track).isSearchModuleItemClicked()) {
                aVar2.bzv.setTextColor(Color.parseColor("#999999"));
            } else {
                aVar2.bzv.setTextColor(Color.parseColor("#111111"));
            }
            com.ximalaya.ting.android.host.manager.z.a.a(this.context, aVar2.bGf, p.getDownloadService().getDownloadStatus(track));
            if (track.getAlbum() != null) {
                aVar2.bFu.setText(track.getAlbum().getAlbumTitle());
            }
            a(aVar2.bGf, track, i, (HolderAdapter.a) aVar2);
            AutoTraceHelper.a(aVar2.bGf, "default", "");
            a(aVar2.bGd, track, i, (HolderAdapter.a) aVar2);
            AutoTraceHelper.a(aVar2.bGd, "default", "");
            AutoTraceHelper.a(aVar2.bFq, "default", new AutoTraceHelper.DataWrap(i, track));
        }
    }

    class a extends AbstractTrackAdapter.a {
        public a(View view) {
            super(view);
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_iv_track_cover);
            this.bGd = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_btn_track_play);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_track_name);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_track_subtitle);
            this.bGa = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_track_play_count);
            this.bGc = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_track_play_duration);
            this.bFZ = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_publish_time);
            this.bGf = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_btn_list_download);
        }
    }
}
