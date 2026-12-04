package com.ximalaya.ting.android.host.manager.bundleframework.model;

/* JADX INFO: loaded from: classes2.dex */
public class BundleException extends Exception {
    public static int NOT_DL_BUNDLE_MODULE = 1;
    public int errorId;

    public BundleException(String str, String str2) {
        super("Bundle : " + str + " " + str2);
    }

    public BundleException(String str, String str2, int i) {
        super("Bundle : " + str + " " + str2);
        this.errorId = i;
    }

    public BundleException(String str, String str2, Throwable th) {
        super("Bundle : " + str + " " + str2, th);
    }
}
