package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t1.r0 f26695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26696c;

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    public /* synthetic */ b0(t1.r0 r0Var, String str, int i4) {
        this.f26694a = i4;
        switch (i4) {
        }
        int i10 = x.f0.f35157b;
        this.f26695b = r0Var;
        this.f26696c = str;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f26694a) {
            case 0:
                try {
                    this.f26695b.a(this.f26696c);
                } catch (Throwable th2) {
                    cf.n5.i(th2);
                }
                break;
            case 1:
                try {
                    this.f26695b.a(this.f26696c);
                } catch (Throwable th3) {
                    cf.n5.i(th3);
                }
                break;
            case 2:
                try {
                    this.f26695b.a(this.f26696c);
                } catch (Throwable th4) {
                    cf.n5.i(th4);
                }
                break;
            default:
                try {
                    this.f26695b.a(this.f26696c);
                } catch (Throwable th5) {
                    cf.n5.i(th5);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ b0(t1.r0 r0Var, String str, int i4, boolean z2) {
        this.f26694a = i4;
        this.f26695b = r0Var;
        this.f26696c = str;
    }
}
