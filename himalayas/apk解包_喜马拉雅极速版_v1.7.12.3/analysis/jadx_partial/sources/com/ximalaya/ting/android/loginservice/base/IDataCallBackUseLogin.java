package com.ximalaya.ting.android.loginservice.base;

/* JADX INFO: loaded from: classes2.dex */
public interface IDataCallBackUseLogin<T> {
    void onError(int i, String str);

    void onSuccess(T t);
}
