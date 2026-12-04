package android.support.v4.widget;

import android.os.Build;
import android.support.v4.view.t;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    static final d RL;

    static class d {
        private static Method RN;
        private static boolean RO;
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PopupWindowCompat.java", d.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "showAsDropDown", "android.widget.PopupWindow", "android.view.View:int:int", "anchor:xoff:yoff", "", "void"), 52);
        }

        public void a(PopupWindow popupWindow, boolean z) {
        }

        d() {
        }

        public void a(PopupWindow popupWindow, View view, int i, int i2, int i3) {
            if ((android.support.v4.view.c.getAbsoluteGravity(i3, t.al(view)) & 7) == 5) {
                i -= popupWindow.getWidth() - view.getWidth();
            }
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) popupWindow, new Object[]{view, org.a.b.a.b.pc(i), org.a.b.a.b.pc(i2)});
            try {
                popupWindow.showAsDropDown(view, i, i2);
            } finally {
                PluginAgent.aspectOf().popShowAsDrop(aVarA);
            }
        }

        public void a(PopupWindow popupWindow, int i) {
            if (!RO) {
                try {
                    RN = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                    RN.setAccessible(true);
                } catch (Exception unused) {
                }
                RO = true;
            }
            Method method = RN;
            if (method != null) {
                try {
                    method.invoke(popupWindow, Integer.valueOf(i));
                } catch (Exception unused2) {
                }
            }
        }
    }

    static class a extends d {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PopupWindowCompat.java", a.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "showAsDropDown", "android.widget.PopupWindow", "android.view.View:int:int:int", "anchor:xoff:yoff:gravity", "", "void"), 115);
        }

        a() {
        }

        @Override // android.support.v4.widget.l.d
        public void a(PopupWindow popupWindow, View view, int i, int i2, int i3) {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) popupWindow, new Object[]{view, org.a.b.a.b.pc(i), org.a.b.a.b.pc(i2), org.a.b.a.b.pc(i3)});
            try {
                popupWindow.showAsDropDown(view, i, i2, i3);
            } finally {
                PluginAgent.aspectOf().popShowAsDrop4Args(aVarA);
            }
        }
    }

    static class b extends a {
        private static Field RM;

        b() {
        }

        static {
            try {
                RM = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                RM.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e);
            }
        }

        @Override // android.support.v4.widget.l.d
        public void a(PopupWindow popupWindow, boolean z) {
            Field field = RM;
            if (field != null) {
                try {
                    field.set(popupWindow, Boolean.valueOf(z));
                } catch (IllegalAccessException e) {
                    Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e);
                }
            }
        }
    }

    static class c extends b {
        c() {
        }

        @Override // android.support.v4.widget.l.b, android.support.v4.widget.l.d
        public void a(PopupWindow popupWindow, boolean z) {
            popupWindow.setOverlapAnchor(z);
        }

        @Override // android.support.v4.widget.l.d
        public void a(PopupWindow popupWindow, int i) {
            popupWindow.setWindowLayoutType(i);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 23) {
            RL = new c();
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            RL = new b();
        } else if (Build.VERSION.SDK_INT >= 19) {
            RL = new a();
        } else {
            RL = new d();
        }
    }

    public static void a(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        RL.a(popupWindow, view, i, i2, i3);
    }

    public static void a(PopupWindow popupWindow, boolean z) {
        RL.a(popupWindow, z);
    }

    public static void a(PopupWindow popupWindow, int i) {
        RL.a(popupWindow, i);
    }
}
