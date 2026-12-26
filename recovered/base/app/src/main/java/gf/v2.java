package gf;

import qf.f6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f22819b;

    public /* synthetic */ v2(l0.t0 t0Var, int i4) {
        this.f22818a = i4;
        this.f22819b = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        int i4 = this.f22818a;
        vf.r rVar = vf.r.f34459a;
        l0.t0 t0Var = this.f22819b;
        switch (i4) {
            case 0:
                t0Var.setValue(Boolean.valueOf(!((Boolean) t0Var.getValue()).booleanValue()));
                break;
            case 1:
                t0Var.setValue(Boolean.TRUE);
                break;
            case 2:
                t0Var.setValue(Boolean.FALSE);
                break;
            case 3:
                t0Var.setValue(Boolean.FALSE);
                break;
            case 4:
                t0Var.setValue(Boolean.FALSE);
                break;
            case 5:
                t0Var.setValue(Boolean.TRUE);
                break;
            case 6:
                t0Var.setValue(Boolean.FALSE);
                break;
            case 7:
                t0Var.setValue(Boolean.TRUE);
                break;
            case 8:
                t0Var.setValue(Boolean.valueOf(!((Boolean) t0Var.getValue()).booleanValue()));
                break;
            case 9:
                t0Var.setValue(Boolean.FALSE);
                break;
            case 10:
                t0Var.setValue(null);
                break;
            case 11:
                t0Var.setValue(Boolean.FALSE);
                break;
            case 12:
                xg.h1 h1Var = f6.f30644a;
                long jLongValue = ((Number) t0Var.getValue()).longValue();
                long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
                xg.h1 h1Var2 = f6.f30644a;
                Long lValueOf = Long.valueOf(jCurrentTimeMillis + jLongValue);
                h1Var2.getClass();
                h1Var2.k(null, lValueOf);
                break;
            case 13:
                t0Var.setValue("switch");
                break;
            case 14:
                t0Var.setValue("out");
                break;
            case 15:
                t0Var.setValue(Boolean.valueOf(!((Boolean) t0Var.getValue()).booleanValue()));
                break;
            case 16:
                t0Var.setValue(Boolean.valueOf(!((Boolean) t0Var.getValue()).booleanValue()));
                break;
            case 17:
                t0Var.setValue(null);
                break;
            case 18:
                t0Var.setValue(Boolean.FALSE);
                break;
            case 19:
                t0Var.setValue(null);
                break;
            case 20:
                t0Var.setValue(null);
                break;
            case 21:
                t0Var.setValue(kf.k0.f26004a);
                break;
            case 22:
                t0Var.setValue(kf.k0.f26005b);
                break;
            case 23:
                t0Var.setValue(Boolean.TRUE);
                break;
            case 24:
                t0Var.setValue(Boolean.TRUE);
                break;
            case 25:
                t0Var.setValue(Boolean.FALSE);
                break;
            case 26:
                t0Var.setValue(Boolean.TRUE);
                break;
            case 27:
                t0Var.setValue(Boolean.FALSE);
                break;
            case 28:
                t0Var.setValue(Boolean.FALSE);
                break;
            default:
                t0Var.setValue(Boolean.FALSE);
                break;
        }
        return rVar;
    }
}
