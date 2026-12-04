package com.xiaomi.push;

import java.util.Comparator;
import org.apache.http.NameValuePair;

/* JADX INFO: loaded from: classes.dex */
final class cn implements Comparator<NameValuePair> {
    cn() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(NameValuePair nameValuePair, NameValuePair nameValuePair2) {
        return nameValuePair.getName().compareTo(nameValuePair2.getName());
    }
}
