package cf;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xd {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xd f5285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ xd[] f5286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ dg.b f5287e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f5288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f5289b;

    static {
        wf.t tVar = wf.t.f35060a;
        xd xdVar = new xd("ALL", 0, tVar, null);
        f5285c = xdVar;
        xd[] xdVarArr = {xdVar, new xd("MANAGEMENT", 1, th.E("management"), 115), new xd("PROTECTION", 2, tVar, 116), new xd("ECONOMY", 3, th.E("economy"), 123), new xd("SOCIAL", 4, th.E("social"), 117), new xd("FUN", 5, th.F("minigame", "adventure"), 126), new xd("MECHANICS", 6, th.E("game-mechanics"), 129), new xd("TRAVEL", 7, th.E("transportation"), 134), new xd("WORLD", 8, th.E("worldgen"), 124), new xd("LIBRARIES", 9, th.F("library", "utility"), 122), new xd("OPTIMIZATION", 10, th.E("optimization"), null)};
        f5286d = xdVarArr;
        f5287e = j3.h(xdVarArr);
    }

    public xd(String str, int i4, List list, Integer num) {
        super(str, i4);
        this.f5288a = list;
        this.f5289b = num;
    }

    public static xd valueOf(String str) {
        return (xd) Enum.valueOf(xd.class, str);
    }

    public static xd[] values() {
        return (xd[]) f5286d.clone();
    }

    public final boolean a(le leVar) {
        if (this != f5285c) {
            int iOrdinal = leVar.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                if (this.f5288a.isEmpty()) {
                    return false;
                }
            } else {
                if (iOrdinal != 2) {
                    throw new bb.m(false);
                }
                if (this.f5289b == null) {
                    return false;
                }
            }
        }
        return true;
    }
}
