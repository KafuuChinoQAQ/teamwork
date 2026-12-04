package com.ximalaya.ting.android.opensdk.player.simplePlayer.a;

/* JADX INFO: loaded from: classes2.dex */
public enum b {
    INS;

    public enum a {
        MEDIA_TYPE_DEFAULT,
        MEDIA_TYPE_ELSE
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.opensdk.player.simplePlayer.a.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] cPR = new int[a.values().length];

        static {
            try {
                cPR[a.MEDIA_TYPE_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public final com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a a(a aVar) {
        int i = AnonymousClass1.cPR[aVar.ordinal()];
        return new c();
    }

    public final com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aov() {
        return a(a.MEDIA_TYPE_DEFAULT);
    }
}
