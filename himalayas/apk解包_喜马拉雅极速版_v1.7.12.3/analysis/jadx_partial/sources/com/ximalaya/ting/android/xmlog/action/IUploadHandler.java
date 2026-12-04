package com.ximalaya.ting.android.xmlog.action;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface IUploadHandler {
    boolean canUpdate();

    String getCacheDir();

    String getFileDir();

    void uploadFileList(List<File> list);
}
