package bf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f2480a = wf.l.W(new g2[]{g2.f2449a, g2.f2450b, g2.f2451c});

    public static boolean a(e server, g2 permission) {
        kotlin.jvm.internal.m.f(server, "server");
        kotlin.jvm.internal.m.f(permission, "permission");
        if (server.j.contains(permission)) {
            return !f2480a.contains(permission) || server.f2413k;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00ef, code lost:
    
        r4 = qf.c.f30553c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00f1, code lost:
    
        if (r4 == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00f6, code lost:
    
        r4 = r4.getString(com.fatfrog.mchost.R.string.hr_cmd_starting);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00fb, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x00fc, code lost:
    
        r4 = cf.n5.i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0094, code lost:
    
        if (r5.equals("DELIVERED") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009d, code lost:
    
        if (r5.equals("QUEUED") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00a4, code lost:
    
        r4 = r4.ordinal();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        if (r5.equals("EXECUTING") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a8, code lost:
    
        if (r4 == 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00aa, code lost:
    
        if (r4 == 1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ac, code lost:
    
        if (r4 == 2) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00b2, code lost:
    
        return bf.a.m(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00b3, code lost:
    
        r4 = qf.c.f30553c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00b5, code lost:
    
        if (r4 == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00ba, code lost:
    
        r4 = r4.getString(com.fatfrog.mchost.R.string.hr_cmd_restarting);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00bf, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00c0, code lost:
    
        r4 = cf.n5.i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00d1, code lost:
    
        r4 = qf.c.f30553c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00d3, code lost:
    
        if (r4 == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00d8, code lost:
    
        r4 = r4.getString(com.fatfrog.mchost.R.string.hr_cmd_stopping);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00dd, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00de, code lost:
    
        r4 = cf.n5.i(r4);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(bf.g2 r4, java.lang.String r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.i.b(bf.g2, java.lang.String, java.lang.String):java.lang.String");
    }

    public static boolean c(e server) {
        kotlin.jvm.internal.m.f(server, "server");
        Set set = f2480a;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (server.j.contains((g2) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String d(String state) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        kotlin.jvm.internal.m.f(state, "state");
        switch (state.hashCode()) {
            case -2026200673:
                if (state.equals("RUNNING")) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.hr_state_running);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        String str = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str != null) {
                            return str;
                        }
                        break;
                    }
                    return "Running";
                }
                break;
            case -1796691852:
                if (state.equals("STOPPING")) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI3 = context2.getString(R.string.hr_state_stopping);
                        } catch (Throwable th3) {
                            objI3 = n5.i(th3);
                        }
                        String str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str2 != null) {
                            return str2;
                        }
                        break;
                    }
                    return "Stopping";
                }
                break;
            case 433141802:
                if (state.equals("UNKNOWN")) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI4 = context3.getString(R.string.hr_state_unknown);
                        } catch (Throwable th4) {
                            objI4 = n5.i(th4);
                        }
                        String str3 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str3 != null) {
                            return str3;
                        }
                        break;
                    }
                    return "Unknown · the owner's phone is not responding";
                }
                break;
            case 2066319421:
                if (state.equals("FAILED")) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI5 = context4.getString(R.string.hr_state_failed);
                        } catch (Throwable th5) {
                            objI5 = n5.i(th5);
                        }
                        String str4 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str4 != null) {
                            return str4;
                        }
                        break;
                    }
                    return "Stopped with an error";
                }
                break;
            case 2099433536:
                if (state.equals("STARTING")) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI6 = context5.getString(R.string.hr_state_starting);
                        } catch (Throwable th6) {
                            objI6 = n5.i(th6);
                        }
                        String str5 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str5 != null) {
                            return str5;
                        }
                        break;
                    }
                    return "Starting";
                }
                break;
        }
        Context context6 = qf.c.f30553c;
        if (context6 != null) {
            try {
                objI = context6.getString(R.string.hr_state_off);
            } catch (Throwable th7) {
                objI = n5.i(th7);
            }
            String str6 = (String) (objI instanceof vf.h ? null : objI);
            if (str6 != null) {
                return str6;
            }
        }
        return "Off";
    }
}
