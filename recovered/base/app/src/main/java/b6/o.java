package b6;

import androidx.work.impl.WorkDatabase;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c6.c f2160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s5.c f2161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a6.s f2162c;

    static {
        v.g("WMFgUpdater");
    }

    public o(WorkDatabase workDatabase, s5.c cVar, c6.c cVar2) {
        this.f2161b = cVar;
        this.f2160a = cVar2;
        this.f2162c = workDatabase.workSpecDao();
    }
}
