package x9;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g4 f35608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p1 f35609c;

    public /* synthetic */ k1(p1 p1Var, g4 g4Var, int i4) {
        this.f35607a = i4;
        this.f35608b = g4Var;
        this.f35609c = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35607a) {
            case 0:
                p1 p1Var = this.f35609c;
                p1Var.f35676a.V();
                p1Var.f35676a.Y(this.f35608b);
                break;
            case 1:
                p1 p1Var2 = this.f35609c;
                p1Var2.f35676a.V();
                z3 z3Var = p1Var2.f35676a;
                if (z3Var.U != null) {
                    ArrayList arrayList = new ArrayList();
                    z3Var.V = arrayList;
                    arrayList.addAll(z3Var.U);
                }
                m mVar = z3Var.f35878c;
                z3.T(mVar);
                j1 j1Var = (j1) mVar.f20791a;
                g4 g4Var = this.f35608b;
                String str = g4Var.f35544a;
                w8.z.h(str);
                w8.z.e(str);
                mVar.x();
                mVar.y();
                try {
                    SQLiteDatabase sQLiteDatabaseQ0 = mVar.q0();
                    String[] strArr = {str};
                    int iDelete = sQLiteDatabaseQ0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("events", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("queue", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("upload_queue", "app_id=?", strArr);
                    if (j1Var.f35597d.K(null, e0.f35457c1)) {
                        iDelete += sQLiteDatabaseQ0.delete("no_data_mode_events", "app_id=?", strArr);
                    }
                    int iDelete2 = iDelete + sQLiteDatabaseQ0.delete("diagnostic_signals", "app_id=?", strArr);
                    if (iDelete2 > 0) {
                        t0 t0Var = j1Var.f35599f;
                        j1.l(t0Var);
                        t0Var.J.g("Reset analytics data. app, records", str, Integer.valueOf(iDelete2));
                    }
                } catch (SQLiteException e10) {
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.g("Error resetting analytics data. appId, error", t0.G(str), e10);
                }
                if (g4Var.D) {
                    z3Var.Y(g4Var);
                }
                break;
            default:
                z3 z3Var2 = this.f35609c.f35676a;
                z3Var2.V();
                z3Var2.n0(this.f35608b);
                break;
        }
    }
}
