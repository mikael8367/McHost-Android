package s;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f31764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f31765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f31766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ u[] f31767d;

    static {
        u uVar = new u("PreEnter", 0);
        f31764a = uVar;
        u uVar2 = new u("Visible", 1);
        f31765b = uVar2;
        u uVar3 = new u("PostExit", 2);
        f31766c = uVar3;
        f31767d = new u[]{uVar, uVar2, uVar3};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f31767d.clone();
    }
}
