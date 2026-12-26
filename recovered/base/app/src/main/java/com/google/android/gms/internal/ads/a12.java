package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a12 extends ra {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v61 f6091c;

    public a12(String str, r71 r71Var) {
        super(str, null, false, 1);
        this.f6091c = v61.n(r71Var);
    }

    @Override // com.google.android.gms.internal.ads.ra, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        v61 v61Var = this.f6091c;
        if (v61Var.isEmpty()) {
            return message;
        }
        int length = message.length();
        String strValueOf = String.valueOf(v61Var);
        return a4.a.j(new StringBuilder(length + 17 + strValueOf.length()), message, "\nsniff failures: ", strValueOf);
    }
}
