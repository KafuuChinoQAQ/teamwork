package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: android.support.v4.media.a$a, reason: collision with other inner class name */
    interface InterfaceC0019a {
        void onConnected();

        void onConnectionFailed();

        void onConnectionSuspended();
    }

    interface d {
        void onChildrenLoaded(String str, List<?> list);

        void onError(String str);
    }

    public static Object a(InterfaceC0019a interfaceC0019a) {
        return new b(interfaceC0019a);
    }

    public static Object a(Context context, ComponentName componentName, Object obj, Bundle bundle) {
        return new MediaBrowser(context, componentName, (MediaBrowser.ConnectionCallback) obj, bundle);
    }

    public static void B(Object obj) {
        ((MediaBrowser) obj).connect();
    }

    public static void C(Object obj) {
        ((MediaBrowser) obj).disconnect();
    }

    public static Bundle D(Object obj) {
        return ((MediaBrowser) obj).getExtras();
    }

    public static Object E(Object obj) {
        return ((MediaBrowser) obj).getSessionToken();
    }

    public static Object a(d dVar) {
        return new e(dVar);
    }

    static class b<T extends InterfaceC0019a> extends MediaBrowser.ConnectionCallback {
        protected final T It;

        public b(T t) {
            this.It = t;
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnected() {
            this.It.onConnected();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnectionSuspended() {
            this.It.onConnectionSuspended();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnectionFailed() {
            this.It.onConnectionFailed();
        }
    }

    static class e<T extends d> extends MediaBrowser.SubscriptionCallback {
        protected final T Iu;

        public e(T t) {
            this.Iu = t;
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list) {
            this.Iu.onChildrenLoaded(str, list);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onError(String str) {
            this.Iu.onError(str);
        }
    }

    static class c {
        public static int F(Object obj) {
            return ((MediaBrowser.MediaItem) obj).getFlags();
        }

        public static Object G(Object obj) {
            return ((MediaBrowser.MediaItem) obj).getDescription();
        }
    }
}
