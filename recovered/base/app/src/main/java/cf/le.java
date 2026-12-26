package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class le {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final le f4258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final le f4259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final le f4260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ le[] f4261d;

    static {
        le leVar = new le("VERIFIED", 0);
        f4258a = leVar;
        le leVar2 = new le("MODRINTH", 1);
        f4259b = leVar2;
        le leVar3 = new le("CURSEFORGE", 2);
        f4260c = leVar3;
        le[] leVarArr = {leVar, leVar2, leVar3};
        f4261d = leVarArr;
        j3.h(leVarArr);
    }

    public static le valueOf(String str) {
        return (le) Enum.valueOf(le.class, str);
    }

    public static le[] values() {
        return (le[]) f4261d.clone();
    }
}
