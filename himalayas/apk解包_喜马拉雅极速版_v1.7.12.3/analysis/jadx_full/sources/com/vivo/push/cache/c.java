package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.vivo.push.util.VivoPushException;
import com.vivo.push.util.g;
import com.vivo.push.util.o;
import com.vivo.push.util.v;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> {
    protected static final String TAG = "IAppManager";
    protected Context mContext;
    public static final byte[] CRPYT_IV_BYTE = {34, 32, 33, 37, 33, 34, 32, 33, 33, 33, 34, 41, 35, 35, 32, 32};
    public static final byte[] CRPYT_KEY_BYTE = {33, 34, 35, 36, 37, 38, 39, 40, 41, 32, 38, 37, 33, 35, 34, 33};
    protected static final Object sAppLock = new Object();
    private static int MAX_CLIENT_SAVE_LENGTH = VivoPushException.REASON_CODE_ACCESS;
    protected Set<T> mAppDatas = new HashSet();
    private v mSharePreferenceManager = v.b();

    protected abstract String generateStrByType();

    protected abstract Set<T> parseAppStr(String str);

    protected abstract String toAppStr(Set<T> set);

    public c(Context context) {
        this.mContext = context.getApplicationContext();
        this.mSharePreferenceManager.a(this.mContext);
        loadData();
    }

    protected void loadData() {
        synchronized (sAppLock) {
            g.a(generateStrByType());
            this.mAppDatas.clear();
            String strA = this.mSharePreferenceManager.a(generateStrByType());
            if (TextUtils.isEmpty(strA)) {
                o.d(TAG, "AppManager init strApps empty.");
                return;
            }
            if (strA.length() > MAX_CLIENT_SAVE_LENGTH) {
                o.d(TAG, "sync  strApps lenght too large");
                clearData();
                return;
            }
            try {
                String str = new String(com.vivo.push.util.f.a(com.vivo.push.util.f.a(CRPYT_IV_BYTE), com.vivo.push.util.f.a(CRPYT_KEY_BYTE), Base64.decode(strA, 2)), "utf-8");
                o.d(TAG, "AppManager init strApps : " + str);
                Set<T> appStr = parseAppStr(str);
                if (appStr != null) {
                    this.mAppDatas.addAll(appStr);
                }
            } catch (Exception e) {
                clearData();
                o.d(TAG, o.a(e));
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected void addData(T t) {
        synchronized (sAppLock) {
            Iterator<T> it = this.mAppDatas.iterator();
            while (it.hasNext()) {
                if (t.equals(it.next())) {
                    it.remove();
                }
            }
            this.mAppDatas.add(t);
            updateDataToSP(this.mAppDatas);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected void removeData(T t) {
        synchronized (sAppLock) {
            boolean z = false;
            Iterator<T> it = this.mAppDatas.iterator();
            while (it.hasNext()) {
                if (t.equals(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            if (z) {
                updateDataToSP(this.mAppDatas);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected void removeDatas(Set<T> set) {
        synchronized (sAppLock) {
            Iterator<T> it = this.mAppDatas.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (set.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            if (z) {
                updateDataToSP(this.mAppDatas);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected void addDatas(Set<T> set) {
        if (set == null) {
            return;
        }
        synchronized (sAppLock) {
            Iterator<T> it = this.mAppDatas.iterator();
            while (it.hasNext()) {
                if (set.contains(it.next())) {
                    it.remove();
                }
            }
            this.mAppDatas.addAll(set);
            updateDataToSP(this.mAppDatas);
        }
    }

    public String updateDataToSP(Set<T> set) {
        String appStr = toAppStr(set);
        try {
            String strA = com.vivo.push.util.f.a(CRPYT_IV_BYTE);
            String strA2 = com.vivo.push.util.f.a(CRPYT_KEY_BYTE);
            byte[] bytes = appStr.getBytes("utf-8");
            SecretKeySpec secretKeySpec = new SecretKeySpec(strA2.getBytes("utf-8"), com.coloros.mcssdk.c.a.f2793b);
            Cipher cipher = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(strA.getBytes("utf-8")));
            String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 2);
            if (!TextUtils.isEmpty(strEncodeToString) && strEncodeToString.length() > MAX_CLIENT_SAVE_LENGTH) {
                o.d(TAG, "sync  strApps lenght too large");
                clearData();
                return null;
            }
            o.d(TAG, "sync  strApps: " + strEncodeToString);
            this.mSharePreferenceManager.a(generateStrByType(), strEncodeToString);
            return appStr;
        } catch (Exception e) {
            o.d(TAG, o.a(e));
            clearData();
            return null;
        }
    }

    protected void clearData() {
        synchronized (sAppLock) {
            this.mAppDatas.clear();
            this.mSharePreferenceManager.c(generateStrByType());
        }
    }

    public boolean isEmpty() {
        Set<T> set = this.mAppDatas;
        return set == null || set.size() == 0;
    }
}
