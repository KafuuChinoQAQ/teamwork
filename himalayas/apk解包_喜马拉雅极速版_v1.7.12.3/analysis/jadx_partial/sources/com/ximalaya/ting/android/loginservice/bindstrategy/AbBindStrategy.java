package com.ximalaya.ting.android.loginservice.bindstrategy;

import android.app.Activity;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbBindStrategy implements IBindCallBack {
    private IBindCallBack mBindCallBack;

    public abstract void getBindKey(Activity activity, IBindCallBack iBindCallBack);

    public void bind(Activity activity, IBindCallBack iBindCallBack) {
        if ((activity == null || activity.isFinishing()) && iBindCallBack != null) {
            iBindCallBack.onBindError(BindFailMsg.createBindFailMsgByCode(1));
        } else {
            this.mBindCallBack = iBindCallBack;
            getBindKey(activity, iBindCallBack);
        }
    }

    @Override // com.ximalaya.ting.android.loginservice.bindstrategy.IBindCallBack
    public void onBindInfoCallBack(Map<String, String> map) {
        IBindCallBack iBindCallBack = this.mBindCallBack;
        if (iBindCallBack != null) {
            iBindCallBack.onBindInfoCallBack(map);
        }
        this.mBindCallBack = null;
    }

    @Override // com.ximalaya.ting.android.loginservice.bindstrategy.IBindCallBack
    public void onBindError(BindFailMsg bindFailMsg) {
        IBindCallBack iBindCallBack = this.mBindCallBack;
        if (iBindCallBack != null) {
            iBindCallBack.onBindError(bindFailMsg);
        }
        this.mBindCallBack = null;
    }
}
