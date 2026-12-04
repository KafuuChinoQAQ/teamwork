package com.vivo.push.b;

import com.coloros.mcssdk.mode.CommandMessage;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ab extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<String> f4246a;

    @Override // com.vivo.push.b.c, com.vivo.push.y
    public final String toString() {
        return "TagCommand";
    }

    public ab(boolean z, String str, String str2, ArrayList<String> arrayList) {
        super(z ? 2004 : 2005, str, str2);
        this.f4246a = arrayList;
    }

    @Override // com.vivo.push.b.c, com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a(CommandMessage.TYPE_TAGS, (Serializable) this.f4246a);
    }

    @Override // com.vivo.push.b.c, com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f4246a = aVar.b(CommandMessage.TYPE_TAGS);
    }
}
