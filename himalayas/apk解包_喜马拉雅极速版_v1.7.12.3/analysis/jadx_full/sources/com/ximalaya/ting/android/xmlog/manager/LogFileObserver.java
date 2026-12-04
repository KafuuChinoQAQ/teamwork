package com.ximalaya.ting.android.xmlog.manager;

import android.content.Context;
import android.os.FileObserver;
import android.text.TextUtils;
import com.ximalaya.ting.android.xmlog.XmLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class LogFileObserver extends FileObserver {
    private static final String TAG = "LogFileObserver";
    private XmLogConfig config;
    private String logDirPath;
    private String tmpLogDir;

    public LogFileObserver(Context context, String str, XmLogConfig xmLogConfig) {
        super(str, 320);
        this.tmpLogDir = "";
        this.config = xmLogConfig;
        this.logDirPath = str;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        if (!this.config.canUpload() || XmLogger.isNotSend()) {
            Xlog.checkLogDir();
            return;
        }
        if (i == 256) {
            FileUtil.cleanUnFormalFile(this.logDirPath);
            ArrayList<File> canUploadFiles = FileUtil.getCanUploadFiles(this.logDirPath);
            if (canUploadFiles == null || canUploadFiles.size() <= 0 || this.config.getUploadHandler() == null || !this.config.isWritFileEnable()) {
                return;
            }
            this.config.getUploadHandler().uploadFileList(canUploadFiles);
            return;
        }
        if (i == 64) {
            initTmpLogDir();
            if (TextUtils.isEmpty(this.tmpLogDir)) {
                return;
            }
            try {
                File file = new File(new File(this.logDirPath).getParent() + File.separator + "tmp");
                if (file.exists() && file.isDirectory()) {
                    ArrayList<File> allFile = FileUtil.getAllFile(file);
                    if (allFile != null && allFile.size() > 0) {
                        for (File file2 : allFile) {
                            if (file2.exists() && file2.isFile()) {
                                File file3 = new File(this.tmpLogDir, file2.getName());
                                if (file3.exists()) {
                                    file3.delete();
                                }
                                file2.renameTo(file3);
                            }
                        }
                    }
                    file.delete();
                }
            } catch (Exception unused) {
            }
            File[] fileArrListFiles = new File(this.tmpLogDir).listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(Arrays.asList(fileArrListFiles));
            if (this.config.getUploadHandler() == null || !this.config.isWritFileEnable()) {
                return;
            }
            this.config.getUploadHandler().uploadFileList(arrayList);
        }
    }

    public void flushFile() {
        ArrayList<File> allFile;
        if (this.config.canUpload()) {
            initTmpLogDir();
            if (TextUtils.isEmpty(this.tmpLogDir)) {
                return;
            }
            try {
                File file = new File(this.tmpLogDir);
                if ((file.exists() || file.isDirectory() || file.mkdirs()) && (allFile = FileUtil.getAllFile(this.logDirPath)) != null && allFile.size() > 0) {
                    for (File file2 : allFile) {
                        if (file2.exists() && file2.isFile()) {
                            String name = file2.getName();
                            File file3 = new File(this.tmpLogDir, name.substring(0, name.lastIndexOf(46)) + "_" + System.currentTimeMillis() + ".xlog");
                            if (file3.exists()) {
                                file3.delete();
                            }
                            file2.renameTo(file3);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void initTmpLogDir() {
        if (TextUtils.isEmpty(this.tmpLogDir)) {
            File file = new File(this.logDirPath);
            if (file.exists() && file.isDirectory()) {
                this.tmpLogDir = file.getParent() + File.separator + "tmp_" + file.getName();
                return;
            }
            if (file.mkdirs()) {
                this.tmpLogDir = file.getParent() + File.separator + "tmp_" + file.getName();
                return;
            }
            this.tmpLogDir = "";
        }
    }
}
