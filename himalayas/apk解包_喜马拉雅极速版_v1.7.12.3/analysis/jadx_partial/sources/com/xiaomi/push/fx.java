package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class fx extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private gg f4678a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private gh f418a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Throwable f419a;

    public fx() {
        this.f4678a = null;
        this.f418a = null;
        this.f419a = null;
    }

    public fx(gg ggVar) {
        this.f4678a = null;
        this.f418a = null;
        this.f419a = null;
        this.f4678a = ggVar;
    }

    public fx(String str) {
        super(str);
        this.f4678a = null;
        this.f418a = null;
        this.f419a = null;
    }

    public fx(String str, Throwable th) {
        super(str);
        this.f4678a = null;
        this.f418a = null;
        this.f419a = null;
        this.f419a = th;
    }

    public fx(Throwable th) {
        this.f4678a = null;
        this.f418a = null;
        this.f419a = null;
        this.f419a = th;
    }

    public Throwable a() {
        return this.f419a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        gg ggVar;
        gh ghVar;
        String message = super.getMessage();
        if (message != null || (ghVar = this.f418a) == null) {
            return (message != null || (ggVar = this.f4678a) == null) ? message : ggVar.toString();
        }
        return ghVar.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f419a != null) {
            printStream.println("Nested Exception: ");
            this.f419a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f419a != null) {
            printWriter.println("Nested Exception: ");
            this.f419a.printStackTrace(printWriter);
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(": ");
        }
        gh ghVar = this.f418a;
        if (ghVar != null) {
            sb.append(ghVar);
        }
        gg ggVar = this.f4678a;
        if (ggVar != null) {
            sb.append(ggVar);
        }
        if (this.f419a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f419a);
        }
        return sb.toString();
    }
}
