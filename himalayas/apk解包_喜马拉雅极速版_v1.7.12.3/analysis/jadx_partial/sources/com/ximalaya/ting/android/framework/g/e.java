package com.ximalaya.ting.android.framework.g;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class e<T> extends WeakReference<T> {
    private T mObject;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        T t = this.mObject;
        if (t != null) {
            return t.equals(eVar.mObject);
        }
        return eVar.mObject == null;
    }

    public int hashCode() {
        T t = this.mObject;
        if (t != null) {
            return t.hashCode();
        }
        return 0;
    }
}
