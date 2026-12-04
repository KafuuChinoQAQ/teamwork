package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hg;

/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f4434a = new int[hg.values().length];

    static {
        try {
            f4434a[hg.SendMessage.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f4434a[hg.Registration.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f4434a[hg.UnRegistration.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f4434a[hg.Subscription.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f4434a[hg.UnSubscription.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f4434a[hg.Command.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f4434a[hg.Notification.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
