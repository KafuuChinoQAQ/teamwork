package com.huawei.hms.update.e;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import com.coloros.mcssdk.mode.CommandMessage;
import com.huawei.android.hms.base.R;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.vivo.push.PushClientConstants;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o extends com.huawei.hms.update.e.a implements com.huawei.hms.activity.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f2936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f2937b;
    private b d;
    private com.huawei.hms.activity.a f;
    private Handler c = new Handler();
    private boolean e = false;
    private Handler g = new p(this);

    @Override // com.huawei.hms.activity.a
    public void a(Activity activity, boolean z) {
        this.f2936a = new WeakReference<>(activity);
        a(activity);
    }

    private void a(Activity activity) {
        Intent intent = new Intent("com.huawei.appmarket.intent.action.ThirdUpdateAction");
        intent.setPackage("com.huawei.appmarket");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PushClientConstants.TAG_PKG_NAME, HuaweiApiAvailability.SERVICES_PACKAGE);
            jSONObject.put("versioncode", 20502300);
            jSONArray.put(jSONObject);
            intent.putExtra(CommandMessage.PARAMS, jSONArray.toString());
            intent.putExtra("isHmsOrApkUpgrade", true);
            intent.putExtra("buttonDlgY", activity.getString(R.string.hms_install));
            intent.putExtra("buttonDlgN", activity.getString(R.string.hms_cancel));
            intent.putExtra("upgradeDlgContent", activity.getString(R.string.hms_update_message_new, new Object[]{"%P"}));
            try {
                activity.startActivityForResult(intent, 2000);
            } catch (ActivityNotFoundException unused) {
                com.huawei.hms.support.log.a.d("SilentUpdateWizard", "ActivityNotFoundException");
            }
        } catch (JSONException e) {
            com.huawei.hms.support.log.a.d("SilentUpdateWizard", "create hmsJsonObject fail" + e.getMessage());
        }
    }

    @Override // com.huawei.hms.activity.a
    public void a() {
        com.huawei.hms.activity.a aVar;
        this.f2936a = null;
        this.c.removeCallbacksAndMessages(null);
        e();
        b bVar = this.d;
        if (bVar != null) {
            bVar.c();
            this.d = null;
        }
        if (this.e && (aVar = this.f) != null) {
            aVar.a();
        } else {
            com.huawei.hms.update.c.a.a((Class<?>) null);
        }
    }

    @Override // com.huawei.hms.activity.a
    public boolean a(int i, int i2, Intent intent) {
        com.huawei.hms.activity.a aVar;
        if (this.e && (aVar = this.f) != null) {
            return aVar.a(i, i2, intent);
        }
        if (i != 2000) {
            return false;
        }
        if (i2 == 0) {
            d();
            a(ILoginResultCode.ACCOUNT_FROZE);
            return true;
        }
        if (i2 == 4) {
            c(13);
            return true;
        }
        a(i2, 0);
        a(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.huawei.hms.activity.a
    public void b() {
        com.huawei.hms.activity.a aVar;
        if (this.e && (aVar = this.f) != null) {
            aVar.b();
            return;
        }
        b bVar = this.d;
        if (bVar == null) {
            return;
        }
        Class<?> cls = bVar.getClass();
        this.d.c();
        this.d = null;
        a((Class<? extends b>) cls);
    }

    private void a(boolean z) {
        Activity activityC = c();
        if (activityC == null) {
            return;
        }
        if (this.f == null) {
            b(activityC);
        }
        com.huawei.hms.activity.a aVar = this.f;
        if (aVar != null) {
            this.e = true;
            com.huawei.hms.update.c.a.a(aVar.getClass());
            this.f.a(activityC, z);
        }
    }

    private void b(Activity activity) {
        String stringExtra;
        Intent intent = activity.getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra(BridgeActivity.EXTRA_DELEGATE_CLASS_EX_NAME)) == null) {
            return;
        }
        try {
            this.f = (com.huawei.hms.activity.a) Class.forName(stringExtra).asSubclass(com.huawei.hms.activity.a.class).newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            com.huawei.hms.support.log.a.d("SilentUpdateWizard", "getBridgeActivityDelegate error" + e.getMessage());
        }
    }

    private void d() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.huawei.appmarket.service.downloadservice.Receiver");
        intentFilter.addAction("com.huawei.appmarket.service.downloadservice.progress.Receiver");
        intentFilter.addAction("com.huawei.appmarket.service.installerservice.Receiver");
        this.f2937b = new com.huawei.hms.update.d.a(this.g);
        Activity activityC = c();
        if (activityC != null) {
            activityC.registerReceiver(this.f2937b, intentFilter);
        }
    }

    private void e() {
        BroadcastReceiver broadcastReceiver;
        Activity activityC = c();
        if (activityC == null || (broadcastReceiver = this.f2937b) == null) {
            return;
        }
        activityC.unregisterReceiver(broadcastReceiver);
        this.f2937b = null;
    }

    @Override // com.huawei.hms.update.e.a
    void a(b bVar) {
        com.huawei.hms.support.log.a.a("SilentUpdateWizard", "on SilentUpdate cancelled");
    }

    @Override // com.huawei.hms.update.e.a
    void b(b bVar) {
        com.huawei.hms.support.log.a.a("SilentUpdateWizard", "on SilentUpdate dowork");
    }

    @Override // com.huawei.hms.update.e.a
    Activity c() {
        WeakReference<Activity> weakReference = this.f2936a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    private void a(int i) {
        this.c.removeCallbacksAndMessages(null);
        this.c.postDelayed(new a(this, null), i);
    }

    private class a implements Runnable {
        private a() {
        }

        /* synthetic */ a(o oVar, p pVar) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.b(14);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        this.c.removeCallbacksAndMessages(null);
        e();
        b bVar = this.d;
        if (bVar != null) {
            bVar.c();
            this.d = null;
        }
        a(i, 0);
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        String string = bundle.containsKey("UpgradePkgName") ? bundle.getString("UpgradePkgName") : null;
        if (string != null && HuaweiApiAvailability.SERVICES_PACKAGE.equals(string) && bundle.containsKey("downloadtask.status")) {
            int i = bundle.getInt("downloadtask.status");
            if (i == 3 || i == 5 || i == 6 || i == 8) {
                b(i);
            } else if (i == 4) {
                a(60000);
            } else {
                a(ILoginResultCode.ACCOUNT_FROZE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Bundle bundle) {
        String string = bundle.containsKey("UpgradePkgName") ? bundle.getString("UpgradePkgName") : null;
        if (string != null && HuaweiApiAvailability.SERVICES_PACKAGE.equals(string) && bundle.containsKey("UpgradeDownloadProgress") && bundle.containsKey("UpgradeAppName")) {
            int i = bundle.getInt("UpgradeDownloadProgress");
            a(ILoginResultCode.ACCOUNT_FROZE);
            if (i >= 99) {
                i = 99;
            }
            if (this.d == null) {
                a(l.class);
            }
            b bVar = this.d;
            if (bVar != null) {
                ((l) bVar).a(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Bundle bundle) {
        if (bundle.containsKey("packagename") && bundle.containsKey("status")) {
            String string = bundle.getString("packagename");
            int i = bundle.getInt("status");
            if (string == null || !HuaweiApiAvailability.SERVICES_PACKAGE.equals(string)) {
                return;
            }
            if (i == 2) {
                this.c.removeCallbacksAndMessages(null);
                b bVar = this.d;
                if (bVar != null) {
                    ((l) bVar).a(100);
                }
                c(0);
                return;
            }
            if (i == -1 || i == -2) {
                b(i);
            } else {
                a(60000);
            }
        }
    }

    private void a(Class<? extends b> cls) {
        try {
            b bVarNewInstance = cls.newInstance();
            bVarNewInstance.a(this);
            this.d = bVarNewInstance;
        } catch (IllegalAccessException | IllegalStateException | InstantiationException e) {
            com.huawei.hms.support.log.a.d("SilentUpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        }
    }

    private void c(int i) {
        Activity activityC = c();
        if (activityC == null || activityC.isFinishing()) {
            return;
        }
        a(i, 0);
        Intent intent = new Intent();
        intent.putExtra(BridgeActivity.EXTRA_DELEGATE_CLASS_NAME, getClass().getName());
        intent.putExtra(BridgeActivity.EXTRA_RESULT, i);
        activityC.setResult(-1, intent);
        activityC.finish();
    }

    @Override // com.huawei.hms.activity.a
    public void a(int i, KeyEvent keyEvent) {
        com.huawei.hms.activity.a aVar;
        if (!this.e || (aVar = this.f) == null) {
            return;
        }
        aVar.a(i, keyEvent);
    }
}
