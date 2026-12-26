package kf;

import com.fatfrog.mchost.R;
import ef.p1;
import j0.a7;
import j0.c7;
import j0.d7;
import x.b1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25950b;

    public /* synthetic */ e(int i4, int i10) {
        this.f25949a = i10;
        this.f25950b = i4;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f25949a) {
            case 0:
                b1 Button = (b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button, "$this$Button");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    a7.b(p1.K(this.f25950b), null, of.k.f28724a, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 196992, 0, 131034);
                }
                break;
            case 1:
                b1 Button2 = (b1) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button2, "$this$Button");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    a7.b(p1.K(this.f25950b), null, of.k.f28724a, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 196992, 0, 131034);
                }
                break;
            default:
                y.c item = (y.c) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{Integer.valueOf(this.f25950b)}, R.string.t_cb05b0b01f, "Java %1$s or newer"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 0, 0, 65534);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
