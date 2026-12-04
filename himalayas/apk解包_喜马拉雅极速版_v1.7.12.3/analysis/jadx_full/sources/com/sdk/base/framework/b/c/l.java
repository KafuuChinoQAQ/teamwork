package com.sdk.base.framework.b.c;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class l<E> extends AbstractQueue<E> implements Serializable, BlockingQueue<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient a<E> f3001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3002b;
    private final AtomicInteger c;
    private transient a<E> d;
    private final ReentrantLock e;
    private final Condition f;
    private final ReentrantLock g;
    private final Condition h;

    public l() {
        this(Integer.MAX_VALUE);
    }

    private l(int i) {
        this.c = new AtomicInteger();
        this.e = new ReentrantLock();
        this.f = this.e.newCondition();
        this.g = new ReentrantLock();
        this.h = this.g.newCondition();
        this.f3002b = Integer.MAX_VALUE;
        a<E> aVar = new a<>(null);
        this.f3001a = aVar;
        this.d = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized E a(a<E> aVar) {
        try {
            if (aVar == 0) {
                a<E> aVar2 = this.f3001a;
                a<E> aVar3 = (a<E>) aVar2.f2985a;
                aVar2.f2985a = aVar2;
                this.f3001a = aVar3;
                E eB = aVar3.b();
                aVar3.a(null);
                return eB;
            }
            boolean z = false;
            for (a aVar4 = this.f3001a; aVar4.f2985a != null; aVar4 = aVar4.f2985a) {
                a<T> aVar5 = aVar4.f2985a;
                if (aVar5.a() - 1 > aVar.a() - 1) {
                    aVar4.f2985a = aVar;
                    aVar.f2985a = aVar5;
                    z = true;
                    break;
                }
            }
            if (!z) {
                this.d.f2985a = aVar;
                this.d = aVar;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void c() {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            this.f.signal();
        } finally {
            reentrantLock.unlock();
        }
    }

    private void d() {
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            this.h.signal();
        } finally {
            reentrantLock.unlock();
        }
    }

    final void a() {
        this.g.lock();
        this.e.lock();
    }

    final void a(a<E> aVar, a<E> aVar2) {
        aVar.a(null);
        aVar2.f2985a = aVar.f2985a;
        if (this.d == aVar) {
            this.d = aVar2;
        }
        if (this.c.getAndDecrement() == this.f3002b) {
            this.h.signal();
        }
    }

    final void b() {
        this.e.unlock();
        this.g.unlock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.sdk.base.framework.b.c.a, com.sdk.base.framework.b.c.a<T>] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        a();
        try {
            ?? r0 = this.f3001a;
            while (true) {
                a aVar = r0.f2985a;
                if (aVar == null) {
                    break;
                }
                r0.f2985a = r0;
                aVar.a(null);
                r0 = (a<E>) aVar;
            }
            this.f3001a = this.d;
            if (this.c.getAndSet(0) == this.f3002b) {
                this.h.signal();
            }
        } finally {
            b();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        a();
        try {
            a aVar = this.f3001a;
            do {
                aVar = aVar.f2985a;
                if (aVar == null) {
                    return false;
                }
            } while (!obj.equals(aVar.b()));
            return true;
        } finally {
            b();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super E> collection) {
        return drainTo(collection, Integer.MAX_VALUE);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection<? super E> collection, int i) {
        if (collection == null) {
            throw new NullPointerException();
        }
        if (collection == this) {
            throw new IllegalArgumentException();
        }
        boolean z = false;
        if (i <= 0) {
            return 0;
        }
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            int iMin = Math.min(i, this.c.get());
            a<E> aVar = this.f3001a;
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    a aVar2 = aVar.f2985a;
                    collection.add((Object) aVar2.b());
                    aVar2.a(null);
                    aVar.f2985a = (a<T>) aVar;
                    i2++;
                    aVar = (a<E>) aVar2;
                } catch (Throwable th) {
                    if (i2 > 0) {
                        this.f3001a = (a<E>) aVar;
                        if (this.c.getAndAdd(-i2) == this.f3002b) {
                        }
                    }
                    throw th;
                }
            }
            if (i2 > 0) {
                this.f3001a = (a<E>) aVar;
                if (this.c.getAndAdd(-i2) == this.f3002b) {
                    z = true;
                }
            }
            reentrantLock.unlock();
            if (z) {
                d();
            }
            return iMin;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            if (0 != 0) {
                d();
            }
            throw th2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new m(this);
    }

    @Override // java.util.Queue, java.util.concurrent.BlockingQueue
    public final boolean offer(E e) {
        if (e == null) {
            throw new NullPointerException();
        }
        AtomicInteger atomicInteger = this.c;
        if (atomicInteger.get() == this.f3002b) {
            return false;
        }
        int andIncrement = -1;
        a<E> aVar = new a<>(e);
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            if (atomicInteger.get() < this.f3002b) {
                a(aVar);
                andIncrement = atomicInteger.getAndIncrement();
                if (andIncrement + 1 < this.f3002b) {
                    this.h.signal();
                }
            }
            reentrantLock.unlock();
            if (andIncrement == 0) {
                c();
            }
            return andIncrement >= 0;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.BlockingQueue
    public final boolean offer(E e, long j, TimeUnit timeUnit) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.g;
        AtomicInteger atomicInteger = this.c;
        reentrantLock.lockInterruptibly();
        while (atomicInteger.get() == this.f3002b) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.h.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        a(new a<>(e));
        int andIncrement = atomicInteger.getAndIncrement();
        if (andIncrement + 1 < this.f3002b) {
            this.h.signal();
        }
        reentrantLock.unlock();
        if (andIncrement != 0) {
            return true;
        }
        c();
        return true;
    }

    @Override // java.util.Queue
    public final E peek() {
        if (this.c.get() == 0) {
            return null;
        }
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            a<E> aVar = this.f3001a.f2985a;
            if (aVar == null) {
                return null;
            }
            return aVar.b();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.Queue
    public final E poll() {
        AtomicInteger atomicInteger = this.c;
        E eA = null;
        if (atomicInteger.get() == 0) {
            return null;
        }
        int andDecrement = -1;
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (atomicInteger.get() > 0) {
                eA = a(null);
                andDecrement = atomicInteger.getAndDecrement();
                if (andDecrement > 1) {
                    this.f.signal();
                }
            }
            reentrantLock.unlock();
            if (andDecrement == this.f3002b) {
                d();
            }
            return eA;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.BlockingQueue
    public final E poll(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        AtomicInteger atomicInteger = this.c;
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lockInterruptibly();
        while (atomicInteger.get() == 0) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return null;
                }
                nanos = this.f.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        E eA = a(null);
        int andDecrement = atomicInteger.getAndDecrement();
        if (andDecrement > 1) {
            this.f.signal();
        }
        reentrantLock.unlock();
        if (andDecrement == this.f3002b) {
            d();
        }
        return eA;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.BlockingQueue
    public final void put(E e) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        a<E> aVar = new a<>(e);
        ReentrantLock reentrantLock = this.g;
        AtomicInteger atomicInteger = this.c;
        reentrantLock.lockInterruptibly();
        while (atomicInteger.get() == this.f3002b) {
            try {
                this.h.await();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        a(aVar);
        int andIncrement = atomicInteger.getAndIncrement();
        if (andIncrement + 1 < this.f3002b) {
            this.h.signal();
        }
        reentrantLock.unlock();
        if (andIncrement == 0) {
            c();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int remainingCapacity() {
        return this.f3002b - this.c.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final boolean remove(Object obj) {
        a aVar;
        if (obj == null) {
            return false;
        }
        a();
        try {
            a aVar2 = this.f3001a;
            do {
                aVar = aVar2;
                aVar2 = aVar2.f2985a;
                if (aVar2 == null) {
                    return false;
                }
            } while (!obj.equals(aVar2.b()));
            a(aVar2, aVar);
            return true;
        } finally {
            b();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.c.get();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.BlockingQueue
    public final E take() throws InterruptedException {
        AtomicInteger atomicInteger = this.c;
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lockInterruptibly();
        while (atomicInteger.get() == 0) {
            try {
                this.f.await();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        E eA = a(null);
        int andDecrement = atomicInteger.getAndDecrement();
        if (andDecrement > 1) {
            this.f.signal();
        }
        reentrantLock.unlock();
        if (andDecrement == this.f3002b) {
            d();
        }
        return eA;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        a();
        try {
            Object[] objArr = new Object[this.c.get()];
            int i = 0;
            a aVar = this.f3001a.f2985a;
            while (aVar != null) {
                int i2 = i + 1;
                objArr[i] = aVar.b();
                aVar = aVar.f2985a;
                i = i2;
            }
            b();
            return objArr;
        } catch (Throwable th) {
            b();
            throw th;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        a();
        try {
            int i = this.c.get();
            if (tArr.length < i) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
            }
            int i2 = 0;
            a aVar = this.f3001a.f2985a;
            while (aVar != null) {
                tArr[i2] = aVar.b();
                aVar = aVar.f2985a;
                i2++;
            }
            if (tArr.length > i2) {
                tArr[i2] = null;
            }
            return tArr;
        } finally {
            b();
        }
    }
}
