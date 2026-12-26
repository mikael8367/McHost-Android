package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i5 f24235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i5 f24236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ i5[] f24237c;

    static {
        i5 i5Var = new i5("THUMB", 0);
        f24235a = i5Var;
        i5 i5Var2 = new i5("TRACK", 1);
        f24236b = i5Var2;
        f24237c = new i5[]{i5Var, i5Var2};
    }

    public static i5 valueOf(String str) {
        return (i5) Enum.valueOf(i5.class, str);
    }

    public static i5[] values() {
        return (i5[]) f24237c.clone();
    }
}
