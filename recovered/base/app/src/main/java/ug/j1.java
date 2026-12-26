package ug;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j1 extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient i1 f33565a;

    public j1(String str, Throwable th2, i1 i1Var) {
        super(str);
        this.f33565a = i1Var;
        if (th2 != null) {
            initCause(th2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        if (!kotlin.jvm.internal.m.a(j1Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = j1Var.f33565a;
        if (obj2 == null) {
            obj2 = x1.f33620a;
        }
        Object obj3 = this.f33565a;
        if (obj3 == null) {
            obj3 = x1.f33620a;
        }
        return kotlin.jvm.internal.m.a(obj2, obj3) && kotlin.jvm.internal.m.a(j1Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.m.c(message);
        int iHashCode = message.hashCode() * 31;
        Object obj = this.f33565a;
        if (obj == null) {
            obj = x1.f33620a;
        }
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("; job=");
        Object obj = this.f33565a;
        if (obj == null) {
            obj = x1.f33620a;
        }
        sb2.append(obj);
        return sb2.toString();
    }
}
