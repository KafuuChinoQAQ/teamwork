package com.sdk.base.framework.b.c;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: loaded from: classes.dex */
final class m<E> implements Iterator<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a<E> f3003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a<E> f3004b;
    private E c;
    private /* synthetic */ l d;

    m(l lVar) {
        this.d = lVar;
        lVar.a();
        try {
            this.f3003a = lVar.f3001a.f2985a;
            if (this.f3003a != null) {
                this.c = this.f3003a.b();
            }
        } finally {
            lVar.b();
        }
    }

    private a<E> a(a<E> aVar) {
        while (true) {
            a<E> aVar2 = aVar.f2985a;
            if (aVar2 == aVar) {
                return this.d.f3001a.f2985a;
            }
            if (aVar2 == null || aVar2.b() != null) {
                return aVar2;
            }
            aVar = aVar2;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3003a != null;
    }

    @Override // java.util.Iterator
    public final E next() {
        this.d.a();
        try {
            if (this.f3003a == null) {
                throw new NoSuchElementException();
            }
            E e = this.c;
            this.f3004b = this.f3003a;
            this.f3003a = a(this.f3003a);
            this.c = this.f3003a == null ? null : this.f3003a.b();
            this.d.b();
            return e;
        } catch (Throwable th) {
            this.d.b();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final void remove() {
        a aVar;
        if (this.f3004b == null) {
            throw new IllegalStateException();
        }
        this.d.a();
        try {
            a<E> aVar2 = this.f3004b;
            this.f3004b = null;
            a aVar3 = this.d.f3001a;
            do {
                aVar = aVar3;
                aVar3 = aVar3.f2985a;
                if (aVar3 != null) {
                }
            } while (aVar3 != aVar2);
            this.d.a(aVar3, aVar);
        } finally {
            this.d.b();
        }
    }
}
