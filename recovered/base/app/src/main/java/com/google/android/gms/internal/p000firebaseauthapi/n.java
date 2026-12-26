package com.google.android.gms.internal.p000firebaseauthapi;

import ab.d;
import ab.u;
import ab.y;
import cf.pj;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.tasks.TaskCompletionSource;
import g9.f;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends z {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final y0 f16660p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(f fVar) {
        super(2);
        this.f16659o = 0;
        z.i(fVar, "credential cannot be null");
        this.f16660p = pj.v(fVar, null);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final String a() {
        switch (this.f16659o) {
            case 0:
                return "linkFederatedCredential";
            case 1:
                return "reauthenticateWithCredentialWithData";
            default:
                return "signInWithCredential";
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void d(TaskCompletionSource taskCompletionSource, r rVar) {
        switch (this.f16659o) {
            case 0:
                this.f16996g = new f(2, this, taskCompletionSource);
                String strF = this.f16993d.f332a.f();
                rVar.getClass();
                z.e(strF);
                y0 y0Var = this.f16660p;
                z.h(y0Var);
                i7 i7Var = this.f16991b;
                z.h(i7Var);
                i7 i7Var2 = rVar.f16760a;
                bc0 bc0Var = new bc0(i7Var, r.f16759b);
                i7Var2.getClass();
                z.e(strF);
                i7Var2.r(strF, new v6(i7Var2, y0Var, bc0Var));
                break;
            case 1:
                this.f16996g = new f(2, this, taskCompletionSource);
                rVar.b(this.f16660p, this.f16991b);
                break;
            default:
                this.f16996g = new f(2, this, taskCompletionSource);
                rVar.b(this.f16660p, this.f16991b);
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void f() {
        switch (this.f16659o) {
            case 0:
                d dVarN = f.n(this.f16992c, this.f16998i);
                ((u) this.f16994e).a(this.f16997h, dVarN);
                g(new y(dVarN));
                break;
            case 1:
                d dVarN2 = f.n(this.f16992c, this.f16998i);
                if (!this.f16993d.f333b.f387a.equalsIgnoreCase(dVarN2.f333b.f387a)) {
                    b(new Status(17024, null, null, null));
                } else {
                    ((u) this.f16994e).a(this.f16997h, dVarN2);
                    g(new y(dVarN2));
                }
                break;
            default:
                d dVarN3 = f.n(this.f16992c, this.f16998i);
                ((u) this.f16994e).a(this.f16997h, dVarN3);
                g(new y(dVarN3));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(f fVar, String str, int i4) {
        super(2);
        this.f16659o = i4;
        switch (i4) {
            case 2:
                super(2);
                z.i(fVar, "credential cannot be null");
                this.f16660p = pj.v(fVar, str);
                break;
            default:
                z.i(fVar, "credential cannot be null");
                y0 y0VarV = pj.v(fVar, str);
                y0VarV.F = false;
                this.f16660p = y0VarV;
                break;
        }
    }
}
