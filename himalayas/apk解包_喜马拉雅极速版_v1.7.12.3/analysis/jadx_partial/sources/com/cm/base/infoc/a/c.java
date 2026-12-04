package com.cm.base.infoc.a;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public SecureRandom aKx;
    public com.cm.base.infoc.a.a aKy;
    public GeneralSecurityException aKz;

    /* synthetic */ c(byte b2) {
        this();
    }

    public static class a {
        private static final c aKA = new c(0);
    }

    private c() {
        this.aKz = null;
        this.aKx = new SecureRandom();
        try {
            this.aKy = com.cm.base.infoc.a.a.wV();
        } catch (GeneralSecurityException e) {
            this.aKz = e;
        }
    }
}
