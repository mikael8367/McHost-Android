package r4;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f31383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f31384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31387e;

    public u(v vVar, Bundle bundle, boolean z2, int i4, boolean z8) {
        this.f31383a = vVar;
        this.f31384b = bundle;
        this.f31385c = z2;
        this.f31386d = i4;
        this.f31387e = z8;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(u other) {
        kotlin.jvm.internal.m.f(other, "other");
        boolean z2 = other.f31387e;
        boolean z8 = other.f31385c;
        Bundle bundle = other.f31384b;
        boolean z10 = this.f31385c;
        if (z10 && !z8) {
            return 1;
        }
        if (!z10 && z8) {
            return -1;
        }
        int i4 = this.f31386d - other.f31386d;
        if (i4 > 0) {
            return 1;
        }
        if (i4 < 0) {
            return -1;
        }
        Bundle bundle2 = this.f31384b;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            kotlin.jvm.internal.m.c(bundle);
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z11 = this.f31387e;
        if (!z11 || z2) {
            return (z11 || !z2) ? 0 : -1;
        }
        return 1;
    }
}
