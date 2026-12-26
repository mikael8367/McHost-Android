package lf;

import android.content.Context;
import android.content.Intent;
import android.database.SQLException;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import com.google.android.gms.internal.ads.oa0;
import com.unity3d.services.UnityAdsConstants;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k6 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27127c;

    public /* synthetic */ k6(int i4, Object obj, Object obj2) {
        this.f27125a = i4;
        this.f27126b = obj;
        this.f27127c = obj2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f27125a) {
            case 0:
                qf.o5 o5Var = (qf.o5) this.f27126b;
                Locale locale = (Locale) this.f27127c;
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                y1.s.d(semantics, o5Var.f30888a.getDayOfWeek().getDisplayName(TextStyle.FULL, locale) + ' ' + o5Var.f30889b);
                return vf.r.f34459a;
            case 1:
                kg.c cVar = (kg.c) this.f27126b;
                l0.t0 t0Var = (l0.t0) this.f27127c;
                String it = (String) obj;
                kotlin.jvm.internal.m.f(it, "it");
                cVar.invoke(it);
                t0Var.setValue(null);
                return vf.r.f34459a;
            case 2:
                Executor executor = (Executor) this.f27126b;
                i3.f fVar = (i3.f) this.f27127c;
                j3.e e10 = (j3.e) obj;
                kotlin.jvm.internal.m.f(e10, "e");
                executor.execute(new o3.c(fVar, e10, 0));
                return vf.r.f34459a;
            case 3:
                t.b bVar = (t.b) this.f27126b;
                of.a aVar = (of.a) this.f27127c;
                s1.h0 drawWithContent = (s1.h0) obj;
                kotlin.jvm.internal.m.f(drawWithContent, "$this$drawWithContent");
                f1.b bVar2 = drawWithContent.f31833a;
                drawWithContent.a();
                float fFloatValue = ((Number) bVar.d()).floatValue();
                if (fFloatValue < 1.0f) {
                    for (int i4 = 0; i4 < 14; i4++) {
                        float fC = ((0.9f * fFloatValue) + 0.15f) * c1.f.c(bVar2.f());
                        float f10 = 2;
                        double d10 = i4 * 0.4488f;
                        long jA = d9.a.a((((float) Math.cos(d10)) * fC * 1.8f) + (c1.f.d(bVar2.f()) / f10), (((float) Math.sin(d10)) * fC) + (c1.f.b(bVar2.f()) / f10));
                        float f11 = 4;
                        f1.d.s(drawWithContent, d1.u.c(1.0f - fFloatValue, i4 % 3 == 0 ? d1.u.f19345c : aVar.f28642b), jA, kb.a2.a(drawWithContent.W(f11), drawWithContent.W(f11)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                    }
                }
                return vf.r.f34459a;
            case 4:
                CancellationSignal cancellationSignal = (CancellationSignal) this.f27126b;
                p3.c cVar2 = (p3.c) this.f27127c;
                Context context = cVar2.f29622e;
                p8.h hVar = (p8.h) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!n3.h.a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    o3.b.a(cVar2.f29626i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", hVar.f29801a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!n3.h.a(cancellationSignal)) {
                            cVar2.e().execute(new androidx.lifecycle.h0(cVar2, 13));
                        }
                    }
                    break;
                }
                return vf.r.f34459a;
            case 5:
                qf.h5 h5Var = (qf.h5) this.f27126b;
                String key = (String) this.f27127c;
                l0.d0 DisposableEffect = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                h5Var.getClass();
                kotlin.jvm.internal.m.f(key, "key");
                h5Var.e(new p4(2, h5Var, key, true));
                return new d0.q1(3, h5Var, key);
            case 6:
                ((vg.d) this.f27126b).f34465b.removeCallbacks((pc.b) this.f27127c);
                return vf.r.f34459a;
            case 7:
                we.d dVar = (we.d) this.f27126b;
                we.e eVar = (we.e) this.f27127c;
                g5.a connection = (g5.a) obj;
                oa0 oa0Var = (oa0) dVar.f34993e;
                oa0Var.getClass();
                kotlin.jvm.internal.m.f(connection, "connection");
                try {
                    ((af.x2) oa0Var.f11258b).l(connection, eVar);
                    break;
                } catch (SQLException e11) {
                    oa0.i(e11);
                    ((we.c) oa0Var.f11259c).i(connection, eVar);
                }
                return vf.r.f34459a;
            case 8:
                we.d dVar2 = (we.d) this.f27126b;
                ArrayList arrayList = (ArrayList) this.f27127c;
                g5.a connection2 = (g5.a) obj;
                af.x2 x2Var = (af.x2) dVar2.f34991c;
                kotlin.jvm.internal.m.f(connection2, "connection");
                g5.c cVarJ0 = connection2.j0("INSERT OR ABORT INTO `managed_plugins` (`serverId`,`projectId`,`versionId`,`name`,`fileName`,`sha512`,`metadata`,`source`,`projectSlug`,`versionNumber`,`installedFilePath`,`minecraftVersion`,`platform`,`installedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
                try {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        if (obj2 != null) {
                            x2Var.c(cVarJ0, obj2);
                            cVarJ0.c0();
                            cVarJ0.reset();
                        }
                    }
                    cf.t5.e(cVarJ0, null);
                    return vf.r.f34459a;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        cf.t5.e(cVarJ0, th2);
                        throw th3;
                    }
                }
            case 9:
                we.d dVar3 = (we.d) this.f27126b;
                List list = (List) this.f27127c;
                g5.a connection3 = (g5.a) obj;
                oa0 oa0Var2 = (oa0) dVar3.f34992d;
                oa0Var2.getClass();
                kotlin.jvm.internal.m.f(connection3, "connection");
                if (list != null) {
                    for (Object obj3 : list) {
                        try {
                            ((af.x2) oa0Var2.f11258b).l(connection3, obj3);
                        } catch (SQLException e12) {
                            oa0.i(e12);
                            ((we.c) oa0Var2.f11259c).i(connection3, obj3);
                        }
                    }
                }
                return vf.r.f34459a;
            default:
                we.d dVar4 = (we.d) this.f27126b;
                we.f fVar2 = (we.f) this.f27127c;
                g5.a connection4 = (g5.a) obj;
                oa0 oa0Var3 = (oa0) dVar4.f34994f;
                oa0Var3.getClass();
                kotlin.jvm.internal.m.f(connection4, "connection");
                try {
                    ((af.x2) oa0Var3.f11258b).l(connection4, fVar2);
                    break;
                } catch (SQLException e13) {
                    oa0.i(e13);
                    ((we.c) oa0Var3.f11259c).i(connection4, fVar2);
                }
                return vf.r.f34459a;
        }
    }
}
