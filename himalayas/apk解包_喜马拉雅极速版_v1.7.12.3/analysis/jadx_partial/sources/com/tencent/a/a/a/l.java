package com.tencent.a.a.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l extends v.a.AbstractC0157a<l> {
    public byte[] data;

    public l(int i, byte[] bArr) {
        super(i);
        this.data = bArr;
    }

    public com.tencent.a.a.a.b.a Gv() {
        return new com.tencent.a.a.a.b.a() { // from class: com.tencent.a.a.a.l.1
            private int position = 0;

            @Override // com.tencent.a.a.a.b.a
            public byte readByte() {
                byte[] bArr = l.this.data;
                int i = this.position;
                this.position = i + 1;
                return bArr[i];
            }
        };
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return com.tencent.a.a.a.b.c.d(this.data, lVar.data);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return Arrays.hashCode(this.data);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof l) && compareTo((l) obj) == 0;
    }
}
