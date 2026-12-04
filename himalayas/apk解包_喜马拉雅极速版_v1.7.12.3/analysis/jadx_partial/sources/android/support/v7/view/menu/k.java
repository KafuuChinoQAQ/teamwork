package android.support.v7.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* JADX INFO: loaded from: classes.dex */
class k implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, r.a {
    private r.a abi;
    private android.support.v7.app.d aci;
    h acj;
    private j kB;

    public k(j jVar) {
        this.kB = jVar;
    }

    public void e(IBinder iBinder) {
        j jVar = this.kB;
        android.support.v7.app.d.a aVar = new android.support.v7.app.d.a(jVar.getContext());
        this.acj = new h(aVar.getContext(), android.support.v7.a.a.g.abc_list_menu_item_layout);
        this.acj.a(this);
        this.kB.a(this.acj);
        aVar.a(this.acj.getAdapter(), this);
        View viewLz = jVar.lz();
        if (viewLz != null) {
            aVar.bu(viewLz);
        } else {
            aVar.o(jVar.ly()).o(jVar.lx());
        }
        aVar.a(this);
        this.aci = aVar.jg();
        this.aci.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.aci.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
        this.aci.show();
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.aci.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.aci.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.kB.ar(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.kB.performShortcut(i, keyEvent, 0);
    }

    public void dismiss() {
        android.support.v7.app.d dVar = this.aci;
        if (dVar != null) {
            dVar.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.acj.a(this.kB, true);
    }

    @Override // android.support.v7.view.menu.r.a
    public void a(j jVar, boolean z) {
        if (z || jVar == this.kB) {
            dismiss();
        }
        r.a aVar = this.abi;
        if (aVar != null) {
            aVar.a(jVar, z);
        }
    }

    @Override // android.support.v7.view.menu.r.a
    public boolean d(j jVar) {
        r.a aVar = this.abi;
        if (aVar != null) {
            return aVar.d(jVar);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.kB.a((l) this.acj.getAdapter().getItem(i), 0);
    }
}
