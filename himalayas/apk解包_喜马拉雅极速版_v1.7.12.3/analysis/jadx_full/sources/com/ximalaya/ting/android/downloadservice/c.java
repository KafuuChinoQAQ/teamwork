package com.ximalaya.ting.android.downloadservice;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.text.TextUtils;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.DownLoadTipsMsg;
import com.ximalaya.ting.android.downloadservice.base.IDownloadService;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.Announcer;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes2.dex */
public class c implements IDownloadTaskManager {
    private BaseDownloadTask bpF;
    private BlockingQueue<Runnable> bpG = new LinkedBlockingDeque();
    private CopyOnWriteArrayList<BaseDownloadTask> bpH = new CopyOnWriteArrayList<>();
    private g bpI = new g(this.bpG);
    private IDownloadService bpJ;

    public c(IDownloadService iDownloadService) {
        this.bpJ = iDownloadService;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public IDownloadService getDownloadService() {
        return this.bpJ;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    /* JADX INFO: renamed from: HO, reason: merged with bridge method [inline-methods] */
    public CopyOnWriteArrayList<BaseDownloadTask> getTasks() {
        return this.bpH;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public synchronized void setCurrentExecutingTask(BaseDownloadTask baseDownloadTask) {
        if (this.bpF == null || this.bpF.getDownloadStatus() != 1) {
            this.bpF = baseDownloadTask;
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public BaseDownloadTask getCurrentExecutingTask() {
        return this.bpF;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized boolean isAddToDownload(Track track) {
        return a(track) != null;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public synchronized void addTask(final BaseDownloadTask baseDownloadTask, boolean z) {
        if (baseDownloadTask != null) {
            if (baseDownloadTask.getTrack() != null) {
                if (this.bpH.contains(baseDownloadTask)) {
                    return;
                }
                baseDownloadTask.setDownloadStatus(-1);
                baseDownloadTask.getTrack().setUid(baseDownloadTask.getUid());
                baseDownloadTask.getTrack().setDownloadCreated(System.currentTimeMillis());
                baseDownloadTask.setDownloadStatus(2);
                if (!z) {
                    a(baseDownloadTask);
                    return;
                }
                this.bpJ.notifyContentObserver();
                a(baseDownloadTask);
                this.bpJ.dispatchDownloadEvent(3, baseDownloadTask);
                com.ximalaya.ting.android.downloadservice.a.c.a(baseDownloadTask.getTrack(), new com.ximalaya.ting.android.opensdk.util.g<Boolean>() { // from class: com.ximalaya.ting.android.downloadservice.c.1
                    @Override // com.ximalaya.ting.android.opensdk.util.g
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public void onResult(Boolean bool) {
                        if (bool.booleanValue()) {
                            return;
                        }
                        com.ximalaya.ting.android.xmutil.d.e("DownloadTaskManager", "添加系在任务到数据库出错");
                        c.this.bpJ.showErrorTips(new DownLoadTipsMsg(16, "保存数据错误！", true, true));
                        c.this.bpJ.dispatchDownloadEvent(7, baseDownloadTask);
                    }
                });
            }
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void addDownloadedTask(BaseDownloadTask baseDownloadTask) {
        a(baseDownloadTask);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public synchronized void addTasks(List<BaseDownloadTask> list) {
        LinkedList linkedList = new LinkedList();
        for (BaseDownloadTask baseDownloadTask : list) {
            if (!this.bpH.contains(baseDownloadTask)) {
                baseDownloadTask.setDownloadStatus(-1);
                baseDownloadTask.getTrack().setUid(baseDownloadTask.getUid());
                baseDownloadTask.getTrack().setDownloadCreated(System.currentTimeMillis());
                baseDownloadTask.setDownloadStatus(2);
                linkedList.add(baseDownloadTask.getTrack());
                this.bpJ.notifyContentObserver();
                a(baseDownloadTask);
                this.bpJ.dispatchDownloadEvent(3, baseDownloadTask);
            }
        }
        com.ximalaya.ting.android.downloadservice.a.c.a(linkedList, new com.ximalaya.ting.android.opensdk.util.g<Boolean>() { // from class: com.ximalaya.ting.android.downloadservice.c.8
            @Override // com.ximalaya.ting.android.opensdk.util.g
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onResult(Boolean bool) {
                if (bool.booleanValue()) {
                    return;
                }
                com.ximalaya.ting.android.xmutil.d.e("DownloadTaskManager", "批量添加下载任务到数据库失败出现错误");
            }
        });
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void startTask(Track track) {
        BaseDownloadTask baseDownloadTaskA = a(track);
        if (baseDownloadTaskA == null) {
            return;
        }
        startTask(baseDownloadTaskA);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void restartTask(Track track) {
        this.bpJ.startTask(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void priorityTask(Track track) {
        com.ximalaya.ting.android.xmutil.d.d("DownloadTaskManager", "priorityTask  " + track.getTrackTitle() + " status " + track.getDownloadStatus());
        priorityTask(a(track));
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void resumeTask(Track track) {
        com.ximalaya.ting.android.xmutil.d.d("DownloadTaskManager", "resumeTask  " + track.getTrackTitle() + " status " + track.getDownloadStatus());
        this.bpJ.startTask(track);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void pauseTask(Track track) {
        BaseDownloadTask baseDownloadTaskA = a(track);
        if (baseDownloadTaskA == null) {
            return;
        }
        pauseTask(baseDownloadTaskA);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void resumeAllTask() {
        resumeAllTask(false);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    @SuppressLint({"StaticFieldLeak"})
    public synchronized void resumeAllTask(final boolean z) {
        if (com.ximalaya.ting.android.xmutil.f.fM(this.bpJ.getContext()) == com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_INVALID) {
            this.bpJ.showErrorTips(new DownLoadTipsMsg(16, "没有网络", true, true));
        } else {
            new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.downloadservice.c.9
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void doInBackground(Void... voidArr) {
                    LinkedList linkedList = new LinkedList();
                    for (BaseDownloadTask baseDownloadTask : c.this.bpH) {
                        if (baseDownloadTask != null && (baseDownloadTask.getDownloadStatus() == 2 || baseDownloadTask.getDownloadStatus() == 3)) {
                            boolean z2 = z;
                            if (!z2 || (z2 && baseDownloadTask.getTrack().isAutoPaused())) {
                                baseDownloadTask.setRunning(true);
                                baseDownloadTask.getTrack().setAutoPaused(false);
                                baseDownloadTask.setDownloadStatus(0);
                                linkedList.add(baseDownloadTask);
                            }
                        }
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("isautopaused", (Boolean) false);
                    contentValues.put("downloadstatus", (Integer) 0);
                    com.ximalaya.ting.android.downloadservice.a.c.a(contentValues, "downloadstatus = ? or downloadstatus = ?", new String[]{String.valueOf(2), String.valueOf(3)});
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        c.this.bpI.h((BaseDownloadTask) it.next());
                    }
                    c.this.bpJ.dispatchDownloadEvent(5, null);
                    return null;
                }
            }.o(new Void[0]);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    @SuppressLint({"StaticFieldLeak"})
    public synchronized void pauseAllTask(final boolean z, final boolean z2) {
        com.ximalaya.ting.android.xmutil.d.i("DownloadTaskManager", "MyAsyncTask pause pauseAllTask");
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.downloadservice.c.10
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                c.this.bpG.clear();
                for (BaseDownloadTask baseDownloadTask : c.this.bpH) {
                    if (baseDownloadTask != null && baseDownloadTask.getTrack() != null && (baseDownloadTask.getDownloadStatus() == 0 || baseDownloadTask.getDownloadStatus() == 1)) {
                        baseDownloadTask.setRunning(false);
                        baseDownloadTask.setDownloadStatus(2);
                        baseDownloadTask.getTrack().setAutoPaused(z2);
                    }
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("isautopaused", Boolean.valueOf(z2));
                contentValues.put("downloadstatus", (Integer) 2);
                com.ximalaya.ting.android.downloadservice.a.c.a(contentValues, "downloadstatus = ? or downloadstatus = ?", new String[]{String.valueOf(0), String.valueOf(1)});
                if (z) {
                    c.this.bpJ.dispatchDownloadEvent(5, null);
                }
                return null;
            }
        }.o(new Void[0]);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    @SuppressLint({"StaticFieldLeak"})
    public void pauseAllTaskWithUid(final boolean z, final boolean z2, final long j) {
        com.ximalaya.ting.android.xmutil.d.i("DownloadTaskManager", "MyAsyncTask pause pauseAllTaskWithUid");
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.downloadservice.c.11
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                Iterator it = c.this.bpG.iterator();
                while (it.hasNext()) {
                    Runnable runnable = (Runnable) it.next();
                    if (runnable instanceof BaseDownloadTask) {
                        BaseDownloadTask baseDownloadTask = (BaseDownloadTask) runnable;
                        if (baseDownloadTask.getTrack() != null && baseDownloadTask.getTrack().getUid() == j) {
                            it.remove();
                        }
                    }
                }
                for (BaseDownloadTask baseDownloadTask2 : c.this.bpH) {
                    if (baseDownloadTask2 != null && baseDownloadTask2.getTrack() != null) {
                        Track track = baseDownloadTask2.getTrack();
                        if (track.getUid() == j) {
                            if (baseDownloadTask2.getDownloadStatus() == 0 || baseDownloadTask2.getDownloadStatus() == 1) {
                                baseDownloadTask2.setRunning(false);
                                baseDownloadTask2.setDownloadStatus(2);
                                track.setAutoPaused(z2);
                            }
                            c.this.bpH.remove(baseDownloadTask2);
                        }
                    }
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("isautopaused", Boolean.valueOf(z2));
                contentValues.put("downloadstatus", (Integer) 2);
                com.ximalaya.ting.android.downloadservice.a.c.a(contentValues, "(downloadstatus = ? or downloadstatus = ?) and uid = ?", new String[]{String.valueOf(0), String.valueOf(1), String.valueOf(j)});
                if (z) {
                    c.this.bpJ.dispatchDownloadEvent(5, null);
                }
                return null;
            }
        }.o(new Void[0]);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void deleteTask(Track track) {
        BaseDownloadTask baseDownloadTaskA = a(track);
        if (baseDownloadTaskA == null) {
            return;
        }
        baseDownloadTaskA.setRunning(false);
        if (com.ximalaya.ting.android.downloadservice.a.c.h(track) > 0) {
            this.bpG.remove(baseDownloadTaskA);
            this.bpH.remove(baseDownloadTaskA);
            d.f(track);
            this.bpJ.notifyContentObserver();
            this.bpJ.dispatchDownloadEvent(5, baseDownloadTaskA);
            this.bpJ.dispatchDownloadEvent(6, baseDownloadTaskA);
            this.bpJ.dispatchDownloadEvent(8, baseDownloadTaskA);
        } else {
            this.bpJ.showErrorTips(new DownLoadTipsMsg(16, "删除下载失败！", true, true));
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void deleteDownloadingTask(Track track) {
        BaseDownloadTask baseDownloadTaskA = a(track);
        if (baseDownloadTaskA == null) {
            return;
        }
        baseDownloadTaskA.setRunning(false);
        if (com.ximalaya.ting.android.downloadservice.a.c.h(track) > 0) {
            this.bpG.remove(baseDownloadTaskA);
            this.bpH.remove(baseDownloadTaskA);
            d.f(track);
            this.bpJ.notifyContentObserver();
            this.bpJ.dispatchDownloadEvent(5, baseDownloadTaskA);
            this.bpJ.dispatchDownloadEvent(6, baseDownloadTaskA);
            this.bpJ.dispatchDownloadEvent(8, baseDownloadTaskA);
            this.bpJ.checkUnUseImgAtRemoveOneTrack(baseDownloadTaskA.getTrack(), this.bpH);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    @SuppressLint({"StaticFieldLeak"})
    public synchronized void deleteAllDownloadingTask(final com.ximalaya.ting.android.opensdk.util.g<Integer> gVar) {
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.downloadservice.c.12
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                com.ximalaya.ting.android.opensdk.util.g gVar2;
                List<BaseDownloadTask> allDownloadingTask = c.this.getAllDownloadingTask();
                List<BaseDownloadTask> unfinishedTasks = c.this.getUnfinishedTasks();
                if (unfinishedTasks.size() > 0) {
                    Iterator<BaseDownloadTask> it = unfinishedTasks.iterator();
                    while (it.hasNext()) {
                        it.next().setRunning(false);
                    }
                } else {
                    com.ximalaya.ting.android.opensdk.util.g gVar3 = gVar;
                    if (gVar3 != null) {
                        gVar3.onResult(-1);
                    }
                }
                int iD = com.ximalaya.ting.android.downloadservice.a.c.d("downloadstatus <> ?", new String[]{String.valueOf(4)});
                if (iD > 0) {
                    c.this.bpG.removeAll(unfinishedTasks);
                    c.this.bpH.removeAll(unfinishedTasks);
                    c.this.bpJ.dispatchDownloadEvent(8, null);
                    com.ximalaya.ting.android.opensdk.util.g gVar4 = gVar;
                    if (gVar4 != null) {
                        gVar4.onResult(1);
                    }
                    Iterator<BaseDownloadTask> it2 = unfinishedTasks.iterator();
                    while (it2.hasNext()) {
                        d.f(it2.next().getTrack());
                    }
                    c.this.bpJ.checkUnUseImgAtRemoveList(allDownloadingTask, c.this.bpH);
                } else if (iD == -1 && (gVar2 = gVar) != null) {
                    gVar2.onResult(-1);
                }
                return null;
            }
        }.o(new Void[0]);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void deleteDownloadedTasks(Track track) {
        BaseDownloadTask baseDownloadTaskA = a(track);
        if (baseDownloadTaskA == null) {
            return;
        }
        this.bpH.remove(baseDownloadTaskA);
        if (com.ximalaya.ting.android.downloadservice.a.c.h(track) > 0) {
            d.f(track);
            this.bpJ.notifyContentObserver();
            this.bpJ.dispatchDownloadEvent(5, baseDownloadTaskA);
            this.bpJ.dispatchDownloadEvent(8, baseDownloadTaskA);
            this.bpJ.checkUnUseImgAtRemoveOneTrack(baseDownloadTaskA.getTrack(), this.bpH);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    @SuppressLint({"StaticFieldLeak"})
    public synchronized void deleteDownloadedTasks(final List<Track> list) {
        if (list != null) {
            if (list.size() != 0) {
                new j<Void, Void, List<BaseDownloadTask>>() { // from class: com.ximalaya.ting.android.downloadservice.c.13
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                    public List<BaseDownloadTask> doInBackground(Void... voidArr) {
                        ArrayList arrayList = new ArrayList();
                        for (Track track : list) {
                            BaseDownloadTask baseDownloadTaskA = c.this.a(track);
                            if (baseDownloadTaskA != null) {
                                arrayList.add(baseDownloadTaskA);
                                c.this.bpH.remove(baseDownloadTaskA);
                                d.f(track);
                                com.ximalaya.ting.android.downloadservice.a.c.h(track);
                            }
                        }
                        return arrayList;
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                    public void onPostExecute(List<BaseDownloadTask> list2) {
                        c.this.bpJ.dispatchDownloadEvent(5, null);
                        c.this.bpJ.dispatchDownloadEvent(8, null);
                        c.this.bpJ.checkUnUseImgAtRemoveList(list2, c.this.bpH);
                    }
                }.o(new Void[0]);
            }
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    @SuppressLint({"StaticFieldLeak"})
    public synchronized void deleteAllTask() {
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.downloadservice.c.14
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                List<BaseDownloadTask> unfinishedTasks = c.this.getUnfinishedTasks();
                if (unfinishedTasks == null || unfinishedTasks.size() == 0) {
                    return null;
                }
                Iterator<BaseDownloadTask> it = unfinishedTasks.iterator();
                while (it.hasNext()) {
                    it.next().setRunning(false);
                }
                if (com.ximalaya.ting.android.downloadservice.a.c.d("downloadstatus <> ?", new String[]{String.valueOf(4)}) > 0) {
                    c.this.bpG.removeAll(unfinishedTasks);
                    c.this.bpH.removeAll(unfinishedTasks);
                    c.this.bpJ.dispatchDownloadEvent(8, null);
                    Iterator<BaseDownloadTask> it2 = unfinishedTasks.iterator();
                    while (it2.hasNext()) {
                        d.f(it2.next().getTrack());
                    }
                    c.this.bpJ.checkUnUseImgAtRemoveList(c.this.getAllDownloadingTask(), c.this.bpH);
                }
                return null;
            }
        }.o(new Void[0]);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    @SuppressLint({"StaticFieldLeak"})
    public synchronized void deleteAllDownloadedTask() {
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.downloadservice.c.15
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                List<BaseDownloadTask> finishedTasks = c.this.getFinishedTasks();
                if (finishedTasks != null && finishedTasks.size() != 0 && com.ximalaya.ting.android.downloadservice.a.c.d("downloadstatus = ?", new String[]{String.valueOf(4)}) > 0) {
                    c.this.bpH.removeAll(finishedTasks);
                    c.this.bpJ.dispatchDownloadEvent(8, null);
                    c.this.b(-1L, true);
                    Iterator<BaseDownloadTask> it = finishedTasks.iterator();
                    while (it.hasNext()) {
                        d.f(it.next().getTrack());
                    }
                    c.this.bpJ.checkUnUseImgAtRemoveAlbumOrRemoveAll(finishedTasks);
                }
                return null;
            }
        }.o(new Void[0]);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public boolean isDownloaded(Track track) {
        BaseDownloadTask baseDownloadTaskA;
        if (track != null && (baseDownloadTaskA = a(track)) != null) {
            String downloadedSaveFilePath = baseDownloadTaskA.getTrack().getDownloadedSaveFilePath();
            if (!TextUtils.isEmpty(downloadedSaveFilePath) && new File(downloadedSaveFilePath).exists()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public boolean isDownloadedAndFileExist(Track track) {
        if (track == null) {
            return false;
        }
        String downloadedSaveFilePath = track.getDownloadedSaveFilePath();
        if (TextUtils.isEmpty(downloadedSaveFilePath)) {
            downloadedSaveFilePath = getDownloadSavePath(track);
        }
        if (TextUtils.isEmpty(downloadedSaveFilePath) || getDownloadStatus(track) != 4) {
            return false;
        }
        try {
            if (new File(downloadedSaveFilePath).exists()) {
                track.setDownloadedSaveFilePath(downloadedSaveFilePath);
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized void resetDownloadSavePath(Track track) {
        if (track == null) {
            return;
        }
        BaseDownloadTask baseDownloadTaskA = a(track);
        if (baseDownloadTaskA != null && baseDownloadTaskA.getTrack() != null) {
            baseDownloadTaskA.getTrack().setDownloadedSaveFilePath("");
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized long getDownloadedFileSize() {
        long downloadedSize;
        downloadedSize = 0;
        for (BaseDownloadTask baseDownloadTask : this.bpH) {
            if (baseDownloadTask != null) {
                downloadedSize += baseDownloadTask.getDownloadedSize();
            }
        }
        return downloadedSize;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized List<BaseDownloadTask> getAllDownloadingTask() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (BaseDownloadTask baseDownloadTask : this.bpH) {
            if (baseDownloadTask.getDownloadStatus() == 1) {
                arrayList.add(baseDownloadTask);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized List<BaseDownloadTask> getUnfinishedTasks() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (BaseDownloadTask baseDownloadTask : this.bpH) {
            switch (baseDownloadTask.getDownloadStatus()) {
                case -1:
                case 0:
                case 1:
                case 2:
                case 3:
                    arrayList.add(baseDownloadTask);
                    continue;
                default:
                    continue;
            }
            throw th;
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized List<BaseDownloadTask> getFinishedTasks() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (BaseDownloadTask baseDownloadTask : this.bpH) {
            if (baseDownloadTask.getDownloadStatus() == 4) {
                arrayList.add(baseDownloadTask);
            }
        }
        return arrayList;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<a> getDownLoadedAlbumList() {
        ArrayList arrayList = new ArrayList();
        List<BaseDownloadTask> finishedTasks = getFinishedTasks();
        try {
            Collections.sort(finishedTasks, new Comparator<BaseDownloadTask>() { // from class: com.ximalaya.ting.android.downloadservice.c.2
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(BaseDownloadTask baseDownloadTask, BaseDownloadTask baseDownloadTask2) {
                    if (baseDownloadTask.getTrack().getDownloadCreated() > baseDownloadTask2.getTrack().getDownloadCreated()) {
                        return -1;
                    }
                    return baseDownloadTask.getTrack().getDownloadCreated() < baseDownloadTask2.getTrack().getDownloadCreated() ? 1 : 0;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (BaseDownloadTask baseDownloadTask : finishedTasks) {
            if (baseDownloadTask != null && baseDownloadTask.getTrack() != null && baseDownloadTask.getTrack().getAlbum() != null) {
                int iB = d.b(arrayList, baseDownloadTask.getTrack().getAlbum().getAlbumId());
                if (iB == -1) {
                    a aVar = new a();
                    aVar.setAlbum(baseDownloadTask.getTrack().getAlbum());
                    aVar.jj(1);
                    aVar.setPaid(baseDownloadTask.getTrack().isPaid());
                    if (baseDownloadTask.getTrack().getAnnouncer() != null) {
                        aVar.eC(baseDownloadTask.getTrack().getAnnouncer().getNickname());
                    }
                    arrayList.add(aVar);
                } else {
                    ((a) arrayList.get(iB)).jj(((a) arrayList.get(iB)).HL() + 1);
                    ((a) arrayList.get(iB)).setSerializeStatus(baseDownloadTask.getTrack().getAlbum().getSerializeStatus());
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized List<Track> getSortedDownloadedFreeTrack() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (BaseDownloadTask baseDownloadTask : getFinishedTasks()) {
            if (baseDownloadTask != null && baseDownloadTask.getTrack() != null && baseDownloadTask.getTrack().getAlbum() != null && !baseDownloadTask.getTrack().isPaid()) {
                arrayList.add(baseDownloadTask.getTrack());
            }
        }
        try {
            Collections.sort(arrayList, new Comparator<Track>() { // from class: com.ximalaya.ting.android.downloadservice.c.3
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(Track track, Track track2) {
                    if (track.getOrderPositon() >= 0 && track2.getOrderPositon() >= 0 && track.getOrderPositon() != track2.getOrderPositon()) {
                        return track.getOrderPositon() - track2.getOrderPositon();
                    }
                    if (track.getDownloadCreated() == track2.getDownloadCreated()) {
                        return 0;
                    }
                    return track.getDownloadCreated() > track2.getDownloadCreated() ? -1 : 1;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized List<Track> getSortedDownloadedTrack() {
        ArrayList arrayList;
        System.setProperty("java.util.Arrays.useLegacyMergeSort", "true");
        arrayList = new ArrayList();
        for (BaseDownloadTask baseDownloadTask : getFinishedTasksByFileType(1)) {
            if (baseDownloadTask != null && baseDownloadTask.getTrack() != null && baseDownloadTask.getTrack().getAlbum() != null) {
                arrayList.add(baseDownloadTask.getTrack());
            }
        }
        try {
            Collections.sort(arrayList, new Comparator<Track>() { // from class: com.ximalaya.ting.android.downloadservice.c.4
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(Track track, Track track2) {
                    if (track.getOrderPositon() >= 0 && track2.getOrderPositon() >= 0 && track.getOrderPositon() != track2.getOrderPositon()) {
                        return track.getOrderPositon() - track2.getOrderPositon();
                    }
                    if (track.getDownloadCreated() == track2.getDownloadCreated()) {
                        return 0;
                    }
                    return track.getDownloadCreated() > track2.getDownloadCreated() ? -1 : 1;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<Track> getDownloadedTrackListInAlbum(long j) {
        ArrayList arrayList = new ArrayList();
        for (BaseDownloadTask baseDownloadTask : getFinishedTasksByFileType(1)) {
            if (baseDownloadTask != null && baseDownloadTask.getTrack() != null && baseDownloadTask.getTrack().getAlbum() != null && baseDownloadTask.getTrack().getAlbum().getAlbumId() == j) {
                arrayList.add(baseDownloadTask.getTrack());
            }
        }
        return arrayList;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public List<Track> getDownloadedTrackListInAlbumSorted(long j) {
        boolean z;
        List<Track> downloadedTrackListInAlbum = getDownloadedTrackListInAlbum(j);
        Iterator<Track> it = downloadedTrackListInAlbum.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (it.next().getOrderPositionInAlbum() > 0) {
                z = true;
                break;
            }
        }
        try {
            if (z) {
                Collections.sort(downloadedTrackListInAlbum, new Comparator<Track>() { // from class: com.ximalaya.ting.android.downloadservice.c.5
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(Track track, Track track2) {
                        if (track.getOrderPositionInAlbum() <= 0 && track2.getOrderPositionInAlbum() <= 0) {
                            return track.getDownloadCreated() > track2.getDownloadCreated() ? 1 : -1;
                        }
                        if (track.getOrderPositionInAlbum() > 0 && track2.getOrderPositionInAlbum() > 0) {
                            return track.getOrderPositionInAlbum() - track2.getOrderPositionInAlbum();
                        }
                        return track2.getOrderPositionInAlbum() - track.getOrderPositionInAlbum();
                    }
                });
            } else {
                Collections.sort(downloadedTrackListInAlbum, new Comparator<Track>() { // from class: com.ximalaya.ting.android.downloadservice.c.6
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(Track track, Track track2) {
                        return track.getOrderNum() - track2.getOrderNum();
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return downloadedTrackListInAlbum;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    @SuppressLint({"StaticFieldLeak"})
    public synchronized void removeAllTrackListInAlbum(final long j) {
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.downloadservice.c.7
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                List<BaseDownloadTask> listAn = c.this.an(j);
                if (listAn == null || listAn.size() == 0) {
                    return null;
                }
                int iD = com.ximalaya.ting.android.downloadservice.a.c.d(j, 4);
                if (iD > 0) {
                    c.this.bpH.removeAll(listAn);
                    c.this.bpJ.dispatchDownloadEvent(8, null);
                    c.this.b(j, false);
                    for (int i = 0; i < listAn.size(); i++) {
                        BaseDownloadTask baseDownloadTask = listAn.get(i);
                        if (baseDownloadTask != null) {
                            d.f(baseDownloadTask.getTrack());
                        }
                    }
                    c.this.bpJ.checkUnUseImgAtRemoveAlbumOrRemoveAll(listAn);
                } else if (iD == -1) {
                    c.this.bpJ.showErrorTips(new DownLoadTipsMsg(16, "删除失败", true, true));
                }
                return null;
            }
        }.o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseDownloadTask> an(long j) {
        LinkedList linkedList = new LinkedList();
        for (BaseDownloadTask baseDownloadTask : getFinishedTasks()) {
            Track track = baseDownloadTask.getTrack();
            if (track != null) {
                Announcer announcer = track.getAnnouncer();
                SubordinatedAlbum album = track.getAlbum();
                if (announcer != null && album != null && album.getAlbumId() == j) {
                    linkedList.add(baseDownloadTask);
                }
            }
        }
        return linkedList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public synchronized boolean hasUnFinishDownload() {
        Iterator<BaseDownloadTask> it = this.bpH.iterator();
        while (it.hasNext()) {
            int downloadStatus = it.next().getDownloadStatus();
            if (downloadStatus == 1 || downloadStatus == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public String getDownloadSavePath(Track track) {
        if (track == null) {
            return null;
        }
        for (BaseDownloadTask baseDownloadTask : getFinishedTasks()) {
            if (baseDownloadTask.getTrack().getDataId() == track.getDataId() && !TextUtils.isEmpty(baseDownloadTask.getTrack().getDownloadedSaveFilePath()) && new File(baseDownloadTask.getTrack().getDownloadedSaveFilePath()).exists()) {
                return baseDownloadTask.getTrack().getDownloadedSaveFilePath();
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public int getDownloadStatus(Track track) {
        BaseDownloadTask baseDownloadTaskA = a(track);
        if (baseDownloadTaskA == null || baseDownloadTaskA.getTrack() == null) {
            return -1;
        }
        return baseDownloadTaskA.getTrack().getDownloadStatus();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void updateFavorState(long j, boolean z, boolean z2) {
        for (BaseDownloadTask baseDownloadTask : getFinishedTasks()) {
            if (baseDownloadTask != null && baseDownloadTask.getTrack() != null && baseDownloadTask.getTrack().getAlbum() != null && baseDownloadTask.getTrack().getDataId() == j) {
                if (z2) {
                    this.bpJ.dispatchDownloadEvent(5, baseDownloadTask);
                }
                com.ximalaya.ting.android.downloadservice.a.c.i(baseDownloadTask.getTrack());
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseDownloadTask a(Track track) {
        if (track == null) {
            return null;
        }
        return queryTaskFromCacheById(track.getDataId());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public synchronized BaseDownloadTask queryTaskFromCacheById(long j) {
        for (BaseDownloadTask baseDownloadTask : this.bpH) {
            if (baseDownloadTask.getDownloadFileType() == 1 && baseDownloadTask.getTrack().getDataId() == j) {
                return baseDownloadTask;
            }
        }
        return null;
    }

    private void a(BaseDownloadTask baseDownloadTask) {
        if (this.bpH.contains(baseDownloadTask)) {
            return;
        }
        this.bpH.add(baseDownloadTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j, boolean z) {
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.bpJ.getContext());
        PlayableModel playableModelAlh = aVarES.alh();
        if (playableModelAlh != null && (playableModelAlh instanceof Track) && !z) {
            Track track = (Track) playableModelAlh;
            if (track.getAlbum() == null || track.getAlbum().getAlbumId() != j || aVarES.alq()) {
                return;
            }
            aVarES.stop();
            aVarES.alO();
            return;
        }
        if (!z || aVarES.alq()) {
            return;
        }
        aVarES.stop();
        aVarES.alO();
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownload
    public void destroy() {
        pauseAllTask(false, true);
        this.bpI.shutdown();
        this.bpH.clear();
        this.bpF = null;
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void deleteDownloadTask(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask == null || !this.bpH.contains(baseDownloadTask)) {
            return;
        }
        baseDownloadTask.setRunning(false);
        if (baseDownloadTask.deleteDatabaseRecordAndFile()) {
            this.bpG.remove(baseDownloadTask);
            this.bpH.remove(baseDownloadTask);
            this.bpJ.notifyContentObserver();
            this.bpJ.dispatchDownloadEvent(5, baseDownloadTask);
            this.bpJ.dispatchDownloadEvent(6, baseDownloadTask);
            this.bpJ.dispatchDownloadEvent(8, baseDownloadTask);
            this.bpJ.checkUnUseImgAtRemoveOneTrack(baseDownloadTask.getTrack(), this.bpH);
        }
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void pauseTask(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask == null || !this.bpH.contains(baseDownloadTask)) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.d("DownloadTaskManager", "pauseTask  " + baseDownloadTask.getTaskTitle() + " status " + baseDownloadTask.getDownloadStatus());
        baseDownloadTask.setRunning(false);
        baseDownloadTask.setDownloadStatus(2);
        baseDownloadTask.setAutoPaused(false);
        setCurrentExecutingTask(null);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void resumeTask(BaseDownloadTask baseDownloadTask) {
        com.ximalaya.ting.android.xmutil.d.d("DownloadTaskManager", "resumeTask  " + baseDownloadTask.getTaskTitle() + " status " + baseDownloadTask.getDownloadStatus());
        this.bpJ.startTask(baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void priorityTask(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask == null || !this.bpH.contains(baseDownloadTask)) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.d("DownloadTaskManager", "priorityTask  " + baseDownloadTask.getTaskTitle() + " status " + baseDownloadTask.getDownloadStatus());
        if (com.ximalaya.ting.android.xmutil.f.fM(this.bpJ.getContext()) == com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_INVALID) {
            this.bpJ.showErrorTips(new DownLoadTipsMsg(16, "没有网络", true, true));
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.bpG);
        this.bpG.clear();
        BaseDownloadTask baseDownloadTask2 = this.bpF;
        if (baseDownloadTask2 == null || !baseDownloadTask2.equals(baseDownloadTask)) {
            baseDownloadTask.setRunning(true);
            this.bpI.h(baseDownloadTask);
        }
        baseDownloadTask.setDownloadStatus(1);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BaseDownloadTask baseDownloadTask3 = (BaseDownloadTask) ((Runnable) it.next());
            if (baseDownloadTask3 != baseDownloadTask) {
                this.bpI.h(baseDownloadTask3);
            }
        }
        BaseDownloadTask baseDownloadTask4 = this.bpF;
        if (baseDownloadTask4 != null && !baseDownloadTask4.equals(baseDownloadTask)) {
            this.bpF.setRunning(false);
            this.bpF.setDownloadStatus(2);
        }
        setCurrentExecutingTask(baseDownloadTask);
        this.bpJ.dispatchDownloadEvent(1, baseDownloadTask);
        this.bpJ.dispatchDownloadEvent(5, baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public void startTask(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask == null || !this.bpH.contains(baseDownloadTask)) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.d("DownloadTaskManager", "startTask  " + baseDownloadTask.getTaskTitle() + " status " + baseDownloadTask.getDownloadStatus());
        if (com.ximalaya.ting.android.xmutil.f.fM(this.bpJ.getContext()) == com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_INVALID) {
            this.bpJ.showErrorTips(new DownLoadTipsMsg(16, "没有网络", true, true));
            return;
        }
        baseDownloadTask.setRunning(true);
        baseDownloadTask.setDownloadStatus(0);
        this.bpJ.dispatchDownloadEvent(5, baseDownloadTask);
        d.d(baseDownloadTask.getTrack());
        this.bpI.h(baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager
    public List<BaseDownloadTask> getFinishedTasksByFileType(int i) {
        ArrayList arrayList = new ArrayList();
        for (BaseDownloadTask baseDownloadTask : this.bpH) {
            if (baseDownloadTask.getDownloadStatus() == 4 && baseDownloadTask.getDownloadFileType() == i) {
                arrayList.add(baseDownloadTask);
            }
        }
        return arrayList;
    }
}
