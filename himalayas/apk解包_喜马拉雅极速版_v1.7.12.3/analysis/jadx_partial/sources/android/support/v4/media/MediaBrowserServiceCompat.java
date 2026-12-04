package android.support.v4.media;

import android.app.Service;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.f.j;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    static final boolean DEBUG = Log.isLoggable("MBServiceCompat", 3);
    b Iw;
    MediaSessionCompat.Token Iy;
    final android.support.v4.f.a<IBinder, b> Iv = new android.support.v4.f.a<>();
    final g Ix = new g();

    private interface e {
        void a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;

        IBinder asBinder();

        void b(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle) throws RemoteException;

        void gN() throws RemoteException;
    }

    public abstract a a(String str, int i, Bundle bundle);

    public abstract void a(String str, c<List<MediaBrowserCompat.MediaItem>> cVar);

    private final class g extends Handler {
        private final d Jb;

        g() {
            this.Jb = MediaBrowserServiceCompat.this.new d();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    this.Jb.a(data.getString("data_package_name"), data.getInt("data_calling_uid"), data.getBundle("data_root_hints"), new f(message.replyTo));
                    break;
                case 2:
                    this.Jb.a(new f(message.replyTo));
                    break;
                case 3:
                    this.Jb.a(data.getString("data_media_item_id"), android.support.v4.app.f.c(data, "data_callback_token"), data.getBundle("data_options"), new f(message.replyTo));
                    break;
                case 4:
                    this.Jb.a(data.getString("data_media_item_id"), android.support.v4.app.f.c(data, "data_callback_token"), new f(message.replyTo));
                    break;
                case 5:
                    this.Jb.a(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new f(message.replyTo));
                    break;
                case 6:
                    this.Jb.a(new f(message.replyTo), data.getBundle("data_root_hints"));
                    break;
                case 7:
                    this.Jb.b(new f(message.replyTo));
                    break;
                case 8:
                    this.Jb.a(data.getString("data_search_query"), data.getBundle("data_search_extras"), (ResultReceiver) data.getParcelable("data_result_receiver"), new f(message.replyTo));
                    break;
                case 9:
                    this.Jb.b(data.getString("data_custom_action"), data.getBundle("data_custom_action_extras"), (ResultReceiver) data.getParcelable("data_result_receiver"), new f(message.replyTo));
                    break;
                default:
                    Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    break;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            return super.sendMessageAtTime(message, j);
        }

        public void e(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }
    }

    private class b implements IBinder.DeathRecipient {
        String IF;
        Bundle IG;
        e IH;
        a II;
        HashMap<String, List<j<IBinder, Bundle>>> IJ = new HashMap<>();

        b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.Ix.post(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.b.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaBrowserServiceCompat.this.Iv.remove(b.this.IH.asBinder());
                }
            });
        }
    }

    public static class c<T> {
        private final Object IL;
        private boolean IM;
        private boolean IN;
        private boolean IO;
        private int mFlags;

        void H(T t) {
        }

        c(Object obj) {
            this.IL = obj;
        }

        public void sendResult(T t) {
            if (this.IN || this.IO) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.IL);
            }
            this.IN = true;
            H(t);
        }

        public void o(Bundle bundle) {
            if (this.IN || this.IO) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.IL);
            }
            this.IO = true;
            n(bundle);
        }

        boolean isDone() {
            return this.IM || this.IN || this.IO;
        }

        void setFlags(int i) {
            this.mFlags = i;
        }

        int getFlags() {
            return this.mFlags;
        }

        void n(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.IL);
        }
    }

    private class d {
        d() {
        }

        public void a(final String str, final int i, final Bundle bundle, final e eVar) {
            if (!MediaBrowserServiceCompat.this.d(str, i)) {
                throw new IllegalArgumentException("Package/uid mismatch: uid=" + i + " package=" + str);
            }
            MediaBrowserServiceCompat.this.Ix.e(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.1
                @Override // java.lang.Runnable
                public void run() {
                    IBinder iBinderAsBinder = eVar.asBinder();
                    MediaBrowserServiceCompat.this.Iv.remove(iBinderAsBinder);
                    b bVar = MediaBrowserServiceCompat.this.new b();
                    bVar.IF = str;
                    bVar.IG = bundle;
                    bVar.IH = eVar;
                    bVar.II = MediaBrowserServiceCompat.this.a(str, i, bundle);
                    if (bVar.II == null) {
                        Log.i("MBServiceCompat", "No root for client " + str + " from service " + getClass().getName());
                        try {
                            eVar.gN();
                            return;
                        } catch (RemoteException unused) {
                            Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + str);
                            return;
                        }
                    }
                    try {
                        MediaBrowserServiceCompat.this.Iv.put(iBinderAsBinder, bVar);
                        iBinderAsBinder.linkToDeath(bVar, 0);
                        if (MediaBrowserServiceCompat.this.Iy != null) {
                            eVar.a(bVar.II.getRootId(), MediaBrowserServiceCompat.this.Iy, bVar.II.getExtras());
                        }
                    } catch (RemoteException unused2) {
                        Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=" + str);
                        MediaBrowserServiceCompat.this.Iv.remove(iBinderAsBinder);
                    }
                }
            });
        }

        public void a(final e eVar) {
            MediaBrowserServiceCompat.this.Ix.e(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.2
                @Override // java.lang.Runnable
                public void run() {
                    b bVarRemove = MediaBrowserServiceCompat.this.Iv.remove(eVar.asBinder());
                    if (bVarRemove != null) {
                        bVarRemove.IH.asBinder().unlinkToDeath(bVarRemove, 0);
                    }
                }
            });
        }

        public void a(final String str, final IBinder iBinder, final Bundle bundle, final e eVar) {
            MediaBrowserServiceCompat.this.Ix.e(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.3
                @Override // java.lang.Runnable
                public void run() {
                    b bVar = MediaBrowserServiceCompat.this.Iv.get(eVar.asBinder());
                    if (bVar == null) {
                        Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + str);
                        return;
                    }
                    MediaBrowserServiceCompat.this.a(str, bVar, iBinder, bundle);
                }
            });
        }

        public void a(final String str, final IBinder iBinder, final e eVar) {
            MediaBrowserServiceCompat.this.Ix.e(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.4
                @Override // java.lang.Runnable
                public void run() {
                    b bVar = MediaBrowserServiceCompat.this.Iv.get(eVar.asBinder());
                    if (bVar == null) {
                        Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + str);
                        return;
                    }
                    if (MediaBrowserServiceCompat.this.a(str, bVar, iBinder)) {
                        return;
                    }
                    Log.w("MBServiceCompat", "removeSubscription called for " + str + " which is not subscribed");
                }
            });
        }

        public void a(final String str, final ResultReceiver resultReceiver, final e eVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.Ix.e(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.5
                @Override // java.lang.Runnable
                public void run() {
                    b bVar = MediaBrowserServiceCompat.this.Iv.get(eVar.asBinder());
                    if (bVar == null) {
                        Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + str);
                        return;
                    }
                    MediaBrowserServiceCompat.this.a(str, bVar, resultReceiver);
                }
            });
        }

        public void a(final e eVar, final Bundle bundle) {
            MediaBrowserServiceCompat.this.Ix.e(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.6
                @Override // java.lang.Runnable
                public void run() {
                    IBinder iBinderAsBinder = eVar.asBinder();
                    MediaBrowserServiceCompat.this.Iv.remove(iBinderAsBinder);
                    b bVar = MediaBrowserServiceCompat.this.new b();
                    bVar.IH = eVar;
                    bVar.IG = bundle;
                    MediaBrowserServiceCompat.this.Iv.put(iBinderAsBinder, bVar);
                    try {
                        iBinderAsBinder.linkToDeath(bVar, 0);
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "IBinder is already dead.");
                    }
                }
            });
        }

        public void b(final e eVar) {
            MediaBrowserServiceCompat.this.Ix.e(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.7
                @Override // java.lang.Runnable
                public void run() {
                    IBinder iBinderAsBinder = eVar.asBinder();
                    b bVarRemove = MediaBrowserServiceCompat.this.Iv.remove(iBinderAsBinder);
                    if (bVarRemove != null) {
                        iBinderAsBinder.unlinkToDeath(bVarRemove, 0);
                    }
                }
            });
        }

        public void a(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final e eVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.Ix.e(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.8
                @Override // java.lang.Runnable
                public void run() {
                    b bVar = MediaBrowserServiceCompat.this.Iv.get(eVar.asBinder());
                    if (bVar == null) {
                        Log.w("MBServiceCompat", "search for callback that isn't registered query=" + str);
                        return;
                    }
                    MediaBrowserServiceCompat.this.a(str, bundle, bVar, resultReceiver);
                }
            });
        }

        public void b(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final e eVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.Ix.e(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.9
                @Override // java.lang.Runnable
                public void run() {
                    b bVar = MediaBrowserServiceCompat.this.Iv.get(eVar.asBinder());
                    if (bVar == null) {
                        Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle);
                        return;
                    }
                    MediaBrowserServiceCompat.this.b(str, bundle, bVar, resultReceiver);
                }
            });
        }
    }

    private static class f implements e {
        final Messenger Ja;

        f(Messenger messenger) {
            this.Ja = messenger;
        }

        @Override // android.support.v4.media.MediaBrowserServiceCompat.e
        public IBinder asBinder() {
            return this.Ja.getBinder();
        }

        @Override // android.support.v4.media.MediaBrowserServiceCompat.e
        public void a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            a(1, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserServiceCompat.e
        public void gN() throws RemoteException {
            a(2, null);
        }

        @Override // android.support.v4.media.MediaBrowserServiceCompat.e
        public void b(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle) throws RemoteException {
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putBundle("data_options", bundle);
            if (list != null) {
                bundle2.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            a(3, bundle2);
        }

        private void a(int i, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.Ja.send(messageObtain);
        }
    }

    public void a(String str, c<List<MediaBrowserCompat.MediaItem>> cVar, Bundle bundle) {
        cVar.setFlags(1);
        a(str, cVar);
    }

    public void b(String str, c<MediaBrowserCompat.MediaItem> cVar) {
        cVar.setFlags(2);
        cVar.sendResult(null);
    }

    public void a(String str, Bundle bundle, c<List<MediaBrowserCompat.MediaItem>> cVar) {
        cVar.setFlags(4);
        cVar.sendResult(null);
    }

    public void b(String str, Bundle bundle, c<Bundle> cVar) {
        cVar.o(null);
    }

    boolean d(String str, int i) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    void a(String str, b bVar, IBinder iBinder, Bundle bundle) {
        List<j<IBinder, Bundle>> arrayList = bVar.IJ.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (j<IBinder, Bundle> jVar : arrayList) {
            if (iBinder == jVar.first && android.support.v4.media.c.a(bundle, jVar.second)) {
                return;
            }
        }
        arrayList.add(new j<>(iBinder, bundle));
        bVar.IJ.put(str, arrayList);
        a(str, bVar, bundle);
    }

    boolean a(String str, b bVar, IBinder iBinder) {
        boolean z = false;
        if (iBinder == null) {
            return bVar.IJ.remove(str) != null;
        }
        List<j<IBinder, Bundle>> list = bVar.IJ.get(str);
        if (list != null) {
            Iterator<j<IBinder, Bundle>> it = list.iterator();
            while (it.hasNext()) {
                if (iBinder == it.next().first) {
                    it.remove();
                    z = true;
                }
            }
            if (list.size() == 0) {
                bVar.IJ.remove(str);
            }
        }
        return z;
    }

    void a(final String str, final b bVar, final Bundle bundle) {
        c<List<MediaBrowserCompat.MediaItem>> cVar = new c<List<MediaBrowserCompat.MediaItem>>(str) { // from class: android.support.v4.media.MediaBrowserServiceCompat.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // android.support.v4.media.MediaBrowserServiceCompat.c
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void H(List<MediaBrowserCompat.MediaItem> list) {
                if (MediaBrowserServiceCompat.this.Iv.get(bVar.IH.asBinder()) != bVar) {
                    if (MediaBrowserServiceCompat.DEBUG) {
                        Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + bVar.IF + " id=" + str);
                        return;
                    }
                    return;
                }
                if ((getFlags() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.a(list, bundle);
                }
                try {
                    bVar.IH.b(str, list, bundle);
                } catch (RemoteException unused) {
                    Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + str + " package=" + bVar.IF);
                }
            }
        };
        this.Iw = bVar;
        if (bundle == null) {
            a(str, cVar);
        } else {
            a(str, cVar, bundle);
        }
        this.Iw = null;
        if (cVar.isDone()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + bVar.IF + " id=" + str);
    }

    List<MediaBrowserCompat.MediaItem> a(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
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

    void a(String str, b bVar, final ResultReceiver resultReceiver) {
        c<MediaBrowserCompat.MediaItem> cVar = new c<MediaBrowserCompat.MediaItem>(str) { // from class: android.support.v4.media.MediaBrowserServiceCompat.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // android.support.v4.media.MediaBrowserServiceCompat.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void H(MediaBrowserCompat.MediaItem mediaItem) {
                if ((getFlags() & 2) != 0) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("media_item", mediaItem);
                resultReceiver.send(0, bundle);
            }
        };
        this.Iw = bVar;
        b(str, cVar);
        this.Iw = null;
        if (cVar.isDone()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    void a(String str, Bundle bundle, b bVar, final ResultReceiver resultReceiver) {
        c<List<MediaBrowserCompat.MediaItem>> cVar = new c<List<MediaBrowserCompat.MediaItem>>(str) { // from class: android.support.v4.media.MediaBrowserServiceCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // android.support.v4.media.MediaBrowserServiceCompat.c
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void H(List<MediaBrowserCompat.MediaItem> list) {
                if ((getFlags() & 4) != 0 || list == null) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
                resultReceiver.send(0, bundle2);
            }
        };
        this.Iw = bVar;
        a(str, bundle, cVar);
        this.Iw = null;
        if (cVar.isDone()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    void b(String str, Bundle bundle, b bVar, final ResultReceiver resultReceiver) {
        c<Bundle> cVar = new c<Bundle>(str) { // from class: android.support.v4.media.MediaBrowserServiceCompat.4
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // android.support.v4.media.MediaBrowserServiceCompat.c
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public void H(Bundle bundle2) {
                resultReceiver.send(0, bundle2);
            }

            @Override // android.support.v4.media.MediaBrowserServiceCompat.c
            void n(Bundle bundle2) {
                resultReceiver.send(-1, bundle2);
            }
        };
        this.Iw = bVar;
        b(str, bundle, cVar);
        this.Iw = null;
        if (cVar.isDone()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    public static final class a {
        private final String Ij;
        private final Bundle mExtras;

        public String getRootId() {
            return this.Ij;
        }

        public Bundle getExtras() {
            return this.mExtras;
        }
    }
}
