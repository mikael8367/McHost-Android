package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bw1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bw1 f6686b = new bw1(new fl0(18));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b71 f6687a;

    public bw1(fl0 fl0Var) {
        this.f6687a = (b71) fl0Var.f8039b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof bw1) && this.f6687a.equals(((bw1) obj).f6687a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.f6687a, null, null, bool, bool, bool, bool, bool);
    }
}
