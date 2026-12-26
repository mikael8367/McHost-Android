package cf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 cf.lj[], still in use, count: 1, list:
  (r0v4 cf.lj[]) from 0x00c9: INVOKE (r0v4 cf.lj[]) STATIC call: cf.j3.h(java.lang.Enum[]):dg.b A[MD:(java.lang.Enum[]):dg.b (m)] (LINE:202)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class lj {
    VANILLA("Vanilla", true),
    SNAPSHOT("Snapshot", true),
    PAPER("Paper", true),
    PURPUR("Purpur", true),
    BUNGEECORD("BungeeCord", true),
    VELOCITY("Velocity", true),
    MOHIST("Mohist", true),
    FORGE("Forge", true),
    FABRIC("Fabric", true),
    ARCLIGHT("Arclight", true),
    NEOFORGE("NeoForge", true),
    MINESTOM("Minestom", true),
    BEDROCK("Bedrock", false),
    UNKNOWN_JAVA("Server JAR", true);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4279b;

    static {
        j3.h(ljVarArr);
    }

    public lj(String str, boolean z2) {
        super(str, i);
        this.f4278a = str;
        this.f4279b = z2;
    }

    public static lj valueOf(String str) {
        return (lj) Enum.valueOf(lj.class, str);
    }

    public static lj[] values() {
        return (lj[]) M.clone();
    }
}
