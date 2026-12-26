package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xi f5302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xi f5303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xi f5304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final xi f5305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final xi f5306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ xi[] f5307f;

    static {
        xi xiVar = new xi("FABRIC", 0);
        f5302a = xiVar;
        xi xiVar2 = new xi("FORGE", 1);
        f5303b = xiVar2;
        xi xiVar3 = new xi("NEOFORGE", 2);
        f5304c = xiVar3;
        xi xiVar4 = new xi("QUILT", 3);
        f5305d = xiVar4;
        xi xiVar5 = new xi("UNKNOWN", 4);
        f5306e = xiVar5;
        xi[] xiVarArr = {xiVar, xiVar2, xiVar3, xiVar4, xiVar5};
        f5307f = xiVarArr;
        j3.h(xiVarArr);
    }

    public static xi valueOf(String str) {
        return (xi) Enum.valueOf(xi.class, str);
    }

    public static xi[] values() {
        return (xi[]) f5307f.clone();
    }
}
