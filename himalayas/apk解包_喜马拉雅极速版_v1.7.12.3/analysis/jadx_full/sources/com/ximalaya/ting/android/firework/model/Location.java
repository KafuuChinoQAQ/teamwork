package com.ximalaya.ting.android.firework.model;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.firework.b;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Location extends Model {
    private static boolean changed = false;
    private static long date = getOneDayOriginTime();
    private String dayCount;
    public long intervalMilliSeconds;
    private long lastShowTime;
    public int limitCount;
    public int locationId;
    public String name;
    public List<Integer> planIds;
    private int showCount;
    public String value;

    public int getShowCount() {
        return this.showCount;
    }

    public void setShowCount(int i) {
        changed = true;
        this.showCount = i;
        this.dayCount = date + Constants.COLON_SEPARATOR + i;
    }

    public long getLastShowTime() {
        return this.lastShowTime;
    }

    public void setLastShowTime(long j) {
        changed = true;
        this.lastShowTime = j;
    }

    public void update(Location location) {
        if (location == null) {
            return;
        }
        this.intervalMilliSeconds = location.intervalMilliSeconds;
        this.name = location.name;
        this.limitCount = location.limitCount;
        this.planIds = location.planIds;
        this.locationId = location.locationId;
    }

    public long getIntervalMilliSeconds() {
        return this.intervalMilliSeconds;
    }

    public int getLocationId() {
        return this.locationId;
    }

    public static synchronized void initDayShowCount(List<Location> list) {
        if (list != null) {
            if (list.size() > 0) {
                for (Location location : list) {
                    if (TextUtils.isEmpty(location.dayCount)) {
                        location.showCount = 0;
                    } else {
                        String[] strArrSplit = location.dayCount.split(Constants.COLON_SEPARATOR);
                        if (strArrSplit.length != 2) {
                            location.showCount = 0;
                        } else {
                            try {
                                if (Long.valueOf(strArrSplit[0]).longValue() != date) {
                                    location.showCount = 0;
                                } else {
                                    location.showCount = Integer.valueOf(strArrSplit[1]).intValue();
                                }
                            } catch (Exception unused) {
                                location.showCount = 0;
                            }
                        }
                    }
                    location.dayCount = date + Constants.COLON_SEPARATOR + location.showCount;
                }
            }
        }
    }

    public static boolean isChanged() {
        return changed;
    }

    public static void setChanged(boolean z) {
        changed = z;
    }

    @Override // com.ximalaya.ting.android.firework.model.Model
    public boolean inLimit(long j) {
        if (getLastShowTime() > 0 && getLastShowTime() + this.intervalMilliSeconds > j) {
            b.HU().a("f_location", null, null, null, null, null, false, "14", "page interval limit: curr: " + j + " last: " + getLastShowTime(), this);
            return false;
        }
        int i = this.limitCount;
        if (i <= 0) {
            return true;
        }
        long j2 = date;
        if (j > j2 + 86400000) {
            date = getOneDayOriginTime();
            setShowCount(0);
            return true;
        }
        if (j >= j2 && j <= j2 + 86400000) {
            if (this.showCount < i) {
                return true;
            }
            b.HU().a("f_location", null, null, null, null, null, false, "14", "page count limit: show: " + this.showCount, this);
            return false;
        }
        b.HU().a("f_location", null, null, null, null, null, false, "14", "time error : curr: " + j + " this day: " + date, this);
        return false;
    }
}
