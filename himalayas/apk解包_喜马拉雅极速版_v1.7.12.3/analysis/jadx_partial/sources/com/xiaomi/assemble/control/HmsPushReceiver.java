package com.xiaomi.assemble.control;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.huawei.hms.support.api.push.PushReceiver;
import com.xiaomi.mipush.sdk.HWPushHelper;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class HmsPushReceiver extends PushReceiver {
    public static final String TAG = "HmsPushReceiver";

    @Override // com.huawei.hms.support.api.push.PushReceiver
    public boolean onPushMsg(Context context, byte[] bArr, Bundle bundle) {
        try {
            String str = new String(bArr, "UTF-8");
            Log.i(TAG, "Hms get pass though message! ");
            HWPushHelper.notifyHmsPassThoughMessageArrived(context, str);
            return true;
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return true;
        }
    }

    @Override // com.huawei.hms.support.api.push.PushReceiver
    public void onEvent(Context context, PushReceiver.Event event, Bundle bundle) throws JSONException {
        Log.i(TAG, "Hms get notification clicked !");
        HWPushHelper.notifyHmsNotificationMessageClicked(context, bundle.getString(PushReceiver.BOUND_KEY.pushMsgKey));
    }

    @Override // com.huawei.hms.support.api.push.PushReceiver
    public void onToken(Context context, String str, Bundle bundle) {
        Log.i(TAG, "Hms token get success ! token = " + str);
        HWPushHelper.uploadToken(context, str);
    }
}
