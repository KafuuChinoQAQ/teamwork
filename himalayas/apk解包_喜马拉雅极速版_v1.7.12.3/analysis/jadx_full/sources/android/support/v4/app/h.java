package android.support.v4.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private final i<?> Ci;

    public static h a(i<?> iVar) {
        return new h(iVar);
    }

    private h(i<?> iVar) {
        this.Ci = iVar;
    }

    public j getSupportFragmentManager() {
        return this.Ci.fJ();
    }

    public Fragment Y(String str) {
        return this.Ci.Ch.Y(str);
    }

    public void h(Fragment fragment) {
        k kVar = this.Ci.Ch;
        i<?> iVar = this.Ci;
        kVar.a(iVar, iVar, fragment);
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.Ci.Ch.onCreateView(view, str, context, attributeSet);
    }

    public void noteStateNotSaved() {
        this.Ci.Ch.noteStateNotSaved();
    }

    public Parcelable saveAllState() {
        return this.Ci.Ch.saveAllState();
    }

    public void a(Parcelable parcelable, l lVar) {
        this.Ci.Ch.a(parcelable, lVar);
    }

    public l fH() {
        return this.Ci.Ch.fT();
    }

    public void dispatchCreate() {
        this.Ci.Ch.dispatchCreate();
    }

    public void dispatchActivityCreated() {
        this.Ci.Ch.dispatchActivityCreated();
    }

    public void dispatchStart() {
        this.Ci.Ch.dispatchStart();
    }

    public void dispatchResume() {
        this.Ci.Ch.dispatchResume();
    }

    public void dispatchPause() {
        this.Ci.Ch.dispatchPause();
    }

    public void dispatchStop() {
        this.Ci.Ch.dispatchStop();
    }

    public void fI() {
        this.Ci.Ch.fI();
    }

    public void dispatchDestroy() {
        this.Ci.Ch.dispatchDestroy();
    }

    public void dispatchMultiWindowModeChanged(boolean z) {
        this.Ci.Ch.dispatchMultiWindowModeChanged(z);
    }

    public void dispatchPictureInPictureModeChanged(boolean z) {
        this.Ci.Ch.dispatchPictureInPictureModeChanged(z);
    }

    public void dispatchConfigurationChanged(Configuration configuration) {
        this.Ci.Ch.dispatchConfigurationChanged(configuration);
    }

    public void dispatchLowMemory() {
        this.Ci.Ch.dispatchLowMemory();
    }

    public boolean dispatchCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        return this.Ci.Ch.dispatchCreateOptionsMenu(menu, menuInflater);
    }

    public boolean dispatchPrepareOptionsMenu(Menu menu) {
        return this.Ci.Ch.dispatchPrepareOptionsMenu(menu);
    }

    public boolean dispatchOptionsItemSelected(MenuItem menuItem) {
        return this.Ci.Ch.dispatchOptionsItemSelected(menuItem);
    }

    public boolean dispatchContextItemSelected(MenuItem menuItem) {
        return this.Ci.Ch.dispatchContextItemSelected(menuItem);
    }

    public void dispatchOptionsMenuClosed(Menu menu) {
        this.Ci.Ch.dispatchOptionsMenuClosed(menu);
    }

    public boolean execPendingActions() {
        return this.Ci.Ch.execPendingActions();
    }
}
