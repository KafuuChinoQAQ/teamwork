package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ITTAppDownloadListener;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, RemoteCallbackList<ITTAppDownloadListener>> f2216a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f2217b;

    public static b a() {
        if (f2217b == null) {
            synchronized (b.class) {
                if (f2217b == null) {
                    f2217b = new b();
                }
            }
        }
        return f2217b;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerTTAppDownloadListener(String str, ITTAppDownloadListener iTTAppDownloadListener) throws RemoteException {
        RemoteCallbackList<ITTAppDownloadListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iTTAppDownloadListener);
        f2216a.put(str, remoteCallbackList);
        t.e("DMLibManager", "aidl registerTTAppDownloadListener, materialMd5:" + str);
        t.e("DMLibManager", "aidl registerTTAppDownloadListener, mListenerMap size:" + f2216a.size());
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void unregisterTTAppDownloadListener(String str, ITTAppDownloadListener iTTAppDownloadListener) throws RemoteException {
        Map<String, RemoteCallbackList<ITTAppDownloadListener>> map = f2216a;
        if (map == null) {
            t.e("DMLibManager", "aidl unregisterTTAppDownloadListener mListenerMap = null, materialMd5:" + str);
            return;
        }
        RemoteCallbackList<ITTAppDownloadListener> remoteCallbackListRemove = map.remove(str);
        if (remoteCallbackListRemove == null) {
            t.e("DMLibManager", "aidl unregisterTTAppDownloadListener cbs = null, materialMd5:" + str);
            return;
        }
        a(remoteCallbackListRemove);
        t.e("DMLibManager", "aidl unregisterTTAppDownloadListener, materialMd5:" + str);
        t.e("DMLibManager", "aidl unregisterTTAppDownloadListener, mListenerMap size:" + f2216a.size());
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeAppDownloadCallback(String str, String str2, long j, long j2, String str3, String str4) throws RemoteException {
        a(str, str2, j, j2, str3, str4);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized void a(String str, String str2, long j, long j2, String str3, String str4) {
        try {
            if (f2216a == null) {
                return;
            }
            if ("recycleRes".equals(str2)) {
                a(f2216a.remove(str));
                t.e("DMLibManager", "aidl executeMultiProcessAppDownloadCallBack recycle res, materialMd5:" + str);
                t.e("DMLibManager", "aidl executeMultiProcessAppDownloadCallBack recycle res, mListenerMap sizee:" + f2216a.size());
                return;
            }
            RemoteCallbackList<ITTAppDownloadListener> remoteCallbackList = f2216a.get(str);
            if (remoteCallbackList != null) {
                int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ITTAppDownloadListener iTTAppDownloadListener = (ITTAppDownloadListener) remoteCallbackList.getBroadcastItem(i);
                        if (iTTAppDownloadListener != null) {
                            if ("onIdle".equals(str2)) {
                                iTTAppDownloadListener.onIdle();
                            } else if ("onDownloadActive".equals(str2)) {
                                iTTAppDownloadListener.onDownloadActive(j, j2, str3, str4);
                            } else if ("onDownloadPaused".equals(str2)) {
                                iTTAppDownloadListener.onDownloadPaused(j, j2, str3, str4);
                            } else if ("onDownloadFailed".equals(str2)) {
                                iTTAppDownloadListener.onDownloadFailed(j, j2, str3, str4);
                            } else if ("onDownloadFinished".equals(str2)) {
                                try {
                                    iTTAppDownloadListener.onDownloadFinished(j, str3, str4);
                                } catch (Throwable th) {
                                    th = th;
                                    t.c("MultiProcess", "AppDownloadListenerManagerImpl MultiProcess1: " + str2 + " throws Exception :", th);
                                }
                            } else if ("onInstalled".equals(str2)) {
                                iTTAppDownloadListener.onInstalled(str3, str4);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                remoteCallbackList.finishBroadcast();
            }
        } catch (Throwable th3) {
            t.c("MultiProcess", "AppDownloadListenerManagerImpl MultiProcess2: " + str2 + " throws Exception :", th3);
        }
    }

    private void a(RemoteCallbackList<ITTAppDownloadListener> remoteCallbackList) {
        if (remoteCallbackList != null) {
            try {
                int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ITTAppDownloadListener iTTAppDownloadListener = (ITTAppDownloadListener) remoteCallbackList.getBroadcastItem(i);
                        if (iTTAppDownloadListener != null) {
                            ((com.bytedance.sdk.openadsdk.multipro.aidl.b.e) iTTAppDownloadListener).a();
                        }
                    } catch (Throwable th) {
                        t.c("MultiProcess", "recycleRes1 throw Exception : ", th);
                    }
                }
                remoteCallbackList.finishBroadcast();
                remoteCallbackList.kill();
            } catch (Throwable th2) {
                t.c("MultiProcess", "recycleRes2 throw Exception : ", th2);
            }
        }
    }
}
