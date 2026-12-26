package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ku0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p7.a f9917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9918c;

    public /* synthetic */ ku0(ju0 ju0Var) {
        this.f9916a = (String) ju0Var.f9494b;
        this.f9917b = (p7.a) ju0Var.f9496d;
        this.f9918c = (String) ju0Var.f9495c;
    }

    public final String a() {
        p7.a aVar = this.f9917b;
        return aVar == null ? "unknown" : aVar.name().toLowerCase(Locale.ENGLISH);
    }

    public final boolean equals(Object obj) {
        p7.a aVar;
        p7.a aVar2;
        if (obj instanceof ku0) {
            ku0 ku0Var = (ku0) obj;
            if (this.f9916a.equals(ku0Var.f9916a) && (aVar = this.f9917b) != null && (aVar2 = ku0Var.f9917b) != null && aVar.equals(aVar2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f9916a, this.f9917b);
    }
}
