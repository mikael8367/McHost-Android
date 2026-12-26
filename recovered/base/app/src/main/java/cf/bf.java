package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bf f3311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bf f3312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ bf[] f3313c;

    static {
        bf bfVar = new bf("AVAILABLE", 0);
        f3311a = bfVar;
        bf bfVar2 = new bf("NOT_CONFIGURED", 1);
        f3312b = bfVar2;
        bf[] bfVarArr = {bfVar, bfVar2, new bf("TEMPORARILY_UNAVAILABLE", 2), new bf("DISABLED", 3)};
        f3313c = bfVarArr;
        j3.h(bfVarArr);
    }

    public static bf valueOf(String str) {
        return (bf) Enum.valueOf(bf.class, str);
    }

    public static bf[] values() {
        return (bf[]) f3313c.clone();
    }
}
