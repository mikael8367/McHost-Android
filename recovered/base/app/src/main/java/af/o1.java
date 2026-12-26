package af;

import j0.a7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f726b;

    public /* synthetic */ o1(o3 o3Var, int i4) {
        this.f725a = i4;
        this.f726b = o3Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f725a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    a7.b(this.f726b.f732b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    StringBuilder sb2 = new StringBuilder("X ");
                    o3 o3Var = this.f726b;
                    sb2.append((int) o3Var.f733c);
                    sb2.append(" · Z ");
                    sb2.append((int) o3Var.f735e);
                    a7.b(sb2.toString(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
