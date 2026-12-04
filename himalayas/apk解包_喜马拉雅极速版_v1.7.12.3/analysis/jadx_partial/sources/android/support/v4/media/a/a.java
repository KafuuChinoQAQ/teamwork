package android.support.v4.media.a;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Build;
import android.support.v4.app.v;
import android.support.v4.app.w;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: android.support.v4.media.a.a$a, reason: collision with other inner class name */
    public static class C0020a extends w.d {
        int[] Je = null;
        MediaSessionCompat.Token Jf;
        boolean Jg;
        PendingIntent Jh;

        public C0020a i(int... iArr) {
            this.Je = iArr;
            return this;
        }

        @Override // android.support.v4.app.w.d
        public void a(v vVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                vVar.gl().setStyle(a(new Notification.MediaStyle()));
            } else if (this.Jg) {
                vVar.gl().setOngoing(true);
            }
        }

        Notification.MediaStyle a(Notification.MediaStyle mediaStyle) {
            int[] iArr = this.Je;
            if (iArr != null) {
                mediaStyle.setShowActionsInCompactView(iArr);
            }
            MediaSessionCompat.Token token = this.Jf;
            if (token != null) {
                mediaStyle.setMediaSession((MediaSession.Token) token.hg());
            }
            return mediaStyle;
        }

        @Override // android.support.v4.app.w.d
        public RemoteViews b(v vVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return gQ();
        }

        RemoteViews gQ() {
            RemoteViews remoteViewsA = a(false, gR(), true);
            int size = this.Gg.Fv.size();
            int[] iArr = this.Je;
            int iMin = iArr == null ? 0 : Math.min(iArr.length, 3);
            remoteViewsA.removeAllViews(android.support.d.a.C0006a.media_actions);
            if (iMin > 0) {
                for (int i = 0; i < iMin; i++) {
                    if (i >= size) {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i), Integer.valueOf(size - 1)));
                    }
                    remoteViewsA.addView(android.support.d.a.C0006a.media_actions, b(this.Gg.Fv.get(this.Je[i])));
                }
            }
            if (this.Jg) {
                remoteViewsA.setViewVisibility(android.support.d.a.C0006a.end_padder, 8);
                remoteViewsA.setViewVisibility(android.support.d.a.C0006a.cancel_action, 0);
                remoteViewsA.setOnClickPendingIntent(android.support.d.a.C0006a.cancel_action, this.Jh);
                remoteViewsA.setInt(android.support.d.a.C0006a.cancel_action, "setAlpha", this.Gg.mContext.getResources().getInteger(android.support.d.a.b.cancel_button_image_alpha));
            } else {
                remoteViewsA.setViewVisibility(android.support.d.a.C0006a.end_padder, 0);
                remoteViewsA.setViewVisibility(android.support.d.a.C0006a.cancel_action, 8);
            }
            return remoteViewsA;
        }

        private RemoteViews b(w.a aVar) {
            boolean z = aVar.getActionIntent() == null;
            RemoteViews remoteViews = new RemoteViews(this.Gg.mContext.getPackageName(), android.support.d.a.c.notification_media_action);
            remoteViews.setImageViewResource(android.support.d.a.C0006a.action0, aVar.getIcon());
            if (!z) {
                remoteViews.setOnClickPendingIntent(android.support.d.a.C0006a.action0, aVar.getActionIntent());
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(android.support.d.a.C0006a.action0, aVar.getTitle());
            }
            return remoteViews;
        }

        int gR() {
            return android.support.d.a.c.notification_template_media;
        }

        @Override // android.support.v4.app.w.d
        public RemoteViews c(v vVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return gS();
        }

        RemoteViews gS() {
            int iMin = Math.min(this.Gg.Fv.size(), 5);
            RemoteViews remoteViewsA = a(false, bv(iMin), false);
            remoteViewsA.removeAllViews(android.support.d.a.C0006a.media_actions);
            if (iMin > 0) {
                for (int i = 0; i < iMin; i++) {
                    remoteViewsA.addView(android.support.d.a.C0006a.media_actions, b(this.Gg.Fv.get(i)));
                }
            }
            if (this.Jg) {
                remoteViewsA.setViewVisibility(android.support.d.a.C0006a.cancel_action, 0);
                remoteViewsA.setInt(android.support.d.a.C0006a.cancel_action, "setAlpha", this.Gg.mContext.getResources().getInteger(android.support.d.a.b.cancel_button_image_alpha));
                remoteViewsA.setOnClickPendingIntent(android.support.d.a.C0006a.cancel_action, this.Jh);
            } else {
                remoteViewsA.setViewVisibility(android.support.d.a.C0006a.cancel_action, 8);
            }
            return remoteViewsA;
        }

        int bv(int i) {
            return i <= 3 ? android.support.d.a.c.notification_template_big_media_narrow : android.support.d.a.c.notification_template_big_media;
        }
    }
}
