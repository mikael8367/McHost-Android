package lf;

import android.content.Context;
import cf.nj;
import com.fatfrog.mchost.R;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v7 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f27675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27676b;

    public v7(File file, l0.t0 t0Var) {
        this.f27675a = file;
        this.f27676b = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        Object objI2;
        x0.l lVar = x0.l.f35300a;
        x.b1 TextButton = (x.b1) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Number) obj3).intValue();
        kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            if (kotlin.jvm.internal.m.a((String) this.f27676b.getValue(), this.f27675a.getName())) {
                oVar.W(207557576);
                of.f0.d(androidx.compose.foundation.layout.c.l(lVar, 18), 0L, 2, 0L, 0, oVar, 390, 26);
                oVar = oVar;
                oVar.s(false);
            } else {
                oVar.W(207560706);
                of.f0.g(nj.m(), null, androidx.compose.foundation.layout.c.l(lVar, 18), 0L, oVar, 432, 8);
                oVar.s(false);
            }
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 8));
            if (kotlin.jvm.internal.m.a((String) this.f27676b.getValue(), this.f27675a.getName())) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI2 = context.getString(R.string.t_820d6004b0);
                    } catch (Throwable th2) {
                        objI2 = cf.n5.i(th2);
                    }
                    str = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str == null) {
                        str = "Checking…";
                    }
                } else {
                    str = "Checking…";
                }
            } else {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.t_64b1ee3aa8);
                    } catch (Throwable th3) {
                        objI = cf.n5.i(th3);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Check integrity";
                    }
                } else {
                    str = "Check integrity";
                }
            }
            j0.a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }
}
