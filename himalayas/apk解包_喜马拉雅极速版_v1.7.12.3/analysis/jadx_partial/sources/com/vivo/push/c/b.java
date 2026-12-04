package com.vivo.push.c;

/* JADX INFO: loaded from: classes.dex */
final class b extends com.vivo.push.v {
    b(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        boolean zB;
        com.vivo.push.model.b bVarA = com.vivo.push.util.r.a(this.f4386a);
        try {
            if (((com.vivo.push.b.d) yVar).d()) {
                zB = f.a(this.f4386a);
            } else {
                zB = f.b(this.f4386a);
            }
            if (zB) {
                com.vivo.push.model.b bVarA2 = com.vivo.push.util.r.a(this.f4386a);
                if (bVarA == null || bVarA2 == null || bVarA2.a() == null || !bVarA2.a().equals(bVarA.a())) {
                    if (bVarA != null && bVarA.a() != null) {
                        com.vivo.push.a.a.a(this.f4386a, bVarA.a(), new com.vivo.push.b.aa(bVarA.a()));
                    }
                    if (bVarA2 == null || bVarA2.a() == null) {
                        return;
                    }
                    com.vivo.push.a.a.a(this.f4386a, bVarA2.a(), new com.vivo.push.b.f());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
