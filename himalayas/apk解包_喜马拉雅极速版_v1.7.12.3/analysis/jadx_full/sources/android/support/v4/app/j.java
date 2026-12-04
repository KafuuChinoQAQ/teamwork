package android.support.v4.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    public interface a {
        int getId();
    }

    public static abstract class b {
        public void onFragmentActivityCreated(j jVar, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentAttached(j jVar, Fragment fragment, Context context) {
        }

        public void onFragmentCreated(j jVar, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentDestroyed(j jVar, Fragment fragment) {
        }

        public void onFragmentDetached(j jVar, Fragment fragment) {
        }

        public void onFragmentPaused(j jVar, Fragment fragment) {
        }

        public void onFragmentPreAttached(j jVar, Fragment fragment, Context context) {
        }

        public void onFragmentPreCreated(j jVar, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentResumed(j jVar, Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(j jVar, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentStarted(j jVar, Fragment fragment) {
        }

        public void onFragmentStopped(j jVar, Fragment fragment) {
        }

        public void onFragmentViewCreated(j jVar, Fragment fragment, View view, Bundle bundle) {
        }

        public void onFragmentViewDestroyed(j jVar, Fragment fragment) {
        }
    }

    public interface c {
        void onBackStackChanged();
    }

    public abstract Fragment Z(String str);

    public abstract void a(Bundle bundle, String str, Fragment fragment);

    public abstract void a(b bVar);

    public abstract void a(b bVar, boolean z);

    public abstract Fragment bb(int i);

    public abstract a bc(int i);

    public abstract Fragment d(Bundle bundle, String str);

    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract boolean executePendingTransactions();

    public abstract o fK();

    public abstract int getBackStackEntryCount();

    public abstract List<Fragment> getFragments();

    public abstract Fragment.SavedState i(Fragment fragment);

    public abstract boolean isStateSaved();

    public abstract void popBackStack(int i, int i2);

    public abstract boolean popBackStackImmediate();
}
