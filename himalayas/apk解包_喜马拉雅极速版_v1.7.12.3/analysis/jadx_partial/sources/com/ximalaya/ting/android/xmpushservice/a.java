package com.ximalaya.ting.android.xmpushservice;

import android.content.Context;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* JADX INFO: loaded from: classes2.dex */
public class a implements e {
    @Override // com.ximalaya.ting.android.xmpushservice.e
    public boolean onCommandResult(Context context, MiPushCommandMessage miPushCommandMessage) {
        return false;
    }

    @Override // com.ximalaya.ting.android.xmpushservice.e
    public boolean onNotificationMessageArrived(Context context, MiPushMessage miPushMessage) {
        return false;
    }

    @Override // com.ximalaya.ting.android.xmpushservice.e
    public boolean onNotificationMessageClicked(Context context, MiPushMessage miPushMessage) {
        return false;
    }

    @Override // com.ximalaya.ting.android.xmpushservice.e
    public boolean onReceivePassThroughMessage(Context context, MiPushMessage miPushMessage) {
        return false;
    }

    @Override // com.ximalaya.ting.android.xmpushservice.e
    public boolean onReceiveRegisterResult(Context context, MiPushCommandMessage miPushCommandMessage) {
        return false;
    }
}
