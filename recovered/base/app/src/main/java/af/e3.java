package af;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f527b;

    public /* synthetic */ e3(int i4, boolean z2) {
        this.f526a = 3;
        this.f527b = z2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0159  */
    /* JADX WARN: Code duplicated, block: B:119:0x0177  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:39:0x0061  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Object objI;
        Object objI2;
        String str2;
        Object objI3;
        Object objI4;
        String str3;
        Object objI5;
        Object objI6;
        String str4;
        Object objI7;
        Object objI8;
        switch (this.f526a) {
            case 0:
                boolean z2 = this.f527b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    if (z2) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.t_e1746f2c11);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            str = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str == null) {
                                str = "Edit place";
                            }
                        } else {
                            str = "Edit place";
                        }
                    } else {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.t_ea0aa6245c);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                str = "Mark a place";
                            }
                        } else {
                            str = "Mark a place";
                        }
                    }
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                }
                break;
            case 1:
                boolean z8 = this.f527b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    if (z8) {
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI4 = context3.getString(R.string.t_24e9d02a76);
                            } catch (Throwable th4) {
                                objI4 = n5.i(th4);
                            }
                            str2 = (String) (objI4 instanceof vf.h ? null : objI4);
                            if (str2 == null) {
                                str2 = "Share access";
                            }
                        } else {
                            str2 = "Share access";
                        }
                    } else {
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI3 = context4.getString(R.string.t_376cd254ee);
                            } catch (Throwable th5) {
                                objI3 = n5.i(th5);
                            }
                            str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str2 == null) {
                                str2 = "Edit permissions";
                            }
                        } else {
                            str2 = "Edit permissions";
                        }
                    }
                    a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                break;
            case 2:
                boolean z10 = this.f527b;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    if (z10) {
                        Context context5 = qf.c.f30553c;
                        if (context5 != null) {
                            try {
                                objI6 = context5.getString(R.string.c109t_ending_today);
                            } catch (Throwable th6) {
                                objI6 = n5.i(th6);
                            }
                            str3 = (String) (objI6 instanceof vf.h ? null : objI6);
                            if (str3 == null) {
                                str3 = "Your free Premium ends today";
                            }
                        } else {
                            str3 = "Your free Premium ends today";
                        }
                    } else {
                        Context context6 = qf.c.f30553c;
                        if (context6 != null) {
                            try {
                                objI5 = context6.getString(R.string.c109t_ending_tomorrow);
                            } catch (Throwable th7) {
                                objI5 = n5.i(th7);
                            }
                            str3 = (String) (objI5 instanceof vf.h ? null : objI5);
                            if (str3 == null) {
                                str3 = "Your free Premium ends tomorrow";
                            }
                        } else {
                            str3 = "Your free Premium ends tomorrow";
                        }
                    }
                    a7.b(str3, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                }
                break;
            case 3:
                boolean z11 = this.f527b;
                ((Integer) obj2).getClass();
                hf.a.a(l0.p.X(1), (l0.o) obj, z11);
                break;
            default:
                boolean z12 = this.f527b;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    if (z12) {
                        Context context7 = qf.c.f30553c;
                        if (context7 != null) {
                            try {
                                objI8 = context7.getString(R.string.t_5ba0bbdc53);
                            } catch (Throwable th8) {
                                objI8 = n5.i(th8);
                            }
                            str4 = (String) (objI8 instanceof vf.h ? null : objI8);
                            if (str4 == null) {
                                str4 = "Stop the server first. A recovery checkpoint will protect your local worlds and plugin data.";
                            }
                        } else {
                            str4 = "Stop the server first. A recovery checkpoint will protect your local worlds and plugin data.";
                        }
                    } else {
                        Context context8 = qf.c.f30553c;
                        if (context8 != null) {
                            try {
                                objI7 = context8.getString(R.string.t_8db02c7cff);
                            } catch (Throwable th9) {
                                objI7 = n5.i(th9);
                            }
                            str4 = (String) (objI7 instanceof vf.h ? null : objI7);
                            if (str4 == null) {
                                str4 = "A recovery checkpoint will be saved first. The update applies on the next start.";
                            }
                        } else {
                            str4 = "A recovery checkpoint will be saved first. The update applies on the next start.";
                        }
                    }
                    a7.b(str4, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 0, 0, 131070);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ e3(boolean z2, int i4, byte b10) {
        this.f526a = i4;
        this.f527b = z2;
    }
}
