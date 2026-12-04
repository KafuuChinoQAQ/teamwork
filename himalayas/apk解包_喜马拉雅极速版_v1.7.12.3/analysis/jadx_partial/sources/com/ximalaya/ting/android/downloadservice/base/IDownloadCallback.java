package com.ximalaya.ting.android.downloadservice.base;

import com.ximalaya.ting.android.opensdk.model.track.Track;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface IDownloadCallback {
    public static final int EVENT_CANCEL = 6;
    public static final int EVENT_COMPLETE = 4;
    public static final int EVENT_DELETE = 8;
    public static final int EVENT_ERROR = 7;
    public static final int EVENT_PROGRESS = 1;
    public static final int EVENT_START_NEW_TASK = 3;
    public static final int EVENT_UPDATE_TRACK = 5;

    void onCancel(Track track);

    void onComplete(Track track);

    void onDelete();

    void onDownloadProgress(Track track);

    void onError(Track track);

    void onStartNewTask(Track track);

    void onUpdateTrack(Track track);
}
