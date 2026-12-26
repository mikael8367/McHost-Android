package cf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:370)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class zk {
    public static final /* synthetic */ dg.b C;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ zk[] f5461f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5466e;

    /* JADX INFO: Fake field, exist only in values array */
    zk EF12;

    static {
        String str = null;
        String str2 = null;
        zk[] zkVarArr = {new zk("NORMAL", 0, "Normal", (String) null, str2, str, 30), new zk("FLAT", 1, "Flat", str2, str, (String) null, 30), new zk("ONE_BLOCK", 2, "OneBlock", "qq7CK8U4", "AOneBlock", "oneblock_world", 16), new zk("SKYBLOCK", 3, "Skyblock", "ASGn77Qd", "BSkyBlock", "bskyblock_world", 16), new zk("ACID_ISLAND", 4, "AcidIsland", "Q6dUFUcW", "AcidIsland", "acidisland_world", true)};
        f5461f = zkVarArr;
        C = j3.h(zkVarArr);
    }

    public /* synthetic */ zk(String str, int i4, String str2, String str3, String str4, String str5, int i10) {
        this(str, i4, str2, (i10 & 2) != 0 ? null : str3, (i10 & 4) != 0 ? null : str4, (i10 & 8) != 0 ? null : str5, false);
    }

    public static zk valueOf(String str) {
        return (zk) Enum.valueOf(zk.class, str);
    }

    public static zk[] values() {
        return (zk[]) f5461f.clone();
    }

    public final boolean a() {
        return this.f5463b != null;
    }

    public zk(String str, int i4, String str2, String str3, String str4, String str5, boolean z2) {
        super(str, i4);
        this.f5462a = str2;
        this.f5463b = str3;
        this.f5464c = str4;
        this.f5465d = str5;
        this.f5466e = z2;
    }
}
