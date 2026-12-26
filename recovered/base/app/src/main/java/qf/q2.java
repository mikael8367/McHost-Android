package qf;

import android.content.Context;
import com.fatfrog.mchost.R;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f30958a = new sg.i("\\.\\.\\d+$");

    public static boolean a(String str, String accountKey) {
        kotlin.jvm.internal.m.f(accountKey, "accountKey");
        if (sg.k.s0(accountKey)) {
            return false;
        }
        return str == null || sg.k.s0(str) || kotlin.jvm.internal.m.a(sg.k.V0(str).toString(), accountKey);
    }

    public static String b(c3 state) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        kotlin.jvm.internal.m.f(state, "state");
        switch (state.ordinal()) {
            case 0:
            case 1:
                return null;
            case 2:
                Context context = c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.b109_grace);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    String str = (String) (objI instanceof vf.h ? null : objI);
                    if (str != null) {
                        return str;
                    }
                    break;
                }
                return "Your last payment did not go through. Premium still works for now. Fix the payment method in Google Play › Subscriptions so it does not stop.";
            case 3:
                Context context2 = c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.b109_on_hold);
                    } catch (Throwable th3) {
                        objI2 = cf.n5.i(th3);
                    }
                    String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str2 != null) {
                        return str2;
                    }
                    break;
                }
                return "Google Play could not take the payment, so Premium is paused. Fix the payment method in Google Play › Subscriptions and Premium comes back.";
            case 4:
                Context context3 = c.f30553c;
                if (context3 != null) {
                    try {
                        objI3 = context3.getString(R.string.b109_suspended);
                    } catch (Throwable th4) {
                        objI3 = cf.n5.i(th4);
                    }
                    String str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                    if (str3 != null) {
                        return str3;
                    }
                    break;
                }
                return "Your Premium subscription is paused or on hold in Google Play. Open Google Play › Subscriptions to see why and to resume it.";
            case 5:
                return d();
            case 6:
                Context context4 = c.f30553c;
                if (context4 != null) {
                    try {
                        objI4 = context4.getString(R.string.b109_not_active);
                    } catch (Throwable th5) {
                        objI4 = cf.n5.i(th5);
                    }
                    String str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                    if (str4 != null) {
                        return str4;
                    }
                    break;
                }
                return "Your Google Play subscription is not active in McHost. If a payment failed, fix it in Google Play › Subscriptions.";
            default:
                throw new bb.m(false);
        }
    }

    public static String c() {
        Object objI;
        Context context = c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.c109k_pending_body);
            } catch (Throwable th2) {
                objI = cf.n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str = (String) objI;
            if (str != null) {
                return str;
            }
        }
        return "Google Play is still confirming it. This can take from a few minutes to a few days. Premium turns on by itself as soon as the payment goes through, so you don't need to buy again.";
    }

    public static String d() {
        Object objI;
        Context context = c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.b109_pending);
            } catch (Throwable th2) {
                objI = cf.n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str = (String) objI;
            if (str != null) {
                return str;
            }
        }
        return "Payment is pending — Premium starts when Google confirms it.";
    }

    public static final i1 e(String str, j1 j1Var, boolean z2, h1 h1Var, String str2) {
        return new i1(h1Var, str2, Boolean.TRUE, str, Boolean.valueOf(j1Var.f30743e), Boolean.valueOf(z2));
    }

    public static String f(int i4) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        if (i4 != -3) {
            if (i4 == -2) {
                Context context = c.f30553c;
                if (context != null) {
                    try {
                        objI2 = context.getString(R.string.b109_err_update_play);
                    } catch (Throwable th2) {
                        objI2 = cf.n5.i(th2);
                    }
                    String str = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str != null) {
                        return str;
                    }
                }
                return "Update the Google Play Store app, then try again.";
            }
            if (i4 != -1) {
                if (i4 == 1) {
                    Context context2 = c.f30553c;
                    if (context2 != null) {
                        try {
                            objI3 = context2.getString(R.string.pay_cancelled);
                        } catch (Throwable th3) {
                            objI3 = cf.n5.i(th3);
                        }
                        String str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str2 != null) {
                            return str2;
                        }
                    }
                    return "Purchase cancelled";
                }
                if (i4 != 2) {
                    if (i4 == 3) {
                        Context context3 = c.f30553c;
                        if (context3 != null) {
                            try {
                                objI4 = context3.getString(R.string.b109_err_play_unavailable);
                            } catch (Throwable th4) {
                                objI4 = cf.n5.i(th4);
                            }
                            String str3 = (String) (objI4 instanceof vf.h ? null : objI4);
                            if (str3 != null) {
                                return str3;
                            }
                        }
                        return "Google Play purchases are not available on this phone right now. Open the Play Store, check that you are signed in, and try again.";
                    }
                    if (i4 == 4) {
                        Context context4 = c.f30553c;
                        if (context4 != null) {
                            try {
                                objI5 = context4.getString(R.string.b109_err_not_offered);
                            } catch (Throwable th5) {
                                objI5 = cf.n5.i(th5);
                            }
                            String str4 = (String) (objI5 instanceof vf.h ? null : objI5);
                            if (str4 != null) {
                                return str4;
                            }
                        }
                        return "Premium is not available in Google Play for your account right now. Try again later.";
                    }
                    if (i4 != 12) {
                        Context context5 = c.f30553c;
                        if (context5 != null) {
                            try {
                                objI6 = context5.getString(R.string.pay_failed);
                            } catch (Throwable th6) {
                                objI6 = cf.n5.i(th6);
                            }
                            String str5 = (String) (objI6 instanceof vf.h ? null : objI6);
                            if (str5 != null) {
                                return str5;
                            }
                        }
                        return "Purchase could not be completed. Try again.";
                    }
                }
            }
        }
        Context context6 = c.f30553c;
        if (context6 != null) {
            try {
                objI = context6.getString(R.string.b109_err_connection);
            } catch (Throwable th7) {
                objI = cf.n5.i(th7);
            }
            String str6 = (String) (objI instanceof vf.h ? null : objI);
            if (str6 != null) {
                return str6;
            }
        }
        return "Google Play cannot be reached right now. Check your internet connection and try again.";
    }

    public static j3 g(int i4) {
        return i4 == 1 ? new f3(f(i4)) : new g3(f(i4));
    }

    public static String h(String purchaseToken) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.m.f(purchaseToken, "purchaseToken");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = purchaseToken.getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
        return wf.l.N(bArrDigest, "", new lf.e4(20), 30);
    }

    public static String i(String str, String hash) {
        kotlin.jvm.internal.m.f(hash, "hash");
        if (str == null) {
            str = "";
        }
        List listH0 = sg.k.H0(str, new String[]{","});
        ArrayList arrayList = new ArrayList(wf.n.T(listH0, 10));
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            arrayList.add(sg.k.V0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            String str2 = (String) obj;
            if (!sg.k.s0(str2) && !str2.equals(hash)) {
                arrayList2.add(obj);
            }
        }
        return wf.m.s0(wf.m.J0(50, wf.m.B0(arrayList2, hash)), ",", null, null, null, 62);
    }
}
