package dd;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1 f19696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1 f19697b;

    public v0(k1 timeProvider, l1 uuidGenerator) {
        kotlin.jvm.internal.m.f(timeProvider, "timeProvider");
        kotlin.jvm.internal.m.f(uuidGenerator, "uuidGenerator");
        this.f19696a = timeProvider;
        this.f19697b = uuidGenerator;
    }

    public final n0 a(n0 n0Var) {
        String str;
        this.f19697b.getClass();
        UUID uuidRandomUUID = UUID.randomUUID();
        kotlin.jvm.internal.m.e(uuidRandomUUID, "randomUUID(...)");
        String string = uuidRandomUUID.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        String lowerCase = sg.r.V(string, "-", "").toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        return new n0(n0Var != null ? n0Var.f19656c + 1 : 0, this.f19696a.a().f19638b, lowerCase, (n0Var == null || (str = n0Var.f19655b) == null) ? lowerCase : str);
    }
}
