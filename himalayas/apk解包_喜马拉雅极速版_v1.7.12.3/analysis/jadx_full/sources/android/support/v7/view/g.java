package android.support.v7.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.support.v7.view.menu.l;
import android.support.v7.view.menu.m;
import android.support.v7.widget.ad;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.coloros.mcssdk.mode.Message;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {
    static final Class<?>[] Zs = {Context.class};
    static final Class<?>[] Zt = Zs;
    final Object[] Zu;
    final Object[] Zv;
    private Object Zw;
    Context mContext;

    public g(Context context) {
        super(context);
        this.mContext = context;
        this.Zu = new Object[]{context};
        this.Zv = this.Zu;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof android.support.v4.b.a.a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.mContext.getResources().getLayout(i);
                    a(layout, Xml.asAttributeSet(layout), menu);
                    if (layout != null) {
                        layout.close();
                    }
                } catch (XmlPullParserException e) {
                    throw new InflateException("Error inflating menu XML", e);
                }
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }

    private void a(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        int next = eventType;
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            switch (next) {
                case 1:
                    throw new RuntimeException("Unexpected end of document");
                case 2:
                    if (!z2) {
                        String name2 = xmlPullParser.getName();
                        if (name2.equals("group")) {
                            bVar.g(attributeSet);
                        } else if (name2.equals(com.ximalaya.ting.android.host.xdcs.a.b.ITEM)) {
                            bVar.h(attributeSet);
                        } else if (!name2.equals("menu")) {
                            str = name2;
                            z2 = true;
                        } else {
                            a(xmlPullParser, attributeSet, bVar.kS());
                        }
                    }
                    break;
                case 3:
                    String name3 = xmlPullParser.getName();
                    if (z2 && name3.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name3.equals("group")) {
                        bVar.kQ();
                    } else if (name3.equals(com.ximalaya.ting.android.host.xdcs.a.b.ITEM)) {
                        if (!bVar.kT()) {
                            if (bVar.ZY != null && bVar.ZY.hasSubMenu()) {
                                bVar.kS();
                            } else {
                                bVar.kR();
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    break;
            }
            next = xmlPullParser.next();
        }
    }

    Object kP() {
        if (this.Zw == null) {
            this.Zw = aC(this.mContext);
        }
        return this.Zw;
    }

    private Object aC(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? aC(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private static class a implements MenuItem.OnMenuItemClickListener {
        private static final Class<?>[] Zx = {MenuItem.class};
        private Object Zw;
        private Method by;

        public a(Object obj, String str) {
            this.Zw = obj;
            Class<?> cls = obj.getClass();
            try {
                this.by = cls.getMethod(str, Zx);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.by.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.by.invoke(this.Zw, menuItem)).booleanValue();
                }
                this.by.invoke(this.Zw, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    private class b {
        private int ZA;
        private int ZB;
        private int ZC;
        private boolean ZD;
        private boolean ZE;
        private boolean ZF;
        private int ZG;
        private int ZH;
        private CharSequence ZI;
        private CharSequence ZJ;
        private int ZK;
        private char ZL;
        private int ZM;
        private char ZN;
        private int ZO;
        private int ZP;
        private boolean ZQ;
        private boolean ZR;
        private boolean ZS;
        private int ZT;
        private int ZU;
        private String ZV;
        private String ZW;
        private String ZX;
        android.support.v4.view.b ZY;
        private CharSequence ZZ;
        private Menu Zy;
        private int Zz;
        private CharSequence aaa;
        private ColorStateList aab = null;
        private PorterDuff.Mode aac = null;

        public b(Menu menu) {
            this.Zy = menu;
            kQ();
        }

        public void kQ() {
            this.Zz = 0;
            this.ZA = 0;
            this.ZB = 0;
            this.ZC = 0;
            this.ZD = true;
            this.ZE = true;
        }

        public void g(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.mContext.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.MenuGroup);
            this.Zz = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.MenuGroup_android_id, 0);
            this.ZA = typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.MenuGroup_android_menuCategory, 0);
            this.ZB = typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.MenuGroup_android_orderInCategory, 0);
            this.ZC = typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.MenuGroup_android_checkableBehavior, 0);
            this.ZD = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.MenuGroup_android_visible, true);
            this.ZE = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void h(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.mContext.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.MenuItem);
            this.ZG = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.MenuItem_android_id, 0);
            this.ZH = (typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.MenuItem_android_menuCategory, this.ZA) & (-65536)) | (typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.MenuItem_android_orderInCategory, this.ZB) & 65535);
            this.ZI = typedArrayObtainStyledAttributes.getText(android.support.v7.a.a.j.MenuItem_android_title);
            this.ZJ = typedArrayObtainStyledAttributes.getText(android.support.v7.a.a.j.MenuItem_android_titleCondensed);
            this.ZK = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.MenuItem_android_icon, 0);
            this.ZL = aj(typedArrayObtainStyledAttributes.getString(android.support.v7.a.a.j.MenuItem_android_alphabeticShortcut));
            this.ZM = typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.MenuItem_alphabeticModifiers, Message.MESSAGE_BASE);
            this.ZN = aj(typedArrayObtainStyledAttributes.getString(android.support.v7.a.a.j.MenuItem_android_numericShortcut));
            this.ZO = typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.MenuItem_numericModifiers, Message.MESSAGE_BASE);
            if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.MenuItem_android_checkable)) {
                this.ZP = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.ZP = this.ZC;
            }
            this.ZQ = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.MenuItem_android_checked, false);
            this.ZR = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.MenuItem_android_visible, this.ZD);
            this.ZS = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.MenuItem_android_enabled, this.ZE);
            this.ZT = typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.MenuItem_showAsAction, -1);
            this.ZX = typedArrayObtainStyledAttributes.getString(android.support.v7.a.a.j.MenuItem_android_onClick);
            this.ZU = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.MenuItem_actionLayout, 0);
            this.ZV = typedArrayObtainStyledAttributes.getString(android.support.v7.a.a.j.MenuItem_actionViewClass);
            this.ZW = typedArrayObtainStyledAttributes.getString(android.support.v7.a.a.j.MenuItem_actionProviderClass);
            boolean z = this.ZW != null;
            if (z && this.ZU == 0 && this.ZV == null) {
                this.ZY = (android.support.v4.view.b) newInstance(this.ZW, g.Zt, g.this.Zv);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.ZY = null;
            }
            this.ZZ = typedArrayObtainStyledAttributes.getText(android.support.v7.a.a.j.MenuItem_contentDescription);
            this.aaa = typedArrayObtainStyledAttributes.getText(android.support.v7.a.a.j.MenuItem_tooltipText);
            if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.MenuItem_iconTintMode)) {
                this.aac = ad.a(typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.MenuItem_iconTintMode, -1), this.aac);
            } else {
                this.aac = null;
            }
            if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.MenuItem_iconTint)) {
                this.aab = typedArrayObtainStyledAttributes.getColorStateList(android.support.v7.a.a.j.MenuItem_iconTint);
            } else {
                this.aab = null;
            }
            typedArrayObtainStyledAttributes.recycle();
            this.ZF = false;
        }

        private char aj(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private void e(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.ZQ).setVisible(this.ZR).setEnabled(this.ZS).setCheckable(this.ZP >= 1).setTitleCondensed(this.ZJ).setIcon(this.ZK);
            int i = this.ZT;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.ZX != null) {
                if (g.this.mContext.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.kP(), this.ZX));
            }
            boolean z2 = menuItem instanceof l;
            if (z2) {
            }
            if (this.ZP >= 2) {
                if (z2) {
                    ((l) menuItem).at(true);
                } else if (menuItem instanceof m) {
                    ((m) menuItem).at(true);
                }
            }
            String str = this.ZV;
            if (str != null) {
                menuItem.setActionView((View) newInstance(str, g.Zs, g.this.Zu));
                z = true;
            }
            int i2 = this.ZU;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            android.support.v4.view.b bVar = this.ZY;
            if (bVar != null) {
                android.support.v4.view.f.a(menuItem, bVar);
            }
            android.support.v4.view.f.a(menuItem, this.ZZ);
            android.support.v4.view.f.b(menuItem, this.aaa);
            android.support.v4.view.f.b(menuItem, this.ZL, this.ZM);
            android.support.v4.view.f.a(menuItem, this.ZN, this.ZO);
            PorterDuff.Mode mode = this.aac;
            if (mode != null) {
                android.support.v4.view.f.a(menuItem, mode);
            }
            ColorStateList colorStateList = this.aab;
            if (colorStateList != null) {
                android.support.v4.view.f.a(menuItem, colorStateList);
            }
        }

        public void kR() {
            this.ZF = true;
            e(this.Zy.add(this.Zz, this.ZG, this.ZH, this.ZI));
        }

        public SubMenu kS() {
            this.ZF = true;
            SubMenu subMenuAddSubMenu = this.Zy.addSubMenu(this.Zz, this.ZG, this.ZH, this.ZI);
            e(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean kT() {
            return this.ZF;
        }

        private <T> T newInstance(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = g.this.mContext.getClassLoader().loadClass(str).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }
    }
}
