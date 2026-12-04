package com.ximalaya.ting.lite.main.download;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadAlbumAdapter extends BaseMainAlbumAdapter {
    public DownloadAlbumAdapter(MainActivity mainActivity, List<Album> list) {
        super(mainActivity, list);
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter
    public int nB(int i) {
        return com.ximalaya.ting.android.a.a.h.main_item_album_download;
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter
    public HolderAdapter.a Q(View view, int i) {
        return new a(view);
    }

    private String aK(List<Track> list) {
        if (list == null) {
            return "";
        }
        int size = list.size();
        long videoDownloadedSize = 0;
        for (int i = 0; i != size; i++) {
            if (list.get(i) != null) {
                Track track = list.get(i);
                if (track.getDownloadStatus() == 4 && !TextUtils.isEmpty(track.getDownloadedSaveFilePath())) {
                    if (track.getDownloadedSaveFilePath().endsWith(".xm")) {
                        videoDownloadedSize += (long) track.getChargeFileSize();
                    } else {
                        videoDownloadedSize += track.getDownloadedSize();
                    }
                }
                if (track.getVideoDownloadStatus() == 4 && !TextUtils.isEmpty(track.getDownloadedVideoSaveFilePath())) {
                    videoDownloadedSize += track.getVideoDownloadedSize();
                }
            }
        }
        return x.i(videoDownloadedSize);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Album album, int i) {
        super.a(aVar, album, i);
        if (album instanceof AlbumM) {
            AlbumM albumM = (AlbumM) album;
            a aVar2 = (a) aVar;
            com.ximalaya.ting.android.downloadservice.a downLoadedAlbum = albumM.getDownLoadedAlbum();
            if (downLoadedAlbum == null) {
                aVar2.dmr.setText("0M");
            } else {
                List<Track> allDownloadedTracksInAlbum = com.ximalaya.ting.android.host.util.p.getDownloadService().getAllDownloadedTracksInAlbum(downLoadedAlbum.getAlbum().getAlbumId());
                if (allDownloadedTracksInAlbum.size() > 0) {
                    aVar2.dmr.setText(aK(allDownloadedTracksInAlbum) + "M");
                } else {
                    aVar2.dmr.setText("0M");
                }
            }
            aVar2.dhb.setText(x.aw(albumM.getIncludeTrackCount()) + " 集");
            a(aVar2.dms, albumM, i, (HolderAdapter.a) aVar2);
            AutoTraceHelper.a(aVar2.dms, "default", albumM);
            AutoTraceHelper.a(aVar2.bFq, "default", new AutoTraceHelper.DataWrap(i, albumM));
            if (com.ximalaya.ting.android.host.util.a.e(albumM) != -1) {
                aVar2.ddf.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
                aVar2.ddf.setVisibility(0);
            } else {
                aVar2.ddf.setVisibility(4);
            }
        }
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter, com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a */
    public void b(View view, final Album album, int i, HolderAdapter.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_iv_album_delete) {
            new com.ximalaya.ting.android.framework.view.dialog.a(this.context).jz(com.ximalaya.ting.android.a.a.i.main_confirm_delete_all_track_in_album).a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.download.DownloadAlbumAdapter.1
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    Album album2 = album;
                    if (!(album2 instanceof AlbumM) || ((AlbumM) album2).getDownLoadedAlbum() == null) {
                        return;
                    }
                    com.ximalaya.ting.android.downloadservice.a downLoadedAlbum = ((AlbumM) album).getDownLoadedAlbum();
                    if (downLoadedAlbum.getAlbum() != null) {
                        com.ximalaya.ting.android.host.util.p.getDownloadService().removeAllTrackListInAlbum(downLoadedAlbum.getAlbum().getAlbumId());
                        List<Track> allDownloadedTracksInAlbum = com.ximalaya.ting.android.host.util.p.getDownloadService().getAllDownloadedTracksInAlbum(downLoadedAlbum.getAlbum().getAlbumId());
                        if (allDownloadedTracksInAlbum != null && allDownloadedTracksInAlbum.size() > 0) {
                            Iterator<Track> it = allDownloadedTracksInAlbum.iterator();
                            while (it.hasNext()) {
                                BaseDownloadTask baseDownloadTaskQueryVideoTask = com.ximalaya.ting.android.host.util.p.getDownloadService().queryVideoTask(it.next());
                                if (baseDownloadTaskQueryVideoTask != null) {
                                    com.ximalaya.ting.android.host.util.p.getDownloadService().deleteDownloadTask(baseDownloadTaskQueryVideoTask);
                                }
                            }
                        }
                        DownloadAlbumAdapter.this.bf(album);
                    }
                }
            }).Ld();
        }
    }

    @Override // com.ximalaya.ting.lite.main.base.BaseMainAlbumAdapter
    protected String d(Album album) {
        com.ximalaya.ting.android.downloadservice.a downLoadedAlbum;
        return (album == null || (downLoadedAlbum = ((AlbumM) album).getDownLoadedAlbum()) == null || TextUtils.isEmpty(downLoadedAlbum.HM())) ? "" : downLoadedAlbum.HM();
    }

    public static class a extends BaseMainAlbumAdapter.b {
        ImageView ddf;
        TextView dhb;
        TextView dmr;
        ImageView dms;

        a(View view) {
            super(view);
            this.dmr = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_file_size);
            this.dhb = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_track_count);
            this.dms = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_delete);
            this.ddf = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_space_album_tag);
        }
    }
}
