package la;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f26566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f26568c;

    public h(Object obj, Object obj2, Object obj3) {
        this.f26566a = obj;
        this.f26567b = obj2;
        this.f26568c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f26566a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f26567b);
        String strValueOf3 = String.valueOf(obj);
        String strValueOf4 = String.valueOf(this.f26568c);
        StringBuilder sb2 = new StringBuilder(strValueOf4.length() + strValueOf3.length() + strValueOf2.length() + strValueOf.length() + 39);
        sb2.append("Multiple entries with same key: ");
        sb2.append(strValueOf);
        sb2.append("=");
        sb2.append(strValueOf2);
        return new IllegalArgumentException(f0.q(sb2, " and ", strValueOf3, "=", strValueOf4));
    }
}
