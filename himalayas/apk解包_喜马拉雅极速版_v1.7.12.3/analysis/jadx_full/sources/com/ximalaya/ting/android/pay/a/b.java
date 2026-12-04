package com.ximalaya.ting.android.pay.a;

import android.app.Activity;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.alipay.sdk.app.PayTask;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    Activity mActivity;

    public interface a {
        void onPayFinish(int i, String str);
    }

    public b(Activity activity) {
        this.mActivity = activity;
    }

    public void a(String str, final a aVar) {
        new AsyncTask<String, Void, com.ximalaya.ting.android.pay.a.a>() { // from class: com.ximalaya.ting.android.pay.a.b.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.pay.a.a doInBackground(String... strArr) {
                return new com.ximalaya.ting.android.pay.a.a(new PayTask(b.this.mActivity).pay(strArr[0], true));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(com.ximalaya.ting.android.pay.a.a aVar2) {
                if (aVar2 == null) {
                    return;
                }
                String result = aVar2.getResult();
                int i = -1;
                if (!TextUtils.isEmpty(result) && result.contains("&success=\"true\"&") && TextUtils.equals(aVar2.apV(), "9000")) {
                    i = 0;
                } else if (TextUtils.equals(aVar2.apV(), "6001")) {
                    i = -2;
                } else {
                    TextUtils.equals(aVar2.apV(), "8000");
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.onPayFinish(i, aVar2.apW());
                }
            }
        }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
    }
}
