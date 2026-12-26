package g2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f21877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f21878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f21879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f21880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ w[] f21881e;

    static {
        w wVar = new w("StartInput", 0);
        f21877a = wVar;
        w wVar2 = new w("StopInput", 1);
        f21878b = wVar2;
        w wVar3 = new w("ShowKeyboard", 2);
        f21879c = wVar3;
        w wVar4 = new w("HideKeyboard", 3);
        f21880d = wVar4;
        f21881e = new w[]{wVar, wVar2, wVar3, wVar4};
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f21881e.clone();
    }
}
