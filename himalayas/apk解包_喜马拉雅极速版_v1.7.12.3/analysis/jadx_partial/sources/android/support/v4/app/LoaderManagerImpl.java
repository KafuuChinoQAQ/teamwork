package android.support.v4.app;

import android.os.Bundle;
import android.util.Log;
import com.tencent.smtt.sdk.TbsListener;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
class LoaderManagerImpl extends t {
    static boolean DEBUG = false;
    private final android.arch.lifecycle.e Fh;
    private final LoaderViewModel Fi;

    public static class a<D> extends android.arch.lifecycle.j<D> implements android.support.v4.content.b.a<D> {
        private android.arch.lifecycle.e Fh;
        private final Bundle Fj;
        private final android.support.v4.content.b<D> Fk;
        private b<D> Fl;
        private android.support.v4.content.b<D> Fm;
        private final int kF;

        android.support.v4.content.b<D> gj() {
            return this.Fk;
        }

        @Override // android.arch.lifecycle.LiveData
        protected void onActive() {
            if (LoaderManagerImpl.DEBUG) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.Fk.startLoading();
        }

        @Override // android.arch.lifecycle.LiveData
        protected void an() {
            if (LoaderManagerImpl.DEBUG) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.Fk.stopLoading();
        }

        void gi() {
            android.arch.lifecycle.e eVar = this.Fh;
            b<D> bVar = this.Fl;
            if (eVar == null || bVar == null) {
                return;
            }
            super.a(bVar);
            a(eVar, bVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.arch.lifecycle.LiveData
        public void a(android.arch.lifecycle.k<D> kVar) {
            super.a(kVar);
            this.Fh = null;
            this.Fl = null;
        }

        android.support.v4.content.b<D> N(boolean z) {
            if (LoaderManagerImpl.DEBUG) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.Fk.cancelLoad();
            this.Fk.abandon();
            b<D> bVar = this.Fl;
            if (bVar != null) {
                a(bVar);
                if (z) {
                    bVar.reset();
                }
            }
            this.Fk.a(this);
            if ((bVar != null && !bVar.gk()) || z) {
                this.Fk.reset();
                return this.Fm;
            }
            return this.Fk;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.kF);
            sb.append(" : ");
            android.support.v4.f.d.a(this.Fk, sb);
            sb.append("}}");
            return sb.toString();
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.kF);
            printWriter.print(" mArgs=");
            printWriter.println(this.Fj);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.Fk);
            this.Fk.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.Fl != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.Fl);
                this.Fl.dump(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(gj().dataToString(getValue()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(ao());
        }
    }

    static class b<D> implements android.arch.lifecycle.k<D> {
        private final android.support.v4.content.b<D> Fk;
        private final t.a<D> Fn;
        private boolean Fo;

        @Override // android.arch.lifecycle.k
        public void l(D d) {
            if (LoaderManagerImpl.DEBUG) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.Fk + ": " + this.Fk.dataToString(d));
            }
            this.Fn.a(this.Fk, d);
            this.Fo = true;
        }

        boolean gk() {
            return this.Fo;
        }

        void reset() {
            if (this.Fo) {
                if (LoaderManagerImpl.DEBUG) {
                    Log.v("LoaderManager", "  Resetting: " + this.Fk);
                }
                this.Fn.a(this.Fk);
            }
        }

        public String toString() {
            return this.Fn.toString();
        }

        public void dump(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.Fo);
        }
    }

    static class LoaderViewModel extends android.arch.lifecycle.m {
        private static final android.arch.lifecycle.n.a Fp = new android.arch.lifecycle.n.a() { // from class: android.support.v4.app.LoaderManagerImpl.LoaderViewModel.1
            @Override // android.arch.lifecycle.n.a
            public <T extends android.arch.lifecycle.m> T j(Class<T> cls) {
                return new LoaderViewModel();
            }
        };
        private android.support.v4.f.n<a> Fq = new android.support.v4.f.n<>();

        LoaderViewModel() {
        }

        static LoaderViewModel a(android.arch.lifecycle.o oVar) {
            return (LoaderViewModel) new android.arch.lifecycle.n(oVar, Fp).i(LoaderViewModel.class);
        }

        void gi() {
            int size = this.Fq.size();
            for (int i = 0; i < size; i++) {
                this.Fq.valueAt(i).gi();
            }
        }

        @Override // android.arch.lifecycle.m
        protected void as() {
            super.as();
            int size = this.Fq.size();
            for (int i = 0; i < size; i++) {
                this.Fq.valueAt(i).N(true);
            }
            this.Fq.clear();
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.Fq.size() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.Fq.size(); i++) {
                    a aVarValueAt = this.Fq.valueAt(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.Fq.keyAt(i));
                    printWriter.print(": ");
                    printWriter.println(aVarValueAt.toString());
                    aVarValueAt.dump(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
    }

    LoaderManagerImpl(android.arch.lifecycle.e eVar, android.arch.lifecycle.o oVar) {
        this.Fh = eVar;
        this.Fi = LoaderViewModel.a(oVar);
    }

    void gi() {
        this.Fi.gi();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        android.support.v4.f.d.a(this.Fh, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Override // android.support.v4.app.t
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.Fi.dump(str, fileDescriptor, printWriter, strArr);
    }
}
