package com.bytedance.sdk.openadsdk.b;

import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.t;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements com.bytedance.sdk.openadsdk.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f1425a = Executors.newSingleThreadExecutor();

    protected abstract void a(List<File> list);

    protected abstract boolean a(long j, int i);

    protected abstract boolean a(File file, long j, int i);

    @Override // com.bytedance.sdk.openadsdk.b.a
    public void a(File file) throws IOException {
        this.f1425a.submit(new a(file));
    }

    public File a(String str, File file) throws IOException {
        return b(str, file);
    }

    private File b(String str, File file) {
        List<File> listA = k.a(file);
        if (listA == null || listA.size() <= 0) {
            return null;
        }
        for (File file2 : listA) {
            if (file2 != null && str.equals(file2.getName())) {
                t.e("TTFullScreenVideoAdImpl", "datastoreGet .........get cache video....");
                return file2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(File file) throws IOException {
        try {
            k.b(file);
        } catch (Throwable th) {
            t.a("LruDiskFile", "setLastModifiedNowError", th);
        }
        a(k.a(file.getParentFile()));
    }

    long b(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }

    private class a implements Callable<Void> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final File f1427b;

        private a(File file) {
            this.f1427b = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            b.this.b(this.f1427b);
            return null;
        }
    }
}
