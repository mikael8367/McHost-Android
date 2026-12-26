package s;

import t.u0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f31687b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(b0 b0Var, int i4) {
        super(1);
        this.f31686a = i4;
        this.f31687b = b0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f31686a) {
            case 0:
                u0 u0Var = (u0) obj;
                u uVar = u.f31764a;
                u uVar2 = u.f31765b;
                boolean zB = u0Var.b(uVar, uVar2);
                Object obj2 = null;
                b0 b0Var = this.f31687b;
                if (zB) {
                    s sVar = b0Var.N.f31696a.f31746c;
                    if (sVar != null) {
                        obj2 = sVar.f31759c;
                    }
                } else if (u0Var.b(uVar2, u.f31766c)) {
                    s sVar2 = b0Var.O.f31705a.f31746c;
                    if (sVar2 != null) {
                        obj2 = sVar2.f31759c;
                    }
                } else {
                    obj2 = x.f31780d;
                }
                return obj2 == null ? x.f31780d : obj2;
            default:
                u0 u0Var2 = (u0) obj;
                u uVar3 = u.f31764a;
                u uVar4 = u.f31765b;
                boolean zB2 = u0Var2.b(uVar3, uVar4);
                b0 b0Var2 = this.f31687b;
                if (zB2) {
                    l0 l0Var = b0Var2.N.f31696a.f31745b;
                    return l0Var != null ? l0Var.f31734b : x.f31779c;
                }
                if (!u0Var2.b(uVar4, u.f31766c)) {
                    return x.f31779c;
                }
                l0 l0Var2 = b0Var2.O.f31705a.f31745b;
                return l0Var2 != null ? l0Var2.f31734b : x.f31779c;
        }
    }
}
