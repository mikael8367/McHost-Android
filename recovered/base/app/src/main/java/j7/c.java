package j7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f24876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f24877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f24878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c[] f24879d;

    static {
        c cVar = new c("NETWORK_UNMETERED", 0);
        f24876a = cVar;
        c cVar2 = new c("DEVICE_IDLE", 1);
        f24877b = cVar2;
        c cVar3 = new c("DEVICE_CHARGING", 2);
        f24878c = cVar3;
        f24879d = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f24879d.clone();
    }
}
