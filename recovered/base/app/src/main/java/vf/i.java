package vf;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34448a;

    public /* synthetic */ i(Object obj) {
        this.f34448a = obj;
    }

    public static final /* synthetic */ i a(Object obj) {
        return new i(obj);
    }

    public static final Throwable b(Object obj) {
        if (obj instanceof h) {
            return ((h) obj).f34447a;
        }
        return null;
    }

    public static final boolean c(Object obj) {
        return obj instanceof h;
    }

    public static final boolean d(Object obj) {
        return !(obj instanceof h);
    }

    public final /* synthetic */ Object e() {
        return this.f34448a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return kotlin.jvm.internal.m.a(this.f34448a, ((i) obj).f34448a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f34448a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f34448a;
        if (obj instanceof h) {
            return ((h) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
