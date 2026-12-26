package com.google.firebase.sessions;

import a7.f;
import ag.h;
import android.content.Context;
import bb.c;
import bb.k;
import bb.u;
import cc.d;
import cf.l3;
import cf.th;
import com.google.firebase.components.ComponentRegistrar;
import dd.g1;
import dd.i;
import dd.k0;
import dd.o;
import dd.q;
import dd.r;
import dd.s;
import dd.t;
import dd.u0;
import dd.v;
import dd.w;
import dd.w0;
import java.util.List;
import kotlin.jvm.internal.m;
import ra.e;
import ug.y;
import xa.a;
import xa.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final v Companion = new v();
    private static final u appContext = u.a(Context.class);
    private static final u firebaseApp = u.a(e.class);
    private static final u firebaseInstallationsApi = u.a(d.class);
    private static final u backgroundDispatcher = new u(a.class, y.class);
    private static final u blockingDispatcher = new u(b.class, y.class);
    private static final u transportFactory = u.a(f.class);
    private static final u firebaseSessionsComponent = u.a(q.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final o getComponents$lambda$0(c cVar) {
        return (o) ((i) ((q) cVar.d(firebaseSessionsComponent))).f19626p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q getComponents$lambda$1(c cVar) {
        Object objD = cVar.d(appContext);
        m.e(objD, "get(...)");
        Object objD2 = cVar.d(backgroundDispatcher);
        m.e(objD2, "get(...)");
        Object objD3 = cVar.d(blockingDispatcher);
        m.e(objD3, "get(...)");
        Object objD4 = cVar.d(firebaseApp);
        m.e(objD4, "get(...)");
        Object objD5 = cVar.d(firebaseInstallationsApi);
        m.e(objD5, "get(...)");
        bc.b bVarG = cVar.g(transportFactory);
        m.e(bVarG, "getProvider(...)");
        i iVar = new i();
        iVar.f19612a = k0.a((e) objD4);
        k0 k0VarA = k0.a((Context) objD);
        iVar.f19613b = k0VarA;
        iVar.f19614c = fd.a.a(new dd.m(k0VarA, 2));
        iVar.f19615d = fd.a.a(t.f19680a);
        iVar.f19616e = k0.a((d) objD5);
        iVar.f19617f = fd.a.a(new dd.m(iVar.f19612a, 1));
        k0 k0VarA2 = k0.a((h) objD3);
        iVar.f19618g = k0VarA2;
        iVar.f19619h = fd.a.a(new r(iVar.f19617f, k0VarA2));
        iVar.f19620i = k0.a((h) objD2);
        iVar.j = fd.a.a(new w0(iVar.f19614c, fd.a.a(new u0(iVar.f19615d, iVar.f19616e, iVar.f19617f, iVar.f19619h, fd.a.a(new s((fd.c) iVar.f19620i, iVar.f19615d, fd.a.a(new r(iVar.f19613b, iVar.f19618g, 0)))))), 1));
        fd.c cVarA = fd.a.a(t.f19681b);
        iVar.f19621k = cVarA;
        iVar.f19622l = fd.a.a(new w0(iVar.f19615d, cVarA, 0));
        int i4 = 0;
        iVar.f19623m = fd.a.a(new u0(iVar.f19612a, (fd.c) iVar.f19616e, iVar.j, fd.a.a(new dd.m(k0.a(bVarG), i4)), (fd.c) iVar.f19620i));
        iVar.f19624n = fd.a.a(new s(iVar.f19613b, (fd.c) iVar.f19618g, fd.a.a(new k0(iVar.f19622l, i4))));
        fd.c cVarA2 = fd.a.a(new g1(iVar.j, iVar.f19622l, iVar.f19623m, iVar.f19615d, iVar.f19624n, fd.a.a(new r(iVar.f19613b, iVar.f19621k, 1)), iVar.f19620i));
        iVar.f19625o = cVarA2;
        iVar.f19626p = fd.a.a(new w(iVar.f19612a, iVar.j, iVar.f19620i, fd.a.a(new k0(cVarA2, 1))));
        return iVar;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bb.b> getComponents() {
        bb.a aVarB = bb.b.b(o.class);
        aVarB.f2227a = LIBRARY_NAME;
        aVarB.a(k.b(firebaseSessionsComponent));
        aVarB.C = new a6.o(12);
        aVarB.c(2);
        bb.b bVarB = aVarB.b();
        bb.a aVarB2 = bb.b.b(q.class);
        aVarB2.f2227a = "fire-sessions-component";
        aVarB2.a(k.b(appContext));
        aVarB2.a(k.b(backgroundDispatcher));
        aVarB2.a(k.b(blockingDispatcher));
        aVarB2.a(k.b(firebaseApp));
        aVarB2.a(k.b(firebaseInstallationsApi));
        aVarB2.a(new k(transportFactory, 1, 1));
        aVarB2.C = new a6.o(13);
        return th.F(bVarB, aVarB2.b(), l3.s(LIBRARY_NAME, "3.0.8"));
    }
}
