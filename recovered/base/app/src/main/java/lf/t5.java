package lf;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t5 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f27553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.g f27554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27555d;

    public /* synthetic */ t5(int i4, Context context, l0.t0 t0Var, xe.g gVar) {
        this.f27552a = i4;
        this.f27553b = context;
        this.f27554c = gVar;
        this.f27555d = t0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        switch (this.f27552a) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                this.f27555d.setValue(bool);
                String serverId = this.f27554c.f35954a;
                Context c10 = this.f27553b;
                kotlin.jvm.internal.m.f(c10, "c");
                kotlin.jvm.internal.m.f(serverId, "serverId");
                c10.getSharedPreferences("premium_motd_badge", 0).edit().putBoolean(serverId, zBooleanValue).apply();
                break;
            case 1:
                boolean zBooleanValue2 = bool.booleanValue();
                this.f27555d.setValue(bool);
                String serverId2 = this.f27554c.f35954a;
                Context c11 = this.f27553b;
                kotlin.jvm.internal.m.f(c11, "c");
                kotlin.jvm.internal.m.f(serverId2, "serverId");
                c11.getSharedPreferences("empty_server_stop", 0).edit().putBoolean(serverId2, zBooleanValue2).apply();
                break;
            default:
                boolean zBooleanValue3 = bool.booleanValue();
                this.f27555d.setValue(bool);
                String serverId3 = this.f27554c.f35954a;
                Context c12 = this.f27553b;
                kotlin.jvm.internal.m.f(c12, "c");
                kotlin.jvm.internal.m.f(serverId3, "serverId");
                c12.getSharedPreferences("play_window_notices", 0).edit().putBoolean(serverId3.concat(".chat"), zBooleanValue3).apply();
                break;
        }
        return vf.r.f34459a;
    }
}
