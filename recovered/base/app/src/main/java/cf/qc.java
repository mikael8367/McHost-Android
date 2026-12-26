package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class qc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4701a;

    public qc(int i4) {
        this.f4701a = i4;
    }

    public final int a() {
        return this.f4701a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qc) && this.f4701a == ((qc) obj).f4701a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f4701a, -1237879803, 31);
    }

    public final String toString() {
        return l.c.f(this.f4701a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-original-service-loader-choice, bridgeSha256=ed24b832683c24c9f6f60783c14992ba574f8d7ee139469a8c797eee0cb976da, originalJarCount="));
    }
}
