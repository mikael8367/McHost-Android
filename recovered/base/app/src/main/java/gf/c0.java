package gf;

import android.content.Context;
import android.net.Uri;
import cf.kj;
import cf.n5;
import cf.nf;
import cf.vk;
import cf.z3;
import com.fatfrog.mchost.R;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22331a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f22334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f22335e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(z zVar, String str, Uri uri, ag.c cVar) {
        super(2, cVar);
        this.f22334d = zVar;
        this.f22333c = str;
        this.f22335e = uri;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22331a) {
            case 0:
                return new c0(this.f22334d, this.f22333c, this.f22335e, cVar);
            default:
                return new c0(this.f22333c, this.f22334d, this.f22335e, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22331a) {
            case 0:
                break;
        }
        return ((c0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:188:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:74:0x0133  */
    /* JADX WARN: Code duplicated, block: B:90:0x0156  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws IOException {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        String str;
        Object objI5;
        String str2;
        Object objI6;
        switch (this.f22331a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22332b;
                try {
                    if (i4 == 0) {
                        n5.y(obj);
                        kj kjVar = this.f22334d.f22865a;
                        String str3 = this.f22333c;
                        this.f22332b = 1;
                        obj = kjVar.f4173a.m(str3, this);
                        if (obj == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    xe.g gVar = (xe.g) obj;
                    if (gVar == null) {
                        String str4 = "Server no longer exists.";
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.t_30d2598981);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            String str5 = (String) objI2;
                            if (str5 != null) {
                                str4 = str5;
                            }
                            break;
                        }
                        throw new IllegalStateException(str4.toString());
                    }
                    String str6 = gVar.H;
                    if (str6 == null) {
                        String str7 = "No inspection report available.";
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI3 = context2.getString(R.string.t_5ff354c8f9);
                            } catch (Throwable th3) {
                                objI3 = n5.i(th3);
                            }
                            if (objI3 instanceof vf.h) {
                                objI3 = null;
                            }
                            String str8 = (String) objI3;
                            if (str8 != null) {
                                str7 = str8;
                            }
                            break;
                        }
                        throw new IllegalStateException(str7.toString());
                    }
                    JSONObject jSONObject = new JSONObject(str6);
                    JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("phase", gVar.F).put("source", gVar.E).put("analysis", jSONObject.optJSONObject(ServiceProvider.DIAGNOSTICS_EVENT_SENDER)).put("compatibility", jSONObject.optString("compatibility", "NEEDS_INSPECTION"));
                    OutputStream outputStreamOpenOutputStream = this.f22334d.f22874k.getContentResolver().openOutputStream(this.f22335e, "wt");
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            String string = jSONObjectPut.toString(2);
                            kotlin.jvm.internal.m.e(string, "toString(...)");
                            byte[] bytes = string.getBytes(sg.a.f32172a);
                            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                            outputStreamOpenOutputStream.write(bytes);
                            outputStreamOpenOutputStream.close();
                            return vf.r.f34459a;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                v6.a.e(outputStreamOpenOutputStream, th4);
                                throw th5;
                            }
                        }
                    }
                    String str9 = "Cannot write diagnostic report.";
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI4 = context3.getString(R.string.t_0bc185432e);
                        } catch (Throwable th6) {
                            objI4 = n5.i(th6);
                        }
                        if (objI4 instanceof vf.h) {
                            objI4 = null;
                        }
                        String str10 = (String) objI4;
                        if (str10 != null) {
                            str9 = str10;
                        }
                        break;
                    }
                    throw new IllegalStateException(str9.toString());
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    xg.h1 h1Var = this.f22334d.G;
                    String message = e11.getMessage();
                    if (message == null) {
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI = context4.getString(R.string.t_e784e62c05);
                            } catch (Throwable th7) {
                                objI = n5.i(th7);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            message = (String) objI;
                            if (message == null) {
                                message = "Cannot export diagnostics.";
                            }
                        } else {
                            message = "Cannot export diagnostics.";
                        }
                    }
                    h1Var.getClass();
                    h1Var.k(null, message);
                }
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22332b;
                if (i10 == 0) {
                    n5.y(obj);
                    String str11 = this.f22333c;
                    if (!x8.b.g("[A-Za-z0-9-]{1,64}", "compile(...)", str11, "input", str11)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    kj kjVar2 = this.f22334d.f22865a;
                    String str12 = this.f22333c;
                    this.f22332b = 1;
                    obj = kjVar2.f4173a.m(str12, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                xe.g gVar2 = (xe.g) obj;
                if (gVar2 == null) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.t_30d2598981);
                        } catch (Throwable th8) {
                            objI5 = n5.i(th8);
                        }
                        str = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str == null) {
                            str = "Server no longer exists.";
                        }
                        break;
                    } else {
                        str = "Server no longer exists.";
                    }
                    throw new nf(str);
                }
                if (gVar2.f35958e != xe.k.f35995a || gVar2.E != null || !kotlin.jvm.internal.m.a(gVar2.f35978z, "READY")) {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.t_3486be8efa);
                        } catch (Throwable th9) {
                            objI6 = n5.i(th9);
                        }
                        str2 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str2 == null) {
                            str2 = "Import requires a ready managed Paper server.";
                        }
                        break;
                    } else {
                        str2 = "Import requires a ready managed Paper server.";
                    }
                    throw new nf(str2);
                }
                String str13 = this.f22333c;
                String str14 = gVar2.f35973u;
                if (str14 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                Integer num = gVar2.A;
                if (num == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                int iIntValue = num.intValue();
                Integer num2 = gVar2.C;
                if (num2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                int iIntValue2 = num2.intValue();
                String str15 = gVar2.B;
                if (str15 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                vk vkVar = new vk(iIntValue, iIntValue2, str13, str14, str15);
                File externalFilesDir = this.f22334d.f22874k.getExternalFilesDir(null);
                if (externalFilesDir == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                File file = new File(externalFilesDir, "backups");
                if (Files.isSymbolicLink(file.toPath())) {
                    throw new IllegalStateException("Check failed.");
                }
                File file2 = new File(file, this.f22333c + "_import_" + UUID.randomUUID());
                ag.h context7 = getContext();
                InputStream inputStreamOpenInputStream = this.f22334d.f22874k.getContentResolver().openInputStream(this.f22335e);
                if (inputStreamOpenInputStream == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                try {
                    File cacheDir = this.f22334d.f22874k.getCacheDir();
                    kotlin.jvm.internal.m.e(cacheDir, "getCacheDir(...)");
                    cf.d.x(inputStreamOpenInputStream, cacheDir, file2, vkVar, new z3(17, context7));
                    inputStreamOpenInputStream.close();
                    return vf.r.f34459a;
                } catch (Throwable th10) {
                    try {
                        throw th10;
                    } catch (Throwable th11) {
                        v6.a.e(inputStreamOpenInputStream, th10);
                        throw th11;
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(String str, z zVar, Uri uri, ag.c cVar) {
        super(2, cVar);
        this.f22333c = str;
        this.f22334d = zVar;
        this.f22335e = uri;
    }
}
