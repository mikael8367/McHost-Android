package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p2 implements t2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a2 f18071b = new a2(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18072a;

    public p2(t2... t2VarArr) {
        this.f18072a = t2VarArr;
    }

    public void a(int i4, Object obj, c3 c3Var) throws androidx.datastore.preferences.protobuf.l {
        u1 u1Var = (u1) this.f18072a;
        o1 o1Var = (o1) obj;
        u1Var.A(i4, 2);
        u1Var.C(o1Var.c(c3Var));
        c3Var.d(o1Var, this);
    }

    @Override // com.google.android.gms.internal.play_billing.t2
    public b3 zzb(Class cls) {
        for (int i4 = 0; i4 < 2; i4++) {
            t2 t2Var = ((t2[]) this.f18072a)[i4];
            if (t2Var.zzc(cls)) {
                return t2Var.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.t2
    public boolean zzc(Class cls) {
        for (int i4 = 0; i4 < 2; i4++) {
            if (((t2[]) this.f18072a)[i4].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public p2() {
        int i4 = q1.f18081a;
        p2 p2Var = new p2(a2.f17879b, f18071b);
        Charset charset = j2.f18014a;
        this.f18072a = p2Var;
    }

    public p2(u1 u1Var) {
        Charset charset = j2.f18014a;
        this.f18072a = u1Var;
        u1Var.f18105g = this;
    }
}
