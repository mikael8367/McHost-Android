package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w7 f5164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w7 f5165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w7 f5166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ w7[] f5167d;

    static {
        w7 w7Var = new w7("FITS", 0);
        f5164a = w7Var;
        w7 w7Var2 = new w7("TIGHT", 1);
        f5165b = w7Var2;
        w7 w7Var3 = new w7("TOO_BIG", 2);
        f5166c = w7Var3;
        w7[] w7VarArr = {w7Var, w7Var2, w7Var3};
        f5167d = w7VarArr;
        j3.h(w7VarArr);
    }

    public static w7 valueOf(String str) {
        return (w7) Enum.valueOf(w7.class, str);
    }

    public static w7[] values() {
        return (w7[]) f5167d.clone();
    }
}
