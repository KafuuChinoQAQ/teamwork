package com.ximalaya.ting.android.host.manager.j;

import android.app.Activity;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.DownLoadTipsMsg;
import com.ximalaya.ting.android.downloadservice.base.IDownloadCallback;
import com.ximalaya.ting.android.downloadservice.base.IDownloadService;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskCallback;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class h implements IDownloadService {
    private com.ximalaya.ting.android.downloadservice.c cbr;
    private com.ximalaya.ting.android.downloadservice.e cbu;
    private int cbv;
    private boolean cbw;
    private Context context;
    private Handler handler;
    private AtomicBoolean cbn = new AtomicBoolean(false);
    private CopyOnWriteArrayList<IDownloadCallback> cbo = new CopyOnWriteArrayList<>();
    private List<IDownloadTaskCallback> cbp = new CopyOnWriteArrayList();
    private CopyOnWriteArrayList<IDownloadService.OnDataChangedListener> cbq = new CopyOnWriteArrayList<>();
    private volatile boolean cbs = false;
    private long cbt = 0;

    private boolean w(Track track) {
        return track != null;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void changeDownloadDataByUserId(long j) {
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void notifyContentObserver() {
    }

    @Override // com.ximalaya.ting.android.routeservice.base.IService
    public void init(Context context) {
        this.context = context;
        initData();
        this.cbw = m.fr(this.context).getBoolean("is_track_quality_setting_active", false);
        this.cbv = m.fr(this.context).getInt("track_quality_level", 100);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public synchronized void initData() {
        if (this.cbn.get()) {
            return;
        }
        this.cbn.set(true);
        com.ximalaya.ting.android.downloadservice.a.a.bG(this.context);
        this.handler = new Handler(Looper.getMainLooper());
        this.cbr = new com.ximalaya.ting.android.downloadservice.c(this);
        this.cbu = new com.ximalaya.ting.android.downloadservice.e(this.handler);
        this.cbt = 0L;
        a(this.cbt, false, true, false);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IUserStateChanged
    public void userLogout(long j, boolean z) {
        if (j == 0) {
            return;
        }
        this.cbr.pauseAllTaskWithUid(true, true, j);
        this.cbt = 0L;
        Iterator<IDownloadService.OnDataChangedListener> it = this.cbq.iterator();
        while (it.hasNext()) {
            it.next().onReady(true);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IUserStateChanged
    public void userChange(long j, boolean z) {
        long j2 = this.cbt;
        if (j == j2 || j == 0) {
            return;
        }
        if (j2 != 0) {
            this.cbr.pauseAllTaskWithUid(true, true, j2);
        }
        this.cbt = j;
        a(this.cbt, z, false, true);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public boolean isFetchDataBase() {
        return this.cbs;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void setFetchDataBase(boolean z) {
        this.cbs = z;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public SQLiteDatabase getDatabase() {
        return com.ximalaya.ting.android.downloadservice.a.a.getDatabase();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public Context getContext() {
        return this.context;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void addTask(BaseDownloadTask baseDownloadTask, boolean z) {
        this.cbr.addTask(baseDownloadTask, z);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void addDownloadedTask(BaseDownloadTask baseDownloadTask) {
        this.cbr.addDownloadedTask(baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void addTasks(List<BaseDownloadTask> list) {
        this.cbr.addTasks(list);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void setCurrentExecutingTask(BaseDownloadTask baseDownloadTask) {
        this.cbr.setCurrentExecutingTask(baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public BaseDownloadTask getCurrentExecutingTask() {
        return this.cbr.getCurrentExecutingTask();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public IDownloadService getDownloadService() {
        return this.cbr.getDownloadService();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public BaseDownloadTask queryTaskFromCacheById(long j) {
        return this.cbr.queryTaskFromCacheById(j);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public Track queryTrackFromCacheById(long j) {
        BaseDownloadTask baseDownloadTaskQueryTaskFromCacheById = this.cbr.queryTaskFromCacheById(j);
        if (baseDownloadTaskQueryTaskFromCacheById != null) {
            return baseDownloadTaskQueryTaskFromCacheById.getTrack();
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void registerDownloadCallback(IDownloadCallback iDownloadCallback) {
        if (iDownloadCallback == null || this.cbo.contains(iDownloadCallback)) {
            return;
        }
        this.cbo.add(iDownloadCallback);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void unRegisterDownloadCallback(IDownloadCallback iDownloadCallback) {
        if (iDownloadCallback != null) {
            this.cbo.remove(iDownloadCallback);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void registerDownloadCallback(IDownloadTaskCallback iDownloadTaskCallback) {
        if (iDownloadTaskCallback == null || this.cbp.contains(iDownloadTaskCallback)) {
            return;
        }
        this.cbp.add(iDownloadTaskCallback);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void unRegisterDownloadCallback(IDownloadTaskCallback iDownloadTaskCallback) {
        if (iDownloadTaskCallback != null) {
            this.cbp.remove(iDownloadTaskCallback);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void unRegisterAllCallback() {
        this.cbo.clear();
        this.cbp.clear();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void registerDataChangeListener(IDownloadService.OnDataChangedListener onDataChangedListener) {
        if (onDataChangedListener == null || this.cbq.contains(onDataChangedListener)) {
            return;
        }
        this.cbq.add(onDataChangedListener);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void unRegisterDataChangeListener(IDownloadService.OnDataChangedListener onDataChangedListener) {
        if (onDataChangedListener != null) {
            this.cbq.remove(onDataChangedListener);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void unRegisterAllDataChangeListener() {
        this.cbq.clear();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public synchronized boolean addTask(Track track) {
        return addTask(track, false);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public boolean addTask(Track track, boolean z) {
        return a(track, z, false);
    }

    private Track u(Track track) {
        for (BaseDownloadTask baseDownloadTask : this.cbr.getTasks()) {
            if (baseDownloadTask.getTrack().getDataId() == track.getDataId()) {
                return baseDownloadTask.getTrack();
            }
        }
        return null;
    }

    public boolean a(Track track, final boolean z, boolean z2) {
        if (!w(track)) {
            com.ximalaya.ting.android.framework.g.g.fz("下载失败，无效的声音！");
            return false;
        }
        if (!VD()) {
            return false;
        }
        if (!z2) {
            track.setTrackQualityLevel(p.getDownloadService().getTrackQualityLevel());
        }
        Track trackU = u(track);
        if (trackU != null) {
            if (z2) {
                trackU.setVideoQualityLevel(track.getVideoQualityLevel());
                trackU.setDownloadVideoQualityLevel(track.getDownloadVideoQualityLevel());
                trackU.setVideoDownloadSize(track.getVideoDownloadSize());
            } else {
                trackU.setTrackQualityLevel(track.getTrackQualityLevel());
            }
            track = trackU;
        }
        long uid = track.isPaid() ? com.ximalaya.ting.android.host.manager.a.c.getUid() : 0L;
        final BaseDownloadTask baseDownloadTaskA = a(track, z2);
        baseDownloadTaskA.setUid(uid);
        this.cbr.addTask(baseDownloadTaskA, true);
        if (com.ximalaya.ting.android.host.util.c.c.la(com.ximalaya.ting.android.host.util.c.c.g(track))) {
            com.ximalaya.ting.android.host.util.c.a.C0258a c0258a = new com.ximalaya.ting.android.host.util.c.a.C0258a();
            c0258a.playType = com.ximalaya.ting.android.host.util.c.c.g(track);
            com.ximalaya.ting.android.host.util.c.a.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.j.h.1
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    if (z) {
                        h.this.cbr.priorityTask(baseDownloadTaskA);
                    } else {
                        h.this.startTask(baseDownloadTaskA);
                    }
                }
            }, (com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a) null, c0258a);
        } else if (z) {
            this.cbr.priorityTask(baseDownloadTaskA);
        } else {
            startTask(baseDownloadTaskA);
        }
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public synchronized void addTasksByTrackList(List<Track> list) {
        if (list == null) {
            return;
        }
        for (Track track : list) {
            track.setTrackQualityLevel(p.getDownloadService().getTrackQualityLevel());
            BaseDownloadTask baseDownloadTaskV = v(track);
            if (track.getDownloadStatus() != 4) {
                if (track.isAutoPaused()) {
                    track.setAutoPaused(false);
                    if (track.getDownloadStatus() != 1) {
                        baseDownloadTaskV.getTrack().setDownloadStatus(0);
                    }
                    this.cbr.addTask(baseDownloadTaskV, true);
                    this.cbr.startTask(track);
                } else {
                    this.cbr.addTask(baseDownloadTaskV, true);
                    track.setDownloadStatus(2);
                }
            }
        }
        dispatchDownloadEvent(5, null);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public synchronized void addTasksByTrackList(List<Track> list, final com.ximalaya.ting.android.opensdk.b.c cVar) {
        if (list != null) {
            if (list.size() != 0) {
                LinkedList linkedList = new LinkedList();
                long uid = 0;
                if (list.get(0) != null && list.get(0).isPaid()) {
                    uid = com.ximalaya.ting.android.host.manager.a.c.getUid();
                }
                for (Track track : list) {
                    if (track != null) {
                        track.setTrackQualityLevel(p.getDownloadService().getTrackQualityLevel());
                    }
                    if (track != null) {
                        BaseDownloadTask baseDownloadTaskV = v(track);
                        baseDownloadTaskV.setUid(uid);
                        linkedList.add(baseDownloadTaskV);
                    }
                }
                this.cbr.addTasks(linkedList);
                if (com.ximalaya.ting.android.host.util.c.c.la(com.ximalaya.ting.android.host.util.c.c.g(list.get(0)))) {
                    com.ximalaya.ting.android.host.util.c.a.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.j.h.3
                        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                        public void Li() {
                            h.this.cbr.resumeAllTask();
                            com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                            if (cVar2 != null) {
                                cVar2.onSuccess(null);
                            }
                        }
                    }, new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.j.h.4
                        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                        public void Li() {
                        }
                    }, false, new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.j.h.5
                        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                        public void Li() {
                        }
                    }, false);
                } else {
                    this.cbr.resumeAllTask();
                    if (cVar != null) {
                        cVar.onSuccess(null);
                    }
                }
            }
        }
    }

    private BaseDownloadTask v(Track track) {
        return a(track, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseDownloadTask a(Track track, boolean z) {
        if (z) {
            return new com.ximalaya.ting.android.downloadservice.f(this.cbr, this.context, track, new g());
        }
        if (track.isPaid() || track.isAntiLeech()) {
            return new com.ximalaya.ting.android.downloadservice.b(this.cbr, this.context, track, new c());
        }
        return new com.ximalaya.ting.android.downloadservice.b(this.cbr, this.context, track, new e());
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void startTask(Track track) {
        this.cbr.startTask(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void restartTask(Track track) {
        this.cbr.restartTask(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void resumeTask(final Track track) {
        com.ximalaya.ting.android.host.util.c.c.a(new com.ximalaya.ting.android.host.util.c.c.a() { // from class: com.ximalaya.ting.android.host.manager.j.h.6
            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VF() {
            }

            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VE() {
                h.this.cbr.resumeTask(track);
            }
        }, false, com.ximalaya.ting.android.host.util.c.c.g(track));
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void pauseTask(Track track) {
        this.cbr.pauseTask(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void resumeAllTask() {
        com.ximalaya.ting.android.host.util.c.c.a(new com.ximalaya.ting.android.host.util.c.c.a() { // from class: com.ximalaya.ting.android.host.manager.j.h.7
            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VF() {
            }

            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VE() {
                h.this.cbr.resumeAllTask();
            }
        }, false, 0);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void resumeAllTask(final boolean z) {
        com.ximalaya.ting.android.host.util.c.c.a(new com.ximalaya.ting.android.host.util.c.c.a() { // from class: com.ximalaya.ting.android.host.manager.j.h.8
            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VF() {
            }

            @Override // com.ximalaya.ting.android.host.util.c.c.a
            public void VE() {
                h.this.cbr.resumeAllTask(z);
            }
        }, false, 0);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void pauseAllTask(boolean z, boolean z2) {
        this.cbr.pauseAllTask(z, z2);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void pauseAllTaskWithUid(boolean z, boolean z2, long j) {
        this.cbr.pauseAllTaskWithUid(z, z2, j);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void deleteTask(Track track) {
        this.cbr.deleteTask(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void deleteDownloadedTasks(Track track) {
        this.cbr.deleteDownloadedTasks(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void deleteDownloadedTasks(List<Track> list) {
        this.cbr.deleteDownloadedTasks(list);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void deleteDownloadingTask(Track track) {
        this.cbr.deleteDownloadingTask(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void deleteAllDownloadingTask(com.ximalaya.ting.android.opensdk.util.g<Integer> gVar) {
        this.cbr.deleteAllDownloadingTask(gVar);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void deleteAllTask() {
        this.cbr.deleteAllTask();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void deleteAllDownloadedTask() {
        this.cbr.deleteAllDownloadedTask();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public boolean isAddToDownload(Track track) {
        return this.cbr.isAddToDownload(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public boolean isDownloaded(Track track) {
        return this.cbr.isDownloaded(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public boolean isDownloadedAndFileExist(Track track) {
        return this.cbr.isDownloadedAndFileExist(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<BaseDownloadTask> getAllDownloadingTask() {
        return this.cbr.getAllDownloadingTask();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<BaseDownloadTask> getUnfinishedTasks() {
        return this.cbr.getUnfinishedTasks();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<BaseDownloadTask> getFinishedTasks() {
        return this.cbr.getFinishedTasks();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<com.ximalaya.ting.android.downloadservice.a> getDownLoadedAlbumList() {
        return this.cbr.getDownLoadedAlbumList();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<Track> getSortedDownloadedTrack() {
        return this.cbr.getSortedDownloadedTrack();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<Track> getDownloadedTrackListInAlbum(long j) {
        return this.cbr.getDownloadedTrackListInAlbum(j);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<Track> getDownloadedTrackListInAlbumSorted(long j) {
        return this.cbr.getDownloadedTrackListInAlbumSorted(j);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<Track> getSortedDownloadedFreeTrack() {
        return this.cbr.getSortedDownloadedFreeTrack();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void removeAllTrackListInAlbum(long j) {
        this.cbr.removeAllTrackListInAlbum(j);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public boolean hasUnFinishDownload() {
        return this.cbr.hasUnFinishDownload();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public String getDownloadSavePath(Track track) {
        return this.cbr.getDownloadSavePath(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public int getDownloadStatus(Track track) {
        return this.cbr.getDownloadStatus(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void updateFavorState(long j, boolean z, boolean z2) {
        this.cbr.updateFavorState(j, z, z2);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void priorityTask(Track track) {
        this.cbr.priorityTask(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void resetDownloadSavePath(Track track) {
        this.cbr.resetDownloadSavePath(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public long getDownloadedFileSize() {
        return this.cbr.getDownloadedFileSize();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void destroy() {
        this.cbn.set(false);
        this.cbr.destroy();
        this.cbo.clear();
        this.cbq.clear();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void dispatchDataChangeEvent(boolean z) {
        Iterator<IDownloadService.OnDataChangedListener> it = this.cbq.iterator();
        while (it.hasNext()) {
            it.next().onReady(z);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void dispatchDownloadEvent(int i, BaseDownloadTask baseDownloadTask) {
        Track track = baseDownloadTask != null ? baseDownloadTask.getTrack() : null;
        Iterator<IDownloadCallback> it = this.cbo.iterator();
        while (it.hasNext()) {
            this.cbu.a(it.next(), track, i);
        }
        Iterator<IDownloadTaskCallback> it2 = this.cbp.iterator();
        while (it2.hasNext()) {
            this.cbu.a(it2.next(), baseDownloadTask, i);
        }
        if (i == 8) {
            checkUnUseImgAtRemoveOneTrack(track, this.cbr.getTasks());
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void showErrorTips(DownLoadTipsMsg downLoadTipsMsg) {
        if (downLoadTipsMsg == null || !downLoadTipsMsg.isShowTips()) {
            return;
        }
        if (downLoadTipsMsg.isErrorMsg()) {
            com.ximalaya.ting.android.framework.g.g.fz(downLoadTipsMsg.getMsg());
        } else {
            com.ximalaya.ting.android.framework.g.g.fA(downLoadTipsMsg.getMsg());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean VD() {
        Activity topActivity = MainApplication.getTopActivity();
        if (!(topActivity instanceof IMainFunctionAction.d)) {
            return false;
        }
        try {
            return com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(topActivity, (IMainFunctionAction.d) topActivity, new HashMap<String, Integer>() { // from class: com.ximalaya.ting.android.host.manager.j.h.9
                {
                    put("android.permission.WRITE_EXTERNAL_STORAGE", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_sdcard));
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void checkUnUseImgAtRemoveList(List<BaseDownloadTask> list, List<BaseDownloadTask> list2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (BaseDownloadTask baseDownloadTask : list) {
            if (baseDownloadTask != null) {
                checkUnUseImgAtRemoveOneTrack(baseDownloadTask.getTrack(), list2);
            }
        }
    }

    private void a(final long j, final boolean z, boolean z2, final boolean z3) {
        this.cbs = true;
        com.ximalaya.ting.android.downloadservice.a.c.a(new com.ximalaya.ting.android.opensdk.util.g<List<Track>>() { // from class: com.ximalaya.ting.android.host.manager.j.h.10
            @Override // com.ximalaya.ting.android.opensdk.util.g
            /* JADX INFO: renamed from: ad, reason: merged with bridge method [inline-methods] */
            public void onResult(List<Track> list) {
                if (list == null || list.size() == 0) {
                    h.this.cbs = false;
                    return;
                }
                for (Track track : list) {
                    if (track.getDownloadStatus() != -2) {
                        BaseDownloadTask baseDownloadTaskA = h.this.a(track, false);
                        baseDownloadTaskA.setUid(j);
                        if (track.getDownloadStatus() == 4) {
                            h.this.cbr.addDownloadedTask(baseDownloadTaskA);
                        } else if (!z || !track.isAutoPaused()) {
                            h.this.cbr.addTask(baseDownloadTaskA, false);
                            track.setDownloadStatus(2);
                        } else {
                            baseDownloadTaskA.setRunning(true);
                            if (track.getDownloadStatus() != 1) {
                                baseDownloadTaskA.getTrack().setDownloadStatus(0);
                            }
                            track.setAutoPaused(false);
                            h.this.cbr.addTask(baseDownloadTaskA, false);
                            h.this.startTask(track);
                        }
                    }
                    if (track.getVideoDownloadStatus() != -2) {
                        track.setVideo(true);
                        BaseDownloadTask baseDownloadTaskA2 = h.this.a(track, true);
                        baseDownloadTaskA2.setUid(j);
                        if (track.getVideoDownloadStatus() == 4) {
                            h.this.cbr.addDownloadedTask(baseDownloadTaskA2);
                        } else if (!z || !track.isAutoPaused()) {
                            h.this.cbr.addTask(baseDownloadTaskA2, false);
                            track.setVideoDownloadStatus(2);
                        } else {
                            baseDownloadTaskA2.setRunning(true);
                            if (track.getVideoDownloadStatus() != 1) {
                                baseDownloadTaskA2.getTrack().setVideoDownloadStatus(0);
                            }
                            track.setAutoPaused(false);
                            h.this.cbr.addTask(baseDownloadTaskA2, false);
                            h.this.startTask(track);
                        }
                    }
                }
                h.this.cbs = false;
                h.this.dispatchDownloadEvent(5, null);
                if (z3) {
                    Iterator it = h.this.cbq.iterator();
                    while (it.hasNext()) {
                        ((IDownloadService.OnDataChangedListener) it.next()).onReady(true);
                    }
                }
            }
        }, j, z2);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void checkUnUseImgAtRemoveOneTrack(Track track, List<BaseDownloadTask> list) {
        Track track2;
        if (track != null) {
            boolean z = true;
            boolean z2 = true;
            boolean z3 = true;
            for (BaseDownloadTask baseDownloadTask : list) {
                if (baseDownloadTask != null && (track2 = baseDownloadTask.getTrack()) != null) {
                    if (z && !TextUtils.isEmpty(track.getCoverUrlSmall()) && track.getCoverUrlSmall().equals(track2.getCoverUrlSmall())) {
                        z = false;
                    }
                    if (z2 && !TextUtils.isEmpty(track.getCoverUrlLarge()) && track.getCoverUrlLarge().equals(track2.getCoverUrlLarge())) {
                        z2 = false;
                    }
                    if (z3 && track.getAlbum() != null && !TextUtils.isEmpty(track.getAlbum().getCoverUrlSmall()) && track2.getAlbum() != null && track.getAlbum().getCoverUrlSmall().equals(track2.getAlbum().getCoverUrlSmall())) {
                        z3 = false;
                    }
                }
            }
            com.ximalaya.ting.android.framework.c.h hVarBZ = com.ximalaya.ting.android.framework.c.h.bZ(BaseApplication.getMyApplicationContext());
            if (z) {
                hVarBZ.ff(track.getCoverUrlSmall());
            }
            if (z2) {
                hVarBZ.ff(track.getCoverUrlLarge());
            }
            if (!z3 || track.getAlbum() == null) {
                return;
            }
            hVarBZ.ff(track.getAlbum().getCoverUrlSmall());
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void checkUnUseImgAtRemoveAlbumOrRemoveAll(List<BaseDownloadTask> list) {
        Track track;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.ximalaya.ting.android.framework.c.h hVarBZ = com.ximalaya.ting.android.framework.c.h.bZ(BaseApplication.getMyApplicationContext());
        for (BaseDownloadTask baseDownloadTask : list) {
            if (baseDownloadTask != null && (track = baseDownloadTask.getTrack()) != null) {
                hVarBZ.ff(track.getCoverUrlSmall());
                hVarBZ.ff(track.getCoverUrlLarge());
                if (track.getAlbum() != null) {
                    hVarBZ.ff(track.getAlbum().getCoverUrlSmall());
                }
            }
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public int getTrackQualityLevel() {
        return this.cbv;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void setTrackQualityLevel(int i) {
        this.cbv = i;
        m.fr(this.context).m("track_quality_level", this.cbv);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public boolean isTrackQualitySettingActive() {
        return this.cbw;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public void activeTrackQualitySetting() {
        if (this.cbw) {
            return;
        }
        this.cbw = true;
        m.fr(this.context).j("is_track_quality_setting_active", this.cbw);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public boolean addVideoTask(Track track) {
        return a(track, false, true);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void deleteDownloadTask(BaseDownloadTask baseDownloadTask) {
        this.cbr.deleteDownloadTask(baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void pauseTask(BaseDownloadTask baseDownloadTask) {
        this.cbr.pauseTask(baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void resumeTask(final BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask != null && com.ximalaya.ting.android.host.util.c.c.la(com.ximalaya.ting.android.host.util.c.c.g(baseDownloadTask.getTrack()))) {
            com.ximalaya.ting.android.host.util.c.a.C0258a c0258a = new com.ximalaya.ting.android.host.util.c.a.C0258a();
            c0258a.playType = com.ximalaya.ting.android.host.util.c.c.g(baseDownloadTask.getTrack());
            com.ximalaya.ting.android.host.util.c.a.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.j.h.2
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    h.this.cbr.resumeTask(baseDownloadTask);
                }
            }, (com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a) null, c0258a);
            return;
        }
        this.cbr.resumeTask(baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void priorityTask(BaseDownloadTask baseDownloadTask) {
        this.cbr.priorityTask(baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void startTask(BaseDownloadTask baseDownloadTask) {
        this.cbr.startTask(baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public List<BaseDownloadTask> getFinishedTasksByFileType(int i) {
        return this.cbr.getFinishedTasksByFileType(i);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public boolean isVideoDownloaded(Track track) {
        if (track == null) {
            return false;
        }
        Iterator<BaseDownloadTask> it = this.cbr.getFinishedTasksByFileType(2).iterator();
        while (it.hasNext()) {
            if (it.next().getTrack().getDataId() == track.getDataId()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public boolean isVideoDownloading(Track track) {
        if (track == null) {
            return false;
        }
        for (BaseDownloadTask baseDownloadTask : this.cbr.getTasks()) {
            if (baseDownloadTask.getDownloadFileType() == 2 && baseDownloadTask.getTrack().getDataId() == track.getDataId()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public BaseDownloadTask queryVideoTask(Track track) {
        if (track == null) {
            return null;
        }
        return queryVideoTaskByTrackId(track.getDataId());
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public BaseDownloadTask queryVideoTaskByTrackId(long j) {
        for (BaseDownloadTask baseDownloadTask : this.cbr.getTasks()) {
            if (baseDownloadTask.getDownloadFileType() == 2 && baseDownloadTask.getTrack().getDataId() == j) {
                return baseDownloadTask;
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public List<Track> getAllDownloadedTracksInAlbum(long j) {
        ArrayList arrayList = new ArrayList();
        for (BaseDownloadTask baseDownloadTask : getFinishedTasks()) {
            if (baseDownloadTask != null && baseDownloadTask.getTrack() != null && baseDownloadTask.getTrack().getAlbum() != null && baseDownloadTask.getTrack().getAlbum().getAlbumId() == j && !arrayList.contains(baseDownloadTask.getTrack())) {
                arrayList.add(baseDownloadTask.getTrack());
            }
        }
        return arrayList;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadService
    public String getNoContentTargetPageUrl() {
        return com.ximalaya.ting.android.configurecenter.d.Hu().getString("toc", "download_video", null);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public List<BaseDownloadTask> getTasks() {
        return this.cbr.getTasks();
    }
}
