package hj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f23486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f23487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f23488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f23489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f23490e;

    static {
        e eVar = new e("scalar", 0);
        f23486a = eVar;
        e eVar2 = new e("sequence", 1);
        f23487b = eVar2;
        e eVar3 = new e("mapping", 2);
        f23488c = eVar3;
        e eVar4 = new e("anchor", 3);
        f23489d = eVar4;
        f23490e = new e[]{eVar, eVar2, eVar3, eVar4};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f23490e.clone();
    }
}
