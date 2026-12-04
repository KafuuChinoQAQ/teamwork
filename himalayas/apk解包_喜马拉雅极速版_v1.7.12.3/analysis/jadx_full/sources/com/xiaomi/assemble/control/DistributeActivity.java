package com.xiaomi.assemble.control;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.COSPushHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import com.xiaomi.mipush.sdk.PushMessageReceiver;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class DistributeActivity extends Activity {
    private static Class<?> sClazz;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.xiaomi.assemble.control.DistributeActivity$1] */
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        new AsyncTask<Integer, Integer, Integer>() { // from class: com.xiaomi.assemble.control.DistributeActivity.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Integer doInBackground(Integer... numArr) {
                DistributeActivity.this.doDistribute();
                return 0;
            }
        }.execute(new Integer[0]);
    }

    public void doDistribute() {
        COSPushHelper.convertMessage(getIntent());
        MiPushMessage miPushMessage = (MiPushMessage) getIntent().getSerializableExtra(PushMessageHelper.KEY_MESSAGE);
        PushMessageReceiver pushMessageReceiver = getPushMessageReceiver();
        if (pushMessageReceiver != null) {
            pushMessageReceiver.onNotificationMessageClicked(this, miPushMessage);
        }
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0020 A[SYNTHETIC] */
    private PushMessageReceiver getPushMessageReceiver() {
        boolean z;
        if (sClazz == null) {
            Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent.setPackage(getPackageName());
            Iterator<ResolveInfo> it = getPackageManager().queryBroadcastReceivers(intent, 16384).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null) {
                    try {
                        if (!TextUtils.isEmpty(activityInfo.name) && PushMessageReceiver.class.isAssignableFrom(Class.forName(activityInfo.name)) && activityInfo.enabled) {
                            z = true;
                        }
                        if (z) {
                            sClazz = Class.forName(activityInfo.name);
                            break;
                        }
                        continue;
                    } catch (ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                }
                z = false;
                if (z) {
                    sClazz = Class.forName(activityInfo.name);
                    break;
                    break;
                }
                continue;
            }
        }
        Class<?> cls = sClazz;
        if (cls != null) {
            try {
                return (PushMessageReceiver) cls.newInstance();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }
}
