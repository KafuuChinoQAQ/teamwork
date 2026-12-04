package com.tencent.mm.opensdk.diffdev.a;

import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public enum g {
    UUID_EXPIRED(TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER),
    UUID_CANCELED(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR),
    UUID_SCANED(TbsListener.ErrorCode.INFO_DISABLE_X5),
    UUID_CONFIRM(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS),
    UUID_KEEP_CONNECT(TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH),
    UUID_ERROR(500);

    private int code;

    g(int i) {
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "UUIDStatusCode:" + this.code;
    }
}
