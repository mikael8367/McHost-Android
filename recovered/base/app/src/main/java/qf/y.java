package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f31132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f31133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f31134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f31135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f31136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f31137f;

    static {
        y yVar = new y("POTATO", 0);
        f31132a = yVar;
        y yVar2 = new y("LOW", 1);
        f31133b = yVar2;
        y yVar3 = new y("MID", 2);
        f31134c = yVar3;
        y yVar4 = new y("HIGH", 3);
        f31135d = yVar4;
        y yVar5 = new y("ULTRA", 4);
        f31136e = yVar5;
        y[] yVarArr = {yVar, yVar2, yVar3, yVar4, yVar5};
        f31137f = yVarArr;
        cf.j3.h(yVarArr);
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f31137f.clone();
    }
}
