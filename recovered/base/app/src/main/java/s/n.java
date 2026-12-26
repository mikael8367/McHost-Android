package s;

import t.w0;
import t.y0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f31743b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(y0 y0Var, int i4) {
        super(0);
        this.f31742a = i4;
        this.f31743b = y0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f31742a) {
            case 0:
                y0 y0Var = this.f31743b;
                Object objB = y0Var.b();
                u uVar = u.f31766c;
                return Boolean.valueOf(objB == uVar && y0Var.f32481c.getValue() == uVar);
            default:
                y0 y0Var2 = this.f31743b;
                v0.r rVar = y0Var2.f32486h;
                int size = rVar.size();
                long jMax = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    jMax = Math.max(jMax, ((w0) rVar.get(i4)).a().D);
                }
                v0.r rVar2 = y0Var2.f32487i;
                int size2 = rVar2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    jMax = Math.max(jMax, ((Number) ((y0) rVar2.get(i10)).f32488k.getValue()).longValue());
                }
                return Long.valueOf(jMax);
        }
    }
}
