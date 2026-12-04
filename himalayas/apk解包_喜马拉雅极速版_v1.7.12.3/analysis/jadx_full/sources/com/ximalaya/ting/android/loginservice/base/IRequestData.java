package com.ximalaya.ting.android.loginservice.base;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IRequestData {
    String get(String str, Map<String, String> map) throws LoginException;

    Context getContext();

    String postByJson(String str, Map<String, String> map) throws LoginException;
}
