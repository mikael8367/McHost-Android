package af;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import cf.hj;
import cf.kj;
import cf.n5;
import cf.p4;
import cf.th;
import com.fatfrog.mchost.R;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import com.unity3d.services.UnityAdsConstants;
import df.l4;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import kotlinx.coroutines.sync.Mutex;
import okhttp3.Call;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f851c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(int i4, String str, ag.c cVar) {
        super(2, cVar);
        this.f849a = 0;
        this.f850b = i4;
        this.f851c = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f849a) {
            case 0:
                return new t3(this.f850b, (String) this.f851c, cVar);
            case 1:
                return new t3((androidx.room.m1) this.f851c, cVar, 1);
            case 2:
                return new t3((bf.c2) this.f851c, cVar, 2);
            case 3:
                return new t3((Mutex) this.f851c, cVar, 3);
            case 4:
                return new t3((ug.h0) this.f851c, cVar, 4);
            case 5:
                return new t3((List) this.f851c, cVar, 5);
            case 6:
                return new t3((ug.i1) this.f851c, cVar, 6);
            case 7:
                return new t3((ConstraintTrackingWorker) this.f851c, cVar, 7);
            case 8:
                return new t3((ServerProcess) this.f851c, cVar, 8);
            case 9:
                return new t3((l4) this.f851c, cVar, 9);
            case 10:
                return new t3((f2.c) this.f851c, cVar, 10);
            case 11:
                return new t3((f6.l) this.f851c, cVar, 11);
            case 12:
                return new t3((gf.v) this.f851c, cVar, 12);
            case 13:
                return new t3((gf.z) this.f851c, cVar, 13);
            case 14:
                return new t3((ug.i0) this.f851c, cVar, 14);
            case 15:
                return new t3((e.h) this.f851c, cVar, 15);
            case 16:
                return new t3((n1.a0) this.f851c, cVar, 16);
            case 17:
                return new t3((Intent) this.f851c, cVar, 17);
            case 18:
                return new t3((qf.p2) this.f851c, cVar, 18);
            case 19:
                return new t3((rb.b) this.f851c, cVar, 19);
            case 20:
                return new t3((t1.u2) this.f851c, cVar, 20);
            case 21:
                return new t3((u.c0) this.f851c, cVar, 21);
            case 22:
                return new t3((u.v0) this.f851c, cVar, 22);
            case 23:
                return new t3((v4.a) this.f851c, cVar, 23);
            default:
                return new t3((xg.g) this.f851c, cVar, 24);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Exception {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f849a) {
            case 0:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 5:
                ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 6:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 11:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 12:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 13:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 14:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 15:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 16:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 17:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 18:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 19:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 20:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 21:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 22:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 23:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            default:
                return ((t3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:204:0x032c  */
    /* JADX WARN: Code duplicated, block: B:222:0x0368  */
    /* JADX WARN: Code duplicated, block: B:261:0x041d  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        String str;
        Object objI;
        String str2;
        Object objI2;
        String str3;
        Object objI3;
        q8.c cVar;
        boolean zI = false;
        i = 0;
        int i4 = 0;
        zI = false;
        zI = false;
        zI = false;
        ag.c cVar2 = null;
        switch (this.f849a) {
            case 0:
                String input = (String) this.f851c;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                int i10 = this.f850b;
                if (1024 <= i10 && i10 < 65536) {
                    Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    kotlin.jvm.internal.m.f(input, "input");
                    if (patternCompile.matcher(input).matches()) {
                        Socket socket = new Socket();
                        try {
                            socket.setSoTimeout(UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);
                            socket.connect(new InetSocketAddress("127.0.0.1", i10), 1500);
                            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
                            dataOutputStream.writeInt(2);
                            byte[] bytes = input.getBytes(sg.a.f32173b);
                            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                            dataOutputStream.write(bytes);
                            dataOutputStream.flush();
                            DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
                            int i11 = dataInputStream.readInt();
                            if (1 > i11 || i11 >= 65537) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            byte[] bArr = new byte[i11];
                            dataInputStream.readFully(bArr);
                            JSONObject jSONObject = new JSONObject(new String(bArr, sg.a.f32172a));
                            if (jSONObject.getInt("protocol") != 1) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            if (jSONObject.getJSONArray("plugins").length() > 256) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            if (Math.abs(System.currentTimeMillis() - jSONObject.getLong("timestamp")) > 10000) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            socket.close();
                            return jSONObject;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                v6.a.e(socket, th2);
                                throw th3;
                            }
                        }
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i12 = this.f850b;
                if (i12 == 0) {
                    n5.y(obj);
                    androidx.room.m1 m1Var = (androidx.room.m1) this.f851c;
                    this.f850b = 1;
                    if (m1Var.f(this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 2:
                bf.c2 c2Var = (bf.c2) this.f851c;
                bg.a aVar3 = bg.a.f2840a;
                int i13 = this.f850b;
                try {
                    try {
                        try {
                            if (i13 == 0) {
                                n5.y(obj);
                                this.f850b = 1;
                                if (c2Var.g(this) == aVar3) {
                                    return aVar3;
                                }
                            } else {
                                if (i13 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                n5.y(obj);
                            }
                            break;
                        } catch (Exception unused) {
                            xg.h1 h1Var = c2Var.f2382r;
                            h1Var.getClass();
                            h1Var.k(null, "Remote connection unavailable");
                            ServerService serverService = c2Var.f2375k;
                            if (serverService != null) {
                                serverService.p();
                            }
                        }
                        c2Var.f2377m = false;
                        return vf.r.f34459a;
                    } catch (Throwable th4) {
                        c2Var.f2377m = false;
                        throw th4;
                    }
                } catch (CancellationException e10) {
                    throw e10;
                }
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i14 = this.f850b;
                if (i14 != 0 && i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                while (((Mutex) this.f851c).k()) {
                    this.f850b = 1;
                    if (ug.e0.n(250L, this) == aVar4) {
                        return aVar4;
                    }
                }
                return Boolean.TRUE;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                int i15 = this.f850b;
                if (i15 == 0) {
                    n5.y(obj);
                    ug.h0 h0Var = (ug.h0) this.f851c;
                    this.f850b = 1;
                    if (h0Var.await(this) == aVar5) {
                        return aVar5;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                int i16 = this.f850b;
                try {
                    if (i16 != 0) {
                        if (i16 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        throw new bb.m(18, (byte) 0);
                    }
                    n5.y(obj);
                    this.f850b = 1;
                    ug.e0.i(this);
                    return aVar6;
                } catch (Throwable th5) {
                    List list = (List) this.f851c;
                    kotlin.jvm.internal.m.c(list);
                    Iterator it = wf.m.N0(list).iterator();
                    while (it.hasNext()) {
                        ((Call) it.next()).cancel();
                    }
                    throw th5;
                }
            case 6:
                bg.a aVar7 = bg.a.f2840a;
                int i17 = this.f850b;
                if (i17 == 0) {
                    n5.y(obj);
                    ug.i1 i1Var = (ug.i1) this.f851c;
                    this.f850b = 1;
                    if (i1Var.join(this) == aVar7) {
                        return aVar7;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 7:
                bg.a aVar8 = bg.a.f2840a;
                int i18 = this.f850b;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f851c;
                this.f850b = 1;
                Object objB = ConstraintTrackingWorker.b(constraintTrackingWorker, this);
                return objB == aVar8 ? aVar8 : objB;
            case 8:
                bg.a aVar9 = bg.a.f2840a;
                int i19 = this.f850b;
                if (i19 == 0) {
                    n5.y(obj);
                    this.f850b = 1;
                    if (ug.e0.n(60000L, this) == aVar9) {
                        return aVar9;
                    }
                } else {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                if (!((ServerProcess) this.f851c).C && !((ServerProcess) this.f851c).L && ((ServerProcess) this.f851c).o0() && ((ServerProcess) this.f851c).V.getValue() == xe.i.f35982c) {
                    ze.i iVar = ze.i.f37320a;
                    ServerProcess serverProcess = (ServerProcess) this.f851c;
                    ze.i.b(iVar, serverProcess.f18728a, "SERVER_RUNNING_60S", serverProcess.f18747l, serverProcess.f18749m, null, 60000L, 16);
                }
                return vf.r.f34459a;
            case 9:
                bg.a aVar10 = bg.a.f2840a;
                int i20 = this.f850b;
                if (i20 == 0) {
                    n5.y(obj);
                    ug.b2 b2Var = ((l4) this.f851c).f20005c;
                    if (b2Var == null) {
                        return null;
                    }
                    this.f850b = 1;
                    if (b2Var.join(this) == aVar10) {
                        return aVar10;
                    }
                } else {
                    if (i20 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 10:
                bg.a aVar11 = bg.a.f2840a;
                int i21 = this.f850b;
                if (i21 == 0) {
                    n5.y(obj);
                    f2.c cVar3 = (f2.c) this.f851c;
                    this.f850b = 1;
                    if (cVar3.a(this) == aVar11) {
                        return aVar11;
                    }
                } else {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 11:
                f6.l lVar = (f6.l) this.f851c;
                bg.a aVar12 = bg.a.f2840a;
                int i22 = this.f850b;
                if (i22 == 0) {
                    n5.y(obj);
                    d6.f fVarW = l0.p.W(new a2.a(lVar, 11));
                    e5.a aVar13 = new e5.a(lVar, cVar2, 6);
                    int i23 = xg.d0.f36063a;
                    yg.j jVar = new yg.j(new dd.z0(aVar13, (ag.c) null), fVarW, ag.i.f965a, -2, wg.a.f35065a);
                    f6.j jVar2 = new f6.j(lVar, zI ? 1 : 0);
                    this.f850b = 1;
                    if (jVar.collect(jVar2, this) == aVar12) {
                        return aVar12;
                    }
                } else {
                    if (i22 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 12:
                bg.a aVar14 = bg.a.f2840a;
                int i24 = this.f850b;
                if (i24 == 0) {
                    n5.y(obj);
                    gf.v vVar = (gf.v) this.f851c;
                    kj kjVar = vVar.f22797a;
                    String str4 = vVar.f22800d;
                    this.f850b = 1;
                    obj = kjVar.f4173a.m(str4, this);
                    if (obj == aVar14) {
                        return aVar14;
                    }
                } else {
                    if (i24 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                xe.g gVar = (xe.g) obj;
                ((gf.v) this.f851c).f22801e.j(gVar);
                if (gVar != null) {
                    gf.v vVar2 = (gf.v) this.f851c;
                    xe.k kVar = gVar.f35958e;
                    xe.k kVar2 = xe.k.f35997c;
                    if (kVar == kVar2) {
                        xg.h1 h1Var2 = vVar2.f22803g;
                        Boolean bool = Boolean.FALSE;
                        h1Var2.getClass();
                        h1Var2.k(null, bool);
                        if (vVar2.f22804h.getValue() == null) {
                            xg.h1 h1Var3 = vVar2.f22804h;
                            Context context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI3 = context.getString(R.string.t_f8a84ba718);
                                } catch (Throwable th6) {
                                    objI3 = n5.i(th6);
                                }
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                str3 = (String) objI3;
                                if (str3 == null) {
                                    str3 = "Legacy Minestom entry is no longer supported. Upload complete runnable server files instead.";
                                }
                            } else {
                                str3 = "Legacy Minestom entry is no longer supported. Upload complete runnable server files instead.";
                            }
                            h1Var3.getClass();
                            h1Var3.k(null, str3);
                        }
                    } else {
                        xe.k kVar3 = xe.k.f35998d;
                        if (kVar == kVar3) {
                            xg.h1 h1Var4 = vVar2.f22803g;
                            Boolean bool2 = Boolean.FALSE;
                            h1Var4.getClass();
                            h1Var4.k(null, bool2);
                            if (vVar2.f22804h.getValue() == null) {
                                xg.h1 h1Var5 = vVar2.f22804h;
                                Context context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    try {
                                        objI2 = context2.getString(R.string.t_5f9f74053d);
                                    } catch (Throwable th7) {
                                        objI2 = n5.i(th7);
                                    }
                                    if (objI2 instanceof vf.h) {
                                        objI2 = null;
                                    }
                                    str2 = (String) objI2;
                                    if (str2 == null) {
                                        str2 = "Legacy Cuberite entry is no longer supported. Create a new server with complete runnable Java server files.";
                                    }
                                } else {
                                    str2 = "Legacy Cuberite entry is no longer supported. Create a new server with complete runnable Java server files.";
                                }
                                h1Var5.getClass();
                                h1Var5.k(null, str2);
                            }
                        } else if (kVar == xe.k.f35999e) {
                            xg.h1 h1Var6 = vVar2.f22803g;
                            Boolean bool3 = Boolean.FALSE;
                            h1Var6.getClass();
                            h1Var6.k(null, bool3);
                            if (vVar2.f22804h.getValue() == null) {
                                xg.h1 h1Var7 = vVar2.f22804h;
                                Set set = cf.t.f4874a;
                                h1Var7.j(cf.t.b(cf.g.UNKNOWN));
                            }
                        } else {
                            xg.h1 h1Var8 = vVar2.f22803g;
                            p4 p4Var = vVar2.f22798b;
                            Context context3 = vVar2.f22799c;
                            if (kVar != kVar2 && kVar != kVar3) {
                                if (kVar == xe.k.f36000f) {
                                    String nativeLibraryDir = context3.getApplicationInfo().nativeLibraryDir;
                                    kotlin.jvm.internal.m.e(nativeLibraryDir, "nativeLibraryDir");
                                    File file = new File(nativeLibraryDir, "libpumpkin.so");
                                    if (file.isFile() && file.length() > 1000000) {
                                        zI = true;
                                    }
                                } else {
                                    p4Var.getClass();
                                    File fileW = p4.w(context3, gVar);
                                    String str5 = gVar.f35972t;
                                    if (str5 == null) {
                                        str5 = "server.jar";
                                    }
                                    zI = p4Var.e(fileW, str5).i();
                                }
                            }
                            Boolean boolValueOf = Boolean.valueOf(zI);
                            h1Var8.getClass();
                            h1Var8.k(null, boolValueOf);
                            if (!((Boolean) vVar2.f22803g.getValue()).booleanValue() && vVar2.f22804h.getValue() == null) {
                                xg.h1 h1Var9 = vVar2.f22804h;
                                Context context4 = qf.c.f30553c;
                                if (context4 != null) {
                                    try {
                                        objI = context4.getString(R.string.t_8b72fb6fff);
                                    } catch (Throwable th8) {
                                        objI = n5.i(th8);
                                    }
                                    if (objI instanceof vf.h) {
                                        objI = null;
                                    }
                                    str = (String) objI;
                                    if (str == null) {
                                        str = "Choose valid server files in Content.";
                                    }
                                } else {
                                    str = "Choose valid server files in Content.";
                                }
                                h1Var9.getClass();
                                h1Var9.k(null, str);
                            }
                        }
                    }
                    break;
                }
                return vf.r.f34459a;
            case 13:
                gf.z zVar = (gf.z) this.f851c;
                bg.a aVar15 = bg.a.f2840a;
                int i25 = this.f850b;
                if (i25 == 0) {
                    n5.y(obj);
                    ve.d0 d0Var = zVar.f22873i;
                    this.f850b = 1;
                    obj = d0Var.h(this);
                    if (obj == aVar15) {
                        return aVar15;
                    }
                } else {
                    if (i25 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                int iIntValue = ((Number) obj).intValue();
                Iterable<xe.g> iterable = (Iterable) zVar.f22878o.f36175a.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    for (xe.g config : iterable) {
                        kotlin.jvm.internal.m.f(config, "config");
                        if (xe.h.a(config) && (i4 = i4 + 1) < 0) {
                            th.M();
                            throw null;
                        }
                    }
                }
                if (i4 >= iIntValue) {
                    xg.h1 h1Var10 = zVar.f22881r;
                    Boolean bool4 = Boolean.TRUE;
                    h1Var10.getClass();
                    h1Var10.k(null, bool4);
                } else {
                    xg.h1 h1Var11 = zVar.f22879p;
                    Boolean bool5 = Boolean.TRUE;
                    h1Var11.getClass();
                    h1Var11.k(null, bool5);
                }
                return vf.r.f34459a;
            case 14:
                bg.a aVar16 = bg.a.f2840a;
                int i26 = this.f850b;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                ug.i0 i0Var = (ug.i0) this.f851c;
                this.f850b = 1;
                Object objM = i0Var.m(this);
                return objM == aVar16 ? aVar16 : objM;
            case 15:
                bg.a aVar17 = bg.a.f2840a;
                int i27 = this.f850b;
                if (i27 == 0) {
                    n5.y(obj);
                    this.f850b = 1;
                    if (ug.e0.n(250L, this) == aVar17) {
                        return aVar17;
                    }
                } else {
                    if (i27 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                e.h hVar = (e.h) this.f851c;
                vf.r rVar = vf.r.f34459a;
                hVar.a(rVar);
                return rVar;
            case 16:
                bg.a aVar18 = bg.a.f2840a;
                int i28 = this.f850b;
                if (i28 == 0) {
                    n5.y(obj);
                    n1.a0 a0Var = (n1.a0) this.f851c;
                    kg.e eVar = a0Var.J;
                    this.f850b = 1;
                    if (eVar.invoke(a0Var, this) == aVar18) {
                        return aVar18;
                    }
                } else {
                    if (i28 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 17:
                bg.a aVar19 = bg.a.f2840a;
                int i29 = this.f850b;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                Intent intent = (Intent) this.f851c;
                com.google.android.gms.common.api.internal.j0 j0Var = r8.h.f31510a;
                Status status = Status.C;
                if (intent == null) {
                    cVar = new q8.c(null, status);
                } else {
                    Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
                    GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
                    if (googleSignInAccount == null) {
                        if (status2 != null) {
                            status = status2;
                        }
                        cVar = new q8.c(null, status);
                    } else {
                        cVar = new q8.c(googleSignInAccount, Status.f5936e);
                    }
                }
                Status status3 = cVar.f30374a;
                GoogleSignInAccount googleSignInAccount2 = cVar.f30375b;
                Task taskForException = (!status3.e() || googleSignInAccount2 == null) ? Tasks.forException(w8.z.m(status3)) : Tasks.forResult(googleSignInAccount2);
                kotlin.jvm.internal.m.e(taskForException, "getSignedInAccountFromIntent(...)");
                this.f850b = 1;
                Object objD = s5.r.d(taskForException, this);
                return objD == aVar19 ? aVar19 : objD;
            case 18:
                bg.a aVar20 = bg.a.f2840a;
                int i30 = this.f850b;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                qf.p2 p2Var = (qf.p2) this.f851c;
                this.f850b = 1;
                ug.m mVar = new ug.m(1, hj.l(this));
                mVar.s();
                p2Var.f30925y.startConnection(new qf.x1(p2Var, mVar));
                Object objR = mVar.r();
                return objR == aVar20 ? aVar20 : objR;
            case 19:
                bg.a aVar21 = bg.a.f2840a;
                int i31 = this.f850b;
                if (i31 == 0) {
                    n5.y(obj);
                    xg.g data = ((rb.b) this.f851c).f31553c.getData();
                    this.f850b = 1;
                    obj = xg.k.q(data, this);
                    if (obj == aVar21) {
                        return aVar21;
                    }
                } else {
                    if (i31 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                a4.c cVar4 = (a4.c) obj;
                return cVar4 != null ? cVar4.a() : wf.u.f35061a;
            case 20:
                vf.r rVar2 = vf.r.f34459a;
                bg.a aVar22 = bg.a.f2840a;
                int i32 = this.f850b;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar2;
                }
                n5.y(obj);
                t1.s sVar = ((t1.u2) this.f851c).f32718a;
                this.f850b = 1;
                Object objG = sVar.I.g(this);
                if (objG != aVar22) {
                    objG = rVar2;
                }
                return objG == aVar22 ? aVar22 : rVar2;
            case 21:
                bg.a aVar23 = bg.a.f2840a;
                int i33 = this.f850b;
                if (i33 == 0) {
                    n5.y(obj);
                    a0.f fVar = ((u.c0) this.f851c).Q;
                    this.f850b = 1;
                    if (fVar.a(null, this) == aVar23) {
                        return aVar23;
                    }
                } else {
                    if (i33 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 22:
                bg.a aVar24 = bg.a.f2840a;
                int i34 = this.f850b;
                if (i34 == 0) {
                    n5.y(obj);
                    u.k kVar4 = u.k.f33101d;
                    this.f850b = 1;
                    if (l0.p.G(getContext()).X(new l0.q0(kVar4, zI ? 1 : 0), this) == aVar24) {
                        return aVar24;
                    }
                } else {
                    if (i34 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                u.f1 f1Var = ((u.v0) this.f851c).P;
                if (f1Var != null) {
                    ((u.h1) f1Var).d();
                }
                return vf.r.f34459a;
            case 23:
                bg.a aVar25 = bg.a.f2840a;
                int i35 = this.f850b;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                x4.c cVar5 = ((v4.a) this.f851c).f34003a;
                this.f850b = 1;
                Object objC = cVar5.c(this);
                return objC == aVar25 ? aVar25 : objC;
            default:
                vf.r rVar3 = vf.r.f34459a;
                bg.a aVar26 = bg.a.f2840a;
                int i36 = this.f850b;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar3;
                }
                n5.y(obj);
                xg.g gVar2 = (xg.g) this.f851c;
                this.f850b = 1;
                Object objCollect = gVar2.collect(yg.r.f36645a, this);
                if (objCollect != aVar26) {
                    objCollect = rVar3;
                }
                return objCollect == aVar26 ? aVar26 : rVar3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t3(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f849a = i4;
        this.f851c = obj;
    }
}
