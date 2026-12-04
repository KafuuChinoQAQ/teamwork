package com.ximalaya.ting.android.loginservice.base;

import com.ximalaya.ting.android.loginservice.loginstrategy.AbLoginStrategy;

/* JADX INFO: loaded from: classes2.dex */
public interface IThirdLoginStrategyFactory {
    AbLoginStrategy getLoginStrategyByType(int i);
}
