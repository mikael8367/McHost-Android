package com.google.firebase.auth;

import bb.b;
import bb.c;
import bb.k;
import bb.u;
import cf.l3;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import ra.e;
import xa.d;
import ya.a;
import za.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseAuthRegistrar implements ComponentRegistrar {
    public static /* synthetic */ x lambda$getComponents$0(u uVar, u uVar2, u uVar3, u uVar4, u uVar5, c cVar) {
        return new x((e) cVar.a(e.class), cVar.c(a.class), cVar.c(zb.e.class), (Executor) cVar.d(uVar), (Executor) cVar.d(uVar2), (Executor) cVar.d(uVar3), (ScheduledExecutorService) cVar.d(uVar4), (Executor) cVar.d(uVar5));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        u uVar = new u(xa.a.class, Executor.class);
        u uVar2 = new u(xa.b.class, Executor.class);
        u uVar3 = new u(xa.c.class, Executor.class);
        u uVar4 = new u(xa.c.class, ScheduledExecutorService.class);
        u uVar5 = new u(d.class, Executor.class);
        bb.a aVar = new bb.a(x.class, new Class[]{ab.a.class});
        aVar.a(k.c(e.class));
        aVar.a(new k(1, 1, zb.e.class));
        aVar.a(new k(uVar, 1, 0));
        aVar.a(new k(uVar2, 1, 0));
        aVar.a(new k(uVar3, 1, 0));
        aVar.a(new k(uVar4, 1, 0));
        aVar.a(new k(uVar5, 1, 0));
        aVar.a(k.a(a.class));
        we.d dVar = new we.d(16);
        dVar.f34990b = uVar;
        dVar.f34991c = uVar2;
        dVar.f34992d = uVar3;
        dVar.f34993e = uVar4;
        dVar.f34994f = uVar5;
        aVar.C = dVar;
        b bVarB = aVar.b();
        zb.d dVar2 = new zb.d(0);
        bb.a aVarB = b.b(zb.d.class);
        aVarB.f2229c = 1;
        aVarB.C = new b7.b(dVar2, 1);
        return Arrays.asList(bVarB, aVarB.b(), l3.s("fire-auth", "24.2.0"));
    }
}
