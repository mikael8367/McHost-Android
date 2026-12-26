package com.google.android.gms.internal.p000firebaseauthapi;

import ab.u;
import ab.v;
import ab.y;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.tasks.TaskCompletionSource;
import nb.c;
import w8.z;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends z {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16554o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f16555p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f16556q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f16557r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f16558s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i4, String str, String str2, String str3, String str4) {
        super(2);
        this.f16554o = i4;
        switch (i4) {
            case 1:
                super(2);
                z.f(str, "email cannot be null or empty");
                z.f(str2, "password cannot be null or empty");
                this.f16555p = str;
                this.f16556q = str2;
                this.f16557r = str3;
                this.f16558s = str4;
                break;
            case 2:
                super(2);
                z.f(str, "email cannot be null or empty");
                z.f(str2, "password cannot be null or empty");
                this.f16555p = str;
                this.f16556q = str2;
                this.f16557r = str3;
                this.f16558s = str4;
                break;
            default:
                z.f(str, "email cannot be null or empty");
                z.f(str2, "password cannot be null or empty");
                this.f16555p = str;
                this.f16556q = str2;
                this.f16557r = str3;
                this.f16558s = str4;
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final String a() {
        switch (this.f16554o) {
            case 0:
                return "createUserWithEmailAndPassword";
            case 1:
                return "reauthenticateWithEmailPasswordWithData";
            default:
                return "signInWithEmailAndPassword";
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void d(TaskCompletionSource taskCompletionSource, r rVar) {
        switch (this.f16554o) {
            case 0:
                this.f16996g = new f(2, this, taskCompletionSource);
                rVar.getClass();
                String str = this.f16555p;
                z.e(str);
                String str2 = this.f16556q;
                z.e(str2);
                i7 i7Var = this.f16991b;
                z.h(i7Var);
                i7 i7Var2 = rVar.f16760a;
                bc0 bc0Var = new bc0(i7Var, r.f16759b);
                i7Var2.getClass();
                z.e(str);
                z.e(str2);
                v vVar = new v(str, str2, this.f16557r, this.f16558s, null, 1);
                c cVar = (c) i7Var2.f16515b;
                i iVar = new i(i7Var2, bc0Var, 0);
                w wVar = (w) cVar.f28445b;
                b8.H(wVar.i("/signupNewUser", (String) cVar.f28444a), vVar, iVar, new v0(), (d) wVar.f12058c);
                break;
            case 1:
                this.f16996g = new f(2, this, taskCompletionSource);
                rVar.d(this.f16555p, this.f16556q, this.f16557r, this.f16558s, this.f16991b);
                break;
            default:
                this.f16996g = new f(2, this, taskCompletionSource);
                rVar.d(this.f16555p, this.f16556q, this.f16557r, this.f16558s, this.f16991b);
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void f() {
        switch (this.f16554o) {
            case 0:
                ab.d dVarN = f.n(this.f16992c, this.f16998i);
                ((u) this.f16994e).a(this.f16997h, dVarN);
                g(new y(dVarN));
                break;
            case 1:
                ab.d dVarN2 = f.n(this.f16992c, this.f16998i);
                if (!this.f16993d.f333b.f387a.equalsIgnoreCase(dVarN2.f333b.f387a)) {
                    b(new Status(17024, null, null, null));
                } else {
                    ((u) this.f16994e).a(this.f16997h, dVarN2);
                    g(new y(dVarN2));
                }
                break;
            default:
                ab.d dVarN3 = f.n(this.f16992c, this.f16998i);
                ((u) this.f16994e).a(this.f16997h, dVarN3);
                g(new y(dVarN3));
                break;
        }
    }
}
