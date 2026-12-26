package lf;

import android.content.Context;
import android.net.Uri;
import cf.mi;
import cf.ni;
import com.fatfrog.mchost.R;
import java.io.File;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f27545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f27546c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t2(Context context, Uri uri, ag.c cVar, int i4) {
        super(2, cVar);
        this.f27544a = i4;
        this.f27545b = context;
        this.f27546c = uri;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f27544a) {
            case 0:
                return new t2(this.f27545b, this.f27546c, cVar, 0);
            case 1:
                return new t2(this.f27545b, this.f27546c, cVar, 1);
            default:
                return new t2(this.f27545b, this.f27546c, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f27544a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((t2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        mi miVarB;
        String str;
        Object objI;
        switch (this.f27544a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                cf.n5.y(obj);
                cf.p4 p4Var = new cf.p4();
                Context context = this.f27545b;
                Uri uri = this.f27546c;
                kotlin.jvm.internal.m.f(context, "context");
                kotlin.jvm.internal.m.f(uri, "uri");
                File file = new File(context.getCacheDir(), "mchost-server-archive-" + System.nanoTime() + ".zip");
                try {
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            cf.p4.l(file, inputStreamOpenInputStream);
                            inputStreamOpenInputStream.close();
                            miVarB = p4Var.b(file);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                v6.a.e(inputStreamOpenInputStream, th2);
                                throw th3;
                            }
                        }
                    } else {
                        miVarB = new mi(false, null, null, "Cannot open selected server files.");
                    }
                    file.delete();
                    return miVarB;
                } catch (Throwable th4) {
                    file.delete();
                    throw th4;
                }
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                cf.n5.y(obj);
                new cf.p4();
                String strX = u2.X(this.f27545b, this.f27546c);
                String str2 = "jar";
                if (strX != null) {
                    String lowerCase = sg.k.M0('.', strX, "").toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                    if (!wf.l.W(new String[]{"jar", "zip", "mrpack"}).contains(lowerCase)) {
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        str2 = lowerCase;
                    }
                }
                File file2 = new File(this.f27545b.getCacheDir(), "mchost-selected-server-" + System.currentTimeMillis() + '.' + str2);
                try {
                    InputStream inputStreamOpenInputStream2 = this.f27545b.getContentResolver().openInputStream(this.f27546c);
                    if (inputStreamOpenInputStream2 != null) {
                        try {
                            cf.p4.l(file2, inputStreamOpenInputStream2);
                            inputStreamOpenInputStream2.close();
                            ni niVarD = cf.p4.d(file2);
                            file2.delete();
                            return niVarD;
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                v6.a.e(inputStreamOpenInputStream2, th5);
                                throw th6;
                            }
                        }
                    }
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.t_4da7f5c8dc);
                        } catch (Throwable th7) {
                            objI = cf.n5.i(th7);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        String str3 = (String) objI;
                        str = str3 == null ? "McHost could not open the selected JAR." : str3;
                        break;
                    }
                    ni niVar = new ni(false, null, null, str, false, 104);
                    file2.delete();
                    return niVar;
                } catch (Throwable th8) {
                    file2.delete();
                    throw th8;
                }
                file2.delete();
                throw th8;
            default:
                bg.a aVar3 = bg.a.f2840a;
                cf.n5.y(obj);
                return new cf.p4().S(this.f27545b, this.f27546c);
        }
    }
}
