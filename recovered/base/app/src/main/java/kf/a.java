package kf;

import df.n1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r4.a0 f25926b;

    public /* synthetic */ a(r4.a0 a0Var, int i4) {
        this.f25925a = i4;
        this.f25926b = a0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f25925a) {
            case 0:
                this.f25926b.i(r0.f26043d.f26048a, new n1(26));
                break;
            case 1:
                r4.a0 a0Var = this.f25926b;
                r4.v vVarF = a0Var.f();
                if (kotlin.jvm.internal.m.a(vVarF != null ? vVarF.C : null, "new_server")) {
                    a0Var.l();
                }
                return vf.r.f34459a;
            case 2:
                this.f25926b.l();
                break;
            case 3:
                this.f25926b.l();
                break;
            case 4:
                this.f25926b.l();
                break;
            case 5:
                r4.a0.k(this.f25926b, "new_server", null, 6);
                break;
            default:
                r4.a0.k(this.f25926b, "remote_control", null, 6);
                break;
        }
        return vf.r.f34459a;
    }
}
