package androidx.room;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f1607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f1608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f1609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f0[] f1610d;

    static {
        f0 f0Var = new f0("AUTOMATIC", 0);
        f1607a = f0Var;
        f0 f0Var2 = new f0("TRUNCATE", 1);
        f1608b = f0Var2;
        f0 f0Var3 = new f0("WRITE_AHEAD_LOGGING", 2);
        f1609c = f0Var3;
        f0[] f0VarArr = {f0Var, f0Var2, f0Var3};
        f1610d = f0VarArr;
        j3.h(f0VarArr);
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f1610d.clone();
    }
}
