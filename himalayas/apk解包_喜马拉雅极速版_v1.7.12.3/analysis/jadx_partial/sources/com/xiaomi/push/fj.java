package com.xiaomi.push;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class fj extends ff {
    public fj() {
        a("PING", (String) null);
        a(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        a(0);
    }

    @Override // com.xiaomi.push.ff
    /* JADX INFO: renamed from: a */
    ByteBuffer mo293a(ByteBuffer byteBuffer) {
        return a().length == 0 ? byteBuffer : super.mo293a(byteBuffer);
    }

    @Override // com.xiaomi.push.ff
    public int c() {
        if (a().length == 0) {
            return 0;
        }
        return super.c();
    }
}
