package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f30786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f30787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f30788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f30789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ l[] f30790e;

    static {
        l lVar = new l("START", 0);
        f30786a = lVar;
        l lVar2 = new l("CHOOSE", 1);
        f30787b = lVar2;
        l lVar3 = new l("EXTEND", 2);
        f30788c = lVar3;
        l lVar4 = new l("NEW_WINDOW", 3);
        f30789d = lVar4;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4};
        f30790e = lVarArr;
        cf.j3.h(lVarArr);
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f30790e.clone();
    }
}
