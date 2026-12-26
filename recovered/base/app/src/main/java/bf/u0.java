package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f2751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2752d;

    public /* synthetic */ u0(long j, long j10, Object obj, int i4) {
        this.f2749a = i4;
        this.f2750b = j;
        this.f2751c = j10;
        this.f2752d = obj;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        switch (this.f2749a) {
            case 0:
                long j = this.f2750b;
                long j10 = this.f2751c;
                String str = (String) this.f2752d;
                g5.c cVarJ0 = ((g5.a) obj).j0("DELETE FROM remote_executions WHERE created<? OR (created<? AND id IN (SELECT id FROM remote_executions WHERE serverId=? ORDER BY created DESC LIMIT -1 OFFSET 1000))");
                try {
                    cVarJ0.e(1, j);
                    cVarJ0.e(2, j10);
                    if (str == null) {
                        cVarJ0.f(3);
                    } else {
                        cVarJ0.x(3, str);
                    }
                    cVarJ0.c0();
                } finally {
                    cVarJ0.close();
                }
                break;
            default:
                l0.h2 h2Var = (l0.h2) this.f2752d;
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                of.f0.p(Canvas, new of.d0(this.f2750b, this.f2751c, h2Var));
                break;
        }
        return vf.r.f34459a;
    }
}
