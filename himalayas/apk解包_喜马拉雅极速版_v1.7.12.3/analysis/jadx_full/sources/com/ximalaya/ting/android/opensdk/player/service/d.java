package com.ximalaya.ting.android.opensdk.player.service;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class d<T extends IInterface> extends RemoteCallbackList<T> {
    @Override // android.os.RemoteCallbackList
    public void onCallbackDied(T t, Object obj) {
        super.onCallbackDied(t, obj);
        unregister(t);
        if (obj == null || !(obj instanceof a)) {
            return;
        }
        Log.e("XmPlayerService", "Process " + ((a) obj).getPid() + " died");
    }

    static class a {
        private int pid;
        private int uid;

        public a(int i, int i2) {
            this.pid = i;
            this.uid = i2;
        }

        public int getPid() {
            return this.pid;
        }
    }
}
