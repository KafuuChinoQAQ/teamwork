package com.ximalaya.ting.android.loginservice;

import android.os.Handler;
import com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class ExecutorDeliveryM {
    private final Executor mResponsePoster;

    public ExecutorDeliveryM(final Handler handler) {
        this.mResponsePoster = new Executor() { // from class: com.ximalaya.ting.android.loginservice.ExecutorDeliveryM.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public <T> void postSuccess(IDataCallBackUseLogin<T> iDataCallBackUseLogin, T t) {
        this.mResponsePoster.execute(new ResponseDeliveryRunnable(0, t, iDataCallBackUseLogin));
    }

    public <T> void postError(int i, String str, IDataCallBackUseLogin<T> iDataCallBackUseLogin) {
        this.mResponsePoster.execute(new ResponseDeliveryRunnable(1, i, str, null, iDataCallBackUseLogin));
    }

    private class ResponseDeliveryRunnable<T> implements Runnable {
        private IDataCallBackUseLogin<T> callback;
        private int code;
        private String message;
        private int postCode;
        private T t;

        public ResponseDeliveryRunnable(int i, int i2, String str, T t, IDataCallBackUseLogin<T> iDataCallBackUseLogin) {
            this.postCode = i;
            this.code = i2;
            this.message = str;
            this.callback = iDataCallBackUseLogin;
            this.t = t;
        }

        public ResponseDeliveryRunnable(int i, T t, IDataCallBackUseLogin<T> iDataCallBackUseLogin) {
            this.postCode = i;
            this.callback = iDataCallBackUseLogin;
            this.t = t;
        }

        @Override // java.lang.Runnable
        public void run() {
            IDataCallBackUseLogin<T> iDataCallBackUseLogin = this.callback;
            if (iDataCallBackUseLogin == null) {
                return;
            }
            int i = this.postCode;
            if (i == 0) {
                iDataCallBackUseLogin.onSuccess(this.t);
            } else if (i == 1) {
                iDataCallBackUseLogin.onError(this.code, this.message);
            }
        }
    }
}
