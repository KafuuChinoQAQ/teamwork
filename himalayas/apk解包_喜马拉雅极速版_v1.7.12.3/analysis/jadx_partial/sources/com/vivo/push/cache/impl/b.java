package com.vivo.push.cache.impl;

import android.content.Context;
import com.vivo.push.PushClientConstants;
import com.vivo.push.cache.ISubscribeAppTagManager;
import com.vivo.push.model.SubscribeAppInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a implements ISubscribeAppTagManager {
    @Override // com.vivo.push.cache.c
    protected final String generateStrByType() {
        return PushClientConstants.PUSH_APP_TAGS;
    }

    public b(Context context) {
        super(context);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.vivo.push.cache.ISubscribeAppTagManager
    public final boolean setTags(Set<String> set) {
        boolean z = false;
        if (set == null) {
            return false;
        }
        synchronized (sAppLock) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                String next = it.next();
                for (T t : this.mAppDatas) {
                    if (t.getName().equals(next)) {
                        if (t.getTargetStatus() == 1) {
                            it.remove();
                            break;
                        }
                        t.setTargetStatus(1);
                        t.setActualStatus(2);
                        z = true;
                    }
                }
            }
            Iterator<String> it2 = set.iterator();
            HashSet hashSet = new HashSet();
            while (it2.hasNext()) {
                hashSet.add(new SubscribeAppInfo(it2.next(), 1, 2));
            }
            if (hashSet.size() > 0) {
                addDatas(hashSet);
                z = true;
            } else if (z) {
                updateDataToSP(this.mAppDatas);
            }
        }
        return z;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.vivo.push.cache.ISubscribeAppTagManager
    public final boolean delTags(Set<String> set) {
        boolean z = false;
        if (set == null) {
            return false;
        }
        synchronized (sAppLock) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                String next = it.next();
                for (T t : this.mAppDatas) {
                    if (t.getName().equals(next)) {
                        if (t.getTargetStatus() == 2) {
                            it.remove();
                            break;
                        }
                        t.setTargetStatus(2);
                        t.setActualStatus(1);
                        z = true;
                    }
                }
            }
            Iterator<String> it2 = set.iterator();
            HashSet hashSet = new HashSet();
            while (it2.hasNext()) {
                hashSet.add(new SubscribeAppInfo(it2.next(), 2, 1));
            }
            if (hashSet.size() > 0) {
                addDatas(hashSet);
                z = true;
            } else if (z) {
                updateDataToSP(this.mAppDatas);
            }
        }
        return z;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.vivo.push.cache.ISubscribeAppTagManager
    public final void setTagsSuccess(Set<String> set) {
        synchronized (sAppLock) {
            boolean z = false;
            for (String str : set) {
                for (T t : this.mAppDatas) {
                    if (str.equals(t.getName()) && t.getActualStatus() != 1) {
                        t.setActualStatus(1);
                        z = true;
                    }
                }
            }
            if (z) {
                updateDataToSP(this.mAppDatas);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.vivo.push.cache.ISubscribeAppTagManager
    public final void delTagsSuccess(Set<String> set) {
        synchronized (sAppLock) {
            boolean z = false;
            for (String str : set) {
                Iterator it = this.mAppDatas.iterator();
                while (it.hasNext()) {
                    SubscribeAppInfo subscribeAppInfo = (SubscribeAppInfo) it.next();
                    if (str.equals(subscribeAppInfo.getName()) && subscribeAppInfo.getActualStatus() != 2) {
                        if (subscribeAppInfo.getTargetStatus() == 2) {
                            it.remove();
                        } else {
                            subscribeAppInfo.setActualStatus(2);
                        }
                        z = true;
                    }
                }
            }
            if (z) {
                updateDataToSP(this.mAppDatas);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.vivo.push.cache.ISubscribeAppTagManager
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ArrayList<String> getSubscribeTags() {
        ArrayList<String> arrayList;
        synchronized (sAppLock) {
            arrayList = new ArrayList<>();
            for (T t : this.mAppDatas) {
                if (t != null && t.getTargetStatus() == 1) {
                    arrayList.add(t.getName());
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.vivo.push.cache.ISubscribeAppTagManager
    public final ArrayList<String> getRetrySubscribeAppInfo() {
        ArrayList<String> arrayList;
        synchronized (sAppLock) {
            arrayList = new ArrayList<>();
            for (T t : this.mAppDatas) {
                if (t != null && t.getTargetStatus() == 1 && t.getTargetStatus() != t.getActualStatus()) {
                    arrayList.add(t.getName());
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.vivo.push.cache.ISubscribeAppTagManager
    public final ArrayList<String> getRetryUnsubscribeAppInfo() {
        ArrayList<String> arrayList;
        synchronized (sAppLock) {
            arrayList = new ArrayList<>();
            for (T t : this.mAppDatas) {
                if (t != null && t.getTargetStatus() == 2 && t.getTargetStatus() != t.getActualStatus()) {
                    arrayList.add(t.getName());
                }
            }
        }
        return arrayList;
    }
}
