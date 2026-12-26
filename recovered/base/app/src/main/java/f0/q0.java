package f0;

import java.util.ArrayList;
import java.util.List;
import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h2 f21431b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(h2 h2Var, int i4) {
        super(0);
        this.f21430a = i4;
        this.f21431b = h2Var;
    }

    @Override // kg.a
    public final Object invoke() {
        int i4 = this.f21430a;
        h2 h2Var = this.f21431b;
        switch (i4) {
            case 0:
                return new c1.c(((c1.c) h2Var.getValue()).f2940a);
            case 1:
                t.k kVar = s0.f21442a;
                return new c1.c(((c1.c) h2Var.getValue()).f2940a);
            default:
                List list = (List) h2Var.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (kotlin.jvm.internal.m.a(((r4.k) obj).f31339b.f31388a, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
        }
    }
}
