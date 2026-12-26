package r4;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f31361b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(a0 a0Var, int i4) {
        super(0);
        this.f31360a = i4;
        this.f31361b = a0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f31360a) {
            case 0:
                a0 a0Var = this.f31361b;
                Context context = a0Var.f31272a;
                k0 navigatorProvider = a0Var.f31292v;
                kotlin.jvm.internal.m.f(context, "context");
                kotlin.jvm.internal.m.f(navigatorProvider, "navigatorProvider");
                return new b0();
            default:
                this.f31361b.l();
                return vf.r.f34459a;
        }
    }
}
