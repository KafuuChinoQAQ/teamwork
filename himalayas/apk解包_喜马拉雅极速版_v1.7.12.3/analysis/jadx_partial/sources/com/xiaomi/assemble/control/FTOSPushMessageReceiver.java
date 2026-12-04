package com.xiaomi.assemble.control;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.sdk.OpenClientPushMessageReceiver;
import com.xiaomi.mipush.sdk.FTOSPushHelper;

/* JADX INFO: loaded from: classes.dex */
public class FTOSPushMessageReceiver extends OpenClientPushMessageReceiver {
    public static final String TAG = "FTOSPushMessageReceiver";

    @Override // com.vivo.push.sdk.PushMessageCallback
    public void onNotificationMessageClicked(Context context, UPSNotificationMessage uPSNotificationMessage) {
        String str = "通知点击 msgId " + uPSNotificationMessage.getMsgId() + " ;customContent=" + uPSNotificationMessage.getSkipContent();
        Log.i(TAG, "vivo push" + str);
        FTOSPushHelper.notifyFTOSNotificationClicked(context, uPSNotificationMessage.getParams());
    }

    @Override // com.vivo.push.sdk.PushMessageCallback
    public void onReceiveRegId(Context context, String str) {
        Log.i(TAG, "vivo push onReceiveRegId regId = " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        FTOSPushHelper.uploadToken(context, str);
    }
}
