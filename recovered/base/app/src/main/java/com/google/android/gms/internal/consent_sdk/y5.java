package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import java.nio.charset.Charset;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y5 implements ja.e, ja.d, c7, c6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m4 f16146c = new m4(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16148b;

    public /* synthetic */ y5(Object obj, int i4) {
        this.f16147a = i4;
        this.f16148b = obj;
    }

    @Override // ja.e
    public void a(m mVar) {
        ((AtomicReference) this.f16148b).set(mVar);
    }

    @Override // ja.d
    public void b(ja.c cVar) {
        ((qf.d) this.f16148b).a(cVar);
    }

    public void c(int i4, Object obj, k6 k6Var) {
        k5 k5Var = (k5) this.f16148b;
        f5 f5Var = (f5) obj;
        k5Var.x(i4, 2);
        k5Var.z(f5Var.b(k6Var));
        k6Var.d(f5Var, this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    public Object zzb() {
        switch (this.f16147a) {
            case 3:
                e0 e0Var = f0.f15945b;
                h0.c(e0Var);
                return new q((c) this.f16148b, e0Var);
            case 4:
                return new u((Application) ((d7) this.f16148b).zzb());
            case 5:
            case 6:
            default:
                return this.f16148b;
            case 7:
                b7 b7Var = (b7) this.f16148b;
                if (b7Var != null) {
                    return b7Var.zzb();
                }
                throw new IllegalStateException();
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.c6
    public boolean zzc(Class cls) {
        for (int i4 = 0; i4 < 2; i4++) {
            if (((c6[]) this.f16148b)[i4].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public y5(int i4) {
        this.f16147a = i4;
        switch (i4) {
            case 7:
                break;
            default:
                int i10 = h5.f15961a;
                y5 y5Var = new y5(new c6[]{m4.R, f16146c}, 6);
                Charset charset = u5.f16116a;
                this.f16148b = y5Var;
                break;
        }
    }

    public y5(k5 k5Var) {
        this.f16147a = 5;
        Charset charset = u5.f16116a;
        this.f16148b = k5Var;
        k5Var.f15995b = this;
    }

    @Override // com.google.android.gms.internal.consent_sdk.c6
    public j6 zzb(Class cls) {
        for (int i4 = 0; i4 < 2; i4++) {
            c6 c6Var = ((c6[]) this.f16148b)[i4];
            if (c6Var.zzc(cls)) {
                return c6Var.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
