package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class ao extends IntegrityTokenRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f18222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f18223c = null;

    public /* synthetic */ ao(String str, Long l10, Object obj, an anVar) {
        this.f18221a = str;
        this.f18222b = l10;
    }

    private static boolean a() {
        return true;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long cloudProjectNumber() {
        return this.f18222b;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final boolean equals(Object obj) {
        boolean z2;
        Long l10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (!this.f18221a.equals(integrityTokenRequest.nonce()) || ((l10 = this.f18222b) != null ? !l10.equals(integrityTokenRequest.cloudProjectNumber()) : integrityTokenRequest.cloudProjectNumber() != null)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if ((obj instanceof ao) && a()) {
            return z2;
        }
        return z2;
    }

    public final int hashCode() {
        int iHashCode = this.f18221a.hashCode() ^ 1000003;
        Long l10 = this.f18222b;
        int iHashCode2 = (iHashCode * 1000003) ^ (l10 == null ? 0 : l10.hashCode());
        return a() ? iHashCode2 * 1000003 : iHashCode2;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String nonce() {
        return this.f18221a;
    }

    public final String toString() {
        String strConcat = "IntegrityTokenRequest{nonce=" + this.f18221a + ", cloudProjectNumber=" + this.f18222b;
        if (a()) {
            strConcat = strConcat.concat(", network=null");
        }
        return strConcat.concat("}");
    }
}
