package com.ximalaya.ting.android.configurecenter.base;

import android.content.Context;
import com.ximalaya.ting.android.configurecenter.a.c;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IConfigureCenter extends IQuery {

    public interface AsyncConfigCallback {
        void onData(String str, String str2, Object obj);
    }

    public interface ConfigFetchCallback {
        void onRequestError();

        void onUpdateSuccess();
    }

    /* JADX INFO: loaded from: classes.dex */
    public @interface Environment {
        public static final int ENVIRONMENT_ON_LINE = 1;
        public static final int ENVIRONMENT_TEST = 4;
    }

    String getAbTestCookie(Context context);

    @Environment
    int getEnvironment();

    String getXABTestBucketIds(Context context);

    void handlePushInfo(Context context, String str) throws c;

    IConfigureCenter init(Context context, ICreateSignature iCreateSignature);

    void registerConfigFetchCallback(ConfigFetchCallback configFetchCallback);

    void removeAsyncConfigCallback(AsyncConfigCallback asyncConfigCallback);

    void removeConfigSettings(Context context);

    void saveAbTestCookie(Context context, List<String> list);

    void saveAbTestCookie(Context context, Map<String, String> map);

    void setEnvironment(@Environment int i);

    void switchEnvironment(Context context, @Environment int i);

    void unRegisterConfigFetchCallback(ConfigFetchCallback configFetchCallback);

    void update(Context context, String... strArr) throws c;
}
