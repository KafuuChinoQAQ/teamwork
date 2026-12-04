package com.bytedance.sdk.openadsdk.h.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.h.d;
import com.bytedance.sdk.openadsdk.h.e;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.bytedance.sdk.openadsdk.h.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f2109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashMap<String, File> f2110b = new LinkedHashMap<>(0, 0.75f, true);
    private final ReentrantReadWriteLock c = new ReentrantReadWriteLock();
    private final ReentrantReadWriteLock.ReadLock d = this.c.readLock();
    private final ReentrantReadWriteLock.WriteLock e = this.c.writeLock();
    private final Set<a> f = Collections.newSetFromMap(new ConcurrentHashMap());
    private volatile long g = 104857600;
    private volatile float h = 0.5f;
    private final b i = new b();
    private final Executor j = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new ArrayBlockingQueue(4), new ThreadFactory() { // from class: com.bytedance.sdk.openadsdk.h.a.c.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("DiskLruCache-cleanup-" + thread.getId());
            thread.setDaemon(true);
            return thread;
        }
    }, new RejectedExecutionHandler() { // from class: com.bytedance.sdk.openadsdk.h.a.c.2
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (e.c) {
                Log.w("TAG_PROXY_DiskLruCache", "clean up command rejected!");
            }
        }
    });
    private final Runnable k = new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.3
        @Override // java.lang.Runnable
        public void run() {
            c.this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.3.1
                @Override // java.lang.Runnable
                public void run() {
                    c.this.b(c.this.g);
                }
            });
        }
    };
    private final Handler l = new Handler(Looper.getMainLooper());

    public interface a {
        void a(String str);

        void a(Set<String> set);
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.f.add(aVar);
        }
    }

    public c(File file) throws IOException {
        String str;
        if (file == null || !file.exists() || !file.isDirectory() || !file.canRead() || !file.canWrite()) {
            if (file == null) {
                str = " dir null";
            } else {
                str = "exists: " + file.exists() + ", isDirectory: " + file.isDirectory() + ", canRead: " + file.canRead() + ", canWrite: " + file.canWrite();
            }
            throw new IOException("dir error!  " + str);
        }
        this.f2109a = file;
        this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.4
            @Override // java.lang.Runnable
            public void run() {
                c.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b() {
        this.e.lock();
        try {
            File[] fileArrListFiles = this.f2109a.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                final HashMap map = new HashMap(fileArrListFiles.length);
                ArrayList<File> arrayList = new ArrayList(fileArrListFiles.length);
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                        map.put(file, Long.valueOf(file.lastModified()));
                    }
                }
                Collections.sort(arrayList, new Comparator<File>() { // from class: com.bytedance.sdk.openadsdk.h.a.c.5
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        long jLongValue = ((Long) map.get(file2)).longValue() - ((Long) map.get(file3)).longValue();
                        if (jLongValue < 0) {
                            return -1;
                        }
                        return jLongValue > 0 ? 1 : 0;
                    }
                });
                for (File file2 : arrayList) {
                    this.f2110b.put(a(file2), file2);
                }
            }
            this.e.unlock();
            c();
        } catch (Throwable th) {
            this.e.unlock();
            throw th;
        }
    }

    public void a(long j) {
        this.g = j;
        c();
    }

    private void c() {
        this.l.removeCallbacks(this.k);
        this.l.postDelayed(this.k, 10000L);
    }

    public void a() {
        d.c().d();
        Context contextA = e.a();
        if (contextA != null) {
            com.bytedance.sdk.openadsdk.h.b.c.a(contextA).a(0);
        }
        this.l.removeCallbacks(this.k);
        this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.6
            @Override // java.lang.Runnable
            public void run() {
                c.this.b(0L);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.i.a(str);
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.i.b(str);
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public File c(String str) {
        this.d.lock();
        File file = this.f2110b.get(str);
        this.d.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.f2109a, str);
        this.e.lock();
        this.f2110b.put(str, file2);
        this.e.unlock();
        Iterator<a> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a(str);
        }
        c();
        return file2;
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public File d(String str) {
        if (!this.d.tryLock()) {
            return null;
        }
        File file = this.f2110b.get(str);
        this.d.unlock();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x00df A[LOOP:3: B:42:0x00d9->B:44:0x00df, LOOP_END] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(long j) {
        HashSet hashSet;
        Iterator<a> it;
        final HashSet hashSet2 = new HashSet();
        this.e.lock();
        long length = 0;
        try {
            try {
                Iterator<Map.Entry<String, File>> it2 = this.f2110b.entrySet().iterator();
                while (it2.hasNext()) {
                    length += it2.next().getValue().length();
                }
                if (length > j) {
                    long j2 = (long) (j * this.h);
                    hashSet = new HashSet();
                    try {
                        for (Map.Entry<String, File> entry : this.f2110b.entrySet()) {
                            File value = entry.getValue();
                            if (value != null && value.exists()) {
                                if (!this.i.c(a(value))) {
                                    long length2 = value.length();
                                    File file = new File(value.getAbsolutePath() + "-tmp");
                                    if (value.renameTo(file)) {
                                        hashSet2.add(file);
                                        length -= length2;
                                        hashSet.add(entry.getKey());
                                    }
                                }
                            } else {
                                hashSet.add(entry.getKey());
                            }
                            if (length <= j2) {
                                break;
                            }
                        }
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            this.f2110b.remove((String) it3.next());
                        }
                    } catch (Throwable th) {
                        th = th;
                        th.printStackTrace();
                    }
                    this.e.unlock();
                    it = this.f.iterator();
                    while (it.hasNext()) {
                        it.next().a(hashSet);
                    }
                    this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.7
                        @Override // java.lang.Runnable
                        public void run() {
                            Iterator it4 = hashSet2.iterator();
                            while (it4.hasNext()) {
                                try {
                                    ((File) it4.next()).delete();
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    });
                }
                this.e.unlock();
                return;
            } catch (Throwable th2) {
                this.e.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            hashSet = null;
        }
        th.printStackTrace();
        this.e.unlock();
        it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a(hashSet);
        }
        this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.c.7
            @Override // java.lang.Runnable
            public void run() {
                Iterator it4 = hashSet2.iterator();
                while (it4.hasNext()) {
                    try {
                        ((File) it4.next()).delete();
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    private String a(File file) {
        return file.getName();
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, Integer> f2121a;

        private b() {
            this.f2121a = new HashMap();
        }

        synchronized void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = this.f2121a.get(str);
                if (num == null) {
                    this.f2121a.put(str, 1);
                } else {
                    this.f2121a.put(str, Integer.valueOf(num.intValue() + 1));
                }
            }
        }

        synchronized void b(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = this.f2121a.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.f2121a.remove(str);
                } else {
                    this.f2121a.put(str, Integer.valueOf(num.intValue() - 1));
                }
            }
        }

        synchronized boolean c(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.f2121a.containsKey(str);
        }
    }
}
