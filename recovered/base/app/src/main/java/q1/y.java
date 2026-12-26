package q1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m2.l f30238a = m2.l.f28119b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f30239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f30240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f30241d;

    public y(d0 d0Var) {
        this.f30241d = d0Var;
    }

    @Override // q1.j0
    public final i0 E(int i4, int i10, Map map, kg.c cVar) {
        if ((i4 & (-16777216)) == 0 && ((-16777216) & i10) == 0) {
            return new x(i4, i10, map, this, this.f30241d, cVar);
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.i(i4, i10, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215.").toString());
    }

    @Override // q1.o
    public final boolean V() {
        int i4 = this.f30241d.f30171a.T.f31861c;
        return i4 == 4 || i4 == 2;
    }

    @Override // m2.b
    public final float b() {
        return this.f30239b;
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f30240c;
    }

    @Override // q1.o
    public final m2.l getLayoutDirection() {
        return this.f30238a;
    }

    @Override // q1.z0
    public final List t(Object obj, kg.e eVar) {
        d0 d0Var = this.f30241d;
        d0Var.d();
        androidx.compose.ui.node.a aVar = d0Var.f30171a;
        int i4 = aVar.T.f31861c;
        if (i4 != 1 && i4 != 3 && i4 != 2 && i4 != 4) {
            throw new IllegalStateException("subcompose can only be used inside the measure or layout blocks");
        }
        HashMap map = d0Var.C;
        Object objJ = map.get(obj);
        if (objJ == null) {
            objJ = (androidx.compose.ui.node.a) d0Var.F.remove(obj);
            if (objJ != null) {
                int i10 = d0Var.K;
                if (i10 <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                d0Var.K = i10 - 1;
            } else {
                objJ = d0Var.j(obj);
                if (objJ == null) {
                    int i11 = d0Var.f30174d;
                    androidx.compose.ui.node.a aVar2 = new androidx.compose.ui.node.a(2);
                    aVar.H = true;
                    aVar.w(i11, aVar2);
                    aVar.H = false;
                    objJ = aVar2;
                }
            }
            map.put(obj, objJ);
        }
        androidx.compose.ui.node.a aVar3 = (androidx.compose.ui.node.a) objJ;
        if (wf.m.n0(d0Var.f30174d, aVar.o()) != aVar3) {
            int i12 = ((n0.c) aVar.o()).f28275a.i(aVar3);
            int i13 = d0Var.f30174d;
            if (i12 < i13) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i13 != i12) {
                aVar.H = true;
                aVar.G(i12, i13, 1);
                aVar.H = false;
            }
        }
        d0Var.f30174d++;
        d0Var.g(aVar3, obj, eVar);
        return (i4 == 1 || i4 == 3) ? aVar3.l() : aVar3.k();
    }
}
