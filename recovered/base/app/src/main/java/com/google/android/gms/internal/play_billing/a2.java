package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a2 implements t2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a2 f17879b = new a2(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17880a;

    public /* synthetic */ a2(int i4) {
        this.f17880a = i4;
    }

    public static final r2 a(Object obj, Object obj2) {
        r2 r2VarC = (r2) obj;
        r2 r2Var = (r2) obj2;
        if (!r2Var.isEmpty()) {
            if (!r2VarC.f18087a) {
                r2VarC = r2VarC.c();
            }
            r2VarC.e();
            if (!r2Var.isEmpty()) {
                r2VarC.putAll(r2Var);
            }
        }
        return r2VarC;
    }

    @Override // com.google.android.gms.internal.play_billing.t2
    public b3 zzb(Class cls) {
        switch (this.f17880a) {
            case 0:
                if (!c2.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (b3) c2.m(cls.asSubclass(c2.class)).j(3);
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.play_billing.t2
    public boolean zzc(Class cls) {
        switch (this.f17880a) {
            case 0:
                return c2.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
