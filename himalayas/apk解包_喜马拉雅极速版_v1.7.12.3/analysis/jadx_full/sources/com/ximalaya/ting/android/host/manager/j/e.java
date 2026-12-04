package com.ximalaya.ting.android.host.manager.j;

import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadProvideFactory;
import com.ximalaya.ting.android.downloadservice.base.IDownloadProvider;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager;

/* JADX INFO: loaded from: classes2.dex */
public class e implements IDownloadProvideFactory {
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadProvideFactory
    public IDownloadProvider createDownloadProvide(IDownloadTaskManager iDownloadTaskManager, BaseDownloadTask baseDownloadTask) {
        return new d(iDownloadTaskManager, baseDownloadTask);
    }
}
