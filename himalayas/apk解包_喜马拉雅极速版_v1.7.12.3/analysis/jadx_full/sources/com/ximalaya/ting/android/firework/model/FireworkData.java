package com.ximalaya.ting.android.firework.model;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.n;
import com.google.gson.p;
import com.umeng.analytics.pro.b;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.firework.a.c;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FireworkData extends Model {
    public static final long GLOBAL_INTERVAL = 1800000;
    public static final long ONE_DAY = 86400000;
    private static boolean changed = false;
    private String dayCount;
    public int limitCount;
    public List<Location> locations;
    public String msg;
    public List<NativeDialog> natives;
    public List<Plan> plans;
    public int ret;
    private int showCount;
    public String signature;
    private static long date = getOneDayOriginTime();
    private static final long MAX_KEEP_SHOW_INFO_TIME = 7776000000L;
    private static long resAndDestPageIntervals = MAX_KEEP_SHOW_INFO_TIME;
    public long intervalMilliseconds = GLOBAL_INTERVAL;
    public long resourceIntervals = MAX_KEEP_SHOW_INFO_TIME;
    private long lastPopupTime = 0;

    public static FireworkData parseData(String str, c cVar) {
        FireworkData fireworkData;
        n nVarZc;
        if (TextUtils.isEmpty(str) || (fireworkData = (FireworkData) new Gson().fromJson(str, FireworkData.class)) == null || (nVarZc = new p().bX(str).zc()) == null) {
            return null;
        }
        String string = nVarZc.bU("plans").zd().toString();
        String string2 = nVarZc.bU(b.A).zd().toString();
        String string3 = fireworkData.natives != null ? nVarZc.bU("natives").zd().toString() : null;
        HashMap map = new HashMap();
        map.put("limitCount", fireworkData.limitCount + "");
        map.put("intervalMilliseconds", fireworkData.intervalMilliseconds + "");
        map.put("plans", string);
        map.put(b.A, string2);
        if (string3 != null) {
            map.put("natives", string3);
        }
        if (nVarZc.has("resourceIntervals")) {
            map.put("resourceIntervals", fireworkData.resourceIntervals + "");
        }
        long j = fireworkData.resourceIntervals;
        if (j >= GLOBAL_INTERVAL) {
            resAndDestPageIntervals = j;
        } else {
            resAndDestPageIntervals = MAX_KEEP_SHOW_INFO_TIME;
        }
        if (cVar.u(map).equals(fireworkData.signature)) {
            return fireworkData;
        }
        return null;
    }

    public static boolean isChanged() {
        return changed;
    }

    public static void setChanged(boolean z) {
        changed = z;
    }

    public int getShowCount() {
        return this.showCount;
    }

    public long getLastPopupTime() {
        return this.lastPopupTime;
    }

    public long getIntervalMilliseconds() {
        return this.intervalMilliseconds;
    }

    public void setShowCount(int i) {
        changed = true;
        this.showCount = i;
        this.dayCount = date + Constants.COLON_SEPARATOR + i;
    }

    public void copy(FireworkData fireworkData) {
        this.plans = fireworkData.plans;
        this.locations = fireworkData.locations;
        this.limitCount = fireworkData.limitCount;
        this.intervalMilliseconds = fireworkData.intervalMilliseconds;
    }

    public void setLastPopupTime(long j) {
        changed = true;
        this.lastPopupTime = j;
    }

    public void initDayShowCount() {
        if (TextUtils.isEmpty(this.dayCount)) {
            this.showCount = 0;
        } else {
            String[] strArrSplit = this.dayCount.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length != 2) {
                this.showCount = 0;
            } else {
                try {
                    if (Long.valueOf(strArrSplit[0]).longValue() != date) {
                        this.showCount = 0;
                    } else {
                        this.showCount = Integer.valueOf(strArrSplit[1]).intValue();
                    }
                } catch (Exception unused) {
                    this.showCount = 0;
                }
            }
        }
        this.dayCount = date + Constants.COLON_SEPARATOR + this.showCount;
    }

    public boolean inTimeLimit(long j) {
        if (this.intervalMilliseconds <= 0) {
            this.intervalMilliseconds = GLOBAL_INTERVAL;
        }
        return this.lastPopupTime + this.intervalMilliseconds <= j;
    }

    @Override // com.ximalaya.ting.android.firework.model.Model
    public boolean inLimit(long j) {
        if (this.intervalMilliseconds <= 0) {
            this.intervalMilliseconds = GLOBAL_INTERVAL;
        }
        if (this.lastPopupTime + this.intervalMilliseconds > j) {
            return false;
        }
        int i = this.limitCount;
        if (i <= 0) {
            return true;
        }
        long j2 = date;
        if (j <= j2 + 86400000) {
            return j >= j2 && j <= j2 + 86400000 && this.showCount < i;
        }
        date = getOneDayOriginTime();
        setShowCount(0);
        return true;
    }

    public static long getResAndDestPageIntervals() {
        return resAndDestPageIntervals;
    }

    public static boolean inResAndDestPageLimit(long j, AdShowInfo adShowInfo) {
        return adShowInfo != null && j - adShowInfo.showTime >= resAndDestPageIntervals;
    }
}
