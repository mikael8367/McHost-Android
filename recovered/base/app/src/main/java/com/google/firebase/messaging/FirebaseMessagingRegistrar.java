package com.google.firebase.messaging;

import ac.a;
import bb.c;
import bb.k;
import bb.u;
import cc.d;
import cf.l3;
import com.google.firebase.components.ComponentRegistrar;
import ic.m;
import java.util.Arrays;
import java.util.List;
import ra.e;
import xc.b;
import zb.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(u uVar, c cVar) {
        e eVar = (e) cVar.a(e.class);
        if (cVar.a(a.class) == null) {
            return new FirebaseMessaging(eVar, cVar.c(b.class), cVar.c(f.class), (d) cVar.a(d.class), cVar.g(uVar), (yb.c) cVar.a(yb.c.class));
        }
        throw new ClassCastException();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bb.b> getComponents() {
        u uVar = new u(sb.b.class, a7.f.class);
        bb.a aVarB = bb.b.b(FirebaseMessaging.class);
        aVarB.f2227a = LIBRARY_NAME;
        aVarB.a(k.c(e.class));
        aVarB.a(new k(0, 0, a.class));
        aVarB.a(k.a(b.class));
        aVarB.a(k.a(f.class));
        aVarB.a(k.c(d.class));
        aVarB.a(new k(uVar, 0, 1));
        aVarB.a(k.c(yb.c.class));
        aVarB.C = new m(uVar, 0);
        aVarB.c(1);
        return Arrays.asList(aVarB.b(), l3.s(LIBRARY_NAME, "25.1.3"));
    }
}
