package com.google.firebase.installations;

import a6.o;
import bb.c;
import bb.u;
import cb.k;
import cc.d;
import cf.l3;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import ra.e;
import xa.a;
import xa.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static d lambda$getComponents$0(c cVar) {
        return new cc.c((e) cVar.a(e.class), cVar.c(zb.e.class), (ExecutorService) cVar.d(new u(a.class, ExecutorService.class)), new k((Executor) cVar.d(new u(b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bb.b> getComponents() {
        bb.a aVarB = bb.b.b(d.class);
        aVarB.f2227a = LIBRARY_NAME;
        aVarB.a(bb.k.c(e.class));
        aVarB.a(bb.k.a(zb.e.class));
        aVarB.a(new bb.k(new u(a.class, ExecutorService.class), 1, 0));
        aVarB.a(new bb.k(new u(b.class, Executor.class), 1, 0));
        aVarB.C = new o(6);
        bb.b bVarB = aVarB.b();
        zb.d dVar = new zb.d(0);
        bb.a aVarB2 = bb.b.b(zb.d.class);
        aVarB2.f2229c = 1;
        aVarB2.C = new b7.b(dVar, 1);
        return Arrays.asList(bVarB, aVarB2.b(), l3.s(LIBRARY_NAME, "19.1.2"));
    }
}
