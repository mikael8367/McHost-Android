package r1;

import java.util.HashSet;
import t1.s;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f31227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0.f f31228b = new n0.f(new s1.c[16]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n0.f f31229c = new n0.f(new h[16]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n0.f f31230d = new n0.f(new androidx.compose.ui.node.a[16]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n0.f f31231e = new n0.f(new h[16]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31232f;

    public d(s sVar) {
        this.f31227a = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void b(n nVar, h hVar, HashSet hashSet) {
        n nVar2 = nVar.f35301a;
        if (!nVar2.I) {
            throw new IllegalStateException("visitSubtreeIf called on an unattached node");
        }
        n0.f fVar = new n0.f(new n[16]);
        n nVar3 = nVar2.f35306f;
        if (nVar3 == null) {
            s1.f.b(fVar, nVar2);
        } else {
            fVar.b(nVar3);
        }
        while (fVar.k()) {
            n nVar4 = (n) fVar.m(fVar.f28283c - 1);
            if ((nVar4.f35304d & 32) != 0) {
                n nVar5 = nVar4;
                while (true) {
                    if (nVar5 != null) {
                        if ((nVar5.f35303c & 32) != 0) {
                            ?? F = nVar5;
                            ?? fVar2 = 0;
                            while (F != 0) {
                                if (F instanceof e) {
                                    e eVar = (e) F;
                                    if (eVar instanceof s1.c) {
                                        s1.c cVar = (s1.c) eVar;
                                        if ((cVar.J instanceof c) && cVar.L.contains(hVar)) {
                                            hashSet.add(eVar);
                                        }
                                    }
                                    if (eVar.R().f(hVar)) {
                                        break;
                                    }
                                } else if ((F.f35303c & 32) != 0 && (F instanceof s1.n)) {
                                    n nVar6 = ((s1.n) F).K;
                                    int i4 = 0;
                                    F = F;
                                    fVar2 = fVar2;
                                    while (nVar6 != null) {
                                        if ((nVar6.f35303c & 32) != 0) {
                                            i4++;
                                            fVar2 = fVar2;
                                            if (i4 == 1) {
                                                F = nVar6;
                                            } else {
                                                if (fVar2 == 0) {
                                                    fVar2 = new n0.f(new n[16]);
                                                }
                                                if (F != 0) {
                                                    fVar2.b(F);
                                                    F = 0;
                                                }
                                                fVar2.b(nVar6);
                                            }
                                        }
                                        nVar6 = nVar6.f35306f;
                                        F = F;
                                        fVar2 = fVar2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                F = s1.f.f(fVar2);
                            }
                        }
                        nVar5 = nVar5.f35306f;
                    }
                }
            }
            s1.f.b(fVar, nVar4);
        }
    }

    public final void a() {
        if (this.f31232f) {
            return;
        }
        this.f31232f = true;
        a2.a aVar = new a2.a(this, 29);
        n0.f fVar = this.f31227a.J0;
        if (fVar.g(aVar)) {
            return;
        }
        fVar.b(aVar);
    }
}
