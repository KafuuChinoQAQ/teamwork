package com.xiaomi.assemble.control;

import android.content.Context;
import android.util.Log;
import com.coloros.mcssdk.PushService;
import com.coloros.mcssdk.mode.AppMessage;
import com.coloros.mcssdk.mode.SptDataMessage;
import com.xiaomi.mipush.sdk.COSPushHelper;

/* JADX INFO: loaded from: classes.dex */
public class COSPushMessageService extends PushService {
    private static final String TAG = "COS_PUSH";

    @Override // com.coloros.mcssdk.PushService, com.coloros.mcssdk.callback.MessageCallback
    public void processMessage(Context context, AppMessage appMessage) {
        super.processMessage(context, appMessage);
        Log.v(TAG, "pt  " + appMessage.getContent() + "");
    }

    @Override // com.coloros.mcssdk.PushService, com.coloros.mcssdk.callback.MessageCallback
    public void processMessage(Context context, SptDataMessage sptDataMessage) {
        super.processMessage(context, sptDataMessage);
        String content = sptDataMessage.getContent();
        Log.v(TAG, "tc   " + content + "");
        COSPushHelper.onPassThoughMessageCome(context, content);
    }
}
