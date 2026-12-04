package com.bytedance.embedapplog;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface IOaidObserver {
    @AnyThread
    void onOaidLoaded(@NonNull Oaid oaid);

    public static final class Oaid {

        @Nullable
        public final String id;

        public Oaid(@Nullable String str) {
            this.id = str;
        }
    }
}
