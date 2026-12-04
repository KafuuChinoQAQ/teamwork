package com.ximalaya.ting.android.firework.model;

/* JADX INFO: loaded from: classes2.dex */
public class NativeDialog {
    public String dialogClass;
    public String dialogId;
    public String nativeId;
    public String pageId;
    public String title;
    public String status = "on";
    public boolean inFrequency = false;

    public NativeDialog(String str) {
        this.nativeId = str;
    }

    public NativeDialog(String str, String str2, String str3, String str4, String str5) {
        this.nativeId = str;
        this.pageId = str2;
        this.dialogId = str3;
        this.title = str4;
        this.dialogClass = str5;
    }

    public boolean isOn() {
        return "on".equals(this.status);
    }

    public void setInFrequency(boolean z) {
        this.inFrequency = z;
    }

    public boolean isInFrequency() {
        return this.inFrequency;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NativeDialog)) {
            return false;
        }
        NativeDialog nativeDialog = (NativeDialog) obj;
        String str = this.nativeId;
        return str != null && str.equals(nativeDialog.nativeId);
    }
}
