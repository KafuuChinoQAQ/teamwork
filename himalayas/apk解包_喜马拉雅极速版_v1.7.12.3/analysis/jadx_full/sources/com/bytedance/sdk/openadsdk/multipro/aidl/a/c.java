package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonDialogListener;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HashMap<String, RemoteCallbackList<ICommonDialogListener>> f2218a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile c f2219b;

    public static c a() {
        if (f2219b == null) {
            synchronized (c.class) {
                if (f2219b == null) {
                    f2219b = new c();
                }
            }
        }
        return f2219b;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerDialogListener(String str, ICommonDialogListener iCommonDialogListener) throws RemoteException {
        if (iCommonDialogListener == null) {
            return;
        }
        RemoteCallbackList<ICommonDialogListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iCommonDialogListener);
        f2218a.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastDialogListener(String str, int i) throws RemoteException {
        RemoteCallbackList<ICommonDialogListener> remoteCallbackListRemove = f2218a.remove(str);
        if (remoteCallbackListRemove == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
        for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
            ICommonDialogListener iCommonDialogListener = (ICommonDialogListener) remoteCallbackListRemove.getBroadcastItem(i2);
            if (iCommonDialogListener != null) {
                switch (i) {
                    case 1:
                        iCommonDialogListener.onDialogBtnYes();
                        break;
                    case 2:
                        iCommonDialogListener.onDialogBtnNo();
                        break;
                    case 3:
                        iCommonDialogListener.onDialogCancel();
                        break;
                    default:
                        iCommonDialogListener.onDialogCancel();
                        break;
                }
            }
        }
        remoteCallbackListRemove.finishBroadcast();
        remoteCallbackListRemove.kill();
    }
}
