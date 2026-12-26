package a8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ o[] f315e;

    static {
        o oVar = new o("SUCCESS", 0);
        f311a = oVar;
        o oVar2 = new o("PERMANENT_FAILURE", 1);
        f312b = oVar2;
        o oVar3 = new o("RETRIABLE_FAILURE", 2);
        f313c = oVar3;
        o oVar4 = new o("BUFFERED", 3);
        f314d = oVar4;
        f315e = new o[]{oVar, oVar2, oVar3, oVar4};
    }

    public static o[] values() {
        return (o[]) f315e.clone();
    }
}
