package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w4 f24686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w4 f24687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w4 f24688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w4 f24689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w4 f24690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ w4[] f24691f;

    static {
        w4 w4Var = new w4("TopBar", 0);
        f24686a = w4Var;
        w4 w4Var2 = new w4("MainContent", 1);
        f24687b = w4Var2;
        w4 w4Var3 = new w4("Snackbar", 2);
        f24688c = w4Var3;
        w4 w4Var4 = new w4("Fab", 3);
        f24689d = w4Var4;
        w4 w4Var5 = new w4("BottomBar", 4);
        f24690e = w4Var5;
        f24691f = new w4[]{w4Var, w4Var2, w4Var3, w4Var4, w4Var5};
    }

    public static w4 valueOf(String str) {
        return (w4) Enum.valueOf(w4.class, str);
    }

    public static w4[] values() {
        return (w4[]) f24691f.clone();
    }
}
