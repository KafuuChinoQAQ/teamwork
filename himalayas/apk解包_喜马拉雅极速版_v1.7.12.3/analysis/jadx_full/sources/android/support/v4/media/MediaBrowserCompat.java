package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MediaBrowserCompat {
    static final boolean DEBUG = Log.isLoggable("MediaBrowserCompat", 3);
    private final e HS;

    public static abstract class c {
        public void a(String str, Bundle bundle, Bundle bundle2) {
        }

        public void b(String str, Bundle bundle, Bundle bundle2) {
        }

        public void c(String str, Bundle bundle, Bundle bundle2) {
        }
    }

    public static abstract class d {
        public void a(MediaItem mediaItem) {
        }

        public void onError(String str) {
        }
    }

    interface e {
        void connect();

        void disconnect();

        MediaSessionCompat.Token gJ();
    }

    interface j {
        void a(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);

        void a(Messenger messenger, String str, List list, Bundle bundle);

        void c(Messenger messenger);
    }

    public static abstract class k {
        public void a(String str, Bundle bundle, List<MediaItem> list) {
        }

        public void onError(String str, Bundle bundle) {
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, b bVar, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.HS = new h(context, componentName, bVar, bundle);
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            this.HS = new g(context, componentName, bVar, bundle);
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.HS = new f(context, componentName, bVar, bundle);
        } else {
            this.HS = new i(context, componentName, bVar, bundle);
        }
    }

    public void connect() {
        this.HS.connect();
    }

    public void disconnect() {
        this.HS.disconnect();
    }

    public MediaSessionCompat.Token gJ() {
        return this.HS.gJ();
    }

    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new Parcelable.Creator<MediaItem>() { // from class: android.support.v4.media.MediaBrowserCompat.MediaItem.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: br, reason: merged with bridge method [inline-methods] */
            public MediaItem[] newArray(int i) {
                return new MediaItem[i];
            }
        };
        private final MediaDescriptionCompat mDescription;
        private final int mFlags;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public static MediaItem A(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            return new MediaItem(MediaDescriptionCompat.I(android.support.v4.media.a.c.G(obj)), android.support.v4.media.a.c.F(obj));
        }

        public static List<MediaItem> j(List<?> list) {
            if (list == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(A(it.next()));
            }
            return arrayList;
        }

        public MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(mediaDescriptionCompat.getMediaId())) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.mFlags = i;
            this.mDescription = mediaDescriptionCompat;
        }

        MediaItem(Parcel parcel) {
            this.mFlags = parcel.readInt();
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mFlags);
            this.mDescription.writeToParcel(parcel, i);
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.mFlags + ", mDescription=" + this.mDescription + '}';
        }
    }

    public static class b {
        final Object HV;
        a HW;

        interface a {
            void onConnected();

            void onConnectionFailed();

            void onConnectionSuspended();
        }

        public void onConnected() {
        }

        public void onConnectionFailed() {
        }

        public void onConnectionSuspended() {
        }

        public b() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.HV = android.support.v4.media.a.a(new C0018b());
            } else {
                this.HV = null;
            }
        }

        void a(a aVar) {
            this.HW = aVar;
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$b$b, reason: collision with other inner class name */
        private class C0018b implements android.support.v4.media.a.InterfaceC0019a {
            C0018b() {
            }

            @Override // android.support.v4.media.a.InterfaceC0019a
            public void onConnected() {
                if (b.this.HW != null) {
                    b.this.HW.onConnected();
                }
                b.this.onConnected();
            }

            @Override // android.support.v4.media.a.InterfaceC0019a
            public void onConnectionSuspended() {
                if (b.this.HW != null) {
                    b.this.HW.onConnectionSuspended();
                }
                b.this.onConnectionSuspended();
            }

            @Override // android.support.v4.media.a.InterfaceC0019a
            public void onConnectionFailed() {
                if (b.this.HW != null) {
                    b.this.HW.onConnectionFailed();
                }
                b.this.onConnectionFailed();
            }
        }
    }

    public static abstract class n {
        private final IBinder AY = new Binder();
        private final Object Iq;
        WeakReference<m> Ir;

        public void onChildrenLoaded(String str, List<MediaItem> list) {
        }

        public void onChildrenLoaded(String str, List<MediaItem> list, Bundle bundle) {
        }

        public void onError(String str) {
        }

        public void onError(String str, Bundle bundle) {
        }

        public n() {
            if (Build.VERSION.SDK_INT >= 26) {
                this.Iq = android.support.v4.media.b.a(new b());
            } else if (Build.VERSION.SDK_INT >= 21) {
                this.Iq = android.support.v4.media.a.a(new a());
            } else {
                this.Iq = null;
            }
        }

        private class a implements android.support.v4.media.a.d {
            a() {
            }

            @Override // android.support.v4.media.a.d
            public void onChildrenLoaded(String str, List<?> list) {
                m mVar = n.this.Ir == null ? null : n.this.Ir.get();
                if (mVar == null) {
                    n.this.onChildrenLoaded(str, MediaItem.j(list));
                    return;
                }
                List<MediaItem> listJ = MediaItem.j(list);
                List<n> listGM = mVar.gM();
                List<Bundle> listGL = mVar.gL();
                for (int i = 0; i < listGM.size(); i++) {
                    Bundle bundle = listGL.get(i);
                    if (bundle == null) {
                        n.this.onChildrenLoaded(str, listJ);
                    } else {
                        n.this.onChildrenLoaded(str, a(listJ, bundle), bundle);
                    }
                }
            }

            @Override // android.support.v4.media.a.d
            public void onError(String str) {
                n.this.onError(str);
            }

            List<MediaItem> a(List<MediaItem> list, Bundle bundle) {
                if (list == null) {
                    return null;
                }
                int i = bundle.getInt("android.media.browse.extra.PAGE", -1);
                int i2 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                if (i == -1 && i2 == -1) {
                    return list;
                }
                int i3 = i2 * i;
                int size = i3 + i2;
                if (i < 0 || i2 < 1 || i3 >= list.size()) {
                    return Collections.EMPTY_LIST;
                }
                if (size > list.size()) {
                    size = list.size();
                }
                return list.subList(i3, size);
            }
        }

        private class b extends a implements android.support.v4.media.b.a {
            b() {
                super();
            }

            @Override // android.support.v4.media.b.a
            public void onChildrenLoaded(String str, List<?> list, Bundle bundle) {
                n.this.onChildrenLoaded(str, MediaItem.j(list), bundle);
            }

            @Override // android.support.v4.media.b.a
            public void onError(String str, Bundle bundle) {
                n.this.onError(str, bundle);
            }
        }
    }

    static class i implements e, j {
        final Bundle HZ;
        l Id;
        Messenger Ie;
        private MediaSessionCompat.Token If;
        final ComponentName Ig;
        final b Ih;
        a Ii;
        private String Ij;
        final Context mContext;
        private Bundle mExtras;
        final a Ia = new a(this);
        private final android.support.v4.f.a<String, m> Ib = new android.support.v4.f.a<>();
        int mE = 1;

        public i(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            if (context == null) {
                throw new IllegalArgumentException("context must not be null");
            }
            if (componentName == null) {
                throw new IllegalArgumentException("service component must not be null");
            }
            if (bVar == null) {
                throw new IllegalArgumentException("connection callback must not be null");
            }
            this.mContext = context;
            this.Ig = componentName;
            this.Ih = bVar;
            this.HZ = bundle == null ? null : new Bundle(bundle);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.e
        public void connect() {
            int i = this.mE;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("connect() called while neigther disconnecting nor disconnected (state=" + bq(this.mE) + ")");
            }
            this.mE = 2;
            this.Ia.post(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.i.1
                @Override // java.lang.Runnable
                public void run() {
                    if (i.this.mE == 0) {
                        return;
                    }
                    i.this.mE = 2;
                    if (MediaBrowserCompat.DEBUG && i.this.Ii != null) {
                        throw new RuntimeException("mServiceConnection should be null. Instead it is " + i.this.Ii);
                    }
                    if (i.this.Id != null) {
                        throw new RuntimeException("mServiceBinderWrapper should be null. Instead it is " + i.this.Id);
                    }
                    if (i.this.Ie != null) {
                        throw new RuntimeException("mCallbacksMessenger should be null. Instead it is " + i.this.Ie);
                    }
                    Intent intent = new Intent("android.media.browse.MediaBrowserService");
                    intent.setComponent(i.this.Ig);
                    i iVar = i.this;
                    iVar.Ii = iVar.new a();
                    boolean zBindService = false;
                    try {
                        zBindService = i.this.mContext.bindService(intent, i.this.Ii, 1);
                    } catch (Exception unused) {
                        Log.e("MediaBrowserCompat", "Failed binding to service " + i.this.Ig);
                    }
                    if (!zBindService) {
                        i.this.gK();
                        i.this.Ih.onConnectionFailed();
                    }
                    if (MediaBrowserCompat.DEBUG) {
                        Log.d("MediaBrowserCompat", "connect...");
                        i.this.dump();
                    }
                }
            });
        }

        @Override // android.support.v4.media.MediaBrowserCompat.e
        public void disconnect() {
            this.mE = 0;
            this.Ia.post(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.i.2
                @Override // java.lang.Runnable
                public void run() {
                    if (i.this.Ie != null) {
                        try {
                            i.this.Id.d(i.this.Ie);
                        } catch (RemoteException unused) {
                            Log.w("MediaBrowserCompat", "RemoteException during connect for " + i.this.Ig);
                        }
                    }
                    int i = i.this.mE;
                    i.this.gK();
                    if (i != 0) {
                        i.this.mE = i;
                    }
                    if (MediaBrowserCompat.DEBUG) {
                        Log.d("MediaBrowserCompat", "disconnect...");
                        i.this.dump();
                    }
                }
            });
        }

        void gK() {
            a aVar = this.Ii;
            if (aVar != null) {
                this.mContext.unbindService(aVar);
            }
            this.mE = 1;
            this.Ii = null;
            this.Id = null;
            this.Ie = null;
            this.Ia.b(null);
            this.Ij = null;
            this.If = null;
        }

        public boolean isConnected() {
            return this.mE == 3;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.e
        public MediaSessionCompat.Token gJ() {
            if (!isConnected()) {
                throw new IllegalStateException("getSessionToken() called while not connected(state=" + this.mE + ")");
            }
            return this.If;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.j
        public void a(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
            if (a(messenger, "onConnect")) {
                if (this.mE != 2) {
                    Log.w("MediaBrowserCompat", "onConnect from service while mState=" + bq(this.mE) + "... ignoring");
                    return;
                }
                this.Ij = str;
                this.If = token;
                this.mExtras = bundle;
                this.mE = 3;
                if (MediaBrowserCompat.DEBUG) {
                    Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                    dump();
                }
                this.Ih.onConnected();
                try {
                    for (Map.Entry<String, m> entry : this.Ib.entrySet()) {
                        String key = entry.getKey();
                        m value = entry.getValue();
                        List<n> listGM = value.gM();
                        List<Bundle> listGL = value.gL();
                        for (int i = 0; i < listGM.size(); i++) {
                            this.Id.a(key, listGM.get(i).AY, listGL.get(i), this.Ie);
                        }
                    }
                } catch (RemoteException unused) {
                    Log.d("MediaBrowserCompat", "addSubscription failed with RemoteException.");
                }
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.j
        public void c(Messenger messenger) {
            Log.e("MediaBrowserCompat", "onConnectFailed for " + this.Ig);
            if (a(messenger, "onConnectFailed")) {
                if (this.mE != 2) {
                    Log.w("MediaBrowserCompat", "onConnect from service while mState=" + bq(this.mE) + "... ignoring");
                    return;
                }
                gK();
                this.Ih.onConnectionFailed();
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.j
        public void a(Messenger messenger, String str, List list, Bundle bundle) {
            if (a(messenger, "onLoadChildren")) {
                if (MediaBrowserCompat.DEBUG) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for " + this.Ig + " id=" + str);
                }
                m mVar = this.Ib.get(str);
                if (mVar == null) {
                    if (MediaBrowserCompat.DEBUG) {
                        Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                        return;
                    }
                    return;
                }
                n nVarC = mVar.c(this.mContext, bundle);
                if (nVarC != null) {
                    if (bundle == null) {
                        if (list == null) {
                            nVarC.onError(str);
                            return;
                        } else {
                            nVarC.onChildrenLoaded(str, list);
                            return;
                        }
                    }
                    if (list == null) {
                        nVarC.onError(str, bundle);
                    } else {
                        nVarC.onChildrenLoaded(str, list, bundle);
                    }
                }
            }
        }

        private static String bq(int i) {
            switch (i) {
                case 0:
                    return "CONNECT_STATE_DISCONNECTING";
                case 1:
                    return "CONNECT_STATE_DISCONNECTED";
                case 2:
                    return "CONNECT_STATE_CONNECTING";
                case 3:
                    return "CONNECT_STATE_CONNECTED";
                case 4:
                    return "CONNECT_STATE_SUSPENDED";
                default:
                    return "UNKNOWN/" + i;
            }
        }

        private boolean a(Messenger messenger, String str) {
            int i;
            if (this.Ie == messenger && (i = this.mE) != 0 && i != 1) {
                return true;
            }
            int i2 = this.mE;
            if (i2 == 0 || i2 == 1) {
                return false;
            }
            Log.i("MediaBrowserCompat", str + " for " + this.Ig + " with mCallbacksMessenger=" + this.Ie + " this=" + this);
            return false;
        }

        void dump() {
            Log.d("MediaBrowserCompat", "MediaBrowserCompat...");
            Log.d("MediaBrowserCompat", "  mServiceComponent=" + this.Ig);
            Log.d("MediaBrowserCompat", "  mCallback=" + this.Ih);
            Log.d("MediaBrowserCompat", "  mRootHints=" + this.HZ);
            Log.d("MediaBrowserCompat", "  mState=" + bq(this.mE));
            Log.d("MediaBrowserCompat", "  mServiceConnection=" + this.Ii);
            Log.d("MediaBrowserCompat", "  mServiceBinderWrapper=" + this.Id);
            Log.d("MediaBrowserCompat", "  mCallbacksMessenger=" + this.Ie);
            Log.d("MediaBrowserCompat", "  mRootId=" + this.Ij);
            Log.d("MediaBrowserCompat", "  mMediaSessionToken=" + this.If);
        }

        private class a implements ServiceConnection {
            a() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(final ComponentName componentName, final IBinder iBinder) {
                e(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.i.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MediaBrowserCompat.DEBUG) {
                            Log.d("MediaBrowserCompat", "MediaServiceConnection.onServiceConnected name=" + componentName + " binder=" + iBinder);
                            i.this.dump();
                        }
                        if (a.this.af("onServiceConnected")) {
                            i.this.Id = new l(iBinder, i.this.HZ);
                            i.this.Ie = new Messenger(i.this.Ia);
                            i.this.Ia.b(i.this.Ie);
                            i.this.mE = 2;
                            try {
                                if (MediaBrowserCompat.DEBUG) {
                                    Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                                    i.this.dump();
                                }
                                i.this.Id.a(i.this.mContext, i.this.Ie);
                            } catch (RemoteException unused) {
                                Log.w("MediaBrowserCompat", "RemoteException during connect for " + i.this.Ig);
                                if (MediaBrowserCompat.DEBUG) {
                                    Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                                    i.this.dump();
                                }
                            }
                        }
                    }
                });
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(final ComponentName componentName) {
                e(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.i.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MediaBrowserCompat.DEBUG) {
                            Log.d("MediaBrowserCompat", "MediaServiceConnection.onServiceDisconnected name=" + componentName + " this=" + this + " mServiceConnection=" + i.this.Ii);
                            i.this.dump();
                        }
                        if (a.this.af("onServiceDisconnected")) {
                            i.this.Id = null;
                            i.this.Ie = null;
                            i.this.Ia.b(null);
                            i.this.mE = 4;
                            i.this.Ih.onConnectionSuspended();
                        }
                    }
                });
            }

            private void e(Runnable runnable) {
                if (Thread.currentThread() == i.this.Ia.getLooper().getThread()) {
                    runnable.run();
                } else {
                    i.this.Ia.post(runnable);
                }
            }

            boolean af(String str) {
                if (i.this.Ii == this && i.this.mE != 0 && i.this.mE != 1) {
                    return true;
                }
                if (i.this.mE == 0 || i.this.mE == 1) {
                    return false;
                }
                Log.i("MediaBrowserCompat", str + " for " + i.this.Ig + " with mServiceConnection=" + i.this.Ii + " this=" + this);
                return false;
            }
        }
    }

    static class f implements b.a, e, j {
        protected final Object HY;
        protected final Bundle HZ;
        protected final a Ia = new a(this);
        private final android.support.v4.f.a<String, m> Ib = new android.support.v4.f.a<>();
        protected int Ic;
        protected l Id;
        protected Messenger Ie;
        private MediaSessionCompat.Token If;
        final Context mContext;

        @Override // android.support.v4.media.MediaBrowserCompat.j
        public void a(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.j
        public void c(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b.a
        public void onConnectionFailed() {
        }

        f(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            this.mContext = context;
            bundle = bundle == null ? new Bundle() : bundle;
            bundle.putInt("extra_client_version", 1);
            this.HZ = new Bundle(bundle);
            bVar.a(this);
            this.HY = android.support.v4.media.a.a(context, componentName, bVar.HV, this.HZ);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.e
        public void connect() {
            android.support.v4.media.a.B(this.HY);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.e
        public void disconnect() {
            Messenger messenger;
            l lVar = this.Id;
            if (lVar != null && (messenger = this.Ie) != null) {
                try {
                    lVar.f(messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            android.support.v4.media.a.C(this.HY);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.e
        public MediaSessionCompat.Token gJ() {
            if (this.If == null) {
                this.If = MediaSessionCompat.Token.X(android.support.v4.media.a.E(this.HY));
            }
            return this.If;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b.a
        public void onConnected() {
            Bundle bundleD = android.support.v4.media.a.D(this.HY);
            if (bundleD == null) {
                return;
            }
            this.Ic = bundleD.getInt("extra_service_version", 0);
            IBinder iBinderC = android.support.v4.app.f.c(bundleD, "extra_messenger");
            if (iBinderC != null) {
                this.Id = new l(iBinderC, this.HZ);
                this.Ie = new Messenger(this.Ia);
                this.Ia.b(this.Ie);
                try {
                    this.Id.e(this.Ie);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                }
            }
            IMediaSession iMediaSessionC = IMediaSession.Stub.c(android.support.v4.app.f.c(bundleD, "extra_session_binder"));
            if (iMediaSessionC != null) {
                this.If = MediaSessionCompat.Token.a(android.support.v4.media.a.E(this.HY), iMediaSessionC);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b.a
        public void onConnectionSuspended() {
            this.Id = null;
            this.Ie = null;
            this.If = null;
            this.Ia.b(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.j
        public void a(Messenger messenger, String str, List list, Bundle bundle) {
            if (this.Ie != messenger) {
                return;
            }
            m mVar = this.Ib.get(str);
            if (mVar == null) {
                if (MediaBrowserCompat.DEBUG) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                    return;
                }
                return;
            }
            n nVarC = mVar.c(this.mContext, bundle);
            if (nVarC != null) {
                if (bundle == null) {
                    if (list == null) {
                        nVarC.onError(str);
                        return;
                    } else {
                        nVarC.onChildrenLoaded(str, list);
                        return;
                    }
                }
                if (list == null) {
                    nVarC.onError(str, bundle);
                } else {
                    nVarC.onChildrenLoaded(str, list, bundle);
                }
            }
        }
    }

    static class g extends f {
        g(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    static class h extends g {
        h(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    private static class m {
        private final List<n> mg = new ArrayList();
        private final List<Bundle> Ip = new ArrayList();

        public List<Bundle> gL() {
            return this.Ip;
        }

        public List<n> gM() {
            return this.mg;
        }

        public n c(Context context, Bundle bundle) {
            if (bundle != null) {
                bundle.setClassLoader(context.getClassLoader());
            }
            for (int i = 0; i < this.Ip.size(); i++) {
                if (android.support.v4.media.c.a(this.Ip.get(i), bundle)) {
                    return this.mg.get(i);
                }
            }
            return null;
        }
    }

    private static class a extends Handler {
        private final WeakReference<j> HT;
        private WeakReference<Messenger> HU;

        a(j jVar) {
            this.HT = new WeakReference<>(jVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Messenger> weakReference = this.HU;
            if (weakReference == null || weakReference.get() == null || this.HT.get() == null) {
                return;
            }
            Bundle data = message.getData();
            data.setClassLoader(MediaSessionCompat.class.getClassLoader());
            j jVar = this.HT.get();
            Messenger messenger = this.HU.get();
            try {
                switch (message.what) {
                    case 1:
                        jVar.a(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.Token) data.getParcelable("data_media_session_token"), data.getBundle("data_root_hints"));
                        break;
                    case 2:
                        jVar.c(messenger);
                        break;
                    case 3:
                        jVar.a(messenger, data.getString("data_media_item_id"), data.getParcelableArrayList("data_media_item_list"), data.getBundle("data_options"));
                        break;
                    default:
                        Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                        break;
                }
            } catch (BadParcelableException unused) {
                Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                if (message.what == 1) {
                    jVar.c(messenger);
                }
            }
        }

        void b(Messenger messenger) {
            this.HU = new WeakReference<>(messenger);
        }
    }

    private static class l {
        private Bundle HZ;
        private Messenger Io;

        public l(IBinder iBinder, Bundle bundle) {
            this.Io = new Messenger(iBinder);
            this.HZ = bundle;
        }

        void a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putBundle("data_root_hints", this.HZ);
            a(1, bundle, messenger);
        }

        void d(Messenger messenger) throws RemoteException {
            a(2, null, messenger);
        }

        void a(String str, IBinder iBinder, Bundle bundle, Messenger messenger) throws RemoteException {
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            android.support.v4.app.f.a(bundle2, "data_callback_token", iBinder);
            bundle2.putBundle("data_options", bundle);
            a(3, bundle2, messenger);
        }

        void e(Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putBundle("data_root_hints", this.HZ);
            a(6, bundle, messenger);
        }

        void f(Messenger messenger) throws RemoteException {
            a(7, null, messenger);
        }

        private void a(int i, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.Io.send(messageObtain);
        }
    }

    private static class ItemReceiver extends ResultReceiver {
        private final d mCallback;
        private final String mMediaId;

        @Override // android.support.v4.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            if (bundle != null) {
                bundle.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            }
            if (i != 0 || bundle == null || !bundle.containsKey("media_item")) {
                this.mCallback.onError(this.mMediaId);
                return;
            }
            Parcelable parcelable = bundle.getParcelable("media_item");
            if (parcelable == null || (parcelable instanceof MediaItem)) {
                this.mCallback.a((MediaItem) parcelable);
            } else {
                this.mCallback.onError(this.mMediaId);
            }
        }
    }

    private static class SearchResultReceiver extends ResultReceiver {
        private final k mCallback;
        private final Bundle mExtras;
        private final String mQuery;

        @Override // android.support.v4.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            if (bundle != null) {
                bundle.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            }
            if (i != 0 || bundle == null || !bundle.containsKey("search_results")) {
                this.mCallback.onError(this.mQuery, this.mExtras);
                return;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
            ArrayList arrayList = null;
            if (parcelableArray != null) {
                arrayList = new ArrayList();
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add((MediaItem) parcelable);
                }
            }
            this.mCallback.a(this.mQuery, this.mExtras, arrayList);
        }
    }

    private static class CustomActionResultReceiver extends ResultReceiver {
        private final String mAction;
        private final c mCallback;
        private final Bundle mExtras;

        @Override // android.support.v4.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            c cVar = this.mCallback;
            if (cVar == null) {
            }
            switch (i) {
                case -1:
                    cVar.c(this.mAction, this.mExtras, bundle);
                    break;
                case 0:
                    cVar.b(this.mAction, this.mExtras, bundle);
                    break;
                case 1:
                    cVar.a(this.mAction, this.mExtras, bundle);
                    break;
                default:
                    Log.w("MediaBrowserCompat", "Unknown result code: " + i + " (extras=" + this.mExtras + ", resultData=" + bundle + ")");
                    break;
            }
        }
    }
}
