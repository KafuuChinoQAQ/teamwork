package com.bytedance.embedapplog.util;

import com.bytedance.embedapplog.IDataObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements IDataObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ArrayList<WeakReference<IDataObserver>> f1229a = new ArrayList<>(4);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.embedapplog.IDataObserver
    public synchronized void onIdLoaded(String str, String str2, String str3) {
        Iterator<WeakReference<IDataObserver>> it = f1229a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver = it.next().get();
            if (iDataObserver == null) {
                it.remove();
            } else {
                iDataObserver.onIdLoaded(str, str2, str3);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.embedapplog.IDataObserver
    public synchronized void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<WeakReference<IDataObserver>> it = f1229a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver = it.next().get();
            if (iDataObserver == null) {
                it.remove();
            } else {
                iDataObserver.onRemoteIdGet(z, str, str2, str3, str4, str5, str6);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.embedapplog.IDataObserver
    public synchronized void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
        Iterator<WeakReference<IDataObserver>> it = f1229a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver = it.next().get();
            if (iDataObserver == null) {
                it.remove();
            } else {
                iDataObserver.onRemoteConfigGet(z, jSONObject);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.embedapplog.IDataObserver
    public synchronized void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
        Iterator<WeakReference<IDataObserver>> it = f1229a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver = it.next().get();
            if (iDataObserver == null) {
                it.remove();
            } else {
                iDataObserver.onRemoteAbConfigGet(z, jSONObject);
            }
        }
    }

    public synchronized void a(IDataObserver iDataObserver) {
        if (iDataObserver != null) {
            f1229a.add(new WeakReference<>(iDataObserver));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void b(IDataObserver iDataObserver) {
        Iterator<WeakReference<IDataObserver>> it = f1229a.iterator();
        while (it.hasNext()) {
            IDataObserver iDataObserver2 = it.next().get();
            if (iDataObserver2 == null) {
                it.remove();
            } else if (iDataObserver2.equals(iDataObserver)) {
                it.remove();
            }
        }
    }
}
