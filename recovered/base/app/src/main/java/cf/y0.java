package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y0 {
    public static final y0 C;
    public static final y0 D;
    public static final y0 E;
    public static final y0 F;
    public static final y0 G;
    public static final y0 H;
    public static final y0 I;
    public static final y0 J;
    public static final /* synthetic */ y0[] K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f5313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y0 f5314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y0 f5315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y0 f5316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y0 f5317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y0 f5318f;

    static {
        y0 y0Var = new y0("MINECRAFT_VERSION_UNSUPPORTED", 0);
        f5313a = y0Var;
        y0 y0Var2 = new y0("JAVA_RUNTIME_MISSING", 1);
        f5314b = y0Var2;
        y0 y0Var3 = new y0("JAVA_8_RUNTIME_UNAVAILABLE", 2);
        f5315c = y0Var3;
        y0 y0Var4 = new y0("FORGE_GENERATION_UNSUPPORTED", 3);
        f5316d = y0Var4;
        y0 y0Var5 = new y0("NEOFORGE_GENERATION_UNSUPPORTED", 4);
        f5317e = y0Var5;
        y0 y0Var6 = new y0("QUILT_UNSUPPORTED", 5);
        f5318f = y0Var6;
        y0 y0Var7 = new y0("LOADER_UNSUPPORTED", 6);
        C = y0Var7;
        y0 y0Var8 = new y0("LOADER_VERSION_UNKNOWN", 7);
        y0 y0Var9 = new y0("SERVER_PACK_MISSING", 8);
        y0 y0Var10 = new y0("UNKNOWN_INSTALL_FORMAT", 9);
        D = y0Var10;
        y0 y0Var11 = new y0("CONFLICTING_METADATA", 10);
        E = y0Var11;
        y0 y0Var12 = new y0("NATIVE_ARCH_UNSUPPORTED", 11);
        F = y0Var12;
        y0 y0Var13 = new y0("EXTERNAL_EXECUTABLE_REQUIRED", 12);
        y0 y0Var14 = new y0("UNSAFE_SCRIPT_REQUIRED", 13);
        y0 y0Var15 = new y0("INSUFFICIENT_RAM", 14);
        G = y0Var15;
        y0 y0Var16 = new y0("INSUFFICIENT_STORAGE", 15);
        H = y0Var16;
        y0 y0Var17 = new y0("INVALID_ARCHIVE", 16);
        I = y0Var17;
        y0 y0Var18 = new y0("NATIVE_REQUIREMENT_UNVERIFIED", 17);
        J = y0Var18;
        y0[] y0VarArr = {y0Var, y0Var2, y0Var3, y0Var4, y0Var5, y0Var6, y0Var7, y0Var8, y0Var9, y0Var10, y0Var11, y0Var12, y0Var13, y0Var14, y0Var15, y0Var16, y0Var17, y0Var18, new y0("UNKNOWN", 18)};
        K = y0VarArr;
        j3.h(y0VarArr);
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) K.clone();
    }
}
