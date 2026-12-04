package com.ximalaya.ting.android.xmlog.manager;

import com.ximalaya.ting.android.xmlog.action.IUploadHandler;
import com.ximalaya.ting.android.xmlog.action.IUploadSyncLogHandler;

/* JADX INFO: loaded from: classes2.dex */
public class XmLogConfig {
    private String PUB_KEY;
    private boolean encryptEnable;
    private boolean syncEnable;
    private IUploadHandler uploadHandler;
    private IUploadSyncLogHandler uploadSyncLogHandler;
    private boolean writFileEnable;

    private XmLogConfig() {
        this.PUB_KEY = "572d1e2710ae5fbca54c76a382fdd44050b3a675cb2bf39feebe85ef63d947aff0fa4943f1112e8b6af34bebebbaefa1a0aae055d9259b89a1858f7cc9af9df1";
        this.writFileEnable = true;
        this.syncEnable = true;
    }

    boolean canUpload() {
        IUploadHandler iUploadHandler = this.uploadHandler;
        return iUploadHandler != null && iUploadHandler.canUpdate();
    }

    public IUploadHandler getUploadHandler() {
        return this.uploadHandler;
    }

    public IUploadSyncLogHandler getUploadSyncLogHandler() {
        return this.uploadSyncLogHandler;
    }

    public String getPUB_KEY() {
        return this.PUB_KEY;
    }

    public boolean isWritFileEnable() {
        return this.writFileEnable;
    }

    public boolean isSyncEnable() {
        return this.syncEnable;
    }

    public void setUploadHandler(IUploadHandler iUploadHandler) {
        this.uploadHandler = iUploadHandler;
    }

    public void setUploadSyncLogHandler(IUploadSyncLogHandler iUploadSyncLogHandler) {
        this.uploadSyncLogHandler = iUploadSyncLogHandler;
    }

    public void setWritFileEnable(boolean z) {
        this.writFileEnable = z;
    }

    public void setSyncEnable(boolean z) {
        this.syncEnable = z;
    }

    public void setEncryptEnable(boolean z) {
        this.encryptEnable = z;
    }

    public boolean isEncryptEnable() {
        return this.encryptEnable;
    }

    public void setPUB_KEY(String str) {
        this.PUB_KEY = str;
    }

    public static class Builder {
        private XmLogConfig config = new XmLogConfig();

        public Builder setUploadHandler(IUploadHandler iUploadHandler) {
            this.config.setUploadHandler(iUploadHandler);
            return this;
        }

        public Builder setUploadSyncLogHandler(IUploadSyncLogHandler iUploadSyncLogHandler) {
            this.config.setUploadSyncLogHandler(iUploadSyncLogHandler);
            return this;
        }

        public Builder setPUB_KEY(String str) {
            this.config.setPUB_KEY(str);
            return this;
        }

        public Builder setWritFileEnable(boolean z) {
            this.config.setWritFileEnable(z);
            return this;
        }

        public Builder setSyncEnable(boolean z) {
            this.config.setSyncEnable(z);
            return this;
        }

        public Builder setEncryptEnable(boolean z) {
            this.config.setEncryptEnable(z);
            return this;
        }

        public XmLogConfig build() {
            return this.config;
        }
    }
}
