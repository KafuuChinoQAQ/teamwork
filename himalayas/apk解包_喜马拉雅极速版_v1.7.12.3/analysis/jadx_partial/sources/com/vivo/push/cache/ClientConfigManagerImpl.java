package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.util.o;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ClientConfigManagerImpl implements e {
    private static final Object SLOCK = new Object();
    private static final String TAG = "ClientConfigManager";
    private static volatile ClientConfigManagerImpl sClientConfigManagerImpl;
    private a mAppConfigSettings;
    private Context mContext;
    private f mPushConfigSettings;

    private ClientConfigManagerImpl(Context context) {
        this.mContext = context.getApplicationContext();
        this.mAppConfigSettings = new a(this.mContext);
        this.mPushConfigSettings = new f(this.mContext);
    }

    public static ClientConfigManagerImpl getInstance(Context context) {
        if (sClientConfigManagerImpl == null) {
            synchronized (SLOCK) {
                if (sClientConfigManagerImpl == null) {
                    sClientConfigManagerImpl = new ClientConfigManagerImpl(context);
                }
            }
        }
        return sClientConfigManagerImpl;
    }

    public boolean isEnablePush() {
        prepareAppConfig();
        com.vivo.push.model.a aVarC = this.mAppConfigSettings.c(this.mContext.getPackageName());
        if (aVarC != null) {
            return "1".equals(aVarC.b());
        }
        return true;
    }

    private void prepareAppConfig() {
        a aVar = this.mAppConfigSettings;
        if (aVar == null) {
            this.mAppConfigSettings = new a(this.mContext);
        } else {
            aVar.c();
        }
    }

    public void clearPush() {
        this.mAppConfigSettings.d();
    }

    @Override // com.vivo.push.cache.e
    public boolean isInBlackList(long j) {
        String strC = preparePushConfigSettings().c("BL");
        if (!TextUtils.isEmpty(strC)) {
            for (String str : strC.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                try {
                    if (!TextUtils.isEmpty(str) && Long.parseLong(str) == j) {
                        return true;
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }

    public int getNotifyStyle() {
        try {
            String strC = preparePushConfigSettings().c("DPL");
            if (!TextUtils.isEmpty(strC)) {
                try {
                    return Integer.parseInt(strC);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
        }
        return 0;
    }

    public boolean isCancleBroadcastReceiver() {
        int i;
        String strC = preparePushConfigSettings().c("PSM");
        if (TextUtils.isEmpty(strC)) {
            i = 0;
        } else {
            try {
                i = Integer.parseInt(strC);
            } catch (NumberFormatException e) {
                e.printStackTrace();
                i = 0;
            }
        }
        return (i & 4) != 0;
    }

    private f preparePushConfigSettings() {
        f fVar = this.mPushConfigSettings;
        if (fVar == null) {
            this.mPushConfigSettings = new f(this.mContext);
        } else {
            fVar.c();
        }
        return this.mPushConfigSettings;
    }

    @Override // com.vivo.push.cache.e
    public String getSuitTag() {
        return preparePushConfigSettings().c("CSPT");
    }

    public boolean isDebug() {
        this.mAppConfigSettings.c();
        return a.a(this.mAppConfigSettings.b());
    }

    public boolean isDebug(int i) {
        return a.a(i);
    }

    public String getValueByKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.mPushConfigSettings.c();
        return this.mPushConfigSettings.c(str);
    }

    public Set<Long> getWhiteLogList() {
        HashSet hashSet = new HashSet();
        String valueByKey = getValueByKey("WLL");
        if (!TextUtils.isEmpty(valueByKey)) {
            for (String str : valueByKey.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                try {
                    hashSet.add(Long.valueOf(Long.parseLong(str)));
                } catch (Exception unused) {
                }
            }
        }
        o.d(TAG, " initWhiteLogList " + hashSet);
        return hashSet;
    }
}
