package x5;

import a6.r;
import kotlin.jvm.internal.m;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35339b;

    static {
        m.e(v.g("NetworkNotRoamingCtrlr"), "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(y5.e tracker) {
        super(tracker);
        m.f(tracker, "tracker");
        this.f35339b = 7;
    }

    @Override // x5.d
    public final boolean c(r workSpec) {
        m.f(workSpec, "workSpec");
        return workSpec.j.f31425a == 4;
    }

    @Override // x5.b
    public final int d() {
        return this.f35339b;
    }

    @Override // x5.b
    public final boolean e(Object obj) {
        w5.e value = (w5.e) obj;
        m.f(value, "value");
        return (value.f34722a && value.f34725d) ? false : true;
    }
}
