package com.google.firebase;

import bb.a;
import bb.b;
import bb.k;
import bb.u;
import cf.th;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import ra.f;
import ug.y;
import xa.c;
import xa.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        a aVarA = b.a(new u(xa.a.class, y.class));
        aVarA.a(new k(new u(xa.a.class, Executor.class), 1, 0));
        aVarA.C = f.f31535b;
        b bVarB = aVarA.b();
        a aVarA2 = b.a(new u(c.class, y.class));
        aVarA2.a(new k(new u(c.class, Executor.class), 1, 0));
        aVarA2.C = f.f31536c;
        b bVarB2 = aVarA2.b();
        a aVarA3 = b.a(new u(xa.b.class, y.class));
        aVarA3.a(new k(new u(xa.b.class, Executor.class), 1, 0));
        aVarA3.C = f.f31537d;
        b bVarB3 = aVarA3.b();
        a aVarA4 = b.a(new u(d.class, y.class));
        aVarA4.a(new k(new u(d.class, Executor.class), 1, 0));
        aVarA4.C = f.f31538e;
        return th.F(bVarB, bVarB2, bVarB3, aVarA4.b());
    }
}
