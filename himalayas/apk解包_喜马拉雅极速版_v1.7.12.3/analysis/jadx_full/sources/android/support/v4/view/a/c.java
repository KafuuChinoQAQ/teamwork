package android.support.v4.view.a;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private final Object OQ;

    public android.support.v4.view.a.b cc(int i) {
        return null;
    }

    public android.support.v4.view.a.b cd(int i) {
        return null;
    }

    public List<android.support.v4.view.a.b> findAccessibilityNodeInfosByText(String str, int i) {
        return null;
    }

    public boolean performAction(int i, int i2, Bundle bundle) {
        return false;
    }

    static class a extends AccessibilityNodeProvider {
        final c OR;

        a(c cVar) {
            this.OR = cVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            android.support.v4.view.a.b bVarCc = this.OR.cc(i);
            if (bVarCc == null) {
                return null;
            }
            return bVarCc.hV();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<android.support.v4.view.a.b> listFindAccessibilityNodeInfosByText = this.OR.findAccessibilityNodeInfosByText(str, i);
            if (listFindAccessibilityNodeInfosByText == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listFindAccessibilityNodeInfosByText.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(listFindAccessibilityNodeInfosByText.get(i2).hV());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.OR.performAction(i, i2, bundle);
        }
    }

    static class b extends a {
        b(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            android.support.v4.view.a.b bVarCd = this.OR.cd(i);
            if (bVarCd == null) {
                return null;
            }
            return bVarCd.hV();
        }
    }

    public c() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.OQ = new b(this);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.OQ = new a(this);
        } else {
            this.OQ = null;
        }
    }

    public c(Object obj) {
        this.OQ = obj;
    }

    public Object hW() {
        return this.OQ;
    }
}
