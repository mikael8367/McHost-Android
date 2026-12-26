package g4;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f21922b;

    public b0(c0 c0Var, int i4) {
        this.f21922b = c0Var;
        this.f21921a = i4;
    }

    @Override // g4.a0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        c0 c0Var = this.f21922b;
        m mVar = c0Var.f21946w;
        int i4 = this.f21921a;
        if (mVar == null || i4 >= 0 || !mVar.g().N()) {
            return c0Var.O(arrayList, arrayList2, i4, 1);
        }
        return false;
    }
}
