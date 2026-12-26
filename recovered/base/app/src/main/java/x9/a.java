package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f35345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f35346d;

    public /* synthetic */ a(z zVar, String str, long j, int i4) {
        this.f35343a = i4;
        this.f35344b = str;
        this.f35345c = j;
        this.f35346d = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35343a) {
            case 0:
                z zVar = this.f35346d;
                zVar.x();
                String str = this.f35344b;
                w8.z.e(str);
                q.e eVar = zVar.f35863c;
                boolean zIsEmpty = eVar.isEmpty();
                long j = this.f35345c;
                if (zIsEmpty) {
                    zVar.f35864d = j;
                }
                Integer num = (Integer) eVar.get(str);
                if (num != null) {
                    eVar.put(str, Integer.valueOf(num.intValue() + 1));
                } else if (eVar.f30119c < 100) {
                    eVar.put(str, 1);
                    zVar.f35862b.put(str, Long.valueOf(j));
                } else {
                    t0 t0Var = ((j1) zVar.f20791a).f35599f;
                    j1.l(t0Var);
                    t0Var.E.e("Too many ads visible");
                }
                break;
            default:
                z zVar2 = this.f35346d;
                j1 j1Var = (j1) zVar2.f20791a;
                zVar2.x();
                String str2 = this.f35344b;
                w8.z.e(str2);
                q.e eVar2 = zVar2.f35863c;
                Integer num2 = (Integer) eVar2.get(str2);
                if (num2 == null) {
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.f(str2, "Call to endAdUnitExposure for unknown ad unit id");
                } else {
                    u2 u2Var = j1Var.H;
                    t0 t0Var3 = j1Var.f35599f;
                    j1.k(u2Var);
                    r2 r2VarB = u2Var.B(false);
                    int iIntValue = num2.intValue() - 1;
                    if (iIntValue != 0) {
                        eVar2.put(str2, Integer.valueOf(iIntValue));
                    } else {
                        eVar2.remove(str2);
                        q.e eVar3 = zVar2.f35862b;
                        Long l10 = (Long) eVar3.get(str2);
                        long j10 = this.f35345c;
                        if (l10 == null) {
                            j1.l(t0Var3);
                            t0Var3.f35750f.e("First ad unit exposure time was never set");
                        } else {
                            long jLongValue = j10 - l10.longValue();
                            eVar3.remove(str2);
                            zVar2.D(str2, jLongValue, r2VarB);
                        }
                        if (eVar2.isEmpty()) {
                            long j11 = zVar2.f35864d;
                            if (j11 != 0) {
                                zVar2.B(j10 - j11, r2VarB);
                                zVar2.f35864d = 0L;
                            } else {
                                j1.l(t0Var3);
                                t0Var3.f35750f.e("First ad exposure time was never set");
                            }
                        }
                    }
                }
                break;
        }
    }
}
