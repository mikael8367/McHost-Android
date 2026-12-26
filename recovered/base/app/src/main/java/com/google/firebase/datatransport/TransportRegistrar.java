package com.google.firebase.datatransport;

import a7.f;
import android.content.Context;
import b7.a;
import bb.b;
import bb.c;
import bb.k;
import bb.u;
import cf.l3;
import com.google.firebase.components.ComponentRegistrar;
import d7.r;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f lambda$getComponents$0(c cVar) {
        r.b((Context) cVar.a(Context.class));
        return r.a().c(a.f2176f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f lambda$getComponents$1(c cVar) {
        r.b((Context) cVar.a(Context.class));
        return r.a().c(a.f2176f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f lambda$getComponents$2(c cVar) {
        r.b((Context) cVar.a(Context.class));
        return r.a().c(a.f2175e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        bb.a aVarB = b.b(f.class);
        aVarB.f2227a = LIBRARY_NAME;
        aVarB.a(k.c(Context.class));
        aVarB.C = new lb.a(9);
        b bVarB = aVarB.b();
        bb.a aVarA = b.a(new u(sb.a.class, f.class));
        aVarA.a(k.c(Context.class));
        aVarA.C = new lb.a(10);
        b bVarB2 = aVarA.b();
        bb.a aVarA2 = b.a(new u(sb.b.class, f.class));
        aVarA2.a(k.c(Context.class));
        aVarA2.C = new lb.a(11);
        return Arrays.asList(bVarB, bVarB2, aVarA2.b(), l3.s(LIBRARY_NAME, "19.0.0"));
    }
}
