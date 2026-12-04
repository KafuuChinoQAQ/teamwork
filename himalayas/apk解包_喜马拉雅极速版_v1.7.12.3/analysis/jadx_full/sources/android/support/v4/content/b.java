package android.support.v4.content;

import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class b<D> {
    a<D> GH;
    boolean GI;
    boolean GJ;
    boolean GK;
    boolean GL;
    int kF;
    boolean zH;

    public interface a<D> {
    }

    protected void onAbandon() {
    }

    protected boolean onCancelLoad() {
        return false;
    }

    protected void onReset() {
    }

    protected void onStartLoading() {
    }

    protected void onStopLoading() {
    }

    public void a(a<D> aVar) {
        a<D> aVar2 = this.GH;
        if (aVar2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (aVar2 != aVar) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.GH = null;
    }

    public final void startLoading() {
        this.zH = true;
        this.GJ = false;
        this.GI = false;
        onStartLoading();
    }

    public boolean cancelLoad() {
        return onCancelLoad();
    }

    public void stopLoading() {
        this.zH = false;
        onStopLoading();
    }

    public void abandon() {
        this.GI = true;
        onAbandon();
    }

    public void reset() {
        onReset();
        this.GJ = true;
        this.zH = false;
        this.GI = false;
        this.GK = false;
        this.GL = false;
    }

    public String dataToString(D d) {
        StringBuilder sb = new StringBuilder(64);
        android.support.v4.f.d.a(d, sb);
        sb.append("}");
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        android.support.v4.f.d.a(this, sb);
        sb.append(" id=");
        sb.append(this.kF);
        sb.append("}");
        return sb.toString();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.kF);
        printWriter.print(" mListener=");
        printWriter.println(this.GH);
        if (this.zH || this.GK || this.GL) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.zH);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.GK);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.GL);
        }
        if (this.GI || this.GJ) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.GI);
            printWriter.print(" mReset=");
            printWriter.println(this.GJ);
        }
    }
}
