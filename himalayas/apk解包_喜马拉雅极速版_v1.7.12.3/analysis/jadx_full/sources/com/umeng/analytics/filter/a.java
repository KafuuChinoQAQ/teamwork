package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: loaded from: classes.dex */
public class a extends EventList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f3904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f3905b;

    public a(String str, String str2) {
        super(str, str2);
        this.f3905b = new Object();
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zA;
        if (TextUtils.isEmpty(this.mEventList)) {
            return false;
        }
        synchronized (this.f3905b) {
            if (this.f3904a == null) {
                this.f3904a = new d(false, this.mEventList);
            }
            zA = this.f3904a.a(str);
        }
        return zA;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z) {
        AnalyticsConfig.CLEAR_EKV_BL = z;
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f3905b) {
            this.f3904a = null;
            this.f3904a = new d(false, this.mEventList);
        }
    }
}
