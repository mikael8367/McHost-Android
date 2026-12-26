package af;

import com.fatfrog.mchost.R;
import j0.a7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c3 f645b;

    public /* synthetic */ k1(c3 c3Var, int i4) {
        this.f644a = i4;
        this.f645b = c3Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f644a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    a7.b(this.f645b.f487d, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    StringBuilder sb2 = new StringBuilder("X ");
                    c3 c3Var = this.f645b;
                    sb2.append((int) Math.floor(c3Var.f489f));
                    sb2.append(" · Z ");
                    sb2.append((int) Math.floor(c3Var.f490g));
                    a7.b(sb2.toString(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                break;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    of.f0.g(n3.b(this.f645b.f488e), null, null, of.k.f28729f, oVar3, 3120, 4);
                }
                break;
            default:
                l0.o oVar4 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    of.f0.g(androidx.datastore.preferences.protobuf.l1.g(), qf.c.b(new Object[]{this.f645b.f487d}, R.string.t_5fa4da8754, "Edit %1$s"), null, 0L, oVar4, 0, 12);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
