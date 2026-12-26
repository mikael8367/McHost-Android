package df;

import android.os.SystemClock;
import cf.n5;
import com.mcdroid.service.ServerProcess;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f20274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f20275c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x1(ServerProcess serverProcess, ag.c cVar, int i4) {
        super(2, cVar);
        this.f20273a = i4;
        this.f20275c = serverProcess;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20273a) {
            case 0:
                x1 x1Var = new x1(this.f20275c, cVar, 0);
                x1Var.f20274b = obj;
                return x1Var;
            default:
                x1 x1Var2 = new x1(this.f20275c, cVar, 1);
                x1Var2.f20274b = obj;
                return x1Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f20273a) {
            case 0:
                x1 x1Var = (x1) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                x1Var.invokeSuspend(rVar);
                return rVar;
            default:
                x1 x1Var2 = (x1) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                x1Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        qf.t0 t0VarA;
        switch (this.f20273a) {
            case 0:
                ug.c0 c0Var = (ug.c0) this.f20274b;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                FileInputStream fileInputStream = this.f20275c.f18763t;
                kotlin.jvm.internal.m.c(fileInputStream);
                Charset UTF_8 = StandardCharsets.UTF_8;
                kotlin.jvm.internal.m.e(UTF_8, "UTF_8");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, UTF_8), 8192);
                while (ug.e0.z(c0Var)) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            return vf.r.f34459a;
                        }
                        String strT0 = sg.k.T0(8192, line);
                        this.f20275c.f18766u0 = SystemClock.elapsedRealtime();
                        ServerProcess serverProcess = this.f20275c;
                        serverProcess.s0(strT0, ServerProcess.g(serverProcess, strT0));
                        this.f20275c.I0(strT0);
                        ServerProcess.X(this.f20275c, strT0);
                    } catch (Exception unused) {
                    }
                }
                return vf.r.f34459a;
            default:
                ug.c0 c0Var2 = (ug.c0) this.f20274b;
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                FileInputStream fileInputStream2 = this.f20275c.f18761s;
                kotlin.jvm.internal.m.c(fileInputStream2);
                Charset UTF_9 = StandardCharsets.UTF_8;
                kotlin.jvm.internal.m.e(UTF_9, "UTF_8");
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream2, UTF_9), 8192);
                while (ug.e0.z(c0Var2)) {
                    try {
                        String line2 = bufferedReader2.readLine();
                        if (line2 == null) {
                            this.f20275c.u0("Output channel (stdout) closed.");
                            return vf.r.f34459a;
                        }
                        String strT1 = sg.k.T0(8192, line2);
                        this.f20275c.f18766u0 = SystemClock.elapsedRealtime();
                        ServerProcess serverProcess2 = this.f20275c;
                        serverProcess2.s0(strT1, ServerProcess.g(serverProcess2, strT1));
                        this.f20275c.I0(strT1);
                        ServerProcess.X(this.f20275c, strT1);
                        ServerProcess.z(this.f20275c, strT1);
                        if (qf.u0.f31030f.a(strT1) && !sg.k.f0(strT1, '<') && this.f20275c.V.getValue() == xe.i.f35982c) {
                            ServerProcess serverProcess3 = this.f20275c;
                            qf.u0 u0Var = serverProcess3.f18762s0;
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            synchronized (u0Var) {
                                t0VarA = u0Var.a(jElapsedRealtime);
                            }
                            serverProcess3.x0(t0VarA);
                        }
                        o4 o4Var = this.f20275c.f18748l0;
                        if (o4Var != null) {
                            o4Var.a(strT1);
                        }
                    } catch (Exception e10) {
                        this.f20275c.u0("Error reading stdout: " + e10.getMessage());
                    }
                }
                return vf.r.f34459a;
        }
    }
}
