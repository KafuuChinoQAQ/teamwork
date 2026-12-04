package android.support.v4.view.a;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private final AccessibilityNodeInfo Og;
    public int Oh = -1;

    private static String cb(int i) {
        switch (i) {
            case 1:
                return "ACTION_FOCUS";
            case 2:
                return "ACTION_CLEAR_FOCUS";
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case TbsListener.ErrorCode.DOWNLOAD_INTERRUPT /* 128 */:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case WXMediaMessage.TITLE_LENGTH_LIMIT /* 512 */:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case WXMediaMessage.DESCRIPTION_LENGTH_LIMIT /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case Message.MESSAGE_BASE /* 4096 */:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case WXMediaMessage.THUMB_LENGTH_LIMIT /* 32768 */:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT /* 131072 */:
                return "ACTION_SET_SELECTION";
            default:
                return "ACTION_UNKNOWN";
        }
    }

    public static class a {
        public static final a OE;
        public static final a OF;
        public static final a OG;
        public static final a OH;
        public static final a OI;
        public static final a OJ;
        public static final a OL;
        public static final a OM;
        final Object OO;
        public static final a Oi = new a(1, null);
        public static final a Oj = new a(2, null);
        public static final a Ok = new a(4, null);
        public static final a Ol = new a(8, null);
        public static final a Om = new a(16, null);
        public static final a On = new a(32, null);
        public static final a Oo = new a(64, null);
        public static final a Op = new a(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, null);
        public static final a Oq = new a(256, null);
        public static final a Or = new a(WXMediaMessage.TITLE_LENGTH_LIMIT, null);
        public static final a Os = new a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, null);
        public static final a Ot = new a(2048, null);
        public static final a Ou = new a(Message.MESSAGE_BASE, null);
        public static final a Ov = new a(8192, null);
        public static final a Ow = new a(16384, null);
        public static final a Ox = new a(WXMediaMessage.THUMB_LENGTH_LIMIT, null);
        public static final a Oy = new a(65536, null);
        public static final a Oz = new a(WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT, null);
        public static final a OA = new a(262144, null);
        public static final a OB = new a(524288, null);
        public static final a OC = new a(1048576, null);
        public static final a OD = new a(2097152, null);

        static {
            OE = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null);
            OF = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null);
            OG = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null);
            OH = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null);
            OI = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null);
            OJ = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null);
            OL = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null);
            OM = new a(Build.VERSION.SDK_INT >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null);
        }

        public a(int i, CharSequence charSequence) {
            this(Build.VERSION.SDK_INT >= 21 ? new AccessibilityNodeInfo.AccessibilityAction(i, charSequence) : null);
        }

        a(Object obj) {
            this.OO = obj;
        }
    }

    /* JADX INFO: renamed from: android.support.v4.view.a.b$b, reason: collision with other inner class name */
    public static class C0025b {
        final Object OP;

        public static C0025b a(int i, int i2, boolean z, int i3) {
            if (Build.VERSION.SDK_INT >= 21) {
                return new C0025b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
            }
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0025b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new C0025b(null);
        }

        C0025b(Object obj) {
            this.OP = obj;
        }
    }

    public static class c {
        final Object OP;

        public static c a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 21) {
                return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
            }
            if (Build.VERSION.SDK_INT >= 19) {
                return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
            }
            return new c(null);
        }

        c(Object obj) {
            this.OP = obj;
        }
    }

    private b(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.Og = accessibilityNodeInfo;
    }

    public static b a(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new b(accessibilityNodeInfo);
    }

    public AccessibilityNodeInfo hV() {
        return this.Og;
    }

    public static b a(b bVar) {
        return a(AccessibilityNodeInfo.obtain(bVar.Og));
    }

    public void setSource(View view) {
        this.Og.setSource(view);
    }

    public void addChild(View view) {
        this.Og.addChild(view);
    }

    public int getActions() {
        return this.Og.getActions();
    }

    public void addAction(int i) {
        this.Og.addAction(i);
    }

    public boolean a(a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.Og.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.OO);
        }
        return false;
    }

    public void setMovementGranularities(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.Og.setMovementGranularities(i);
        }
    }

    public int getMovementGranularities() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.Og.getMovementGranularities();
        }
        return 0;
    }

    public void setParent(View view) {
        this.Og.setParent(view);
    }

    public void getBoundsInParent(Rect rect) {
        this.Og.getBoundsInParent(rect);
    }

    public void setBoundsInParent(Rect rect) {
        this.Og.setBoundsInParent(rect);
    }

    public void getBoundsInScreen(Rect rect) {
        this.Og.getBoundsInScreen(rect);
    }

    public void setBoundsInScreen(Rect rect) {
        this.Og.setBoundsInScreen(rect);
    }

    public boolean isCheckable() {
        return this.Og.isCheckable();
    }

    public void setCheckable(boolean z) {
        this.Og.setCheckable(z);
    }

    public boolean isChecked() {
        return this.Og.isChecked();
    }

    public void setChecked(boolean z) {
        this.Og.setChecked(z);
    }

    public boolean isFocusable() {
        return this.Og.isFocusable();
    }

    public void setFocusable(boolean z) {
        this.Og.setFocusable(z);
    }

    public boolean isFocused() {
        return this.Og.isFocused();
    }

    public void setFocused(boolean z) {
        this.Og.setFocused(z);
    }

    public boolean isVisibleToUser() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.Og.isVisibleToUser();
        }
        return false;
    }

    public void setVisibleToUser(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.Og.setVisibleToUser(z);
        }
    }

    public boolean isAccessibilityFocused() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.Og.isAccessibilityFocused();
        }
        return false;
    }

    public void setAccessibilityFocused(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.Og.setAccessibilityFocused(z);
        }
    }

    public boolean isSelected() {
        return this.Og.isSelected();
    }

    public void setSelected(boolean z) {
        this.Og.setSelected(z);
    }

    public boolean isClickable() {
        return this.Og.isClickable();
    }

    public void setClickable(boolean z) {
        this.Og.setClickable(z);
    }

    public boolean isLongClickable() {
        return this.Og.isLongClickable();
    }

    public void setLongClickable(boolean z) {
        this.Og.setLongClickable(z);
    }

    public boolean isEnabled() {
        return this.Og.isEnabled();
    }

    public void setEnabled(boolean z) {
        this.Og.setEnabled(z);
    }

    public boolean isPassword() {
        return this.Og.isPassword();
    }

    public boolean isScrollable() {
        return this.Og.isScrollable();
    }

    public void setScrollable(boolean z) {
        this.Og.setScrollable(z);
    }

    public CharSequence getPackageName() {
        return this.Og.getPackageName();
    }

    public void setPackageName(CharSequence charSequence) {
        this.Og.setPackageName(charSequence);
    }

    public CharSequence getClassName() {
        return this.Og.getClassName();
    }

    public void setClassName(CharSequence charSequence) {
        this.Og.setClassName(charSequence);
    }

    public CharSequence getText() {
        return this.Og.getText();
    }

    public void setText(CharSequence charSequence) {
        this.Og.setText(charSequence);
    }

    public CharSequence getContentDescription() {
        return this.Og.getContentDescription();
    }

    public void setContentDescription(CharSequence charSequence) {
        this.Og.setContentDescription(charSequence);
    }

    public void recycle() {
        this.Og.recycle();
    }

    public String getViewIdResourceName() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.Og.getViewIdResourceName();
        }
        return null;
    }

    public void av(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.Og.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) ((C0025b) obj).OP);
        }
    }

    public void aw(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.Og.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).OP);
        }
    }

    public void setContentInvalid(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.Og.setContentInvalid(z);
        }
    }

    public void setError(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.Og.setError(charSequence);
        }
    }

    public void setLabelFor(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.Og.setLabelFor(view);
        }
    }

    public void setCanOpenPopup(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.Og.setCanOpenPopup(z);
        }
    }

    public void setDismissable(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.Og.setDismissable(z);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.Og;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.Og;
        if (accessibilityNodeInfo == null) {
            if (bVar.Og != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(bVar.Og)) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        getBoundsInParent(rect);
        sb.append("; boundsInParent: " + rect);
        getBoundsInScreen(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(getPackageName());
        sb.append("; className: ");
        sb.append(getClassName());
        sb.append("; text: ");
        sb.append(getText());
        sb.append("; contentDescription: ");
        sb.append(getContentDescription());
        sb.append("; viewId: ");
        sb.append(getViewIdResourceName());
        sb.append("; checkable: ");
        sb.append(isCheckable());
        sb.append("; checked: ");
        sb.append(isChecked());
        sb.append("; focusable: ");
        sb.append(isFocusable());
        sb.append("; focused: ");
        sb.append(isFocused());
        sb.append("; selected: ");
        sb.append(isSelected());
        sb.append("; clickable: ");
        sb.append(isClickable());
        sb.append("; longClickable: ");
        sb.append(isLongClickable());
        sb.append("; enabled: ");
        sb.append(isEnabled());
        sb.append("; password: ");
        sb.append(isPassword());
        sb.append("; scrollable: " + isScrollable());
        sb.append("; [");
        int actions = getActions();
        while (actions != 0) {
            int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(actions);
            actions &= iNumberOfTrailingZeros ^ (-1);
            sb.append(cb(iNumberOfTrailingZeros));
            if (actions != 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
