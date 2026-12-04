package com.tencent.open.a;

import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class g implements Iterable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentLinkedQueue<String> f3539a;
    private AtomicInteger bhh;

    public g() {
        this.f3539a = null;
        this.bhh = null;
        this.f3539a = new ConcurrentLinkedQueue<>();
        this.bhh = new AtomicInteger(0);
    }

    public int a(String str) {
        int length = str.length();
        this.f3539a.add(str);
        return this.bhh.addAndGet(length);
    }

    public void a(Writer writer, char[] cArr) throws IOException {
        if (writer == null || cArr == null || cArr.length == 0) {
            return;
        }
        int length = cArr.length;
        int i = length;
        int i2 = 0;
        for (String str : this) {
            int length2 = str.length();
            int i3 = 0;
            while (length2 > 0) {
                int i4 = i > length2 ? length2 : i;
                i3 += i4;
                str.getChars(i3, i3, cArr, i2);
                i -= i4;
                i2 += i4;
                length2 -= i4;
                if (i == 0) {
                    writer.write(cArr, 0, length);
                    i = length;
                    i2 = 0;
                }
            }
        }
        if (i2 > 0) {
            writer.write(cArr, 0, i2);
        }
        writer.flush();
    }

    public int a() {
        return this.bhh.get();
    }

    public void b() {
        this.f3539a.clear();
        this.bhh.set(0);
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return this.f3539a.iterator();
    }
}
