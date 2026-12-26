package bf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p3 f2523b;

    public /* synthetic */ k2(p3 p3Var, int i4) {
        this.f2522a = i4;
        this.f2523b = p3Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024  */
    /* JADX WARN: Code duplicated, block: B:32:0x004e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0076  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    @Override // kg.a
    public final Object invoke() {
        String str;
        Object objI;
        String str2;
        Object objI2;
        String str3;
        Object objI3;
        String str4;
        Object objI4;
        switch (this.f2522a) {
            case 0:
                p3 p3Var = this.f2523b;
                p3Var.b(new h3(p3Var, null, 1));
                break;
            case 1:
                p3 p3Var2 = this.f2523b;
                p3Var2.b(new h3(p3Var2, null, 0));
                break;
            case 2:
                this.f2523b.f2654g.j(null);
                break;
            case 3:
                this.f2523b.f2655h.j(null);
                break;
            case 4:
                this.f2523b.f2654g.j(null);
                break;
            case 5:
                this.f2523b.f2655h.j(null);
                break;
            case 6:
                xg.h1 h1Var = this.f2523b.f2659m;
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_99254e92d7);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "Live console";
                    }
                } else {
                    str = "Live console";
                }
                h1Var.getClass();
                h1Var.k(null, str);
                break;
            case 7:
                xg.h1 h1Var2 = this.f2523b.f2659m;
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.t_f87eae5490);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    str2 = (String) objI2;
                    if (str2 == null) {
                        str2 = "Disconnected · reopen to reconnect";
                    }
                } else {
                    str2 = "Disconnected · reopen to reconnect";
                }
                h1Var2.getClass();
                h1Var2.k(null, str2);
                break;
            case 8:
                xg.h1 h1Var3 = this.f2523b.f2659m;
                Context context3 = qf.c.f30553c;
                if (context3 != null) {
                    try {
                        objI3 = context3.getString(R.string.t_26d9786a0c);
                    } catch (Throwable th4) {
                        objI3 = n5.i(th4);
                    }
                    if (objI3 instanceof vf.h) {
                        objI3 = null;
                    }
                    str3 = (String) objI3;
                    if (str3 == null) {
                        str3 = "Disconnected · history may have gaps";
                    }
                } else {
                    str3 = "Disconnected · history may have gaps";
                }
                h1Var3.getClass();
                h1Var3.k(null, str3);
                break;
            default:
                xg.h1 h1Var4 = this.f2523b.f2659m;
                Context context4 = qf.c.f30553c;
                if (context4 != null) {
                    try {
                        objI4 = context4.getString(R.string.t_f87eae5490);
                    } catch (Throwable th5) {
                        objI4 = n5.i(th5);
                    }
                    if (objI4 instanceof vf.h) {
                        objI4 = null;
                    }
                    str4 = (String) objI4;
                    if (str4 == null) {
                        str4 = "Disconnected · reopen to reconnect";
                    }
                } else {
                    str4 = "Disconnected · reopen to reconnect";
                }
                h1Var4.getClass();
                h1Var4.k(null, str4);
                break;
        }
        return vf.r.f34459a;
    }
}
