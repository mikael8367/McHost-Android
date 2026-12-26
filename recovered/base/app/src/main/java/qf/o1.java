package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f30861a = new sg.i("\u001b\\[[0-9;]*[A-Za-z]");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f30862b = new sg.i("(?:]:|\\[INFO])\\s+([.*!~+\\-]?[A-Za-z0-9_]{1,16}) joined the game");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f30863c = new sg.i("(?:]:|\\[INFO])\\s+([.*!~+\\-]?[A-Za-z0-9_]{1,16})\\[[^\\]]*] logged in with entity id");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sg.i f30864d = new sg.i("(?:]:|\\[INFO])\\s+([.*!~+\\-]?[A-Za-z0-9_]{1,16}) left the game");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final sg.i f30865e = new sg.i("(?:]:|\\[INFO])\\s+([.*!~+\\-]?[A-Za-z0-9_]{1,16}) lost connection:");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final sg.i f30866f = new sg.i("(?:]:|\\[INFO])\\s+Stopping (the )?server");

    public static t a(String raw) {
        kotlin.jvm.internal.m.f(raw, "raw");
        if (sg.k.f0(raw, (char) 27)) {
            raw = f30861a.f(raw, "");
        }
        if (!sg.k.e0(raw, " the game", false) && !sg.k.e0(raw, " logged in with ", false) && !sg.k.e0(raw, " lost connection:", false)) {
            return null;
        }
        sg.g gVarB = f30862b.b(raw);
        if (gVarB != null) {
            return new m1((String) ((sg.f) gVarB.a()).get(1));
        }
        sg.g gVarB2 = f30863c.b(raw);
        if (gVarB2 != null) {
            return new m1((String) ((sg.f) gVarB2.a()).get(1));
        }
        sg.g gVarB3 = f30864d.b(raw);
        if (gVarB3 != null) {
            return new n1((String) ((sg.f) gVarB3.a()).get(1));
        }
        sg.g gVarB4 = f30865e.b(raw);
        if (gVarB4 != null) {
            return new n1((String) ((sg.f) gVarB4.a()).get(1));
        }
        return null;
    }
}
