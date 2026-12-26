package ue;

import android.content.Context;
import bf.c2;
import bf.q0;
import bf.s3;
import cf.bl;
import cf.fe;
import cf.g3;
import cf.h7;
import cf.h9;
import cf.j3;
import cf.jj;
import cf.kj;
import cf.l5;
import cf.od;
import cf.p4;
import cf.qk;
import cf.v2;
import cf.w1;
import cf.wa;
import cf.z6;
import com.mcdroid.data.db.AppDatabase;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import df.l4;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import qf.a6;
import qf.g4;
import qf.h5;
import qf.i0;
import qf.p2;
import qf.r0;
import qf.r1;
import qf.v3;
import qf.y4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements sf.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f33441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33442b;

    public e(f fVar, int i4) {
        this.f33441a = fVar;
        this.f33442b = i4;
    }

    @Override // uf.a
    public final Object get() {
        f fVar = this.f33441a;
        int i4 = this.f33442b;
        switch (i4) {
            case 0:
                return new ze.u(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (AppDatabase) fVar.f33447c.get());
            case 1:
                Context context = ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a);
                kotlin.jvm.internal.m.f(context, "context");
                androidx.room.d0 d0VarE = z7.e0.e(context, AppDatabase.class, "mcdroid_db");
                d0VarE.a(ye.b.f36595a, ye.b.f36596b, ye.b.f36597c, ye.b.f36598d, ye.b.f36599e, ye.b.f36602h, ye.b.f36601g, ye.b.f36600f, ye.b.f36603i, ye.b.j, ye.b.f36606m, ye.b.f36605l, ye.b.f36604k, ye.b.f36610q, ye.b.f36609p, ye.b.f36608o, ye.b.f36607n);
                return (AppDatabase) d0VarE.b();
            case 2:
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                builder.c(30L, timeUnit);
                builder.d(30L, timeUnit);
                return new OkHttpClient(builder);
            case 3:
                sf.c cVar = fVar.f33450f;
                ApplicationContextModule applicationContextModule = fVar.f33445a;
                return new v2((w1) cVar.get(), fVar.b(), new fe(fVar.a()), new k9.e(ApplicationContextModule_ProvideContextFactory.provideContext(applicationContextModule), fVar.a(), (l5) fVar.f33451g.get()), fVar.a(), ApplicationContextModule_ProvideContextFactory.provideContext(applicationContextModule));
            case 4:
                return new w1((OkHttpClient) fVar.f33449e.get());
            case 5:
                return new l5();
            case 6:
                z6 z6VarA = fVar.a();
                ApplicationContextModule applicationContextModule2 = fVar.f33445a;
                return new h9(z6VarA, new we.m(fVar.a(), new fe(fVar.a()), new k9.e(ApplicationContextModule_ProvideContextFactory.provideContext(applicationContextModule2), fVar.a(), (l5) fVar.f33451g.get()), new fe(ApplicationContextModule_ProvideContextFactory.provideContext(applicationContextModule2))), ApplicationContextModule_ProvideContextFactory.provideContext(applicationContextModule2));
            case 7:
                return new g4(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (p2) fVar.j.get(), (v3) fVar.f33454k.get(), (a6) fVar.f33455l.get());
            case 8:
                return new p2(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 9:
                return new v3(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (OkHttpClient) fVar.f33449e.get());
            case 10:
                return new a6((OkHttpClient) fVar.f33449e.get());
            case 11:
                return new c2(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (q0) fVar.f33457n.get(), (AppDatabase) fVar.f33447c.get(), (kj) fVar.f33458o.get(), (s3) fVar.f33462s.get());
            case 12:
                return new q0((OkHttpClient) fVar.f33449e.get());
            case 13:
                AppDatabase appDatabase = (AppDatabase) fVar.f33447c.get();
                kotlin.jvm.internal.m.f(appDatabase, "appDatabase");
                we.m mVarF = appDatabase.f();
                j3.e(mVarF);
                return new kj(mVarF);
            case 14:
                return new s3(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (ve.f) fVar.f33459p.get(), (ve.d0) fVar.f33460q.get(), (p4) fVar.f33461r.get(), (kj) fVar.f33458o.get());
            case 15:
                return new ve.f(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 16:
                return new ve.d0(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (a6) fVar.f33455l.get());
            case 17:
                return new p4();
            case 18:
                return new h5(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 19:
                return new wa((p4) fVar.f33461r.get(), (OkHttpClient) fVar.f33449e.get(), (AppDatabase) fVar.f33447c.get(), (kj) fVar.f33458o.get(), ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (af.x) fVar.f33465v.get(), (l4) fVar.f33466w.get());
            case 20:
                return new af.x(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (AppDatabase) fVar.f33447c.get(), (p4) fVar.f33461r.get());
            case 21:
                return new l4((OkHttpClient) fVar.f33449e.get());
            case 22:
                return new y4((ve.d0) fVar.f33460q.get(), (ve.f) fVar.f33459p.get());
            case 23:
                return new g3((w1) fVar.f33450f.get(), (wa) fVar.f33467x.get(), fVar.b());
            case 24:
                return new qk((kj) fVar.f33458o.get(), (p4) fVar.f33461r.get(), (OkHttpClient) fVar.f33449e.get(), ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 25:
                return new jj((p4) fVar.f33461r.get(), (od) fVar.B.get(), (kj) fVar.f33458o.get());
            case 26:
                return new od((p4) fVar.f33461r.get(), (OkHttpClient) fVar.f33449e.get());
            case 27:
                return new bl((wa) fVar.f33467x.get(), (od) fVar.B.get(), fVar.b());
            case 28:
                return new h7(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a), (kj) fVar.f33458o.get(), (p4) fVar.f33461r.get());
            case 29:
                return new i0(ApplicationContextModule_ProvideContextFactory.provideContext(fVar.f33445a));
            case 30:
                return new r0();
            case 31:
                return new r1((OkHttpClient) fVar.f33449e.get());
            default:
                throw new AssertionError(i4);
        }
    }
}
