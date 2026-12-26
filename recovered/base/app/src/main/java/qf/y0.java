package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y0 implements l0.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31138a;

    public /* synthetic */ y0(int i4) {
        this.f31138a = i4;
    }

    @Override // l0.c0
    public final void a() {
        Object value;
        Object value2;
        switch (this.f31138a) {
            case 0:
                xg.h1 h1Var = v0.f31051b;
                do {
                    value = h1Var.getValue();
                } while (!h1Var.i(value, Integer.valueOf(((Number) value).intValue() - 1)));
                break;
            default:
                xg.h1 h1Var2 = v0.f31050a;
                do {
                    value2 = h1Var2.getValue();
                } while (!h1Var2.i(value2, Integer.valueOf(((Number) value2).intValue() - 1)));
                break;
        }
    }
}
