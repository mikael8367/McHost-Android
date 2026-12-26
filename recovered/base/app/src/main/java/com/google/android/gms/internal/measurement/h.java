package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v8.d f17261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v8.d f17262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v8.d f17263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v8.d[] f17264d;

    static {
        v8.d dVar = new v8.d("commit_to_configuration_v2_api", -1, 1L, true);
        f17261a = dVar;
        v8.d dVar2 = new v8.d("get_serving_version_api", -1, 1L, true);
        v8.d dVar3 = new v8.d("get_experiment_tokens_api", -1, 1L, true);
        v8.d dVar4 = new v8.d("register_flag_update_listener_api", -1, 2L, true);
        f17262b = dVar4;
        v8.d dVar5 = new v8.d("sync_after_api", -1, 1L, true);
        v8.d dVar6 = new v8.d("sync_after_for_application_api", -1, 1L, true);
        v8.d dVar7 = new v8.d("set_app_wide_properties_api", -1, 1L, true);
        v8.d dVar8 = new v8.d("set_runtime_properties_api", -1, 1L, true);
        v8.d dVar9 = new v8.d("get_storage_info_api", -1, 1L, true);
        f17263c = dVar9;
        f17264d = new v8.d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9};
    }

    public static x5 b(Object obj) {
        if (obj == null) {
            return x5.f17788q;
        }
        if (obj instanceof String) {
            return new a6((String) obj);
        }
        if (obj instanceof Double) {
            return new k3((Double) obj);
        }
        if (obj instanceof Long) {
            return new k3(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new k3(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new z1((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            j1 j1Var = new j1();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                j1Var.k(j1Var.h(), b(it.next()));
            }
            return j1Var;
        }
        u5 u5Var = new u5();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            x5 x5VarB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                u5Var.a((String) string, x5VarB);
            }
        }
        return u5Var;
    }

    public static String c(String str) {
        if (str.length() > 23) {
            int i4 = -1;
            for (int length = str.length() - 1; length >= 0; length--) {
                char cCharAt = str.charAt(length);
                if (cCharAt == '.' || cCharAt == '$') {
                    i4 = length;
                    break;
                }
            }
            str = str.substring(i4 + 1);
        }
        String strConcat = "".concat(String.valueOf(str));
        return strConcat.substring(0, Math.min(strConcat.length(), 23));
    }

    public static String d(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length);
        for (byte b10 : bArr) {
            if (b10 == 34) {
                sb2.append("\\\"");
            } else if (b10 == 39) {
                sb2.append("\\'");
            } else if (b10 != 92) {
                switch (b10) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (b10 < 32 || b10 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b10 >>> 6) & 3) + 48));
                            sb2.append((char) (((b10 >>> 3) & 7) + 48));
                            sb2.append((char) ((b10 & 7) + 48));
                        } else {
                            sb2.append((char) b10);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static void e(boolean z2, String str, Object... objArr) {
        if (!z2) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static int f(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue >= Level.SEVERE.intValue()) {
            return 6;
        }
        if (iIntValue >= Level.WARNING.intValue()) {
            return 5;
        }
        if (iIntValue >= Level.INFO.intValue()) {
            return 4;
        }
        return iIntValue >= Level.FINE.intValue() ? 3 : 2;
    }

    public static x5 g(ja jaVar) {
        if (jaVar == null) {
            return x5.f17787p;
        }
        int iB = jaVar.B() - 1;
        if (iB == 1) {
            return jaVar.v() ? new a6(jaVar.w()) : x5.f17794w;
        }
        if (iB == 2) {
            return jaVar.z() ? new k3(Double.valueOf(jaVar.A())) : new k3(null);
        }
        if (iB == 3) {
            return jaVar.x() ? new z1(Boolean.valueOf(jaVar.y())) : new z1(null);
        }
        if (iB != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listT = jaVar.t();
        ArrayList arrayList = new ArrayList();
        Iterator it = listT.iterator();
        while (it.hasNext()) {
            arrayList.add(g((ja) it.next()));
        }
        return new y5(jaVar.u(), arrayList);
    }

    public abstract int a();

    public abstract eh h(int i4);

    public abstract Object i(int i4);

    public abstract Object j(eh ehVar);
}
