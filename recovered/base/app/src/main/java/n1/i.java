package n1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f28309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f28310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f28311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ i[] f28312d;

    static {
        i iVar = new i("Initial", 0);
        f28309a = iVar;
        i iVar2 = new i("Main", 1);
        f28310b = iVar2;
        i iVar3 = new i("Final", 2);
        f28311c = iVar3;
        f28312d = new i[]{iVar, iVar2, iVar3};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f28312d.clone();
    }
}
