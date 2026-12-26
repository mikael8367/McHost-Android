package m0;

import java.util.ArrayList;
import l0.i1;
import l0.o1;
import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f28050d = new k(1, 2, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f28051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f28052f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28053c;

    static {
        int i4 = 1;
        f28051e = new k(i4, i4, 1);
        f28052f = new k(i4, i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i4, int i10, int i11) {
        super(i4, i10);
        this.f28053c = i11;
    }

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) {
        switch (this.f28053c) {
            case 0:
                Object objInvoke = ((kg.a) kVar.f(0)).invoke();
                l0.c cVar = (l0.c) kVar.f(1);
                kVar.e(0);
                cVar.getClass();
                w1Var.I(w1Var.c(cVar), objInvoke);
                eVar.getClass();
                eVar.f(objInvoke);
                break;
            case 1:
                l0.c cVar2 = (l0.c) kVar.f(0);
                int iE = kVar.e(0);
                eVar.r();
                cVar2.getClass();
                Object objU = w1Var.u(w1Var.c(cVar2));
                eVar.getClass();
                ((androidx.compose.ui.node.a) eVar.f25508d).w(iE, (androidx.compose.ui.node.a) objU);
                break;
            default:
                Object objF = kVar.f(0);
                int iE2 = kVar.e(0);
                if (objF instanceof o1) {
                    ((ArrayList) dVar.f34991c).add(((o1) objF).f26394a);
                }
                Object objA = w1Var.A(w1Var.f26464r, objF, iE2);
                if (objA instanceof o1) {
                    ((ArrayList) dVar.f34992d).add(((o1) objA).f26394a);
                } else if (objA instanceof i1) {
                    i1 i1Var = (i1) objA;
                    l0.t tVar = i1Var.f26294b;
                    if (tVar != null) {
                        tVar.u();
                    }
                    i1Var.f26294b = null;
                    i1Var.f26298f = null;
                    i1Var.f26299g = null;
                }
                break;
        }
    }

    @Override // m0.z
    public final String b(int i4) {
        switch (this.f28053c) {
            case 0:
                return i4 == 0 ? "insertIndex" : super.b(i4);
            case 1:
                return i4 == 0 ? "insertIndex" : super.b(i4);
            default:
                return i4 == 0 ? "groupSlotIndex" : super.b(i4);
        }
    }

    @Override // m0.z
    public final String c(int i4) {
        switch (this.f28053c) {
            case 0:
                if (i4 == 0) {
                    return "factory";
                }
                return i4 == 1 ? "groupAnchor" : super.c(i4);
            case 1:
                return i4 == 0 ? "groupAnchor" : super.c(i4);
            default:
                return i4 == 0 ? "value" : super.c(i4);
        }
    }
}
