package com.cmgame.x5fit;

import android.app.Application;
import android.util.Log;
import com.tencent.smtt.sdk.QbSdk;

/* JADX INFO: loaded from: classes.dex */
public class X5CmGameSdk {
    private static final String TAG = "cmgamesdk_X5CmGameSdk";
    public static Application mApplication = null;
    private static boolean mX5InitSuccess = false;

    public static void initX5Sdk(Application application) {
        Log.d(TAG, "X5CmGameSdk - initX5Sdk");
        mApplication = application;
        QbSdk.initX5Environment(application, new QbSdk.PreInitCallback() { // from class: com.cmgame.x5fit.X5CmGameSdk.1
            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onViewInitFinished(boolean z) {
                boolean unused = X5CmGameSdk.mX5InitSuccess = z;
                com.cmcm.cmgame.utils.c.mX5InitSuccess = z;
                Log.i(X5CmGameSdk.TAG, "initX5, onViewInitFinished => isX5: " + z);
            }

            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onCoreInitFinished() {
                Log.i(X5CmGameSdk.TAG, "initX5, onCoreInitFinished called");
            }
        });
        b.aH(application);
    }

    public static boolean getX5InitSuccess() {
        return mX5InitSuccess;
    }
}
