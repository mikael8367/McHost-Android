package d0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z1 f19154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0.k1 f19155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g2.u f19156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f0.n1 f19159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g2.o f19160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c2 f19161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p0 f19162i;
    public final w0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final kg.c f19163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19164l;

    public o1(z1 z1Var, f0.k1 k1Var, g2.u uVar, boolean z2, boolean z8, f0.n1 n1Var, g2.o oVar, c2 c2Var, p0 p0Var, kg.c cVar) {
        w0 w0Var = z0.f19266a;
        this.f19154a = z1Var;
        this.f19155b = k1Var;
        this.f19156c = uVar;
        this.f19157d = z2;
        this.f19158e = z8;
        this.f19159f = n1Var;
        this.f19160g = oVar;
        this.f19161h = c2Var;
        this.f19162i = p0Var;
        this.j = w0Var;
        this.f19163k = cVar;
        this.f19164l = 1;
    }

    public final void a(List list) {
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = this.f19154a.f19271d;
        ArrayList arrayListP0 = wf.m.P0(list);
        arrayListP0.add(0, new g2.k());
        this.f19163k.invoke(fVar.f(arrayListP0));
    }
}
