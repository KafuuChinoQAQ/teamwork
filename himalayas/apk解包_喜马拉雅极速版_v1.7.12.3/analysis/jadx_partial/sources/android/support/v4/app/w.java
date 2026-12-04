package android.support.v4.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.RemoteViews;
import java.text.NumberFormat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class w {

    public static class c {
        RemoteViews FA;
        Bitmap FB;
        CharSequence FC;
        int FD;
        int FE;
        boolean FF;
        boolean FG;
        d FH;
        CharSequence FI;
        CharSequence[] FJ;
        int FK;
        int FL;
        boolean FM;
        String FN;
        boolean FO;
        String FP;
        boolean FQ;
        boolean FR;
        boolean FS;
        String FT;
        int FU;
        Notification FV;
        RemoteViews FW;
        RemoteViews FX;
        RemoteViews FY;
        String FZ;
        public ArrayList<a> Fv;
        CharSequence Fw;
        CharSequence Fx;
        PendingIntent Fy;
        PendingIntent Fz;
        int Ga;
        String Gb;
        long Gc;
        int Gd;
        Notification Ge;

        @Deprecated
        public ArrayList<String> Gf;
        int iy;
        public Context mContext;
        Bundle mExtras;

        public c(Context context, String str) {
            this.Fv = new ArrayList<>();
            this.FF = true;
            this.FQ = false;
            this.FU = 0;
            this.iy = 0;
            this.Ga = 0;
            this.Gd = 0;
            this.Ge = new Notification();
            this.mContext = context;
            this.FZ = str;
            this.Ge.when = System.currentTimeMillis();
            this.Ge.audioStreamType = -1;
            this.FE = 0;
            this.Gf = new ArrayList<>();
        }

        @Deprecated
        public c(Context context) {
            this(context, null);
        }

        public c k(long j) {
            this.Ge.when = j;
            return this;
        }

        public c O(boolean z) {
            this.FF = z;
            return this;
        }

        public c bl(int i) {
            this.Ge.icon = i;
            return this;
        }

        public c e(CharSequence charSequence) {
            this.Fw = i(charSequence);
            return this;
        }

        public c f(CharSequence charSequence) {
            this.Fx = i(charSequence);
            return this;
        }

        public c g(CharSequence charSequence) {
            this.FC = i(charSequence);
            return this;
        }

        public c b(int i, int i2, boolean z) {
            this.FK = i;
            this.FL = i2;
            this.FM = z;
            return this;
        }

        public c a(PendingIntent pendingIntent) {
            this.Fy = pendingIntent;
            return this;
        }

        public c b(PendingIntent pendingIntent) {
            this.Ge.deleteIntent = pendingIntent;
            return this;
        }

        public c h(CharSequence charSequence) {
            this.Ge.tickerText = i(charSequence);
            return this;
        }

        public c d(Bitmap bitmap) {
            this.FB = bitmap;
            return this;
        }

        public c d(Uri uri) {
            Notification notification = this.Ge;
            notification.sound = uri;
            notification.audioStreamType = -1;
            if (Build.VERSION.SDK_INT >= 21) {
                this.Ge.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        public c a(long[] jArr) {
            this.Ge.vibrate = jArr;
            return this;
        }

        public c P(boolean z) {
            n(2, z);
            return this;
        }

        public c Q(boolean z) {
            n(16, z);
            return this;
        }

        public c bm(int i) {
            Notification notification = this.Ge;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        private void n(int i, boolean z) {
            if (z) {
                Notification notification = this.Ge;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.Ge;
                notification2.flags = (i ^ (-1)) & notification2.flags;
            }
        }

        public c bn(int i) {
            this.FE = i;
            return this;
        }

        public c a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.Fv.add(new a(i, charSequence, pendingIntent));
            return this;
        }

        public c a(d dVar) {
            if (this.FH != dVar) {
                this.FH = dVar;
                d dVar2 = this.FH;
                if (dVar2 != null) {
                    dVar2.a(this);
                }
            }
            return this;
        }

        public c a(RemoteViews remoteViews) {
            this.FW = remoteViews;
            return this;
        }

        public c b(RemoteViews remoteViews) {
            this.FX = remoteViews;
            return this;
        }

        @Deprecated
        public Notification getNotification() {
            return build();
        }

        public Notification build() {
            return new x(this).build();
        }

        protected static CharSequence i(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        public long go() {
            if (this.FF) {
                return this.Ge.when;
            }
            return 0L;
        }

        public int getPriority() {
            return this.FE;
        }

        public int getColor() {
            return this.FU;
        }
    }

    public static abstract class d {
        protected c Gg;
        CharSequence Gh;
        CharSequence Gi;
        boolean Gj = false;

        public void a(v vVar) {
        }

        public RemoteViews b(v vVar) {
            return null;
        }

        public RemoteViews c(v vVar) {
            return null;
        }

        public RemoteViews d(v vVar) {
            return null;
        }

        public void l(Bundle bundle) {
        }

        public void a(c cVar) {
            if (this.Gg != cVar) {
                this.Gg = cVar;
                c cVar2 = this.Gg;
                if (cVar2 != null) {
                    cVar2.a(this);
                }
            }
        }

        public RemoteViews a(boolean z, int i, boolean z2) {
            boolean z3;
            boolean z4;
            Resources resources = this.Gg.mContext.getResources();
            RemoteViews remoteViews = new RemoteViews(this.Gg.mContext.getPackageName(), i);
            boolean z5 = this.Gg.getPriority() < -1;
            if (Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT < 21) {
                if (z5) {
                    remoteViews.setInt(android.support.a.a.c.notification_background, "setBackgroundResource", android.support.a.a.b.notification_bg_low);
                    remoteViews.setInt(android.support.a.a.c.icon, "setBackgroundResource", android.support.a.a.b.notification_template_icon_low_bg);
                } else {
                    remoteViews.setInt(android.support.a.a.c.notification_background, "setBackgroundResource", android.support.a.a.b.notification_bg);
                    remoteViews.setInt(android.support.a.a.c.icon, "setBackgroundResource", android.support.a.a.b.notification_template_icon_bg);
                }
            }
            if (this.Gg.FB != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    remoteViews.setViewVisibility(android.support.a.a.c.icon, 0);
                    remoteViews.setImageViewBitmap(android.support.a.a.c.icon, this.Gg.FB);
                } else {
                    remoteViews.setViewVisibility(android.support.a.a.c.icon, 8);
                }
                if (z && this.Gg.Ge.icon != 0) {
                    int dimensionPixelSize = resources.getDimensionPixelSize(android.support.a.a.C0002a.notification_right_icon_size);
                    int dimensionPixelSize2 = dimensionPixelSize - (resources.getDimensionPixelSize(android.support.a.a.C0002a.notification_small_icon_background_padding) * 2);
                    if (Build.VERSION.SDK_INT >= 21) {
                        remoteViews.setImageViewBitmap(android.support.a.a.c.right_icon, h(this.Gg.Ge.icon, dimensionPixelSize, dimensionPixelSize2, this.Gg.getColor()));
                    } else {
                        remoteViews.setImageViewBitmap(android.support.a.a.c.right_icon, y(this.Gg.Ge.icon, -1));
                    }
                    remoteViews.setViewVisibility(android.support.a.a.c.right_icon, 0);
                }
            } else if (z && this.Gg.Ge.icon != 0) {
                remoteViews.setViewVisibility(android.support.a.a.c.icon, 0);
                if (Build.VERSION.SDK_INT >= 21) {
                    remoteViews.setImageViewBitmap(android.support.a.a.c.icon, h(this.Gg.Ge.icon, resources.getDimensionPixelSize(android.support.a.a.C0002a.notification_large_icon_width) - resources.getDimensionPixelSize(android.support.a.a.C0002a.notification_big_circle_margin), resources.getDimensionPixelSize(android.support.a.a.C0002a.notification_small_icon_size_as_large), this.Gg.getColor()));
                } else {
                    remoteViews.setImageViewBitmap(android.support.a.a.c.icon, y(this.Gg.Ge.icon, -1));
                }
            }
            if (this.Gg.Fw != null) {
                remoteViews.setTextViewText(android.support.a.a.c.title, this.Gg.Fw);
            }
            if (this.Gg.Fx != null) {
                remoteViews.setTextViewText(android.support.a.a.c.text, this.Gg.Fx);
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z6 = Build.VERSION.SDK_INT < 21 && this.Gg.FB != null;
            if (this.Gg.FC != null) {
                remoteViews.setTextViewText(android.support.a.a.c.info, this.Gg.FC);
                remoteViews.setViewVisibility(android.support.a.a.c.info, 0);
                z3 = true;
                z6 = true;
            } else if (this.Gg.FD > 0) {
                if (this.Gg.FD > resources.getInteger(android.support.a.a.d.status_bar_notification_info_maxnum)) {
                    remoteViews.setTextViewText(android.support.a.a.c.info, resources.getString(android.support.a.a.e.status_bar_notification_info_overflow));
                } else {
                    remoteViews.setTextViewText(android.support.a.a.c.info, NumberFormat.getIntegerInstance().format(this.Gg.FD));
                }
                remoteViews.setViewVisibility(android.support.a.a.c.info, 0);
                z3 = true;
                z6 = true;
            } else {
                remoteViews.setViewVisibility(android.support.a.a.c.info, 8);
            }
            if (this.Gg.FI == null || Build.VERSION.SDK_INT < 16) {
                z4 = false;
            } else {
                remoteViews.setTextViewText(android.support.a.a.c.text, this.Gg.FI);
                if (this.Gg.Fx != null) {
                    remoteViews.setTextViewText(android.support.a.a.c.text2, this.Gg.Fx);
                    remoteViews.setViewVisibility(android.support.a.a.c.text2, 0);
                    z4 = true;
                } else {
                    remoteViews.setViewVisibility(android.support.a.a.c.text2, 8);
                    z4 = false;
                }
            }
            if (z4 && Build.VERSION.SDK_INT >= 16) {
                if (z2) {
                    remoteViews.setTextViewTextSize(android.support.a.a.c.text, 0, resources.getDimensionPixelSize(android.support.a.a.C0002a.notification_subtext_size));
                }
                remoteViews.setViewPadding(android.support.a.a.c.line1, 0, 0, 0, 0);
            }
            if (this.Gg.go() != 0) {
                if (this.Gg.FG && Build.VERSION.SDK_INT >= 16) {
                    remoteViews.setViewVisibility(android.support.a.a.c.chronometer, 0);
                    remoteViews.setLong(android.support.a.a.c.chronometer, "setBase", this.Gg.go() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
                    remoteViews.setBoolean(android.support.a.a.c.chronometer, "setStarted", true);
                } else {
                    remoteViews.setViewVisibility(android.support.a.a.c.time, 0);
                    remoteViews.setLong(android.support.a.a.c.time, "setTime", this.Gg.go());
                }
                z6 = true;
            }
            remoteViews.setViewVisibility(android.support.a.a.c.right_side, z6 ? 0 : 8);
            remoteViews.setViewVisibility(android.support.a.a.c.line3, z3 ? 0 : 8);
            return remoteViews;
        }

        public Bitmap y(int i, int i2) {
            return e(i, i2, 0);
        }

        private Bitmap e(int i, int i2, int i3) {
            Drawable drawable = this.Gg.mContext.getResources().getDrawable(i);
            int intrinsicWidth = i3 == 0 ? drawable.getIntrinsicWidth() : i3;
            if (i3 == 0) {
                i3 = drawable.getIntrinsicHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i3, Bitmap.Config.ARGB_8888);
            drawable.setBounds(0, 0, intrinsicWidth, i3);
            if (i2 != 0) {
                drawable.mutate().setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            }
            drawable.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        private Bitmap h(int i, int i2, int i3, int i4) {
            int i5 = android.support.a.a.b.notification_icon_background;
            if (i4 == 0) {
                i4 = 0;
            }
            Bitmap bitmapE = e(i5, i4, i2);
            Canvas canvas = new Canvas(bitmapE);
            Drawable drawableMutate = this.Gg.mContext.getResources().getDrawable(i).mutate();
            drawableMutate.setFilterBitmap(true);
            int i6 = (i2 - i3) / 2;
            int i7 = i3 + i6;
            drawableMutate.setBounds(i6, i6, i7, i7);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapE;
        }
    }

    public static class b extends d {
        private CharSequence Fu;

        public b d(CharSequence charSequence) {
            this.Fu = c.i(charSequence);
            return this;
        }

        @Override // android.support.v4.app.w.d
        public void a(v vVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(vVar.gl()).setBigContentTitle(this.Gh).bigText(this.Fu);
                if (this.Gj) {
                    bigTextStyleBigText.setSummaryText(this.Gi);
                }
            }
        }
    }

    public static class a {
        private final ab[] Fr;
        private final ab[] Fs;
        private boolean Ft;
        public PendingIntent actionIntent;
        public int icon;
        final Bundle mExtras;
        public CharSequence title;

        public a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i, charSequence, pendingIntent, new Bundle(), null, null, true);
        }

        a(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, ab[] abVarArr, ab[] abVarArr2, boolean z) {
            this.icon = i;
            this.title = c.i(charSequence);
            this.actionIntent = pendingIntent;
            this.mExtras = bundle == null ? new Bundle() : bundle;
            this.Fr = abVarArr;
            this.Fs = abVarArr2;
            this.Ft = z;
        }

        public int getIcon() {
            return this.icon;
        }

        public CharSequence getTitle() {
            return this.title;
        }

        public PendingIntent getActionIntent() {
            return this.actionIntent;
        }

        public Bundle getExtras() {
            return this.mExtras;
        }

        public boolean getAllowGeneratedReplies() {
            return this.Ft;
        }

        public ab[] gm() {
            return this.Fr;
        }

        public ab[] gn() {
            return this.Fs;
        }
    }

    public static Bundle b(Notification notification) {
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return y.b(notification);
        }
        return null;
    }
}
