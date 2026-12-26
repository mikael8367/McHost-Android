package hf;

import android.content.SharedPreferences;
import l0.t0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f23410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f23411c;

    public /* synthetic */ h(SharedPreferences sharedPreferences, t0 t0Var, int i4) {
        this.f23409a = i4;
        this.f23410b = sharedPreferences;
        this.f23411c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f23409a) {
            case 0:
                a.d(this.f23410b, this.f23411c);
                break;
            case 1:
                this.f23410b.edit().putBoolean("battery_hint_closed", true).apply();
                this.f23411c.setValue(Boolean.TRUE);
                break;
            default:
                this.f23411c.setValue(Boolean.FALSE);
                this.f23410b.edit().putBoolean("autoInvited", true).putBoolean("autoInvitedV3", true).apply();
                break;
        }
        return r.f34459a;
    }
}
