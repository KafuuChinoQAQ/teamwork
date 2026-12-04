package android.support.v7.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public class an extends android.support.v4.view.a {
    final RecyclerView aiY;
    final android.support.v4.view.a aok = new a(this);

    public an(RecyclerView recyclerView) {
        this.aiY = recyclerView;
    }

    boolean shouldIgnore() {
        return this.aiY.oX();
    }

    @Override // android.support.v4.view.a
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        if (shouldIgnore() || this.aiY.getLayoutManager() == null) {
            return false;
        }
        return this.aiY.getLayoutManager().performAccessibilityAction(i, bundle);
    }

    @Override // android.support.v4.view.a
    public void a(View view, android.support.v4.view.a.b bVar) {
        super.a(view, bVar);
        bVar.setClassName(RecyclerView.class.getName());
        if (shouldIgnore() || this.aiY.getLayoutManager() == null) {
            return;
        }
        this.aiY.getLayoutManager().b(bVar);
    }

    @Override // android.support.v4.view.a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(RecyclerView.class.getName());
        if (!(view instanceof RecyclerView) || shouldIgnore()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    public android.support.v4.view.a pL() {
        return this.aok;
    }

    public static class a extends android.support.v4.view.a {
        final an aol;

        public a(an anVar) {
            this.aol = anVar;
        }

        @Override // android.support.v4.view.a
        public void a(View view, android.support.v4.view.a.b bVar) {
            super.a(view, bVar);
            if (this.aol.shouldIgnore() || this.aol.aiY.getLayoutManager() == null) {
                return;
            }
            this.aol.aiY.getLayoutManager().b(view, bVar);
        }

        @Override // android.support.v4.view.a
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (this.aol.shouldIgnore() || this.aol.aiY.getLayoutManager() == null) {
                return false;
            }
            return this.aol.aiY.getLayoutManager().a(view, i, bundle);
        }
    }
}
