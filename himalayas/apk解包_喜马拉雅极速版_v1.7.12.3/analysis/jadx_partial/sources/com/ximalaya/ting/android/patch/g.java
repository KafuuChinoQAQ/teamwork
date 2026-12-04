package com.ximalaya.ting.android.patch;

import com.ximalaya.ting.android.patch.model.BundleModel;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    public static String b(BundleModel bundleModel) {
        return bundleModel.bundleName;
    }

    public static String c(BundleModel bundleModel) {
        return bundleModel.bundleName + "_need_revert_plugin_patch";
    }

    public static String lP(String str) {
        return str + "_patch_version";
    }

    public static String lQ(String str) {
        return str + "_patch_status";
    }
}
