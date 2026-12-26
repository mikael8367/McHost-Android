package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mw0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f10700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f10702f;

    public final nw0 a() {
        String str;
        if (this.f10702f == 63 && (str = this.f10697a) != null) {
            return new nw0(str, this.f10698b, this.f10699c, this.f10700d, this.f10701e);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f10697a == null) {
            sb2.append(" clientVersion");
        }
        if ((this.f10702f & 1) == 0) {
            sb2.append(" shouldGetAdvertisingId");
        }
        if ((this.f10702f & 2) == 0) {
            sb2.append(" isGooglePlayServicesAvailable");
        }
        if ((this.f10702f & 4) == 0) {
            sb2.append(" enableQuerySignalsTimeout");
        }
        if ((this.f10702f & 8) == 0) {
            sb2.append(" querySignalsTimeoutMs");
        }
        if ((this.f10702f & 16) == 0) {
            sb2.append(" enableQuerySignalsCache");
        }
        if ((this.f10702f & 32) == 0) {
            sb2.append(" querySignalsCacheTtlSeconds");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
