package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class yb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final yb f5353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final yb f5354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final yb f5355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final yb f5356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ yb[] f5357e;

    /* JADX INFO: Fake field, exist only in values array */
    yb EF0;

    static {
        yb ybVar = new yb("JAVA_ONLY", 0);
        yb ybVar2 = new yb("ANDROID_ARM64_AVAILABLE", 1);
        yb ybVar3 = new yb("LINUX_ARM64_POSSIBLE_BUT_UNVERIFIED", 2);
        f5353a = ybVar3;
        yb ybVar4 = new yb("X86_64_ONLY", 3);
        f5354b = ybVar4;
        yb ybVar5 = new yb("WINDOWS_ONLY", 4);
        f5355c = ybVar5;
        yb ybVar6 = new yb("UNKNOWN_NATIVE_REQUIREMENT", 5);
        f5356d = ybVar6;
        yb[] ybVarArr = {ybVar, ybVar2, ybVar3, ybVar4, ybVar5, ybVar6};
        f5357e = ybVarArr;
        j3.h(ybVarArr);
    }

    public static yb valueOf(String str) {
        return (yb) Enum.valueOf(yb.class, str);
    }

    public static yb[] values() {
        return (yb[]) f5357e.clone();
    }
}
