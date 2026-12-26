package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u8 f4991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u8 f4992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u8 f4993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ u8[] f4994d;

    static {
        u8 u8Var = new u8("CURSEFORGE", 0);
        f4991a = u8Var;
        u8 u8Var2 = new u8("MODRINTH", 1);
        f4992b = u8Var2;
        u8 u8Var3 = new u8("MANUAL_IMPORT", 2);
        f4993c = u8Var3;
        u8[] u8VarArr = {u8Var, u8Var2, u8Var3, new u8("SYNTHETIC_TEST", 3)};
        f4994d = u8VarArr;
        j3.h(u8VarArr);
    }

    public static u8 valueOf(String str) {
        return (u8) Enum.valueOf(u8.class, str);
    }

    public static u8[] values() {
        return (u8[]) f4994d.clone();
    }
}
