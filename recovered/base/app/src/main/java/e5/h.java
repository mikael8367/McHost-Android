package e5;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20699d;

    public h(String from, int i4, int i10, String to) {
        m.f(from, "from");
        m.f(to, "to");
        this.f20696a = i4;
        this.f20697b = i10;
        this.f20698c = from;
        this.f20699d = to;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h other = (h) obj;
        m.f(other, "other");
        int i4 = this.f20696a - other.f20696a;
        return i4 == 0 ? this.f20697b - other.f20697b : i4;
    }
}
