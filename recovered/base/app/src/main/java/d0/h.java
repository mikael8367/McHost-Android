package d0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements q1.h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f19072b = new h(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f19073c = new h(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19074a;

    public /* synthetic */ h(int i4) {
        this.f19074a = i4;
    }

    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) {
        switch (this.f19074a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList.add(((q1.g0) list.get(i4)).B(j));
                }
                return j0Var.E(m2.a.h(j), m2.a.g(j), wf.u.f35061a, new af.y1(2, arrayList));
            default:
                return j0Var.E(m2.a.h(j), m2.a.g(j), wf.u.f35061a, k.f19102f);
        }
    }
}
