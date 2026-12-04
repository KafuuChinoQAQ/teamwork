package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class c {
    public static int ac(Object obj) {
        return ((PlaybackState) obj).getState();
    }

    public static long ad(Object obj) {
        return ((PlaybackState) obj).getPosition();
    }

    public static long ae(Object obj) {
        return ((PlaybackState) obj).getBufferedPosition();
    }

    public static float af(Object obj) {
        return ((PlaybackState) obj).getPlaybackSpeed();
    }

    public static long ag(Object obj) {
        return ((PlaybackState) obj).getActions();
    }

    public static CharSequence ah(Object obj) {
        return ((PlaybackState) obj).getErrorMessage();
    }

    public static long ai(Object obj) {
        return ((PlaybackState) obj).getLastPositionUpdateTime();
    }

    public static List<Object> aj(Object obj) {
        return ((PlaybackState) obj).getCustomActions();
    }

    public static long ak(Object obj) {
        return ((PlaybackState) obj).getActiveQueueItemId();
    }

    static final class a {
        public static String al(Object obj) {
            return ((PlaybackState.CustomAction) obj).getAction();
        }

        public static CharSequence am(Object obj) {
            return ((PlaybackState.CustomAction) obj).getName();
        }

        public static int an(Object obj) {
            return ((PlaybackState.CustomAction) obj).getIcon();
        }

        public static Bundle D(Object obj) {
            return ((PlaybackState.CustomAction) obj).getExtras();
        }
    }
}
