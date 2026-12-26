package androidx.room;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b1 f1573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b1 f1574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b1[] f1575c;

    static {
        b1 b1Var = new b1("DEFERRED", 0);
        f1573a = b1Var;
        b1 b1Var2 = new b1("IMMEDIATE", 1);
        f1574b = b1Var2;
        b1[] b1VarArr = {b1Var, b1Var2, new b1("EXCLUSIVE", 2)};
        f1575c = b1VarArr;
        j3.h(b1VarArr);
    }

    public static b1 valueOf(String str) {
        return (b1) Enum.valueOf(b1.class, str);
    }

    public static b1[] values() {
        return (b1[]) f1575c.clone();
    }
}
