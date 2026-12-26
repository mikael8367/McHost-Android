package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class wd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wd f5198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wd f5199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final wd f5200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wd f5201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ wd[] f5202e;

    static {
        wd wdVar = new wd("RUNTIME_SUPPORTED", 0);
        f5198a = wdVar;
        wd wdVar2 = new wd("COMPATIBLE", 1);
        f5199b = wdVar2;
        wd wdVar3 = new wd("WORKED_ON_EARLIER", 2);
        f5200c = wdVar3;
        wd wdVar4 = new wd("NOT_COMPATIBLE_YET", 3);
        f5201d = wdVar4;
        wd[] wdVarArr = {wdVar, wdVar2, wdVar3, wdVar4};
        f5202e = wdVarArr;
        j3.h(wdVarArr);
    }

    public static wd valueOf(String str) {
        return (wd) Enum.valueOf(wd.class, str);
    }

    public static wd[] values() {
        return (wd[]) f5202e.clone();
    }
}
