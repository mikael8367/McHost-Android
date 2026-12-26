package k0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public static final /* synthetic */ d0[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f25262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f25263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f25264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d0 f25265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f25266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d0 f25267f;

    static {
        d0 d0Var = new d0("BodyLarge", 0);
        f25262a = d0Var;
        d0 d0Var2 = new d0("BodyMedium", 1);
        f25263b = d0Var2;
        d0 d0Var3 = new d0("BodySmall", 2);
        d0 d0Var4 = new d0("DisplayLarge", 3);
        d0 d0Var5 = new d0("DisplayMedium", 4);
        d0 d0Var6 = new d0("DisplaySmall", 5);
        d0 d0Var7 = new d0("HeadlineLarge", 6);
        d0 d0Var8 = new d0("HeadlineMedium", 7);
        d0 d0Var9 = new d0("HeadlineSmall", 8);
        f25264c = d0Var9;
        d0 d0Var10 = new d0("LabelLarge", 9);
        f25265d = d0Var10;
        d0 d0Var11 = new d0("LabelMedium", 10);
        d0 d0Var12 = new d0("LabelSmall", 11);
        f25266e = d0Var12;
        d0 d0Var13 = new d0("TitleLarge", 12);
        f25267f = d0Var13;
        C = new d0[]{d0Var, d0Var2, d0Var3, d0Var4, d0Var5, d0Var6, d0Var7, d0Var8, d0Var9, d0Var10, d0Var11, d0Var12, d0Var13, new d0("TitleMedium", 13), new d0("TitleSmall", 14)};
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) C.clone();
    }
}
