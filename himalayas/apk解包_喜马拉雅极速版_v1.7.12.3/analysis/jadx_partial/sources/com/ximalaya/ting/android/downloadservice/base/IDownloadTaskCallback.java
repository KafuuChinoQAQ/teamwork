package com.ximalaya.ting.android.downloadservice.base;

/* JADX INFO: loaded from: classes2.dex */
public interface IDownloadTaskCallback {
    public static final int EVENT_CANCEL = 6;
    public static final int EVENT_COMPLETE = 4;
    public static final int EVENT_DELETE = 8;
    public static final int EVENT_ERROR = 7;
    public static final int EVENT_PROGRESS = 1;
    public static final int EVENT_START_NEW_TASK = 3;
    public static final int EVENT_UPDATE_TASK = 5;

    void onCancel(BaseDownloadTask baseDownloadTask);

    void onComplete(BaseDownloadTask baseDownloadTask);

    void onDelete();

    void onDownloadProgress(BaseDownloadTask baseDownloadTask);

    void onError(BaseDownloadTask baseDownloadTask);

    void onStartNewTask(BaseDownloadTask baseDownloadTask);

    void onUpdateTrack(BaseDownloadTask baseDownloadTask);
}
