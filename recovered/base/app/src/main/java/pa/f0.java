package pa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f29844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f29845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f29846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f0[] f29847d;

    static {
        f0 f0Var = new f0("NOT_RUN", 0);
        f29844a = f0Var;
        f0 f0Var2 = new f0("CANCELLED", 1);
        f29845b = f0Var2;
        f0 f0Var3 = new f0("STARTED", 2);
        f29846c = f0Var3;
        f29847d = new f0[]{f0Var, f0Var2, f0Var3};
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f29847d.clone();
    }
}
