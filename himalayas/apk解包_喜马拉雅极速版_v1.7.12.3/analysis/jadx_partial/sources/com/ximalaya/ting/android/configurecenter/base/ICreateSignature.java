package com.ximalaya.ting.android.configurecenter.base;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ICreateSignature {
    String createSignature(Map<String, String> map);

    Map<String, String> getCommonSignatureElement();

    Map<String, String> getRequestHeader();

    Map<String, String> getRequestParams();
}
