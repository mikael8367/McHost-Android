package jh;

import cf.f0;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements hh.d, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hh.d f25112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f25114c;

    public o(hh.d original) {
        Set setB;
        kotlin.jvm.internal.m.f(original, "original");
        this.f25112a = original;
        this.f25113b = original.a() + '?';
        kotlin.jvm.internal.m.f(original, "<this>");
        if (original instanceof b) {
            setB = ((b) original).b();
        } else {
            HashSet hashSet = new HashSet(original.e());
            int iE = original.e();
            for (int i4 = 0; i4 < iE; i4++) {
                hashSet.add(original.f(i4));
            }
            setB = hashSet;
        }
        this.f25114c = setB;
    }

    @Override // hh.d
    public final String a() {
        return this.f25113b;
    }

    @Override // jh.b
    public final Set b() {
        return this.f25114c;
    }

    @Override // hh.d
    public final boolean c() {
        return true;
    }

    @Override // hh.d
    public final int d(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.f25112a.d(name);
    }

    @Override // hh.d
    public final int e() {
        return this.f25112a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            return kotlin.jvm.internal.m.a(this.f25112a, ((o) obj).f25112a);
        }
        return false;
    }

    @Override // hh.d
    public final String f(int i4) {
        return this.f25112a.f(i4);
    }

    @Override // hh.d
    public final List g(int i4) {
        return this.f25112a.g(i4);
    }

    @Override // hh.d
    public final List getAnnotations() {
        return this.f25112a.getAnnotations();
    }

    @Override // hh.d
    public final f0 getKind() {
        return this.f25112a.getKind();
    }

    @Override // hh.d
    public final hh.d h(int i4) {
        return this.f25112a.h(i4);
    }

    public final int hashCode() {
        return this.f25112a.hashCode() * 31;
    }

    @Override // hh.d
    public final boolean i(int i4) {
        return this.f25112a.i(i4);
    }

    @Override // hh.d
    public final boolean isInline() {
        return this.f25112a.isInline();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f25112a);
        sb2.append('?');
        return sb2.toString();
    }
}
