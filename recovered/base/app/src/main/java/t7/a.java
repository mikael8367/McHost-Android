package t7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32863b;

    public a(String str, boolean z2) {
        this.f32862a = str;
        this.f32863b = z2;
    }

    public final String toString() {
        String str = this.f32862a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
        sb2.append("{");
        sb2.append(str);
        sb2.append("}");
        sb2.append(this.f32863b);
        return sb2.toString();
    }
}
