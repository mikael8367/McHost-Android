package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c8 extends i8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q7 f3381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(q7 loader, String str, List mods) {
        super("LOADER:".concat(str));
        kotlin.jvm.internal.m.f(loader, "loader");
        kotlin.jvm.internal.m.f(mods, "mods");
        this.f3381b = loader;
        this.f3382c = str;
        this.f3383d = mods;
    }
}
