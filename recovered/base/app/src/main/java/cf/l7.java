package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l7 {
    public static final /* synthetic */ l7[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l7 f4210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l7 f4211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l7 f4212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l7 f4213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l7 f4214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l7 f4215f;

    static {
        l7 l7Var = new l7("WORKS", 0);
        f4210a = l7Var;
        l7 l7Var2 = new l7("WORKS_LIKE_YOURS", 1);
        f4211b = l7Var2;
        l7 l7Var3 = new l7("WORKED_EARLIER", 2);
        f4212c = l7Var3;
        l7 l7Var4 = new l7("NEEDS_RAM", 3);
        f4213d = l7Var4;
        l7 l7Var5 = new l7("WONT_WORK", 4);
        f4214e = l7Var5;
        l7 l7Var6 = new l7("NONE", 5);
        f4215f = l7Var6;
        l7[] l7VarArr = {l7Var, l7Var2, l7Var3, l7Var4, l7Var5, l7Var6};
        C = l7VarArr;
        j3.h(l7VarArr);
    }

    public static l7 valueOf(String str) {
        return (l7) Enum.valueOf(l7.class, str);
    }

    public static l7[] values() {
        return (l7[]) C.clone();
    }
}
