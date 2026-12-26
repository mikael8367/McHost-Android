package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ek {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ek f3638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ek f3639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ek f3640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ek f3641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ek[] f3642e;

    static {
        ek ekVar = new ek("UP_TO_DATE", 0);
        f3638a = ekVar;
        ek ekVar2 = new ek("UPDATE_AVAILABLE", 1);
        f3639b = ekVar2;
        ek ekVar3 = new ek("NO_COMPATIBLE_UPDATE", 2);
        f3640c = ekVar3;
        ek ekVar4 = new ek("CHECK_FAILED", 3);
        f3641d = ekVar4;
        ek[] ekVarArr = {ekVar, ekVar2, ekVar3, ekVar4};
        f3642e = ekVarArr;
        j3.h(ekVarArr);
    }

    public static ek valueOf(String str) {
        return (ek) Enum.valueOf(ek.class, str);
    }

    public static ek[] values() {
        return (ek[]) f3642e.clone();
    }
}
