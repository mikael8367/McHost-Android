package com.google.android.gms.internal.p000firebaseauthapi;

import ab.d;
import ab.u;
import ab.y;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import v7.n;
import w8.z;
import za.a;
import za.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends z {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16621o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f16622p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f16623q;

    public m(String str, a aVar, String str2, String str3) {
        super(4);
        z.f(str, "email cannot be null or empty");
        n nVar = new n(aVar.E);
        this.f16623q = nVar;
        z.e(str);
        nVar.f34144b = str;
        nVar.f34146d = aVar;
        nVar.f34147e = str2;
        nVar.f34148f = str3;
        this.f16622p = "sendPasswordResetEmail";
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final String a() {
        switch (this.f16621o) {
            case 0:
                return "linkEmailAuthCredential";
            default:
                return this.f16622p;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void d(TaskCompletionSource taskCompletionSource, r rVar) {
        switch (this.f16621o) {
            case 0:
                this.f16996g = new f(2, this, taskCompletionSource);
                c cVar = (c) this.f16623q;
                String str = cVar.f37068a;
                String str2 = cVar.f37069b;
                z.e(str2);
                String strF = this.f16993d.f332a.f();
                String strF2 = this.f16993d.f();
                rVar.getClass();
                z.e(str);
                z.e(str2);
                z.e(strF);
                i7 i7Var = this.f16991b;
                z.h(i7Var);
                i7 i7Var2 = rVar.f16760a;
                bc0 bc0Var = new bc0(i7Var, r.f16759b);
                i7Var2.getClass();
                z.e(str);
                z.e(str2);
                z.e(strF);
                n nVar = new n();
                nVar.f34143a = str;
                nVar.f34144b = str2;
                nVar.f34145c = strF2;
                nVar.f34146d = this.f16622p;
                nVar.f34147e = bc0Var;
                Objects.requireNonNull(i7Var2);
                nVar.f34148f = i7Var2;
                i7Var2.r(strF, nVar);
                break;
            default:
                this.f16996g = new f(2, this, taskCompletionSource);
                n nVar2 = (n) this.f16623q;
                rVar.getClass();
                z.h(nVar2);
                z.e((String) nVar2.f34144b);
                i7 i7Var3 = this.f16991b;
                z.h(i7Var3);
                i7 i7Var4 = rVar.f16760a;
                bc0 bc0Var2 = new bc0(i7Var3, r.f16759b);
                i7Var4.getClass();
                z.e((String) nVar2.f34144b);
                ((nb.c) i7Var4.f16515b).q(nVar2, new g(i7Var4, bc0Var2, 1));
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void f() {
        switch (this.f16621o) {
            case 0:
                d dVarN = f.n(this.f16992c, this.f16998i);
                ((u) this.f16994e).a(this.f16997h, dVarN);
                g(new y(dVarN));
                break;
            default:
                g(null);
                break;
        }
    }

    public m(c cVar, String str) {
        super(2);
        z.i(cVar, "credential cannot be null");
        this.f16623q = cVar;
        z.f(cVar.f37068a, "email cannot be null");
        z.f(cVar.f37069b, "password cannot be null");
        this.f16622p = str;
    }
}
