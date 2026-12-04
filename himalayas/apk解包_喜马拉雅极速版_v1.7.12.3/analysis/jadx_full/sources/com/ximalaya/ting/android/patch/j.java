package com.ximalaya.ting.android.patch;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ximalaya.ting.android.patch.model.BundleModel;
import com.ximalaya.ting.android.patch.model.PluginInfoModel;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final long cST = TimeUnit.MINUTES.toMillis(30);
    private b cSU;
    private h cSV;
    private final ScheduledExecutorService cSW;
    private ScheduledFuture cSX;
    private final Runnable cSY;
    private Context mAppContext;

    private static class a {
        private static final j cTe = new j();
    }

    public static j apL() {
        return a.cTe;
    }

    private j() {
        this.cSW = Executors.newScheduledThreadPool(1);
        this.cSX = null;
        this.cSY = new Runnable() { // from class: com.ximalaya.ting.android.patch.j.1
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.patch.e.a.a(new com.ximalaya.ting.android.patch.e.a.InterfaceC0282a<List<PluginInfoModel>>() { // from class: com.ximalaya.ting.android.patch.j.1.1
                    /* JADX WARN: Type inference failed for: r2v12, types: [com.ximalaya.ting.android.patch.j$1$1$1] */
                    @Override // com.ximalaya.ting.android.patch.e.a.InterfaceC0282a
                    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(List<PluginInfoModel> list) {
                        PluginInfoModel pluginInfoModel;
                        if (list == null || list.isEmpty() || (pluginInfoModel = list.get(0)) == null) {
                            return;
                        }
                        e.cSK.patchPluginInfoModel = pluginInfoModel;
                        if (TextUtils.isEmpty(e.cSK.patchSoFilePath)) {
                            return;
                        }
                        try {
                            File file = new File(e.cSK.patchSoFilePath);
                            if (file.exists()) {
                                e.cSK.patchPluginInfoModel = pluginInfoModel;
                                if (!pluginInfoModel.getFileMd5().equals(i.K(file))) {
                                    if (pluginInfoModel.getStatus() != 6) {
                                        com.ximalaya.ting.android.patch.a.e eVar = new com.ximalaya.ting.android.patch.a.e(e.cSK, com.ximalaya.ting.android.patch.a.b.apR());
                                        eVar.cTk = true;
                                        if (com.ximalaya.ting.android.patch.a.b.apR().lW(e.cSK.bundleName) == null) {
                                            com.ximalaya.ting.android.patch.a.b.apR().a(eVar);
                                        }
                                    }
                                } else if (pluginInfoModel.getStatus() == 6) {
                                    j.this.a(j.this.mAppContext, e.cSK);
                                } else {
                                    XMPatchService.a(j.this.mAppContext, e.cSK.patchSoFilePath, e.cSK.originApkPath, e.cSK.bundleName, e.cSK.patchPluginInfoModel.getFileVersion(), "", e.cSK.version, e.cSK.usePatchDir);
                                    final SharedPreferences sharedPreferences = j.this.mAppContext.getSharedPreferences("host_patch_file", 4);
                                    if (sharedPreferences.getBoolean("patch_load_success", false)) {
                                        final String string = sharedPreferences.getString("patch_version", "");
                                        if (!TextUtils.isEmpty(string)) {
                                            String string2 = sharedPreferences.getString("state_bundle_version", "");
                                            String string3 = sharedPreferences.getString("state_patch_version", "");
                                            if (!e.cSK.version.equals(string2) || !string.equals(string3)) {
                                                new AsyncTask<Void, Void, Void>() { // from class: com.ximalaya.ting.android.patch.j.1.1.1
                                                    /* JADX INFO: Access modifiers changed from: protected */
                                                    @Override // android.os.AsyncTask
                                                    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                                                    public Void doInBackground(Void... voidArr) {
                                                        try {
                                                            if (e.cSK.patchPluginInfoModel == null || e.cSK.patchPluginInfoModel.getId() == 0) {
                                                                return null;
                                                            }
                                                            HashMap map = new HashMap();
                                                            map.put("installs", e.cSK.patchPluginInfoModel.getId() + "");
                                                            com.ximalaya.ting.android.patch.b.a.B(map);
                                                            com.ximalaya.ting.android.patch.e.a.P(map);
                                                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                                            editorEdit.putString("state_bundle_version", e.cSK.version);
                                                            editorEdit.putString("state_patch_version", string);
                                                            editorEdit.apply();
                                                            com.ximalaya.ting.android.xmutil.d.i("XmHotFix", "send host patch install message success ");
                                                            return null;
                                                        } catch (Exception e) {
                                                            com.ximalaya.ting.android.xmutil.d.i("XmHotFix", "send host patch install message error " + e.toString());
                                                            e.printStackTrace();
                                                            return null;
                                                        }
                                                    }
                                                }.execute(new Void[0]);
                                            }
                                        }
                                    }
                                }
                            } else if (pluginInfoModel.getStatus() != 6) {
                                com.ximalaya.ting.android.patch.a.e eVar2 = new com.ximalaya.ting.android.patch.a.e(e.cSK, com.ximalaya.ting.android.patch.a.b.apR());
                                eVar2.cTk = true;
                                if (com.ximalaya.ting.android.patch.a.b.apR().lW(e.cSK.bundleName) == null) {
                                    com.ximalaya.ting.android.patch.a.b.apR().a(eVar2);
                                }
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }

                    @Override // com.ximalaya.ting.android.patch.e.a.InterfaceC0282a
                    public void onError(int i, String str) {
                        com.ximalaya.ting.android.xmutil.d.i("XmHotFix", "check if has patch error");
                    }
                });
            }
        };
    }

    public void a(Context context, b bVar, h hVar, int i) {
        if (context == null) {
            throw new IllegalArgumentException("Install hotfix failure! context == null");
        }
        if (com.ximalaya.ting.android.xmutil.g.isMainProcess(context)) {
            if (bVar == null) {
                throw new IllegalArgumentException("Install hotfix failure! ParamProvider == null");
            }
            if (hVar == null) {
                throw new IllegalArgumentException("Install hotfix failure! UrlConnectionFactory == null");
            }
            if (context.getApplicationContext() != null) {
                this.mAppContext = context.getApplicationContext();
            } else {
                this.mAppContext = context;
            }
            com.ximalaya.ting.android.patch.e.b.cTy = i;
            this.cSU = bVar;
            this.cSV = hVar;
            com.ximalaya.ting.httpclient.d.atu().a(com.ximalaya.ting.httpclient.e.fQ(context));
            String str = "";
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            e.cSK.version = str;
            com.ximalaya.ting.android.patch.a.ft(context).a(e.cSK);
            ScheduledFuture scheduledFuture = this.cSX;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.cSX = this.cSW.scheduleAtFixedRate(this.cSY, 0L, cST, TimeUnit.MILLISECONDS);
        }
    }

    public Context getAppContext() {
        return this.mAppContext;
    }

    public b apM() {
        return this.cSU;
    }

    public h apN() {
        return this.cSV;
    }

    public void a(Context context, BundleModel bundleModel) {
        if (context == null || bundleModel == null) {
            return;
        }
        context.getSharedPreferences("plugin_share_file", 4).edit().putBoolean(g.c(bundleModel), true).apply();
    }
}
