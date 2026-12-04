package com.ximalaya.ting.android.patch.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.patch.XMPatchService;
import com.ximalaya.ting.android.patch.g;
import com.ximalaya.ting.android.patch.i;
import com.ximalaya.ting.android.patch.j;
import com.ximalaya.ting.android.patch.model.BundleModel;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class e extends a {
    private File cSF;
    private BundleModel cTu;
    private String cTv;
    private String downloadUrl;

    public e(BundleModel bundleModel, b bVar) {
        super(bundleModel.bundleName, bVar);
        this.cTu = bundleModel;
        this.cSF = j.apL().getAppContext().getDir("bundle_dir", 0);
        this.downloadUrl = bundleModel.patchPluginInfoModel.getFileUrl();
        this.cTv = bundleModel.downloadDirectory + File.separator + i.eD(this.downloadUrl);
        this.cTk = true;
    }

    @Override // com.ximalaya.ting.android.patch.a.a
    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    @Override // com.ximalaya.ting.android.patch.a.a
    public String apP() {
        return this.cTv;
    }

    @Override // com.ximalaya.ting.android.patch.a.a
    public void apQ() throws Throwable {
        com.ximalaya.ting.android.xmutil.d.i("PatchDownloadTask", "download bundle patch success " + this.cTv);
        String strK = i.K(new File(this.cTv));
        Context appContext = j.apL().getAppContext();
        if (appContext == null || TextUtils.isEmpty(strK) || !strK.equals(this.cTu.patchPluginInfoModel.getFileMd5())) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.i("PatchDownloadTask", "check file success " + this.cTv);
        try {
            i.aR(this.cTv, this.cTu.patchSoFilePath);
            i.lR(this.cTu.downloadDirectory);
            try {
                HashMap map = new HashMap();
                map.put("downloads", this.cTu.patchPluginInfoModel.getId() + "");
                com.ximalaya.ting.android.patch.b.a.B(map);
                com.ximalaya.ting.android.patch.e.a.P(map);
            } catch (Exception e) {
                com.ximalaya.ting.android.xmutil.d.i("PatchDownloadTask", "send patch download message error " + e.toString());
                e.printStackTrace();
            }
            SharedPreferences.Editor editorEdit = appContext.getSharedPreferences("plugin_share_file", 4).edit();
            editorEdit.putString(g.b(this.cTu), new Gson().toJson(this.cTu));
            editorEdit.putInt(g.lQ(this.cTu.bundleName), 1);
            editorEdit.apply();
            com.ximalaya.ting.android.xmutil.d.i("PatchDownloadTask", "PatchDownloadTask handleDownloadBundleFile success");
            XMPatchService.a(appContext, this.cTu.patchSoFilePath, this.cTu.originApkPath, this.cTu.bundleName, this.cTu.patchPluginInfoModel.getFileVersion(), this.cTu.dexFileName, this.cTu.version, this.cTu.usePatchDir);
        } catch (Exception e2) {
            com.ximalaya.ting.android.xmutil.d.i("PatchDownloadTask", "PatchDownloadTask handleDownloadBundleFile error " + e2);
            e2.printStackTrace();
        }
    }
}
