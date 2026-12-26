package com.google.android.gms.internal.ads;

import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f8178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f8183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f8184g;

    public final h41 a() {
        IBinder iBinder;
        if (this.f8184g == 63 && (iBinder = this.f8178a) != null) {
            return new h41(iBinder, this.f8179b, this.f8180c, this.f8181d, this.f8182e, this.f8183f);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f8178a == null) {
            sb2.append(" windowToken");
        }
        if ((this.f8184g & 1) == 0) {
            sb2.append(" layoutGravity");
        }
        if ((this.f8184g & 2) == 0) {
            sb2.append(" layoutVerticalMargin");
        }
        if ((this.f8184g & 4) == 0) {
            sb2.append(" displayMode");
        }
        if ((this.f8184g & 8) == 0) {
            sb2.append(" triggerMode");
        }
        if ((this.f8184g & 16) == 0) {
            sb2.append(" theme");
        }
        if ((this.f8184g & 32) == 0) {
            sb2.append(" windowWidthPx");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
