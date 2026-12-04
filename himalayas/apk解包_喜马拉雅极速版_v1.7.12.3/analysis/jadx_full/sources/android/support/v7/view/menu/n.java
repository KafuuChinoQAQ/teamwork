package android.support.v7.view.menu;

import android.content.Context;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class n extends m {
    n(Context context, android.support.v4.b.a.b bVar) {
        super(context, bVar);
    }

    @Override // android.support.v7.view.menu.m
    m.a a(ActionProvider actionProvider) {
        return new a(this.mContext, actionProvider);
    }

    class a extends m.a implements ActionProvider.VisibilityListener {
        android.support.v4.view.b.InterfaceC0026b acC;

        public a(Context context, ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        @Override // android.support.v4.view.b
        public View onCreateActionView(MenuItem menuItem) {
            return this.acz.onCreateActionView(menuItem);
        }

        @Override // android.support.v4.view.b
        public boolean overridesItemVisibility() {
            return this.acz.overridesItemVisibility();
        }

        @Override // android.support.v4.view.b
        public boolean isVisible() {
            return this.acz.isVisible();
        }

        @Override // android.support.v4.view.b
        public void a(android.support.v4.view.b.InterfaceC0026b interfaceC0026b) {
            this.acC = interfaceC0026b;
            this.acz.setVisibilityListener(interfaceC0026b != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            android.support.v4.view.b.InterfaceC0026b interfaceC0026b = this.acC;
            if (interfaceC0026b != null) {
                interfaceC0026b.onActionProviderVisibilityChanged(z);
            }
        }
    }
}
