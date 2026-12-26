package com.google.android.gms.internal.p000firebaseauthapi;

import ab.d;
import ab.u;
import ab.y;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import za.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends z {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16676o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i0 f16677p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(c cVar, String str, int i4) {
        super(2);
        this.f16676o = i4;
        switch (i4) {
            case 1:
                super(2);
                this.f16677p = new i0(cVar, null, str);
                break;
            default:
                this.f16677p = new i0(cVar, null, str);
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final String a() {
        switch (this.f16676o) {
            case 0:
                return "reauthenticateWithEmailLinkWithData";
            default:
                return "sendSignInLinkToEmail";
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void d(TaskCompletionSource taskCompletionSource, r rVar) {
        switch (this.f16676o) {
            case 0:
                this.f16996g = new f(2, this, taskCompletionSource);
                rVar.a(this.f16677p, this.f16991b);
                break;
            default:
                this.f16996g = new f(2, this, taskCompletionSource);
                rVar.a(this.f16677p, this.f16991b);
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void f() {
        switch (this.f16676o) {
            case 0:
                d dVarN = f.n(this.f16992c, this.f16998i);
                if (!this.f16993d.f333b.f387a.equalsIgnoreCase(dVarN.f333b.f387a)) {
                    b(new Status(17024, null, null, null));
                } else {
                    ((u) this.f16994e).a(this.f16997h, dVarN);
                    g(new y(dVarN));
                }
                break;
            default:
                d dVarN2 = f.n(this.f16992c, this.f16998i);
                ((u) this.f16994e).a(this.f16997h, dVarN2);
                g(new y(dVarN2));
                break;
        }
    }
}
