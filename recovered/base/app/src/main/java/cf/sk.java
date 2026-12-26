package cf;

import android.content.Context;
import android.util.Log;
import cf.sk;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class sk extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f4873d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sk(String str, Context context, ag.c cVar, int i4) {
        super(2, cVar);
        this.f4870a = i4;
        this.f4872c = str;
        this.f4873d = context;
    }

    public static final String j(final int i4, final Context context, final String str, final String str2, final String str3) throws IOException {
        String[] list = context.getAssets().list(str3);
        if (list == null) {
            list = new String[0];
        }
        List listU = wf.l.U(list);
        if (!listU.isEmpty()) {
            if (i4 > 3) {
                return "";
            }
            sg.i iVar = lf.v2.f27641a;
            return wf.m.s0(wf.m.H0(listU, jg.h(new kf.e0(16), new kf.e0(17))), "", null, null, new kg.c() { // from class: lf.x2
                @Override // kg.c
                public final Object invoke(Object obj) {
                    return sk.j(i4 + 1, context, str, str2, str3 + '/' + ((String) obj));
                }
            }, 30);
        }
        StringBuilder sb2 = new StringBuilder("── ");
        String strB0 = sg.k.B0(str3, str + '/');
        if (!sg.k.s0(strB0)) {
            str2 = strB0;
        }
        sb2.append(str2);
        sb2.append(" ──\n");
        InputStream inputStreamOpen = context.getAssets().open(str3);
        kotlin.jvm.internal.m.e(inputStreamOpen, "open(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, sg.a.f32172a), 8192);
        try {
            String strN = androidx.room.p0.n(bufferedReader);
            bufferedReader.close();
            sb2.append(sg.k.V0(strN).toString());
            sb2.append("\n\n");
            return sb2.toString();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(bufferedReader, th2);
                throw th3;
            }
        }
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4870a) {
            case 0:
                sk skVar = new sk(this.f4872c, this.f4873d, cVar, 0);
                skVar.f4871b = obj;
                return skVar;
            default:
                sk skVar2 = new sk(this.f4872c, this.f4873d, cVar, 1);
                skVar2.f4871b = obj;
                return skVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f4870a) {
            case 0:
                sk skVar = (sk) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                skVar.invokeSuspend(rVar);
                return rVar;
            default:
                return ((sk) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        w wVar;
        Object objI2;
        int i4 = this.f4870a;
        Context context = this.f4873d;
        String str = this.f4872c;
        switch (i4) {
            case 0:
                vf.r rVar = vf.r.f34459a;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                try {
                    d dVar = w.f5128b;
                    int iE = yc.e(str, null);
                    dVar.getClass();
                    if (iE <= 8) {
                        wVar = w.JRE8;
                    } else if (iE <= 17) {
                        wVar = w.JRE17;
                    } else {
                        wVar = iE <= 21 ? w.JRE21 : w.JRE25;
                    }
                    if (!l5.g(context, wVar)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (bi.f3317a.d(context, wVar)) {
                            Log.i("McHostPrefetch", "Java " + wVar.f5133a + " downloaded ahead in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                        }
                        objI = rVar;
                        Throwable thB = vf.i.b(objI);
                        if (thB != null) {
                            Log.w("McHostPrefetch", "Java not downloaded ahead: " + thB);
                        }
                        break;
                    }
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                return rVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                try {
                    String strConcat = "licenses/".concat(str);
                    objI2 = sg.k.T0(200000, j(0, context, strConcat, str, strConcat));
                    break;
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                return objI2 instanceof vf.h ? "" : objI2;
        }
    }
}
