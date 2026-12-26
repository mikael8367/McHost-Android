package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18480b;

    public h1(int i4, MessageLite messageLite) {
        this.f18479a = messageLite;
        this.f18480b = i4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f18479a == h1Var.f18479a && this.f18480b == h1Var.f18480b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f18479a) * 65535) + this.f18480b;
    }
}
