package android.support.v4.media.session;

import android.media.session.MediaSession;

/* JADX INFO: loaded from: classes.dex */
class b {
    public static Object Y(Object obj) {
        if (obj instanceof MediaSession.Token) {
            return obj;
        }
        throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
    }

    static class a {
        public static Object G(Object obj) {
            return ((MediaSession.QueueItem) obj).getDescription();
        }

        public static long Z(Object obj) {
            return ((MediaSession.QueueItem) obj).getQueueId();
        }
    }
}
