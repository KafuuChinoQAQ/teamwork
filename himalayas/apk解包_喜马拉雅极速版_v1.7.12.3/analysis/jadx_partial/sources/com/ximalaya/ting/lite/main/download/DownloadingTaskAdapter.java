package com.ximalaya.ting.lite.main.download;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.view.bar.RoundProgressBar;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadingTaskAdapter extends HolderAdapter<BaseDownloadTask> {
    public DownloadingTaskAdapter(Activity activity, List<BaseDownloadTask> list) {
        super(activity, list);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, BaseDownloadTask baseDownloadTask, int i, HolderAdapter.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_iv_del) {
            b(baseDownloadTask);
        }
    }

    private static class a extends com.ximalaya.ting.android.opensdk.util.j<Object, Object, Object> {
        private com.ximalaya.ting.android.framework.view.dialog.j dnR = null;
        private WeakReference<DownloadingTaskAdapter> dnS;
        private BaseDownloadTask dnT;

        a(DownloadingTaskAdapter downloadingTaskAdapter, BaseDownloadTask baseDownloadTask) {
            this.dnS = new WeakReference<>(downloadingTaskAdapter);
            this.dnT = baseDownloadTask;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Object... objArr) {
            com.ximalaya.ting.android.host.util.p.getDownloadService().deleteDownloadTask(this.dnT);
            return null;
        }

        @Override // android.os.AsyncTask
        protected void onPostExecute(Object obj) {
            com.ximalaya.ting.android.framework.view.dialog.j jVar = this.dnR;
            if (jVar != null) {
                jVar.cancel();
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            DownloadingTaskAdapter downloadingTaskAdapter = this.dnS.get();
            if (downloadingTaskAdapter != null) {
                this.dnR = new com.ximalaya.ting.android.framework.view.dialog.j(downloadingTaskAdapter.context);
                this.dnR.setMessage("正在清除下载列表，请等待...");
                this.dnR.Lk();
            }
        }
    }

    private void b(final BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask.getDownloadStatus() < 4) {
            new com.ximalaya.ting.android.framework.view.dialog.a(this.context).D("是否确定删除该节目?").a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.download.DownloadingTaskAdapter.1
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    new a(DownloadingTaskAdapter.this, baseDownloadTask).o(new Object[0]);
                }
            }).Ld();
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_downloading_track;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new b(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, BaseDownloadTask baseDownloadTask, int i) {
        Track track = baseDownloadTask.getTrack();
        b bVar = (b) aVar;
        com.ximalaya.ting.android.framework.c.h.bZ(this.context).a(bVar.bFs, TextUtils.isEmpty(track.getCoverUrlMiddle()) ? track.getCoverUrlSmall() : track.getCoverUrlMiddle(), com.ximalaya.ting.android.host.a.d.host_default_album_145);
        bVar.bGc.setText(x.jw(track.getDuration()));
        bVar.bzv.setText(com.ximalaya.ting.android.host.util.a.l.a(bVar.bzv.getContext(), track.getTrackTitle(), new ArrayList(), 1));
        if (track.getAlbum() != null) {
            bVar.bFu.setText(track.getAlbum().getAlbumTitle());
        }
        if (baseDownloadTask.getDownloadStatus() == 1) {
            bVar.dny.setVisibility(0);
            bVar.dny.setCricleProgressColor(-498622);
            bVar.dnz.setText("下载中");
            bVar.dnz.setTextColor(-498622);
            bVar.bGd.setImageResource(com.ximalaya.ting.android.a.a.e.main_ic_download_downloading);
        } else if (baseDownloadTask.getDownloadStatus() == 2) {
            bVar.dny.setVisibility(0);
            bVar.dny.setCricleProgressColor(-6710887);
            bVar.dnz.setText("已暂停");
            bVar.dnz.setTextColor(-6710887);
            bVar.bGd.setImageResource(com.ximalaya.ting.android.a.a.e.main_ic_download_pause);
        } else if (baseDownloadTask.getDownloadStatus() == 0) {
            bVar.dny.setVisibility(4);
            bVar.dnz.setText("待下载");
            bVar.dnz.setTextColor(-6710887);
            bVar.bGd.setImageResource(com.ximalaya.ting.android.a.a.e.main_ic_download_waiting);
        } else if (baseDownloadTask.getDownloadStatus() == 3) {
            bVar.dny.setVisibility(4);
            bVar.dnz.setText("失败");
            bVar.dnz.setTextColor(-6710887);
            bVar.bGd.setImageResource(com.ximalaya.ting.android.a.a.e.main_ic_download_wrong);
        }
        bVar.dnA.setText(x.i(baseDownloadTask.getDownloadedSize()) + "M/" + x.i(baseDownloadTask.getDownloadTotalSize()) + "M");
        bVar.dny.setProgress((int) (baseDownloadTask.getDownloadPercentage() * 100.0f));
        a(bVar.dnx, baseDownloadTask, i, (HolderAdapter.a) bVar);
        AutoTraceHelper.d(bVar.dnx, track);
    }

    public void a(ListView listView, BaseDownloadTask baseDownloadTask) {
        View viewB;
        if (listView == null || (viewB = b(listView, baseDownloadTask)) == null) {
            return;
        }
        b bVar = (b) viewB.getTag();
        long downloadedSize = baseDownloadTask.getDownloadedSize();
        long downloadTotalSize = baseDownloadTask.getDownloadTotalSize();
        if (downloadTotalSize <= 0 || downloadedSize <= 0) {
            return;
        }
        bVar.dny.setVisibility(0);
        bVar.dny.setProgress((int) (baseDownloadTask.getDownloadPercentage() * 100.0f));
        bVar.dnA.setVisibility(0);
        bVar.dnA.setText(x.i(downloadedSize) + "M/" + x.i(downloadTotalSize) + "M");
    }

    private View b(ListView listView, BaseDownloadTask baseDownloadTask) {
        int firstVisiblePosition;
        int firstVisiblePosition2;
        if (listView != null && getCount() > 0) {
            firstVisiblePosition = listView.getFirstVisiblePosition() - 1;
            while (true) {
                if (firstVisiblePosition >= getCount()) {
                    firstVisiblePosition = -1;
                    break;
                }
                if (firstVisiblePosition >= 0 && getListData() != null && baseDownloadTask.equals(getListData().get(firstVisiblePosition))) {
                    break;
                }
                firstVisiblePosition++;
            }
        } else {
            firstVisiblePosition = -1;
            break;
        }
        if (firstVisiblePosition >= 0 && (firstVisiblePosition2 = firstVisiblePosition - (listView.getFirstVisiblePosition() - listView.getHeaderViewsCount())) >= 0 && firstVisiblePosition2 < listView.getChildCount()) {
            return listView.getChildAt(firstVisiblePosition2);
        }
        return null;
    }

    private static class b extends HolderAdapter.a {
        final View bFq;
        final View bFr;
        final ImageView bFs;
        final TextView bFu;
        final TextView bGc;
        final ImageView bGd;
        final TextView bzv;
        final TextView dnA;
        final ImageView dnx;
        final RoundProgressBar dny;
        final TextView dnz;

        b(View view) {
            this.bFq = view;
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_cover);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_border_bottom);
            this.bGd = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_play_icon);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_down_track_title);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_subtitle);
            this.bGc = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_total_time);
            this.dnx = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_del);
            this.dny = (RoundProgressBar) view.findViewById(com.ximalaya.ting.android.a.a.f.main_pb_download_progress);
            this.dnz = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_status);
            this.dnA = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_file_size);
        }
    }
}
