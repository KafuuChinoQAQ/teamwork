package android.support.v4.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class x implements v {
    private RemoteViews FW;
    private RemoteViews FX;
    private RemoteViews FY;
    private int Gd;
    private final w.c Gk;
    private final Notification.Builder mBuilder;
    private final List<Bundle> Gl = new ArrayList();
    private final Bundle mExtras = new Bundle();

    x(w.c cVar) {
        this.Gk = cVar;
        if (Build.VERSION.SDK_INT >= 26) {
            this.mBuilder = new Notification.Builder(cVar.mContext, cVar.FZ);
        } else {
            this.mBuilder = new Notification.Builder(cVar.mContext);
        }
        Notification notification = cVar.Ge;
        this.mBuilder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, cVar.FA).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(cVar.Fw).setContentText(cVar.Fx).setContentInfo(cVar.FC).setContentIntent(cVar.Fy).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(cVar.Fz, (notification.flags & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) != 0).setLargeIcon(cVar.FB).setNumber(cVar.FD).setProgress(cVar.FK, cVar.FL, cVar.FM);
        if (Build.VERSION.SDK_INT < 21) {
            this.mBuilder.setSound(notification.sound, notification.audioStreamType);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.mBuilder.setSubText(cVar.FI).setUsesChronometer(cVar.FG).setPriority(cVar.FE);
            Iterator<w.a> it = cVar.Fv.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            if (cVar.mExtras != null) {
                this.mExtras.putAll(cVar.mExtras);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (cVar.FQ) {
                    this.mExtras.putBoolean("android.support.localOnly", true);
                }
                if (cVar.FN != null) {
                    this.mExtras.putString("android.support.groupKey", cVar.FN);
                    if (cVar.FO) {
                        this.mExtras.putBoolean("android.support.isGroupSummary", true);
                    } else {
                        this.mExtras.putBoolean("android.support.useSideChannel", true);
                    }
                }
                if (cVar.FP != null) {
                    this.mExtras.putString("android.support.sortKey", cVar.FP);
                }
            }
            this.FW = cVar.FW;
            this.FX = cVar.FX;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.mBuilder.setShowWhen(cVar.FF);
            if (Build.VERSION.SDK_INT < 21 && cVar.Gf != null && !cVar.Gf.isEmpty()) {
                this.mExtras.putStringArray("android.people", (String[]) cVar.Gf.toArray(new String[cVar.Gf.size()]));
            }
        }
        if (Build.VERSION.SDK_INT >= 20) {
            this.mBuilder.setLocalOnly(cVar.FQ).setGroup(cVar.FN).setGroupSummary(cVar.FO).setSortKey(cVar.FP);
            this.Gd = cVar.Gd;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.mBuilder.setCategory(cVar.FT).setColor(cVar.FU).setVisibility(cVar.iy).setPublicVersion(cVar.FV).setSound(notification.sound, notification.audioAttributes);
            Iterator<String> it2 = cVar.Gf.iterator();
            while (it2.hasNext()) {
                this.mBuilder.addPerson(it2.next());
            }
            this.FY = cVar.FY;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.mBuilder.setExtras(cVar.mExtras).setRemoteInputHistory(cVar.FJ);
            if (cVar.FW != null) {
                this.mBuilder.setCustomContentView(cVar.FW);
            }
            if (cVar.FX != null) {
                this.mBuilder.setCustomBigContentView(cVar.FX);
            }
            if (cVar.FY != null) {
                this.mBuilder.setCustomHeadsUpContentView(cVar.FY);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.mBuilder.setBadgeIconType(cVar.Ga).setShortcutId(cVar.Gb).setTimeoutAfter(cVar.Gc).setGroupAlertBehavior(cVar.Gd);
            if (cVar.FS) {
                this.mBuilder.setColorized(cVar.FR);
            }
            if (TextUtils.isEmpty(cVar.FZ)) {
                return;
            }
            this.mBuilder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
    }

    @Override // android.support.v4.app.v
    public Notification.Builder gl() {
        return this.mBuilder;
    }

    public Notification build() {
        Bundle bundleB;
        RemoteViews remoteViewsD;
        RemoteViews remoteViewsC;
        w.d dVar = this.Gk.FH;
        if (dVar != null) {
            dVar.a(this);
        }
        RemoteViews remoteViewsB = dVar != null ? dVar.b(this) : null;
        Notification notificationGp = gp();
        if (remoteViewsB != null) {
            notificationGp.contentView = remoteViewsB;
        } else if (this.Gk.FW != null) {
            notificationGp.contentView = this.Gk.FW;
        }
        if (Build.VERSION.SDK_INT >= 16 && dVar != null && (remoteViewsC = dVar.c(this)) != null) {
            notificationGp.bigContentView = remoteViewsC;
        }
        if (Build.VERSION.SDK_INT >= 21 && dVar != null && (remoteViewsD = this.Gk.FH.d(this)) != null) {
            notificationGp.headsUpContentView = remoteViewsD;
        }
        if (Build.VERSION.SDK_INT >= 16 && dVar != null && (bundleB = w.b(notificationGp)) != null) {
            dVar.l(bundleB);
        }
        return notificationGp;
    }

    private void a(w.a aVar) {
        Bundle bundle;
        if (Build.VERSION.SDK_INT >= 20) {
            Notification.Action.Builder builder = new Notification.Action.Builder(aVar.getIcon(), aVar.getTitle(), aVar.getActionIntent());
            if (aVar.gm() != null) {
                for (RemoteInput remoteInput : ab.b(aVar.gm())) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            if (aVar.getExtras() != null) {
                bundle = new Bundle(aVar.getExtras());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", aVar.getAllowGeneratedReplies());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(aVar.getAllowGeneratedReplies());
            }
            builder.addExtras(bundle);
            this.mBuilder.addAction(builder.build());
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.Gl.add(y.a(this.mBuilder, aVar));
        }
    }

    protected Notification gp() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.mBuilder.build();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Notification notificationBuild = this.mBuilder.build();
            if (this.Gd != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & WXMediaMessage.TITLE_LENGTH_LIMIT) != 0 && this.Gd == 2) {
                    c(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & WXMediaMessage.TITLE_LENGTH_LIMIT) == 0 && this.Gd == 1) {
                    c(notificationBuild);
                }
            }
            return notificationBuild;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.mBuilder.setExtras(this.mExtras);
            Notification notificationBuild2 = this.mBuilder.build();
            RemoteViews remoteViews = this.FW;
            if (remoteViews != null) {
                notificationBuild2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.FX;
            if (remoteViews2 != null) {
                notificationBuild2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.FY;
            if (remoteViews3 != null) {
                notificationBuild2.headsUpContentView = remoteViews3;
            }
            if (this.Gd != 0) {
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & WXMediaMessage.TITLE_LENGTH_LIMIT) != 0 && this.Gd == 2) {
                    c(notificationBuild2);
                }
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & WXMediaMessage.TITLE_LENGTH_LIMIT) == 0 && this.Gd == 1) {
                    c(notificationBuild2);
                }
            }
            return notificationBuild2;
        }
        if (Build.VERSION.SDK_INT >= 20) {
            this.mBuilder.setExtras(this.mExtras);
            Notification notificationBuild3 = this.mBuilder.build();
            RemoteViews remoteViews4 = this.FW;
            if (remoteViews4 != null) {
                notificationBuild3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.FX;
            if (remoteViews5 != null) {
                notificationBuild3.bigContentView = remoteViews5;
            }
            if (this.Gd != 0) {
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & WXMediaMessage.TITLE_LENGTH_LIMIT) != 0 && this.Gd == 2) {
                    c(notificationBuild3);
                }
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & WXMediaMessage.TITLE_LENGTH_LIMIT) == 0 && this.Gd == 1) {
                    c(notificationBuild3);
                }
            }
            return notificationBuild3;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            SparseArray<Bundle> sparseArrayI = y.i(this.Gl);
            if (sparseArrayI != null) {
                this.mExtras.putSparseParcelableArray("android.support.actionExtras", sparseArrayI);
            }
            this.mBuilder.setExtras(this.mExtras);
            Notification notificationBuild4 = this.mBuilder.build();
            RemoteViews remoteViews6 = this.FW;
            if (remoteViews6 != null) {
                notificationBuild4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.FX;
            if (remoteViews7 != null) {
                notificationBuild4.bigContentView = remoteViews7;
            }
            return notificationBuild4;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            Notification notificationBuild5 = this.mBuilder.build();
            Bundle bundleB = w.b(notificationBuild5);
            Bundle bundle = new Bundle(this.mExtras);
            for (String str : this.mExtras.keySet()) {
                if (bundleB.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            bundleB.putAll(bundle);
            SparseArray<Bundle> sparseArrayI2 = y.i(this.Gl);
            if (sparseArrayI2 != null) {
                w.b(notificationBuild5).putSparseParcelableArray("android.support.actionExtras", sparseArrayI2);
            }
            RemoteViews remoteViews8 = this.FW;
            if (remoteViews8 != null) {
                notificationBuild5.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.FX;
            if (remoteViews9 != null) {
                notificationBuild5.bigContentView = remoteViews9;
            }
            return notificationBuild5;
        }
        return this.mBuilder.getNotification();
    }

    private void c(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -2;
        notification.defaults &= -3;
    }
}
