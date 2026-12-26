package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f1478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f1479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f1480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f1481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f1482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o[] f1483f;

    static {
        o oVar = new o("DESTROYED", 0);
        f1478a = oVar;
        o oVar2 = new o("INITIALIZED", 1);
        f1479b = oVar2;
        o oVar3 = new o("CREATED", 2);
        f1480c = oVar3;
        o oVar4 = new o("STARTED", 3);
        f1481d = oVar4;
        o oVar5 = new o("RESUMED", 4);
        f1482e = oVar5;
        f1483f = new o[]{oVar, oVar2, oVar3, oVar4, oVar5};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f1483f.clone();
    }
}
