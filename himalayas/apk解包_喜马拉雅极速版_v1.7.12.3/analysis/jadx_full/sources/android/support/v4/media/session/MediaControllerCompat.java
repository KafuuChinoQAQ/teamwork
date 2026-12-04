package android.support.v4.media.session;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MediaControllerCompat {
    private final MediaSessionCompat.Token Jf;
    private final b Jl;
    private final HashSet<a> Jm = new HashSet<>();

    interface b {
        boolean dispatchMediaButtonEvent(KeyEvent keyEvent);
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) throws RemoteException {
        if (token == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.Jf = token;
        if (Build.VERSION.SDK_INT >= 24) {
            this.Jl = new d(context, token);
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            this.Jl = new c(context, token);
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.Jl = new MediaControllerImplApi21(context, token);
        } else {
            this.Jl = new e(this.Jf);
        }
    }

    public boolean dispatchMediaButtonEvent(KeyEvent keyEvent) {
        if (keyEvent == null) {
            throw new IllegalArgumentException("KeyEvent may not be null");
        }
        return this.Jl.dispatchMediaButtonEvent(keyEvent);
    }

    public static abstract class a implements IBinder.DeathRecipient {
        private final Object Jn;
        HandlerC0022a Jo;
        boolean Jp;

        public void S(boolean z) {
        }

        public void a(MediaMetadataCompat mediaMetadataCompat) {
        }

        public void a(f fVar) {
        }

        public void a(PlaybackStateCompat playbackStateCompat) {
        }

        public void bw(int i) {
        }

        public void bx(int i) {
        }

        public void gT() {
        }

        public void onExtrasChanged(Bundle bundle) {
        }

        public void onQueueChanged(List<MediaSessionCompat.QueueItem> list) {
        }

        public void onQueueTitleChanged(CharSequence charSequence) {
        }

        public void onSessionDestroyed() {
        }

        public void onSessionEvent(String str, Bundle bundle) {
        }

        public a() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.Jn = android.support.v4.media.session.a.a(new b(this));
            } else {
                this.Jn = new c(this);
            }
        }

        void a(int i, Object obj, Bundle bundle) {
            HandlerC0022a handlerC0022a = this.Jo;
            if (handlerC0022a != null) {
                Message messageObtainMessage = handlerC0022a.obtainMessage(i, obj);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        }

        private static class b implements android.support.v4.media.session.a.InterfaceC0023a {
            private final WeakReference<a> Js;

            b(a aVar) {
                this.Js = new WeakReference<>(aVar);
            }

            @Override // android.support.v4.media.session.a.InterfaceC0023a
            public void onSessionDestroyed() {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.onSessionDestroyed();
                }
            }

            @Override // android.support.v4.media.session.a.InterfaceC0023a
            public void onSessionEvent(String str, Bundle bundle) {
                a aVar = this.Js.get();
                if (aVar != null) {
                    if (!aVar.Jp || Build.VERSION.SDK_INT >= 23) {
                        aVar.onSessionEvent(str, bundle);
                    }
                }
            }

            @Override // android.support.v4.media.session.a.InterfaceC0023a
            public void S(Object obj) {
                a aVar = this.Js.get();
                if (aVar == null || aVar.Jp) {
                    return;
                }
                aVar.a(PlaybackStateCompat.aa(obj));
            }

            @Override // android.support.v4.media.session.a.InterfaceC0023a
            public void T(Object obj) {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(MediaMetadataCompat.R(obj));
                }
            }

            @Override // android.support.v4.media.session.a.InterfaceC0023a
            public void onQueueChanged(List<?> list) {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.onQueueChanged(MediaSessionCompat.QueueItem.l(list));
                }
            }

            @Override // android.support.v4.media.session.a.InterfaceC0023a
            public void onQueueTitleChanged(CharSequence charSequence) {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.onQueueTitleChanged(charSequence);
                }
            }

            @Override // android.support.v4.media.session.a.InterfaceC0023a
            public void onExtrasChanged(Bundle bundle) {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.onExtrasChanged(bundle);
                }
            }

            @Override // android.support.v4.media.session.a.InterfaceC0023a
            public void b(int i, int i2, int i3, int i4, int i5) {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(new f(i, i2, i3, i4, i5));
                }
            }
        }

        private static class c extends IMediaControllerCallback.Stub {
            private final WeakReference<a> Js;

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void R(boolean z) throws RemoteException {
            }

            c(a aVar) {
                this.Js = new WeakReference<>(aVar);
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void b(String str, Bundle bundle) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(1, str, bundle);
                }
            }

            public void onSessionDestroyed() throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(8, null, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void a(PlaybackStateCompat playbackStateCompat) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(2, playbackStateCompat, null);
                }
            }

            public void a(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(3, mediaMetadataCompat, null);
                }
            }

            public void onQueueChanged(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(5, list, null);
                }
            }

            public void onQueueTitleChanged(CharSequence charSequence) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(6, charSequence, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void S(boolean z) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(11, Boolean.valueOf(z), null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void bw(int i) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(9, Integer.valueOf(i), null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void bx(int i) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(12, Integer.valueOf(i), null);
                }
            }

            public void onExtrasChanged(Bundle bundle) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(7, bundle, null);
                }
            }

            public void a(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(4, parcelableVolumeInfo != null ? new f(parcelableVolumeInfo.JD, parcelableVolumeInfo.JE, parcelableVolumeInfo.JF, parcelableVolumeInfo.JG, parcelableVolumeInfo.JH) : null, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void gT() throws RemoteException {
                a aVar = this.Js.get();
                if (aVar != null) {
                    aVar.a(13, null, null);
                }
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$a, reason: collision with other inner class name */
        private class HandlerC0022a extends Handler {
            boolean Jq;
            final /* synthetic */ a Jr;

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (this.Jq) {
                    switch (message.what) {
                        case 1:
                            this.Jr.onSessionEvent((String) message.obj, message.getData());
                            break;
                        case 2:
                            this.Jr.a((PlaybackStateCompat) message.obj);
                            break;
                        case 3:
                            this.Jr.a((MediaMetadataCompat) message.obj);
                            break;
                        case 4:
                            this.Jr.a((f) message.obj);
                            break;
                        case 5:
                            this.Jr.onQueueChanged((List) message.obj);
                            break;
                        case 6:
                            this.Jr.onQueueTitleChanged((CharSequence) message.obj);
                            break;
                        case 7:
                            this.Jr.onExtrasChanged((Bundle) message.obj);
                            break;
                        case 8:
                            this.Jr.onSessionDestroyed();
                            break;
                        case 9:
                            this.Jr.bw(((Integer) message.obj).intValue());
                            break;
                        case 11:
                            this.Jr.S(((Boolean) message.obj).booleanValue());
                            break;
                        case 12:
                            this.Jr.bx(((Integer) message.obj).intValue());
                            break;
                        case 13:
                            this.Jr.gT();
                            break;
                    }
                }
            }
        }
    }

    public static final class f {
        private final int JA;
        private final int JB;
        private final int Jx;
        private final int Jy;
        private final int Jz;

        f(int i, int i2, int i3, int i4, int i5) {
            this.Jx = i;
            this.Jy = i2;
            this.Jz = i3;
            this.JA = i4;
            this.JB = i5;
        }
    }

    static class e implements b {
        private IMediaSession Jw;

        public e(MediaSessionCompat.Token token) {
            this.Jw = IMediaSession.Stub.c((IBinder) token.hg());
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public boolean dispatchMediaButtonEvent(KeyEvent keyEvent) {
            if (keyEvent == null) {
                throw new IllegalArgumentException("event may not be null.");
            }
            try {
                this.Jw.a(keyEvent);
                return false;
            } catch (RemoteException e) {
                Log.e("MediaControllerCompat", "Dead object in dispatchMediaButtonEvent.", e);
                return false;
            }
        }
    }

    static class MediaControllerImplApi21 implements b {
        protected final Object Jt;
        private final List<a> Ju = new ArrayList();
        private HashMap<a, a> Jv = new HashMap<>();
        private IMediaSession mExtraBinder;

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) throws RemoteException {
            this.Jt = android.support.v4.media.session.a.d(context, token.hg());
            if (this.Jt == null) {
                throw new RemoteException();
            }
            this.mExtraBinder = token.hh();
            if (this.mExtraBinder == null) {
                he();
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public boolean dispatchMediaButtonEvent(KeyEvent keyEvent) {
            return android.support.v4.media.session.a.a(this.Jt, keyEvent);
        }

        public void sendCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
            android.support.v4.media.session.a.a(this.Jt, str, bundle, resultReceiver);
        }

        private void he() {
            sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this, new Handler()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public void hf() {
            if (this.mExtraBinder == null) {
                return;
            }
            synchronized (this.Ju) {
                for (a aVar : this.Ju) {
                    a aVar2 = new a(aVar);
                    this.Jv.put(aVar, aVar2);
                    aVar.Jp = true;
                    try {
                        this.mExtraBinder.a(aVar2);
                        aVar.gT();
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                        this.Ju.clear();
                    }
                }
                this.Ju.clear();
            }
        }

        private static class ExtraBinderRequestResultReceiver extends ResultReceiver {
            private WeakReference<MediaControllerImplApi21> mMediaControllerImpl;

            public ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21, Handler handler) {
                super(handler);
                this.mMediaControllerImpl = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            protected void onReceiveResult(int i, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.mMediaControllerImpl.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                mediaControllerImplApi21.mExtraBinder = IMediaSession.Stub.c(android.support.v4.app.f.c(bundle, "android.support.v4.media.session.EXTRA_BINDER"));
                mediaControllerImplApi21.hf();
            }
        }

        private static class a extends a.c {
            a(a aVar) {
                super(aVar);
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.IMediaControllerCallback
            public void onSessionDestroyed() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.IMediaControllerCallback
            public void a(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.IMediaControllerCallback
            public void onQueueChanged(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.IMediaControllerCallback
            public void onQueueTitleChanged(CharSequence charSequence) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.IMediaControllerCallback
            public void onExtrasChanged(Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.IMediaControllerCallback
            public void a(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                throw new AssertionError();
            }
        }
    }

    static class c extends MediaControllerImplApi21 {
        public c(Context context, MediaSessionCompat.Token token) throws RemoteException {
            super(context, token);
        }
    }

    static class d extends c {
        public d(Context context, MediaSessionCompat.Token token) throws RemoteException {
            super(context, token);
        }
    }
}
