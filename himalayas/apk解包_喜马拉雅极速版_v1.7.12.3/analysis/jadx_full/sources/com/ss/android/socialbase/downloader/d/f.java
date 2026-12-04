package com.ss.android.socialbase.downloader.d;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* JADX INFO: loaded from: classes.dex */
public class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3272b;

    public f(long j, long j2) {
        super(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, String.format("space is not enough required space is : %s but recommendSize space is :%s", String.valueOf(j2), String.valueOf(j)));
        this.f3271a = j;
        this.f3272b = j2;
    }
}
