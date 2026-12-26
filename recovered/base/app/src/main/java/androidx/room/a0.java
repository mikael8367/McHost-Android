package androidx.room;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1558a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1559b;

    public a0(af.i iVar) {
        this.f1559b = iVar;
    }

    public final void a(h5.a db2) throws IOException {
        switch (this.f1558a) {
            case 0:
                kotlin.jvm.internal.m.f(db2, "db");
                ((af.i) this.f1559b).invoke(db2);
                return;
            default:
                kotlin.jvm.internal.m.f(db2, "db");
                db2.j();
                try {
                    StringBuilder sb2 = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                    ((r5.w) ((r5.a) this.f1559b)).getClass();
                    sb2.append(System.currentTimeMillis() - s5.n.f32018a);
                    sb2.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                    db2.n(sb2.toString());
                    db2.E();
                    return;
                } finally {
                    db2.P();
                }
        }
    }

    public a0(r5.a clock) {
        kotlin.jvm.internal.m.f(clock, "clock");
        this.f1559b = clock;
    }
}
