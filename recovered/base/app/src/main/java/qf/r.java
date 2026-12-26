package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f30977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f30978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f30979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ r[] f30980d;

    static {
        r rVar = new r("NONE", 0);
        f30977a = rVar;
        r rVar2 = new r("WARN", 1);
        f30978b = rVar2;
        r rVar3 = new r("STOP", 2);
        f30979c = rVar3;
        r[] rVarArr = {rVar, rVar2, rVar3};
        f30980d = rVarArr;
        cf.j3.h(rVarArr);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f30980d.clone();
    }
}
