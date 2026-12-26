package r4;

import android.os.Bundle;
import cf.th;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@i0("navigation")
public class z extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0 f31405c;

    public z(k0 navigatorProvider) {
        kotlin.jvm.internal.m.f(navigatorProvider, "navigatorProvider");
        this.f31405c = navigatorProvider;
    }

    @Override // r4.j0
    public final void d(List list, d0 d0Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            v vVar = kVar.f31339b;
            kotlin.jvm.internal.m.d(vVar, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            x xVar = (x) vVar;
            Bundle bundleA = kVar.a();
            int i4 = xVar.F;
            String str = xVar.H;
            if (i4 == 0 && str == null) {
                StringBuilder sb2 = new StringBuilder("no start destination defined via app:startDestination for ");
                int i10 = xVar.f31393f;
                sb2.append(i10 != 0 ? String.valueOf(i10) : "the root navigation");
                throw new IllegalStateException(sb2.toString().toString());
            }
            v vVarH = str != null ? xVar.h(str, false) : xVar.g(i4, false);
            if (vVarH == null) {
                if (xVar.G == null) {
                    String strValueOf = xVar.H;
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(xVar.F);
                    }
                    xVar.G = strValueOf;
                }
                String str2 = xVar.G;
                kotlin.jvm.internal.m.c(str2);
                throw new IllegalArgumentException(s.f0.o("navigation destination ", str2, " is not a direct child of this NavGraph"));
            }
            j0 j0VarB = this.f31405c.b(vVarH.f31388a);
            m mVarB = b();
            Bundle bundleD = vVarH.d(bundleA);
            a0 a0Var = mVarB.f31357h;
            j0VarB.d(th.E(kj.e.k(a0Var.f31272a, vVarH, bundleD, a0Var.g(), a0Var.f31286p)), d0Var);
        }
    }

    @Override // r4.j0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public x a() {
        return new x(this);
    }
}
