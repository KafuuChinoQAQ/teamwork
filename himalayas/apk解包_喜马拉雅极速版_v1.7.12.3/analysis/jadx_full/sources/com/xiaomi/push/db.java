package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class db {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f4573a = new int[hg.values().length];

    static {
        try {
            f4573a[hg.Registration.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f4573a[hg.UnRegistration.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f4573a[hg.Subscription.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f4573a[hg.UnSubscription.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f4573a[hg.SendMessage.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f4573a[hg.AckMessage.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f4573a[hg.SetConfig.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f4573a[hg.ReportFeedback.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f4573a[hg.MultiConnectionBroadcast.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f4573a[hg.MultiConnectionResult.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f4573a[hg.Notification.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f4573a[hg.Command.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
