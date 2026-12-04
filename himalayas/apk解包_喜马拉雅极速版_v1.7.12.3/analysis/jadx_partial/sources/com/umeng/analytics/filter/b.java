package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: loaded from: classes.dex */
public class b extends EventList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f3906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f3907b;

    public b(String str, String str2) {
        super(str, str2);
        this.f3907b = new Object();
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zA;
        if (TextUtils.isEmpty(this.mEventList)) {
            return true;
        }
        synchronized (this.f3907b) {
            if (this.f3906a == null) {
                this.f3906a = new d(true, this.mEventList);
            }
            zA = this.f3906a.a(str);
        }
        return zA;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z) {
        AnalyticsConfig.CLEAR_EKV_WL = z;
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f3907b) {
            this.f3906a = null;
            this.f3906a = new d(true, this.mEventList);
        }
    }
}
