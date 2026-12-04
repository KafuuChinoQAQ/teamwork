package android.support.v4.media;

import android.media.MediaDescription;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
class e extends d {
    public static Uri Q(Object obj) {
        return ((MediaDescription) obj).getMediaUri();
    }

    static class a extends d.a {
        public static void b(Object obj, Uri uri) {
            ((MediaDescription.Builder) obj).setMediaUri(uri);
        }
    }
}
