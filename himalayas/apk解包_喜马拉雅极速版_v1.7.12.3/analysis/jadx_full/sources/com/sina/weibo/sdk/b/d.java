package com.sina.weibo.sdk.b;

import android.annotation.TargetApi;
import android.media.MediaMetadataRetriever;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d {
    @TargetApi(10)
    public static long cI(String str) {
        if (!new File(str).exists()) {
            return 0L;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            return 0L;
        }
    }
}
