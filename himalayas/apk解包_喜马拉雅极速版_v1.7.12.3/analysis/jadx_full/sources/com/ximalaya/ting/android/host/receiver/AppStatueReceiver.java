package com.ximalaya.ting.android.host.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmutil.d;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AppStatueReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        if (TextUtils.equals(intent.getAction(), "android.intent.action.PACKAGE_ADDED") || TextUtils.equals(intent.getAction(), "android.intent.action.PACKAGE_REPLACED")) {
            if (TextUtils.equals(intent.getAction(), "android.intent.action.PACKAGE_ADDED")) {
                String dataString = intent.getDataString();
                if (!TextUtils.isEmpty(dataString)) {
                    ay(context, dataString.substring(8));
                }
            }
            String dataString2 = intent.getDataString();
            if (TextUtils.isEmpty(dataString2)) {
                return;
            }
            String[] strArrSplit = dataString2.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length > 1) {
                String str = strArrSplit[1];
                d.log("获得的包的名字是   " + str);
                ax(context, str);
            }
        }
    }

    private void ax(final Context context, final String str) {
        new Thread(new Runnable() { // from class: com.ximalaya.ting.android.host.receiver.AppStatueReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                Map map;
                PackageInfo packageArchiveInfo;
                final m mVarFr = m.fr(context);
                String string = mVarFr.getString("downloaded_already");
                if (TextUtils.isEmpty(string)) {
                    map = null;
                } else {
                    try {
                        map = (Map) new Gson().fromJson(string, new com.google.gson.c.a<Map<String, String>>() { // from class: com.ximalaya.ting.android.host.receiver.AppStatueReceiver.1.1
                        }.getType());
                    } catch (Exception e) {
                        e.printStackTrace();
                        map = null;
                    }
                }
                if (map == null || map.isEmpty()) {
                    return;
                }
                HashMap map2 = new HashMap();
                for (Map.Entry entry : map.entrySet()) {
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        if (!TextUtils.isEmpty((CharSequence) entry.getValue()) && (packageArchiveInfo = packageManager.getPackageArchiveInfo((String) entry.getValue(), 1)) != null) {
                            String str2 = packageArchiveInfo.applicationInfo.packageName;
                            if (!TextUtils.isEmpty(str2)) {
                                map2.put(str2, entry.getValue());
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (map2.containsKey(str)) {
                    String str3 = (String) map2.get(str);
                    if (!k.fB(str3) || TextUtils.isEmpty(str3)) {
                        return;
                    }
                    for (Map.Entry entry2 : map.entrySet()) {
                        if (str3.equals(entry2.getValue())) {
                            map.remove(entry2.getKey());
                            new com.ximalaya.ting.android.opensdk.util.a().a(map, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.host.receiver.AppStatueReceiver.1.2
                                @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                                public void j(Exception exc) {
                                }

                                @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                                /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
                                public void bg(String str4) {
                                    mVarFr.av("downloaded_already", str4);
                                }
                            });
                            return;
                        }
                    }
                }
            }
        }, "removeDownloadApk").start();
    }

    private void ay(Context context, String str) {
        new a(context.getApplicationContext(), str).o(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean jv(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return "apk".equals(str.substring(str.lastIndexOf(".") + 1, str.length()).toLowerCase());
    }

    private class a extends j<Object, Void, Boolean> {
        private Context mContext;
        private String mPackageName;

        a(Context context, String str) {
            this.mContext = context;
            this.mPackageName = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Object... objArr) {
            PackageInfo packageArchiveInfo;
            PackageManager packageManager = this.mContext.getPackageManager();
            Boolean bool = false;
            if (p.ZA().JK() != null && p.ZA().JK().size() > 0) {
                File[] fileArrListFiles = new File(p.ZA().JK().get(0) + "/files/update").listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    for (File file : fileArrListFiles) {
                        if (file.isFile() && AppStatueReceiver.this.jv(file.getName()) && (packageArchiveInfo = packageManager.getPackageArchiveInfo(file.getPath(), 0)) != null && packageArchiveInfo.packageName.equals(this.mPackageName) && file.exists()) {
                            file.delete();
                            bool = true;
                            d.d(TAG, "delete apk " + this.mPackageName + " successfully");
                            break;
                        }
                    }
                }
            }
            if (!bool.booleanValue()) {
                d.d(TAG, "delete apk " + this.mPackageName + " failed, can not find apk file");
            }
            return bool;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
        }
    }
}
