package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class u extends v.a.AbstractC0157a<u> {
    public String value;

    public u(int i, String str) {
        super(i);
        this.value = str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(u uVar) {
        return this.value.compareTo(uVar.value);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return this.value.hashCode();
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof u) && compareTo((u) obj) == 0;
    }
}
