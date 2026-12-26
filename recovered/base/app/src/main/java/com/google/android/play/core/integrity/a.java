package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class a extends ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y f18190b;

    @Override // com.google.android.play.core.integrity.ap
    public final ap a(y yVar) {
        this.f18190b = yVar;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ap
    public final ap b(String str) {
        this.f18189a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ap
    public final aq c() {
        y yVar;
        String str = this.f18189a;
        if (str != null && (yVar = this.f18190b) != null) {
            return new aq(str, yVar);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18189a == null) {
            sb2.append(" token");
        }
        if (this.f18190b == null) {
            sb2.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
