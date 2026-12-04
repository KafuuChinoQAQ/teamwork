package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hg;

/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f4430a = new int[hg.values().length];

    static {
        try {
            f4430a[hg.Registration.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f4430a[hg.UnRegistration.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f4430a[hg.Subscription.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f4430a[hg.UnSubscription.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f4430a[hg.SendMessage.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f4430a[hg.AckMessage.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f4430a[hg.SetConfig.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f4430a[hg.ReportFeedback.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f4430a[hg.Notification.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f4430a[hg.Command.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
