package q2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f30310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ z[] f30311b;

    static {
        z zVar = new z("Inherit", 0);
        f30310a = zVar;
        f30311b = new z[]{zVar, new z("SecureOn", 1), new z("SecureOff", 2)};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f30311b.clone();
    }
}
