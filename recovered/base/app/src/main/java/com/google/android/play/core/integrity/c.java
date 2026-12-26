package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class c extends StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f18290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f18291b;

    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder a(int i4) {
        this.f18291b = (byte) (this.f18291b | 2);
        return this;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest build() {
        if (this.f18291b == 3) {
            return new e(this.f18290a, 0, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f18291b & 1) == 0) {
            sb2.append(" cloudProjectNumber");
        }
        if ((this.f18291b & 2) == 0) {
            sb2.append(" webViewRequestMode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder setCloudProjectNumber(long j) {
        this.f18290a = j;
        this.f18291b = (byte) (this.f18291b | 1);
        return this;
    }
}
