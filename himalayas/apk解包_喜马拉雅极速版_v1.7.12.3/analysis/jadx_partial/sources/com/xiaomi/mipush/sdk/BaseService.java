package com.xiaomi.mipush.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f4405a;

    public static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<BaseService> f4406a;

        public a(WeakReference<BaseService> weakReference) {
            this.f4406a = weakReference;
        }

        public void a() {
            if (hasMessages(CommonCode.StatusCode.API_CLIENT_EXPIRED)) {
                removeMessages(CommonCode.StatusCode.API_CLIENT_EXPIRED);
            }
            sendEmptyMessageDelayed(CommonCode.StatusCode.API_CLIENT_EXPIRED, 1000L);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<BaseService> weakReference;
            BaseService baseService;
            if (message.what != 1001 || (weakReference = this.f4406a) == null || (baseService = weakReference.get()) == null) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.c("TimeoutHandler" + baseService.toString() + "  kill self");
            if (!baseService.mo31a()) {
                baseService.stopSelf();
            } else {
                com.xiaomi.channel.commonutils.logger.b.c("TimeoutHandler has job");
                sendEmptyMessageDelayed(CommonCode.StatusCode.API_CLIENT_EXPIRED, 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo31a();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        if (this.f4405a == null) {
            this.f4405a = new a(new WeakReference(this));
        }
        this.f4405a.a();
    }
}
