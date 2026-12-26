package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements b1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f31817a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f31818b;

    @Override // b1.g
    public final boolean a() {
        Boolean bool = f31818b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("canFocus is read before it is written");
    }

    @Override // b1.g
    public final void b(boolean z2) {
        f31818b = Boolean.valueOf(z2);
    }
}
