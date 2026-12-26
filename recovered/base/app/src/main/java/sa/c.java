package sa;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.h7;
import com.google.android.gms.internal.measurement.i7;
import com.google.android.gms.internal.measurement.v7;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.text.ParseException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import la.i;
import w8.z;
import x9.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bc.b f32093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f32094b = null;

    public c(bc.b bVar) {
        this.f32093a = bVar;
    }

    public static boolean a(ArrayList arrayList, b bVar) {
        String str = bVar.f32087a;
        String str2 = bVar.f32088b;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            b bVar2 = (b) obj;
            if (bVar2.f32087a.equals(str) && bVar2.f32088b.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList b() {
        va.c cVar = (va.c) ((va.b) this.f32093a.get());
        cVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : cVar.f34265a.f18180a.f("frc", "")) {
            i iVar = wa.a.f34859a;
            z.h(bundle);
            va.a aVar = new va.a();
            String str = (String) w1.e(bundle, "origin", String.class, null);
            z.h(str);
            aVar.f34250a = str;
            String str2 = (String) w1.e(bundle, MediationMetaData.KEY_NAME, String.class, null);
            z.h(str2);
            aVar.f34251b = str2;
            aVar.f34252c = w1.e(bundle, "value", Object.class, null);
            aVar.f34253d = (String) w1.e(bundle, "trigger_event_name", String.class, null);
            aVar.f34254e = ((Long) w1.e(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            aVar.f34255f = (String) w1.e(bundle, "timed_out_event_name", String.class, null);
            aVar.f34256g = (Bundle) w1.e(bundle, "timed_out_event_params", Bundle.class, null);
            aVar.f34257h = (String) w1.e(bundle, "triggered_event_name", String.class, null);
            aVar.f34258i = (Bundle) w1.e(bundle, "triggered_event_params", Bundle.class, null);
            aVar.j = ((Long) w1.e(bundle, "time_to_live", Long.class, 0L)).longValue();
            aVar.f34259k = (String) w1.e(bundle, "expired_event_name", String.class, null);
            aVar.f34260l = (Bundle) w1.e(bundle, "expired_event_params", Bundle.class, null);
            aVar.f34262n = ((Boolean) w1.e(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            aVar.f34261m = ((Long) w1.e(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            aVar.f34263o = ((Long) w1.e(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(aVar);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0298  */
    /* JADX WARN: Code duplicated, block: B:107:0x029c  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:122:0x02df  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:134:0x0308  */
    /* JADX WARN: Code duplicated, block: B:137:0x0311  */
    /* JADX WARN: Code duplicated, block: B:140:0x0321  */
    /* JADX WARN: Code duplicated, block: B:143:0x032a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0271  */
    /* JADX WARN: Code duplicated, block: B:95:0x0274  */
    public final void c(ArrayList arrayList) throws a {
        ObjectOutputStream objectOutputStream;
        ObjectInputStream objectInputStream;
        String str;
        String str2;
        Bundle bundle;
        String str3;
        Object obj;
        String str4;
        String str5;
        Bundle bundle2;
        String str6;
        Bundle bundle3;
        String str7;
        Bundle bundle4;
        bc.b bVar = this.f32093a;
        if (bVar.get() == null) {
            throw new a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                if (arrayList2.isEmpty()) {
                    if (bVar.get() == null) {
                        throw new a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
                    }
                    ArrayList arrayListB = b();
                    int size2 = arrayListB.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj2 = arrayListB.get(i10);
                        i10++;
                        String str8 = ((va.a) obj2).f34251b;
                        v7 v7Var = ((va.c) ((va.b) bVar.get())).f34265a.f18180a;
                        v7Var.c(new i7(v7Var, str8, (String) null, (Bundle) null));
                    }
                    return;
                }
                if (bVar.get() == null) {
                    throw new a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
                }
                ArrayList arrayListB2 = b();
                ArrayList arrayList3 = new ArrayList();
                int size3 = arrayListB2.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj3 = arrayListB2.get(i11);
                    i11++;
                    va.a aVar = (va.a) obj3;
                    String[] strArr = b.f32085g;
                    String str9 = aVar.f34253d;
                    arrayList3.add(new b(aVar.f34251b, String.valueOf(aVar.f34252c), str9 != null ? str9 : "", new Date(aVar.f34261m), aVar.f34254e, aVar.j));
                    bVar = bVar;
                    arrayListB2 = arrayListB2;
                }
                bc.b bVar2 = bVar;
                ArrayList arrayList4 = new ArrayList();
                int size4 = arrayList3.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList3.get(i12);
                    i12++;
                    b bVar3 = (b) obj4;
                    if (!a(arrayList2, bVar3)) {
                        arrayList4.add(bVar3.a());
                    }
                }
                int size5 = arrayList4.size();
                int i13 = 0;
                while (i13 < size5) {
                    Object obj5 = arrayList4.get(i13);
                    i13++;
                    String str10 = ((va.a) obj5).f34251b;
                    v7 v7Var2 = ((va.c) ((va.b) bVar2.get())).f34265a.f18180a;
                    v7Var2.c(new i7(v7Var2, str10, (String) null, (Bundle) null));
                }
                ArrayList arrayList5 = new ArrayList();
                int size6 = arrayList2.size();
                int i14 = 0;
                while (i14 < size6) {
                    Object obj6 = arrayList2.get(i14);
                    i14++;
                    b bVar4 = (b) obj6;
                    if (!a(arrayList3, bVar4)) {
                        arrayList5.add(bVar4);
                    }
                }
                ArrayDeque arrayDeque = new ArrayDeque(b());
                if (this.f32094b == null) {
                    this.f32094b = Integer.valueOf(((va.c) ((va.b) bVar2.get())).f34265a.f18180a.b("frc"));
                }
                int iIntValue = this.f32094b.intValue();
                int size7 = arrayList5.size();
                int i15 = 0;
                while (i15 < size7) {
                    int i16 = i15 + 1;
                    b bVar5 = (b) arrayList5.get(i15);
                    while (arrayDeque.size() >= iIntValue) {
                        String str11 = ((va.a) arrayDeque.pollFirst()).f34251b;
                        v7 v7Var3 = ((va.c) ((va.b) bVar2.get())).f34265a.f18180a;
                        v7Var3.c(new i7(v7Var3, str11, (String) null, (Bundle) null));
                    }
                    va.a aVarA = bVar5.a();
                    va.c cVar = (va.c) ((va.b) bVar2.get());
                    cVar.getClass();
                    i iVar = wa.a.f34859a;
                    String str12 = aVarA.f34250a;
                    if (!str12.isEmpty()) {
                        Object obj7 = aVarA.f34252c;
                        if (obj7 != null) {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                try {
                                    objectOutputStream.writeObject(obj7);
                                    objectOutputStream.flush();
                                    objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                                    try {
                                        Object object = objectInputStream.readObject();
                                        try {
                                            objectOutputStream.close();
                                            objectInputStream.close();
                                        } catch (IOException | ClassNotFoundException unused) {
                                            object = null;
                                        }
                                        if (object != null) {
                                            if (!wa.a.a(str12) && wa.a.c(str12, aVarA.f34251b)) {
                                                String str13 = aVarA.f34259k;
                                                if (str13 == null) {
                                                    str = aVarA.f34257h;
                                                    if (str == null) {
                                                        str2 = aVarA.f34255f;
                                                        if (str2 != null) {
                                                            if (wa.a.b(aVarA.f34256g, str2)) {
                                                                if (wa.a.d(str12, aVarA.f34256g, aVarA.f34255f)) {
                                                                }
                                                            }
                                                        }
                                                        AppMeasurementSdk appMeasurementSdk = cVar.f34265a;
                                                        bundle = new Bundle();
                                                        bundle.putString("origin", aVarA.f34250a);
                                                        str3 = aVarA.f34251b;
                                                        if (str3 != null) {
                                                            bundle.putString(MediationMetaData.KEY_NAME, str3);
                                                        }
                                                        obj = aVarA.f34252c;
                                                        if (obj != null) {
                                                            w1.c(bundle, obj);
                                                        }
                                                        str4 = aVarA.f34253d;
                                                        if (str4 != null) {
                                                            bundle.putString("trigger_event_name", str4);
                                                        }
                                                        bundle.putLong("trigger_timeout", aVarA.f34254e);
                                                        str5 = aVarA.f34255f;
                                                        if (str5 != null) {
                                                            bundle.putString("timed_out_event_name", str5);
                                                        }
                                                        bundle2 = aVarA.f34256g;
                                                        if (bundle2 != null) {
                                                            bundle.putBundle("timed_out_event_params", bundle2);
                                                        }
                                                        str6 = aVarA.f34257h;
                                                        if (str6 != null) {
                                                            bundle.putString("triggered_event_name", str6);
                                                        }
                                                        bundle3 = aVarA.f34258i;
                                                        if (bundle3 != null) {
                                                            bundle.putBundle("triggered_event_params", bundle3);
                                                        }
                                                        bundle.putLong("time_to_live", aVarA.j);
                                                        str7 = aVarA.f34259k;
                                                        if (str7 != null) {
                                                            bundle.putString("expired_event_name", str7);
                                                        }
                                                        bundle4 = aVarA.f34260l;
                                                        if (bundle4 != null) {
                                                            bundle.putBundle("expired_event_params", bundle4);
                                                        }
                                                        bundle.putLong("creation_timestamp", aVarA.f34261m);
                                                        bundle.putBoolean("active", aVarA.f34262n);
                                                        bundle.putLong("triggered_timestamp", aVarA.f34263o);
                                                        v7 v7Var4 = appMeasurementSdk.f18180a;
                                                        v7Var4.c(new h7(v7Var4, bundle, 0));
                                                    } else if (wa.a.b(aVarA.f34258i, str)) {
                                                        if (wa.a.d(str12, aVarA.f34258i, aVarA.f34257h)) {
                                                            str2 = aVarA.f34255f;
                                                            if (str2 != null) {
                                                                if (wa.a.b(aVarA.f34256g, str2)) {
                                                                    if (wa.a.d(str12, aVarA.f34256g, aVarA.f34255f)) {
                                                                    }
                                                                }
                                                            }
                                                            AppMeasurementSdk appMeasurementSdk2 = cVar.f34265a;
                                                            bundle = new Bundle();
                                                            bundle.putString("origin", aVarA.f34250a);
                                                            str3 = aVarA.f34251b;
                                                            if (str3 != null) {
                                                                bundle.putString(MediationMetaData.KEY_NAME, str3);
                                                            }
                                                            obj = aVarA.f34252c;
                                                            if (obj != null) {
                                                                w1.c(bundle, obj);
                                                            }
                                                            str4 = aVarA.f34253d;
                                                            if (str4 != null) {
                                                                bundle.putString("trigger_event_name", str4);
                                                            }
                                                            bundle.putLong("trigger_timeout", aVarA.f34254e);
                                                            str5 = aVarA.f34255f;
                                                            if (str5 != null) {
                                                                bundle.putString("timed_out_event_name", str5);
                                                            }
                                                            bundle2 = aVarA.f34256g;
                                                            if (bundle2 != null) {
                                                                bundle.putBundle("timed_out_event_params", bundle2);
                                                            }
                                                            str6 = aVarA.f34257h;
                                                            if (str6 != null) {
                                                                bundle.putString("triggered_event_name", str6);
                                                            }
                                                            bundle3 = aVarA.f34258i;
                                                            if (bundle3 != null) {
                                                                bundle.putBundle("triggered_event_params", bundle3);
                                                            }
                                                            bundle.putLong("time_to_live", aVarA.j);
                                                            str7 = aVarA.f34259k;
                                                            if (str7 != null) {
                                                                bundle.putString("expired_event_name", str7);
                                                            }
                                                            bundle4 = aVarA.f34260l;
                                                            if (bundle4 != null) {
                                                                bundle.putBundle("expired_event_params", bundle4);
                                                            }
                                                            bundle.putLong("creation_timestamp", aVarA.f34261m);
                                                            bundle.putBoolean("active", aVarA.f34262n);
                                                            bundle.putLong("triggered_timestamp", aVarA.f34263o);
                                                            v7 v7Var5 = appMeasurementSdk2.f18180a;
                                                            v7Var5.c(new h7(v7Var5, bundle, 0));
                                                        }
                                                    }
                                                } else if (wa.a.b(aVarA.f34260l, str13)) {
                                                    if (wa.a.d(str12, aVarA.f34260l, aVarA.f34259k)) {
                                                        str = aVarA.f34257h;
                                                        if (str == null) {
                                                            str2 = aVarA.f34255f;
                                                            if (str2 != null) {
                                                                if (wa.a.b(aVarA.f34256g, str2)) {
                                                                    if (wa.a.d(str12, aVarA.f34256g, aVarA.f34255f)) {
                                                                    }
                                                                }
                                                            }
                                                            AppMeasurementSdk appMeasurementSdk3 = cVar.f34265a;
                                                            bundle = new Bundle();
                                                            bundle.putString("origin", aVarA.f34250a);
                                                            str3 = aVarA.f34251b;
                                                            if (str3 != null) {
                                                                bundle.putString(MediationMetaData.KEY_NAME, str3);
                                                            }
                                                            obj = aVarA.f34252c;
                                                            if (obj != null) {
                                                                w1.c(bundle, obj);
                                                            }
                                                            str4 = aVarA.f34253d;
                                                            if (str4 != null) {
                                                                bundle.putString("trigger_event_name", str4);
                                                            }
                                                            bundle.putLong("trigger_timeout", aVarA.f34254e);
                                                            str5 = aVarA.f34255f;
                                                            if (str5 != null) {
                                                                bundle.putString("timed_out_event_name", str5);
                                                            }
                                                            bundle2 = aVarA.f34256g;
                                                            if (bundle2 != null) {
                                                                bundle.putBundle("timed_out_event_params", bundle2);
                                                            }
                                                            str6 = aVarA.f34257h;
                                                            if (str6 != null) {
                                                                bundle.putString("triggered_event_name", str6);
                                                            }
                                                            bundle3 = aVarA.f34258i;
                                                            if (bundle3 != null) {
                                                                bundle.putBundle("triggered_event_params", bundle3);
                                                            }
                                                            bundle.putLong("time_to_live", aVarA.j);
                                                            str7 = aVarA.f34259k;
                                                            if (str7 != null) {
                                                                bundle.putString("expired_event_name", str7);
                                                            }
                                                            bundle4 = aVarA.f34260l;
                                                            if (bundle4 != null) {
                                                                bundle.putBundle("expired_event_params", bundle4);
                                                            }
                                                            bundle.putLong("creation_timestamp", aVarA.f34261m);
                                                            bundle.putBoolean("active", aVarA.f34262n);
                                                            bundle.putLong("triggered_timestamp", aVarA.f34263o);
                                                            v7 v7Var6 = appMeasurementSdk3.f18180a;
                                                            v7Var6.c(new h7(v7Var6, bundle, 0));
                                                        } else if (wa.a.b(aVarA.f34258i, str)) {
                                                            if (wa.a.d(str12, aVarA.f34258i, aVarA.f34257h)) {
                                                                str2 = aVarA.f34255f;
                                                                if (str2 != null) {
                                                                    if (wa.a.b(aVarA.f34256g, str2)) {
                                                                        if (wa.a.d(str12, aVarA.f34256g, aVarA.f34255f)) {
                                                                        }
                                                                    }
                                                                }
                                                                AppMeasurementSdk appMeasurementSdk4 = cVar.f34265a;
                                                                bundle = new Bundle();
                                                                bundle.putString("origin", aVarA.f34250a);
                                                                str3 = aVarA.f34251b;
                                                                if (str3 != null) {
                                                                    bundle.putString(MediationMetaData.KEY_NAME, str3);
                                                                }
                                                                obj = aVarA.f34252c;
                                                                if (obj != null) {
                                                                    w1.c(bundle, obj);
                                                                }
                                                                str4 = aVarA.f34253d;
                                                                if (str4 != null) {
                                                                    bundle.putString("trigger_event_name", str4);
                                                                }
                                                                bundle.putLong("trigger_timeout", aVarA.f34254e);
                                                                str5 = aVarA.f34255f;
                                                                if (str5 != null) {
                                                                    bundle.putString("timed_out_event_name", str5);
                                                                }
                                                                bundle2 = aVarA.f34256g;
                                                                if (bundle2 != null) {
                                                                    bundle.putBundle("timed_out_event_params", bundle2);
                                                                }
                                                                str6 = aVarA.f34257h;
                                                                if (str6 != null) {
                                                                    bundle.putString("triggered_event_name", str6);
                                                                }
                                                                bundle3 = aVarA.f34258i;
                                                                if (bundle3 != null) {
                                                                    bundle.putBundle("triggered_event_params", bundle3);
                                                                }
                                                                bundle.putLong("time_to_live", aVarA.j);
                                                                str7 = aVarA.f34259k;
                                                                if (str7 != null) {
                                                                    bundle.putString("expired_event_name", str7);
                                                                }
                                                                bundle4 = aVarA.f34260l;
                                                                if (bundle4 != null) {
                                                                    bundle.putBundle("expired_event_params", bundle4);
                                                                }
                                                                bundle.putLong("creation_timestamp", aVarA.f34261m);
                                                                bundle.putBoolean("active", aVarA.f34262n);
                                                                bundle.putLong("triggered_timestamp", aVarA.f34263o);
                                                                v7 v7Var7 = appMeasurementSdk4.f18180a;
                                                                v7Var7.c(new h7(v7Var7, bundle, 0));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (objectOutputStream != null) {
                                            objectOutputStream.close();
                                        }
                                        if (objectInputStream != null) {
                                            objectInputStream.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    objectInputStream = null;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                objectOutputStream = null;
                                objectInputStream = null;
                            }
                        } else if (!wa.a.a(str12)) {
                        }
                    }
                    arrayDeque.offer(aVarA);
                    i15 = i16;
                }
                return;
            }
            Object obj8 = arrayList.get(i4);
            i4++;
            Map map = (Map) obj8;
            String[] strArr2 = b.f32085g;
            ArrayList arrayList6 = new ArrayList();
            String[] strArr3 = b.f32085g;
            for (int i17 = 0; i17 < 5; i17++) {
                String str14 = strArr3[i17];
                if (!map.containsKey(str14)) {
                    arrayList6.add(str14);
                }
            }
            if (!arrayList6.isEmpty()) {
                throw new a(String.format("The following keys are missing from the experiment info map: %s", arrayList6));
            }
            try {
                arrayList2.add(new b((String) map.get("experimentId"), (String) map.get("variantId"), map.containsKey("triggerEvent") ? (String) map.get("triggerEvent") : "", b.f32086h.parse((String) map.get("experimentStartTime")), Long.parseLong((String) map.get("triggerTimeoutMillis")), Long.parseLong((String) map.get("timeToLiveMillis"))));
            } catch (NumberFormatException e10) {
                throw new a("Could not process experiment: one of the durations could not be converted into a long.", e10);
            } catch (ParseException e11) {
                throw new a("Could not process experiment: parsing experiment start time failed.", e11);
            }
        }
    }
}
